package p067e.p170j.p171a.p172a;

import android.os.Handler;
import android.support.annotation.Nullable;
import p067e.p170j.p171a.p172a.p174i0.AudioRendererEventListener;
import p067e.p170j.p171a.p172a.p176k0.DrmSessionManager;
import p067e.p170j.p171a.p172a.p176k0.FrameworkMediaCrypto;
import p067e.p170j.p171a.p172a.p190o0.MetadataOutput;
import p067e.p170j.p171a.p172a.p205s0.TextOutput;
import p067e.p170j.p171a.p172a.p220x0.VideoRendererEventListener;

/* renamed from: e.j.a.a.d0 */
/* loaded from: classes.dex */
public interface RenderersFactory {
    /* renamed from: a */
    Renderer[] mo8687a(Handler handler, VideoRendererEventListener oVar, AudioRendererEventListener lVar, TextOutput jVar, MetadataOutput dVar, @Nullable DrmSessionManager<FrameworkMediaCrypto> jVar2);
}
