package p446h;

import java.util.List;
import p421f.p425s.C7170l;
import p421f.p435x.p437c.C7256g;
import p421f.p435x.p437c.C7261l;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* renamed from: h.o */
/* loaded from: classes2.dex */
public interface AbstractC7530o {

    /* renamed from: b */
    public static final C7531a f30148b = new C7531a(null);

    /* renamed from: a */
    public static final AbstractC7530o f30147a = new C7531a.C7532a();

    /* renamed from: h.o$a */
    /* loaded from: classes2.dex */
    public static final class C7531a {

        /* renamed from: h.o$a$a */
        /* loaded from: classes2.dex */
        private static final class C7532a implements AbstractC7530o {
            @Override // p446h.AbstractC7530o
            /* renamed from: a */
            public void mo831a(C7553w c7553w, List<C7527m> list) {
                C7261l.m1863e(c7553w, IjkMediaPlayer.OnNativeInvokeListener.ARG_URL);
                C7261l.m1863e(list, "cookies");
            }

            @Override // p446h.AbstractC7530o
            /* renamed from: b */
            public List<C7527m> mo830b(C7553w c7553w) {
                List<C7527m> m1981f;
                C7261l.m1863e(c7553w, IjkMediaPlayer.OnNativeInvokeListener.ARG_URL);
                m1981f = C7170l.m1981f();
                return m1981f;
            }
        }

        private C7531a() {
        }

        public /* synthetic */ C7531a(C7256g c7256g) {
            this();
        }
    }

    /* renamed from: a */
    void mo831a(C7553w c7553w, List<C7527m> list);

    /* renamed from: b */
    List<C7527m> mo830b(C7553w c7553w);
}
