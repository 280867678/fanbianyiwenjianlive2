package kotlin.jvm.internal;

/* renamed from: kotlin.jvm.internal.DoubleCompanionObject */
public final class PrimitiveCompanionObjects {
    public static final PrimitiveCompanionObjects INSTANCE = new PrimitiveCompanionObjects();
    private static final double NEGATIVE_INFINITY = NEGATIVE_INFINITY;

    private PrimitiveCompanionObjects() {
    }

    public final double getNEGATIVE_INFINITY() {
        return NEGATIVE_INFINITY;
    }
}
