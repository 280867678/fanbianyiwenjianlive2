package com.bumptech.glide.load.p280q.p285h;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.Log;
import com.bumptech.glide.load.AbstractC3544l;
import com.bumptech.glide.load.C3529f;
import com.bumptech.glide.load.C3542j;
import com.bumptech.glide.load.EnumC3496b;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.p274o.p275a0.AbstractC3554b;
import com.bumptech.glide.load.p274o.p275a0.AbstractC3559e;
import com.bumptech.glide.load.p280q.C3756c;
import com.bumptech.glide.p288o.AbstractC3887a;
import com.bumptech.glide.p288o.C3890c;
import com.bumptech.glide.p288o.C3891d;
import com.bumptech.glide.p288o.C3892e;
import com.bumptech.glide.p295t.C3951f;
import com.bumptech.glide.p295t.C3957k;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Queue;

/* renamed from: com.bumptech.glide.load.q.h.a */
/* loaded from: classes.dex */
public class C3827a implements AbstractC3544l<ByteBuffer, C3831c> {

    /* renamed from: a */
    private static final C3828a f14639a = new C3828a();

    /* renamed from: b */
    private static final C3829b f14640b = new C3829b();

    /* renamed from: c */
    private final Context f14641c;

    /* renamed from: d */
    private final List<ImageHeaderParser> f14642d;

    /* renamed from: e */
    private final C3829b f14643e;

    /* renamed from: f */
    private final C3828a f14644f;

    /* renamed from: g */
    private final C3830b f14645g;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.bumptech.glide.load.q.h.a$a */
    /* loaded from: classes.dex */
    public static class C3828a {
        C3828a() {
        }

        /* renamed from: a */
        AbstractC3887a m13390a(AbstractC3887a.AbstractC3888a abstractC3888a, C3890c c3890c, ByteBuffer byteBuffer, int i) {
            return new C3892e(abstractC3888a, c3890c, byteBuffer, i);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.bumptech.glide.load.q.h.a$b */
    /* loaded from: classes.dex */
    public static class C3829b {

        /* renamed from: a */
        private final Queue<C3891d> f14646a = C3957k.m12954f(0);

        C3829b() {
        }

        /* renamed from: a */
        synchronized C3891d m13389a(ByteBuffer byteBuffer) {
            C3891d poll;
            poll = this.f14646a.poll();
            if (poll == null) {
                poll = new C3891d();
            }
            return poll.m13176p(byteBuffer);
        }

        /* renamed from: b */
        synchronized void m13388b(C3891d c3891d) {
            c3891d.m13191a();
            this.f14646a.offer(c3891d);
        }
    }

    public C3827a(Context context, List<ImageHeaderParser> list, AbstractC3559e abstractC3559e, AbstractC3554b abstractC3554b) {
        this(context, list, abstractC3559e, abstractC3554b, f14640b, f14639a);
    }

    C3827a(Context context, List<ImageHeaderParser> list, AbstractC3559e abstractC3559e, AbstractC3554b abstractC3554b, C3829b c3829b, C3828a c3828a) {
        this.f14641c = context.getApplicationContext();
        this.f14642d = list;
        this.f14644f = c3828a;
        this.f14645g = new C3830b(abstractC3559e, abstractC3554b);
        this.f14643e = c3829b;
    }

    /* renamed from: c */
    private C3834e m13394c(ByteBuffer byteBuffer, int i, int i2, C3891d c3891d, C3542j c3542j) {
        long m12977b = C3951f.m12977b();
        try {
            C3890c m13189c = c3891d.m13189c();
            if (m13189c.m13194b() > 0 && m13189c.m13193c() == 0) {
                Bitmap.Config config = c3542j.m13926b(C3842i.f14687a) == EnumC3496b.PREFER_RGB_565 ? Bitmap.Config.RGB_565 : Bitmap.Config.ARGB_8888;
                AbstractC3887a m13390a = this.f14644f.m13390a(this.f14645g, m13189c, byteBuffer, m13392e(m13189c, i, i2));
                m13390a.mo13169e(config);
                m13390a.mo13172b();
                Bitmap mo13173a = m13390a.mo13173a();
                if (mo13173a == null) {
                    return null;
                }
                C3834e c3834e = new C3834e(new C3831c(this.f14641c, m13390a, C3756c.m13546b(), i, i2, mo13173a));
                if (Log.isLoggable("BufferGifDecoder", 2)) {
                    Log.v("BufferGifDecoder", "Decoded GIF from stream in " + C3951f.m12978a(m12977b));
                }
                return c3834e;
            }
            if (Log.isLoggable("BufferGifDecoder", 2)) {
                Log.v("BufferGifDecoder", "Decoded GIF from stream in " + C3951f.m12978a(m12977b));
            }
            return null;
        } finally {
            if (Log.isLoggable("BufferGifDecoder", 2)) {
                Log.v("BufferGifDecoder", "Decoded GIF from stream in " + C3951f.m12978a(m12977b));
            }
        }
    }

    /* renamed from: e */
    private static int m13392e(C3890c c3890c, int i, int i2) {
        int min = Math.min(c3890c.m13195a() / i2, c3890c.m13192d() / i);
        int max = Math.max(1, min == 0 ? 0 : Integer.highestOneBit(min));
        if (Log.isLoggable("BufferGifDecoder", 2) && max > 1) {
            Log.v("BufferGifDecoder", "Downsampling GIF, sampleSize: " + max + ", target dimens: [" + i + "x" + i2 + "], actual dimens: [" + c3890c.m13192d() + "x" + c3890c.m13195a() + "]");
        }
        return max;
    }

    @Override // com.bumptech.glide.load.AbstractC3544l
    /* renamed from: d */
    public C3834e mo13342b(ByteBuffer byteBuffer, int i, int i2, C3542j c3542j) {
        C3891d m13389a = this.f14643e.m13389a(byteBuffer);
        try {
            return m13394c(byteBuffer, i, i2, m13389a, c3542j);
        } finally {
            this.f14643e.m13388b(m13389a);
        }
    }

    @Override // com.bumptech.glide.load.AbstractC3544l
    /* renamed from: f */
    public boolean mo13343a(ByteBuffer byteBuffer, C3542j c3542j) {
        return !((Boolean) c3542j.m13926b(C3842i.f14688b)).booleanValue() && C3529f.m13937f(this.f14642d, byteBuffer) == ImageHeaderParser.ImageType.GIF;
    }
}
