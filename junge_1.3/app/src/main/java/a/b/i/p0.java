package a.b.i;

/* loaded from: classes.dex */
public class p0 {

    /* renamed from: a  reason: collision with root package name */
    public int f424a = 0;

    /* renamed from: b  reason: collision with root package name */
    public int f425b = 0;

    /* renamed from: c  reason: collision with root package name */
    public int f426c = Integer.MIN_VALUE;

    /* renamed from: d  reason: collision with root package name */
    public int f427d = Integer.MIN_VALUE;

    /* renamed from: e  reason: collision with root package name */
    public int f428e = 0;

    /* renamed from: f  reason: collision with root package name */
    public int f429f = 0;

    /* renamed from: g  reason: collision with root package name */
    public boolean f430g = false;
    public boolean h = false;

    public void a(int i, int i2) {
        this.f426c = i;
        this.f427d = i2;
        this.h = true;
        if (this.f430g) {
            if (i2 != Integer.MIN_VALUE) {
                this.f424a = i2;
            }
            if (i != Integer.MIN_VALUE) {
                this.f425b = i;
                return;
            }
            return;
        }
        if (i != Integer.MIN_VALUE) {
            this.f424a = i;
        }
        if (i2 != Integer.MIN_VALUE) {
            this.f425b = i2;
        }
    }
}
