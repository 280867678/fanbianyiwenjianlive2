package com.google.android.exoplayer2;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.audio.AudioCapabilities;
import com.google.android.exoplayer2.audio.AudioProcessor;
import com.google.android.exoplayer2.audio.AudioRendererEventListener;
import com.google.android.exoplayer2.audio.MediaCodecAudioRenderer;
import com.google.android.exoplayer2.drm.DrmSessionManager;
import com.google.android.exoplayer2.drm.FrameworkMediaCrypto;
import com.google.android.exoplayer2.mediacodec.MediaCodecSelector;
import com.google.android.exoplayer2.metadata.MetadataOutput;
import com.google.android.exoplayer2.metadata.MetadataRenderer;
import com.google.android.exoplayer2.text.TextOutput;
import com.google.android.exoplayer2.text.TextRenderer;
import com.google.android.exoplayer2.video.MediaCodecVideoRenderer;
import com.google.android.exoplayer2.video.VideoRendererEventListener;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class DefaultRenderersFactory implements RenderersFactory {

    /* renamed from: a */
    public static final long f15193a = 5000;

    /* renamed from: b */
    public static final int f15194b = 0;

    /* renamed from: c */
    public static final int f15195c = 1;

    /* renamed from: d */
    public static final int f15196d = 2;

    /* renamed from: e */
    protected static final int f15197e = 50;

    /* renamed from: f */
    private static final String f15198f = "DefaultRenderersFactory";

    /* renamed from: g */
    private final Context f15199g;
    @Nullable

    /* renamed from: h */
    private final DrmSessionManager<FrameworkMediaCrypto> f15200h;

    /* renamed from: i */
    private final int f15201i;

    /* renamed from: j */
    private final long f15202j;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface ExtensionRendererMode {
    }

    /* renamed from: a */
    protected void m26387a(Context context, Handler handler, int i, ArrayList<Renderer> arrayList) {
    }

    public DefaultRenderersFactory(Context context) {
        this(context, 0);
    }

    @Deprecated
    public DefaultRenderersFactory(Context context, @Nullable DrmSessionManager<FrameworkMediaCrypto> dVar) {
        this(context, dVar, 0);
    }

    public DefaultRenderersFactory(Context context, int i) {
        this(context, null, i, f15193a);
    }

    @Deprecated
    public DefaultRenderersFactory(Context context, @Nullable DrmSessionManager<FrameworkMediaCrypto> dVar, int i) {
        this(context, dVar, i, f15193a);
    }

    public DefaultRenderersFactory(Context context, int i, long j) {
        this(context, null, i, j);
    }

    @Deprecated
    public DefaultRenderersFactory(Context context, @Nullable DrmSessionManager<FrameworkMediaCrypto> dVar, int i, long j) {
        this.f15199g = context;
        this.f15201i = i;
        this.f15202j = j;
        this.f15200h = dVar;
    }

    @Override // com.google.android.exoplayer2.RenderersFactory
    /* renamed from: a */
    public Renderer[] mo22579a(Handler handler, VideoRendererEventListener fVar, AudioRendererEventListener dVar, TextOutput hVar, MetadataOutput dVar2, @Nullable DrmSessionManager<FrameworkMediaCrypto> dVar3) {
        DrmSessionManager<FrameworkMediaCrypto> dVar4 = dVar3 == null ? this.f15200h : dVar3;
        ArrayList<Renderer> arrayList = new ArrayList<>();
        m26386a(this.f15199g, dVar4, this.f15202j, handler, fVar, this.f15201i, arrayList);
        m26385a(this.f15199g, dVar4, m26388a(), handler, dVar, this.f15201i, arrayList);
        m26383a(this.f15199g, hVar, handler.getLooper(), this.f15201i, arrayList);
        m26384a(this.f15199g, dVar2, handler.getLooper(), this.f15201i, arrayList);
        m26387a(this.f15199g, handler, this.f15201i, arrayList);
        return (Renderer[]) arrayList.toArray(new Renderer[arrayList.size()]);
    }

    /* renamed from: a */
    protected void m26386a(Context context, @Nullable DrmSessionManager<FrameworkMediaCrypto> dVar, long j, Handler handler, VideoRendererEventListener fVar, int i, ArrayList<Renderer> arrayList) {
        arrayList.add(new MediaCodecVideoRenderer(context, MediaCodecSelector.f17419a, j, dVar, false, handler, fVar, 50));
        if (i != 0) {
            int size = arrayList.size();
            if (i == 2) {
                size--;
            }
            try {
                arrayList.add(size, (Renderer) Class.forName("com.google.android.exoplayer2.ext.vp9.LibvpxVideoRenderer").getConstructor(Boolean.TYPE, Long.TYPE, Handler.class, VideoRendererEventListener.class, Integer.TYPE).newInstance(true, Long.valueOf(j), handler, fVar, 50));
                Log.i(f15198f, "Loaded LibvpxVideoRenderer.");
            } catch (ClassNotFoundException unused) {
            } catch (Exception e) {
                throw new RuntimeException("Error instantiating VP9 extension", e);
            }
        }
    }

    /* renamed from: a */
    protected void m26385a(Context context, @Nullable DrmSessionManager<FrameworkMediaCrypto> dVar, AudioProcessor[] audioProcessorArr, Handler handler, AudioRendererEventListener dVar2, int i, ArrayList<Renderer> arrayList) {
        int i2;
        int i3;
        arrayList.add(new MediaCodecAudioRenderer(context, MediaCodecSelector.f17419a, dVar, false, handler, dVar2, AudioCapabilities.m26144a(context), audioProcessorArr));
        if (i != 0) {
            int size = arrayList.size();
            if (i == 2) {
                size--;
            }
            try {
                try {
                    i2 = size + 1;
                    try {
                        arrayList.add(size, (Renderer) Class.forName("com.google.android.exoplayer2.ext.opus.LibopusAudioRenderer").getConstructor(Handler.class, AudioRendererEventListener.class, AudioProcessor[].class).newInstance(handler, dVar2, audioProcessorArr));
                        Log.i(f15198f, "Loaded LibopusAudioRenderer.");
                    } catch (ClassNotFoundException unused) {
                    }
                } catch (ClassNotFoundException unused2) {
                    i2 = size;
                }
                try {
                    try {
                        i3 = i2 + 1;
                        try {
                            arrayList.add(i2, (Renderer) Class.forName("com.google.android.exoplayer2.ext.flac.LibflacAudioRenderer").getConstructor(Handler.class, AudioRendererEventListener.class, AudioProcessor[].class).newInstance(handler, dVar2, audioProcessorArr));
                            Log.i(f15198f, "Loaded LibflacAudioRenderer.");
                        } catch (ClassNotFoundException unused3) {
                        }
                    } catch (ClassNotFoundException unused4) {
                        i3 = i2;
                    }
                    try {
                        arrayList.add(i3, (Renderer) Class.forName("com.google.android.exoplayer2.ext.ffmpeg.FfmpegAudioRenderer").getConstructor(Handler.class, AudioRendererEventListener.class, AudioProcessor[].class).newInstance(handler, dVar2, audioProcessorArr));
                        Log.i(f15198f, "Loaded FfmpegAudioRenderer.");
                    } catch (ClassNotFoundException unused5) {
                    } catch (Exception e) {
                        throw new RuntimeException("Error instantiating FFmpeg extension", e);
                    }
                } catch (Exception e2) {
                    throw new RuntimeException("Error instantiating FLAC extension", e2);
                }
            } catch (Exception e3) {
                throw new RuntimeException("Error instantiating Opus extension", e3);
            }
        }
    }

    /* renamed from: a */
    protected void m26383a(Context context, TextOutput hVar, Looper looper, int i, ArrayList<Renderer> arrayList) {
        arrayList.add(new TextRenderer(hVar, looper));
    }

    /* renamed from: a */
    protected void m26384a(Context context, MetadataOutput dVar, Looper looper, int i, ArrayList<Renderer> arrayList) {
        arrayList.add(new MetadataRenderer(dVar, looper));
    }

    /* renamed from: a */
    protected AudioProcessor[] m26388a() {
        return new AudioProcessor[0];
    }
}
