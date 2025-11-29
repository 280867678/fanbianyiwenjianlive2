package tencent.p797yt;

/* renamed from: tencent.yt.k */
/* loaded from: classes.dex */
public class C7099k {

    /* renamed from: a */
    public int f26716a = 0;

    /* renamed from: b */
    public int f26717b = 0;

    /* renamed from: c */
    public int[] f26718c = new int[94];

    /* renamed from: d */
    public int[] f26719d = new int[94];

    /* renamed from: e */
    public float[] f26720e = new float[94];

    /* renamed from: f */
    public float[] f26721f = new float[94];

    public C7099k() {
        m483b();
    }

    /* renamed from: a */
    public float m484a(float[] fArr, float[] fArr2) {
        float f = 0.0f;
        for (int i = 0; i < 94; i++) {
            float f2 = fArr[i] - fArr2[i];
            f += f2 * f2;
        }
        return ((float) Math.sqrt(f)) / 94.0f;
    }

    /* renamed from: b */
    public void m483b() {
        this.f26716a = 0;
        this.f26717b = 0;
        for (int i = 0; i < 94; i++) {
            int[] iArr = this.f26718c;
            this.f26719d[i] = 0;
            iArr[i] = 0;
        }
    }
}
