package androidx.constraintlayout.solver.widgets.analyzer;

import androidx.constraintlayout.solver.widgets.ConstraintAnchor;
import androidx.constraintlayout.solver.widgets.ConstraintAnchor.Type;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import androidx.constraintlayout.solver.widgets.ConstraintWidget.DimensionBehaviour;
import androidx.constraintlayout.solver.widgets.Helper;

public class HorizontalWidgetRun extends WidgetRun {
    private static int[] tempDimensions = new int[2];

    /* renamed from: androidx.constraintlayout.solver.widgets.analyzer.HorizontalWidgetRun$1 */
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
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.solver.widgets.analyzer.HorizontalWidgetRun.1.<clinit>():void");
        }
    }

    public HorizontalWidgetRun(ConstraintWidget constraintWidget) {
        super(constraintWidget);
        this.start.type = Type.LEFT;
        this.end.type = Type.RIGHT;
        this.orientation = null;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("HorizontalRun ");
        stringBuilder.append(this.widget.getDebugName());
        return stringBuilder.toString();
    }

    void clear() {
        this.runGroup = null;
        this.start.clear();
        this.end.clear();
        this.dimension.clear();
        this.resolved = false;
    }

    void reset() {
        this.resolved = false;
        this.start.clear();
        this.start.resolved = false;
        this.end.clear();
        this.end.resolved = false;
        this.dimension.resolved = false;
    }

    boolean supportsWrapComputation() {
        if (this.dimensionBehavior != DimensionBehaviour.MATCH_CONSTRAINT || this.widget.mMatchConstraintDefaultWidth == 0) {
            return true;
        }
        return false;
    }

    void apply() {
        ConstraintAnchor[] constraintAnchorArr;
        DependencyNode target;
        ConstraintWidget constraintWidget = this.widget;
        if (constraintWidget.measured) {
            this.dimension.resolve(constraintWidget.getWidth());
        }
        if (!this.dimension.resolved) {
            this.dimensionBehavior = this.widget.getHorizontalDimensionBehaviour();
            DimensionBehaviour dimensionBehaviour = this.dimensionBehavior;
            if (dimensionBehaviour != DimensionBehaviour.MATCH_CONSTRAINT) {
                if (dimensionBehaviour == DimensionBehaviour.MATCH_PARENT) {
                    constraintWidget = this.widget.getParent();
                    if ((constraintWidget != null && constraintWidget.getHorizontalDimensionBehaviour() == DimensionBehaviour.FIXED) || constraintWidget.getHorizontalDimensionBehaviour() == DimensionBehaviour.MATCH_PARENT) {
                        int width = (constraintWidget.getWidth() - this.widget.mLeft.getMargin()) - this.widget.mRight.getMargin();
                        addTarget(this.start, constraintWidget.horizontalRun.start, this.widget.mLeft.getMargin());
                        addTarget(this.end, constraintWidget.horizontalRun.end, -this.widget.mRight.getMargin());
                        this.dimension.resolve(width);
                        return;
                    }
                }
                if (this.dimensionBehavior == DimensionBehaviour.FIXED) {
                    this.dimension.resolve(this.widget.getWidth());
                }
            }
        } else if (this.dimensionBehavior == DimensionBehaviour.MATCH_PARENT) {
            constraintWidget = this.widget.getParent();
            if ((constraintWidget != null && constraintWidget.getHorizontalDimensionBehaviour() == DimensionBehaviour.FIXED) || constraintWidget.getHorizontalDimensionBehaviour() == DimensionBehaviour.MATCH_PARENT) {
                addTarget(this.start, constraintWidget.horizontalRun.start, this.widget.mLeft.getMargin());
                addTarget(this.end, constraintWidget.horizontalRun.end, -this.widget.mRight.getMargin());
                return;
            }
        }
        if (this.dimension.resolved) {
            constraintWidget = this.widget;
            if (constraintWidget.measured) {
                constraintAnchorArr = constraintWidget.mListAnchors;
                if (constraintAnchorArr[0].mTarget == null || constraintAnchorArr[1].mTarget == null) {
                    constraintWidget = this.widget;
                    constraintAnchorArr = constraintWidget.mListAnchors;
                    if (constraintAnchorArr[0].mTarget != null) {
                        target = getTarget(constraintAnchorArr[0]);
                        if (target != null) {
                            addTarget(this.start, target, this.widget.mListAnchors[0].getMargin());
                            addTarget(this.end, this.start, this.dimension.value);
                        }
                    } else if (constraintAnchorArr[1].mTarget != null) {
                        target = getTarget(constraintAnchorArr[1]);
                        if (target != null) {
                            addTarget(this.end, target, -this.widget.mListAnchors[1].getMargin());
                            addTarget(this.start, this.end, -this.dimension.value);
                        }
                    } else if (!((constraintWidget instanceof Helper) || constraintWidget.getParent() == null || this.widget.getAnchor(Type.CENTER).mTarget != null)) {
                        addTarget(this.start, this.widget.getParent().horizontalRun.start, this.widget.getX());
                        addTarget(this.end, this.start, this.dimension.value);
                    }
                }
                if (constraintWidget.isInHorizontalChain()) {
                    this.start.margin = this.widget.mListAnchors[0].getMargin();
                    this.end.margin = -this.widget.mListAnchors[1].getMargin();
                } else {
                    target = getTarget(this.widget.mListAnchors[0]);
                    if (target != null) {
                        addTarget(this.start, target, this.widget.mListAnchors[0].getMargin());
                    }
                    target = getTarget(this.widget.mListAnchors[1]);
                    if (target != null) {
                        addTarget(this.end, target, -this.widget.mListAnchors[1].getMargin());
                    }
                    this.start.delegateToWidgetRun = true;
                    this.end.delegateToWidgetRun = true;
                }
            }
        }
        if (this.dimensionBehavior == DimensionBehaviour.MATCH_CONSTRAINT) {
            constraintWidget = this.widget;
            int i = constraintWidget.mMatchConstraintDefaultWidth;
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
                if (constraintWidget.mMatchConstraintDefaultHeight == 3) {
                    this.start.updateDelegate = this;
                    this.end.updateDelegate = this;
                    WidgetRun widgetRun = constraintWidget.verticalRun;
                    widgetRun.start.updateDelegate = this;
                    widgetRun.end.updateDelegate = this;
                    this.dimension.updateDelegate = this;
                    if (constraintWidget.isInVerticalChain()) {
                        this.dimension.targets.add(this.widget.verticalRun.dimension);
                        this.widget.verticalRun.dimension.dependencies.add(this.dimension);
                        WidgetRun widgetRun2 = this.widget.verticalRun;
                        widgetRun2.dimension.updateDelegate = this;
                        this.dimension.targets.add(widgetRun2.start);
                        this.dimension.targets.add(this.widget.verticalRun.end);
                        this.widget.verticalRun.start.dependencies.add(this.dimension);
                        this.widget.verticalRun.end.dependencies.add(this.dimension);
                    } else if (this.widget.isInHorizontalChain()) {
                        this.widget.verticalRun.dimension.targets.add(this.dimension);
                        this.dimension.dependencies.add(this.widget.verticalRun.dimension);
                    } else {
                        this.widget.verticalRun.dimension.targets.add(this.dimension);
                    }
                } else {
                    target = constraintWidget.verticalRun.dimension;
                    this.dimension.targets.add(target);
                    target.dependencies.add(this.dimension);
                    this.widget.verticalRun.start.dependencies.add(this.dimension);
                    this.widget.verticalRun.end.dependencies.add(this.dimension);
                    target = this.dimension;
                    target.delegateToWidgetRun = true;
                    target.dependencies.add(this.start);
                    this.dimension.dependencies.add(this.end);
                    this.start.targets.add(this.dimension);
                    this.end.targets.add(this.dimension);
                }
            }
        }
        constraintWidget = this.widget;
        constraintAnchorArr = constraintWidget.mListAnchors;
        if (constraintAnchorArr[0].mTarget == null || constraintAnchorArr[1].mTarget == null) {
            constraintWidget = this.widget;
            constraintAnchorArr = constraintWidget.mListAnchors;
            if (constraintAnchorArr[0].mTarget != null) {
                target = getTarget(constraintAnchorArr[0]);
                if (target != null) {
                    addTarget(this.start, target, this.widget.mListAnchors[0].getMargin());
                    addTarget(this.end, this.start, 1, this.dimension);
                }
            } else if (constraintAnchorArr[1].mTarget != null) {
                target = getTarget(constraintAnchorArr[1]);
                if (target != null) {
                    addTarget(this.end, target, -this.widget.mListAnchors[1].getMargin());
                    addTarget(this.start, this.end, -1, this.dimension);
                }
            } else if (!((constraintWidget instanceof Helper) || constraintWidget.getParent() == null)) {
                addTarget(this.start, this.widget.getParent().horizontalRun.start, this.widget.getX());
                addTarget(this.end, this.start, 1, this.dimension);
            }
        }
        if (constraintWidget.isInHorizontalChain()) {
            this.start.margin = this.widget.mListAnchors[0].getMargin();
            this.end.margin = -this.widget.mListAnchors[1].getMargin();
        } else {
            target = getTarget(this.widget.mListAnchors[0]);
            DependencyNode target2 = getTarget(this.widget.mListAnchors[1]);
            target.addDependency(this);
            target2.addDependency(this);
            this.mRunType = RunType.CENTER;
        }
    }

    private void computeInsetRatio(int[] iArr, int i, int i2, int i3, int i4, float f, int i5) {
        i2 -= i;
        i4 -= i3;
        if (i5 == -1) {
            i = (int) ((((float) i4) * f) + 1056964608);
            int i6 = (int) ((((float) i2) / f) + 1056964608);
            if (i <= i2 && i4 <= i4) {
                iArr[0] = i;
                iArr[1] = i4;
            } else if (i2 <= i2 && i6 <= i4) {
                iArr[0] = i2;
                iArr[1] = i6;
            }
        } else if (i5 == 0) {
            iArr[0] = (int) ((((float) i4) * f) + 1056964608);
            iArr[1] = i4;
        } else if (i5 == 1) {
            i = (int) ((((float) i2) * f) + 1056964608);
            iArr[0] = i2;
            iArr[1] = i;
        }
    }

    public void update(Dependency dependency) {
        int i;
        DependencyNode dependencyNode;
        int i2;
        DependencyNode dependencyNode2;
        int i3;
        int i4 = AnonymousClass1.$SwitchMap$androidx$constraintlayout$solver$widgets$analyzer$WidgetRun$RunType[this.mRunType.ordinal()];
        Dependency dependency2;
        if (i4 == 1) {
            dependency2 = dependency;
            updateRunStart(dependency);
        } else if (i4 == 2) {
            dependency2 = dependency;
            updateRunEnd(dependency);
        } else if (i4 == 3) {
            ConstraintWidget constraintWidget = r8.widget;
            updateRunCenter(dependency, constraintWidget.mLeft, constraintWidget.mRight, 0);
            return;
        }
        if (!r8.dimension.resolved && r8.dimensionBehavior == DimensionBehaviour.MATCH_CONSTRAINT) {
            constraintWidget = r8.widget;
            i = constraintWidget.mMatchConstraintDefaultWidth;
            if (i == 2) {
                constraintWidget = constraintWidget.getParent();
                if (constraintWidget != null) {
                    dependencyNode = constraintWidget.horizontalRun.dimension;
                    if (dependencyNode.resolved) {
                        r8.dimension.resolve((int) ((((float) dependencyNode.value) * r8.widget.mMatchConstraintPercentWidth) + 0.5f));
                    }
                }
            } else if (i == 3) {
                float dimensionRatio;
                i2 = constraintWidget.mMatchConstraintDefaultHeight;
                if (i2 != 0) {
                    if (i2 != 3) {
                        float f;
                        i4 = constraintWidget.getDimensionRatioSide();
                        if (i4 == -1) {
                            constraintWidget = r8.widget;
                            f = (float) constraintWidget.verticalRun.dimension.value;
                            dimensionRatio = constraintWidget.getDimensionRatio();
                        } else if (i4 == 0) {
                            constraintWidget = r8.widget;
                            f = ((float) constraintWidget.verticalRun.dimension.value) / constraintWidget.getDimensionRatio();
                            i4 = (int) (f + 0.5f);
                            r8.dimension.resolve(i4);
                        } else if (i4 != 1) {
                            i4 = 0;
                            r8.dimension.resolve(i4);
                        } else {
                            constraintWidget = r8.widget;
                            f = (float) constraintWidget.verticalRun.dimension.value;
                            dimensionRatio = constraintWidget.getDimensionRatio();
                        }
                        f *= dimensionRatio;
                        i4 = (int) (f + 0.5f);
                        r8.dimension.resolve(i4);
                    }
                }
                constraintWidget = r8.widget;
                WidgetRun widgetRun = constraintWidget.verticalRun;
                DependencyNode dependencyNode3 = widgetRun.start;
                DependencyNode dependencyNode4 = widgetRun.end;
                Object obj = constraintWidget.mLeft.mTarget != null ? 1 : null;
                Object obj2 = r8.widget.mTop.mTarget != null ? 1 : null;
                Object obj3 = r8.widget.mRight.mTarget != null ? 1 : null;
                Object obj4 = r8.widget.mBottom.mTarget != null ? 1 : null;
                int dimensionRatioSide = r8.widget.getDimensionRatioSide();
                if (obj != null && obj2 != null && obj3 != null && obj4 != null) {
                    float dimensionRatio2 = r8.widget.getDimensionRatio();
                    if (dependencyNode3.resolved && dependencyNode4.resolved) {
                        dependencyNode = r8.start;
                        if (dependencyNode.readyToSolve) {
                            if (r8.end.readyToSolve) {
                                computeInsetRatio(tempDimensions, ((DependencyNode) dependencyNode.targets.get(0)).value + r8.start.margin, ((DependencyNode) r8.end.targets.get(0)).value - r8.end.margin, dependencyNode3.value + dependencyNode3.margin, dependencyNode4.value - dependencyNode4.margin, dimensionRatio2, dimensionRatioSide);
                                r8.dimension.resolve(tempDimensions[0]);
                                r8.widget.verticalRun.dimension.resolve(tempDimensions[1]);
                            }
                        }
                        return;
                    }
                    dependencyNode = r8.start;
                    if (dependencyNode.resolved) {
                        dependencyNode2 = r8.end;
                        if (dependencyNode2.resolved) {
                            if (dependencyNode3.readyToSolve) {
                                if (dependencyNode4.readyToSolve) {
                                    computeInsetRatio(tempDimensions, dependencyNode.value + dependencyNode.margin, dependencyNode2.value - dependencyNode2.margin, ((DependencyNode) dependencyNode3.targets.get(0)).value + dependencyNode3.margin, ((DependencyNode) dependencyNode4.targets.get(0)).value - dependencyNode4.margin, dimensionRatio2, dimensionRatioSide);
                                    r8.dimension.resolve(tempDimensions[0]);
                                    r8.widget.verticalRun.dimension.resolve(tempDimensions[1]);
                                }
                            }
                            return;
                        }
                    }
                    dependencyNode = r8.start;
                    if (dependencyNode.readyToSolve && r8.end.readyToSolve && dependencyNode3.readyToSolve) {
                        if (dependencyNode4.readyToSolve) {
                            computeInsetRatio(tempDimensions, ((DependencyNode) dependencyNode.targets.get(0)).value + r8.start.margin, ((DependencyNode) r8.end.targets.get(0)).value - r8.end.margin, ((DependencyNode) dependencyNode3.targets.get(0)).value + dependencyNode3.margin, ((DependencyNode) dependencyNode4.targets.get(0)).value - dependencyNode4.margin, dimensionRatio2, dimensionRatioSide);
                            r8.dimension.resolve(tempDimensions[0]);
                            r8.widget.verticalRun.dimension.resolve(tempDimensions[1]);
                        }
                    }
                    return;
                } else if (obj != null && obj3 != null) {
                    if (r8.start.readyToSolve) {
                        if (r8.end.readyToSolve) {
                            dimensionRatio = r8.widget.getDimensionRatio();
                            i2 = ((DependencyNode) r8.start.targets.get(0)).value + r8.start.margin;
                            i3 = ((DependencyNode) r8.end.targets.get(0)).value - r8.end.margin;
                            if (dimensionRatioSide == -1 || dimensionRatioSide == 0) {
                                i2 = getLimitedDimension(i3 - i2, 0);
                                i3 = (int) ((((float) i2) * dimensionRatio) + 0.5f);
                                i = getLimitedDimension(i3, 1);
                                if (i3 != i) {
                                    i2 = (int) ((((float) i) / dimensionRatio) + 0.5f);
                                }
                                r8.dimension.resolve(i2);
                                r8.widget.verticalRun.dimension.resolve(i);
                            } else if (dimensionRatioSide == 1) {
                                i2 = getLimitedDimension(i3 - i2, 0);
                                i3 = (int) ((((float) i2) / dimensionRatio) + 0.5f);
                                i = getLimitedDimension(i3, 1);
                                if (i3 != i) {
                                    i2 = (int) ((((float) i) * dimensionRatio) + 0.5f);
                                }
                                r8.dimension.resolve(i2);
                                r8.widget.verticalRun.dimension.resolve(i);
                            }
                        }
                    }
                    return;
                } else if (!(obj2 == null || obj4 == null)) {
                    if (dependencyNode3.readyToSolve) {
                        if (dependencyNode4.readyToSolve) {
                            dimensionRatio = r8.widget.getDimensionRatio();
                            i2 = ((DependencyNode) dependencyNode3.targets.get(0)).value + dependencyNode3.margin;
                            i3 = ((DependencyNode) dependencyNode4.targets.get(0)).value - dependencyNode4.margin;
                            if (dimensionRatioSide != -1) {
                                if (dimensionRatioSide == 0) {
                                    i2 = getLimitedDimension(i3 - i2, 1);
                                    i3 = (int) ((((float) i2) * dimensionRatio) + 0.5f);
                                    i = getLimitedDimension(i3, 0);
                                    if (i3 != i) {
                                        i2 = (int) ((((float) i) / dimensionRatio) + 0.5f);
                                    }
                                    r8.dimension.resolve(i);
                                    r8.widget.verticalRun.dimension.resolve(i2);
                                } else if (dimensionRatioSide != 1) {
                                }
                            }
                            i2 = getLimitedDimension(i3 - i2, 1);
                            i3 = (int) ((((float) i2) / dimensionRatio) + 0.5f);
                            i = getLimitedDimension(i3, 0);
                            if (i3 != i) {
                                i2 = (int) ((((float) i) * dimensionRatio) + 0.5f);
                            }
                            r8.dimension.resolve(i);
                            r8.widget.verticalRun.dimension.resolve(i2);
                        }
                    }
                    return;
                }
            }
        }
        dependencyNode = r8.start;
        if (dependencyNode.readyToSolve) {
            dependencyNode2 = r8.end;
            if (dependencyNode2.readyToSolve) {
                if (!dependencyNode.resolved || !dependencyNode2.resolved || !r8.dimension.resolved) {
                    if (!r8.dimension.resolved && r8.dimensionBehavior == DimensionBehaviour.MATCH_CONSTRAINT) {
                        constraintWidget = r8.widget;
                        if (constraintWidget.mMatchConstraintDefaultWidth == 0 && !constraintWidget.isInHorizontalChain()) {
                            dependencyNode2 = (DependencyNode) r8.end.targets.get(0);
                            i4 = ((DependencyNode) r8.start.targets.get(0)).value;
                            DependencyNode dependencyNode5 = r8.start;
                            i4 += dependencyNode5.margin;
                            i2 = dependencyNode2.value + r8.end.margin;
                            i = i2 - i4;
                            dependencyNode5.resolve(i4);
                            r8.end.resolve(i2);
                            r8.dimension.resolve(i);
                            return;
                        }
                    }
                    if (!r8.dimension.resolved && r8.dimensionBehavior == DimensionBehaviour.MATCH_CONSTRAINT && r8.matchConstraintsType == 1 && r8.start.targets.size() > 0 && r8.end.targets.size() > 0) {
                        i4 = Math.min((((DependencyNode) r8.end.targets.get(0)).value + r8.end.margin) - (((DependencyNode) r8.start.targets.get(0)).value + r8.start.margin), r8.dimension.wrapValue);
                        ConstraintWidget constraintWidget2 = r8.widget;
                        i3 = constraintWidget2.mMatchConstraintMaxWidth;
                        i4 = Math.max(constraintWidget2.mMatchConstraintMinWidth, i4);
                        if (i3 > 0) {
                            i4 = Math.min(i3, i4);
                        }
                        r8.dimension.resolve(i4);
                    }
                    if (r8.dimension.resolved) {
                        dependencyNode = (DependencyNode) r8.start.targets.get(0);
                        dependencyNode2 = (DependencyNode) r8.end.targets.get(0);
                        i3 = dependencyNode.value + r8.start.margin;
                        i = dependencyNode2.value + r8.end.margin;
                        float horizontalBiasPercent = r8.widget.getHorizontalBiasPercent();
                        if (dependencyNode == dependencyNode2) {
                            i3 = dependencyNode.value;
                            i = dependencyNode2.value;
                            horizontalBiasPercent = 0.5f;
                        }
                        r8.start.resolve((int) ((((float) i3) + 0.5f) + (((float) ((i - i3) - r8.dimension.value)) * horizontalBiasPercent)));
                        r8.end.resolve(r8.start.value + r8.dimension.value);
                    }
                }
            }
        }
    }

    public void applyToWidget() {
        DependencyNode dependencyNode = this.start;
        if (dependencyNode.resolved) {
            this.widget.setX(dependencyNode.value);
        }
    }
}
