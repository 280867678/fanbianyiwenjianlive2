package androidx.constraintlayout.solver.widgets;

import androidx.constraintlayout.solver.Cache;
import androidx.constraintlayout.solver.SolverVariable;
import java.util.HashMap;
import java.util.HashSet;

public class ConstraintAnchor {
    private static final boolean ALLOW_BINARY = false;
    private static final int UNSET_GONE_MARGIN = -1;
    int mGoneMargin = -1;
    public int mMargin = 0;
    public final ConstraintWidget mOwner;
    SolverVariable mSolverVariable;
    public ConstraintAnchor mTarget;
    public final Type mType;

    /* renamed from: androidx.constraintlayout.solver.widgets.ConstraintAnchor$1 */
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
            r1 = androidx.constraintlayout.solver.widgets.ConstraintAnchor.Type.CENTER;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0014 }
            r2 = 1;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0014 }
        L_0x0014:
            r0 = $SwitchMap$androidx$constraintlayout$solver$widgets$ConstraintAnchor$Type;	 Catch:{ NoSuchFieldError -> 0x001f }
            r1 = androidx.constraintlayout.solver.widgets.ConstraintAnchor.Type.LEFT;	 Catch:{ NoSuchFieldError -> 0x001f }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x001f }
            r2 = 2;	 Catch:{ NoSuchFieldError -> 0x001f }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x001f }
        L_0x001f:
            r0 = $SwitchMap$androidx$constraintlayout$solver$widgets$ConstraintAnchor$Type;	 Catch:{ NoSuchFieldError -> 0x002a }
            r1 = androidx.constraintlayout.solver.widgets.ConstraintAnchor.Type.RIGHT;	 Catch:{ NoSuchFieldError -> 0x002a }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x002a }
            r2 = 3;	 Catch:{ NoSuchFieldError -> 0x002a }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x002a }
        L_0x002a:
            r0 = $SwitchMap$androidx$constraintlayout$solver$widgets$ConstraintAnchor$Type;	 Catch:{ NoSuchFieldError -> 0x0035 }
            r1 = androidx.constraintlayout.solver.widgets.ConstraintAnchor.Type.TOP;	 Catch:{ NoSuchFieldError -> 0x0035 }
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
            r0 = $SwitchMap$androidx$constraintlayout$solver$widgets$ConstraintAnchor$Type;	 Catch:{ NoSuchFieldError -> 0x004b }
            r1 = androidx.constraintlayout.solver.widgets.ConstraintAnchor.Type.BASELINE;	 Catch:{ NoSuchFieldError -> 0x004b }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x004b }
            r2 = 6;	 Catch:{ NoSuchFieldError -> 0x004b }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x004b }
        L_0x004b:
            r0 = $SwitchMap$androidx$constraintlayout$solver$widgets$ConstraintAnchor$Type;	 Catch:{ NoSuchFieldError -> 0x0056 }
            r1 = androidx.constraintlayout.solver.widgets.ConstraintAnchor.Type.CENTER_X;	 Catch:{ NoSuchFieldError -> 0x0056 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0056 }
            r2 = 7;	 Catch:{ NoSuchFieldError -> 0x0056 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0056 }
        L_0x0056:
            r0 = $SwitchMap$androidx$constraintlayout$solver$widgets$ConstraintAnchor$Type;	 Catch:{ NoSuchFieldError -> 0x0062 }
            r1 = androidx.constraintlayout.solver.widgets.ConstraintAnchor.Type.CENTER_Y;	 Catch:{ NoSuchFieldError -> 0x0062 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0062 }
            r2 = 8;	 Catch:{ NoSuchFieldError -> 0x0062 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0062 }
        L_0x0062:
            r0 = $SwitchMap$androidx$constraintlayout$solver$widgets$ConstraintAnchor$Type;	 Catch:{ NoSuchFieldError -> 0x006e }
            r1 = androidx.constraintlayout.solver.widgets.ConstraintAnchor.Type.NONE;	 Catch:{ NoSuchFieldError -> 0x006e }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x006e }
            r2 = 9;	 Catch:{ NoSuchFieldError -> 0x006e }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x006e }
        L_0x006e:
            return;
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.solver.widgets.ConstraintAnchor.1.<clinit>():void");
        }
    }

    public enum Type {
        NONE,
        LEFT,
        TOP,
        RIGHT,
        BOTTOM,
        BASELINE,
        CENTER,
        CENTER_X,
        CENTER_Y
    }

    public void copyFrom(ConstraintAnchor constraintAnchor, HashMap<ConstraintWidget, ConstraintWidget> hashMap) {
        ConstraintAnchor constraintAnchor2 = constraintAnchor.mTarget;
        if (constraintAnchor2 != null) {
            this.mTarget = ((ConstraintWidget) hashMap.get(constraintAnchor.mTarget.mOwner)).getAnchor(constraintAnchor2.getType());
        } else {
            this.mTarget = null;
        }
        this.mMargin = constraintAnchor.mMargin;
        this.mGoneMargin = constraintAnchor.mGoneMargin;
    }

    public ConstraintAnchor(ConstraintWidget constraintWidget, Type type) {
        this.mOwner = constraintWidget;
        this.mType = type;
    }

    public SolverVariable getSolverVariable() {
        return this.mSolverVariable;
    }

    public void resetSolverVariable(Cache cache) {
        cache = this.mSolverVariable;
        if (cache == null) {
            this.mSolverVariable = new SolverVariable(androidx.constraintlayout.solver.SolverVariable.Type.UNRESTRICTED, null);
        } else {
            cache.reset();
        }
    }

    public ConstraintWidget getOwner() {
        return this.mOwner;
    }

    public Type getType() {
        return this.mType;
    }

    public int getMargin() {
        if (this.mOwner.getVisibility() == 8) {
            return 0;
        }
        if (this.mGoneMargin > -1) {
            ConstraintAnchor constraintAnchor = this.mTarget;
            if (constraintAnchor != null && constraintAnchor.mOwner.getVisibility() == 8) {
                return this.mGoneMargin;
            }
        }
        return this.mMargin;
    }

    public ConstraintAnchor getTarget() {
        return this.mTarget;
    }

    public void reset() {
        this.mTarget = null;
        this.mMargin = 0;
        this.mGoneMargin = -1;
    }

    public boolean connect(ConstraintAnchor constraintAnchor, int i, int i2, boolean z) {
        if (constraintAnchor == null) {
            this.mTarget = null;
            this.mMargin = 0;
            this.mGoneMargin = -1;
            return true;
        } else if (!z && !isValidConnection(constraintAnchor)) {
            return false;
        } else {
            this.mTarget = constraintAnchor;
            if (i > 0) {
                this.mMargin = i;
            } else {
                this.mMargin = 0;
            }
            this.mGoneMargin = i2;
            return true;
        }
    }

    public boolean connect(ConstraintAnchor constraintAnchor, int i) {
        return connect(constraintAnchor, i, -1, false);
    }

    public boolean isConnected() {
        return this.mTarget != null;
    }

    public boolean isValidConnection(ConstraintAnchor constraintAnchor) {
        boolean z = false;
        if (constraintAnchor == null) {
            return false;
        }
        Enum type = constraintAnchor.getType();
        Enum enumR = this.mType;
        if (type != enumR) {
            boolean z2;
            switch (AnonymousClass1.$SwitchMap$androidx$constraintlayout$solver$widgets$ConstraintAnchor$Type[enumR.ordinal()]) {
                case 1:
                    if (!(type == Type.BASELINE || type == Type.CENTER_X || type == Type.CENTER_Y)) {
                        z = true;
                    }
                    return z;
                case 2:
                case 3:
                    if (type != Type.LEFT) {
                        if (type != Type.RIGHT) {
                            z2 = false;
                            if ((constraintAnchor.getOwner() instanceof Guideline) != null) {
                                if (!z2) {
                                    if (type == Type.CENTER_X) {
                                        z2 = false;
                                    }
                                }
                                z2 = true;
                            }
                            return z2;
                        }
                    }
                    z2 = true;
                    if ((constraintAnchor.getOwner() instanceof Guideline) != null) {
                        if (z2) {
                            if (type == Type.CENTER_X) {
                                z2 = false;
                            }
                        }
                        z2 = true;
                    }
                    return z2;
                case 4:
                case 5:
                    if (type != Type.TOP) {
                        if (type != Type.BOTTOM) {
                            z2 = false;
                            if ((constraintAnchor.getOwner() instanceof Guideline) != null) {
                                if (!z2) {
                                    if (type == Type.CENTER_Y) {
                                        z2 = false;
                                    }
                                }
                                z2 = true;
                            }
                            return z2;
                        }
                    }
                    z2 = true;
                    if ((constraintAnchor.getOwner() instanceof Guideline) != null) {
                        if (z2) {
                            if (type == Type.CENTER_Y) {
                                z2 = false;
                            }
                        }
                        z2 = true;
                    }
                    return z2;
                case 6:
                case 7:
                case 8:
                case 9:
                    return false;
                default:
                    throw new AssertionError(this.mType.name());
            }
        } else if (enumR == Type.BASELINE && (constraintAnchor.getOwner().hasBaseline() == null || getOwner().hasBaseline() == null)) {
            return false;
        } else {
            return true;
        }
    }

    public boolean isSideAnchor() {
        switch (AnonymousClass1.$SwitchMap$androidx$constraintlayout$solver$widgets$ConstraintAnchor$Type[this.mType.ordinal()]) {
            case 1:
            case 6:
            case 7:
            case 8:
            case 9:
                return false;
            case 2:
            case 3:
            case 4:
            case 5:
                return true;
            default:
                throw new AssertionError(this.mType.name());
        }
    }

    public boolean isSimilarDimensionConnection(ConstraintAnchor constraintAnchor) {
        constraintAnchor = constraintAnchor.getType();
        ConstraintAnchor constraintAnchor2 = this.mType;
        boolean z = true;
        if (constraintAnchor == constraintAnchor2) {
            return true;
        }
        switch (AnonymousClass1.$SwitchMap$androidx$constraintlayout$solver$widgets$ConstraintAnchor$Type[constraintAnchor2.ordinal()]) {
            case 1:
                if (constraintAnchor == Type.BASELINE) {
                    z = false;
                }
                return z;
            case 2:
            case 3:
            case 7:
                if (!(constraintAnchor == Type.LEFT || constraintAnchor == Type.RIGHT)) {
                    if (constraintAnchor != Type.CENTER_X) {
                        z = false;
                    }
                }
                return z;
            case 4:
            case 5:
            case 6:
            case 8:
                if (!(constraintAnchor == Type.TOP || constraintAnchor == Type.BOTTOM || constraintAnchor == Type.CENTER_Y)) {
                    if (constraintAnchor != Type.BASELINE) {
                        z = false;
                    }
                }
                return z;
            case 9:
                return false;
            default:
                throw new AssertionError(this.mType.name());
        }
    }

    public void setMargin(int i) {
        if (isConnected()) {
            this.mMargin = i;
        }
    }

    public void setGoneMargin(int i) {
        if (isConnected()) {
            this.mGoneMargin = i;
        }
    }

    public boolean isVerticalAnchor() {
        switch (AnonymousClass1.$SwitchMap$androidx$constraintlayout$solver$widgets$ConstraintAnchor$Type[this.mType.ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 7:
                return false;
            case 4:
            case 5:
            case 6:
            case 8:
            case 9:
                return true;
            default:
                throw new AssertionError(this.mType.name());
        }
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.mOwner.getDebugName());
        stringBuilder.append(":");
        stringBuilder.append(this.mType.toString());
        return stringBuilder.toString();
    }

    public boolean isConnectionAllowed(ConstraintWidget constraintWidget, ConstraintAnchor constraintAnchor) {
        return isConnectionAllowed(constraintWidget);
    }

    public boolean isConnectionAllowed(ConstraintWidget constraintWidget) {
        if (isConnectionToMe(constraintWidget, new HashSet())) {
            return false;
        }
        ConstraintWidget parent = getOwner().getParent();
        if (parent == constraintWidget || constraintWidget.getParent() == parent) {
            return true;
        }
        return false;
    }

    private boolean isConnectionToMe(ConstraintWidget constraintWidget, HashSet<ConstraintWidget> hashSet) {
        if (hashSet.contains(constraintWidget)) {
            return false;
        }
        hashSet.add(constraintWidget);
        if (constraintWidget == getOwner()) {
            return true;
        }
        constraintWidget = constraintWidget.getAnchors();
        int size = constraintWidget.size();
        for (int i = 0; i < size; i++) {
            ConstraintAnchor constraintAnchor = (ConstraintAnchor) constraintWidget.get(i);
            if (constraintAnchor.isSimilarDimensionConnection(this) && constraintAnchor.isConnected() && isConnectionToMe(constraintAnchor.getTarget().getOwner(), hashSet)) {
                return true;
            }
        }
        return false;
    }

    public final ConstraintAnchor getOpposite() {
        switch (AnonymousClass1.$SwitchMap$androidx$constraintlayout$solver$widgets$ConstraintAnchor$Type[this.mType.ordinal()]) {
            case 1:
            case 6:
            case 7:
            case 8:
            case 9:
                return null;
            case 2:
                return this.mOwner.mRight;
            case 3:
                return this.mOwner.mLeft;
            case 4:
                return this.mOwner.mBottom;
            case 5:
                return this.mOwner.mTop;
            default:
                throw new AssertionError(this.mType.name());
        }
    }
}
