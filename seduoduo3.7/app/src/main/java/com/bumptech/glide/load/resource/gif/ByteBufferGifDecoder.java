package com.bumptech.glide.load.resource.gif;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.gifdecoder.GifDecoder;
import com.bumptech.glide.gifdecoder.GifHeader;
import com.bumptech.glide.gifdecoder.GifHeaderParser;
import com.bumptech.glide.gifdecoder.StandardGifDecoder;
import com.bumptech.glide.load.DecodeFormat;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.ImageHeaderParserUtils;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.ResourceDecoder;
import com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import com.bumptech.glide.load.resource.UnitTransformation;
import com.bumptech.glide.util.LogTime;
import com.bumptech.glide.util.Util;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Queue;

/* loaded from: classes.dex */
public class ByteBufferGifDecoder implements ResourceDecoder<ByteBuffer, GifDrawable> {

    /* renamed from: a */
    public static final GifDecoderFactory f12056a = new GifDecoderFactory();

    /* renamed from: b */
    public static final GifHeaderParserPool f12057b = new GifHeaderParserPool();

    /* renamed from: c */
    public final Context f12058c;

    /* renamed from: d */
    public final List<ImageHeaderParser> f12059d;

    /* renamed from: e */
    public final GifHeaderParserPool f12060e;

    /* renamed from: f */
    public final GifDecoderFactory f12061f;

    /* renamed from: g */
    public final GifBitmapProvider f12062g;

    /* JADX INFO: Access modifiers changed from: package-private */
    @VisibleForTesting
    /* loaded from: classes.dex */
    public static class GifDecoderFactory {
        /* renamed from: a */
        public GifDecoder m32430a(GifDecoder.BitmapProvider bitmapProvider, GifHeader gifHeader, ByteBuffer byteBuffer, int i) {
            return new StandardGifDecoder(bitmapProvider, gifHeader, byteBuffer, i);
        }
    }

    public ByteBufferGifDecoder(Context context, List<ImageHeaderParser> list, BitmapPool bitmapPool, ArrayPool arrayPool) {
        this(context, list, bitmapPool, arrayPool, f12057b, f12056a);
    }

    @VisibleForTesting
    public ByteBufferGifDecoder(Context context, List<ImageHeaderParser> list, BitmapPool bitmapPool, ArrayPool arrayPool, GifHeaderParserPool gifHeaderParserPool, GifDecoderFactory gifDecoderFactory) {
        this.f12058c = context.getApplicationContext();
        this.f12059d = list;
        this.f12061f = gifDecoderFactory;
        this.f12062g = new GifBitmapProvider(bitmapPool, arrayPool);
        this.f12060e = gifHeaderParserPool;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @VisibleForTesting
    /* loaded from: classes.dex */
    public static class GifHeaderParserPool {

        /* renamed from: a */
        public final Queue<GifHeaderParser> f12063a = Util.m32073a(0);

        /* renamed from: a */
        public synchronized GifHeaderParser m32428a(ByteBuffer byteBuffer) {
            GifHeaderParser poll;
            poll = this.f12063a.poll();
            if (poll == null) {
                poll = new GifHeaderParser();
            }
            return poll.m33071a(byteBuffer);
        }

        /* renamed from: a */
        public synchronized void m32429a(GifHeaderParser gifHeaderParser) {
            gifHeaderParser.m33073a();
            this.f12063a.offer(gifHeaderParser);
        }
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public boolean mo32371a(@NonNull ByteBuffer byteBuffer, @NonNull Options options) throws IOException {
        return !((Boolean) options.m33019a(GifOptions.f12104b)).booleanValue() && ImageHeaderParserUtils.m33031a(this.f12059d, byteBuffer) == ImageHeaderParser.ImageType.GIF;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public GifDrawableResource mo32372a(@NonNull ByteBuffer byteBuffer, int i, int i2, @NonNull Options options) {
        GifHeaderParser a = this.f12060e.m32428a(byteBuffer);
        try {
            return m32433a(byteBuffer, i, i2, a, options);
        } finally {
            this.f12060e.m32429a(a);
        }
    }

    @Nullable
    /* renamed from: a */
    public final GifDrawableResource m32433a(ByteBuffer byteBuffer, int i, int i2, GifHeaderParser gifHeaderParser, Options options) {
        Bitmap.Config config;
        long a = LogTime.m32096a();
        try {
            GifHeader c = gifHeaderParser.m33068c();
            if (c.m33076b() > 0 && c.m33075c() == 0) {
                if (options.m33019a(GifOptions.f12103a) == DecodeFormat.PREFER_RGB_565) {
                    config = Bitmap.Config.RGB_565;
                } else {
                    config = Bitmap.Config.ARGB_8888;
                }
                GifDecoder a2 = this.f12061f.m32430a(this.f12062g, c, byteBuffer, m32434a(c, i, i2));
                a2.mo33052a(config);
                a2.advance();
                Bitmap a3 = a2.mo33055a();
                if (a3 == null) {
                    return null;
                }
                GifDrawableResource gifDrawableResource = new GifDrawableResource(new GifDrawable(this.f12058c, a2, UnitTransformation.m32583a(), i, i2, a3));
                if (Log.isLoggable("BufferGifDecoder", 2)) {
                    Log.v("BufferGifDecoder", "Decoded GIF from stream in " + LogTime.m32095a(a));
                }
                return gifDrawableResource;
            }
            if (Log.isLoggable("BufferGifDecoder", 2)) {
                Log.v("BufferGifDecoder", "Decoded GIF from stream in " + LogTime.m32095a(a));
            }
            return null;
        } finally {
            if (Log.isLoggable("BufferGifDecoder", 2)) {
                Log.v("BufferGifDecoder", "Decoded GIF from stream in " + LogTime.m32095a(a));
            }
        }
    }

    /* renamed from: a */
    public static int m32434a(GifHeader gifHeader, int i, int i2) {
        int min = Math.min(gifHeader.m33077a() / i2, gifHeader.m33074d() / i);
        int max = Math.max(1, min == 0 ? 0 : Integer.highestOneBit(min));
        if (Log.isLoggable("BufferGifDecoder", 2) && max > 1) {
            Log.v("BufferGifDecoder", "Downsampling GIF, sampleSize: " + max + ", target dimens: [" + i + "x" + i2 + "], actual dimens: [" + gifHeader.m33074d() + "x" + gifHeader.m33077a() + "]");
        }
        return max;
    }
}
