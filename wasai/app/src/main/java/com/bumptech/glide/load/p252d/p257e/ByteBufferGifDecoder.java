package com.bumptech.glide.load.p252d.p257e;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.Log;
import com.bumptech.glide.load.DecodeFormat;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.ImageHeaderParserUtils;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.ResourceDecoder;
import com.bumptech.glide.load.p245b.p246a.ArrayPool;
import com.bumptech.glide.load.p245b.p246a.BitmapPool;
import com.bumptech.glide.load.p252d.UnitTransformation;
import com.bumptech.glide.p234b.GifDecoder;
import com.bumptech.glide.p234b.GifHeader;
import com.bumptech.glide.p234b.GifHeaderParser;
import com.bumptech.glide.p234b.StandardGifDecoder;
import com.bumptech.glide.p241g.C2726k;
import com.bumptech.glide.p241g.LogTime;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Queue;

/* renamed from: com.bumptech.glide.load.d.e.a */
/* loaded from: classes.dex */
public class ByteBufferGifDecoder implements ResourceDecoder<ByteBuffer, GifDrawable> {

    /* renamed from: a */
    private static final C2892a f14279a = new C2892a();

    /* renamed from: b */
    private static final C2893b f14280b = new C2893b();

    /* renamed from: c */
    private final Context f14281c;

    /* renamed from: d */
    private final List<ImageHeaderParser> f14282d;

    /* renamed from: e */
    private final C2893b f14283e;

    /* renamed from: f */
    private final C2892a f14284f;

    /* renamed from: g */
    private final GifBitmapProvider f14285g;

    public ByteBufferGifDecoder(Context context, List<ImageHeaderParser> list, BitmapPool eVar, ArrayPool bVar) {
        this(context, list, eVar, bVar, f14280b, f14279a);
    }

    ByteBufferGifDecoder(Context context, List<ImageHeaderParser> list, BitmapPool eVar, ArrayPool bVar, C2893b bVar2, C2892a aVar) {
        this.f14281c = context.getApplicationContext();
        this.f14282d = list;
        this.f14284f = aVar;
        this.f14285g = new GifBitmapProvider(eVar, bVar);
        this.f14283e = bVar2;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public boolean mo10474a(ByteBuffer byteBuffer, Options jVar) throws IOException {
        return !((Boolean) jVar.m10479a(GifOptions.f14325b)).booleanValue() && ImageHeaderParserUtils.m10489a(this.f14282d, byteBuffer) == ImageHeaderParser.ImageType.GIF;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public GifDrawableResource mo10475a(ByteBuffer byteBuffer, int i, int i2, Options jVar) {
        GifHeaderParser a = this.f14283e.m10553a(byteBuffer);
        try {
            return m10558a(byteBuffer, i, i2, a, jVar);
        } finally {
            this.f14283e.m10554a(a);
        }
    }

    /* renamed from: a */
    private GifDrawableResource m10558a(ByteBuffer byteBuffer, int i, int i2, GifHeaderParser dVar, Options jVar) {
        long a = LogTime.m11226a();
        try {
            GifHeader b = dVar.m11517b();
            if (b.m11522c() > 0 && b.m11521d() == 0) {
                Bitmap.Config config = jVar.m10479a(GifOptions.f14324a) == DecodeFormat.PREFER_RGB_565 ? Bitmap.Config.RGB_565 : Bitmap.Config.ARGB_8888;
                GifDecoder a2 = this.f14284f.m10555a(this.f14285g, b, byteBuffer, m10559a(b, i, i2));
                a2.mo11499a(config);
                a2.mo11495b();
                Bitmap h = a2.mo11487h();
                if (h == null) {
                    if (Log.isLoggable("BufferGifDecoder", 2)) {
                        Log.v("BufferGifDecoder", "Decoded GIF from stream in " + LogTime.m11225a(a));
                    }
                    return null;
                }
                GifDrawableResource eVar = new GifDrawableResource(new GifDrawable(this.f14281c, a2, UnitTransformation.m10589a(), i, i2, h));
                if (Log.isLoggable("BufferGifDecoder", 2)) {
                    Log.v("BufferGifDecoder", "Decoded GIF from stream in " + LogTime.m11225a(a));
                }
                return eVar;
            }
            if (Log.isLoggable("BufferGifDecoder", 2)) {
                Log.v("BufferGifDecoder", "Decoded GIF from stream in " + LogTime.m11225a(a));
            }
            return null;
        } catch (Throwable th) {
            if (Log.isLoggable("BufferGifDecoder", 2)) {
                Log.v("BufferGifDecoder", "Decoded GIF from stream in " + LogTime.m11225a(a));
            }
            throw th;
        }
    }

    /* renamed from: a */
    private static int m10559a(GifHeader cVar, int i, int i2) {
        int min = Math.min(cVar.m11524a() / i2, cVar.m11523b() / i);
        int max = Math.max(1, min == 0 ? 0 : Integer.highestOneBit(min));
        if (Log.isLoggable("BufferGifDecoder", 2) && max > 1) {
            Log.v("BufferGifDecoder", "Downsampling GIF, sampleSize: " + max + ", target dimens: [" + i + "x" + i2 + "], actual dimens: [" + cVar.m11523b() + "x" + cVar.m11524a() + "]");
        }
        return max;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ByteBufferGifDecoder.java */
    /* renamed from: com.bumptech.glide.load.d.e.a$a */
    /* loaded from: classes.dex */
    public static class C2892a {
        C2892a() {
        }

        /* renamed from: a */
        GifDecoder m10555a(GifDecoder.AbstractC2697a aVar, GifHeader cVar, ByteBuffer byteBuffer, int i) {
            return new StandardGifDecoder(aVar, cVar, byteBuffer, i);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ByteBufferGifDecoder.java */
    /* renamed from: com.bumptech.glide.load.d.e.a$b */
    /* loaded from: classes.dex */
    public static class C2893b {

        /* renamed from: a */
        private final Queue<GifHeaderParser> f14286a = C2726k.m11206a(0);

        C2893b() {
        }

        /* renamed from: a */
        synchronized GifHeaderParser m10553a(ByteBuffer byteBuffer) {
            GifHeaderParser poll;
            poll = this.f14286a.poll();
            if (poll == null) {
                poll = new GifHeaderParser();
            }
            return poll.m11518a(byteBuffer);
        }

        /* renamed from: a */
        synchronized void m10554a(GifHeaderParser dVar) {
            dVar.m11520a();
            this.f14286a.offer(dVar);
        }
    }
}
