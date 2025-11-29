package p063c.p118i.p119a.p120a;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.google.android.exoplayer2.video.AbstractC4636z;
import com.google.android.exoplayer2.video.C4623q;
import com.google.android.exoplayer2.video.p324a0.C4598b;
import java.util.ArrayList;
import p063c.p118i.p119a.p120a.p122c2.AbstractC1719q;
import p063c.p118i.p119a.p120a.p122c2.AbstractC1723s;
import p063c.p118i.p119a.p120a.p122c2.AbstractC1725t;
import p063c.p118i.p119a.p120a.p122c2.C1686c0;
import p063c.p118i.p119a.p120a.p122c2.C1717o;
import p063c.p118i.p119a.p120a.p122c2.C1737z;
import p063c.p118i.p119a.p120a.p141j2.AbstractC2094u;
import p063c.p118i.p119a.p120a.p142k2.AbstractC2118f;
import p063c.p118i.p119a.p120a.p142k2.C2119g;
import p063c.p118i.p119a.p120a.p154n2.AbstractC2326l;
import p063c.p118i.p119a.p120a.p154n2.C2327m;
import p063c.p118i.p119a.p120a.p165p2.C2485u;

/* renamed from: c.i.a.a.o0 */
/* loaded from: classes.dex */
public class C2396o0 implements AbstractC2519u1 {

    /* renamed from: a */
    private final Context f10198a;

    /* renamed from: d */
    private boolean f10201d;

    /* renamed from: f */
    private boolean f10203f;

    /* renamed from: g */
    private boolean f10204g;

    /* renamed from: h */
    private boolean f10205h;

    /* renamed from: i */
    private boolean f10206i;

    /* renamed from: j */
    private boolean f10207j;

    /* renamed from: k */
    private boolean f10208k;

    /* renamed from: b */
    private int f10199b = 0;

    /* renamed from: c */
    private long f10200c = 5000;

    /* renamed from: e */
    private AbstractC2094u f10202e = AbstractC2094u.f9192a;

