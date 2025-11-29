package com.bumptech.glide.load.resource.p153d;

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
import com.bumptech.glide.load.engine.p146a.ArrayPool;
import com.bumptech.glide.load.engine.p146a.BitmapPool;
import com.bumptech.glide.load.resource.UnitTransformation;
import com.bumptech.glide.util.C2281l;
import com.bumptech.glide.util.LogTime;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Queue;

/* renamed from: com.bumptech.glide.load.resource.d.a */
/* loaded from: classes.dex */
public class ByteBufferGifDecoder implements ResourceDecoder<ByteBuffer, GifDrawable> {

    /* renamed from: a */
    private static final String f14002a = "BufferGifDecoder";

    /* renamed from: b */
    private static final C2233a f14003b = new C2233a();

    /* renamed from: c */
    private static final C2234b f14004c = new C2234b();

    /* renamed from: d */
    private final Context f14005d;

    /* renamed from: e */
    private final List<ImageHeaderParser> f14006e;

    /* renamed from: f */
    private final C2234b f14007f;

    /* renamed from: g */
    private final C2233a f14008g;

    /* renamed from: h */
    private final GifBitmapProvider f14009h;

    public ByteBufferGifDecoder(Context context) {
        this(context, Glide.m28640b(context).m28627j().m28762a(), Glide.m28640b(context).m28641b(), Glide.m28640b(context).m28637c());
    }

    public ByteBufferGifDecoder(Context context, List<ImageHeaderParser> list, BitmapPool eVar, ArrayPool bVar) {
        this(context, list, eVar, bVar, f14004c, f14003b);
    }

    @VisibleForTesting
    ByteBufferGifDecoder(Context context, List<ImageHeaderParser> list, BitmapPool eVar, ArrayPool bVar, C2234b bVar2, C2233a aVar) {
        this.f14005d = context.getApplicationContext();
        this.f14006e = list;
        this.f14008g = aVar;
        this.f14009h = new GifBitmapProvider(eVar, bVar);
        this.f14007f = bVar2;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public boolean mo27665a(@NonNull ByteBuffer byteBuffer, @NonNull Options fVar) throws IOException {
        return !((Boolean) fVar.m27924a(GifOptions.f14058b)).booleanValue() && ImageHeaderParserUtils.m28403a(this.f14006e, byteBuffer) == ImageHeaderParser.ImageType.GIF;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public GifDrawableResource mo27666a(@NonNull ByteBuffer byteBuffer, int i, int i2, @NonNull Options fVar) {
        GifHeaderParser a = this.f14007f.m27734a(byteBuffer);
        try {
            return m27739a(byteBuffer, i, i2, a, fVar);
        } finally {
            this.f14007f.m27735a(a);
        }
    }

    @Nullable
    /* renamed from: a */
    private GifDrawableResource m27739a(ByteBuffer byteBuffer, int i, int i2, GifHeaderParser cVar, Options fVar) {
        int i3;
        Bitmap.Config config;
        int i4;
        long a = LogTime.m27341a();
        try {
            GifHeader b = cVar.m28547b();
            if (b.m28553c() > 0 && b.m28552d() == 0) {
                if (fVar.m27924a(GifOptions.f14057a) == DecodeFormat.PREFER_RGB_565) {
                    i3 = i2;
                    config = Bitmap.Config.RGB_565;
                    i4 = i;
                } else {
                    i3 = i2;
                    config = Bitmap.Config.ARGB_8888;
                    i4 = i;
                }
                GifDecoder a2 = this.f14008g.m27736a(this.f14009h, b, byteBuffer, m27740a(b, i4, i3));
                a2.mo28528a(config);
                a2.mo28515e();
                Bitmap n = a2.mo28506n();
                if (n == null) {
                    if (Log.isLoggable(f14002a, 2)) {
                        Log.v(f14002a, "Decoded GIF from stream in " + LogTime.m27340a(a));
                    }
                    return null;
                }
                GifDrawableResource eVar = new GifDrawableResource(new GifDrawable(this.f14005d, a2, UnitTransformation.m27743a(), i, i2, n));
                if (Log.isLoggable(f14002a, 2)) {
                    Log.v(f14002a, "Decoded GIF from stream in " + LogTime.m27340a(a));
                }
                return eVar;
            }
            if (Log.isLoggable(f14002a, 2)) {
                Log.v(f14002a, "Decoded GIF from stream in " + LogTime.m27340a(a));
            }
            return null;
        } catch (Throwable th) {
            if (Log.isLoggable(f14002a, 2)) {
                Log.v(f14002a, "Decoded GIF from stream in " + LogTime.m27340a(a));
            }
            throw th;
        }
    }

    /* renamed from: a */
    private static int m27740a(GifHeader bVar, int i, int i2) {
        int min = Math.min(bVar.m28555a() / i2, bVar.m28554b() / i);
        int max = Math.max(1, min == 0 ? 0 : Integer.highestOneBit(min));
        if (Log.isLoggable(f14002a, 2) && max > 1) {
            Log.v(f14002a, "Downsampling GIF, sampleSize: " + max + ", target dimens: [" + i + "x" + i2 + "], actual dimens: [" + bVar.m28554b() + "x" + bVar.m28555a() + "]");
        }
        return max;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ByteBufferGifDecoder.java */
    @VisibleForTesting
    /* renamed from: com.bumptech.glide.load.resource.d.a$a */
    /* loaded from: classes.dex */
    public static class C2233a {
        C2233a() {
        }

        /* renamed from: a */
        GifDecoder m27736a(GifDecoder.AbstractC2036a aVar, GifHeader bVar, ByteBuffer byteBuffer, int i) {
            return new StandardGifDecoder(aVar, bVar, byteBuffer, i);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ByteBufferGifDecoder.java */
    @VisibleForTesting
    /* renamed from: com.bumptech.glide.load.resource.d.a$b */
    /* loaded from: classes.dex */
    public static class C2234b {

        /* renamed from: a */
        private final Queue<GifHeaderParser> f14010a = C2281l.m27314a(0);

        C2234b() {
        }

        /* renamed from: a */
        synchronized GifHeaderParser m27734a(ByteBuffer byteBuffer) {
            GifHeaderParser poll;
            poll = this.f14010a.poll();
            if (poll == null) {
                poll = new GifHeaderParser();
            }
            return poll.m28549a(byteBuffer);
        }

        /* renamed from: a */
        synchronized void m27735a(GifHeaderParser cVar) {
            cVar.m28551a();
            this.f14010a.offer(cVar);
        }
    }
}
