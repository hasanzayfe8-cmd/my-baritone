package baritone.command.defaults;

import baritone.api.IBaritone;
import baritone.api.command.Command;
import baritone.api.command.argument.IArgConsumer;
import baritone.api.command.exception.CommandException;
import baritone.api.pathing.goals.GoalBlock;
import baritone.api.utils.BetterBlockPos;
import net.minecraft.world.level.levelgen.Heightmap;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class RooftopCommand extends Command {

    public RooftopCommand(IBaritone baritone) {
        super(baritone, "rooftop");
    }

    @Override
    public void execute(String label, IArgConsumer args) throws CommandException {
        args.requireMax(0);
        BetterBlockPos p = ctx.playerFeet();
        int top = ctx.world().getHeight(
                Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, p.x, p.z);
        baritone.getPathingBehavior().cancelEverything();
        baritone.getCustomGoalProcess()
                .setGoalAndPath(new GoalBlock(p.x, top, p.z));
        logDirect("Going up to Y = " + top);
    }

    @Override
    public Stream<String> tabComplete(String label, IArgConsumer args) {
        return Stream.empty();
    }

    @Override
    public String getShortDesc() {
        return "Go to the surface";
    }

    @Override
    public List<String> getLongDesc() {
        return Arrays.asList("Usage: #rooftop");
    }
}
