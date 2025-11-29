package androidx.constraintlayout.solver.widgets.analyzer;

import androidx.constraintlayout.solver.widgets.ConstraintAnchor;
import androidx.constraintlayout.solver.widgets.ConstraintAnchor.Type;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import androidx.constraintlayout.solver.widgets.ConstraintWidget.DimensionBehaviour;
import androidx.constraintlayout.solver.widgets.Helper;

public class VerticalWidgetRun extends WidgetRun {
    public DependencyNode baseline;
    DimensionDependency baselineDimension;

    /* renamed from: androidx.constraintlayout.solver.widgets.analyzer.VerticalWidgetRun$1 */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$androidx$constraintlayout$solver$widgets$analyzer$WidgetRun$RunType = new int[RunType.values().length];

        static {
            /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
            /*
            r0 = androidx.constraintlayout.solver.widgets.analyzer.WidgetRun.RunType.values();
            r0 = r0.length;
            r0 = new int[r0];
            $SwitchMap$androidx$constraintlayout$solver$widgets$analyzer$WidgetRun$RunType = r0;
            r0 = $SwitchMap$androidx$constraintlayout$solver$widgets$analyzer$WidgetRun$RunType;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r1 = androidx.constraintlayout.solver.widgets.analyzer.WidgetRun.RunType.START;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0014 }
            r2 = 1;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0014 }
        L_0x0014:
            r0 = $SwitchMap$androidx$constraintlayout$solver$widgets$analyzer$WidgetRun$RunType;	 Catch:{ NoSuchFieldError -> 0x001f }
            r1 = androidx.constraintlayout.solver.widgets.analyzer.WidgetRun.RunType.END;	 Catch:{ NoSuchFieldError -> 0x001f }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x001f }
            r2 = 2;	 Catch:{ NoSuchFieldError -> 0x001f }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x001f }
        L_0x001f:
            r0 = $SwitchMap$androidx$constraintlayout$solver$widgets$analyzer$WidgetRun$RunType;	 Catch:{ NoSuchFieldError -> 0x002a }
            r1 = androidx.constraintlayout.solver.widgets.analyzer.WidgetRun.RunType.CENTER;	 Catch:{ NoSuchFieldError -> 0x002a }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x002a }
            r2 = 3;	 Catch:{ NoSuchFieldError -> 0x002a }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x002a }
        L_0x002a:
            return;
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.solver.widgets.analyzer.VerticalWidgetRun.1.<clinit>():void");
        }
    }

    public VerticalWidgetRun(ConstraintWidget constraintWidget) {
        super(constraintWidget);
        this.baseline = new DependencyNode(this);
        this.baselineDimension = null;
        this.start.type = Type.TOP;
        this.end.type = Type.BOTTOM;
        this.baseline.type = Type.BASELINE;
        this.orientation = 1;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("VerticalRun ");
        stringBuilder.append(this.widget.getDebugName());
        return stringBuilder.toString();
    }

    void clear() {
        this.runGroup = null;
        this.start.clear();
        this.end.clear();
        this.baseline.clear();
        this.dimension.clear();
        this.resolved = false;
    }

    void reset() {
        this.resolved = false;
        this.start.clear();
        this.start.resolved = false;
        this.end.clear();
        this.end.resolved = false;
        this.baseline.clear();
        this.baseline.resolved = false;
        this.dimension.resolved = false;
    }

    boolean supportsWrapComputation() {
        if (this.dimensionBehavior != DimensionBehaviour.MATCH_CONSTRAINT || this.widget.mMatchConstraintDefaultHeight == 0) {
            return true;
        }
        return false;
    }

    public void update(Dependency dependency) {
        int i = AnonymousClass1.$SwitchMap$androidx$constraintlayout$solver$widgets$analyzer$WidgetRun$RunType[this.mRunType.ordinal()];
        if (i == 1) {
            updateRunStart(dependency);
        } else if (i == 2) {
            updateRunEnd(dependency);
        } else if (i == 3) {
            ConstraintWidget constraintWidget = this.widget;
            updateRunCenter(dependency, constraintWidget.mTop, constraintWidget.mBottom, 1);
            return;
        }
        dependency = this.dimension;
        if (dependency.readyToSolve && dependency.resolved == null && this.dimensionBehavior == DimensionBehaviour.MATCH_CONSTRAINT) {
            dependency = this.widget;
            i = dependency.mMatchConstraintDefaultHeight;
            if (i == 2) {
                dependency = dependency.getParent();
                if (dependency != null) {
                    dependency = dependency.verticalRun.dimension;
                    if (dependency.resolved) {
                        this.dimension.resolve((int) ((((float) dependency.value) * this.widget.mMatchConstraintPercentHeight) + 1056964608));
                    }
                }
            } else if (i == 3) {
                if (dependency.horizontalRun.dimension.resolved) {
                    float f;
                    dependency = dependency.getDimensionRatioSide();
                    if (dependency == -1) {
                        dependency = this.widget;
                        f = (float) dependency.horizontalRun.dimension.value;
                        dependency = dependency.getDimensionRatio();
                    } else if (dependency == null) {
                        dependency = this.widget;
                        f = ((float) dependency.horizontalRun.dimension.value) * dependency.getDimensionRatio();
                        dependency = (int) (f + 0.5f);
                        this.dimension.resolve(dependency);
                    } else if (dependency != 1) {
                        dependency = null;
                        this.dimension.resolve(dependency);
                    } else {
                        dependency = this.widget;
                        f = (float) dependency.horizontalRun.dimension.value;
                        dependency = dependency.getDimensionRatio();
                    }
                    f /= dependency;
                    dependency = (int) (f + 0.5f);
                    this.dimension.resolve(dependency);
                }
            }
        }
        dependency = this.start;
        if (dependency.readyToSolve) {
            DependencyNode dependencyNode = this.end;
            if (dependencyNode.readyToSolve) {
                if (dependency.resolved == null || dependencyNode.resolved == null || this.dimension.resolved == null) {
                    int i2;
                    int i3;
                    if (this.dimension.resolved == null && this.dimensionBehavior == DimensionBehaviour.MATCH_CONSTRAINT) {
                        dependency = this.widget;
                        if (dependency.mMatchConstraintDefaultWidth == 0 && dependency.isInVerticalChain() == null) {
                            dependencyNode = (DependencyNode) this.end.targets.get(0);
                            dependency = ((DependencyNode) this.start.targets.get(0)).value;
                            DependencyNode dependencyNode2 = this.start;
                            dependency += dependencyNode2.margin;
                            i = dependencyNode.value + this.end.margin;
                            i2 = i - dependency;
                            dependencyNode2.resolve(dependency);
                            this.end.resolve(i);
                            this.dimension.resolve(i2);
                            return;
                        }
                    }
                    if (this.dimension.resolved == null && this.dimensionBehavior == DimensionBehaviour.MATCH_CONSTRAINT && this.matchConstraintsType == 1 && this.start.targets.size() > null && this.end.targets.size() > null) {
                        dependency = ((DependencyNode) this.start.targets.get(0)).value + this.start.margin;
                        i = (((DependencyNode) this.end.targets.get(0)).value + this.end.margin) - dependency;
                        dependency = this.dimension;
                        i3 = dependency.wrapValue;
                        if (i < i3) {
                            dependency.resolve(i);
                        } else {
                            dependency.resolve(i3);
                        }
                    }
                    if (this.dimension.resolved != null && this.start.targets.size() > null && this.end.targets.size() > null) {
                        DependencyNode dependencyNode3 = (DependencyNode) this.start.targets.get(0);
                        dependencyNode = (DependencyNode) this.end.targets.get(0);
                        i3 = dependencyNode3.value + this.start.margin;
                        i2 = dependencyNode.value + this.end.margin;
                        float verticalBiasPercent = this.widget.getVerticalBiasPercent();
                        if (dependencyNode3 == dependencyNode) {
                            i3 = dependencyNode3.value;
                            i2 = dependencyNode.value;
                            verticalBiasPercent = 0.5f;
                        }
                        this.start.resolve((int) ((((float) i3) + 0.5f) + (((float) ((i2 - i3) - this.dimension.value)) * verticalBiasPercent)));
                        this.end.resolve(this.start.value + this.dimension.value);
                    }
                }
            }
        }
    }

    void apply() {
        ConstraintAnchor[] constraintAnchorArr;
        DependencyNode target;
        ConstraintWidget constraintWidget = this.widget;
        if (constraintWidget.measured) {
            this.dimension.resolve(constraintWidget.getHeight());
        }
        if (!this.dimension.resolved) {
            this.dimensionBehavior = this.widget.getVerticalDimensionBehaviour();
            if (this.widget.hasBaseline()) {
                this.baselineDimension = new BaselineDimensionDependency(this);
            }
            DimensionBehaviour dimensionBehaviour = this.dimensionBehavior;
            if (dimensionBehaviour != DimensionBehaviour.MATCH_CONSTRAINT) {
                if (dimensionBehaviour == DimensionBehaviour.MATCH_PARENT) {
                    constraintWidget = this.widget.getParent();
                    if (constraintWidget != null && constraintWidget.getVerticalDimensionBehaviour() == DimensionBehaviour.FIXED) {
                        int height = (constraintWidget.getHeight() - this.widget.mTop.getMargin()) - this.widget.mBottom.getMargin();
                        addTarget(this.start, constraintWidget.verticalRun.start, this.widget.mTop.getMargin());
                        addTarget(this.end, constraintWidget.verticalRun.end, -this.widget.mBottom.getMargin());
                        this.dimension.resolve(height);
                        return;
                    }
                }
                if (this.dimensionBehavior == DimensionBehaviour.FIXED) {
                    this.dimension.resolve(this.widget.getHeight());
                }
            }
        } else if (this.dimensionBehavior == DimensionBehaviour.MATCH_PARENT) {
            constraintWidget = this.widget.getParent();
            if (constraintWidget != null && constraintWidget.getVerticalDimensionBehaviour() == DimensionBehaviour.FIXED) {
                addTarget(this.start, constraintWidget.verticalRun.start, this.widget.mTop.getMargin());
                addTarget(this.end, constraintWidget.verticalRun.end, -this.widget.mBottom.getMargin());
                return;
            }
        }
        if (this.dimension.resolved) {
            constraintWidget = this.widget;
            if (constraintWidget.measured) {
                constraintAnchorArr = constraintWidget.mListAnchors;
                if (constraintAnchorArr[2].mTarget == null || constraintAnchorArr[3].mTarget == null) {
                    constraintWidget = this.widget;
                    ConstraintAnchor[] constraintAnchorArr2 = constraintWidget.mListAnchors;
                    if (constraintAnchorArr2[2].mTarget != null) {
                        target = getTarget(constraintAnchorArr2[2]);
                        if (target != null) {
                            addTarget(this.start, target, this.widget.mListAnchors[2].getMargin());
                            addTarget(this.end, this.start, this.dimension.value);
                            if (this.widget.hasBaseline()) {
                                addTarget(this.baseline, this.start, this.widget.getBaselineDistance());
                            }
                        }
                    } else if (constraintAnchorArr2[3].mTarget != null) {
                        target = getTarget(constraintAnchorArr2[3]);
                        if (target != null) {
                            addTarget(this.end, target, -this.widget.mListAnchors[3].getMargin());
                            addTarget(this.start, this.end, -this.dimension.value);
                        }
                        if (this.widget.hasBaseline()) {
                            addTarget(this.baseline, this.start, this.widget.getBaselineDistance());
                        }
                    } else if (constraintAnchorArr2[4].mTarget != null) {
                        target = getTarget(constraintAnchorArr2[4]);
                        if (target != null) {
                            addTarget(this.baseline, target, 0);
                            addTarget(this.start, this.baseline, -this.widget.getBaselineDistance());
                            addTarget(this.end, this.start, this.dimension.value);
                        }
                    } else if (!((constraintWidget instanceof Helper) || constraintWidget.getParent() == null || this.widget.getAnchor(Type.CENTER).mTarget != null)) {
                        addTarget(this.start, this.widget.getParent().verticalRun.start, this.widget.getY());
                        addTarget(this.end, this.start, this.dimension.value);
                        if (this.widget.hasBaseline()) {
                            addTarget(this.baseline, this.start, this.widget.getBaselineDistance());
                        }
                    }
                }
                if (constraintWidget.isInVerticalChain()) {
                    this.start.margin = this.widget.mListAnchors[2].getMargin();
                    this.end.margin = -this.widget.mListAnchors[3].getMargin();
                } else {
                    target = getTarget(this.widget.mListAnchors[2]);
                    if (target != null) {
                        addTarget(this.start, target, this.widget.mListAnchors[2].getMargin());
                    }
                    target = getTarget(this.widget.mListAnchors[3]);
                    if (target != null) {
                        addTarget(this.end, target, -this.widget.mListAnchors[3].getMargin());
                    }
                    this.start.delegateToWidgetRun = true;
                    this.end.delegateToWidgetRun = true;
                }
                if (this.widget.hasBaseline()) {
                    addTarget(this.baseline, this.start, this.widget.getBaselineDistance());
                }
            }
        }
        if (this.dimension.resolved || this.dimensionBehavior != DimensionBehaviour.MATCH_CONSTRAINT) {
            this.dimension.addDependency(this);
        } else {
            constraintWidget = this.widget;
            int i = constraintWidget.mMatchConstraintDefaultHeight;
            if (i == 2) {
                constraintWidget = constraintWidget.getParent();
                if (constraintWidget != null) {
                    target = constraintWidget.verticalRun.dimension;
                    this.dimension.targets.add(target);
                    target.dependencies.add(this.dimension);
                    target = this.dimension;
                    target.delegateToWidgetRun = true;
                    target.dependencies.add(this.start);
                    this.dimension.dependencies.add(this.end);
                }
            } else if (i == 3) {
                if (!constraintWidget.isInVerticalChain()) {
                    constraintWidget = this.widget;
                    if (constraintWidget.mMatchConstraintDefaultWidth != 3) {
                        target = constraintWidget.horizontalRun.dimension;
                        this.dimension.targets.add(target);
                        target.dependencies.add(this.dimension);
                        target = this.dimension;
                        target.delegateToWidgetRun = true;
                        target.dependencies.add(this.start);
                        this.dimension.dependencies.add(this.end);
                    }
                }
            }
        }
        constraintWidget = this.widget;
        constraintAnchorArr = constraintWidget.mListAnchors;
        if (constraintAnchorArr[2].mTarget == null || constraintAnchorArr[3].mTarget == null) {
            constraintWidget = this.widget;
            constraintAnchorArr = constraintWidget.mListAnchors;
            WidgetRun widgetRun;
            if (constraintAnchorArr[2].mTarget != null) {
                target = getTarget(constraintAnchorArr[2]);
                if (target != null) {
                    addTarget(this.start, target, this.widget.mListAnchors[2].getMargin());
                    addTarget(this.end, this.start, 1, this.dimension);
                    if (this.widget.hasBaseline()) {
                        addTarget(this.baseline, this.start, 1, this.baselineDimension);
                    }
                    if (this.dimensionBehavior == DimensionBehaviour.MATCH_CONSTRAINT && this.widget.getDimensionRatio() > 0.0f) {
                        widgetRun = this.widget.horizontalRun;
                        if (widgetRun.dimensionBehavior == DimensionBehaviour.MATCH_CONSTRAINT) {
                            widgetRun.dimension.dependencies.add(this.dimension);
                            this.dimension.targets.add(this.widget.horizontalRun.dimension);
                            this.dimension.updateDelegate = this;
                        }
                    }
                }
            } else if (constraintAnchorArr[3].mTarget != null) {
                target = getTarget(constraintAnchorArr[3]);
                if (target != null) {
                    addTarget(this.end, target, -this.widget.mListAnchors[3].getMargin());
                    addTarget(this.start, this.end, -1, this.dimension);
                    if (this.widget.hasBaseline()) {
                        addTarget(this.baseline, this.start, 1, this.baselineDimension);
                    }
                }
            } else if (constraintAnchorArr[4].mTarget != null) {
                target = getTarget(constraintAnchorArr[4]);
                if (target != null) {
                    addTarget(this.baseline, target, 0);
                    addTarget(this.start, this.baseline, -1, this.baselineDimension);
                    addTarget(this.end, this.start, 1, this.dimension);
                }
            } else if (!((constraintWidget instanceof Helper) || constraintWidget.getParent() == null)) {
                addTarget(this.start, this.widget.getParent().verticalRun.start, this.widget.getY());
                addTarget(this.end, this.start, 1, this.dimension);
                if (this.widget.hasBaseline()) {
                    addTarget(this.baseline, this.start, 1, this.baselineDimension);
                }
                if (this.dimensionBehavior == DimensionBehaviour.MATCH_CONSTRAINT && this.widget.getDimensionRatio() > 0.0f) {
                    widgetRun = this.widget.horizontalRun;
                    if (widgetRun.dimensionBehavior == DimensionBehaviour.MATCH_CONSTRAINT) {
                        widgetRun.dimension.dependencies.add(this.dimension);
                        this.dimension.targets.add(this.widget.horizontalRun.dimension);
                        this.dimension.updateDelegate = this;
                    }
                }
            }
        } else {
            if (constraintWidget.isInVerticalChain()) {
                this.start.margin = this.widget.mListAnchors[2].getMargin();
                this.end.margin = -this.widget.mListAnchors[3].getMargin();
            } else {
                target = getTarget(this.widget.mListAnchors[2]);
                DependencyNode target2 = getTarget(this.widget.mListAnchors[3]);
                target.addDependency(this);
                target2.addDependency(this);
                this.mRunType = RunType.CENTER;
            }
            if (this.widget.hasBaseline()) {
                addTarget(this.baseline, this.start, 1, this.baselineDimension);
            }
        }
        if (this.dimension.targets.size() == 0) {
            this.dimension.readyToSolve = true;
        }
    }

    public void applyToWidget() {
        DependencyNode dependencyNode = this.start;
        if (dependencyNode.resolved) {
            this.widget.setY(dependencyNode.value);
        }
    }
}
