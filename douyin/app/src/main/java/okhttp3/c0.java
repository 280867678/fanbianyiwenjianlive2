package okhttp3;

import java.io.File;
import java.io.IOException;
import java.nio.charset.Charset;
import javax.annotation.Nullable;
import okio.ByteString;
import okio.d;
import okio.o;
import okio.x;

/* compiled from: RequestBody.java */
/* loaded from: classes2.dex */
public abstract class c0 {

    /* compiled from: RequestBody.java */
    /* loaded from: classes2.dex */
    class a extends c0 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ x f10310a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ ByteString f10311b;

        a(x xVar, ByteString byteString) {
            this.f10310a = xVar;
            this.f10311b = byteString;
        }

        @Override // okhttp3.c0
        public long a() throws IOException {
            return this.f10311b.size();
        }

        @Override // okhttp3.c0
        @Nullable
        public x b() {
            return this.f10310a;
        }

        @Override // okhttp3.c0
        public void a(d dVar) throws IOException {
            dVar.a(this.f10311b);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: RequestBody.java */
    /* loaded from: classes2.dex */
    public class b extends c0 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ x f10312a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f10313b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ byte[] f10314c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ int f10315d;

        b(x xVar, int i, byte[] bArr, int i2) {
            this.f10312a = xVar;
            this.f10313b = i;
            this.f10314c = bArr;
            this.f10315d = i2;
        }

        @Override // okhttp3.c0
        public long a() {
            return this.f10313b;
        }

        @Override // okhttp3.c0
        @Nullable
        public x b() {
            return this.f10312a;
        }

        @Override // okhttp3.c0
        public void a(d dVar) throws IOException {
            dVar.write(this.f10314c, this.f10315d, this.f10313b);
        }
    }

    /* compiled from: RequestBody.java */
    /* loaded from: classes2.dex */
    class c extends c0 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ x f10316a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ File f10317b;

        c(x xVar, File file) {
            this.f10316a = xVar;
            this.f10317b = file;
        }

        @Override // okhttp3.c0
        public long a() {
            return this.f10317b.length();
        }

        @Override // okhttp3.c0
        @Nullable
        public x b() {
            return this.f10316a;
        }

        @Override // okhttp3.c0
        public void a(d dVar) throws IOException {
            x xVar = null;
            try {
                xVar = o.c(this.f10317b);
                dVar.a(xVar);
            } finally {
                okhttp3.i0.c.a(xVar);
            }
        }
    }

    public static c0 a(@Nullable x xVar, String str) {
        Charset charset = okhttp3.i0.c.j;
        if (xVar != null && (charset = xVar.a()) == null) {
            charset = okhttp3.i0.c.j;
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

    public static c0 a(@Nullable x xVar, ByteString byteString) {
        return new a(xVar, byteString);
    }

    public static c0 a(@Nullable x xVar, byte[] bArr) {
        return a(xVar, bArr, 0, bArr.length);
    }

    public static c0 a(@Nullable x xVar, byte[] bArr, int i, int i2) {
        if (bArr != null) {
            okhttp3.i0.c.a(bArr.length, i, i2);
            return new b(xVar, i2, bArr, i);
        }
        throw new NullPointerException("content == null");
    }

    public static c0 a(@Nullable x xVar, File file) {
        if (file != null) {
            return new c(xVar, file);
        }
        throw new NullPointerException("file == null");
    }
}
