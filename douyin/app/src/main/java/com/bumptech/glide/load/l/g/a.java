package com.bumptech.glide.load.l.g;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.c;
import com.bumptech.glide.gifdecoder.GifDecoder;
import com.bumptech.glide.gifdecoder.e;
import com.bumptech.glide.load.DecodeFormat;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.f;
import com.bumptech.glide.load.g;
import com.bumptech.glide.util.l;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Queue;

/* compiled from: ByteBufferGifDecoder.java */
/* loaded from: classes.dex */
public class a implements g<ByteBuffer, c> {
    private static final String f = "BufferGifDecoder";
    private static final C0156a g = new C0156a();
    private static final b h = new b();

    /* renamed from: a  reason: collision with root package name */
    private final Context f4032a;

    /* renamed from: b  reason: collision with root package name */
    private final List<ImageHeaderParser> f4033b;

    /* renamed from: c  reason: collision with root package name */
    private final b f4034c;

    /* renamed from: d  reason: collision with root package name */
    private final C0156a f4035d;
    private final com.bumptech.glide.load.l.g.b e;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ByteBufferGifDecoder.java */
    @VisibleForTesting
    /* renamed from: com.bumptech.glide.load.l.g.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0156a {
        C0156a() {
        }

        GifDecoder a(GifDecoder.a aVar, com.bumptech.glide.gifdecoder.b bVar, ByteBuffer byteBuffer, int i) {
            return new e(aVar, bVar, byteBuffer, i);
        }
    }

    public a(Context context) {
        this(context, c.a(context).h().a(), c.a(context).d(), c.a(context).c());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ByteBufferGifDecoder.java */
    @VisibleForTesting
    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        private final Queue<com.bumptech.glide.gifdecoder.c> f4036a = l.a(0);

        b() {
        }

        synchronized com.bumptech.glide.gifdecoder.c a(ByteBuffer byteBuffer) {
            com.bumptech.glide.gifdecoder.c poll;
            poll = this.f4036a.poll();
            if (poll == null) {
                poll = new com.bumptech.glide.gifdecoder.c();
            }
            return poll.a(byteBuffer);
        }

        synchronized void a(com.bumptech.glide.gifdecoder.c cVar) {
            cVar.a();
            this.f4036a.offer(cVar);
        }
    }

    public boolean a(@NonNull ByteBuffer byteBuffer, @NonNull f fVar) throws IOException {
        return !((Boolean) fVar.a(i.f4048b)).booleanValue() && com.bumptech.glide.load.b.a(this.f4033b, byteBuffer) == ImageHeaderParser.ImageType.GIF;
    }

    public a(Context context, List<ImageHeaderParser> list, com.bumptech.glide.load.engine.z.e eVar, com.bumptech.glide.load.engine.z.b bVar) {
        this(context, list, eVar, bVar, h, g);
    }

    public e a(@NonNull ByteBuffer byteBuffer, int i, int i2, @NonNull f fVar) {
        com.bumptech.glide.gifdecoder.c a2 = this.f4034c.a(byteBuffer);
        try {
            return a(byteBuffer, i, i2, a2, fVar);
        } finally {
            this.f4034c.a(a2);
        }
    }

    @VisibleForTesting
    a(Context context, List<ImageHeaderParser> list, com.bumptech.glide.load.engine.z.e eVar, com.bumptech.glide.load.engine.z.b bVar, b bVar2, C0156a aVar) {
        this.f4032a = context.getApplicationContext();
        this.f4033b = list;
        this.f4035d = aVar;
        this.e = new com.bumptech.glide.load.l.g.b(eVar, bVar);
        this.f4034c = bVar2;
    }

    @Nullable
    private e a(ByteBuffer byteBuffer, int i, int i2, com.bumptech.glide.gifdecoder.c cVar, f fVar) {
        Bitmap.Config config;
        long a2 = com.bumptech.glide.util.g.a();
        try {
            com.bumptech.glide.gifdecoder.b c2 = cVar.c();
            if (c2.b() > 0 && c2.c() == 0) {
                if (fVar.a(i.f4047a) == DecodeFormat.PREFER_RGB_565) {
                    config = Bitmap.Config.RGB_565;
                } else {
                    config = Bitmap.Config.ARGB_8888;
                }
                GifDecoder a3 = this.f4035d.a(this.e, c2, byteBuffer, a(c2, i, i2));
                a3.a(config);
                a3.X();
                Bitmap W = a3.W();
                if (W == null) {
                    return null;
                }
                e eVar = new e(new c(this.f4032a, a3, com.bumptech.glide.load.l.c.a(), i, i2, W));
                if (Log.isLoggable(f, 2)) {
                    Log.v(f, "Decoded GIF from stream in " + com.bumptech.glide.util.g.a(a2));
                }
                return eVar;
            }
            if (Log.isLoggable(f, 2)) {
                Log.v(f, "Decoded GIF from stream in " + com.bumptech.glide.util.g.a(a2));
            }
            return null;
        } finally {
            if (Log.isLoggable(f, 2)) {
                Log.v(f, "Decoded GIF from stream in " + com.bumptech.glide.util.g.a(a2));
            }
        }
    }

    private static int a(com.bumptech.glide.gifdecoder.b bVar, int i, int i2) {
        int min = Math.min(bVar.a() / i2, bVar.d() / i);
        int max = Math.max(1, min == 0 ? 0 : Integer.highestOneBit(min));
        if (Log.isLoggable(f, 2) && max > 1) {
            Log.v(f, "Downsampling GIF, sampleSize: " + max + ", target dimens: [" + i + "x" + i2 + "], actual dimens: [" + bVar.d() + "x" + bVar.a() + "]");
        }
        return max;
    }
}
