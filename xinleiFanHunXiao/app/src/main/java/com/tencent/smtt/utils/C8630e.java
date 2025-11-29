package com.tencent.smtt.utils;

import android.util.Log;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.UnknownFormatConversionException;
import org.bouncycastle.pqc.math.linearalgebra.Matrix;

/* renamed from: com.tencent.smtt.utils.e */
/* loaded from: classes12.dex */
public class C8630e implements Closeable {

    /* renamed from: a */
    static final char[] f4019a = {127, 'E', Matrix.MATRIX_TYPE_RANDOM_LT, 'F', 0};

    /* renamed from: b */
    final char[] f4020b = new char[16];

    /* renamed from: c */
    boolean f4021c;

    /* renamed from: d */
    AbstractC8640j[] f4022d;

    /* renamed from: e */
    AbstractC8642l[] f4023e;

    /* renamed from: f */
    byte[] f4024f;

    /* renamed from: g */
    private final C8622c f4025g;

    /* renamed from: h */
    private final AbstractC8631a f4026h;

    /* renamed from: i */
    private final AbstractC8641k[] f4027i;

    /* renamed from: j */
    private byte[] f4028j;

    /* renamed from: com.tencent.smtt.utils.e$a */
    /* loaded from: classes12.dex */
    public static abstract class AbstractC8631a {

        /* renamed from: a */
        short f4029a;

        /* renamed from: b */
        short f4030b;

        /* renamed from: c */
        int f4031c;

        /* renamed from: d */
        int f4032d;

        /* renamed from: e */
        short f4033e;

        /* renamed from: f */
        short f4034f;

        /* renamed from: g */
        short f4035g;

        /* renamed from: h */
        short f4036h;

        /* renamed from: i */
        short f4037i;

        /* renamed from: j */
        short f4038j;

        /* renamed from: a */
        abstract long mo454a();

        /* renamed from: b */
        abstract long mo453b();
    }

    /* renamed from: com.tencent.smtt.utils.e$b */
    /* loaded from: classes12.dex */
    static class C8632b extends AbstractC8631a {

        /* renamed from: k */
        int f4039k;

        /* renamed from: l */
        int f4040l;

        /* renamed from: m */
        int f4041m;

        C8632b() {
        }

        @Override // com.tencent.smtt.utils.C8630e.AbstractC8631a
        /* renamed from: a */
        long mo454a() {
            return this.f4041m;
        }

