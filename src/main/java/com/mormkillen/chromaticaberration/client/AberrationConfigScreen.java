package com.mormkillen.chromaticaberration.client;

import com.mormkillen.chromaticaberration.AberrationConfig;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.AbstractSliderButton;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.ContainerObjectSelectionList;
import net.minecraft.client.gui.components.CycleButton;
import net.minecraft.client.gui.narration.NarratableEntry;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;

import java.util.ArrayList;
import java.util.List;

/**
 * Config screen shown through Mod Menu. All controls and player-state
 * conditions are expanded in one vertically scrollable list.
 */
public class AberrationConfigScreen extends Screen {
	private static final int ROW_WIDTH = 220;
	private static final int ROW_HEIGHT = 18;
	private static final int ROW_GAP = 20;

	private final Screen parent;
	private final List<Button> stateButtons = new ArrayList<>();

	public AberrationConfigScreen(Screen parent) {
		super(Component.translatable("config.chromaticaberration.title"));
		this.parent = parent;
	}

	@Override
	protected void init() {
		AberrationConfig config = AberrationConfig.get();
		this.stateButtons.clear();
		ConfigList list = new ConfigList(this.minecraft, this.width, this.height, 30);
		this.addRenderableWidget(list);

		list.addWidget(new IntensitySlider(0, 0, ROW_WIDTH, ROW_HEIGHT, config));
		list.addWidget(CycleButton.onOffBuilder(config.disableCenterDeadzone)
				.create(0, 0, ROW_WIDTH, ROW_HEIGHT,
						Component.translatable("config.chromaticaberration.disable_center_deadzone"),
						(button, value) -> config.disableCenterDeadzone = value));
		list.addWidget(CycleButton.onOffBuilder(config.alwaysVisible)
				.create(0, 0, ROW_WIDTH, ROW_HEIGHT,
						Component.translatable("config.chromaticaberration.always_visible"),
						(button, value) -> config.alwaysVisible = value));
		list.addWidget(CycleButton.onOffBuilder(config.disableSpeedScaling)
				.create(0, 0, ROW_WIDTH, ROW_HEIGHT,
						Component.translatable("config.chromaticaberration.disable_speed_scaling"),
						(button, value) -> config.disableSpeedScaling = value));
		list.addWidget(CycleButton.onOffBuilder(config.disableIrisYielding)
				.create(0, 0, ROW_WIDTH, ROW_HEIGHT,
						Component.translatable("config.chromaticaberration.disable_iris_yielding"),
						(button, value) -> config.disableIrisYielding = value));

		list.addWidget(Button.builder(debugModeLabel(config), button -> {
			config.debugMode = (config.debugMode + 1) % 4;
			button.setMessage(debugModeLabel(config));
		}).bounds(0, 0, ROW_WIDTH, ROW_HEIGHT).build());

		for (PlayerStates.Group group : PlayerStates.GROUPS) {
			list.addHeader(Component.translatable("config.chromaticaberration.group." + group.id()));
			if (PlayerStates.MOVEMENT.equals(group.id())) {
				list.addWidget(CycleButton.onOffBuilder(config.applyAllStates)
						.create(0, 0, ROW_WIDTH, ROW_HEIGHT,
								Component.translatable("config.chromaticaberration.apply_all_states"),
								(button, value) -> {
									config.applyAllStates = value;
									for (Button stateButton : this.stateButtons) {
										stateButton.active = !value;
									}
								}));
			}
			for (String state : group.states()) {
				Button stateButton = Button.builder(stateLabel(config, state), button -> {
					if (!config.triggerStates.add(state)) {
						config.triggerStates.remove(state);
					}
					button.setMessage(stateLabel(config, state));
				}).bounds(0, 0, ROW_WIDTH, ROW_HEIGHT).build();
				stateButton.active = !config.applyAllStates;
				this.stateButtons.add(stateButton);
				list.addWidget(stateButton);
			}
		}

		this.addRenderableWidget(Button.builder(CommonComponents.GUI_DONE, button -> this.onClose())
				.bounds(this.width / 2 - 100, this.height - 24, 200, ROW_HEIGHT)
				.build());
	}