    public C2396o0(Context context) {
        this.f10198a = context;
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2519u1
    /* renamed from: a */
    public AbstractC2497q1[] mo17051a(Handler handler, AbstractC4636z abstractC4636z, AbstractC1723s abstractC1723s, AbstractC2326l abstractC2326l, AbstractC2118f abstractC2118f) {
        ArrayList<AbstractC2497q1> arrayList = new ArrayList<>();
        m17778h(this.f10198a, this.f10199b, this.f10202e, this.f10201d, handler, abstractC4636z, this.f10200c, arrayList);
        AbstractC1725t m17783c = m17783c(this.f10198a, this.f10206i, this.f10207j, this.f10208k);
        if (m17783c != null) {
            m17784b(this.f10198a, this.f10199b, this.f10202e, this.f10201d, m17783c, handler, abstractC1723s, arrayList);
        }
        m17779g(this.f10198a, abstractC2326l, handler.getLooper(), this.f10199b, arrayList);
        m17781e(this.f10198a, abstractC2118f, handler.getLooper(), this.f10199b, arrayList);
        m17782d(this.f10198a, this.f10199b, arrayList);
        m17780f(this.f10198a, handler, this.f10199b, arrayList);
        return (AbstractC2497q1[]) arrayList.toArray(new AbstractC2497q1[0]);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(7:(2:12|13)|15|16|17|18|19|(2:21|22)) */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00a3, code lost:
        r7 = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00ae, code lost:
        r6 = r7;
     */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected void m17784b(Context context, int i, AbstractC2094u abstractC2094u, boolean z, AbstractC1725t abstractC1725t, Handler handler, AbstractC1723s abstractC1723s, ArrayList<AbstractC2497q1> arrayList) {
        int i2;
        C1686c0 c1686c0 = new C1686c0(context, abstractC2094u, z, handler, abstractC1723s, abstractC1725t);
        c1686c0.m18752g0(this.f10203f);
        c1686c0.m18750h0(this.f10204g);
        c1686c0.m18749i0(this.f10205h);
        arrayList.add(c1686c0);
        if (i == 0) {
            return;
        }
        int size = arrayList.size();
        if (i == 2) {
            size--;
        }
        try {
            try {
                i2 = size + 1;
            } catch (Exception e) {
                throw new RuntimeException("Error instantiating Opus extension", e);
            }
        } catch (ClassNotFoundException unused) {
        }
        try {
            try {
                arrayList.add(size, (AbstractC2497q1) Class.forName("com.google.android.exoplayer2.ext.opus.LibopusAudioRenderer").getConstructor(Handler.class, AbstractC1723s.class, AbstractC1725t.class).newInstance(handler, abstractC1723s, abstractC1725t));
                C2485u.m17298f("DefaultRenderersFactory", "Loaded LibopusAudioRenderer.");
            } catch (ClassNotFoundException unused2) {
                size = i2;
                i2 = size;
                int i3 = i2 + 1;
                arrayList.add(i2, (AbstractC2497q1) Class.forName("com.google.android.exoplayer2.ext.flac.LibflacAudioRenderer").getConstructor(Handler.class, AbstractC1723s.class, AbstractC1725t.class).newInstance(handler, abstractC1723s, abstractC1725t));
                C2485u.m17298f("DefaultRenderersFactory", "Loaded LibflacAudioRenderer.");
                arrayList.add(i3, (AbstractC2497q1) Class.forName("com.google.android.exoplayer2.ext.ffmpeg.FfmpegAudioRenderer").getConstructor(Handler.class, AbstractC1723s.class, AbstractC1725t.class).newInstance(handler, abstractC1723s, abstractC1725t));
                C2485u.m17298f("DefaultRenderersFactory", "Loaded FfmpegAudioRenderer.");
            }
            int i32 = i2 + 1;
            arrayList.add(i2, (AbstractC2497q1) Class.forName("com.google.android.exoplayer2.ext.flac.LibflacAudioRenderer").getConstructor(Handler.class, AbstractC1723s.class, AbstractC1725t.class).newInstance(handler, abstractC1723s, abstractC1725t));
            C2485u.m17298f("DefaultRenderersFactory", "Loaded LibflacAudioRenderer.");
            try {
                arrayList.add(i32, (AbstractC2497q1) Class.forName("com.google.android.exoplayer2.ext.ffmpeg.FfmpegAudioRenderer").getConstructor(Handler.class, AbstractC1723s.class, AbstractC1725t.class).newInstance(handler, abstractC1723s, abstractC1725t));
                C2485u.m17298f("DefaultRenderersFactory", "Loaded FfmpegAudioRenderer.");
            } catch (ClassNotFoundException unused3) {
            } catch (Exception e2) {
                throw new RuntimeException("Error instantiating FFmpeg extension", e2);
            }
        } catch (Exception e3) {
            throw new RuntimeException("Error instantiating FLAC extension", e3);
        }
    }

    /* renamed from: c */
    protected AbstractC1725t m17783c(Context context, boolean z, boolean z2, boolean z3) {
        return new C1737z(C1717o.m20085b(context), new C1737z.C1741d(new AbstractC1719q[0]), z, z2, z3);
    }

    /* renamed from: d */
    protected void m17782d(Context context, int i, ArrayList<AbstractC2497q1> arrayList) {
        arrayList.add(new C4598b());
    }

    /* renamed from: e */
    protected void m17781e(Context context, AbstractC2118f abstractC2118f, Looper looper, int i, ArrayList<AbstractC2497q1> arrayList) {
        arrayList.add(new C2119g(abstractC2118f, looper));
    }

    /* renamed from: f */
    protected void m17780f(Context context, Handler handler, int i, ArrayList<AbstractC2497q1> arrayList) {
    }

    /* renamed from: g */
    protected void m17779g(Context context, AbstractC2326l abstractC2326l, Looper looper, int i, ArrayList<AbstractC2497q1> arrayList) {
        arrayList.add(new C2327m(abstractC2326l, looper));
    }

    /* renamed from: h */
    protected void m17778h(Context context, int i, AbstractC2094u abstractC2094u, boolean z, Handler handler, AbstractC4636z abstractC4636z, long j, ArrayList<AbstractC2497q1> arrayList) {
        int i2;
        C4623q c4623q = new C4623q(context, abstractC2094u, j, z, handler, abstractC4636z, 50);
        c4623q.m18752g0(this.f10203f);
        c4623q.m18750h0(this.f10204g);
        c4623q.m18749i0(this.f10205h);
        arrayList.add(c4623q);
        if (i == 0) {
            return;
        }
        int size = arrayList.size();
        if (i == 2) {
            size--;
        }
        try {
            try {
                i2 = size + 1;
            } catch (Exception e) {
                throw new RuntimeException("Error instantiating VP9 extension", e);
            }
        } catch (ClassNotFoundException unused) {
        }
        try {
            arrayList.add(size, (AbstractC2497q1) Class.forName("com.google.android.exoplayer2.ext.vp9.LibvpxVideoRenderer").getConstructor(Long.TYPE, Handler.class, AbstractC4636z.class, Integer.TYPE).newInstance(Long.valueOf(j), handler, abstractC4636z, 50));
            C2485u.m17298f("DefaultRenderersFactory", "Loaded LibvpxVideoRenderer.");
        } catch (ClassNotFoundException unused2) {
            size = i2;
            i2 = size;
            arrayList.add(i2, (AbstractC2497q1) Class.forName("com.google.android.exoplayer2.ext.av1.Libgav1VideoRenderer").getConstructor(Long.TYPE, Handler.class, AbstractC4636z.class, Integer.TYPE).newInstance(Long.valueOf(j), handler, abstractC4636z, 50));
            C2485u.m17298f("DefaultRenderersFactory", "Loaded Libgav1VideoRenderer.");
        }
        try {
            arrayList.add(i2, (AbstractC2497q1) Class.forName("com.google.android.exoplayer2.ext.av1.Libgav1VideoRenderer").getConstructor(Long.TYPE, Handler.class, AbstractC4636z.class, Integer.TYPE).newInstance(Long.valueOf(j), handler, abstractC4636z, 50));
            C2485u.m17298f("DefaultRenderersFactory", "Loaded Libgav1VideoRenderer.");
        } catch (ClassNotFoundException unused3) {
        } catch (Exception e2) {
            throw new RuntimeException("Error instantiating AV1 extension", e2);
        }
    }

    /* renamed from: i */
    public C2396o0 m17777i(int i) {
        this.f10199b = i;
        return this;
    }
}
