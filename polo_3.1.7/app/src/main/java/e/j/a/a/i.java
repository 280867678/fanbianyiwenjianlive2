package e.j.a.a;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.support.annotation.Nullable;
import com.google.android.exoplayer2.audio.AudioProcessor;
import e.j.a.a.i0.l;
import e.j.a.a.i0.s;
import e.j.a.a.k0.j;
import e.j.a.a.k0.n;
import e.j.a.a.n0.b;
import e.j.a.a.o0.d;
import e.j.a.a.o0.e;
import e.j.a.a.s0.k;
import e.j.a.a.x0.o;
import java.util.ArrayList;

/* compiled from: DefaultRenderersFactory.java */
/* loaded from: classes.dex */
public class i implements d0 {

    /* renamed from: a  reason: collision with root package name */
    public final Context f8937a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    public final j<n> f8938b;

    /* renamed from: c  reason: collision with root package name */
    public final int f8939c;

    /* renamed from: d  reason: collision with root package name */
    public final long f8940d;

    public i(Context context, int i2) {
        this(context, i2, 5000L);
    }

    public void a(Context context, Handler handler, int i2, ArrayList<a0> arrayList) {
    }

    public AudioProcessor[] a() {
        return new AudioProcessor[0];
    }

    @Override // e.j.a.a.d0
    public a0[] a(Handler handler, o oVar, l lVar, e.j.a.a.s0.j jVar, d dVar, @Nullable j<n> jVar2) {
        j<n> jVar3 = jVar2 == null ? this.f8938b : jVar2;
        ArrayList<a0> arrayList = new ArrayList<>();
        a(this.f8937a, jVar3, this.f8940d, handler, oVar, this.f8939c, arrayList);
        a(this.f8937a, jVar3, a(), handler, lVar, this.f8939c, arrayList);
        a(this.f8937a, jVar, handler.getLooper(), this.f8939c, arrayList);
        a(this.f8937a, dVar, handler.getLooper(), this.f8939c, arrayList);
        a(this.f8937a, this.f8939c, arrayList);
        a(this.f8937a, handler, this.f8939c, arrayList);
        return (a0[]) arrayList.toArray(new a0[arrayList.size()]);
    }

    public i(Context context, int i2, long j) {
        this.f8937a = context;
        this.f8939c = i2;
        this.f8940d = j;
        this.f8938b = null;
    }

    public void a(Context context, @Nullable j<n> jVar, long j, Handler handler, o oVar, int i2, ArrayList<a0> arrayList) {
        arrayList.add(new e.j.a.a.x0.j(context, b.f9796a, j, jVar, false, handler, oVar, 50));
        if (i2 != 0) {
            int size = arrayList.size();
            if (i2 == 2) {
                size--;
            }
            try {
                arrayList.add(size, (a0) Class.forName("com.google.android.exoplayer2.ext.vp9.LibvpxVideoRenderer").getConstructor(Boolean.TYPE, Long.TYPE, Handler.class, o.class, Integer.TYPE).newInstance(true, Long.valueOf(j), handler, oVar, 50));
                e.j.a.a.w0.o.c("DefaultRenderersFactory", "Loaded LibvpxVideoRenderer.");
            } catch (ClassNotFoundException unused) {
            } catch (Exception e2) {
                throw new RuntimeException("Error instantiating VP9 extension", e2);
            }
        }
    }

    public void a(Context context, @Nullable j<n> jVar, AudioProcessor[] audioProcessorArr, Handler handler, l lVar, int i2, ArrayList<a0> arrayList) {
        int i3;
        int i4;
        arrayList.add(new s(context, b.f9796a, jVar, false, handler, lVar, e.j.a.a.i0.i.a(context), audioProcessorArr));
        if (i2 != 0) {
            int size = arrayList.size();
            if (i2 == 2) {
                size--;
            }
            try {
                try {
                    i3 = size + 1;
                    try {
                        arrayList.add(size, (a0) Class.forName("com.google.android.exoplayer2.ext.opus.LibopusAudioRenderer").getConstructor(Handler.class, l.class, AudioProcessor[].class).newInstance(handler, lVar, audioProcessorArr));
                        e.j.a.a.w0.o.c("DefaultRenderersFactory", "Loaded LibopusAudioRenderer.");
                    } catch (ClassNotFoundException unused) {
                    }
                } catch (Exception e2) {
                    throw new RuntimeException("Error instantiating Opus extension", e2);
                }
            } catch (ClassNotFoundException unused2) {
                i3 = size;
            }
            try {
                try {
                    i4 = i3 + 1;
                    try {
                        arrayList.add(i3, (a0) Class.forName("com.google.android.exoplayer2.ext.flac.LibflacAudioRenderer").getConstructor(Handler.class, l.class, AudioProcessor[].class).newInstance(handler, lVar, audioProcessorArr));
                        e.j.a.a.w0.o.c("DefaultRenderersFactory", "Loaded LibflacAudioRenderer.");
                    } catch (ClassNotFoundException unused3) {
                    }
                } catch (Exception e3) {
                    throw new RuntimeException("Error instantiating FLAC extension", e3);
                }
            } catch (ClassNotFoundException unused4) {
                i4 = i3;
            }
            try {
                arrayList.add(i4, (a0) Class.forName("com.google.android.exoplayer2.ext.ffmpeg.FfmpegAudioRenderer").getConstructor(Handler.class, l.class, AudioProcessor[].class).newInstance(handler, lVar, audioProcessorArr));
                e.j.a.a.w0.o.c("DefaultRenderersFactory", "Loaded FfmpegAudioRenderer.");
            } catch (ClassNotFoundException unused5) {
            } catch (Exception e4) {
                throw new RuntimeException("Error instantiating FFmpeg extension", e4);
            }
        }
    }

    public void a(Context context, e.j.a.a.s0.j jVar, Looper looper, int i2, ArrayList<a0> arrayList) {
        arrayList.add(new k(jVar, looper));
    }

    public void a(Context context, d dVar, Looper looper, int i2, ArrayList<a0> arrayList) {
        arrayList.add(new e(dVar, looper));
    }

    public void a(Context context, int i2, ArrayList<a0> arrayList) {
        arrayList.add(new e.j.a.a.x0.p.b());
    }
}
