package com.tencent.smtt.utils;

import androidx.exifinterface.media.ExifInterface;
import com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.UnknownFormatConversionException;

/* renamed from: com.tencent.smtt.utils.e */
/* loaded from: classes4.dex */
public class C2688e implements Closeable {

    /* renamed from: a */
    public static final char[] f2012a = {127, 'E', 'L', 'F', 0};

    /* renamed from: b */
    public final char[] f2013b = new char[16];

    /* renamed from: c */
    public boolean f2014c;

    /* renamed from: d */
    public AbstractC2698j[] f2015d;

    /* renamed from: e */
    public AbstractC2700l[] f2016e;

    /* renamed from: f */
    public byte[] f2017f;

    /* renamed from: g */
    public final C2680c f2018g;

    /* renamed from: h */
    public final AbstractC2689a f2019h;

    /* renamed from: i */
    public final AbstractC2699k[] f2020i;

    /* renamed from: j */
    public byte[] f2021j;

    /* renamed from: com.tencent.smtt.utils.e$a */
    /* loaded from: classes4.dex */
    public static abstract class AbstractC2689a {

        /* renamed from: a */
        public short f2022a;

        /* renamed from: b */
        public short f2023b;

        /* renamed from: c */
        public int f2024c;

        /* renamed from: d */
        public int f2025d;

        /* renamed from: e */
        public short f2026e;

        /* renamed from: f */
        public short f2027f;

        /* renamed from: g */
        public short f2028g;

        /* renamed from: h */
        public short f2029h;

        /* renamed from: i */
        public short f2030i;

        /* renamed from: j */
        public short f2031j;

        /* renamed from: a */
        public abstract long mo141a();

        /* renamed from: b */
        public abstract long mo140b();
    }

    /* renamed from: com.tencent.smtt.utils.e$b */
    /* loaded from: classes4.dex */
    public static class C2690b extends AbstractC2689a {

        /* renamed from: k */
        public int f2032k;

        /* renamed from: l */
        public int f2033l;

        /* renamed from: m */
        public int f2034m;

        @Override // com.tencent.smtt.utils.C2688e.AbstractC2689a
        /* renamed from: a */
        public long mo141a() {
            return this.f2034m;
        }

        @Override // com.tencent.smtt.utils.C2688e.AbstractC2689a
        /* renamed from: b */
        public long mo140b() {
            return this.f2033l;
        }
    }

    /* renamed from: com.tencent.smtt.utils.e$c */
    /* loaded from: classes4.dex */
    public static class C2691c extends AbstractC2698j {

        /* renamed from: a */
        public int f2035a;

        /* renamed from: b */
        public int f2036b;

        /* renamed from: c */
        public int f2037c;

        /* renamed from: d */
        public int f2038d;

        /* renamed from: e */
        public int f2039e;

        /* renamed from: f */
        public int f2040f;
    }

    /* renamed from: com.tencent.smtt.utils.e$d */
    /* loaded from: classes4.dex */
    public static class C2692d extends AbstractC2699k {

        /* renamed from: a */
        public int f2041a;

        /* renamed from: b */
        public int f2042b;

        /* renamed from: c */
        public int f2043c;

        /* renamed from: d */
        public int f2044d;

        /* renamed from: e */
        public int f2045e;

        /* renamed from: f */
        public int f2046f;

        @Override // com.tencent.smtt.utils.C2688e.AbstractC2699k
        /* renamed from: a */
        public int mo139a() {
            return this.f2044d;
        }

        @Override // com.tencent.smtt.utils.C2688e.AbstractC2699k
        /* renamed from: b */
        public long mo138b() {
            return this.f2043c;
        }
    }

    /* renamed from: com.tencent.smtt.utils.e$e */
    /* loaded from: classes4.dex */
    public static class C2693e extends AbstractC2700l {

        /* renamed from: a */
        public int f2047a;

        /* renamed from: b */
        public int f2048b;
    }

    /* renamed from: com.tencent.smtt.utils.e$f */
    /* loaded from: classes4.dex */
    public static class C2694f extends AbstractC2689a {

        /* renamed from: k */
        public long f2049k;

