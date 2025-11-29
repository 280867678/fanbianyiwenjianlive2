package com.tencent.smtt.utils;

import android.util.Log;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.UnknownFormatConversionException;

/* renamed from: com.tencent.smtt.utils.e */
/* loaded from: classes2.dex */
public class C3798e implements Closeable {

    /* renamed from: a */
    public static final char[] f11422a = {127, 'E', 'L', 'F', 0};

    /* renamed from: b */
    public final char[] f11423b = new char[16];

    /* renamed from: c */
    public boolean f11424c;

    /* renamed from: d */
    public AbstractC3808j[] f11425d;

    /* renamed from: e */
    public AbstractC3810l[] f11426e;

    /* renamed from: f */
    public byte[] f11427f;

    /* renamed from: g */
    public final C3790c f11428g;

    /* renamed from: h */
    public final AbstractC3799a f11429h;

    /* renamed from: i */
    public final AbstractC3809k[] f11430i;

    /* renamed from: j */
    public byte[] f11431j;

    /* renamed from: com.tencent.smtt.utils.e$a */
    /* loaded from: classes2.dex */
    public static abstract class AbstractC3799a {

        /* renamed from: a */
        public short f11432a;

        /* renamed from: b */
        public short f11433b;

        /* renamed from: c */
        public int f11434c;

        /* renamed from: d */
        public int f11435d;

        /* renamed from: e */
        public short f11436e;

        /* renamed from: f */
        public short f11437f;

        /* renamed from: g */
        public short f11438g;

        /* renamed from: h */
        public short f11439h;

        /* renamed from: i */
        public short f11440i;

        /* renamed from: j */
        public short f11441j;

        /* renamed from: a */
        public abstract long mo11267a();

        /* renamed from: b */
        public abstract long mo11266b();
    }

    /* renamed from: com.tencent.smtt.utils.e$b */
    /* loaded from: classes2.dex */
    public static class C3800b extends AbstractC3799a {

        /* renamed from: k */
        public int f11442k;

        /* renamed from: l */
        public int f11443l;

        /* renamed from: m */
        public int f11444m;

        @Override // com.tencent.smtt.utils.C3798e.AbstractC3799a
        /* renamed from: a */
        public long mo11267a() {
            return this.f11444m;
        }

        @Override // com.tencent.smtt.utils.C3798e.AbstractC3799a
        /* renamed from: b */
        public long mo11266b() {
            return this.f11443l;
        }
    }

    /* renamed from: com.tencent.smtt.utils.e$c */
    /* loaded from: classes2.dex */
    public static class C3801c extends AbstractC3808j {

        /* renamed from: a */
        public int f11445a;

        /* renamed from: b */
        public int f11446b;

        /* renamed from: c */
        public int f11447c;

        /* renamed from: d */
        public int f11448d;

        /* renamed from: e */
        public int f11449e;

        /* renamed from: f */
        public int f11450f;
    }

    /* renamed from: com.tencent.smtt.utils.e$d */
    /* loaded from: classes2.dex */
    public static class C3802d extends AbstractC3809k {

        /* renamed from: a */
        public int f11451a;

        /* renamed from: b */
        public int f11452b;

        /* renamed from: c */
        public int f11453c;

        /* renamed from: d */
        public int f11454d;

        /* renamed from: e */
        public int f11455e;

        /* renamed from: f */
        public int f11456f;

        @Override // com.tencent.smtt.utils.C3798e.AbstractC3809k
        /* renamed from: a */
        public int mo11265a() {
            return this.f11454d;
        }

        @Override // com.tencent.smtt.utils.C3798e.AbstractC3809k
        /* renamed from: b */
        public long mo11264b() {
            return this.f11453c;
        }
    }

    /* renamed from: com.tencent.smtt.utils.e$e */
    /* loaded from: classes2.dex */
    public static class C3803e extends AbstractC3810l {

        /* renamed from: a */
        public int f11457a;

        /* renamed from: b */
        public int f11458b;
    }

