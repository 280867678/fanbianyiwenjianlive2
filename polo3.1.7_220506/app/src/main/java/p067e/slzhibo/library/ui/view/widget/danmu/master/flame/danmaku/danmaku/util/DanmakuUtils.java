package p067e.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.util;

import android.text.TextUtils;
import p067e.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.AbsDisplayer;
import p067e.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.BaseDanmaku;
import p067e.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.IDisplayer;
import p067e.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.android.DrawingCache;
import p067e.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.model.android.DrawingCacheHolder;

/* renamed from: e.t.a.h.f.k.n.a.a.a.b.d.a */
/* loaded from: classes2.dex */
public class DanmakuUtils {
    /* renamed from: a */
    public static int m2244a(int i, int i2, int i3) {
        return i * i2 * i3;
    }

    /* renamed from: a */
    public static boolean m2238a(IDisplayer mVar, BaseDanmaku dVar, BaseDanmaku dVar2, long j, long j2) {
        int k = dVar.mo2420k();
        if (k != dVar2.mo2420k() || dVar.m2454q()) {
            return false;
        }
        long a = dVar2.m2474a() - dVar.m2474a();
        if (a <= 0) {
            return true;
        }
        if (Math.abs(a) >= j || dVar.m2452t() || dVar2.m2452t()) {
            return false;
        }
        return k == 5 || k == 4 || m2239a(mVar, dVar, dVar2, j2) || m2239a(mVar, dVar, dVar2, dVar.m2474a() + dVar.m2462e());
    }

    /* renamed from: b */
    public static final boolean m2237b(BaseDanmaku dVar, BaseDanmaku dVar2) {
        if (dVar == dVar2) {
            return false;
        }
        CharSequence charSequence = dVar.f19324c;
        CharSequence charSequence2 = dVar2.f19324c;
        if (charSequence == charSequence2) {
            return true;
        }
        return charSequence != null && charSequence.equals(charSequence2);
    }

    /* renamed from: a */
    public static boolean m2239a(IDisplayer mVar, BaseDanmaku dVar, BaseDanmaku dVar2, long j) {
        float[] a = dVar.mo2428a(mVar, j);
        float[] a2 = dVar2.mo2428a(mVar, j);
        if (a == null || a2 == null) {
            return false;
        }
        return m2243a(dVar.mo2420k(), dVar2.mo2420k(), a, a2);
    }

    /* renamed from: a */
    public static boolean m2243a(int i, int i2, float[] fArr, float[] fArr2) {
        if (i != i2) {
            return false;
        }
        return i == 1 ? fArr2[0] < fArr[2] : i == 6 && fArr2[2] > fArr[0];
    }

    /* renamed from: a */
    public static DrawingCache m2241a(BaseDanmaku dVar, IDisplayer mVar, DrawingCache fVar, int i) {
        if (fVar == null) {
            fVar = new DrawingCache();
        }
        fVar.m2326a((int) Math.ceil(dVar.f19336o), (int) Math.ceil(dVar.f19337p), mVar.mo2384e(), false, i);
        DrawingCacheHolder gVar = fVar.get();
        if (gVar != null) {
            ((AbsDisplayer) mVar).mo2400a(dVar, gVar.f19483a, 0.0f, 0.0f, true);
            if (mVar.isHardwareAccelerated()) {
                gVar.m2318a(mVar.getWidth(), mVar.getHeight(), mVar.mo2380h(), mVar.mo2386d());
            }
        }
        return fVar;
    }

    /* renamed from: a */
    public static final int m2242a(BaseDanmaku dVar, BaseDanmaku dVar2) {
        if (dVar == dVar2) {
            return 0;
        }
        if (dVar == null) {
            return -1;
        }
        if (dVar2 == null) {
            return 1;
        }
        long h = dVar.m2461h() - dVar2.m2461h();
        if (h > 0) {
            return 1;
        }
        if (h < 0) {
            return -1;
        }
        int i = dVar.f19339r - dVar2.f19339r;
        if (i != 0) {
            return i < 0 ? -1 : 1;
        }
        return dVar.hashCode() - dVar.hashCode();
    }

    /* renamed from: a */
    public static void m2240a(BaseDanmaku dVar, CharSequence charSequence) {
        dVar.f19324c = charSequence;
        if (!TextUtils.isEmpty(charSequence) && charSequence.toString().contains("/n")) {
            String[] split = String.valueOf(dVar.f19324c).split("/n", -1);
            if (split.length > 1) {
                dVar.f19325d = split;
            }
        }
    }
}
