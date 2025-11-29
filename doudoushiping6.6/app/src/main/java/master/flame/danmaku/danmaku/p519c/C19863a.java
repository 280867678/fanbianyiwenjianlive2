package master.flame.danmaku.danmaku.p519c;

import android.text.TextUtils;
import master.flame.danmaku.danmaku.model.AbstractC19892b;
import master.flame.danmaku.danmaku.model.AbstractC19894d;
import master.flame.danmaku.danmaku.model.AbstractC19910n;
import master.flame.danmaku.danmaku.model.android.C19885f;
import master.flame.danmaku.danmaku.model.android.C19886g;

/* renamed from: master.flame.danmaku.danmaku.c.a */
/* loaded from: classes.dex */
public class C19863a {
    /* renamed from: a */
    public static int m9111a(int i, int i2, int i3) {
        return i * i2 * i3;
    }

    /* renamed from: a */
    public static boolean m9104a(AbstractC19910n nVar, AbstractC19894d dVar, AbstractC19894d dVar2, long j, long j2) {
        int o = dVar.mo8812o();
        if (o != dVar2.mo8812o() || dVar.m8907g()) {
            return false;
        }
        long s = dVar2.m8900s() - dVar.m8900s();
        if (s <= 0) {
            return true;
        }
        if (Math.abs(s) >= j || dVar.m8908f() || dVar2.m8908f()) {
            return false;
        }
        return o == 5 || o == 4 || m9105a(nVar, dVar, dVar2, j2) || m9105a(nVar, dVar, dVar2, dVar.m8900s() + dVar.m8925a());
    }

    /* renamed from: a */
    private static boolean m9105a(AbstractC19910n nVar, AbstractC19894d dVar, AbstractC19894d dVar2, long j) {
        float[] a = dVar.mo8820a(nVar, j);
        float[] a2 = dVar2.mo8820a(nVar, j);
        if (a == null || a2 == null) {
            return false;
        }
        return m9110a(dVar.mo8812o(), dVar2.mo8812o(), a, a2);
    }

    /* renamed from: a */
    private static boolean m9110a(int i, int i2, float[] fArr, float[] fArr2) {
        if (i != i2) {
            return false;
        }
        return i == 1 ? fArr2[0] < fArr[2] : i == 6 && fArr2[2] > fArr[0];
    }

    /* renamed from: a */
    public static C19885f m9107a(AbstractC19894d dVar, AbstractC19910n nVar, C19885f fVar, int i) {
        if (fVar == null) {
            fVar = new C19885f();
        }
        fVar.mo8834a((int) Math.ceil(dVar.f60899z), (int) Math.ceil(dVar.f60862A), nVar.mo8843h(), false, i);
        C19886g j = fVar.mo8833b();
        if (j != null) {
            ((AbstractC19892b) nVar).mo8930a(dVar, j.f60840a, 0.0f, 0.0f, true);
            if (nVar.mo8853b()) {
                j.m8952a(nVar.mo8846e(), nVar.mo8845f(), nVar.mo8839l(), nVar.mo8838m());
            }
        }
        return fVar;
    }

    /* renamed from: a */
    public static final boolean m9108a(AbstractC19894d dVar, AbstractC19894d dVar2) {
        if (dVar == dVar2) {
            return false;
        }
        if (dVar.f60886m == dVar2.f60886m) {
            return true;
        }
        return dVar.f60886m != null && dVar.f60886m.equals(dVar2.f60886m);
    }

    /* renamed from: b */
    public static final int m9103b(AbstractC19894d dVar, AbstractC19894d dVar2) {
        if (dVar == dVar2) {
            return 0;
        }
        if (dVar == null) {
            return -1;
        }
        if (dVar2 == null) {
            return 1;
        }
        long r = dVar.m8901r() - dVar2.m8901r();
        if (r > 0) {
            return 1;
        }
        if (r < 0) {
            return -1;
        }
        int i = dVar.f60864C - dVar2.f60864C;
        if (i != 0) {
            return i < 0 ? -1 : 1;
        }
        return dVar.hashCode() - dVar.hashCode();
    }

    /* renamed from: a */
    public static final boolean m9106a(AbstractC19910n nVar, AbstractC19894d dVar) {
        return nVar.mo8853b() && (dVar.f60899z > ((float) nVar.mo8839l()) || dVar.f60862A > ((float) nVar.mo8838m()));
    }

    /* renamed from: a */
    public static void m9109a(AbstractC19894d dVar, CharSequence charSequence) {
        dVar.f60886m = charSequence;
        if (!TextUtils.isEmpty(charSequence) && charSequence.toString().contains(AbstractC19894d.f60851a)) {
            String[] split = String.valueOf(dVar.f60886m).split(AbstractC19894d.f60851a, -1);
            if (split.length > 1) {
                dVar.f60887n = split;
            }
        }
    }
}
