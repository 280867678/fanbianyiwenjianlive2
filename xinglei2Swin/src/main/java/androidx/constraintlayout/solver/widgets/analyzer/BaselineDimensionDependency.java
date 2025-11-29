package androidx.constraintlayout.solver.widgets.analyzer;

class BaselineDimensionDependency extends DimensionDependency {
    public BaselineDimensionDependency(WidgetRun widgetRun) {
        super(widgetRun);
    }

    public void update(DependencyNode dependencyNode) {
        dependencyNode = this.run;
        ((VerticalWidgetRun) dependencyNode).baseline.margin = dependencyNode.widget.getBaselineDistance();
        this.resolved = true;
    }
}
