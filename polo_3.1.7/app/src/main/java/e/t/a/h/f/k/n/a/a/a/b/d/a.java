package e.t.a.h.f.k.n.a.a.a.b.d;

import android.text.TextUtils;
import e.t.a.h.f.k.n.a.a.a.b.a.b;
import e.t.a.h.f.k.n.a.a.a.b.a.d;
import e.t.a.h.f.k.n.a.a.a.b.a.m;
import e.t.a.h.f.k.n.a.a.a.b.a.r.f;
import e.t.a.h.f.k.n.a.a.a.b.a.r.g;

/* compiled from: DanmakuUtils.java */
/* loaded from: classes2.dex */
public class a {
    public static int a(int i2, int i3, int i4) {
        return i2 * i3 * i4;
    }

    public static boolean a(m mVar, d dVar, d dVar2, long j, long j2) {
        int k = dVar.k();
        if (k != dVar2.k() || dVar.q()) {
            return false;
        }
        long a2 = dVar2.a() - dVar.a();
        if (a2 <= 0) {
            return true;
        }
        if (Math.abs(a2) >= j || dVar.t() || dVar2.t()) {
            return false;
        }
        return k == 5 || k == 4 || a(mVar, dVar, dVar2, j2) || a(mVar, dVar, dVar2, dVar.a() + dVar.e());
    }

    public static final boolean b(d dVar, d dVar2) {
        if (dVar == dVar2) {
            return false;
        }
        CharSequence charSequence = dVar.f13353c;
        CharSequence charSequence2 = dVar2.f13353c;
        if (charSequence == charSequence2) {
            return true;
        }
        return charSequence != null && charSequence.equals(charSequence2);
    }

    public static boolean a(m mVar, d dVar, d dVar2, long j) {
        float[] a2 = dVar.a(mVar, j);
        float[] a3 = dVar2.a(mVar, j);
        if (a2 == null || a3 == null) {
            return false;
        }
        return a(dVar.k(), dVar2.k(), a2, a3);
    }

    public static boolean a(int i2, int i3, float[] fArr, float[] fArr2) {
        if (i2 != i3) {
            return false;
        }
        return i2 == 1 ? fArr2[0] < fArr[2] : i2 == 6 && fArr2[2] > fArr[0];
    }

    public static f a(d dVar, m mVar, f fVar, int i2) {
        if (fVar == null) {
            fVar = new f();
        }
        fVar.a((int) Math.ceil(dVar.o), (int) Math.ceil(dVar.p), mVar.e(), false, i2);
        g gVar = fVar.get();
        if (gVar != null) {
            ((b) mVar).a(dVar, gVar.f13437a, 0.0f, 0.0f, true);
            if (mVar.isHardwareAccelerated()) {
                gVar.a(mVar.getWidth(), mVar.getHeight(), mVar.h(), mVar.d());
            }
        }
        return fVar;
    }

    public static final int a(d dVar, d dVar2) {
        if (dVar == dVar2) {
            return 0;
        }
        if (dVar == null) {
            return -1;
        }
        if (dVar2 == null) {
            return 1;
        }
        long h2 = dVar.h() - dVar2.h();
        if (h2 > 0) {
            return 1;
        }
        if (h2 < 0) {
            return -1;
        }
        int i2 = dVar.r - dVar2.r;
        if (i2 != 0) {
            return i2 < 0 ? -1 : 1;
        }
        return dVar.hashCode() - dVar.hashCode();
    }

    public static void a(d dVar, CharSequence charSequence) {
        dVar.f13353c = charSequence;
        if (!TextUtils.isEmpty(charSequence) && charSequence.toString().contains("/n")) {
            String[] split = String.valueOf(dVar.f13353c).split("/n", -1);
            if (split.length > 1) {
                dVar.f13354d = split;
            }
        }
    }
}