        /* renamed from: l */
        public long f2050l;

        /* renamed from: m */
        public long f2051m;

        @Override // com.tencent.smtt.utils.C2688e.AbstractC2689a
        /* renamed from: a */
        public long mo141a() {
            return this.f2051m;
        }

        @Override // com.tencent.smtt.utils.C2688e.AbstractC2689a
        /* renamed from: b */
        public long mo140b() {
            return this.f2050l;
        }
    }

    /* renamed from: com.tencent.smtt.utils.e$g */
    /* loaded from: classes4.dex */
    public static class C2695g extends AbstractC2698j {

        /* renamed from: a */
        public long f2052a;

        /* renamed from: b */
        public long f2053b;

        /* renamed from: c */
        public long f2054c;

        /* renamed from: d */
        public long f2055d;

        /* renamed from: e */
        public long f2056e;

        /* renamed from: f */
        public long f2057f;
    }

    /* renamed from: com.tencent.smtt.utils.e$h */
    /* loaded from: classes4.dex */
    public static class C2696h extends AbstractC2699k {

        /* renamed from: a */
        public long f2058a;

        /* renamed from: b */
        public long f2059b;

        /* renamed from: c */
        public long f2060c;

        /* renamed from: d */
        public long f2061d;

        /* renamed from: e */
        public long f2062e;

        /* renamed from: f */
        public long f2063f;

        @Override // com.tencent.smtt.utils.C2688e.AbstractC2699k
        /* renamed from: a */
        public int mo139a() {
            return (int) this.f2061d;
        }

        @Override // com.tencent.smtt.utils.C2688e.AbstractC2699k
        /* renamed from: b */
        public long mo138b() {
            return this.f2060c;
        }
    }

    /* renamed from: com.tencent.smtt.utils.e$i */
    /* loaded from: classes4.dex */
    public static class C2697i extends AbstractC2700l {

        /* renamed from: a */
        public long f2064a;

        /* renamed from: b */
        public long f2065b;
    }

    /* renamed from: com.tencent.smtt.utils.e$j */
    /* loaded from: classes4.dex */
    public static abstract class AbstractC2698j {

        /* renamed from: g */
        public int f2066g;

        /* renamed from: h */
        public int f2067h;
    }

    /* renamed from: com.tencent.smtt.utils.e$k */
    /* loaded from: classes4.dex */
    public static abstract class AbstractC2699k {

        /* renamed from: g */
        public int f2068g;

        /* renamed from: h */
        public int f2069h;

        /* renamed from: i */
        public int f2070i;

        /* renamed from: j */
        public int f2071j;

        /* renamed from: a */
        public abstract int mo139a();

        /* renamed from: b */
        public abstract long mo138b();
    }

    /* renamed from: com.tencent.smtt.utils.e$l */
    /* loaded from: classes4.dex */
    public static abstract class AbstractC2700l {

        /* renamed from: c */
        public int f2072c;

        /* renamed from: d */
        public char f2073d;

        /* renamed from: e */
        public char f2074e;

