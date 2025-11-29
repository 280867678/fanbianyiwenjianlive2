package androidx.constraintlayout.solver.state;

import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import androidx.constraintlayout.solver.widgets.ConstraintWidget.DimensionBehaviour;

public class Dimension {
    public static final Object FIXED_DIMENSION = new Object();
    public static final Object PARENT_DIMENSION = new Object();
    public static final Object PERCENT_DIMENSION = new Object();
    public static final Object SPREAD_DIMENSION = new Object();
    public static final Object WRAP_DIMENSION = new Object();
    private final int WRAP_CONTENT = -2;
    Object mInitialValue = WRAP_DIMENSION;
    boolean mIsSuggested = false;
    int mMax = Integer.MAX_VALUE;
    int mMin = 0;
    float mPercent = 1.0f;
    float mRatio = 1.0f;
    int mValue = 0;

    public enum Type {
        FIXED,
        WRAP,
        MATCH_PARENT,
        MATCH_CONSTRAINT
    }

    public Dimension ratio(float f) {
        return this;
    }

    private Dimension() {
    }

    private Dimension(Object obj) {
        this.mInitialValue = obj;
    }

    public static Dimension Suggested(int i) {
        Dimension dimension = new Dimension();
        dimension.suggested(i);
        return dimension;
    }

    public static Dimension Suggested(Object obj) {
        Dimension dimension = new Dimension();
        dimension.suggested(obj);
        return dimension;
    }

    public static Dimension Fixed(int i) {
        Dimension dimension = new Dimension(FIXED_DIMENSION);
        dimension.fixed(i);
        return dimension;
    }

    public static Dimension Fixed(Object obj) {
        Dimension dimension = new Dimension(FIXED_DIMENSION);
        dimension.fixed(obj);
        return dimension;
    }

    public static Dimension Percent(Object obj, float f) {
        Dimension dimension = new Dimension(PERCENT_DIMENSION);
        dimension.percent(obj, f);
        return dimension;
    }

    public static Dimension Parent() {
        return new Dimension(PARENT_DIMENSION);
    }

    public static Dimension Wrap() {
        return new Dimension(WRAP_DIMENSION);
    }

    public static Dimension Spread() {
        return new Dimension(SPREAD_DIMENSION);
    }

    public Dimension percent(Object obj, float f) {
        this.mPercent = f;
        return this;
    }

    public Dimension min(int i) {
        if (i >= 0) {
            this.mMin = i;
        }
        return this;
    }

    public Dimension min(Object obj) {
        if (obj == WRAP_DIMENSION) {
            this.mMin = -2;
        }
        return this;
    }

    public Dimension max(int i) {
        if (this.mMax >= 0) {
            this.mMax = i;
        }
        return this;
    }

    public Dimension max(Object obj) {
        Object obj2 = WRAP_DIMENSION;
        if (obj == obj2 && this.mIsSuggested != null) {
            this.mInitialValue = obj2;
            this.mMax = Integer.MAX_VALUE;
        }
        return this;
    }

    public Dimension suggested(int i) {
        this.mIsSuggested = true;
        return this;
    }

    public Dimension suggested(Object obj) {
        this.mInitialValue = obj;
        this.mIsSuggested = true;
        return this;
    }

    public Dimension fixed(Object obj) {
        this.mInitialValue = obj;
        if (obj instanceof Integer) {
            this.mValue = ((Integer) obj).intValue();
            this.mInitialValue = null;
        }
        return this;
    }

    public Dimension fixed(int i) {
        this.mInitialValue = null;
        this.mValue = i;
        return this;
    }

    void setValue(int i) {
        this.mIsSuggested = false;
        this.mInitialValue = null;
        this.mValue = i;
    }

    int getValue() {
        return this.mValue;
    }

    void setRatio(float f) {
        this.mRatio = f;
    }

    float getRatio() {
        return this.mRatio;
    }

    public void apply(State state, ConstraintWidget constraintWidget, int i) {
        state = 2;
        if (i == 0) {
            if (this.mIsSuggested != 0) {
                constraintWidget.setHorizontalDimensionBehaviour(DimensionBehaviour.MATCH_CONSTRAINT);
                i = this.mInitialValue;
                if (i == WRAP_DIMENSION) {
                    state = true;
                } else if (i != PERCENT_DIMENSION) {
                    state = null;
                }
                constraintWidget.setHorizontalMatchStyle(state, this.mMin, this.mMax, this.mPercent);
                return;
            }
            state = this.mMin;
            if (state > null) {
                constraintWidget.setMinWidth(state);
            }
            state = this.mMax;
            if (state < 2147483647) {
                constraintWidget.setMaxWidth(state);
            }
            state = this.mInitialValue;
            if (state == WRAP_DIMENSION) {
                constraintWidget.setHorizontalDimensionBehaviour(DimensionBehaviour.WRAP_CONTENT);
            } else if (state == PARENT_DIMENSION) {
                constraintWidget.setHorizontalDimensionBehaviour(DimensionBehaviour.MATCH_PARENT);
            } else if (state == null) {
                constraintWidget.setHorizontalDimensionBehaviour(DimensionBehaviour.FIXED);
                constraintWidget.setWidth(this.mValue);
            }
        } else if (this.mIsSuggested != 0) {
            constraintWidget.setVerticalDimensionBehaviour(DimensionBehaviour.MATCH_CONSTRAINT);
            i = this.mInitialValue;
            if (i == WRAP_DIMENSION) {
                state = true;
            } else if (i != PERCENT_DIMENSION) {
                state = null;
            }
            constraintWidget.setVerticalMatchStyle(state, this.mMin, this.mMax, this.mPercent);
        } else {
            state = this.mMin;
            if (state > null) {
                constraintWidget.setMinHeight(state);
            }
            state = this.mMax;
            if (state < 2147483647) {
                constraintWidget.setMaxHeight(state);
            }
            state = this.mInitialValue;
            if (state == WRAP_DIMENSION) {
                constraintWidget.setVerticalDimensionBehaviour(DimensionBehaviour.WRAP_CONTENT);
            } else if (state == PARENT_DIMENSION) {
                constraintWidget.setVerticalDimensionBehaviour(DimensionBehaviour.MATCH_PARENT);
            } else if (state == null) {
                constraintWidget.setVerticalDimensionBehaviour(DimensionBehaviour.FIXED);
                constraintWidget.setHeight(this.mValue);
            }
        }
    }
}