    /* renamed from: com.tencent.smtt.utils.e$f */
    /* loaded from: classes2.dex */
    public static class C3804f extends AbstractC3799a {

        /* renamed from: k */
        public long f11459k;

        /* renamed from: l */
        public long f11460l;

        /* renamed from: m */
        public long f11461m;

        @Override // com.tencent.smtt.utils.C3798e.AbstractC3799a
        /* renamed from: a */
        public long mo11267a() {
            return this.f11461m;
        }

        @Override // com.tencent.smtt.utils.C3798e.AbstractC3799a
        /* renamed from: b */
        public long mo11266b() {
            return this.f11460l;
        }
    }

    /* renamed from: com.tencent.smtt.utils.e$g */
    /* loaded from: classes2.dex */
    public static class C3805g extends AbstractC3808j {

        /* renamed from: a */
        public long f11462a;

        /* renamed from: b */
        public long f11463b;

        /* renamed from: c */
        public long f11464c;

        /* renamed from: d */
        public long f11465d;

        /* renamed from: e */
        public long f11466e;

        /* renamed from: f */
        public long f11467f;
    }

    /* renamed from: com.tencent.smtt.utils.e$h */
    /* loaded from: classes2.dex */
    public static class C3806h extends AbstractC3809k {

        /* renamed from: a */
        public long f11468a;

        /* renamed from: b */
        public long f11469b;

        /* renamed from: c */
        public long f11470c;

        /* renamed from: d */
        public long f11471d;

        /* renamed from: e */
        public long f11472e;

        /* renamed from: f */
        public long f11473f;

        @Override // com.tencent.smtt.utils.C3798e.AbstractC3809k
        /* renamed from: a */
        public int mo11265a() {
            return (int) this.f11471d;
        }

        @Override // com.tencent.smtt.utils.C3798e.AbstractC3809k
        /* renamed from: b */
        public long mo11264b() {
            return this.f11470c;
        }
    }

    /* renamed from: com.tencent.smtt.utils.e$i */
    /* loaded from: classes2.dex */
    public static class C3807i extends AbstractC3810l {

        /* renamed from: a */
        public long f11474a;

        /* renamed from: b */
        public long f11475b;
    }

    /* renamed from: com.tencent.smtt.utils.e$j */
    /* loaded from: classes2.dex */
    public static abstract class AbstractC3808j {

        /* renamed from: g */
        public int f11476g;

        /* renamed from: h */
        public int f11477h;
    }

    /* renamed from: com.tencent.smtt.utils.e$k */
    /* loaded from: classes2.dex */
    public static abstract class AbstractC3809k {

        /* renamed from: g */
        public int f11478g;

        /* renamed from: h */
        public int f11479h;

        /* renamed from: i */
        public int f11480i;

        /* renamed from: j */
        public int f11481j;

        /* renamed from: a */
        public abstract int mo11265a();

        /* renamed from: b */
        public abstract long mo11264b();
    }

    /* renamed from: com.tencent.smtt.utils.e$l */
    /* loaded from: classes2.dex */
    public static abstract class AbstractC3810l {

        /* renamed from: c */
        public int f11482c;

        /* renamed from: d */
        public char f11483d;

        /* renamed from: e */
        public char f11484e;