        /* renamed from: f */
        public short f2075f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C2688e(File file) throws IOException, UnknownFormatConversionException {
        C2690b bVar;
        C2680c cVar = new C2680c(file);
        this.f2018g = cVar;
        cVar.m163a(this.f2013b);
        if (m152a()) {
            cVar.m165a(m144e());
            boolean d = m145d();
            if (d) {
                C2694f fVar = new C2694f();
                fVar.f2022a = cVar.m167a();
                fVar.f2023b = cVar.m167a();
                fVar.f2024c = cVar.m162b();
                fVar.f2049k = cVar.m161c();
                fVar.f2050l = cVar.m161c();
                fVar.f2051m = cVar.m161c();
                bVar = fVar;
            } else {
                C2690b bVar2 = new C2690b();
                bVar2.f2022a = cVar.m167a();
                bVar2.f2023b = cVar.m167a();
                bVar2.f2024c = cVar.m162b();
                bVar2.f2032k = cVar.m162b();
                bVar2.f2033l = cVar.m162b();
                bVar2.f2034m = cVar.m162b();
                bVar = bVar2;
            }
            this.f2019h = bVar;
            AbstractC2689a aVar = this.f2019h;
            aVar.f2025d = cVar.m162b();
            aVar.f2026e = cVar.m167a();
            aVar.f2027f = cVar.m167a();
            aVar.f2028g = cVar.m167a();
            aVar.f2029h = cVar.m167a();
            aVar.f2030i = cVar.m167a();
            aVar.f2031j = cVar.m167a();
            this.f2020i = new AbstractC2699k[aVar.f2030i];
            for (int i = 0; i < aVar.f2030i; i++) {
                cVar.m166a(aVar.mo141a() + (aVar.f2029h * i));
                if (d) {
                    C2696h hVar = new C2696h();
                    hVar.f2068g = cVar.m162b();
                    hVar.f2069h = cVar.m162b();
                    hVar.f2058a = cVar.m161c();
                    hVar.f2059b = cVar.m161c();
                    hVar.f2060c = cVar.m161c();
                    hVar.f2061d = cVar.m161c();
                    hVar.f2070i = cVar.m162b();
                    hVar.f2071j = cVar.m162b();
                    hVar.f2062e = cVar.m161c();
                    hVar.f2063f = cVar.m161c();
                    this.f2020i[i] = hVar;
                } else {
                    C2692d dVar = new C2692d();
                    dVar.f2068g = cVar.m162b();
                    dVar.f2069h = cVar.m162b();
                    dVar.f2041a = cVar.m162b();
                    dVar.f2042b = cVar.m162b();
                    dVar.f2043c = cVar.m162b();
                    dVar.f2044d = cVar.m162b();
                    dVar.f2070i = cVar.m162b();
                    dVar.f2071j = cVar.m162b();
                    dVar.f2045e = cVar.m162b();
                    dVar.f2046f = cVar.m162b();
                    this.f2020i[i] = dVar;
                }
            }
            short s = aVar.f2031j;
            if (s > -1) {
                AbstractC2699k[] kVarArr = this.f2020i;
                if (s < kVarArr.length) {
                    AbstractC2699k kVar = kVarArr[s];
                    if (kVar.f2069h == 3) {
                        this.f2021j = new byte[kVar.mo139a()];
                        cVar.m166a(kVar.mo138b());
                        cVar.m164a(this.f2021j);
                        if (this.f2014c) {
                            m143f();
                            return;
                        }
                        return;
                    }
                    throw new UnknownFormatConversionException("Wrong string section e_shstrndx=" + ((int) aVar.f2031j));
                }
            }
            throw new UnknownFormatConversionException("Invalid e_shstrndx=" + ((int) aVar.f2031j));
        }
        throw new UnknownFormatConversionException("Invalid elf magic: " + file);
    }

