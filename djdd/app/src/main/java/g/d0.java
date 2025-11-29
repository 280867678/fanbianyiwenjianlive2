package g;

import h.d;
import h.f;
import h.p;
import h.y;
import java.io.File;
import java.io.IOException;
import java.nio.charset.Charset;
import javax.annotation.Nullable;

/* compiled from: RequestBody.java */
/* loaded from: classes.dex */
public abstract class d0 {

    /* compiled from: RequestBody.java */
    /* loaded from: classes.dex */
    class a extends d0 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ x f11812a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ f f11813b;

        a(x xVar, f fVar) {
            this.f11812a = xVar;
            this.f11813b = fVar;
        }

        @Override // g.d0
        public long a() throws IOException {
            return this.f11813b.j();
        }

        @Override // g.d0
        @Nullable
        public x b() {
            return this.f11812a;
        }

        @Override // g.d0
        public void a(d dVar) throws IOException {
            dVar.a(this.f11813b);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: RequestBody.java */
    /* loaded from: classes.dex */
    public class b extends d0 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ x f11814a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f11815b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ byte[] f11816c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ int f11817d;

        b(x xVar, int i2, byte[] bArr, int i3) {
            this.f11814a = xVar;
            this.f11815b = i2;
            this.f11816c = bArr;
            this.f11817d = i3;
        }

        @Override // g.d0
        public long a() {
            return this.f11815b;
        }

        @Override // g.d0
        @Nullable
        public x b() {
            return this.f11814a;
        }

        @Override // g.d0
        public void a(d dVar) throws IOException {
            dVar.write(this.f11816c, this.f11817d, this.f11815b);
        }
    }

    /* compiled from: RequestBody.java */
    /* loaded from: classes.dex */
    class c extends d0 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ x f11818a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ File f11819b;

        c(x xVar, File file) {
            this.f11818a = xVar;
            this.f11819b = file;
        }

        @Override // g.d0
        public long a() {
            return this.f11819b.length();
        }

        @Override // g.d0
        @Nullable
        public x b() {
            return this.f11818a;
        }

        @Override // g.d0
        public void a(d dVar) throws IOException {
            y yVar = null;
            try {
                yVar = p.c(this.f11819b);
                dVar.a(yVar);
            } finally {
                g.k0.c.a(yVar);
            }
        }
    }

    public static d0 a(@Nullable x xVar, String str) {
        Charset charset = g.k0.c.UTF_8;
        if (xVar != null && (charset = xVar.a()) == null) {
            charset = g.k0.c.UTF_8;
            xVar = x.b(xVar + "; charset=utf-8");
        }
        return a(xVar, str.getBytes(charset));
    }

    public long a() throws IOException {
        return -1L;
    }

    public abstract void a(d dVar) throws IOException;

    @Nullable
    public abstract x b();

    public static d0 a(@Nullable x xVar, f fVar) {
        return new a(xVar, fVar);
    }

    public static d0 a(@Nullable x xVar, byte[] bArr) {
        return a(xVar, bArr, 0, bArr.length);
    }

    public static d0 a(@Nullable x xVar, byte[] bArr, int i2, int i3) {
        if (bArr != null) {
            g.k0.c.a(bArr.length, i2, i3);
            return new b(xVar, i3, bArr, i2);
        }
        throw new NullPointerException("content == null");
    }

    public static d0 a(@Nullable x xVar, File file) {
        if (file != null) {
            return new c(xVar, file);
        }
        throw new NullPointerException("file == null");
    }
}
