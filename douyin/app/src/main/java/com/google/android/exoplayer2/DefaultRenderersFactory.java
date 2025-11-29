package com.google.android.exoplayer2;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.audio.AudioProcessor;
import com.google.android.exoplayer2.audio.j;
import com.google.android.exoplayer2.drm.d;
import com.google.android.exoplayer2.drm.h;
import com.google.android.exoplayer2.mediacodec.b;
import com.google.android.exoplayer2.metadata.e;
import com.google.android.exoplayer2.text.i;
import com.google.android.exoplayer2.video.c;
import com.google.android.exoplayer2.video.f;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class DefaultRenderersFactory implements x {
    public static final long e = 5000;
    public static final int f = 0;
    public static final int g = 1;
    public static final int h = 2;
    private static final String i = "DefaultRenderersFactory";
    protected static final int j = 50;

    /* renamed from: a  reason: collision with root package name */
    private final Context f4438a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private final d<h> f4439b;

    /* renamed from: c  reason: collision with root package name */
    private final int f4440c;

    /* renamed from: d  reason: collision with root package name */
    private final long f4441d;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface ExtensionRendererMode {
    }

    public DefaultRenderersFactory(Context context) {
        this(context, 0);
    }

    protected void a(Context context, Handler handler, int i2, ArrayList<Renderer> arrayList) {
    }

    @Override // com.google.android.exoplayer2.x
    public Renderer[] a(Handler handler, f fVar, com.google.android.exoplayer2.audio.d dVar, com.google.android.exoplayer2.text.h hVar, com.google.android.exoplayer2.metadata.d dVar2, @Nullable d<h> dVar3) {
        d<h> dVar4 = dVar3 == null ? this.f4439b : dVar3;
        ArrayList<Renderer> arrayList = new ArrayList<>();
        a(this.f4438a, dVar4, this.f4441d, handler, fVar, this.f4440c, arrayList);
        a(this.f4438a, dVar4, a(), handler, dVar, this.f4440c, arrayList);
        a(this.f4438a, hVar, handler.getLooper(), this.f4440c, arrayList);
        a(this.f4438a, dVar2, handler.getLooper(), this.f4440c, arrayList);
        a(this.f4438a, handler, this.f4440c, arrayList);
        return (Renderer[]) arrayList.toArray(new Renderer[arrayList.size()]);
    }

    protected AudioProcessor[] a() {
        return new AudioProcessor[0];
    }

    @Deprecated
    public DefaultRenderersFactory(Context context, @Nullable d<h> dVar) {
        this(context, dVar, 0);
    }

    public DefaultRenderersFactory(Context context, int i2) {
        this(context, null, i2, e);
    }

    @Deprecated
    public DefaultRenderersFactory(Context context, @Nullable d<h> dVar, int i2) {
        this(context, dVar, i2, e);
    }

    public DefaultRenderersFactory(Context context, int i2, long j2) {
        this(context, null, i2, j2);
    }

    @Deprecated
    public DefaultRenderersFactory(Context context, @Nullable d<h> dVar, int i2, long j2) {
        this.f4438a = context;
        this.f4440c = i2;
        this.f4441d = j2;
        this.f4439b = dVar;
    }

    protected void a(Context context, @Nullable d<h> dVar, long j2, Handler handler, f fVar, int i2, ArrayList<Renderer> arrayList) {
        arrayList.add(new c(context, b.f4960a, j2, dVar, false, handler, fVar, 50));
        if (i2 != 0) {
            int size = arrayList.size();
            if (i2 == 2) {
                size--;
            }
            try {
                arrayList.add(size, (Renderer) Class.forName("com.google.android.exoplayer2.ext.vp9.LibvpxVideoRenderer").getConstructor(Boolean.TYPE, Long.TYPE, Handler.class, f.class, Integer.TYPE).newInstance(true, Long.valueOf(j2), handler, fVar, 50));
                Log.i(i, "Loaded LibvpxVideoRenderer.");
            } catch (ClassNotFoundException unused) {
            } catch (Exception e2) {
                throw new RuntimeException("Error instantiating VP9 extension", e2);
            }
        }
    }

    protected void a(Context context, @Nullable d<h> dVar, AudioProcessor[] audioProcessorArr, Handler handler, com.google.android.exoplayer2.audio.d dVar2, int i2, ArrayList<Renderer> arrayList) {
        int i3;
        int i4;
        arrayList.add(new j(context, b.f4960a, dVar, false, handler, dVar2, com.google.android.exoplayer2.audio.b.a(context), audioProcessorArr));
        if (i2 != 0) {
            int size = arrayList.size();
            if (i2 == 2) {
                size--;
            }
            try {
                try {
                    i3 = size + 1;
                    try {
                        arrayList.add(size, (Renderer) Class.forName("com.google.android.exoplayer2.ext.opus.LibopusAudioRenderer").getConstructor(Handler.class, com.google.android.exoplayer2.audio.d.class, AudioProcessor[].class).newInstance(handler, dVar2, audioProcessorArr));
                        Log.i(i, "Loaded LibopusAudioRenderer.");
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
                        arrayList.add(i3, (Renderer) Class.forName("com.google.android.exoplayer2.ext.flac.LibflacAudioRenderer").getConstructor(Handler.class, com.google.android.exoplayer2.audio.d.class, AudioProcessor[].class).newInstance(handler, dVar2, audioProcessorArr));
                        Log.i(i, "Loaded LibflacAudioRenderer.");
                    } catch (ClassNotFoundException unused3) {
                    }
                } catch (Exception e3) {
                    throw new RuntimeException("Error instantiating FLAC extension", e3);
                }
            } catch (ClassNotFoundException unused4) {
                i4 = i3;
            }
            try {
                arrayList.add(i4, (Renderer) Class.forName("com.google.android.exoplayer2.ext.ffmpeg.FfmpegAudioRenderer").getConstructor(Handler.class, com.google.android.exoplayer2.audio.d.class, AudioProcessor[].class).newInstance(handler, dVar2, audioProcessorArr));
                Log.i(i, "Loaded FfmpegAudioRenderer.");
            } catch (ClassNotFoundException unused5) {
            } catch (Exception e4) {
                throw new RuntimeException("Error instantiating FFmpeg extension", e4);
            }
        }
    }

    protected void a(Context context, com.google.android.exoplayer2.text.h hVar, Looper looper, int i2, ArrayList<Renderer> arrayList) {
        arrayList.add(new i(hVar, looper));
    }

    protected void a(Context context, com.google.android.exoplayer2.metadata.d dVar, Looper looper, int i2, ArrayList<Renderer> arrayList) {
        arrayList.add(new e(dVar, looper));
    }
}
