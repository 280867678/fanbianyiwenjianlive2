package d.b.a.q.r.c;

import a.b.a.g0;
import android.graphics.Bitmap;
import d.b.a.q.k;
import d.b.a.q.l;
import d.b.a.q.p.u;
import d.b.a.q.p.z.b;
import d.b.a.q.p.z.e;
import d.b.a.q.r.c.o;
import d.b.a.w.d;
import d.b.a.w.h;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: StreamBitmapDecoder.java */
/* loaded from: classes.dex */
public class x implements l<InputStream, Bitmap> {

    /* renamed from: a  reason: collision with root package name */
    private final o f7006a;

    /* renamed from: b  reason: collision with root package name */
    private final b f7007b;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: StreamBitmapDecoder.java */
    /* loaded from: classes.dex */
    public static class a implements o.b {

        /* renamed from: a  reason: collision with root package name */
        private final u f7008a;

        /* renamed from: b  reason: collision with root package name */
        private final d f7009b;

        a(u uVar, d dVar) {
            this.f7008a = uVar;
            this.f7009b = dVar;
        }

        @Override // d.b.a.q.r.c.o.b
        public void a() {
            this.f7008a.z();
        }

        @Override // d.b.a.q.r.c.o.b
        public void a(e eVar, Bitmap bitmap) throws IOException {
            IOException z = this.f7009b.z();
            if (z != null) {
                if (bitmap != null) {
                    eVar.a(bitmap);
                }
                throw z;
            }
        }
    }

    public x(o oVar, b bVar) {
        this.f7006a = oVar;
        this.f7007b = bVar;
    }

    public boolean a(@g0 InputStream inputStream, @g0 k kVar) {
        return this.f7006a.a(inputStream);
    }

    public u<Bitmap> a(@g0 InputStream inputStream, int i2, int i3, @g0 k kVar) throws IOException {
        u uVar;
        boolean z;
        if (inputStream instanceof u) {
            uVar = (u) inputStream;
            z = false;
        } else {
            uVar = new u(inputStream, this.f7007b);
            z = true;
        }
        d b2 = d.b(uVar);
        try {
            return this.f7006a.a(new h(b2), i2, i3, kVar, new a(uVar, b2));
        } finally {
            b2.A();
            if (z) {
                uVar.A();
            }
        }
    }
}