        /* renamed from: f */
        public short f11485f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C3798e(File file) throws IOException, UnknownFormatConversionException {
        C3800b bVar;
        C3790c cVar = new C3790c(file);
        this.f11428g = cVar;
        cVar.m11289a(this.f11423b);
        if (m11278a()) {
            cVar.m11291a(m11270e());
            boolean d = m11271d();
            if (d) {
                C3804f fVar = new C3804f();
                fVar.f11432a = cVar.m11293a();
                fVar.f11433b = cVar.m11293a();
                fVar.f11434c = cVar.m11288b();
                fVar.f11459k = cVar.m11287c();
                fVar.f11460l = cVar.m11287c();
                fVar.f11461m = cVar.m11287c();
                bVar = fVar;
            } else {
                C3800b bVar2 = new C3800b();
                bVar2.f11432a = cVar.m11293a();
                bVar2.f11433b = cVar.m11293a();
                bVar2.f11434c = cVar.m11288b();
                bVar2.f11442k = cVar.m11288b();
                bVar2.f11443l = cVar.m11288b();
                bVar2.f11444m = cVar.m11288b();
                bVar = bVar2;
            }
            this.f11429h = bVar;
            AbstractC3799a aVar = this.f11429h;
            aVar.f11435d = cVar.m11288b();
            aVar.f11436e = cVar.m11293a();
            aVar.f11437f = cVar.m11293a();
            aVar.f11438g = cVar.m11293a();
            aVar.f11439h = cVar.m11293a();
            aVar.f11440i = cVar.m11293a();
            aVar.f11441j = cVar.m11293a();
            this.f11430i = new AbstractC3809k[aVar.f11440i];
            for (int i = 0; i < aVar.f11440i; i++) {
                cVar.m11292a(aVar.mo11267a() + (aVar.f11439h * i));
                if (d) {
                    C3806h hVar = new C3806h();
                    hVar.f11478g = cVar.m11288b();
                    hVar.f11479h = cVar.m11288b();
                    hVar.f11468a = cVar.m11287c();
                    hVar.f11469b = cVar.m11287c();
                    hVar.f11470c = cVar.m11287c();
                    hVar.f11471d = cVar.m11287c();
                    hVar.f11480i = cVar.m11288b();
                    hVar.f11481j = cVar.m11288b();
                    hVar.f11472e = cVar.m11287c();
                    hVar.f11473f = cVar.m11287c();
                    this.f11430i[i] = hVar;
                } else {
                    C3802d dVar = new C3802d();
                    dVar.f11478g = cVar.m11288b();
                    dVar.f11479h = cVar.m11288b();
                    dVar.f11451a = cVar.m11288b();
                    dVar.f11452b = cVar.m11288b();
                    dVar.f11453c = cVar.m11288b();
                    dVar.f11454d = cVar.m11288b();
                    dVar.f11480i = cVar.m11288b();
                    dVar.f11481j = cVar.m11288b();
                    dVar.f11455e = cVar.m11288b();
                    dVar.f11456f = cVar.m11288b();
                    this.f11430i[i] = dVar;
                }
            }
            short s = aVar.f11441j;
            if (s > -1) {
                AbstractC3809k[] kVarArr = this.f11430i;
                if (s < kVarArr.length) {
                    AbstractC3809k kVar = kVarArr[s];
                    if (kVar.f11479h == 3) {
                        this.f11431j = new byte[kVar.mo11265a()];
                        cVar.m11292a(kVar.mo11264b());
                        cVar.m11290a(this.f11431j);
                        if (this.f11424c) {
                            m11269f();
                            return;
                        }
                        return;
                    }
                    throw new UnknownFormatConversionException("Wrong string section e_shstrndx=" + ((int) aVar.f11441j));
                }
            }
            throw new UnknownFormatConversionException("Invalid e_shstrndx=" + ((int) aVar.f11441j));
        }
        throw new UnknownFormatConversionException("Invalid elf magic: " + file);
    }

