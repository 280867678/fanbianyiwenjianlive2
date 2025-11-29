package tencent.p467o9;

/* renamed from: tencent.o9.h0 */
/* loaded from: classes.dex */
public enum DeliveryMechanism {
    DEVELOPER(1),
    USER_SIDELOAD(2),
    TEST_DISTRIBUTION(3),
    APP_STORE(4);
    

    /* renamed from: id */
    private final int f16259id;

    DeliveryMechanism(int i) {
        this.f16259id = i;
    }

    /* renamed from: a */
    public int m5418a() {
        return this.f16259id;
    }

    @Override // java.lang.Enum
    public String toString() {
        return Integer.toString(this.f16259id);
    }
}
