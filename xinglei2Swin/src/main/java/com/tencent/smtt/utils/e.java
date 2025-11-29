package com.tencent.smtt.utils;

import android.util.Log;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.UnknownFormatConversionException;
import org.bouncycastle.pqc.math.linearalgebra.Matrix;

public class e implements Closeable {
    static final char[] a = new char[]{'', 'E', Matrix.MATRIX_TYPE_RANDOM_LT, 'F', '\u0000'};
    final char[] b = new char[16];
    boolean c;
    j[] d;
    l[] e;
    byte[] f;
    private final c g;
    private final a h;
    private final k[] i;
    private byte[] j;

    public static abstract class a {
        short a;
        short b;
        int c;
        int d;
        short e;
        short f;
        short g;
        short h;
        short i;
        short j;

        abstract long a();

        abstract long b();
    }

    static class b extends a {
        int k;
        int l;
        int m;

        b() {
        }

        long a() {
            return (long) this.m;
        }

        long b() {
            return (long) this.l;
        }
    }

    static abstract class j {
        int g;
        int h;

        j() {
        }
    }

    static class c extends j {
        int a;
        int b;
        int c;
        int d;
        int e;
        int f;

        c() {
        }
    }

    public static abstract class k {
        int g;
        int h;
        int i;
        int j;

        public abstract int a();

        public abstract long b();
    }

    static class d extends k {
        int a;
        int b;
        int c;
        int d;
        int e;
        int f;

        d() {
        }

        public int a() {
            return this.d;
        }

        public long b() {
            return (long) this.c;
        }
    }

    static abstract class l {
        int c;
        char d;
        char e;
        short f;

        l() {
        }
    }

    static class e extends l {
        int a;
        int b;

        e() {
        }
    }

    static class f extends a {
        long k;
        long l;
        long m;

        f() {
        }

        long a() {
            return this.m;
        }

        long b() {
            return this.l;
        }
    }

    static class g extends j {
        long a;
        long b;
        long c;
        long d;
        long e;
        long f;

        g() {
        }
    }

    static class h extends k {
        long a;
        long b;
        long c;
        long d;
        long e;
        long f;

        h() {
        }

        public int a() {
            return (int) this.d;
        }

        public long b() {
            return this.c;
        }
    }

    static class i extends l {
        long a;
        long b;

        i() {
        }
    }

    public e(File file) throws IOException, UnknownFormatConversionException {
        c cVar = new c(file);
        this.g = cVar;
        cVar.a(this.b);
        if (a()) {
            a fVar;
            StringBuilder stringBuilder;
            cVar.a(e());
            boolean d = d();
            if (d) {
                fVar = new f();
                fVar.a = cVar.a();
                fVar.b = cVar.a();
                fVar.c = cVar.b();
                fVar.k = cVar.c();
                fVar.l = cVar.c();
                fVar.m = cVar.c();
            } else {
                fVar = new b();
                fVar.a = cVar.a();
                fVar.b = cVar.a();
                fVar.c = cVar.b();
                fVar.k = cVar.b();
                fVar.l = cVar.b();
                fVar.m = cVar.b();
            }
            this.h = fVar;
            fVar = this.h;
            fVar.d = cVar.b();
            fVar.e = cVar.a();
            fVar.f = cVar.a();
            fVar.g = cVar.a();
            fVar.h = cVar.a();
            fVar.i = cVar.a();
            fVar.j = cVar.a();
            this.i = new k[fVar.i];
            for (short s = (short) 0; s < fVar.i; s++) {
                cVar.a(fVar.a() + ((long) (fVar.h * s)));
                k hVar;
                if (d) {
                    hVar = new h();
                    hVar.g = cVar.b();
                    hVar.h = cVar.b();
                    hVar.a = cVar.c();
                    hVar.b = cVar.c();
                    hVar.c = cVar.c();
                    hVar.d = cVar.c();
                    hVar.i = cVar.b();
                    hVar.j = cVar.b();
                    hVar.e = cVar.c();
                    hVar.f = cVar.c();
                    this.i[s] = hVar;
                } else {
                    hVar = new d();
                    hVar.g = cVar.b();
                    hVar.h = cVar.b();
                    hVar.a = cVar.b();
                    hVar.b = cVar.b();
                    hVar.c = cVar.b();
                    hVar.d = cVar.b();
                    hVar.i = cVar.b();
                    hVar.j = cVar.b();
                    hVar.e = cVar.b();
                    hVar.f = cVar.b();
                    this.i[s] = hVar;
                }
            }
            short s2 = fVar.j;
            if (s2 > (short) -1) {
                k[] kVarArr = this.i;
                if (s2 < kVarArr.length) {
                    k kVar = kVarArr[s2];
                    if (kVar.h == 3) {
                        this.j = new byte[kVar.a()];
                        cVar.a(kVar.b());
                        cVar.a(this.j);
                        if (this.c) {
                            f();
                            return;
                        }
                        return;
                    }
                    stringBuilder = new StringBuilder();
                    stringBuilder.append("Wrong string section e_shstrndx=");
                    stringBuilder.append(fVar.j);
                    throw new UnknownFormatConversionException(stringBuilder.toString());
                }
            }
            stringBuilder = new StringBuilder();
            stringBuilder.append("Invalid e_shstrndx=");
            stringBuilder.append(fVar.j);
            throw new UnknownFormatConversionException(stringBuilder.toString());
        }
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append("Invalid elf magic: ");
        stringBuilder2.append(file);
        throw new UnknownFormatConversionException(stringBuilder2.toString());
    }

