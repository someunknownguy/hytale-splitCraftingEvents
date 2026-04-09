package unknownrek.hytalemodding;

import com.hypixel.hytale.logger.HytaleLogger;
import com.hypixel.hytale.server.core.plugin.JavaPlugin;
import com.hypixel.hytale.server.core.plugin.JavaPluginInit;
import unknownrek.hytalemodding.events.CraftRecipeSystem;

import javax.annotation.Nonnull;

public class SplitInstantCraftEvents extends JavaPlugin {

    public static final HytaleLogger LOGGER = HytaleLogger.forEnclosingClass();

    public SplitInstantCraftEvents(@Nonnull JavaPluginInit init) {
        super(init);
    }

    @Override
    protected void setup() {
        LOGGER.atInfo().log("Loading " + this.getClass().getSimpleName());
        setupCommands();
        setupEvents();
        setupEcs();

        LOGGER.atInfo().log("Finished loading " + this.getClass().getSimpleName());
    }

    private void setupCommands() {
        var commandReg = this.getCommandRegistry();
    }

    private void setupEvents() {
        var eventReg = this.getEventRegistry();

    }

    private void setupEcs() {
        var ecsEventReg = this.getEntityStoreRegistry();
        ecsEventReg.registerSystem(new CraftRecipeSystem());
    }

}