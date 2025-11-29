package p063c.p118i.p182b.p184b;

import java.util.Collection;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;
import p063c.p118i.p182b.p183a.C2627g;
import p485tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: c.i.b.b.i */
/* loaded from: classes.dex */
public final class C2683i {
    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static StringBuilder m13196a(int i) {
        C2681h.m13190b(i, "size");
        return new StringBuilder((int) Math.min(i * 8, (long) IjkMediaMeta.AV_CH_STEREO_RIGHT));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static boolean m13197b(Collection<?> collection, @NullableDecl Object obj) {
        C2627g.m13062i(collection);
        try {
            return collection.contains(obj);
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }
}
