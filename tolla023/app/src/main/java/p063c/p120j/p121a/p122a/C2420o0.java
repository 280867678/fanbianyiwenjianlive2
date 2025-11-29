package p063c.p120j.p121a.p122a;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.google.android.exoplayer2.video.AbstractC4709z;
import com.google.android.exoplayer2.video.C4696q;
import com.google.android.exoplayer2.video.p329a0.C4671b;
import java.util.ArrayList;
import p063c.p120j.p121a.p122a.p124c2.AbstractC1743q;
import p063c.p120j.p121a.p122a.p124c2.AbstractC1747s;
import p063c.p120j.p121a.p122a.p124c2.AbstractC1749t;
import p063c.p120j.p121a.p122a.p124c2.C1710c0;
import p063c.p120j.p121a.p122a.p124c2.C1741o;
import p063c.p120j.p121a.p122a.p124c2.C1761z;
import p063c.p120j.p121a.p122a.p143j2.AbstractC2118u;
import p063c.p120j.p121a.p122a.p144k2.AbstractC2142f;
import p063c.p120j.p121a.p122a.p144k2.C2143g;
import p063c.p120j.p121a.p122a.p156n2.AbstractC2350l;
import p063c.p120j.p121a.p122a.p156n2.C2351m;
import p063c.p120j.p121a.p122a.p167p2.C2509u;

/* renamed from: c.j.a.a.o0 */
/* loaded from: classes.dex */
public class C2420o0 implements AbstractC2543u1 {

    /* renamed from: a */
    private final Context f10226a;

    /* renamed from: d */
    private boolean f10229d;

    /* renamed from: f */
    private boolean f10231f;

    /* renamed from: g */
    private boolean f10232g;

    /* renamed from: h */
    private boolean f10233h;

    /* renamed from: i */
    private boolean f10234i;

    /* renamed from: j */
    private boolean f10235j;

    /* renamed from: k */
    private boolean f10236k;

    /* renamed from: b */
    private int f10227b = 0;

    /* renamed from: c */
    private long f10228c = 5000;

    /* renamed from: e */
    private AbstractC2118u f10230e = AbstractC2118u.f9220a;

    public C2420o0(Context context) {
        this.f10226a = context;
    }

