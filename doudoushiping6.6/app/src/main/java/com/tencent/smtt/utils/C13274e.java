package com.tencent.smtt.utils;

import android.util.Log;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.UnknownFormatConversionException;

/* renamed from: com.tencent.smtt.utils.e */
/* loaded from: classes3.dex */
public class C13274e implements Closeable {

    /* renamed from: a */
    static final char[] f46474a = {127, 'E', 'L', 'F', 0};

    /* renamed from: b */
    final char[] f46475b = new char[16];

    /* renamed from: c */
    boolean f46476c;

    /* renamed from: d */
    AbstractC13284j[] f46477d;

    /* renamed from: e */
    AbstractC13286l[] f46478e;

    /* renamed from: f */
    byte[] f46479f;

    /* renamed from: g */
    private final C13266c f46480g;

    /* renamed from: h */
    private final AbstractC13275a f46481h;

    /* renamed from: i */
    private final AbstractC13285k[] f46482i;

    /* renamed from: j */
    private byte[] f46483j;

    /* renamed from: com.tencent.smtt.utils.e$a */
    /* loaded from: classes3.dex */
    public static abstract class AbstractC13275a {

        /* renamed from: a */
        short f46484a;

        /* renamed from: b */
        short f46485b;

        /* renamed from: c */
        int f46486c;

        /* renamed from: d */
        int f46487d;

        /* renamed from: e */
        short f46488e;

        /* renamed from: f */
        short f46489f;

        /* renamed from: g */
        short f46490g;

        /* renamed from: h */
        short f46491h;

        /* renamed from: i */
        short f46492i;

        /* renamed from: j */
        short f46493j;

        /* renamed from: a */
        abstract long mo26528a();

        /* renamed from: b */
        abstract long mo26527b();
    }

    /* renamed from: com.tencent.smtt.utils.e$b */
    /* loaded from: classes3.dex */
    static class C13276b extends AbstractC13275a {

        /* renamed from: k */
        int f46494k;

        /* renamed from: l */
        int f46495l;

        /* renamed from: m */
        int f46496m;

        C13276b() {
        }

        @Override // com.tencent.smtt.utils.C13274e.AbstractC13275a
        /* renamed from: a */
        long mo26528a() {
            return this.f46496m;
        }