    /* renamed from: a */
    public static boolean m11276a(File file) {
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
    public static boolean m11273b(File file) {
        UnknownFormatConversionException th;
        String str;
        StringBuilder sb;
        if (!m11268g() || !m11276a(file)) {
            return true;
        }
        try {
            new C3798e(file);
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
    private void m11269f() throws IOException {
        AbstractC3799a aVar = this.f11429h;
        C3790c cVar = this.f11428g;
        boolean d = m11271d();
        AbstractC3809k a = m11275a(".dynsym");
        if (a != null) {
            cVar.m11292a(a.mo11264b());
            int a2 = a.mo11265a() / (d ? 24 : 16);
            this.f11426e = new AbstractC3810l[a2];
            char[] cArr = new char[1];
            for (int i = 0; i < a2; i++) {
                if (d) {
                    C3807i iVar = new C3807i();
                    iVar.f11482c = cVar.m11288b();
                    cVar.m11289a(cArr);
                    iVar.f11483d = cArr[0];
                    cVar.m11289a(cArr);
                    iVar.f11484e = cArr[0];
                    iVar.f11474a = cVar.m11287c();
                    iVar.f11475b = cVar.m11287c();
                    iVar.f11485f = cVar.m11293a();
                    this.f11426e[i] = iVar;
                } else {
                    C3803e eVar = new C3803e();
                    eVar.f11482c = cVar.m11288b();
                    eVar.f11457a = cVar.m11288b();
                    eVar.f11458b = cVar.m11288b();
                    cVar.m11289a(cArr);
                    eVar.f11483d = cArr[0];
                    cVar.m11289a(cArr);
                    eVar.f11484e = cArr[0];
                    eVar.f11485f = cVar.m11293a();
                    this.f11426e[i] = eVar;
                }
            }
            AbstractC3809k kVar = this.f11430i[a.f11480i];
            cVar.m11292a(kVar.mo11264b());
            this.f11427f = new byte[kVar.mo11265a()];
            cVar.m11290a(this.f11427f);
        }
        this.f11425d = new AbstractC3808j[aVar.f11438g];
        for (int i2 = 0; i2 < aVar.f11438g; i2++) {
            cVar.m11292a(aVar.mo11266b() + (aVar.f11437f * i2));
            if (d) {
                C3805g gVar = new C3805g();
                gVar.f11476g = cVar.m11288b();
                gVar.f11477h = cVar.m11288b();
                gVar.f11462a = cVar.m11287c();
                gVar.f11463b = cVar.m11287c();
                gVar.f11464c = cVar.m11287c();
                gVar.f11465d = cVar.m11287c();
                gVar.f11466e = cVar.m11287c();
                gVar.f11467f = cVar.m11287c();
                this.f11425d[i2] = gVar;
            } else {
                C3801c cVar2 = new C3801c();
                cVar2.f11476g = cVar.m11288b();
                cVar2.f11477h = cVar.m11288b();
                cVar2.f11445a = cVar.m11288b();
                cVar2.f11446b = cVar.m11288b();
                cVar2.f11447c = cVar.m11288b();
                cVar2.f11448d = cVar.m11288b();
                cVar2.f11449e = cVar.m11288b();
                cVar2.f11450f = cVar.m11288b();
                this.f11425d[i2] = cVar2;
            }
        }
    }

    /* renamed from: g */
    public static boolean m11268g() {
        String property = System.getProperty("java.vm.version");
        return property != null && property.startsWith("2");
    }

    /* renamed from: a */
    public final AbstractC3809k m11275a(String str) {
        AbstractC3809k[] kVarArr;
        for (AbstractC3809k kVar : this.f11430i) {
            if (str.equals(m11277a(kVar.f11478g))) {
                return kVar;
            }
        }
        return null;
    }

    /* renamed from: a */
    public final String m11277a(int i) {
        if (i == 0) {
            return "SHN_UNDEF";
        }
        int i2 = i;
        while (true) {
            byte[] bArr = this.f11431j;
            if (bArr[i2] == 0) {
                return new String(bArr, i, i2 - i);
            }
            i2++;
        }
    }

    /* renamed from: a */
    public final boolean m11278a() {
        return this.f11423b[0] == f11422a[0];
    }

    /* renamed from: b */
    public final char m11274b() {
        return this.f11423b[4];
    }

    /* renamed from: c */
    public final char m11272c() {
        return this.f11423b[5];
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f11428g.close();
    }

    /* renamed from: d */
    public final boolean m11271d() {
        return m11274b() == 2;
    }

    /* renamed from: e */
    public final boolean m11270e() {
        return m11272c() == 1;
    }
}
