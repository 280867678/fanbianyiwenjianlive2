package tencent.p774y6;

import java.util.ArrayList;
import java.util.Collections;

/* renamed from: tencent.y6.f0 */
/* loaded from: classes.dex */
public class SlidingPercentile {

    /* renamed from: h */
    public static final /* synthetic */ int f26296h = 0;

    /* renamed from: a */
    public final int f26297a;

    /* renamed from: e */
    public int f26301e;

    /* renamed from: f */
    public int f26302f;

    /* renamed from: g */
    public int f26303g;

    /* renamed from: c */
    public final C6947b[] f26299c = new C6947b[5];

    /* renamed from: b */
    public final ArrayList<C6947b> f26298b = new ArrayList<>();

    /* renamed from: d */
    public int f26300d = -1;

    /* compiled from: SlidingPercentile.java */
    /* renamed from: tencent.y6.f0$b */
    /* loaded from: classes.dex */
    public static class C6947b {

        /* renamed from: a */
        public int f26304a;

        /* renamed from: b */
        public int f26305b;

        /* renamed from: c */
        public float f26306c;

        public C6947b() {
        }

        public C6947b(C6946a aVar) {
        }
    }

    public SlidingPercentile(int i) {
        this.f26297a = i;
    }

    /* renamed from: a */
    public void m692a(int i, float f) {
        C6947b bVar;
        if (this.f26300d != 1) {
            Collections.sort(this.f26298b, C6943d.f26292a);
            this.f26300d = 1;
        }
        int i2 = this.f26303g;
        if (i2 > 0) {
            C6947b[] bVarArr = this.f26299c;
            int i3 = i2 - 1;
            this.f26303g = i3;
            bVar = bVarArr[i3];
        } else {
            bVar = new C6947b(null);
        }
        int i4 = this.f26301e;
        this.f26301e = i4 + 1;
        bVar.f26304a = i4;
        bVar.f26305b = i;
        bVar.f26306c = f;
        this.f26298b.add(bVar);
        this.f26302f += i;
        while (true) {
            int i5 = this.f26302f;
            int i6 = this.f26297a;
            if (i5 > i6) {
                int i7 = i5 - i6;
                C6947b bVar2 = this.f26298b.get(0);
                int i8 = bVar2.f26305b;
                if (i8 <= i7) {
                    this.f26302f -= i8;
                    this.f26298b.remove(0);
                    int i9 = this.f26303g;
                    if (i9 < 5) {
                        C6947b[] bVarArr2 = this.f26299c;
                        this.f26303g = i9 + 1;
                        bVarArr2[i9] = bVar2;
                    }
                } else {
                    bVar2.f26305b = i8 - i7;
                    this.f26302f -= i7;
                }
            } else {
                return;
            }
        }
    }

    /* renamed from: b */
    public float m691b(float f) {
        ArrayList<C6947b> arrayList;
        if (this.f26300d != 0) {
            Collections.sort(this.f26298b, C6944e.f26293a);
            this.f26300d = 0;
        }
        float f2 = f * this.f26302f;
        int i = 0;
        for (int i2 = 0; i2 < this.f26298b.size(); i2++) {
            C6947b bVar = this.f26298b.get(i2);
            i += bVar.f26305b;
            if (i >= f2) {
                return bVar.f26306c;
            }
        }
        if (this.f26298b.isEmpty()) {
            return Float.NaN;
        }
        return this.f26298b.get(arrayList.size() - 1).f26306c;
    }
}
