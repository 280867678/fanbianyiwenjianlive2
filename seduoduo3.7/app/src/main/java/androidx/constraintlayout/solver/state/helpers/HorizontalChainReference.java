package androidx.constraintlayout.solver.state.helpers;

import androidx.constraintlayout.solver.state.State;

/* loaded from: classes.dex */
public class HorizontalChainReference extends ChainReference {

    /* renamed from: androidx.constraintlayout.solver.state.helpers.HorizontalChainReference$1 */
    /* loaded from: classes.dex */
    static /* synthetic */ class C02061 {

        /* renamed from: a */
        public static final /* synthetic */ int[] f2283a = new int[State.Chain.values().length];

        static {
            try {
                f2283a[State.Chain.SPREAD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f2283a[State.Chain.SPREAD_INSIDE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f2283a[State.Chain.PACKED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }
}
