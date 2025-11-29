package e.a.a.d.e;

import android.text.TextUtils;
import com.yalantis.ucrop.view.CropImageView;
import e.a.a.d.b.b;
import e.a.a.d.b.d;
import e.a.a.d.b.n;
import e.a.a.d.b.s.g;
import e.a.a.d.b.s.h;

/* compiled from: DanmakuUtils.java */
/* loaded from: classes.dex */
public class a {
    public static int a(int i2, int i3, int i4) {
        return i2 * i3 * i4;
    }

    public static boolean a(n nVar, d dVar, d dVar2, long j2, long j3) {
        int k2 = dVar.k();
        if (k2 != dVar2.k() || dVar.q()) {
            return false;
        }
        long a2 = dVar2.a() - dVar.a();
        if (a2 <= 0) {
            return true;
        }
        if (Math.abs(a2) >= j2 || dVar.t() || dVar2.t()) {
            return false;
        }
        return k2 == 5 || k2 == 4 || a(nVar, dVar, dVar2, j3) || a(nVar, dVar, dVar2, dVar.a() + dVar.e());
    }

    public static final boolean b(d dVar, d dVar2) {
        if (dVar == dVar2) {
            return false;
        }
        CharSequence charSequence = dVar.f11211c;
        CharSequence charSequence2 = dVar2.f11211c;
        if (charSequence == charSequence2) {
            return true;
        }
        return charSequence != null && charSequence.equals(charSequence2);
    }

    private static boolean a(n nVar, d dVar, d dVar2, long j2) {
        float[] a2 = dVar.a(nVar, j2);
        float[] a3 = dVar2.a(nVar, j2);
        if (a2 == null || a3 == null) {
            return false;
        }
        return a(dVar.k(), dVar2.k(), a2, a3);
    }

    private static boolean a(int i2, int i3, float[] fArr, float[] fArr2) {
        if (i2 != i3) {
            return false;
        }
        return i2 == 1 ? fArr2[0] < fArr[2] : i2 == 6 && fArr2[2] > fArr[0];
    }

    public static g a(d dVar, n nVar, g gVar, int i2) {
        if (gVar == null) {
            gVar = new g();
        }
        gVar.a((int) Math.ceil(dVar.p), (int) Math.ceil(dVar.q), nVar.e(), false, i2);
        h hVar = gVar.get();
        if (hVar != null) {
            ((b) nVar).a(dVar, hVar.f11317a, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, true);
            if (nVar.isHardwareAccelerated()) {
                hVar.a(nVar.getWidth(), nVar.getHeight(), nVar.h(), nVar.d());
            }
        }
        return gVar;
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
        int i2 = dVar.s - dVar2.s;
        if (i2 != 0) {
            return i2 < 0 ? -1 : 1;
        }
        return dVar.hashCode() - dVar.hashCode();
    }

    public static final boolean a(n nVar, d dVar) {
        return nVar.isHardwareAccelerated() && (dVar.p > ((float) nVar.h()) || dVar.q > ((float) nVar.d()));
    }

    public static void a(d dVar, CharSequence charSequence) {
        dVar.f11211c = charSequence;
        if (!TextUtils.isEmpty(charSequence) && charSequence.toString().contains(d.DANMAKU_BR_CHAR)) {
            String[] split = String.valueOf(dVar.f11211c).split(d.DANMAKU_BR_CHAR, -1);
            if (split.length > 1) {
                dVar.f11212d = split;
            }
        }
    }
}
