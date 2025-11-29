package androidx.constraintlayout.solver.widgets.analyzer;

import androidx.constraintlayout.solver.widgets.ConstraintWidgetContainer;
import java.util.ArrayList;
import java.util.Iterator;

class RunGroup {
    public static final int BASELINE = 2;
    public static final int END = 1;
    public static final int START = 0;
    public static int index;
    int direction;
    public boolean dual = false;
    WidgetRun firstRun = null;
    int groupIndex = 0;
    WidgetRun lastRun = null;
    public int position = 0;
    ArrayList<WidgetRun> runs = new ArrayList();

    public RunGroup(WidgetRun widgetRun, int i) {
        int i2 = index;
        this.groupIndex = i2;
        index = i2 + 1;
        this.firstRun = widgetRun;
        this.lastRun = widgetRun;
        this.direction = i;
    }

    public void add(WidgetRun widgetRun) {
        this.runs.add(widgetRun);
        this.lastRun = widgetRun;
    }

    private long traverseStart(DependencyNode dependencyNode, long j) {
        WidgetRun widgetRun = dependencyNode.run;
        if (widgetRun instanceof HelperReferences) {
            return j;
        }
        int size = dependencyNode.dependencies.size();
        long j2 = j;
        for (int i = 0; i < size; i++) {
            Dependency dependency = (Dependency) dependencyNode.dependencies.get(i);
            if (dependency instanceof DependencyNode) {
                DependencyNode dependencyNode2 = (DependencyNode) dependency;
                if (dependencyNode2.run != widgetRun) {
                    j2 = Math.max(j2, traverseStart(dependencyNode2, ((long) dependencyNode2.margin) + j));
                }
            }
        }
        if (dependencyNode == widgetRun.start) {
            j += widgetRun.getWrapDimension();
            j2 = Math.max(Math.max(j2, traverseStart(widgetRun.end, j)), j - ((long) widgetRun.end.margin));
        }
        return j2;
    }

    private long traverseEnd(DependencyNode dependencyNode, long j) {
        WidgetRun widgetRun = dependencyNode.run;
        if (widgetRun instanceof HelperReferences) {
            return j;
        }
        int size = dependencyNode.dependencies.size();
        long j2 = j;
        for (int i = 0; i < size; i++) {
            Dependency dependency = (Dependency) dependencyNode.dependencies.get(i);
            if (dependency instanceof DependencyNode) {
                DependencyNode dependencyNode2 = (DependencyNode) dependency;
                if (dependencyNode2.run != widgetRun) {
                    j2 = Math.min(j2, traverseEnd(dependencyNode2, ((long) dependencyNode2.margin) + j));
                }
            }
        }
        if (dependencyNode == widgetRun.end) {
            j -= widgetRun.getWrapDimension();
            j2 = Math.min(Math.min(j2, traverseEnd(widgetRun.start, j)), j - ((long) widgetRun.start.margin));
        }
        return j2;
    }

