package android.support.constraint.solver.state.helpers;

import android.support.constraint.solver.state.HelperReference;
import android.support.constraint.solver.state.State;
import android.support.constraint.solver.widgets.Barrier;
import android.support.constraint.solver.widgets.HelperWidget;

public class BarrierReference extends HelperReference {
    private Barrier mBarrierWidget;
    private State.Direction mDirection;
    private int mMargin;

    public BarrierReference(State state) {
        super(state, State.Helper.BARRIER);
    }

    public void setBarrierDirection(State.Direction direction) {
        this.mDirection = direction;
    }

    public void margin(Object obj) {
        margin(this.mState.convertDimension(obj));
    }

    public void margin(int i) {
        this.mMargin = i;
    }

    @Override // android.support.constraint.solver.state.HelperReference
    public HelperWidget getHelperWidget() {
        if (this.mBarrierWidget == null) {
            this.mBarrierWidget = new Barrier();
        }
        return this.mBarrierWidget;
    }

    @Override // android.support.constraint.solver.state.HelperReference
    public void apply() {
        getHelperWidget();
        int i = 0;
        switch (C00361.f26x83030585[this.mDirection.ordinal()]) {
            case 3:
            case 4:
                i = 1;
                break;
            case 5:
                i = 2;
                break;
            case 6:
                i = 3;
                break;
        }
        this.mBarrierWidget.setBarrierType(i);
        this.mBarrierWidget.setMargin(this.mMargin);
    }

    /* renamed from: android.support.constraint.solver.state.helpers.BarrierReference$1 */
    static /* synthetic */ class C00361 {

        /* renamed from: $SwitchMap$android$support$constraint$solver$state$State$Direction */
        static final /* synthetic */ int[] f26x83030585 = new int[State.Direction.values().length];

        /* JADX WARNING: Can't wrap try/catch for region: R(12:0|1|2|3|4|5|6|7|8|9|10|(3:11|12|14)) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x0040 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0014 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001f */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x002a */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0035 */
        static {
            f26x83030585[State.Direction.LEFT.ordinal()] = 1;
            f26x83030585[State.Direction.START.ordinal()] = 2;
            f26x83030585[State.Direction.RIGHT.ordinal()] = 3;
            f26x83030585[State.Direction.END.ordinal()] = 4;
            f26x83030585[State.Direction.TOP.ordinal()] = 5;
            try {
                f26x83030585[State.Direction.BOTTOM.ordinal()] = 6;
            } catch (NoSuchFieldError unused) {
            }
        }
    }
}
