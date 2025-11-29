package p067e.p170j.p171a.p172a;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.support.annotation.Nullable;
import com.google.android.exoplayer2.audio.AudioProcessor;
import java.util.ArrayList;
import p067e.p170j.p171a.p172a.p174i0.AudioCapabilities;
import p067e.p170j.p171a.p172a.p174i0.AudioRendererEventListener;
import p067e.p170j.p171a.p172a.p174i0.MediaCodecAudioRenderer;
import p067e.p170j.p171a.p172a.p176k0.DrmSessionManager;
import p067e.p170j.p171a.p172a.p176k0.FrameworkMediaCrypto;
import p067e.p170j.p171a.p172a.p189n0.MediaCodecSelector;
import p067e.p170j.p171a.p172a.p190o0.MetadataOutput;
import p067e.p170j.p171a.p172a.p190o0.MetadataRenderer;
import p067e.p170j.p171a.p172a.p205s0.TextOutput;
import p067e.p170j.p171a.p172a.p205s0.TextRenderer;
import p067e.p170j.p171a.p172a.p219w0.C4646o;
import p067e.p170j.p171a.p172a.p220x0.MediaCodecVideoRenderer;
import p067e.p170j.p171a.p172a.p220x0.VideoRendererEventListener;
import p067e.p170j.p171a.p172a.p220x0.p221p.CameraMotionRenderer;

/* renamed from: e.j.a.a.i */
/* loaded from: classes.dex */
public class DefaultRenderersFactory implements RenderersFactory {

    /* renamed from: a */
    public final Context f13444a;
    @Nullable

    /* renamed from: b */
    public final DrmSessionManager<FrameworkMediaCrypto> f13445b;

    /* renamed from: c */
    public final int f13446c;

    /* renamed from: d */
    public final long f13447d;

    public DefaultRenderersFactory(Context context, int i) {
        this(context, i, 5000L);
    }

    /* renamed from: a */
    public void m8692a(Context context, Handler handler, int i, ArrayList<Renderer> arrayList) {
    }

    /* renamed from: a */
    public AudioProcessor[] m8694a() {
        return new AudioProcessor[0];
    }

    @Override // p067e.p170j.p171a.p172a.RenderersFactory
    /* renamed from: a */
    public Renderer[] mo8687a(Handler handler, VideoRendererEventListener oVar, AudioRendererEventListener lVar, TextOutput jVar, MetadataOutput dVar, @Nullable DrmSessionManager<FrameworkMediaCrypto> jVar2) {
        DrmSessionManager<FrameworkMediaCrypto> jVar3 = jVar2 == null ? this.f13445b : jVar2;
        ArrayList<Renderer> arrayList = new ArrayList<>();
        m8691a(this.f13444a, jVar3, this.f13447d, handler, oVar, this.f13446c, arrayList);
        m8690a(this.f13444a, jVar3, m8694a(), handler, lVar, this.f13446c, arrayList);
        m8688a(this.f13444a, jVar, handler.getLooper(), this.f13446c, arrayList);
        m8689a(this.f13444a, dVar, handler.getLooper(), this.f13446c, arrayList);
        m8693a(this.f13444a, this.f13446c, arrayList);
        m8692a(this.f13444a, handler, this.f13446c, arrayList);
        return (Renderer[]) arrayList.toArray(new Renderer[arrayList.size()]);
    }

    public DefaultRenderersFactory(Context context, int i, long j) {
        this.f13444a = context;
        this.f13446c = i;
        this.f13447d = j;
        this.f13445b = null;
    }

