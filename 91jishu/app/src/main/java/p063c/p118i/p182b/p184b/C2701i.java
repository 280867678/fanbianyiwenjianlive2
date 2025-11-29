package p063c.p118i.p182b.p184b;

import java.util.Collection;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;
import p063c.p118i.p182b.p183a.C2645g;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: c.i.b.b.i */
/* loaded from: classes.dex */
public final class C2701i {
    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static StringBuilder m16282a(int i) {
        C2699h.m16288b(i, "size");
        return new StringBuilder((int) Math.min(i * 8, (long) IjkMediaMeta.AV_CH_STEREO_RIGHT));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static boolean m16281b(Collection<?> collection, @NullableDecl Object obj) {
        C2645g.m16386i(collection);
        try {
            return collection.contains(obj);
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }
}
