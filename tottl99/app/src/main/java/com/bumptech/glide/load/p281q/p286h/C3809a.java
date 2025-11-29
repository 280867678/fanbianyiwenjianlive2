package com.bumptech.glide.load.p281q.p286h;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.Log;
import com.bumptech.glide.load.AbstractC3526l;
import com.bumptech.glide.load.C3511f;
import com.bumptech.glide.load.C3524j;
import com.bumptech.glide.load.EnumC3478b;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.p275o.p276a0.AbstractC3536b;
import com.bumptech.glide.load.p275o.p276a0.AbstractC3541e;
import com.bumptech.glide.load.p281q.C3738c;
import com.bumptech.glide.p289o.AbstractC3869a;
import com.bumptech.glide.p289o.C3872c;
import com.bumptech.glide.p289o.C3873d;
import com.bumptech.glide.p289o.C3874e;
import com.bumptech.glide.p296t.C3933f;
import com.bumptech.glide.p296t.C3939k;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Queue;

/* renamed from: com.bumptech.glide.load.q.h.a */
/* loaded from: classes.dex */
public class C3809a implements AbstractC3526l<ByteBuffer, C3813c> {

    /* renamed from: a */
    private static final C3810a f14633a = new C3810a();

    /* renamed from: b */
    private static final C3811b f14634b = new C3811b();

    /* renamed from: c */
    private final Context f14635c;

    /* renamed from: d */
    private final List<ImageHeaderParser> f14636d;

    /* renamed from: e */
    private final C3811b f14637e;

    /* renamed from: f */
    private final C3810a f14638f;

    /* renamed from: g */
    private final C3812b f14639g;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.bumptech.glide.load.q.h.a$a */
    /* loaded from: classes.dex */
    public static class C3810a {
        C3810a() {
        }

        /* renamed from: a */
        AbstractC3869a mo13432a(AbstractC3869a.AbstractC3870a abstractC3870a, C3872c c3872c, ByteBuffer byteBuffer, int i) {
            return new C3874e(abstractC3870a, c3872c, byteBuffer, i);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.bumptech.glide.load.q.h.a$b */
    /* loaded from: classes.dex */
    public static class C3811b {

        /* renamed from: a */
        private final Queue<C3873d> f14640a = C3939k.m17446f(0);

        C3811b() {
        }

        /* renamed from: a */
        synchronized C3873d mo13433a(ByteBuffer byteBuffer) {
            C3873d poll;
            poll = this.f14640a.poll();
            if (poll == null) {
                poll = new C3873d();
            }
            return poll.mo13575p(byteBuffer);
        }

        /* renamed from: b */
        synchronized void mo13434b(C3873d c3873d) {
            c3873d.mo13573a();
            this.f14640a.offer(c3873d);
        }
    }

    public C3809a(Context context, List<ImageHeaderParser> list, AbstractC3541e abstractC3541e, AbstractC3536b abstractC3536b) {
        this(context, list, abstractC3541e, abstractC3536b, f14634b, f14633a);
    }

    C3809a(Context context, List<ImageHeaderParser> list, AbstractC3541e abstractC3541e, AbstractC3536b abstractC3536b, C3811b c3811b, C3810a c3810a) {
        this.f14635c = context.getApplicationContext();
        this.f14636d = list;
        this.f14638f = c3810a;
        this.f14639g = new C3812b(abstractC3541e, abstractC3536b);
        this.f14637e = c3811b;
    }

    /* renamed from: c */
    private C3816e m16870c(ByteBuffer byteBuffer, int i, int i2, C3873d c3873d, C3524j c3524j) {
        long m17423b = C3933f.m17423b();
        try {
            C3872c mo13574c = c3873d.mo13574c();
            if (mo13574c.mo13570b() > 0 && mo13574c.mo13571c() == 0) {
                Bitmap.Config config = c3524j.mo13002b(C3824i.f14681a) == EnumC3478b.PREFER_RGB_565 ? Bitmap.Config.RGB_565 : Bitmap.Config.ARGB_8888;
                AbstractC3869a mo13432a = this.f14638f.mo13432a(this.f14639g, mo13574c, byteBuffer, m16871e(mo13574c, i, i2));
                mo13432a.mo12799e(config);
                mo13432a.mo12795b();
                Bitmap mo12794a = mo13432a.mo12794a();
                if (mo12794a == null) {
                    return null;
                }
                C3816e c3816e = new C3816e(new C3813c(this.f14635c, mo13432a, C3738c.m16640b(), i, i2, mo12794a));
                if (Log.isLoggable("BufferGifDecoder", 2)) {
                    Log.v("BufferGifDecoder", "Decoded GIF from stream in " + C3933f.m17422a(m17423b));
                }
                return c3816e;
            }
            if (Log.isLoggable("BufferGifDecoder", 2)) {
                Log.v("BufferGifDecoder", "Decoded GIF from stream in " + C3933f.m17422a(m17423b));
            }
            return null;
        } finally {
            if (Log.isLoggable("BufferGifDecoder", 2)) {
                Log.v("BufferGifDecoder", "Decoded GIF from stream in " + C3933f.m17422a(m17423b));
            }
        }
    }

    /* renamed from: e */
    private static int m16871e(C3872c c3872c, int i, int i2) {
        int min = Math.min(c3872c.mo13569a() / i2, c3872c.mo13572d() / i);
        int max = Math.max(1, min == 0 ? 0 : Integer.highestOneBit(min));
        if (Log.isLoggable("BufferGifDecoder", 2) && max > 1) {
            Log.v("BufferGifDecoder", "Downsampling GIF, sampleSize: " + max + ", target dimens: [" + i + "x" + i2 + "], actual dimens: [" + c3872c.mo13572d() + "x" + c3872c.mo13569a() + "]");
        }
        return max;
    }

    @Override // com.bumptech.glide.load.AbstractC3526l
    /* renamed from: d */
    public C3816e mo6925b(ByteBuffer byteBuffer, int i, int i2, C3524j c3524j) {
        C3873d mo13433a = this.f14637e.mo13433a(byteBuffer);
        try {
            return m16870c(byteBuffer, i, i2, mo13433a, c3524j);
        } finally {
            this.f14637e.mo13434b(mo13433a);
        }
    }

    @Override // com.bumptech.glide.load.AbstractC3526l
    /* renamed from: f */
    public boolean mo6924a(ByteBuffer byteBuffer, C3524j c3524j) {
        return !((Boolean) c3524j.mo13002b(C3824i.f14682b)).booleanValue() && C3511f.m16012f(this.f14636d, byteBuffer) == ImageHeaderParser.ImageType.GIF;
    }
}
