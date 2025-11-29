package tencent.p488p;

/* renamed from: tencent.p.c0 */
/* loaded from: classes.dex */
public class RtlSpacingHelper {

    /* renamed from: a */
    public int f16662a = 0;

    /* renamed from: b */
    public int f16663b = 0;

    /* renamed from: c */
    public int f16664c = Integer.MIN_VALUE;

    /* renamed from: d */
    public int f16665d = Integer.MIN_VALUE;

    /* renamed from: e */
    public int f16666e = 0;

    /* renamed from: f */
    public int f16667f = 0;

    /* renamed from: g */
    public boolean f16668g = false;

    /* renamed from: h */
    public boolean f16669h = false;

    /* renamed from: a */
    public void m5214a(int i, int i2) {
        this.f16664c = i;
        this.f16665d = i2;
        this.f16669h = true;
        if (this.f16668g) {
            if (i2 != Integer.MIN_VALUE) {
                this.f16662a = i2;
            }
            if (i != Integer.MIN_VALUE) {
                this.f16663b = i;
                return;
            }
            return;
        }
        if (i != Integer.MIN_VALUE) {
            this.f16662a = i;
        }
        if (i2 != Integer.MIN_VALUE) {
            this.f16663b = i2;
        }
    }
}
