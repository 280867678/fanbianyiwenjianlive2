package androidx.constraintlayout.solver.widgets.analyzer;

import java.util.ArrayList;
import java.util.List;

public class DependencyNode implements Dependency {
    public boolean delegateToWidgetRun = false;
    List<Dependency> dependencies = new ArrayList();
    int margin;
    DimensionDependency marginDependency = null;
    int marginFactor = 1;
    public boolean readyToSolve = false;
    public boolean resolved = false;
    WidgetRun run;
    List<DependencyNode> targets = new ArrayList();
    Type type = Type.UNKNOWN;
    public Dependency updateDelegate = null;
    public int value;

    enum Type {
        UNKNOWN,
        HORIZONTAL_DIMENSION,
        VERTICAL_DIMENSION,
        LEFT,
        RIGHT,
        TOP,
        BOTTOM,
        BASELINE
    }

    public DependencyNode(WidgetRun widgetRun) {
        this.run = widgetRun;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.run.widget.getDebugName());
        stringBuilder.append(":");
        stringBuilder.append(this.type);
        stringBuilder.append("(");
        stringBuilder.append(this.resolved ? Integer.valueOf(this.value) : "unresolved");
        stringBuilder.append(") <t=");
        stringBuilder.append(this.targets.size());
        stringBuilder.append(":d=");
        stringBuilder.append(this.dependencies.size());
        stringBuilder.append(">");
        return stringBuilder.toString();
    }

    public void resolve(int i) {
        if (!this.resolved) {
            this.resolved = true;
            this.value = i;
            for (Dependency dependency : this.dependencies) {
                dependency.update(dependency);
            }
        }
    }

    public void update(Dependency dependency) {
        for (DependencyNode dependencyNode : this.targets) {
            DependencyNode dependencyNode2;
            if (!dependencyNode2.resolved) {
                return;
            }
        }
        this.readyToSolve = true;
        Dependency dependency2 = this.updateDelegate;
        if (dependency2 != null) {
            dependency2.update(this);
        }
        if (this.delegateToWidgetRun) {
            this.run.update(this);
            return;
        }
        dependencyNode2 = null;
        int i = 0;
        for (DependencyNode dependencyNode3 : this.targets) {
            if (!(dependencyNode3 instanceof DimensionDependency)) {
                i++;
                dependencyNode2 = dependencyNode3;
            }
        }
        if (!(dependencyNode2 == null || i != 1 || dependencyNode2.resolved == null)) {
            dependency = this.marginDependency;
            if (dependency != null) {
                if (dependency.resolved) {
                    this.margin = this.marginFactor * dependency.value;
                } else {
                    return;
                }
            }
            resolve(dependencyNode2.value + this.margin);
        }
        dependency = this.updateDelegate;
        if (dependency != null) {
            dependency.update(this);
        }
    }

    public void addDependency(Dependency dependency) {
        this.dependencies.add(dependency);
        if (this.resolved) {
            dependency.update(dependency);
        }
    }

    public String name() {
        StringBuilder stringBuilder;
        String debugName = this.run.widget.getDebugName();
        Type type = this.type;
        if (type != Type.LEFT) {
            if (type != Type.RIGHT) {
                stringBuilder = new StringBuilder();
                stringBuilder.append(debugName);
                stringBuilder.append("_VERTICAL");
                debugName = stringBuilder.toString();
                stringBuilder = new StringBuilder();
                stringBuilder.append(debugName);
                stringBuilder.append(":");
                stringBuilder.append(this.type.name());
                return stringBuilder.toString();
            }
        }
        stringBuilder = new StringBuilder();
        stringBuilder.append(debugName);
        stringBuilder.append("_HORIZONTAL");
        debugName = stringBuilder.toString();
        stringBuilder = new StringBuilder();
        stringBuilder.append(debugName);
        stringBuilder.append(":");
        stringBuilder.append(this.type.name());
        return stringBuilder.toString();
    }

    public void clear() {
        this.targets.clear();
        this.dependencies.clear();
        this.resolved = false;
        this.value = 0;
        this.readyToSolve = false;
        this.delegateToWidgetRun = false;
    }
}
