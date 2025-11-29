package p063c.p118i.p119a.p120a;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.google.android.exoplayer2.video.AbstractC4614z;
import com.google.android.exoplayer2.video.C4601q;
import com.google.android.exoplayer2.video.p325a0.C4576b;
import java.util.ArrayList;
import p063c.p118i.p119a.p120a.p122c2.AbstractC1701q;
import p063c.p118i.p119a.p120a.p122c2.AbstractC1705s;
import p063c.p118i.p119a.p120a.p122c2.AbstractC1707t;
import p063c.p118i.p119a.p120a.p122c2.C1668c0;
import p063c.p118i.p119a.p120a.p122c2.C1699o;
import p063c.p118i.p119a.p120a.p122c2.C1719z;
import p063c.p118i.p119a.p120a.p141j2.AbstractC2076u;
import p063c.p118i.p119a.p120a.p142k2.AbstractC2100f;
import p063c.p118i.p119a.p120a.p142k2.C2101g;
import p063c.p118i.p119a.p120a.p154n2.AbstractC2308l;
import p063c.p118i.p119a.p120a.p154n2.C2309m;
import p063c.p118i.p119a.p120a.p165p2.C2467u;

/* renamed from: c.i.a.a.o0 */
/* loaded from: classes.dex */
public class C2378o0 implements AbstractC2501u1 {

    /* renamed from: a */
    private final Context f10192a;

    /* renamed from: d */
    private boolean f10195d;

    /* renamed from: f */
    private boolean f10197f;

    /* renamed from: g */
    private boolean f10198g;

    /* renamed from: h */
    private boolean f10199h;

    /* renamed from: i */
    private boolean f10200i;

    /* renamed from: j */
    private boolean f10201j;

    /* renamed from: k */
    private boolean f10202k;

    /* renamed from: b */
    private int f10193b = 0;

    /* renamed from: c */
    private long f10194c = 5000;

    /* renamed from: e */
    private AbstractC2076u f10196e = AbstractC2076u.f9186a;

    public C2378o0(Context context) {
        this.f10192a = context;
    }

