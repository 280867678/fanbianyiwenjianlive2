package com.bumptech.glide.load.resource.p146d;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.Glide;
import com.bumptech.glide.gifdecoder.GifDecoder;
import com.bumptech.glide.gifdecoder.GifHeader;
import com.bumptech.glide.gifdecoder.GifHeaderParser;
import com.bumptech.glide.gifdecoder.StandardGifDecoder;
import com.bumptech.glide.load.DecodeFormat;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.ImageHeaderParserUtils;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.ResourceDecoder;
import com.bumptech.glide.load.engine.p139a.ArrayPool;
import com.bumptech.glide.load.engine.p139a.BitmapPool;
import com.bumptech.glide.load.resource.UnitTransformation;
import com.bumptech.glide.util.C1996l;
import com.bumptech.glide.util.LogTime;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Queue;

/* renamed from: com.bumptech.glide.load.resource.d.a */
/* loaded from: classes.dex */
public class ByteBufferGifDecoder implements ResourceDecoder<ByteBuffer, GifDrawable> {

    /* renamed from: a */
    private static final String f12258a = "BufferGifDecoder";

    /* renamed from: b */
    private static final C1948a f12259b = new C1948a();

    /* renamed from: c */
    private static final C1949b f12260c = new C1949b();

    /* renamed from: d */
    private final Context f12261d;

    /* renamed from: e */
    private final List<ImageHeaderParser> f12262e;

    /* renamed from: f */
    private final C1949b f12263f;

    /* renamed from: g */
    private final C1948a f12264g;

    /* renamed from: h */
    private final GifBitmapProvider f12265h;

    public ByteBufferGifDecoder(Context context) {
        this(context, Glide.m25507b(context).m25494j().m25629a(), Glide.m25507b(context).m25508b(), Glide.m25507b(context).m25504c());
    }

    public ByteBufferGifDecoder(Context context, List<ImageHeaderParser> list, BitmapPool eVar, ArrayPool bVar) {
        this(context, list, eVar, bVar, f12260c, f12259b);
    }

    @VisibleForTesting
    ByteBufferGifDecoder(Context context, List<ImageHeaderParser> list, BitmapPool eVar, ArrayPool bVar, C1949b bVar2, C1948a aVar) {
        this.f12261d = context.getApplicationContext();
        this.f12262e = list;
        this.f12264g = aVar;
        this.f12265h = new GifBitmapProvider(eVar, bVar);
        this.f12263f = bVar2;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public boolean mo24532a(@NonNull ByteBuffer byteBuffer, @NonNull Options fVar) throws IOException {
        return !((Boolean) fVar.m24791a(GifOptions.f12314b)).booleanValue() && ImageHeaderParserUtils.m25270a(this.f12262e, byteBuffer) == ImageHeaderParser.ImageType.GIF;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public GifDrawableResource mo24533a(@NonNull ByteBuffer byteBuffer, int i, int i2, @NonNull Options fVar) {
        GifHeaderParser a = this.f12263f.m24601a(byteBuffer);
        try {
            return m24606a(byteBuffer, i, i2, a, fVar);
        } finally {
            this.f12263f.m24602a(a);
        }
    }

    @Nullable
    /* renamed from: a */
    private GifDrawableResource m24606a(ByteBuffer byteBuffer, int i, int i2, GifHeaderParser cVar, Options fVar) {
        int i3;
        Bitmap.Config config;
        int i4;
        long a = LogTime.m24208a();
        try {
            GifHeader b = cVar.m25414b();
            if (b.m25420c() > 0 && b.m25419d() == 0) {
                if (fVar.m24791a(GifOptions.f12313a) == DecodeFormat.PREFER_RGB_565) {
                    i3 = i2;
                    config = Bitmap.Config.RGB_565;
                    i4 = i;
                } else {
                    i3 = i2;
                    config = Bitmap.Config.ARGB_8888;
                    i4 = i;
                }
                GifDecoder a2 = this.f12264g.m24603a(this.f12265h, b, byteBuffer, m24607a(b, i4, i3));
                a2.mo25395a(config);
                a2.mo25382e();
                Bitmap n = a2.mo25373n();
                if (n == null) {
                    if (Log.isLoggable(f12258a, 2)) {
                        Log.v(f12258a, "Decoded GIF from stream in " + LogTime.m24207a(a));
                    }
                    return null;
                }
                GifDrawableResource eVar = new GifDrawableResource(new GifDrawable(this.f12261d, a2, UnitTransformation.m24610a(), i, i2, n));
                if (Log.isLoggable(f12258a, 2)) {
                    Log.v(f12258a, "Decoded GIF from stream in " + LogTime.m24207a(a));
                }
                return eVar;
            }
            if (Log.isLoggable(f12258a, 2)) {
                Log.v(f12258a, "Decoded GIF from stream in " + LogTime.m24207a(a));
            }
            return null;
        } catch (Throwable th) {
            if (Log.isLoggable(f12258a, 2)) {
                Log.v(f12258a, "Decoded GIF from stream in " + LogTime.m24207a(a));
            }
            throw th;
        }
    }

    /* renamed from: a */
    private static int m24607a(GifHeader bVar, int i, int i2) {
        int min = Math.min(bVar.m25422a() / i2, bVar.m25421b() / i);
        int max = Math.max(1, min == 0 ? 0 : Integer.highestOneBit(min));
        if (Log.isLoggable(f12258a, 2) && max > 1) {
            Log.v(f12258a, "Downsampling GIF, sampleSize: " + max + ", target dimens: [" + i + "x" + i2 + "], actual dimens: [" + bVar.m25421b() + "x" + bVar.m25422a() + "]");
        }
        return max;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ByteBufferGifDecoder.java */
    @VisibleForTesting
    /* renamed from: com.bumptech.glide.load.resource.d.a$a */
    /* loaded from: classes.dex */
    public static class C1948a {
        C1948a() {
        }

        /* renamed from: a */
        GifDecoder m24603a(GifDecoder.AbstractC1752a aVar, GifHeader bVar, ByteBuffer byteBuffer, int i) {
            return new StandardGifDecoder(aVar, bVar, byteBuffer, i);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ByteBufferGifDecoder.java */
    @VisibleForTesting
    /* renamed from: com.bumptech.glide.load.resource.d.a$b */
    /* loaded from: classes.dex */
    public static class C1949b {

        /* renamed from: a */
        private final Queue<GifHeaderParser> f12266a = C1996l.m24181a(0);

        C1949b() {
        }

        /* renamed from: a */
        synchronized GifHeaderParser m24601a(ByteBuffer byteBuffer) {
            GifHeaderParser poll;
            poll = this.f12266a.poll();
            if (poll == null) {
                poll = new GifHeaderParser();
            }
            return poll.m25416a(byteBuffer);
        }

        /* renamed from: a */
        synchronized void m24602a(GifHeaderParser cVar) {
            cVar.m25418a();
            this.f12266a.offer(cVar);
        }
    }
}
