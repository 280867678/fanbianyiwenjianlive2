package com.bumptech.glide.load.p285q.p290h;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.Log;
import com.bumptech.glide.load.AbstractC3617l;
import com.bumptech.glide.load.C3602f;
import com.bumptech.glide.load.C3615j;
import com.bumptech.glide.load.EnumC3569b;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.p279o.p280a0.AbstractC3627b;
import com.bumptech.glide.load.p279o.p280a0.AbstractC3632e;
import com.bumptech.glide.load.p285q.C3829c;
import com.bumptech.glide.p293o.AbstractC3960a;
import com.bumptech.glide.p293o.C3963c;
import com.bumptech.glide.p293o.C3964d;
import com.bumptech.glide.p293o.C3965e;
import com.bumptech.glide.p300t.C4024f;
import com.bumptech.glide.p300t.C4030k;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Queue;

/* renamed from: com.bumptech.glide.load.q.h.a */
/* loaded from: classes.dex */
public class C3900a implements AbstractC3617l<ByteBuffer, C3904c> {

    /* renamed from: a */
    private static final C3901a f14812a = new C3901a();

    /* renamed from: b */
    private static final C3902b f14813b = new C3902b();

    /* renamed from: c */
    private final Context f14814c;

    /* renamed from: d */
    private final List<ImageHeaderParser> f14815d;

    /* renamed from: e */
    private final C3902b f14816e;

    /* renamed from: f */
    private final C3901a f14817f;

    /* renamed from: g */
    private final C3903b f14818g;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.bumptech.glide.load.q.h.a$a */
    /* loaded from: classes.dex */
    public static class C3901a {
        C3901a() {
        }

        /* renamed from: a */
        AbstractC3960a m14301a(AbstractC3960a.AbstractC3961a abstractC3961a, C3963c c3963c, ByteBuffer byteBuffer, int i) {
            return new C3965e(abstractC3961a, c3963c, byteBuffer, i);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.bumptech.glide.load.q.h.a$b */
    /* loaded from: classes.dex */
    public static class C3902b {

        /* renamed from: a */
        private final Queue<C3964d> f14819a = C4030k.m13865f(0);

        C3902b() {
        }

        /* renamed from: a */
        synchronized C3964d m14300a(ByteBuffer byteBuffer) {
            C3964d poll;
            poll = this.f14819a.poll();
            if (poll == null) {
                poll = new C3964d();
            }
            return poll.m14087p(byteBuffer);
        }

        /* renamed from: b */
        synchronized void m14299b(C3964d c3964d) {
            c3964d.m14102a();
            this.f14819a.offer(c3964d);
        }
    }

    public C3900a(Context context, List<ImageHeaderParser> list, AbstractC3632e abstractC3632e, AbstractC3627b abstractC3627b) {
        this(context, list, abstractC3632e, abstractC3627b, f14813b, f14812a);
    }

    C3900a(Context context, List<ImageHeaderParser> list, AbstractC3632e abstractC3632e, AbstractC3627b abstractC3627b, C3902b c3902b, C3901a c3901a) {
        this.f14814c = context.getApplicationContext();
        this.f14815d = list;
        this.f14817f = c3901a;
        this.f14818g = new C3903b(abstractC3632e, abstractC3627b);
        this.f14816e = c3902b;
    }

    /* renamed from: c */
    private C3907e m14305c(ByteBuffer byteBuffer, int i, int i2, C3964d c3964d, C3615j c3615j) {
        long m13888b = C4024f.m13888b();
        try {
            C3963c m14100c = c3964d.m14100c();
            if (m14100c.m14105b() > 0 && m14100c.m14104c() == 0) {
                Bitmap.Config config = c3615j.m14837b(C3915i.f14860a) == EnumC3569b.PREFER_RGB_565 ? Bitmap.Config.RGB_565 : Bitmap.Config.ARGB_8888;
                AbstractC3960a m14301a = this.f14817f.m14301a(this.f14818g, m14100c, byteBuffer, m14303e(m14100c, i, i2));
                m14301a.mo14080e(config);
                m14301a.mo14083b();
                Bitmap mo14084a = m14301a.mo14084a();
                if (mo14084a == null) {
                    return null;
                }
                C3907e c3907e = new C3907e(new C3904c(this.f14814c, m14301a, C3829c.m14457b(), i, i2, mo14084a));
                if (Log.isLoggable("BufferGifDecoder", 2)) {
                    Log.v("BufferGifDecoder", "Decoded GIF from stream in " + C4024f.m13889a(m13888b));
                }
                return c3907e;
            }
            if (Log.isLoggable("BufferGifDecoder", 2)) {
                Log.v("BufferGifDecoder", "Decoded GIF from stream in " + C4024f.m13889a(m13888b));
            }
            return null;
        } finally {
            if (Log.isLoggable("BufferGifDecoder", 2)) {
                Log.v("BufferGifDecoder", "Decoded GIF from stream in " + C4024f.m13889a(m13888b));
            }
        }
    }

    /* renamed from: e */
    private static int m14303e(C3963c c3963c, int i, int i2) {
        int min = Math.min(c3963c.m14106a() / i2, c3963c.m14103d() / i);
        int max = Math.max(1, min == 0 ? 0 : Integer.highestOneBit(min));
        if (Log.isLoggable("BufferGifDecoder", 2) && max > 1) {
            Log.v("BufferGifDecoder", "Downsampling GIF, sampleSize: " + max + ", target dimens: [" + i + "x" + i2 + "], actual dimens: [" + c3963c.m14103d() + "x" + c3963c.m14106a() + "]");
        }
        return max;
    }

    @Override // com.bumptech.glide.load.AbstractC3617l
    /* renamed from: d */
    public C3907e mo14253b(ByteBuffer byteBuffer, int i, int i2, C3615j c3615j) {
        C3964d m14300a = this.f14816e.m14300a(byteBuffer);
        try {
            return m14305c(byteBuffer, i, i2, m14300a, c3615j);
        } finally {
            this.f14816e.m14299b(m14300a);
        }
    }

    @Override // com.bumptech.glide.load.AbstractC3617l
    /* renamed from: f */
    public boolean mo14254a(ByteBuffer byteBuffer, C3615j c3615j) {
        return !((Boolean) c3615j.m14837b(C3915i.f14861b)).booleanValue() && C3602f.m14848f(this.f14815d, byteBuffer) == ImageHeaderParser.ImageType.GIF;
    }
}
