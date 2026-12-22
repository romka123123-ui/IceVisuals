package dev.icevisuals.event;

import dev.icevisuals.IceVisuals;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;

/** Единое место регистрации клиентских событий. */
public final class ClientEvents {
	private ClientEvents() {
	}

	public static void register() {
		ClientLifecycleEvents.CLIENT_STARTED.register(client ->
				IceVisuals.LOGGER.info("Клиент Minecraft запущен с IceVisuals"));
		ClientLifecycleEvents.CLIENT_STOPPING.register(client ->
				IceVisuals.LOGGER.info("IceVisuals завершает работу"));
	}
}
