package p063c.p120j.p184b.p186b;

import java.util.Collection;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;
import p063c.p120j.p184b.p185a.C2669g;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: c.j.b.b.i */
/* loaded from: classes.dex */
public final class C2725i {
    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static StringBuilder m17289a(int i) {
        C2723h.m17295b(i, "size");
        return new StringBuilder((int) Math.min(i * 8, (long) IjkMediaMeta.AV_CH_STEREO_RIGHT));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static boolean m17288b(Collection<?> collection, @NullableDecl Object obj) {
        C2669g.m17393i(collection);
        try {
            return collection.contains(obj);
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }
}
