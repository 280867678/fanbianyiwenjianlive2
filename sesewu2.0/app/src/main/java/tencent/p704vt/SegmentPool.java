package tencent.p704vt;

import javax.annotation.Nullable;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: tencent.vt.v */
/* loaded from: classes.dex */
public final class SegmentPool {
    @Nullable

    /* renamed from: a */
    public static Segment f22830a;

    /* renamed from: b */
    public static long f22831b;

    /* renamed from: a */
    public static void m2058a(Segment uVar) {
        if (uVar.f22828f != null || uVar.f22829g != null) {
            throw new IllegalArgumentException();
        } else if (!uVar.f22826d) {
            synchronized (SegmentPool.class) {
                long j = f22831b + IjkMediaMeta.AV_CH_TOP_FRONT_CENTER;
                if (j <= IjkMediaMeta.AV_CH_TOP_BACK_CENTER) {
                    f22831b = j;
                    uVar.f22828f = f22830a;
                    uVar.f22825c = 0;
                    uVar.f22824b = 0;
                    f22830a = uVar;
                }
            }
        }
    }

    /* renamed from: b */
    public static Segment m2057b() {
        synchronized (SegmentPool.class) {
            Segment uVar = f22830a;
            if (uVar == null) {
                return new Segment();
            }
            f22830a = uVar.f22828f;
            uVar.f22828f = null;
            f22831b -= IjkMediaMeta.AV_CH_TOP_FRONT_CENTER;
            return uVar;
        }
    }
}