    /* renamed from: a */
    public static boolean m150a(File file) {
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, SsManifestParser.StreamIndexParser.KEY_FRAGMENT_REPEAT_COUNT);
            long readInt = randomAccessFile.readInt();
            randomAccessFile.close();
            return readInt == 2135247942;
        } catch (Throwable th) {
            th.printStackTrace();
            return false;
        }
    }

    /* renamed from: b */
    public static boolean m147b(File file) {
        UnknownFormatConversionException th;
        String str;
        StringBuilder sb;
        if (!m142g() || !m150a(file)) {
            return true;
        }
        try {
            new C2688e(file);
            return true;
        } catch (IOException e) {
            String str2 = "checkElfFile IOException: " + e;
            return false;
        } catch (UnknownFormatConversionException e2) {
            th = e2;
            sb = new StringBuilder();
            str = "checkElfFile UnknownFormatConversionException: ";
            sb.append(str);
            sb.append(th);
            sb.toString();
            return true;
        } catch (Throwable th2) {
            th = th2;
            sb = new StringBuilder();
            str = "checkElfFile Throwable: ";
            sb.append(str);
            sb.append(th);
            sb.toString();
            return true;
        }
    }

    /* renamed from: f */
    private void m143f() throws IOException {
        AbstractC2689a aVar = this.f2019h;
        C2680c cVar = this.f2018g;
        boolean d = m145d();
        AbstractC2699k a = m149a(".dynsym");
        if (a != null) {
            cVar.m166a(a.mo138b());
            int a2 = a.mo139a() / (d ? 24 : 16);
            this.f2016e = new AbstractC2700l[a2];
            char[] cArr = new char[1];
            for (int i = 0; i < a2; i++) {
                if (d) {
                    C2697i iVar = new C2697i();
                    iVar.f2072c = cVar.m162b();
                    cVar.m163a(cArr);
                    iVar.f2073d = cArr[0];
                    cVar.m163a(cArr);
                    iVar.f2074e = cArr[0];
                    iVar.f2064a = cVar.m161c();
                    iVar.f2065b = cVar.m161c();
                    iVar.f2075f = cVar.m167a();
                    this.f2016e[i] = iVar;
                } else {
                    C2693e eVar = new C2693e();
                    eVar.f2072c = cVar.m162b();
                    eVar.f2047a = cVar.m162b();
                    eVar.f2048b = cVar.m162b();
                    cVar.m163a(cArr);
                    eVar.f2073d = cArr[0];
                    cVar.m163a(cArr);
                    eVar.f2074e = cArr[0];
                    eVar.f2075f = cVar.m167a();
                    this.f2016e[i] = eVar;
                }
            }
            AbstractC2699k kVar = this.f2020i[a.f2070i];
            cVar.m166a(kVar.mo138b());
            byte[] bArr = new byte[kVar.mo139a()];
            this.f2017f = bArr;
            cVar.m164a(bArr);
        }
        this.f2015d = new AbstractC2698j[aVar.f2028g];
        for (int i2 = 0; i2 < aVar.f2028g; i2++) {
            cVar.m166a(aVar.mo140b() + (aVar.f2027f * i2));
            if (d) {
                C2695g gVar = new C2695g();
                gVar.f2066g = cVar.m162b();
                gVar.f2067h = cVar.m162b();
                gVar.f2052a = cVar.m161c();
                gVar.f2053b = cVar.m161c();
                gVar.f2054c = cVar.m161c();
                gVar.f2055d = cVar.m161c();
                gVar.f2056e = cVar.m161c();
                gVar.f2057f = cVar.m161c();
                this.f2015d[i2] = gVar;
            } else {
                C2691c cVar2 = new C2691c();
                cVar2.f2066g = cVar.m162b();
                cVar2.f2067h = cVar.m162b();
                cVar2.f2035a = cVar.m162b();
                cVar2.f2036b = cVar.m162b();
                cVar2.f2037c = cVar.m162b();
                cVar2.f2038d = cVar.m162b();
                cVar2.f2039e = cVar.m162b();
                cVar2.f2040f = cVar.m162b();
                this.f2015d[i2] = cVar2;
            }
        }
    }

    /* renamed from: g */
    public static boolean m142g() {
        String property = System.getProperty("java.vm.version");
        return property != null && property.startsWith(ExifInterface.GPS_MEASUREMENT_2D);
    }

    /* renamed from: a */
    public final AbstractC2699k m149a(String str) {
        AbstractC2699k[] kVarArr;
        for (AbstractC2699k kVar : this.f2020i) {
            if (str.equals(m151a(kVar.f2068g))) {
                return kVar;
            }
        }
        return null;
    }

    /* renamed from: a */
    public final String m151a(int i) {
        if (i == 0) {
            return "SHN_UNDEF";
        }
        int i2 = i;
        while (this.f2021j[i2] != 0) {
            i2++;
        }
        return new String(this.f2021j, i, i2 - i);
    }

    /* renamed from: a */
    public final boolean m152a() {
        return this.f2013b[0] == f2012a[0];
    }

    /* renamed from: b */
    public final char m148b() {
        return this.f2013b[4];
    }

    /* renamed from: c */
    public final char m146c() {
        return this.f2013b[5];
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f2018g.close();
    }

    /* renamed from: d */
    public final boolean m145d() {
        return m148b() == 2;
    }

    /* renamed from: e */
    public final boolean m144e() {
        return m146c() == 1;
    }
}
