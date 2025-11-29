package tencent.p522q2;

import android.graphics.Bitmap;
import java.io.IOException;
import java.io.InputStream;
import java.util.Objects;
import java.util.Queue;
import tencent.p118d3.ExceptionPassthroughInputStream;
import tencent.p118d3.MarkEnforcingInputStream;
import tencent.p212g2.Options;
import tencent.p212g2.ResourceDecoder;
import tencent.p305j2.Resource;
import tencent.p336k2.ArrayPool;
import tencent.p336k2.BitmapPool;
import tencent.p522q2.Downsampler;

/* renamed from: tencent.q2.a0 */
/* loaded from: classes.dex */
public class StreamBitmapDecoder implements ResourceDecoder<InputStream, Bitmap> {

    /* renamed from: a */
    public final Downsampler f17556a;

    /* renamed from: b */
    public final ArrayPool f17557b;

    /* compiled from: StreamBitmapDecoder.java */
    /* renamed from: tencent.q2.a0$a */
    /* loaded from: classes.dex */
    public static class C4426a implements Downsampler.AbstractC4449b {

        /* renamed from: a */
        public final RecyclableBufferedInputStream f17558a;

        /* renamed from: b */
        public final ExceptionPassthroughInputStream f17559b;

        public C4426a(RecyclableBufferedInputStream xVar, ExceptionPassthroughInputStream dVar) {
            this.f17558a = xVar;
            this.f17559b = dVar;
        }

        @Override // tencent.p522q2.Downsampler.AbstractC4449b
        /* renamed from: a */
        public void mo4753a(BitmapPool dVar, Bitmap bitmap) {
            IOException iOException = this.f17559b.f7198b;
            if (iOException != null) {
                if (bitmap != null) {
                    dVar.mo4750e(bitmap);
                }
                throw iOException;
            }
        }

        @Override // tencent.p522q2.Downsampler.AbstractC4449b
        /* renamed from: b */
        public void mo4752b() {
            RecyclableBufferedInputStream xVar = this.f17558a;
            synchronized (xVar) {
                xVar.f17643c = xVar.f17641a.length;
            }
        }
    }

    public StreamBitmapDecoder(Downsampler nVar, ArrayPool bVar) {
        this.f17556a = nVar;
        this.f17557b = bVar;
    }

    @Override // tencent.p212g2.ResourceDecoder
    /* renamed from: a */
    public Resource<Bitmap> mo3134a(InputStream inputStream, int i, int i2, Options oVar) {
        RecyclableBufferedInputStream xVar;
        boolean z;
        ExceptionPassthroughInputStream poll;
        InputStream inputStream2 = inputStream;
        if (inputStream2 instanceof RecyclableBufferedInputStream) {
            xVar = (RecyclableBufferedInputStream) inputStream2;
            z = false;
        } else {
            z = true;
            xVar = new RecyclableBufferedInputStream(inputStream2, this.f17557b);
        }
        Queue<ExceptionPassthroughInputStream> queue = ExceptionPassthroughInputStream.f7196c;
        synchronized (queue) {
            poll = queue.poll();
        }
        if (poll == null) {
            poll = new ExceptionPassthroughInputStream();
        }
        poll.f7197a = xVar;
        try {
            return this.f17556a.m4763b(new MarkEnforcingInputStream(poll), i, i2, oVar, new C4426a(xVar, poll));
        } finally {
            poll.m9263b();
            if (z) {
                xVar.m4738q();
            }
        }
    }

    @Override // tencent.p212g2.ResourceDecoder
    /* renamed from: b */
    public boolean mo3133b(InputStream inputStream, Options oVar) {
        Objects.requireNonNull(this.f17556a);
        return true;
    }
}
