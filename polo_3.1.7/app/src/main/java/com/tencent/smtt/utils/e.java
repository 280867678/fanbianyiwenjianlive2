package com.tencent.smtt.utils;

import android.util.Log;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.UnknownFormatConversionException;

/* loaded from: classes2.dex */
public class e implements Closeable {

    /* renamed from: a  reason: collision with root package name */
    public static final char[] f7291a = {127, 'E', 'L', 'F', 0};

    /* renamed from: b  reason: collision with root package name */
    public final char[] f7292b = new char[16];

    /* renamed from: c  reason: collision with root package name */
    public boolean f7293c;

    /* renamed from: d  reason: collision with root package name */
    public j[] f7294d;

    /* renamed from: e  reason: collision with root package name */
    public l[] f7295e;

    /* renamed from: f  reason: collision with root package name */
    public byte[] f7296f;

    /* renamed from: g  reason: collision with root package name */
    public final com.tencent.smtt.utils.c f7297g;

    /* renamed from: h  reason: collision with root package name */
    public final a f7298h;

    /* renamed from: i  reason: collision with root package name */
    public final k[] f7299i;
    public byte[] j;

    /* loaded from: classes2.dex */
    public static abstract class a {

        /* renamed from: a  reason: collision with root package name */
        public short f7300a;

        /* renamed from: b  reason: collision with root package name */
        public short f7301b;

        /* renamed from: c  reason: collision with root package name */
        public int f7302c;

        /* renamed from: d  reason: collision with root package name */
        public int f7303d;

        /* renamed from: e  reason: collision with root package name */
        public short f7304e;

        /* renamed from: f  reason: collision with root package name */
        public short f7305f;

        /* renamed from: g  reason: collision with root package name */
        public short f7306g;

        /* renamed from: h  reason: collision with root package name */
        public short f7307h;

        /* renamed from: i  reason: collision with root package name */
        public short f7308i;
        public short j;

        public abstract long a();

        public abstract long b();
    }

    /* loaded from: classes2.dex */
    public static class b extends a {
        public int k;
        public int l;
        public int m;

        @Override // com.tencent.smtt.utils.e.a
        public long a() {
            return this.m;
        }

        @Override // com.tencent.smtt.utils.e.a
        public long b() {
            return this.l;
        }
    }

    /* loaded from: classes2.dex */
    public static class c extends j {

        /* renamed from: a  reason: collision with root package name */
        public int f7309a;

        /* renamed from: b  reason: collision with root package name */
        public int f7310b;

        /* renamed from: c  reason: collision with root package name */
        public int f7311c;

        /* renamed from: d  reason: collision with root package name */
        public int f7312d;

        /* renamed from: e  reason: collision with root package name */
        public int f7313e;

        /* renamed from: f  reason: collision with root package name */
        public int f7314f;
    }

    /* loaded from: classes2.dex */
    public static class d extends k {

        /* renamed from: a  reason: collision with root package name */
        public int f7315a;

        /* renamed from: b  reason: collision with root package name */
        public int f7316b;

        /* renamed from: c  reason: collision with root package name */
        public int f7317c;

        /* renamed from: d  reason: collision with root package name */
        public int f7318d;

        /* renamed from: e  reason: collision with root package name */
        public int f7319e;

        /* renamed from: f  reason: collision with root package name */
        public int f7320f;

        @Override // com.tencent.smtt.utils.e.k
        public int a() {
            return this.f7318d;
        }

        @Override // com.tencent.smtt.utils.e.k
        public long b() {
            return this.f7317c;
        }
    }

    /* renamed from: com.tencent.smtt.utils.e$e  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static class C0066e extends l {

        /* renamed from: a  reason: collision with root package name */
        public int f7321a;