        @Override // com.tencent.smtt.utils.C13274e.AbstractC13275a
        /* renamed from: b */
        long mo26527b() {
            return this.f46495l;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.tencent.smtt.utils.e$c */
    /* loaded from: classes3.dex */
    public static class C13277c extends AbstractC13284j {

        /* renamed from: a */
        int f46497a;

        /* renamed from: b */
        int f46498b;

        /* renamed from: c */
        int f46499c;

        /* renamed from: d */
        int f46500d;

        /* renamed from: e */
        int f46501e;

        /* renamed from: f */
        int f46502f;

        C13277c() {
        }
    }

    /* renamed from: com.tencent.smtt.utils.e$d */
    /* loaded from: classes3.dex */
    static class C13278d extends AbstractC13285k {

        /* renamed from: a */
        int f46503a;

        /* renamed from: b */
        int f46504b;

        /* renamed from: c */
        int f46505c;

        /* renamed from: d */
        int f46506d;

        /* renamed from: e */
        int f46507e;

        /* renamed from: f */
        int f46508f;

        C13278d() {
        }

        @Override // com.tencent.smtt.utils.C13274e.AbstractC13285k
        /* renamed from: a */
        public int mo26526a() {
            return this.f46506d;
        }

        @Override // com.tencent.smtt.utils.C13274e.AbstractC13285k
        /* renamed from: b */
        public long mo26525b() {
            return this.f46505c;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.tencent.smtt.utils.e$e */
    /* loaded from: classes3.dex */
    public static class C13279e extends AbstractC13286l {

        /* renamed from: a */
        int f46509a;

        /* renamed from: b */
        int f46510b;

        C13279e() {
        }
    }

    /* renamed from: com.tencent.smtt.utils.e$f */
    /* loaded from: classes3.dex */
    static class C13280f extends AbstractC13275a {

        /* renamed from: k */
        long f46511k;

        /* renamed from: l */
        long f46512l;

        /* renamed from: m */
        long f46513m;

        C13280f() {
        }

        @Override // com.tencent.smtt.utils.C13274e.AbstractC13275a
        /* renamed from: a */
        long mo26528a() {
            return this.f46513m;
        }

        @Override // com.tencent.smtt.utils.C13274e.AbstractC13275a
        /* renamed from: b */
        long mo26527b() {
            return this.f46512l;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.tencent.smtt.utils.e$g */
    /* loaded from: classes3.dex */
    public static class C13281g extends AbstractC13284j {

        /* renamed from: a */
        long f46514a;

        /* renamed from: b */
        long f46515b;

        /* renamed from: c */
        long f46516c;

        /* renamed from: d */
        long f46517d;

        /* renamed from: e */
        long f46518e;

        /* renamed from: f */
        long f46519f;

        C13281g() {
        }
    }

    /* renamed from: com.tencent.smtt.utils.e$h */
    /* loaded from: classes3.dex */
    static class C13282h extends AbstractC13285k {

        /* renamed from: a */
        long f46520a;

        /* renamed from: b */
        long f46521b;

        /* renamed from: c */
        long f46522c;

        /* renamed from: d */
        long f46523d;

        /* renamed from: e */
        long f46524e;

        /* renamed from: f */
        long f46525f;

        C13282h() {
        }

        @Override // com.tencent.smtt.utils.C13274e.AbstractC13285k
        /* renamed from: a */
        public int mo26526a() {
            return (int) this.f46523d;
        }

        @Override // com.tencent.smtt.utils.C13274e.AbstractC13285k
        /* renamed from: b */
        public long mo26525b() {
            return this.f46522c;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.tencent.smtt.utils.e$i */
    /* loaded from: classes3.dex */
    public static class C13283i extends AbstractC13286l {

        /* renamed from: a */
        long f46526a;

        /* renamed from: b */
        long f46527b;

        C13283i() {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.tencent.smtt.utils.e$j */
    /* loaded from: classes3.dex */
    public static abstract class AbstractC13284j {

        /* renamed from: g */
        int f46528g;

        /* renamed from: h */
        int f46529h;

        AbstractC13284j() {
        }
    }

    /* renamed from: com.tencent.smtt.utils.e$k */
    /* loaded from: classes3.dex */
    public static abstract class AbstractC13285k {

        /* renamed from: g */
        int f46530g;

        /* renamed from: h */
        int f46531h;

        /* renamed from: i */
        int f46532i;

        /* renamed from: j */
        int f46533j;

        /* renamed from: a */
        public abstract int mo26526a();

        /* renamed from: b */
        public abstract long mo26525b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.tencent.smtt.utils.e$l */
    /* loaded from: classes3.dex */
    public static abstract class AbstractC13286l {

        /* renamed from: c */
        int f46534c;

        /* renamed from: d */
        char f46535d;

        /* renamed from: e */
        char f46536e;

        /* renamed from: f */
        short f46537f;

        AbstractC13286l() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C13274e(File file) throws IOException, UnknownFormatConversionException {
        C13276b bVar;
        C13266c cVar = new C13266c(file);
        this.f46480g = cVar;
        cVar.m26550a(this.f46475b);
        if (m26539a()) {
            cVar.m26552a(m26531e());
            boolean d = m26532d();
            if (d) {
                C13280f fVar = new C13280f();
                fVar.f46484a = cVar.m26554a();
                fVar.f46485b = cVar.m26554a();
                fVar.f46486c = cVar.m26549b();
                fVar.f46511k = cVar.m26548c();
                fVar.f46512l = cVar.m26548c();
                fVar.f46513m = cVar.m26548c();
                bVar = fVar;
            } else {
                C13276b bVar2 = new C13276b();
                bVar2.f46484a = cVar.m26554a();
                bVar2.f46485b = cVar.m26554a();
                bVar2.f46486c = cVar.m26549b();
                bVar2.f46494k = cVar.m26549b();
                bVar2.f46495l = cVar.m26549b();
                bVar2.f46496m = cVar.m26549b();
                bVar = bVar2;
            }
            this.f46481h = bVar;
            AbstractC13275a aVar = this.f46481h;
            aVar.f46487d = cVar.m26549b();
            aVar.f46488e = cVar.m26554a();
            aVar.f46489f = cVar.m26554a();
            aVar.f46490g = cVar.m26554a();
            aVar.f46491h = cVar.m26554a();
            aVar.f46492i = cVar.m26554a();
            aVar.f46493j = cVar.m26554a();
            this.f46482i = new AbstractC13285k[aVar.f46492i];
            for (int i = 0; i < aVar.f46492i; i++) {
                cVar.m26553a(aVar.mo26528a() + (aVar.f46491h * i));
                if (d) {
                    C13282h hVar = new C13282h();
                    hVar.f46530g = cVar.m26549b();
                    hVar.f46531h = cVar.m26549b();
                    hVar.f46520a = cVar.m26548c();
                    hVar.f46521b = cVar.m26548c();
                    hVar.f46522c = cVar.m26548c();
                    hVar.f46523d = cVar.m26548c();
                    hVar.f46532i = cVar.m26549b();
                    hVar.f46533j = cVar.m26549b();
                    hVar.f46524e = cVar.m26548c();
                    hVar.f46525f = cVar.m26548c();
                    this.f46482i[i] = hVar;
                } else {
                    C13278d dVar = new C13278d();
                    dVar.f46530g = cVar.m26549b();
                    dVar.f46531h = cVar.m26549b();
                    dVar.f46503a = cVar.m26549b();
                    dVar.f46504b = cVar.m26549b();
                    dVar.f46505c = cVar.m26549b();
                    dVar.f46506d = cVar.m26549b();
                    dVar.f46532i = cVar.m26549b();
                    dVar.f46533j = cVar.m26549b();
                    dVar.f46507e = cVar.m26549b();
                    dVar.f46508f = cVar.m26549b();
                    this.f46482i[i] = dVar;
                }
            }
            if (aVar.f46493j > -1) {
                short s = aVar.f46493j;
                AbstractC13285k[] kVarArr = this.f46482i;
                if (s < kVarArr.length) {
                    AbstractC13285k kVar = kVarArr[aVar.f46493j];
                    if (kVar.f46531h == 3) {
                        this.f46483j = new byte[kVar.mo26526a()];
                        cVar.m26553a(kVar.mo26525b());
                        cVar.m26551a(this.f46483j);
                        if (this.f46476c) {
                            m26530f();
                            return;
                        }
                        return;
                    }
                    throw new UnknownFormatConversionException("Wrong string section e_shstrndx=" + ((int) aVar.f46493j));
                }
            }
            throw new UnknownFormatConversionException("Invalid e_shstrndx=" + ((int) aVar.f46493j));
        }
        throw new UnknownFormatConversionException("Invalid elf magic: " + file);
    }

    /* renamed from: a */
    public static boolean m26537a(File file) {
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

    /* renamed from: b */
    public static boolean m26534b(File file) {
        Object th;
        String str;
        StringBuilder sb;
        if (!m26529g() || !m26537a(file)) {
            return true;
        }
        try {
            new C13274e(file);
            return true;
        } catch (IOException e) {
            Log.e("ELF", "checkElfFile IOException: " + e);
            return false;
        } catch (UnknownFormatConversionException e2) {
            th = e2;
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

    /* renamed from: f */
    private void m26530f() throws IOException {
        AbstractC13275a aVar = this.f46481h;
        C13266c cVar = this.f46480g;
        boolean d = m26532d();
        AbstractC13285k a = m26536a(".dynsym");
        if (a != null) {
            cVar.m26553a(a.mo26525b());
            int a2 = a.mo26526a() / (d ? 24 : 16);
            this.f46478e = new AbstractC13286l[a2];
            char[] cArr = new char[1];
            for (int i = 0; i < a2; i++) {
                if (d) {
                    C13283i iVar = new C13283i();
                    iVar.f46534c = cVar.m26549b();
                    cVar.m26550a(cArr);
                    iVar.f46535d = cArr[0];
                    cVar.m26550a(cArr);
                    iVar.f46536e = cArr[0];
                    iVar.f46526a = cVar.m26548c();
                    iVar.f46527b = cVar.m26548c();
                    iVar.f46537f = cVar.m26554a();
                    this.f46478e[i] = iVar;
                } else {
                    C13279e eVar = new C13279e();
                    eVar.f46534c = cVar.m26549b();
                    eVar.f46509a = cVar.m26549b();
                    eVar.f46510b = cVar.m26549b();
                    cVar.m26550a(cArr);
                    eVar.f46535d = cArr[0];
                    cVar.m26550a(cArr);
                    eVar.f46536e = cArr[0];
                    eVar.f46537f = cVar.m26554a();
                    this.f46478e[i] = eVar;
                }
            }
            AbstractC13285k kVar = this.f46482i[a.f46532i];
            cVar.m26553a(kVar.mo26525b());
            this.f46479f = new byte[kVar.mo26526a()];
            cVar.m26551a(this.f46479f);
        }
        this.f46477d = new AbstractC13284j[aVar.f46490g];
        for (int i2 = 0; i2 < aVar.f46490g; i2++) {
            cVar.m26553a(aVar.mo26527b() + (aVar.f46489f * i2));
            if (d) {
                C13281g gVar = new C13281g();
                gVar.f46528g = cVar.m26549b();
                gVar.f46529h = cVar.m26549b();
                gVar.f46514a = cVar.m26548c();
                gVar.f46515b = cVar.m26548c();
                gVar.f46516c = cVar.m26548c();
                gVar.f46517d = cVar.m26548c();
                gVar.f46518e = cVar.m26548c();
                gVar.f46519f = cVar.m26548c();
                this.f46477d[i2] = gVar;
            } else {
                C13277c cVar2 = new C13277c();
                cVar2.f46528g = cVar.m26549b();
                cVar2.f46529h = cVar.m26549b();
                cVar2.f46497a = cVar.m26549b();
                cVar2.f46498b = cVar.m26549b();
                cVar2.f46499c = cVar.m26549b();
                cVar2.f46500d = cVar.m26549b();
                cVar2.f46501e = cVar.m26549b();
                cVar2.f46502f = cVar.m26549b();
                this.f46477d[i2] = cVar2;
            }
        }
    }

    /* renamed from: g */
    private static boolean m26529g() {
        String property = System.getProperty("java.vm.version");
        return property != null && property.startsWith("2");
    }

    /* renamed from: a */
    public final AbstractC13285k m26536a(String str) {
        AbstractC13285k[] kVarArr;
        for (AbstractC13285k kVar : this.f46482i) {
            if (str.equals(m26538a(kVar.f46530g))) {
                return kVar;
            }
        }
        return null;
    }

    /* renamed from: a */
    public final String m26538a(int i) {
        if (i == 0) {
            return "SHN_UNDEF";
        }
        int i2 = i;
        while (true) {
            byte[] bArr = this.f46483j;
            if (bArr[i2] == 0) {
                return new String(bArr, i, i2 - i);
            }
            i2++;
        }
    }

    /* renamed from: a */
    final boolean m26539a() {
        return this.f46475b[0] == f46474a[0];
    }

    /* renamed from: b */
    final char m26535b() {
        return this.f46475b[4];
    }

    /* renamed from: c */
    final char m26533c() {
        return this.f46475b[5];
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f46480g.close();
    }

    /* renamed from: d */
    public final boolean m26532d() {
        return m26535b() == 2;
    }

    /* renamed from: e */
    public final boolean m26531e() {
        return m26533c() == 1;
    }
}