	@Override
	public void extractRenderState(GuiGraphicsExtractor extractor, int mouseX, int mouseY, float delta) {
		super.extractRenderState(extractor, mouseX, mouseY, delta);
		AberrationConfig config = AberrationConfig.get();
		Component stateMode = config.applyAllStates
				? Component.translatable("config.chromaticaberration.state_mode.all")
				: config.triggerStates.isEmpty()
						? Component.translatable("config.chromaticaberration.state_mode.none")
						: Component.translatable("config.chromaticaberration.state_mode.selected_count",
								config.triggerStates.size());
		extractor.centeredText(this.font, this.title, this.width / 2, 8, 0xFFFFFF);
		extractor.centeredText(this.font, stateMode, this.width / 2, 20, 0xAAAAAA);
	}

	@Override
	public void onClose() {
		AberrationConfig.get().save();
		if (this.minecraft != null) {
			this.minecraft.setScreenAndShow(this.parent);
		}
	}

	private static Component stateLabel(AberrationConfig config, String state) {
		Component name = Component.translatable("config.chromaticaberration.state." + state);
		return Component.translatable(config.triggerStates.contains(state)
				? "config.chromaticaberration.state.selected"
				: "config.chromaticaberration.state.unselected", name);
	}

	private static final class IntensitySlider extends AbstractSliderButton {
		private final AberrationConfig config;

		IntensitySlider(int x, int y, int width, int height, AberrationConfig config) {
			super(x, y, width, height, Component.empty(), config.intensityMultiplier / 2.0);
			this.config = config;
			this.updateMessage();
		}

		@Override
		protected void updateMessage() {
			this.setMessage(Component.translatable("config.chromaticaberration.intensity",
					Math.round(this.value * 200)));
		}

		@Override
		protected void applyValue() {
			config.intensityMultiplier = (float) (this.value * 2.0);
		}
	}

	private static Component debugModeLabel(AberrationConfig config) {
		int mode = Math.max(0, Math.min(3, config.debugMode));
		return Component.translatable("config.chromaticaberration.debug_mode",
				Component.translatable("config.chromaticaberration.debug_mode." + mode));
	}

	private static final class ConfigList extends ContainerObjectSelectionList<ConfigEntry> {
		ConfigList(Minecraft minecraft, int width, int height, int top) {
			super(minecraft, width, height, top, ROW_GAP);
		}

		void addWidget(AbstractWidget widget) {
			this.addEntry(new ConfigEntry(this.minecraft.font, widget));
		}

		void addHeader(Component component) {
			this.addEntry(new ConfigEntry(this.minecraft.font, component));
		}

		@Override
		public int getRowWidth() {
			return Math.min(ROW_WIDTH, this.width - 40);
		}
	}

	private static final class ConfigEntry extends ContainerObjectSelectionList.Entry<ConfigEntry> {
		private final net.minecraft.client.gui.Font font;
		private final AbstractWidget widget;
		private final Component header;

		ConfigEntry(net.minecraft.client.gui.Font font, AbstractWidget widget) {
			this.font = font;
			this.widget = widget;
			this.header = null;
			this.setHeight(ROW_HEIGHT);
		}

		ConfigEntry(net.minecraft.client.gui.Font font, Component header) {
			this.font = font;
			this.widget = null;
			this.header = header;
			this.setHeight(ROW_HEIGHT);
		}

		@Override
		public void extractContent(GuiGraphicsExtractor extractor, int mouseX, int mouseY,
				boolean hovered, float delta) {
			if (this.widget != null) {
				this.widget.setX(this.getX() + (this.getWidth() - this.widget.getWidth()) / 2);
				this.widget.setY(this.getY());
				this.widget.extractRenderState(extractor, mouseX, mouseY, delta);
			} else if (this.header != null) {
				extractor.centeredText(this.font, this.header,
						this.getX() + this.getWidth() / 2, this.getY() + 5, 0xFFFFFF);
			}
		}

		@Override
		public List<? extends NarratableEntry> narratables() {
			return this.widget == null ? List.of() : List.of(this.widget);
		}

		@Override
		public List<? extends net.minecraft.client.gui.components.events.GuiEventListener> children() {
			return this.widget == null ? List.of() : List.of(this.widget);
		}
	}
}
