package tencent.p646u2;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.SystemClock;
import android.util.Log;
import com.bumptech.glide.load.ImageHeaderParser;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Queue;
import tencent.p118d3.C1479j;
import tencent.p118d3.LogTime;
import tencent.p149e2.GifHeader;
import tencent.p149e2.GifHeaderParser;
import tencent.p149e2.StandardGifDecoder;
import tencent.p212g2.C2088g;
import tencent.p212g2.DecodeFormat;
import tencent.p212g2.Options;
import tencent.p212g2.ResourceDecoder;
import tencent.p305j2.Resource;
import tencent.p336k2.ArrayPool;
import tencent.p336k2.BitmapPool;
import tencent.p491p2.UnitTransformation;
import tencent.p583s1.outline;
import tencent.p676v1.C5708a;

/* renamed from: tencent.u2.a */
/* loaded from: classes.dex */
public class ByteBufferGifDecoder implements ResourceDecoder<ByteBuffer, GifDrawable> {

    /* renamed from: f */
    public static final C5553a f20978f = new C5553a();

    /* renamed from: g */
    public static final C5554b f20979g = new C5554b();

    /* renamed from: a */
    public final Context f20980a;

    /* renamed from: b */
    public final List<ImageHeaderParser> f20981b;

    /* renamed from: c */
    public final C5554b f20982c;

    /* renamed from: d */
    public final C5553a f20983d;

    /* renamed from: e */
    public final GifBitmapProvider f20984e;

    /* compiled from: ByteBufferGifDecoder.java */
    /* renamed from: tencent.u2.a$a */
    /* loaded from: classes.dex */
    public static class C5553a {
    }

    /* compiled from: ByteBufferGifDecoder.java */
    /* renamed from: tencent.u2.a$b */
    /* loaded from: classes.dex */
    public static class C5554b {

        /* renamed from: a */
        public final Queue<GifHeaderParser> f20985a = new ArrayDeque(0);

        public C5554b() {
            char[] cArr = C1479j.f7212a;
        }

        /* renamed from: a */
        public synchronized void m3153a(GifHeaderParser dVar) {
            dVar.f8177b = null;
            dVar.f8178c = null;
            this.f20985a.offer(dVar);
        }
    }

    public ByteBufferGifDecoder(Context context, List<ImageHeaderParser> list, BitmapPool dVar, ArrayPool bVar) {
        C5554b bVar2 = f20979g;
        C5553a aVar = f20978f;
        this.f20980a = context.getApplicationContext();
        this.f20981b = list;
        this.f20983d = aVar;
        this.f20984e = new GifBitmapProvider(dVar, bVar);
        this.f20982c = bVar2;
    }

    /* renamed from: d */
    public static int m3154d(GifHeader cVar, int i, int i2) {
        int min = Math.min(cVar.f8171g / i2, cVar.f8170f / i);
        int max = Math.max(1, min == 0 ? 0 : Integer.highestOneBit(min));
        if (Log.isLoggable("BufferGifDecoder", 2) && max > 1) {
            Log.v("BufferGifDecoder", "Downsampling GIF, sampleSize: " + max + ", target dimens: [" + i + "x" + i2 + "], actual dimens: [" + cVar.f8170f + "x" + cVar.f8171g + "]");
        }
        return max;
    }

    @Override // tencent.p212g2.ResourceDecoder
    /* renamed from: a */
    public Resource<GifDrawable> mo3134a(ByteBuffer byteBuffer, int i, int i2, Options oVar) {
        GifHeaderParser dVar;
        ByteBuffer byteBuffer2 = byteBuffer;
        C5554b bVar = this.f20982c;
        synchronized (bVar) {
            GifHeaderParser poll = bVar.f20985a.poll();
            if (poll == null) {
                poll = new GifHeaderParser();
            }
            dVar = poll;
            dVar.f8177b = null;
            Arrays.fill(dVar.f8176a, (byte) 0);
            dVar.f8178c = new GifHeader();
            dVar.f8179d = 0;
            ByteBuffer asReadOnlyBuffer = byteBuffer2.asReadOnlyBuffer();
            dVar.f8177b = asReadOnlyBuffer;
            asReadOnlyBuffer.position(0);
            dVar.f8177b.order(ByteOrder.LITTLE_ENDIAN);
        }
        try {
            return m3155c(byteBuffer2, i, i2, dVar, oVar);
        } finally {
            this.f20982c.m3153a(dVar);
        }
    }

    @Override // tencent.p212g2.ResourceDecoder
    /* renamed from: b */
    public boolean mo3133b(ByteBuffer byteBuffer, Options oVar) {
        ImageHeaderParser.ImageType imageType;
        ByteBuffer byteBuffer2 = byteBuffer;
        if (!((Boolean) oVar.m8492c(GifOptions.f21023b)).booleanValue()) {
            List<ImageHeaderParser> list = this.f20981b;
            if (byteBuffer2 == null) {
                imageType = ImageHeaderParser.ImageType.UNKNOWN;
            } else {
                imageType = C5708a.m2906a0(list, new C2088g(byteBuffer2));
            }
            if (imageType == ImageHeaderParser.ImageType.GIF) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: c */
    public final GifDrawableResource m3155c(ByteBuffer byteBuffer, int i, int i2, GifHeaderParser dVar, Options oVar) {
        Bitmap.Config config;
        int i3 = LogTime.f7202b;
        long elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        try {
            GifHeader b = dVar.m8968b();
            if (b.f8167c > 0 && b.f8166b == 0) {
                if (oVar.m8492c(GifOptions.f21022a) == DecodeFormat.PREFER_RGB_565) {
                    config = Bitmap.Config.RGB_565;
                } else {
                    config = Bitmap.Config.ARGB_8888;
                }
                int d = m3154d(b, i, i2);
                C5553a aVar = this.f20983d;
                GifBitmapProvider bVar = this.f20984e;
                Objects.requireNonNull(aVar);
                StandardGifDecoder eVar = new StandardGifDecoder(bVar, b, byteBuffer, d);
                eVar.m8954i(config);
                eVar.f8191k = (eVar.f8191k + 1) % eVar.f8192l.f8167c;
                Bitmap b2 = eVar.mo8961b();
                if (b2 == null) {
                    return null;
                }
                GifDrawableResource eVar2 = new GifDrawableResource(new GifDrawable(this.f20980a, eVar, (UnitTransformation) UnitTransformation.f16883b, i, i2, b2));
                if (Log.isLoggable("BufferGifDecoder", 2)) {
                    StringBuilder T = outline.m3646T("Decoded GIF from stream in ");
                    T.append(LogTime.m9262a(elapsedRealtimeNanos));
                    Log.v("BufferGifDecoder", T.toString());
                }
                return eVar2;
            }
            if (Log.isLoggable("BufferGifDecoder", 2)) {
                StringBuilder T2 = outline.m3646T("Decoded GIF from stream in ");
                T2.append(LogTime.m9262a(elapsedRealtimeNanos));
                Log.v("BufferGifDecoder", T2.toString());
            }
            return null;
        } finally {
            if (Log.isLoggable("BufferGifDecoder", 2)) {
                StringBuilder T3 = outline.m3646T("Decoded GIF from stream in ");
                T3.append(LogTime.m9262a(elapsedRealtimeNanos));
                Log.v("BufferGifDecoder", T3.toString());
            }
        }
    }
}
