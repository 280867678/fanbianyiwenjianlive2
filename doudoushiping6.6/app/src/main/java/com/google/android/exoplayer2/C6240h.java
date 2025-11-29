package com.google.android.exoplayer2;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.support.annotation.AbstractC0209ag;
import android.util.Log;
import com.google.android.exoplayer2.audio.AbstractC5982e;
import com.google.android.exoplayer2.audio.AudioProcessor;
import com.google.android.exoplayer2.audio.C5977c;
import com.google.android.exoplayer2.audio.C5997k;
import com.google.android.exoplayer2.drm.AbstractC6065d;
import com.google.android.exoplayer2.drm.C6077h;
import com.google.android.exoplayer2.mediacodec.AbstractC6263b;
import com.google.android.exoplayer2.metadata.AbstractC6271d;
import com.google.android.exoplayer2.metadata.C6272e;
import com.google.android.exoplayer2.text.AbstractC6667j;
import com.google.android.exoplayer2.text.C6668k;
import com.google.android.exoplayer2.video.AbstractC6863f;
import com.google.android.exoplayer2.video.C6855c;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;

/* renamed from: com.google.android.exoplayer2.h */
/* loaded from: classes4.dex */
public class C6240h implements AbstractC5953ac {

    /* renamed from: a */
    public static final long f19327a = 5000;

    /* renamed from: b */
    public static final int f19328b = 0;

    /* renamed from: c */
    public static final int f19329c = 1;

    /* renamed from: d */
    public static final int f19330d = 2;

    /* renamed from: e */
    protected static final int f19331e = 50;

    /* renamed from: f */
    private static final String f19332f = "DefaultRenderersFactory";

    /* renamed from: g */
    private final Context f19333g;
    @AbstractC0209ag

    /* renamed from: h */
    private final AbstractC6065d<C6077h> f19334h;

    /* renamed from: i */
    private final int f19335i;

    /* renamed from: j */
    private final long f19336j;

    @Retention(RetentionPolicy.SOURCE)
    /* renamed from: com.google.android.exoplayer2.h$a */
    /* loaded from: classes3.dex */
    public @interface AbstractC6241a {
    }

    /* renamed from: a */
    protected void m50132a(Context context, Handler handler, int i, ArrayList<AbstractC6884z> arrayList) {
    }

    public C6240h(Context context) {
        this(context, 0);
    }

    @Deprecated
    public C6240h(Context context, @AbstractC0209ag AbstractC6065d<C6077h> dVar) {
        this(context, dVar, 0);
    }

    public C6240h(Context context, int i) {
        this(context, null, i, f19327a);
    }

    @Deprecated
    public C6240h(Context context, @AbstractC0209ag AbstractC6065d<C6077h> dVar, int i) {
        this(context, dVar, i, f19327a);
    }

    public C6240h(Context context, int i, long j) {
        this(context, null, i, j);
    }

    @Deprecated
    public C6240h(Context context, @AbstractC0209ag AbstractC6065d<C6077h> dVar, int i, long j) {
        this.f19333g = context;
        this.f19335i = i;
        this.f19336j = j;
        this.f19334h = dVar;
    }

    @Override // com.google.android.exoplayer2.AbstractC5953ac
    /* renamed from: a */
    public AbstractC6884z[] mo50127a(Handler handler, AbstractC6863f fVar, AbstractC5982e eVar, AbstractC6667j jVar, AbstractC6271d dVar, @AbstractC0209ag AbstractC6065d<C6077h> dVar2) {
        AbstractC6065d<C6077h> dVar3 = dVar2 == null ? this.f19334h : dVar2;
        ArrayList<AbstractC6884z> arrayList = new ArrayList<>();
        AbstractC6065d<C6077h> dVar4 = dVar3;
        m50131a(this.f19333g, dVar4, this.f19336j, handler, fVar, this.f19335i, arrayList);
        m50130a(this.f19333g, dVar4, m50133a(), handler, eVar, this.f19335i, arrayList);
        m50128a(this.f19333g, jVar, handler.getLooper(), this.f19335i, arrayList);
        m50129a(this.f19333g, dVar, handler.getLooper(), this.f19335i, arrayList);
        m50132a(this.f19333g, handler, this.f19335i, arrayList);
        return (AbstractC6884z[]) arrayList.toArray(new AbstractC6884z[arrayList.size()]);
    }

