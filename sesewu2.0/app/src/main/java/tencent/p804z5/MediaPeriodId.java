package tencent.p804z5;

/* renamed from: tencent.z5.c0 */
/* loaded from: classes.dex */
public class MediaPeriodId {

    /* renamed from: a */
    public final Object f26999a;

    /* renamed from: b */
    public final int f27000b;

    /* renamed from: c */
    public final int f27001c;

    /* renamed from: d */
    public final long f27002d;

    /* renamed from: e */
    public final int f27003e;

    public MediaPeriodId(MediaPeriodId c0Var) {
        this.f26999a = c0Var.f26999a;
        this.f27000b = c0Var.f27000b;
        this.f27001c = c0Var.f27001c;
        this.f27002d = c0Var.f27002d;
        this.f27003e = c0Var.f27003e;
    }

    /* renamed from: a */
    public boolean m361a() {
        return this.f27000b != -1;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MediaPeriodId)) {
            return false;
        }
        MediaPeriodId c0Var = (MediaPeriodId) obj;
        return this.f26999a.equals(c0Var.f26999a) && this.f27000b == c0Var.f27000b && this.f27001c == c0Var.f27001c && this.f27002d == c0Var.f27002d && this.f27003e == c0Var.f27003e;
    }

    public int hashCode() {
        return ((((((((this.f26999a.hashCode() + 527) * 31) + this.f27000b) * 31) + this.f27001c) * 31) + ((int) this.f27002d)) * 31) + this.f27003e;
    }

    public MediaPeriodId(Object obj) {
        this.f26999a = obj;
        this.f27000b = -1;
        this.f27001c = -1;
        this.f27002d = -1L;
        this.f27003e = -1;
    }

    public MediaPeriodId(Object obj, int i, int i2, long j) {
        this.f26999a = obj;
        this.f27000b = i;
        this.f27001c = i2;
        this.f27002d = j;
        this.f27003e = -1;
    }

    public MediaPeriodId(Object obj, int i, int i2, long j, int i3) {
        this.f26999a = obj;
        this.f27000b = i;
        this.f27001c = i2;
        this.f27002d = j;
        this.f27003e = i3;
    }

    public MediaPeriodId(Object obj, long j, int i) {
        this.f26999a = obj;
        this.f27000b = -1;
        this.f27001c = -1;
        this.f27002d = j;
        this.f27003e = i;
    }
}
