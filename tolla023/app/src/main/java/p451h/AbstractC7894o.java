package p451h;

import java.util.List;
import p426f.p430s.C7512l;
import p426f.p440x.p442c.C7598g;
import p426f.p440x.p442c.C7603l;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* renamed from: h.o */
/* loaded from: classes2.dex */
public interface AbstractC7894o {

    /* renamed from: b */
    public static final C7895a f31010b = new C7895a(null);

    /* renamed from: a */
    public static final AbstractC7894o f31009a = new C7895a.C7896a();

    /* renamed from: h.o$a */
    /* loaded from: classes2.dex */
    public static final class C7895a {

        /* renamed from: h.o$a$a */
        /* loaded from: classes2.dex */
        private static final class C7896a implements AbstractC7894o {
            @Override // p451h.AbstractC7894o
            /* renamed from: a */
            public void mo879a(C7917w c7917w, List<C7891m> list) {
                C7603l.m1980e(c7917w, IjkMediaPlayer.OnNativeInvokeListener.ARG_URL);
                C7603l.m1980e(list, "cookies");
            }

            @Override // p451h.AbstractC7894o
            /* renamed from: b */
            public List<C7891m> mo878b(C7917w c7917w) {
                List<C7891m> m2100g;
                C7603l.m1980e(c7917w, IjkMediaPlayer.OnNativeInvokeListener.ARG_URL);
                m2100g = C7512l.m2100g();
                return m2100g;
            }
        }

        private C7895a() {
        }

        public /* synthetic */ C7895a(C7598g c7598g) {
            this();
        }
    }

    /* renamed from: a */
    void mo879a(C7917w c7917w, List<C7891m> list);

    /* renamed from: b */
    List<C7891m> mo878b(C7917w c7917w);
}