        @Override // com.tencent.smtt.utils.C8630e.AbstractC8631a
        /* renamed from: b */
        long mo453b() {
            return this.f4040l;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.tencent.smtt.utils.e$c */
    /* loaded from: classes12.dex */
    public static class C8633c extends AbstractC8640j {

        /* renamed from: a */
        int f4042a;

        /* renamed from: b */
        int f4043b;

        /* renamed from: c */
        int f4044c;

        /* renamed from: d */
        int f4045d;

        /* renamed from: e */
        int f4046e;

        /* renamed from: f */
        int f4047f;

        C8633c() {
        }
    }

    /* renamed from: com.tencent.smtt.utils.e$d */
    /* loaded from: classes12.dex */
    static class C8634d extends AbstractC8641k {

        /* renamed from: a */
        int f4048a;

        /* renamed from: b */
        int f4049b;

        /* renamed from: c */
        int f4050c;

        /* renamed from: d */
        int f4051d;

        /* renamed from: e */
        int f4052e;

        /* renamed from: f */
        int f4053f;

        C8634d() {
        }

        @Override // com.tencent.smtt.utils.C8630e.AbstractC8641k
        /* renamed from: a */
        public int mo452a() {
            return this.f4051d;
        }

        @Override // com.tencent.smtt.utils.C8630e.AbstractC8641k
        /* renamed from: b */
        public long mo451b() {
            return this.f4050c;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.tencent.smtt.utils.e$e */
    /* loaded from: classes12.dex */
    public static class C8635e extends AbstractC8642l {

        /* renamed from: a */
        int f4054a;

        /* renamed from: b */
        int f4055b;

        C8635e() {
        }
    }

    /* renamed from: com.tencent.smtt.utils.e$f */
    /* loaded from: classes12.dex */
    static class C8636f extends AbstractC8631a {

        /* renamed from: k */
        long f4056k;

        /* renamed from: l */
        long f4057l;

        /* renamed from: m */
        long f4058m;

        C8636f() {
        }

        @Override // com.tencent.smtt.utils.C8630e.AbstractC8631a
        /* renamed from: a */
        long mo454a() {
            return this.f4058m;
        }

        @Override // com.tencent.smtt.utils.C8630e.AbstractC8631a
        /* renamed from: b */
        long mo453b() {
            return this.f4057l;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.tencent.smtt.utils.e$g */
    /* loaded from: classes12.dex */
    public static class C8637g extends AbstractC8640j {

        /* renamed from: a */
        long f4059a;

        /* renamed from: b */
        long f4060b;

        /* renamed from: c */
        long f4061c;

        /* renamed from: d */
        long f4062d;

        /* renamed from: e */
        long f4063e;

        /* renamed from: f */
        long f4064f;

        C8637g() {
        }
    }

    /* renamed from: com.tencent.smtt.utils.e$h */
    /* loaded from: classes12.dex */
    static class C8638h extends AbstractC8641k {

        /* renamed from: a */
        long f4065a;

        /* renamed from: b */
        long f4066b;

        /* renamed from: c */
        long f4067c;

        /* renamed from: d */
        long f4068d;

        /* renamed from: e */
        long f4069e;

        /* renamed from: f */
        long f4070f;

        C8638h() {
        }

        @Override // com.tencent.smtt.utils.C8630e.AbstractC8641k
        /* renamed from: a */
        public int mo452a() {
            return (int) this.f4068d;
        }

        @Override // com.tencent.smtt.utils.C8630e.AbstractC8641k
        /* renamed from: b */
        public long mo451b() {
            return this.f4067c;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.tencent.smtt.utils.e$i */
    /* loaded from: classes12.dex */
    public static class C8639i extends AbstractC8642l {

        /* renamed from: a */
        long f4071a;

        /* renamed from: b */
        long f4072b;

        C8639i() {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.tencent.smtt.utils.e$j */
    /* loaded from: classes12.dex */
    public static abstract class AbstractC8640j {

        /* renamed from: g */
        int f4073g;

        /* renamed from: h */
        int f4074h;

        AbstractC8640j() {
        }
    }

    /* renamed from: com.tencent.smtt.utils.e$k */
    /* loaded from: classes12.dex */
    public static abstract class AbstractC8641k {

        /* renamed from: g */
        int f4075g;

        /* renamed from: h */
        int f4076h;

        /* renamed from: i */
        int f4077i;

        /* renamed from: j */
        int f4078j;

        /* renamed from: a */
        public abstract int mo452a();

        /* renamed from: b */
        public abstract long mo451b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.tencent.smtt.utils.e$l */
    /* loaded from: classes12.dex */
    public static abstract class AbstractC8642l {

        /* renamed from: c */
        int f4079c;

        /* renamed from: d */
        char f4080d;

        /* renamed from: e */
        char f4081e;

        /* renamed from: f */
        short f4082f;

        AbstractC8642l() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C8630e(File file) throws IOException, UnknownFormatConversionException {
        C8632b bVar;
        C8622c cVar = new C8622c(file);
        this.f4025g = cVar;
        cVar.m476a(this.f4020b);
        if (m465a()) {
            cVar.m478a(m457e());
            boolean d = m458d();
            if (d) {
                C8636f fVar = new C8636f();
                fVar.f4029a = cVar.m480a();
                fVar.f4030b = cVar.m480a();
                fVar.f4031c = cVar.m475b();
                fVar.f4056k = cVar.m474c();
                fVar.f4057l = cVar.m474c();
                fVar.f4058m = cVar.m474c();
                bVar = fVar;
            } else {
                C8632b bVar2 = new C8632b();
                bVar2.f4029a = cVar.m480a();
                bVar2.f4030b = cVar.m480a();
                bVar2.f4031c = cVar.m475b();
                bVar2.f4039k = cVar.m475b();
                bVar2.f4040l = cVar.m475b();
                bVar2.f4041m = cVar.m475b();
                bVar = bVar2;
            }
            this.f4026h = bVar;
            AbstractC8631a aVar = this.f4026h;
            aVar.f4032d = cVar.m475b();
            aVar.f4033e = cVar.m480a();
            aVar.f4034f = cVar.m480a();
            aVar.f4035g = cVar.m480a();
            aVar.f4036h = cVar.m480a();
            aVar.f4037i = cVar.m480a();
            aVar.f4038j = cVar.m480a();
            this.f4027i = new AbstractC8641k[aVar.f4037i];
            for (int i = 0; i < aVar.f4037i; i++) {
                cVar.m479a(aVar.mo454a() + (aVar.f4036h * i));
                if (d) {
                    C8638h hVar = new C8638h();
                    hVar.f4075g = cVar.m475b();
                    hVar.f4076h = cVar.m475b();
                    hVar.f4065a = cVar.m474c();
                    hVar.f4066b = cVar.m474c();
                    hVar.f4067c = cVar.m474c();
                    hVar.f4068d = cVar.m474c();
                    hVar.f4077i = cVar.m475b();
                    hVar.f4078j = cVar.m475b();
                    hVar.f4069e = cVar.m474c();
                    hVar.f4070f = cVar.m474c();
                    this.f4027i[i] = hVar;
                } else {
                    C8634d dVar = new C8634d();
                    dVar.f4075g = cVar.m475b();
                    dVar.f4076h = cVar.m475b();
                    dVar.f4048a = cVar.m475b();
                    dVar.f4049b = cVar.m475b();
                    dVar.f4050c = cVar.m475b();
                    dVar.f4051d = cVar.m475b();
                    dVar.f4077i = cVar.m475b();
                    dVar.f4078j = cVar.m475b();
                    dVar.f4052e = cVar.m475b();
                    dVar.f4053f = cVar.m475b();
                    this.f4027i[i] = dVar;
                }
            }
            short s = aVar.f4038j;
            if (s > -1) {
                AbstractC8641k[] kVarArr = this.f4027i;
                if (s < kVarArr.length) {
                    AbstractC8641k kVar = kVarArr[s];
                    if (kVar.f4076h == 3) {
                        this.f4028j = new byte[kVar.mo452a()];
                        cVar.m479a(kVar.mo451b());
                        cVar.m477a(this.f4028j);
                        if (this.f4021c) {
                            m456f();
                            return;
                        }
                        return;
                    }
                    throw new UnknownFormatConversionException("Wrong string section e_shstrndx=" + ((int) aVar.f4038j));
                }
            }
            throw new UnknownFormatConversionException("Invalid e_shstrndx=" + ((int) aVar.f4038j));
        }
        throw new UnknownFormatConversionException("Invalid elf magic: " + file);
    }

    /* renamed from: a */
    public static boolean m463a(File file) {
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
    public static boolean m460b(File file) {
        UnknownFormatConversionException th;
        String str;
        StringBuilder sb;
        if (!m455g() || !m463a(file)) {
            return true;
        }
        try {
            new C8630e(file);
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
    private void m456f() throws IOException {
        AbstractC8631a aVar = this.f4026h;
        C8622c cVar = this.f4025g;
        boolean d = m458d();
        AbstractC8641k a = m462a(".dynsym");
        if (a != null) {
            cVar.m479a(a.mo451b());
            int a2 = a.mo452a() / (d ? 24 : 16);
            this.f4023e = new AbstractC8642l[a2];
            char[] cArr = new char[1];
            for (int i = 0; i < a2; i++) {
                if (d) {
                    C8639i iVar = new C8639i();
                    iVar.f4079c = cVar.m475b();
                    cVar.m476a(cArr);
                    iVar.f4080d = cArr[0];
                    cVar.m476a(cArr);
                    iVar.f4081e = cArr[0];
                    iVar.f4071a = cVar.m474c();
                    iVar.f4072b = cVar.m474c();
                    iVar.f4082f = cVar.m480a();
                    this.f4023e[i] = iVar;
                } else {
                    C8635e eVar = new C8635e();
                    eVar.f4079c = cVar.m475b();
                    eVar.f4054a = cVar.m475b();
                    eVar.f4055b = cVar.m475b();
                    cVar.m476a(cArr);
                    eVar.f4080d = cArr[0];
                    cVar.m476a(cArr);
                    eVar.f4081e = cArr[0];
                    eVar.f4082f = cVar.m480a();
                    this.f4023e[i] = eVar;
                }
            }
            AbstractC8641k kVar = this.f4027i[a.f4077i];
            cVar.m479a(kVar.mo451b());
            this.f4024f = new byte[kVar.mo452a()];
            cVar.m477a(this.f4024f);
        }
        this.f4022d = new AbstractC8640j[aVar.f4035g];
        for (int i2 = 0; i2 < aVar.f4035g; i2++) {
            cVar.m479a(aVar.mo453b() + (aVar.f4034f * i2));
            if (d) {
                C8637g gVar = new C8637g();
                gVar.f4073g = cVar.m475b();
                gVar.f4074h = cVar.m475b();
                gVar.f4059a = cVar.m474c();
                gVar.f4060b = cVar.m474c();
                gVar.f4061c = cVar.m474c();
                gVar.f4062d = cVar.m474c();
                gVar.f4063e = cVar.m474c();
                gVar.f4064f = cVar.m474c();
                this.f4022d[i2] = gVar;
            } else {
                C8633c cVar2 = new C8633c();
                cVar2.f4073g = cVar.m475b();
                cVar2.f4074h = cVar.m475b();
                cVar2.f4042a = cVar.m475b();
                cVar2.f4043b = cVar.m475b();
                cVar2.f4044c = cVar.m475b();
                cVar2.f4045d = cVar.m475b();
                cVar2.f4046e = cVar.m475b();
                cVar2.f4047f = cVar.m475b();
                this.f4022d[i2] = cVar2;
            }
        }
    }

    /* renamed from: g */
    private static boolean m455g() {
        String property = System.getProperty("java.vm.version");
        return property != null && property.startsWith("2");
    }

    /* renamed from: a */
    public final AbstractC8641k m462a(String str) {
        AbstractC8641k[] kVarArr;
        for (AbstractC8641k kVar : this.f4027i) {
            if (str.equals(m464a(kVar.f4075g))) {
                return kVar;
            }
        }
        return null;
    }

    /* renamed from: a */
    public final String m464a(int i) {
        if (i == 0) {
            return "SHN_UNDEF";
        }
        int i2 = i;
        while (true) {
            byte[] bArr = this.f4028j;
            if (bArr[i2] == 0) {
                return new String(bArr, i, i2 - i);
            }
            i2++;
        }
    }

    /* renamed from: a */
    final boolean m465a() {
        return this.f4020b[0] == f4019a[0];
    }

    /* renamed from: b */
    final char m461b() {
        return this.f4020b[4];
    }

    /* renamed from: c */
    final char m459c() {
        return this.f4020b[5];
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f4025g.close();
    }

    /* renamed from: d */
    public final boolean m458d() {
        return m461b() == 2;
    }

    /* renamed from: e */
    public final boolean m457e() {
        return m459c() == 1;
    }
}