    /* renamed from: a */
    protected void m50131a(Context context, @AbstractC0209ag AbstractC6065d<C6077h> dVar, long j, Handler handler, AbstractC6863f fVar, int i, ArrayList<AbstractC6884z> arrayList) {
        arrayList.add(new C6855c(context, AbstractC6263b.f19546a, j, dVar, false, handler, fVar, 50));
        if (i != 0) {
            int size = arrayList.size();
            if (i == 2) {
                size--;
            }
            try {
                arrayList.add(size, (AbstractC6884z) Class.forName("com.google.android.exoplayer2.ext.vp9.LibvpxVideoRenderer").getConstructor(Boolean.TYPE, Long.TYPE, Handler.class, AbstractC6863f.class, Integer.TYPE).newInstance(true, Long.valueOf(j), handler, fVar, 50));
                Log.i(f19332f, "Loaded LibvpxVideoRenderer.");
            } catch (ClassNotFoundException unused) {
            } catch (Exception e) {
                throw new RuntimeException("Error instantiating VP9 extension", e);
            }
        }
    }

    /* renamed from: a */
    protected void m50130a(Context context, @AbstractC0209ag AbstractC6065d<C6077h> dVar, AudioProcessor[] audioProcessorArr, Handler handler, AbstractC5982e eVar, int i, ArrayList<AbstractC6884z> arrayList) {
        int i2;
        int i3;
        arrayList.add(new C5997k(context, AbstractC6263b.f19546a, dVar, false, handler, eVar, C5977c.m50925a(context), audioProcessorArr));
        if (i != 0) {
            int size = arrayList.size();
            if (i == 2) {
                size--;
            }
            try {
                try {
                    i2 = size + 1;
                    try {
                        arrayList.add(size, (AbstractC6884z) Class.forName("com.google.android.exoplayer2.ext.opus.LibopusAudioRenderer").getConstructor(Handler.class, AbstractC5982e.class, AudioProcessor[].class).newInstance(handler, eVar, audioProcessorArr));
                        Log.i(f19332f, "Loaded LibopusAudioRenderer.");
                    } catch (ClassNotFoundException unused) {
                    }
                } catch (ClassNotFoundException unused2) {
                    i2 = size;
                }
                try {
                    try {
                        i3 = i2 + 1;
                        try {
                            arrayList.add(i2, (AbstractC6884z) Class.forName("com.google.android.exoplayer2.ext.flac.LibflacAudioRenderer").getConstructor(Handler.class, AbstractC5982e.class, AudioProcessor[].class).newInstance(handler, eVar, audioProcessorArr));
                            Log.i(f19332f, "Loaded LibflacAudioRenderer.");
                        } catch (ClassNotFoundException unused3) {
                        }
                    } catch (ClassNotFoundException unused4) {
                        i3 = i2;
                    }
                    try {
                        arrayList.add(i3, (AbstractC6884z) Class.forName("com.google.android.exoplayer2.ext.ffmpeg.FfmpegAudioRenderer").getConstructor(Handler.class, AbstractC5982e.class, AudioProcessor[].class).newInstance(handler, eVar, audioProcessorArr));
                        Log.i(f19332f, "Loaded FfmpegAudioRenderer.");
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
    protected void m50128a(Context context, AbstractC6667j jVar, Looper looper, int i, ArrayList<AbstractC6884z> arrayList) {
        arrayList.add(new C6668k(jVar, looper));
    }

    /* renamed from: a */
    protected void m50129a(Context context, AbstractC6271d dVar, Looper looper, int i, ArrayList<AbstractC6884z> arrayList) {
        arrayList.add(new C6272e(dVar, looper));
    }

    /* renamed from: a */
    protected AudioProcessor[] m50133a() {
        return new AudioProcessor[0];
    }
}
