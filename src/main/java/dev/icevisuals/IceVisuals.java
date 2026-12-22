package dev.icevisuals;

import dev.icevisuals.event.ClientEvents;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.loader.api.FabricLoader;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/** Точка входа клиентского мода IceVisuals. */
public final class IceVisuals implements ClientModInitializer {
	public static final String MOD_ID = "icevisuals";
	public static final Logger LOGGER = LoggerFactory.getLogger("IceVisuals");

	@Override
	public void onInitializeClient() {
		ClientEvents.register();
		LOGGER.info("IceVisuals {} инициализирован", version());
	}

	public static String version() {
		return FabricLoader.getInstance()
				.getModContainer(MOD_ID)
				.map(mod -> mod.getMetadata().getVersion().getFriendlyString())
				.orElse("unknown");
	}
}
