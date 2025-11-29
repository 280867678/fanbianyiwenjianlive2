package androidx.constraintlayout.solver;

import com.seven.movie.common.utils.IOUtils;
import java.util.ArrayList;

public class Metrics {
    public long additionalMeasures;
    public long barrierConnectionResolved;
    public long bfs;
    public long centerConnectionResolved;
    public long chainConnectionResolved;
    public long constraints;
    public long determineGroups;
    public long errors;
    public long extravariables;
    public long fullySolved;
    public long graphOptimizer;
    public long graphSolved;
    public long infeasibleDetermineGroups;
    public long iterations;
    public long lastTableSize;
    public long linearSolved;
    public long matchConnectionResolved;
    public long maxRows;
    public long maxTableSize;
    public long maxVariables;
    public long measures;
    public long measuresWrap;
    public long measuresWrapInfeasible;
    public long minimize;
    public long minimizeGoal;
    public long nonresolvedWidgets;
    public long oldresolvedWidgets;
    public long optimize;
    public long pivots;
    public ArrayList<String> problematicLayouts = new ArrayList();
    public long resolutions;
    public long resolvedWidgets;
    public long simpleconstraints;
    public long slackvariables;
    public long tableSizeIncrease;
    public long variables;
    public long widgets;

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("\n*** Metrics ***\nmeasures: ");
        stringBuilder.append(this.measures);
        stringBuilder.append("\nmeasuresWrap: ");
        stringBuilder.append(this.measuresWrap);
        stringBuilder.append("\nmeasuresWrapInfeasible: ");
        stringBuilder.append(this.measuresWrapInfeasible);
        stringBuilder.append("\ndetermineGroups: ");
        stringBuilder.append(this.determineGroups);
        stringBuilder.append("\ninfeasibleDetermineGroups: ");
        stringBuilder.append(this.infeasibleDetermineGroups);
        stringBuilder.append("\ngraphOptimizer: ");
        stringBuilder.append(this.graphOptimizer);
        stringBuilder.append("\nwidgets: ");
        stringBuilder.append(this.widgets);
        stringBuilder.append("\ngraphSolved: ");
        stringBuilder.append(this.graphSolved);
        stringBuilder.append("\nlinearSolved: ");
        stringBuilder.append(this.linearSolved);
        stringBuilder.append(IOUtils.LINE_SEPARATOR_UNIX);
        return stringBuilder.toString();
    }

    public void reset() {
        this.measures = 0;
        this.widgets = 0;
        this.additionalMeasures = 0;
        this.resolutions = 0;
        this.tableSizeIncrease = 0;
        this.maxTableSize = 0;
        this.lastTableSize = 0;
        this.maxVariables = 0;
        this.maxRows = 0;
        this.minimize = 0;
        this.minimizeGoal = 0;
        this.constraints = 0;
        this.simpleconstraints = 0;
        this.optimize = 0;
        this.iterations = 0;
        this.pivots = 0;
        this.bfs = 0;
        this.variables = 0;
        this.errors = 0;
        this.slackvariables = 0;
        this.extravariables = 0;
        this.fullySolved = 0;
        this.graphOptimizer = 0;
        this.graphSolved = 0;
        this.resolvedWidgets = 0;
        this.oldresolvedWidgets = 0;
        this.nonresolvedWidgets = 0;
        this.centerConnectionResolved = 0;
        this.matchConnectionResolved = 0;
        this.chainConnectionResolved = 0;
        this.barrierConnectionResolved = 0;
        this.problematicLayouts.clear();
    }
}