    @Override // p063c.p118i.p119a.p120a.AbstractC2501u1
    /* renamed from: a */
    public AbstractC2479q1[] mo8714a(Handler handler, AbstractC4614z abstractC4614z, AbstractC1705s abstractC1705s, AbstractC2308l abstractC2308l, AbstractC2100f abstractC2100f) {
        ArrayList<AbstractC2479q1> arrayList = new ArrayList<>();
        mo8721h(this.f10192a, this.f10193b, this.f10196e, this.f10195d, handler, abstractC4614z, this.f10194c, arrayList);
        AbstractC1707t mo8716c = mo8716c(this.f10192a, this.f10200i, this.f10201j, this.f10202k);
        if (mo8716c != null) {
            mo8715b(this.f10192a, this.f10193b, this.f10196e, this.f10195d, mo8716c, handler, abstractC1705s, arrayList);
        }
        mo8720g(this.f10192a, abstractC2308l, handler.getLooper(), this.f10193b, arrayList);
        mo8718e(this.f10192a, abstractC2100f, handler.getLooper(), this.f10193b, arrayList);
        mo8717d(this.f10192a, this.f10193b, arrayList);
        mo8719f(this.f10192a, handler, this.f10193b, arrayList);
        return (AbstractC2479q1[]) arrayList.toArray(new AbstractC2479q1[0]);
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
    protected void mo8715b(Context context, int i, AbstractC2076u abstractC2076u, boolean z, AbstractC1707t abstractC1707t, Handler handler, AbstractC1705s abstractC1705s, ArrayList<AbstractC2479q1> arrayList) {
        int i2;
        C1668c0 c1668c0 = new C1668c0(context, abstractC2076u, z, handler, abstractC1705s, abstractC1707t);
        c1668c0.mo7941g0(this.f10197f);
        c1668c0.mo7942h0(this.f10198g);
        c1668c0.mo7943i0(this.f10199h);
        arrayList.add(c1668c0);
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
                arrayList.add(size, (AbstractC2479q1) Class.forName("com.google.android.exoplayer2.ext.opus.LibopusAudioRenderer").getConstructor(Handler.class, AbstractC1705s.class, AbstractC1707t.class).newInstance(handler, abstractC1705s, abstractC1707t));
                C2467u.m12052f("DefaultRenderersFactory", "Loaded LibopusAudioRenderer.");
            } catch (ClassNotFoundException unused2) {
                size = i2;
                i2 = size;
                int i3 = i2 + 1;
                arrayList.add(i2, (AbstractC2479q1) Class.forName("com.google.android.exoplayer2.ext.flac.LibflacAudioRenderer").getConstructor(Handler.class, AbstractC1705s.class, AbstractC1707t.class).newInstance(handler, abstractC1705s, abstractC1707t));
                C2467u.m12052f("DefaultRenderersFactory", "Loaded LibflacAudioRenderer.");
                arrayList.add(i3, (AbstractC2479q1) Class.forName("com.google.android.exoplayer2.ext.ffmpeg.FfmpegAudioRenderer").getConstructor(Handler.class, AbstractC1705s.class, AbstractC1707t.class).newInstance(handler, abstractC1705s, abstractC1707t));
                C2467u.m12052f("DefaultRenderersFactory", "Loaded FfmpegAudioRenderer.");
            }
            int i32 = i2 + 1;
            arrayList.add(i2, (AbstractC2479q1) Class.forName("com.google.android.exoplayer2.ext.flac.LibflacAudioRenderer").getConstructor(Handler.class, AbstractC1705s.class, AbstractC1707t.class).newInstance(handler, abstractC1705s, abstractC1707t));
            C2467u.m12052f("DefaultRenderersFactory", "Loaded LibflacAudioRenderer.");
            try {
                arrayList.add(i32, (AbstractC2479q1) Class.forName("com.google.android.exoplayer2.ext.ffmpeg.FfmpegAudioRenderer").getConstructor(Handler.class, AbstractC1705s.class, AbstractC1707t.class).newInstance(handler, abstractC1705s, abstractC1707t));
                C2467u.m12052f("DefaultRenderersFactory", "Loaded FfmpegAudioRenderer.");
            } catch (ClassNotFoundException unused3) {
            } catch (Exception e2) {
                throw new RuntimeException("Error instantiating FFmpeg extension", e2);
            }
        } catch (Exception e3) {
            throw new RuntimeException("Error instantiating FLAC extension", e3);
        }
    }

    /* renamed from: c */
    protected AbstractC1707t mo8716c(Context context, boolean z, boolean z2, boolean z3) {
        return new C1719z(C1699o.m8149b(context), new C1719z.C1723d(new AbstractC1701q[0]), z, z2, z3);
    }

    /* renamed from: d */
    protected void mo8717d(Context context, int i, ArrayList<AbstractC2479q1> arrayList) {
        arrayList.add(new C4576b());
    }

    /* renamed from: e */
    protected void mo8718e(Context context, AbstractC2100f abstractC2100f, Looper looper, int i, ArrayList<AbstractC2479q1> arrayList) {
        arrayList.add(new C2101g(abstractC2100f, looper));
    }

    /* renamed from: f */
    protected void mo8719f(Context context, Handler handler, int i, ArrayList<AbstractC2479q1> arrayList) {
    }

    /* renamed from: g */
    protected void mo8720g(Context context, AbstractC2308l abstractC2308l, Looper looper, int i, ArrayList<AbstractC2479q1> arrayList) {
        arrayList.add(new C2309m(abstractC2308l, looper));
    }

    /* renamed from: h */
    protected void mo8721h(Context context, int i, AbstractC2076u abstractC2076u, boolean z, Handler handler, AbstractC4614z abstractC4614z, long j, ArrayList<AbstractC2479q1> arrayList) {
        int i2;
        C4601q c4601q = new C4601q(context, abstractC2076u, j, z, handler, abstractC4614z, 50);
        c4601q.mo7941g0(this.f10197f);
        c4601q.mo7942h0(this.f10198g);
        c4601q.mo7943i0(this.f10199h);
        arrayList.add(c4601q);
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
            arrayList.add(size, (AbstractC2479q1) Class.forName("com.google.android.exoplayer2.ext.vp9.LibvpxVideoRenderer").getConstructor(Long.TYPE, Handler.class, AbstractC4614z.class, Integer.TYPE).newInstance(Long.valueOf(j), handler, abstractC4614z, 50));
            C2467u.m12052f("DefaultRenderersFactory", "Loaded LibvpxVideoRenderer.");
        } catch (ClassNotFoundException unused2) {
            size = i2;
            i2 = size;
            arrayList.add(i2, (AbstractC2479q1) Class.forName("com.google.android.exoplayer2.ext.av1.Libgav1VideoRenderer").getConstructor(Long.TYPE, Handler.class, AbstractC4614z.class, Integer.TYPE).newInstance(Long.valueOf(j), handler, abstractC4614z, 50));
            C2467u.m12052f("DefaultRenderersFactory", "Loaded Libgav1VideoRenderer.");
        }
        try {
            arrayList.add(i2, (AbstractC2479q1) Class.forName("com.google.android.exoplayer2.ext.av1.Libgav1VideoRenderer").getConstructor(Long.TYPE, Handler.class, AbstractC4614z.class, Integer.TYPE).newInstance(Long.valueOf(j), handler, abstractC4614z, 50));
            C2467u.m12052f("DefaultRenderersFactory", "Loaded Libgav1VideoRenderer.");
        } catch (ClassNotFoundException unused3) {
        } catch (Exception e2) {
            throw new RuntimeException("Error instantiating AV1 extension", e2);
        }
    }

    /* renamed from: i */
    public C2378o0 mo8722i(int i) {
        this.f10193b = i;
        return this;
    }
}