        /* renamed from: b  reason: collision with root package name */
        public int f7322b;
    }

    /* loaded from: classes2.dex */
    public static class f extends a {
        public long k;
        public long l;
        public long m;

        @Override // com.tencent.smtt.utils.e.a
        public long a() {
            return this.m;
        }

        @Override // com.tencent.smtt.utils.e.a
        public long b() {
            return this.l;
        }
    }

    /* loaded from: classes2.dex */
    public static class g extends j {

        /* renamed from: a  reason: collision with root package name */
        public long f7323a;

        /* renamed from: b  reason: collision with root package name */
        public long f7324b;

        /* renamed from: c  reason: collision with root package name */
        public long f7325c;

        /* renamed from: d  reason: collision with root package name */
        public long f7326d;

        /* renamed from: e  reason: collision with root package name */
        public long f7327e;

        /* renamed from: f  reason: collision with root package name */
        public long f7328f;
    }

    /* loaded from: classes2.dex */
    public static class h extends k {

        /* renamed from: a  reason: collision with root package name */
        public long f7329a;

        /* renamed from: b  reason: collision with root package name */
        public long f7330b;

        /* renamed from: c  reason: collision with root package name */
        public long f7331c;

        /* renamed from: d  reason: collision with root package name */
        public long f7332d;

        /* renamed from: e  reason: collision with root package name */
        public long f7333e;

        /* renamed from: f  reason: collision with root package name */
        public long f7334f;

        @Override // com.tencent.smtt.utils.e.k
        public int a() {
            return (int) this.f7332d;
        }

        @Override // com.tencent.smtt.utils.e.k
        public long b() {
            return this.f7331c;
        }
    }

    /* loaded from: classes2.dex */
    public static class i extends l {

        /* renamed from: a  reason: collision with root package name */
        public long f7335a;

        /* renamed from: b  reason: collision with root package name */
        public long f7336b;
    }

    /* loaded from: classes2.dex */
    public static abstract class j {

        /* renamed from: g  reason: collision with root package name */
        public int f7337g;

        /* renamed from: h  reason: collision with root package name */
        public int f7338h;
    }

    /* loaded from: classes2.dex */
    public static abstract class k {

        /* renamed from: g  reason: collision with root package name */
        public int f7339g;

        /* renamed from: h  reason: collision with root package name */
        public int f7340h;

        /* renamed from: i  reason: collision with root package name */
        public int f7341i;
        public int j;

        public abstract int a();

        public abstract long b();
    }

    /* loaded from: classes2.dex */
    public static abstract class l {

        /* renamed from: c  reason: collision with root package name */
        public int f7342c;

        /* renamed from: d  reason: collision with root package name */
        public char f7343d;

        /* renamed from: e  reason: collision with root package name */
        public char f7344e;

        /* renamed from: f  reason: collision with root package name */
        public short f7345f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public e(File file) throws IOException, UnknownFormatConversionException {
        b bVar;
        com.tencent.smtt.utils.c cVar = new com.tencent.smtt.utils.c(file);
        this.f7297g = cVar;
        cVar.a(this.f7292b);
        if (a()) {
            cVar.a(e());
            boolean d2 = d();
            if (d2) {
                f fVar = new f();
                fVar.f7300a = cVar.a();
                fVar.f7301b = cVar.a();
                fVar.f7302c = cVar.b();
                fVar.k = cVar.c();
                fVar.l = cVar.c();
                fVar.m = cVar.c();
                bVar = fVar;
            } else {
                b bVar2 = new b();
                bVar2.f7300a = cVar.a();
                bVar2.f7301b = cVar.a();
                bVar2.f7302c = cVar.b();
                bVar2.k = cVar.b();
                bVar2.l = cVar.b();
                bVar2.m = cVar.b();
                bVar = bVar2;
            }
            this.f7298h = bVar;
            a aVar = this.f7298h;
            aVar.f7303d = cVar.b();
            aVar.f7304e = cVar.a();
            aVar.f7305f = cVar.a();
            aVar.f7306g = cVar.a();
            aVar.f7307h = cVar.a();
            aVar.f7308i = cVar.a();
            aVar.j = cVar.a();
            this.f7299i = new k[aVar.f7308i];
            for (int i2 = 0; i2 < aVar.f7308i; i2++) {
                cVar.a(aVar.a() + (aVar.f7307h * i2));
                if (d2) {
                    h hVar = new h();
                    hVar.f7339g = cVar.b();
                    hVar.f7340h = cVar.b();
                    hVar.f7329a = cVar.c();
                    hVar.f7330b = cVar.c();
                    hVar.f7331c = cVar.c();
                    hVar.f7332d = cVar.c();
                    hVar.f7341i = cVar.b();
                    hVar.j = cVar.b();
                    hVar.f7333e = cVar.c();
                    hVar.f7334f = cVar.c();
                    this.f7299i[i2] = hVar;
                } else {
                    d dVar = new d();
                    dVar.f7339g = cVar.b();
                    dVar.f7340h = cVar.b();
                    dVar.f7315a = cVar.b();
                    dVar.f7316b = cVar.b();
                    dVar.f7317c = cVar.b();
                    dVar.f7318d = cVar.b();
                    dVar.f7341i = cVar.b();
                    dVar.j = cVar.b();
                    dVar.f7319e = cVar.b();
                    dVar.f7320f = cVar.b();
                    this.f7299i[i2] = dVar;
                }
            }
            short s = aVar.j;
            if (s > -1) {
                k[] kVarArr = this.f7299i;
                if (s < kVarArr.length) {
                    k kVar = kVarArr[s];
                    if (kVar.f7340h == 3) {
                        this.j = new byte[kVar.a()];
                        cVar.a(kVar.b());
                        cVar.a(this.j);
                        if (this.f7293c) {
                            f();
                            return;
                        }
                        return;
                    }
                    throw new UnknownFormatConversionException("Wrong string section e_shstrndx=" + ((int) aVar.j));
                }
            }
            throw new UnknownFormatConversionException("Invalid e_shstrndx=" + ((int) aVar.j));
        }
        throw new UnknownFormatConversionException("Invalid elf magic: " + file);
    }

    public static boolean a(File file) {
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, "r");
            long readInt = randomAccessFile.readInt();
            randomAccessFile.close();
            return readInt == 2135247942;
        } catch (Throwable th) {
            th.printStackTrace();
            return false;
        }
    }

    public static boolean b(File file) {
        UnknownFormatConversionException th;
        String str;
        StringBuilder sb;
        if (!g() || !a(file)) {
            return true;
        }
        try {
            new e(file);
            return true;
        } catch (IOException e2) {
            Log.e("ELF", "checkElfFile IOException: " + e2);
            return false;
        } catch (UnknownFormatConversionException e3) {
            th = e3;
            sb = new StringBuilder();
            str = "checkElfFile UnknownFormatConversionException: ";
            sb.append(str);
            sb.append(th);
            Log.e("ELF", sb.toString());
            return true;
        } catch (Throwable th2) {
            th = th2;
            sb = new StringBuilder();
            str = "checkElfFile Throwable: ";
            sb.append(str);
            sb.append(th);
            Log.e("ELF", sb.toString());
            return true;
        }
    }

    private void f() throws IOException {
        a aVar = this.f7298h;
        com.tencent.smtt.utils.c cVar = this.f7297g;
        boolean d2 = d();
        k a2 = a(".dynsym");
        if (a2 != null) {
            cVar.a(a2.b());
            int a3 = a2.a() / (d2 ? 24 : 16);
            this.f7295e = new l[a3];
            char[] cArr = new char[1];
            for (int i2 = 0; i2 < a3; i2++) {
                if (d2) {
                    i iVar = new i();
                    iVar.f7342c = cVar.b();
                    cVar.a(cArr);
                    iVar.f7343d = cArr[0];
                    cVar.a(cArr);
                    iVar.f7344e = cArr[0];
                    iVar.f7335a = cVar.c();
                    iVar.f7336b = cVar.c();
                    iVar.f7345f = cVar.a();
                    this.f7295e[i2] = iVar;
                } else {
                    C0066e eVar = new C0066e();
                    eVar.f7342c = cVar.b();
                    eVar.f7321a = cVar.b();
                    eVar.f7322b = cVar.b();
                    cVar.a(cArr);
                    eVar.f7343d = cArr[0];
                    cVar.a(cArr);
                    eVar.f7344e = cArr[0];
                    eVar.f7345f = cVar.a();
                    this.f7295e[i2] = eVar;
                }
            }
            k kVar = this.f7299i[a2.f7341i];
            cVar.a(kVar.b());
            this.f7296f = new byte[kVar.a()];
            cVar.a(this.f7296f);
        }
        this.f7294d = new j[aVar.f7306g];
        for (int i3 = 0; i3 < aVar.f7306g; i3++) {
            cVar.a(aVar.b() + (aVar.f7305f * i3));
            if (d2) {
                g gVar = new g();
                gVar.f7337g = cVar.b();
                gVar.f7338h = cVar.b();
                gVar.f7323a = cVar.c();
                gVar.f7324b = cVar.c();
                gVar.f7325c = cVar.c();
                gVar.f7326d = cVar.c();
                gVar.f7327e = cVar.c();
                gVar.f7328f = cVar.c();
                this.f7294d[i3] = gVar;
            } else {
                c cVar2 = new c();
                cVar2.f7337g = cVar.b();
                cVar2.f7338h = cVar.b();
                cVar2.f7309a = cVar.b();
                cVar2.f7310b = cVar.b();
                cVar2.f7311c = cVar.b();
                cVar2.f7312d = cVar.b();
                cVar2.f7313e = cVar.b();
                cVar2.f7314f = cVar.b();
                this.f7294d[i3] = cVar2;
            }
        }
    }

    public static boolean g() {
        String property = System.getProperty("java.vm.version");
        return property != null && property.startsWith("2");
    }

    public final k a(String str) {
        k[] kVarArr;
        for (k kVar : this.f7299i) {
            if (str.equals(a(kVar.f7339g))) {
                return kVar;
            }
        }
        return null;
    }

    public final String a(int i2) {
        if (i2 == 0) {
            return "SHN_UNDEF";
        }
        int i3 = i2;
        while (true) {
            byte[] bArr = this.j;
            if (bArr[i3] == 0) {
                return new String(bArr, i2, i3 - i2);
            }
            i3++;
        }
    }

    public final boolean a() {
        return this.f7292b[0] == f7291a[0];
    }

    public final char b() {
        return this.f7292b[4];
    }

    public final char c() {
        return this.f7292b[5];
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f7297g.close();
    }

    public final boolean d() {
        return b() == 2;
    }

    public final boolean e() {
        return c() == 1;
    }
}