    public long computeWrapSize(ConstraintWidgetContainer constraintWidgetContainer, int i) {
        long max;
        WidgetRun widgetRun = this.firstRun;
        long j = 0;
        if (widgetRun instanceof ChainRun) {
            if (((ChainRun) widgetRun).orientation != i) {
                return 0;
            }
        } else if (i == 0) {
            if (!(widgetRun instanceof HorizontalWidgetRun)) {
                return 0;
            }
        } else if (!(widgetRun instanceof VerticalWidgetRun)) {
            return 0;
        }
        DependencyNode dependencyNode = (i == 0 ? constraintWidgetContainer.horizontalRun : constraintWidgetContainer.verticalRun).start;
        constraintWidgetContainer = (i == 0 ? constraintWidgetContainer.horizontalRun : constraintWidgetContainer.verticalRun).end;
        boolean contains = this.firstRun.start.targets.contains(dependencyNode);
        constraintWidgetContainer = this.firstRun.end.targets.contains(constraintWidgetContainer);
        long wrapDimension = this.firstRun.getWrapDimension();
        if (!contains || constraintWidgetContainer == null) {
            if (contains) {
                constraintWidgetContainer = this.firstRun.start;
                max = Math.max(traverseStart(constraintWidgetContainer, (long) constraintWidgetContainer.margin), ((long) this.firstRun.start.margin) + wrapDimension);
            } else if (constraintWidgetContainer != null) {
                constraintWidgetContainer = this.firstRun.end;
                max = Math.max(-traverseEnd(constraintWidgetContainer, (long) constraintWidgetContainer.margin), ((long) (-this.firstRun.end.margin)) + wrapDimension);
            } else {
                constraintWidgetContainer = this.firstRun;
                max = ((long) constraintWidgetContainer.start.margin) + constraintWidgetContainer.getWrapDimension();
                constraintWidgetContainer = this.firstRun.end.margin;
            }
            return max;
        }
        max = traverseStart(this.firstRun.start, 0);
        long traverseEnd = traverseEnd(this.firstRun.end, 0);
        max -= wrapDimension;
        constraintWidgetContainer = this.firstRun.end.margin;
        if (max >= ((long) (-constraintWidgetContainer))) {
            max += (long) constraintWidgetContainer;
        }
        traverseEnd = (-traverseEnd) - wrapDimension;
        constraintWidgetContainer = this.firstRun.start.margin;
        traverseEnd -= (long) constraintWidgetContainer;
        if (traverseEnd >= ((long) constraintWidgetContainer)) {
            traverseEnd -= (long) constraintWidgetContainer;
        }
        constraintWidgetContainer = this.firstRun.widget.getBiasPercent(i);
        if (constraintWidgetContainer > 0) {
            j = (long) ((((float) traverseEnd) / constraintWidgetContainer) + (((float) max) / (1.0f - constraintWidgetContainer)));
        }
        i = (float) j;
        j = (((long) ((i * constraintWidgetContainer) + 0.5f)) + wrapDimension) + ((long) ((i * (1.0f - constraintWidgetContainer)) + 1056964608));
        constraintWidgetContainer = this.firstRun;
        max = ((long) constraintWidgetContainer.start.margin) + j;
        constraintWidgetContainer = constraintWidgetContainer.end.margin;
        max -= (long) constraintWidgetContainer;
        return max;
    }

    private boolean defineTerminalWidget(WidgetRun widgetRun, int i) {
        if (!widgetRun.widget.isTerminalWidget[i]) {
            return false;
        }
        for (Dependency dependency : widgetRun.start.dependencies) {
            DependencyNode dependencyNode;
            WidgetRun widgetRun2;
            Iterator it;
            if (dependency instanceof DependencyNode) {
                dependencyNode = (DependencyNode) dependency;
                widgetRun2 = dependencyNode.run;
                if (widgetRun2 != widgetRun) {
                    if (dependencyNode == widgetRun2.start) {
                        if (widgetRun instanceof ChainRun) {
                            it = ((ChainRun) widgetRun).widgets.iterator();
                            while (it.hasNext()) {
                                defineTerminalWidget((WidgetRun) it.next(), i);
                            }
                        } else if (!(widgetRun instanceof HelperReferences)) {
                            widgetRun.widget.isTerminalWidget[i] = false;
                        }
                        defineTerminalWidget(dependencyNode.run, i);
                    }
                }
            }
        }
        for (Dependency dependency2 : widgetRun.end.dependencies) {
            if (dependency2 instanceof DependencyNode) {
                dependencyNode = (DependencyNode) dependency2;
                widgetRun2 = dependencyNode.run;
                if (widgetRun2 != widgetRun) {
                    if (dependencyNode == widgetRun2.start) {
                        if (widgetRun instanceof ChainRun) {
                            it = ((ChainRun) widgetRun).widgets.iterator();
                            while (it.hasNext()) {
                                defineTerminalWidget((WidgetRun) it.next(), i);
                            }
                        } else if (!(widgetRun instanceof HelperReferences)) {
                            widgetRun.widget.isTerminalWidget[i] = false;
                        }
                        defineTerminalWidget(dependencyNode.run, i);
                    }
                }
            }
        }
        return false;
    }

    public void defineTerminalWidgets(boolean z, boolean z2) {
        if (z) {
            z = this.firstRun;
            if (z instanceof HorizontalWidgetRun) {
                defineTerminalWidget(z, 0);
            }
        }
        if (z2) {
            z = this.firstRun;
            if (z instanceof VerticalWidgetRun) {
                defineTerminalWidget(z, true);
            }
        }
    }
}
