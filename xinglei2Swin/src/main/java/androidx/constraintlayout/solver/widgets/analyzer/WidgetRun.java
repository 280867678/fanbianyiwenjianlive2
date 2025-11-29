package androidx.constraintlayout.solver.widgets.analyzer;

import androidx.constraintlayout.solver.widgets.ConstraintAnchor;
import androidx.constraintlayout.solver.widgets.ConstraintAnchor.Type;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import androidx.constraintlayout.solver.widgets.ConstraintWidget.DimensionBehaviour;

public abstract class WidgetRun implements Dependency {
    DimensionDependency dimension = new DimensionDependency(this);
    protected DimensionBehaviour dimensionBehavior;
    public DependencyNode end = new DependencyNode(this);
    protected RunType mRunType = RunType.NONE;
    public int matchConstraintsType;
    public int orientation = 0;
    boolean resolved = false;
    RunGroup runGroup;
    public DependencyNode start = new DependencyNode(this);
    ConstraintWidget widget;

    /* renamed from: androidx.constraintlayout.solver.widgets.analyzer.WidgetRun$1 */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$androidx$constraintlayout$solver$widgets$ConstraintAnchor$Type = new int[Type.values().length];

        static {
            /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
            /*
            r0 = androidx.constraintlayout.solver.widgets.ConstraintAnchor.Type.values();
            r0 = r0.length;
            r0 = new int[r0];
            $SwitchMap$androidx$constraintlayout$solver$widgets$ConstraintAnchor$Type = r0;
            r0 = $SwitchMap$androidx$constraintlayout$solver$widgets$ConstraintAnchor$Type;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r1 = androidx.constraintlayout.solver.widgets.ConstraintAnchor.Type.LEFT;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0014 }
            r2 = 1;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0014 }
        L_0x0014:
            r0 = $SwitchMap$androidx$constraintlayout$solver$widgets$ConstraintAnchor$Type;	 Catch:{ NoSuchFieldError -> 0x001f }
            r1 = androidx.constraintlayout.solver.widgets.ConstraintAnchor.Type.RIGHT;	 Catch:{ NoSuchFieldError -> 0x001f }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x001f }
            r2 = 2;	 Catch:{ NoSuchFieldError -> 0x001f }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x001f }
        L_0x001f:
            r0 = $SwitchMap$androidx$constraintlayout$solver$widgets$ConstraintAnchor$Type;	 Catch:{ NoSuchFieldError -> 0x002a }
            r1 = androidx.constraintlayout.solver.widgets.ConstraintAnchor.Type.TOP;	 Catch:{ NoSuchFieldError -> 0x002a }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x002a }
            r2 = 3;	 Catch:{ NoSuchFieldError -> 0x002a }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x002a }
        L_0x002a:
            r0 = $SwitchMap$androidx$constraintlayout$solver$widgets$ConstraintAnchor$Type;	 Catch:{ NoSuchFieldError -> 0x0035 }
            r1 = androidx.constraintlayout.solver.widgets.ConstraintAnchor.Type.BASELINE;	 Catch:{ NoSuchFieldError -> 0x0035 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0035 }
            r2 = 4;	 Catch:{ NoSuchFieldError -> 0x0035 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0035 }
        L_0x0035:
            r0 = $SwitchMap$androidx$constraintlayout$solver$widgets$ConstraintAnchor$Type;	 Catch:{ NoSuchFieldError -> 0x0040 }
            r1 = androidx.constraintlayout.solver.widgets.ConstraintAnchor.Type.BOTTOM;	 Catch:{ NoSuchFieldError -> 0x0040 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0040 }
            r2 = 5;	 Catch:{ NoSuchFieldError -> 0x0040 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0040 }
        L_0x0040:
            return;
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.solver.widgets.analyzer.WidgetRun.1.<clinit>():void");
        }
    }

    enum RunType {
        NONE,
        START,
        END,
        CENTER
    }

    abstract void apply();

    abstract void applyToWidget();

    abstract void clear();

    abstract void reset();

    abstract boolean supportsWrapComputation();

    public void update(Dependency dependency) {
    }

    protected void updateRunEnd(Dependency dependency) {
    }

    protected void updateRunStart(Dependency dependency) {
    }

    public WidgetRun(ConstraintWidget constraintWidget) {
        this.widget = constraintWidget;
    }

    public boolean isDimensionResolved() {
        return this.dimension.resolved;
    }

    public boolean isCenterConnection() {
        int i;
        int size = this.start.targets.size();
        int i2 = 0;
        for (i = 0; i < size; i++) {
            if (((DependencyNode) this.start.targets.get(i)).run != this) {
                i2++;
            }
        }
        size = this.end.targets.size();
        for (i = 0; i < size; i++) {
            if (((DependencyNode) this.end.targets.get(i)).run != this) {
                i2++;
            }
        }
        if (i2 >= 2) {
            return true;
        }
        return false;
    }

    public long wrapSize(int i) {
        DependencyNode dependencyNode = this.dimension;
        if (!dependencyNode.resolved) {
            return 0;
        }
        long j = (long) dependencyNode.value;
        if (isCenterConnection()) {
            i = this.start.margin - this.end.margin;
        } else if (i == 0) {
            i = this.start.margin;
        } else {
            j -= (long) this.end.margin;
            return j;
        }
        j += (long) i;
        return j;
    }

    protected final DependencyNode getTarget(ConstraintAnchor constraintAnchor) {
        constraintAnchor = constraintAnchor.mTarget;
        DependencyNode dependencyNode = null;
        if (constraintAnchor == null) {
            return null;
        }
        ConstraintWidget constraintWidget = constraintAnchor.mOwner;
        constraintAnchor = AnonymousClass1.$SwitchMap$androidx$constraintlayout$solver$widgets$ConstraintAnchor$Type[constraintAnchor.mType.ordinal()];
        if (constraintAnchor == 1) {
            dependencyNode = constraintWidget.horizontalRun.start;
        } else if (constraintAnchor == 2) {
            dependencyNode = constraintWidget.horizontalRun.end;
        } else if (constraintAnchor == 3) {
            dependencyNode = constraintWidget.verticalRun.start;
        } else if (constraintAnchor == 4) {
            dependencyNode = constraintWidget.verticalRun.baseline;
        } else if (constraintAnchor == 5) {
            dependencyNode = constraintWidget.verticalRun.end;
        }
        return dependencyNode;
    }

    protected void updateRunCenter(Dependency dependency, ConstraintAnchor constraintAnchor, ConstraintAnchor constraintAnchor2, int i) {
        dependency = getTarget(constraintAnchor);
        Dependency target = getTarget(constraintAnchor2);
        if (dependency.resolved) {
            if (target.resolved) {
                int margin = dependency.value + constraintAnchor.getMargin();
                constraintAnchor = target.value - constraintAnchor2.getMargin();
                constraintAnchor2 = constraintAnchor - margin;
                if (!this.dimension.resolved && this.dimensionBehavior == DimensionBehaviour.MATCH_CONSTRAINT) {
                    resolveDimension(i, constraintAnchor2);
                }
                DependencyNode dependencyNode = this.dimension;
                if (!dependencyNode.resolved) {
                    return;
                }
                if (dependencyNode.value == constraintAnchor2) {
                    this.start.resolve(margin);
                    this.end.resolve(constraintAnchor);
                    return;
                }
                constraintAnchor2 = this.widget;
                if (i == 0) {
                    constraintAnchor2 = constraintAnchor2.getHorizontalBiasPercent();
                } else {
                    constraintAnchor2 = constraintAnchor2.getVerticalBiasPercent();
                }
                if (dependency == target) {
                    margin = dependency.value;
                    constraintAnchor = target.value;
                    constraintAnchor2 = 1056964608;
                }
                this.start.resolve((int) ((((float) margin) + 1056964608) + (((float) ((constraintAnchor - margin) - this.dimension.value)) * constraintAnchor2)));
                this.end.resolve(this.start.value + this.dimension.value);
            }
        }
    }

    private void resolveDimension(int i, int i2) {
        int i3 = this.matchConstraintsType;
        if (i3 == 0) {
            this.dimension.resolve(getLimitedDimension(i2, i));
        } else if (i3 == 1) {
            this.dimension.resolve(Math.min(getLimitedDimension(this.dimension.wrapValue, i), i2));
        } else if (i3 == 2) {
            i2 = this.widget.getParent();
            if (i2 != 0) {
                i2 = i == 0 ? i2.horizontalRun : i2.verticalRun;
                if (i2.dimension.resolved) {
                    r0 = this.widget;
                    this.dimension.resolve(getLimitedDimension((int) ((((float) i2.dimension.value) * (i == 0 ? r0.mMatchConstraintPercentWidth : r0.mMatchConstraintPercentHeight)) + 1056964608), i));
                }
            }
        } else if (i3 == 3) {
            r0 = this.widget;
            WidgetRun widgetRun = r0.horizontalRun;
            DimensionBehaviour dimensionBehaviour = widgetRun.dimensionBehavior;
            DimensionBehaviour dimensionBehaviour2 = DimensionBehaviour.MATCH_CONSTRAINT;
            if (dimensionBehaviour == dimensionBehaviour2 && widgetRun.matchConstraintsType == 3) {
                WidgetRun widgetRun2 = r0.verticalRun;
                if (widgetRun2.dimensionBehavior == dimensionBehaviour2 && widgetRun2.matchConstraintsType == 3) {
                    return;
                }
            }
            i2 = this.widget;
            i2 = i == 0 ? i2.verticalRun : i2.horizontalRun;
            if (i2.dimension.resolved) {
                float dimensionRatio = this.widget.getDimensionRatio();
                if (i == 1) {
                    i = (int) ((((float) i2.dimension.value) / dimensionRatio) + 1056964608);
                } else {
                    i = (int) ((dimensionRatio * ((float) i2.dimension.value)) + 0.5f);
                }
                this.dimension.resolve(i);
            }
        }
    }

    protected final int getLimitedDimension(int i, int i2) {
        int i3;
        if (i2 == 0) {
            i2 = this.widget;
            i3 = i2.mMatchConstraintMaxWidth;
            i2 = Math.max(i2.mMatchConstraintMinWidth, i);
            if (i3 > 0) {
                i2 = Math.min(i3, i);
            }
            if (i2 == i) {
                return i;
            }
        } else {
            i2 = this.widget;
            i3 = i2.mMatchConstraintMaxHeight;
            i2 = Math.max(i2.mMatchConstraintMinHeight, i);
            if (i3 > 0) {
                i2 = Math.min(i3, i);
            }
            if (i2 == i) {
                return i;
            }
        }
        return i2;
    }

    protected final DependencyNode getTarget(ConstraintAnchor constraintAnchor, int i) {
        ConstraintAnchor constraintAnchor2 = constraintAnchor.mTarget;
        DependencyNode dependencyNode = null;
        if (constraintAnchor2 == null) {
            return null;
        }
        ConstraintWidget constraintWidget = constraintAnchor2.mOwner;
        i = i == 0 ? constraintWidget.horizontalRun : constraintWidget.verticalRun;
        constraintAnchor = AnonymousClass1.$SwitchMap$androidx$constraintlayout$solver$widgets$ConstraintAnchor$Type[constraintAnchor.mTarget.mType.ordinal()];
        if (constraintAnchor != 1) {
            if (constraintAnchor != 2) {
                if (constraintAnchor != 3) {
                    if (constraintAnchor != 5) {
                        return dependencyNode;
                    }
                }
            }
            dependencyNode = i.end;
            return dependencyNode;
        }
        dependencyNode = i.start;
        return dependencyNode;
    }

    protected final void addTarget(DependencyNode dependencyNode, DependencyNode dependencyNode2, int i) {
        dependencyNode.targets.add(dependencyNode2);
        dependencyNode.margin = i;
        dependencyNode2.dependencies.add(dependencyNode);
    }

    protected final void addTarget(DependencyNode dependencyNode, DependencyNode dependencyNode2, int i, DimensionDependency dimensionDependency) {
        dependencyNode.targets.add(dependencyNode2);
        dependencyNode.targets.add(this.dimension);
        dependencyNode.marginFactor = i;
        dependencyNode.marginDependency = dimensionDependency;
        dependencyNode2.dependencies.add(dependencyNode);
        dimensionDependency.dependencies.add(dependencyNode);
    }

    public long getWrapDimension() {
        DependencyNode dependencyNode = this.dimension;
        return dependencyNode.resolved ? (long) dependencyNode.value : 0;
    }

    public boolean isResolved() {
        return this.resolved;
    }
}
