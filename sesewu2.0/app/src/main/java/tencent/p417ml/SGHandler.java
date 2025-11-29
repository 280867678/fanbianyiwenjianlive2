package tencent.p417ml;

import tencent.p127dc.C1517b0;
import tencent.p127dc.C1530g0;
import tencent.p127dc.C1550q0;
import tencent.p127dc.C1562w0;
import tencent.p542qm.EnumC4689a;
import tencent.p703vs.C5964j;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* renamed from: tencent.ml.i */
/* loaded from: classes.dex */
public final class SGHandler {

    /* renamed from: a */
    public static final SGHandler f13909a = null;

    /* renamed from: b */
    public static EnumC4689a f13910b = EnumC4689a.SG;

    /* compiled from: SGHandler.kt */
    /* renamed from: tencent.ml.i$a */
    /* loaded from: classes.dex */
    public /* synthetic */ class C3278a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f13911a;

        static {
            EnumC4689a.values();
            int[] iArr = new int[79];
            EnumC4689a aVar = EnumC4689a.XRK;
            iArr[28] = 1;
            EnumC4689a aVar2 = EnumC4689a.QK;
            iArr[30] = 2;
            EnumC4689a aVar3 = EnumC4689a.YTB;
            iArr[33] = 3;
            f13911a = iArr;
        }
    }

    /* renamed from: a */
    public static final String m7004a() {
        int ordinal = f13910b.ordinal();
        if (ordinal == 28) {
            String str = C1550q0.f7691b;
            C5964j.m2154d(str, "IMAGE_URL");
            return str;
        } else if (ordinal == 30) {
            String str2 = C1517b0.f7528b;
            C5964j.m2154d(str2, "IMAGE_URL");
            return str2;
        } else if (ordinal != 33) {
            String str3 = C1530g0.f7580b;
            C5964j.m2154d(str3, "IMAGE_URL");
            return str3;
        } else {
            String str4 = C1562w0.f7772b;
            C5964j.m2154d(str4, "IMAGE_URL");
            return str4;
        }
    }

    /* renamed from: b */
    public static final String m7003b(String str) {
        C5964j.m2153e(str, IjkMediaPlayer.OnNativeInvokeListener.ARG_URL);
        if (str.length() == 0) {
            return str;
        }
        if (C3278a.f13911a[f13910b.ordinal()] == 3) {
            return C5964j.m2149i(C1562w0.f7773c, str);
        }
        return C5964j.m2149i(C1517b0.f7529c, str);
    }
}