    /* renamed from: a */
    public void m8691a(Context context, @Nullable DrmSessionManager<FrameworkMediaCrypto> jVar, long j, Handler handler, VideoRendererEventListener oVar, int i, ArrayList<Renderer> arrayList) {
        arrayList.add(new MediaCodecVideoRenderer(context, MediaCodecSelector.f14816a, j, jVar, false, handler, oVar, 50));
        if (i != 0) {
            int size = arrayList.size();
            if (i == 2) {
                size--;
            }
            try {
                arrayList.add(size, (Renderer) Class.forName("com.google.android.exoplayer2.ext.vp9.LibvpxVideoRenderer").getConstructor(Boolean.TYPE, Long.TYPE, Handler.class, VideoRendererEventListener.class, Integer.TYPE).newInstance(true, Long.valueOf(j), handler, oVar, 50));
                C4646o.m6183c("DefaultRenderersFactory", "Loaded LibvpxVideoRenderer.");
            } catch (ClassNotFoundException unused) {
            } catch (Exception e) {
                throw new RuntimeException("Error instantiating VP9 extension", e);
            }
        }
    }

    /* renamed from: a */
    public void m8690a(Context context, @Nullable DrmSessionManager<FrameworkMediaCrypto> jVar, AudioProcessor[] audioProcessorArr, Handler handler, AudioRendererEventListener lVar, int i, ArrayList<Renderer> arrayList) {
        int i2;
        int i3;
        arrayList.add(new MediaCodecAudioRenderer(context, MediaCodecSelector.f14816a, jVar, false, handler, lVar, AudioCapabilities.m8672a(context), audioProcessorArr));
        if (i != 0) {
            int size = arrayList.size();
            if (i == 2) {
                size--;
            }
            try {
                try {
                    i2 = size + 1;
                    try {
                        arrayList.add(size, (Renderer) Class.forName("com.google.android.exoplayer2.ext.opus.LibopusAudioRenderer").getConstructor(Handler.class, AudioRendererEventListener.class, AudioProcessor[].class).newInstance(handler, lVar, audioProcessorArr));
                        C4646o.m6183c("DefaultRenderersFactory", "Loaded LibopusAudioRenderer.");
                    } catch (ClassNotFoundException unused) {
                    }
                } catch (Exception e) {
                    throw new RuntimeException("Error instantiating Opus extension", e);
                }
            } catch (ClassNotFoundException unused2) {
                i2 = size;
            }
            try {
                try {
                    i3 = i2 + 1;
                    try {
                        arrayList.add(i2, (Renderer) Class.forName("com.google.android.exoplayer2.ext.flac.LibflacAudioRenderer").getConstructor(Handler.class, AudioRendererEventListener.class, AudioProcessor[].class).newInstance(handler, lVar, audioProcessorArr));
                        C4646o.m6183c("DefaultRenderersFactory", "Loaded LibflacAudioRenderer.");
                    } catch (ClassNotFoundException unused3) {
                    }
                } catch (Exception e2) {
                    throw new RuntimeException("Error instantiating FLAC extension", e2);
                }
            } catch (ClassNotFoundException unused4) {
                i3 = i2;
            }
            try {
                arrayList.add(i3, (Renderer) Class.forName("com.google.android.exoplayer2.ext.ffmpeg.FfmpegAudioRenderer").getConstructor(Handler.class, AudioRendererEventListener.class, AudioProcessor[].class).newInstance(handler, lVar, audioProcessorArr));
                C4646o.m6183c("DefaultRenderersFactory", "Loaded FfmpegAudioRenderer.");
            } catch (ClassNotFoundException unused5) {
            } catch (Exception e3) {
                throw new RuntimeException("Error instantiating FFmpeg extension", e3);
            }
        }
    }

    /* renamed from: a */
    public void m8688a(Context context, TextOutput jVar, Looper looper, int i, ArrayList<Renderer> arrayList) {
        arrayList.add(new TextRenderer(jVar, looper));
    }

    /* renamed from: a */
    public void m8689a(Context context, MetadataOutput dVar, Looper looper, int i, ArrayList<Renderer> arrayList) {
        arrayList.add(new MetadataRenderer(dVar, looper));
    }

    /* renamed from: a */
    public void m8693a(Context context, int i, ArrayList<Renderer> arrayList) {
        arrayList.add(new CameraMotionRenderer());
    }
}