    @Override // p063c.p120j.p121a.p122a.AbstractC2543u1
    /* renamed from: a */
    public AbstractC2521q1[] mo18058a(Handler handler, AbstractC4709z abstractC4709z, AbstractC1747s abstractC1747s, AbstractC2350l abstractC2350l, AbstractC2142f abstractC2142f) {
        ArrayList<AbstractC2521q1> arrayList = new ArrayList<>();
        m18785h(this.f10226a, this.f10227b, this.f10230e, this.f10229d, handler, abstractC4709z, this.f10228c, arrayList);
        AbstractC1749t m18790c = m18790c(this.f10226a, this.f10234i, this.f10235j, this.f10236k);
        if (m18790c != null) {
            m18791b(this.f10226a, this.f10227b, this.f10230e, this.f10229d, m18790c, handler, abstractC1747s, arrayList);
        }
        m18786g(this.f10226a, abstractC2350l, handler.getLooper(), this.f10227b, arrayList);
        m18788e(this.f10226a, abstractC2142f, handler.getLooper(), this.f10227b, arrayList);
        m18789d(this.f10226a, this.f10227b, arrayList);
        m18787f(this.f10226a, handler, this.f10227b, arrayList);
        return (AbstractC2521q1[]) arrayList.toArray(new AbstractC2521q1[0]);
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
    protected void m18791b(Context context, int i, AbstractC2118u abstractC2118u, boolean z, AbstractC1749t abstractC1749t, Handler handler, AbstractC1747s abstractC1747s, ArrayList<AbstractC2521q1> arrayList) {
        int i2;
        C1710c0 c1710c0 = new C1710c0(context, abstractC2118u, z, handler, abstractC1747s, abstractC1749t);
        c1710c0.m19759g0(this.f10231f);
        c1710c0.m19757h0(this.f10232g);
        c1710c0.m19756i0(this.f10233h);
        arrayList.add(c1710c0);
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
                arrayList.add(size, (AbstractC2521q1) Class.forName("com.google.android.exoplayer2.ext.opus.LibopusAudioRenderer").getConstructor(Handler.class, AbstractC1747s.class, AbstractC1749t.class).newInstance(handler, abstractC1747s, abstractC1749t));
                C2509u.m18305f("DefaultRenderersFactory", "Loaded LibopusAudioRenderer.");
            } catch (ClassNotFoundException unused2) {
                size = i2;
                i2 = size;
                int i3 = i2 + 1;
                arrayList.add(i2, (AbstractC2521q1) Class.forName("com.google.android.exoplayer2.ext.flac.LibflacAudioRenderer").getConstructor(Handler.class, AbstractC1747s.class, AbstractC1749t.class).newInstance(handler, abstractC1747s, abstractC1749t));
                C2509u.m18305f("DefaultRenderersFactory", "Loaded LibflacAudioRenderer.");
                arrayList.add(i3, (AbstractC2521q1) Class.forName("com.google.android.exoplayer2.ext.ffmpeg.FfmpegAudioRenderer").getConstructor(Handler.class, AbstractC1747s.class, AbstractC1749t.class).newInstance(handler, abstractC1747s, abstractC1749t));
                C2509u.m18305f("DefaultRenderersFactory", "Loaded FfmpegAudioRenderer.");
            }
            int i32 = i2 + 1;
            arrayList.add(i2, (AbstractC2521q1) Class.forName("com.google.android.exoplayer2.ext.flac.LibflacAudioRenderer").getConstructor(Handler.class, AbstractC1747s.class, AbstractC1749t.class).newInstance(handler, abstractC1747s, abstractC1749t));
            C2509u.m18305f("DefaultRenderersFactory", "Loaded LibflacAudioRenderer.");
            try {
                arrayList.add(i32, (AbstractC2521q1) Class.forName("com.google.android.exoplayer2.ext.ffmpeg.FfmpegAudioRenderer").getConstructor(Handler.class, AbstractC1747s.class, AbstractC1749t.class).newInstance(handler, abstractC1747s, abstractC1749t));
                C2509u.m18305f("DefaultRenderersFactory", "Loaded FfmpegAudioRenderer.");
            } catch (ClassNotFoundException unused3) {
            } catch (Exception e2) {
                throw new RuntimeException("Error instantiating FFmpeg extension", e2);
            }
        } catch (Exception e3) {
            throw new RuntimeException("Error instantiating FLAC extension", e3);
        }
    }

    /* renamed from: c */
    protected AbstractC1749t m18790c(Context context, boolean z, boolean z2, boolean z3) {
        return new C1761z(C1741o.m21092b(context), new C1761z.C1765d(new AbstractC1743q[0]), z, z2, z3);
    }

    /* renamed from: d */
    protected void m18789d(Context context, int i, ArrayList<AbstractC2521q1> arrayList) {
        arrayList.add(new C4671b());
    }

    /* renamed from: e */
    protected void m18788e(Context context, AbstractC2142f abstractC2142f, Looper looper, int i, ArrayList<AbstractC2521q1> arrayList) {
        arrayList.add(new C2143g(abstractC2142f, looper));
    }

    /* renamed from: f */
    protected void m18787f(Context context, Handler handler, int i, ArrayList<AbstractC2521q1> arrayList) {
    }

    /* renamed from: g */
    protected void m18786g(Context context, AbstractC2350l abstractC2350l, Looper looper, int i, ArrayList<AbstractC2521q1> arrayList) {
        arrayList.add(new C2351m(abstractC2350l, looper));
    }

    /* renamed from: h */
    protected void m18785h(Context context, int i, AbstractC2118u abstractC2118u, boolean z, Handler handler, AbstractC4709z abstractC4709z, long j, ArrayList<AbstractC2521q1> arrayList) {
        int i2;
        C4696q c4696q = new C4696q(context, abstractC2118u, j, z, handler, abstractC4709z, 50);
        c4696q.m19759g0(this.f10231f);
        c4696q.m19757h0(this.f10232g);
        c4696q.m19756i0(this.f10233h);
        arrayList.add(c4696q);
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
            arrayList.add(size, (AbstractC2521q1) Class.forName("com.google.android.exoplayer2.ext.vp9.LibvpxVideoRenderer").getConstructor(Long.TYPE, Handler.class, AbstractC4709z.class, Integer.TYPE).newInstance(Long.valueOf(j), handler, abstractC4709z, 50));
            C2509u.m18305f("DefaultRenderersFactory", "Loaded LibvpxVideoRenderer.");
        } catch (ClassNotFoundException unused2) {
            size = i2;
            i2 = size;
            arrayList.add(i2, (AbstractC2521q1) Class.forName("com.google.android.exoplayer2.ext.av1.Libgav1VideoRenderer").getConstructor(Long.TYPE, Handler.class, AbstractC4709z.class, Integer.TYPE).newInstance(Long.valueOf(j), handler, abstractC4709z, 50));
            C2509u.m18305f("DefaultRenderersFactory", "Loaded Libgav1VideoRenderer.");
        }
        try {
            arrayList.add(i2, (AbstractC2521q1) Class.forName("com.google.android.exoplayer2.ext.av1.Libgav1VideoRenderer").getConstructor(Long.TYPE, Handler.class, AbstractC4709z.class, Integer.TYPE).newInstance(Long.valueOf(j), handler, abstractC4709z, 50));
            C2509u.m18305f("DefaultRenderersFactory", "Loaded Libgav1VideoRenderer.");
        } catch (ClassNotFoundException unused3) {
        } catch (Exception e2) {
            throw new RuntimeException("Error instantiating AV1 extension", e2);
        }
    }

    /* renamed from: i */
    public C2420o0 m18784i(int i) {
        this.f10227b = i;
        return this;
    }
}