    public static boolean a(File file) {
        boolean z = false;
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, "r");
            long readInt = (long) randomAccessFile.readInt();
            randomAccessFile.close();
            if (readInt == 2135247942) {
                z = true;
            }
            return z;
        } catch (Throwable th) {
            th.printStackTrace();
            return false;
        }
    }

    public static boolean b(File file) {
        StringBuilder stringBuilder;
        Object e;
        String str;
        String str2 = "ELF";
        if (g() && a(file)) {
            try {
                e eVar = new e(file);
            } catch (IOException e2) {
                stringBuilder = new StringBuilder();
                stringBuilder.append("checkElfFile IOException: ");
                stringBuilder.append(e2);
                Log.e(str2, stringBuilder.toString());
                return false;
            } catch (UnknownFormatConversionException e3) {
                e = e3;
                stringBuilder = new StringBuilder();
                str = "checkElfFile UnknownFormatConversionException: ";
                stringBuilder.append(str);
                stringBuilder.append(e);
                Log.e(str2, stringBuilder.toString());
                return true;
            } catch (Throwable th) {
                e = th;
                stringBuilder = new StringBuilder();
                str = "checkElfFile Throwable: ";
                stringBuilder.append(str);
                stringBuilder.append(e);
                Log.e(str2, stringBuilder.toString());
                return true;
            }
        }
        return true;
    }

    private void f() throws IOException {
        a aVar = this.h;
        c cVar = this.g;
        boolean d = d();
        k a = a(".dynsym");
        short s = (short) 0;
        if (a != null) {
            cVar.a(a.b());
            int a2 = a.a() / (d ? 24 : 16);
            this.e = new l[a2];
            char[] cArr = new char[1];
            for (int i = 0; i < a2; i++) {
                l iVar;
                if (d) {
                    iVar = new i();
                    iVar.c = cVar.b();
                    cVar.a(cArr);
                    iVar.d = cArr[0];
                    cVar.a(cArr);
                    iVar.e = cArr[0];
                    iVar.a = cVar.c();
                    iVar.b = cVar.c();
                    iVar.f = cVar.a();
                    this.e[i] = iVar;
                } else {
                    iVar = new e();
                    iVar.c = cVar.b();
                    iVar.a = cVar.b();
                    iVar.b = cVar.b();
                    cVar.a(cArr);
                    iVar.d = cArr[0];
                    cVar.a(cArr);
                    iVar.e = cArr[0];
                    iVar.f = cVar.a();
                    this.e[i] = iVar;
                }
            }
            a = this.i[a.i];
            cVar.a(a.b());
            this.f = new byte[a.a()];
            cVar.a(this.f);
        }
        this.d = new j[aVar.g];
        while (s < aVar.g) {
            cVar.a(aVar.b() + ((long) (aVar.f * s)));
            j gVar;
            if (d) {
                gVar = new g();
                gVar.g = cVar.b();
                gVar.h = cVar.b();
                gVar.a = cVar.c();
                gVar.b = cVar.c();
                gVar.c = cVar.c();
                gVar.d = cVar.c();
                gVar.e = cVar.c();
                gVar.f = cVar.c();
                this.d[s] = gVar;
            } else {
                gVar = new c();
                gVar.g = cVar.b();
                gVar.h = cVar.b();
                gVar.a = cVar.b();
                gVar.b = cVar.b();
                gVar.c = cVar.b();
                gVar.d = cVar.b();
                gVar.e = cVar.b();
                gVar.f = cVar.b();
                this.d[s] = gVar;
            }
            s++;
        }
    }

    private static boolean g() {
        String property = System.getProperty("java.vm.version");
        return property != null && property.startsWith("2");
    }

    public final k a(String str) {
        for (k kVar : this.i) {
            if (str.equals(a(kVar.g))) {
                return kVar;
            }
        }
        return null;
    }

    public final String a(int i) {
        if (i == 0) {
            return "SHN_UNDEF";
        }
        int i2 = i;
        while (true) {
            byte[] bArr = this.j;
            if (bArr[i2] == (byte) 0) {
                return new String(bArr, i, i2 - i);
            }
            i2++;
        }
    }

    final boolean a() {
        return this.b[0] == a[0];
    }

    final char b() {
        return this.b[4];
    }

    final char c() {
        return this.b[5];
    }

    public void close() {
        this.g.close();
    }

    public final boolean d() {
        return b() == '\u0002';
    }

    public final boolean e() {
        return c() == '\u0001';
    }
}
