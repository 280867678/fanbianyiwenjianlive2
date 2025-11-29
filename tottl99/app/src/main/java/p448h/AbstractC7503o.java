package p448h;

import java.util.List;
import p423f.p427s.C7143l;
import p423f.p437x.p439c.C7229g;
import p423f.p437x.p439c.C7234l;
import p485tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* renamed from: h.o */
/* loaded from: classes2.dex */
public interface AbstractC7503o {

    /* renamed from: b */
    public static final C7504a f27299b = new C7504a(null);

    /* renamed from: a */
    public static final AbstractC7503o f27298a = new C7504a.C7505a();

    /* renamed from: h.o$a */
    /* loaded from: classes2.dex */
    public static final class C7504a {

        /* renamed from: h.o$a$a */
        /* loaded from: classes2.dex */
        private static final class C7505a implements AbstractC7503o {
            @Override // p448h.AbstractC7503o
            /* renamed from: a */
            public void mo25828a(C7526w c7526w, List<C7500m> list) {
                C7234l.m30617e(c7526w, IjkMediaPlayer.OnNativeInvokeListener.ARG_URL);
                C7234l.m30617e(list, "cookies");
            }

            @Override // p448h.AbstractC7503o
            /* renamed from: b */
            public List<C7500m> mo25829b(C7526w c7526w) {
                List<C7500m> m30485f;
                C7234l.m30617e(c7526w, IjkMediaPlayer.OnNativeInvokeListener.ARG_URL);
                m30485f = C7143l.m30485f();
                return m30485f;
            }
        }

        private C7504a() {
        }

        public /* synthetic */ C7504a(C7229g c7229g) {
            this();
        }
    }

    /* renamed from: a */
    void mo25828a(C7526w c7526w, List<C7500m> list);

    /* renamed from: b */
    List<C7500m> mo25829b(C7526w c7526w);
}
