package it.crystalnest.torch_hit;

import fuzs.forgeconfigapiport.fabric.api.v6.ConfigRegistry;
import fuzs.forgeconfigapiport.fabric.fml.config.ModConfig.Type;
import it.crystalnest.torch_hit.config.ModConfig;
import it.crystalnest.torch_hit.handler.FabricAttackHandler;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import org.jetbrains.annotations.ApiStatus;

/**
 * Mod loader.
 */
@ApiStatus.Internal
public final class ModLoader implements ModInitializer {
  @Override
  public void onInitialize() {
    ConfigRegistry.INSTANCE.register(Constants.MOD_ID, Type.LOCAL, ModConfig.SPEC, ModConfig.FILE_NAME);
    CommonModLoader.init();
    ServerLivingEntityEvents.ALLOW_DAMAGE.register(FabricAttackHandler::handle);
  }
}
