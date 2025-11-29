package d.b.a.q.r.g;

import a.b.a.g0;
import a.b.a.h0;
import a.b.a.w0;
import android.content.Context;
import android.graphics.Bitmap;
import android.util.Log;
import com.stub.StubApp;
import d.b.a.p.a;
import d.b.a.p.c;
import d.b.a.p.d;
import d.b.a.p.e;
import d.b.a.q.f;
import d.b.a.q.g;
import d.b.a.q.k;
import d.b.a.q.l;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Queue;

/* compiled from: ByteBufferGifDecoder.java */
/* loaded from: classes.dex */
public class a implements l<ByteBuffer, c> {

    /* renamed from: f  reason: collision with root package name */
    private static final String f7028f = "BufferGifDecoder";

    /* renamed from: g  reason: collision with root package name */
    private static final C0179a f7029g = new C0179a();

    /* renamed from: h  reason: collision with root package name */
    private static final b f7030h = new b();

    /* renamed from: a  reason: collision with root package name */
    private final Context f7031a;

    /* renamed from: b  reason: collision with root package name */
    private final List<f> f7032b;

    /* renamed from: c  reason: collision with root package name */
    private final b f7033c;

    /* renamed from: d  reason: collision with root package name */
    private final C0179a f7034d;

    /* renamed from: e  reason: collision with root package name */
    private final d.b.a.q.r.g.b f7035e;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ByteBufferGifDecoder.java */
    @w0
    /* renamed from: d.b.a.q.r.g.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0179a {
        C0179a() {
        }

        d.b.a.p.a a(a.AbstractC0164a aVar, c cVar, ByteBuffer byteBuffer, int i2) {
            return new e(aVar, cVar, byteBuffer, i2);
        }
    }

    public a(Context context) {
        this(context, d.b.a.c.b(context).h().a(), d.b.a.c.b(context).d(), d.b.a.c.b(context).c());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ByteBufferGifDecoder.java */
    @w0
    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        private final Queue<d> f7036a = d.b.a.w.l.a(0);

        b() {
        }

        synchronized d a(ByteBuffer byteBuffer) {
            d poll;
            poll = this.f7036a.poll();
            if (poll == null) {
                poll = new d();
            }
            return poll.a(byteBuffer);
        }

        synchronized void a(d dVar) {
            dVar.a();
            this.f7036a.offer(dVar);
        }
    }

    public boolean a(@g0 ByteBuffer byteBuffer, @g0 k kVar) throws IOException {
        return !((Boolean) kVar.a(i.DISABLE_ANIMATION)).booleanValue() && g.a(this.f7032b, byteBuffer) == f.a.GIF;
    }

    public a(Context context, List<f> list, d.b.a.q.p.z.e eVar, d.b.a.q.p.z.b bVar) {
        this(context, list, eVar, bVar, f7030h, f7029g);
    }

    @w0
    a(Context context, List<f> list, d.b.a.q.p.z.e eVar, d.b.a.q.p.z.b bVar, b bVar2, C0179a aVar) {
        this.f7031a = StubApp.getOrigApplicationContext(context.getApplicationContext());
        this.f7032b = list;
        this.f7034d = aVar;
        this.f7035e = new d.b.a.q.r.g.b(eVar, bVar);
        this.f7033c = bVar2;
    }

    public e a(@g0 ByteBuffer byteBuffer, int i2, int i3, @g0 k kVar) {
        d a2 = this.f7033c.a(byteBuffer);
        try {
            return a(byteBuffer, i2, i3, a2, kVar);
        } finally {
            this.f7033c.a(a2);
        }
    }

    @h0
    private e a(ByteBuffer byteBuffer, int i2, int i3, d dVar, k kVar) {
        long a2 = d.b.a.w.f.a();
        try {
            c c2 = dVar.c();
            if (c2.b() > 0 && c2.c() == 0) {
                Bitmap.Config config = kVar.a(i.DECODE_FORMAT) == d.b.a.q.b.PREFER_RGB_565 ? Bitmap.Config.RGB_565 : Bitmap.Config.ARGB_8888;
                d.b.a.p.a a3 = this.f7034d.a(this.f7035e, c2, byteBuffer, a(c2, i2, i3));
                a3.a(config);
                a3.b();
                Bitmap a4 = a3.a();
                if (a4 == null) {
                    return null;
                }
                e eVar = new e(new c(this.f7031a, a3, d.b.a.q.r.b.a(), i2, i3, a4));
                if (Log.isLoggable(f7028f, 2)) {
                    Log.v(f7028f, "Decoded GIF from stream in " + d.b.a.w.f.a(a2));
                }
                return eVar;
            }
            if (Log.isLoggable(f7028f, 2)) {
                Log.v(f7028f, "Decoded GIF from stream in " + d.b.a.w.f.a(a2));
            }
            return null;
        } finally {
            if (Log.isLoggable(f7028f, 2)) {
                Log.v(f7028f, "Decoded GIF from stream in " + d.b.a.w.f.a(a2));
            }
        }
    }

    private static int a(c cVar, int i2, int i3) {
        int min = Math.min(cVar.a() / i3, cVar.d() / i2);
        int max = Math.max(1, min == 0 ? 0 : Integer.highestOneBit(min));
        if (Log.isLoggable(f7028f, 2) && max > 1) {
            Log.v(f7028f, "Downsampling GIF, sampleSize: " + max + ", target dimens: [" + i2 + "x" + i3 + "], actual dimens: [" + cVar.d() + "x" + cVar.a() + "]");
        }
        return max;
    }
}
