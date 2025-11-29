package com.tencent.smtt.utils;

import android.util.Log;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.UnknownFormatConversionException;

/* renamed from: com.tencent.smtt.utils.e */
/* loaded from: classes9.dex */
public class C8636e implements Closeable {

    /* renamed from: a */
    static final char[] f4017a = {127, 'E', 'L', 'F', 0};

    /* renamed from: b */
    final char[] f4018b = new char[16];

    /* renamed from: c */
    boolean f4019c;

    /* renamed from: d */
    AbstractC8646j[] f4020d;

    /* renamed from: e */
    AbstractC8648l[] f4021e;

    /* renamed from: f */
    byte[] f4022f;

    /* renamed from: g */
    private final C8628c f4023g;

    /* renamed from: h */
    private final AbstractC8637a f4024h;

    /* renamed from: i */
    private final AbstractC8647k[] f4025i;

    /* renamed from: j */
    private byte[] f4026j;

    /* renamed from: com.tencent.smtt.utils.e$a */
    /* loaded from: classes9.dex */
    public static abstract class AbstractC8637a {

        /* renamed from: a */
        short f4027a;

        /* renamed from: b */
        short f4028b;

        /* renamed from: c */
        int f4029c;

        /* renamed from: d */
        int f4030d;

        /* renamed from: e */
        short f4031e;

        /* renamed from: f */
        short f4032f;

        /* renamed from: g */
        short f4033g;

        /* renamed from: h */
        short f4034h;

        /* renamed from: i */
        short f4035i;

        /* renamed from: j */
        short f4036j;

        /* renamed from: a */
        abstract long mo327a();

        /* renamed from: b */
        abstract long mo326b();
    }

    /* renamed from: com.tencent.smtt.utils.e$b */
    /* loaded from: classes9.dex */
    static class C8638b extends AbstractC8637a {

        /* renamed from: k */
        int f4037k;

        /* renamed from: l */
        int f4038l;

        /* renamed from: m */
        int f4039m;

        C8638b() {
        }

        @Override // com.tencent.smtt.utils.C8636e.AbstractC8637a
        /* renamed from: a */
        long mo327a() {
            return this.f4039m;
        }

        @Override // com.tencent.smtt.utils.C8636e.AbstractC8637a
        /* renamed from: b */
        long mo326b() {
            return this.f4038l;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.tencent.smtt.utils.e$c */
    /* loaded from: classes9.dex */
    public static class C8639c extends AbstractC8646j {

        /* renamed from: a */
        int f4040a;

        /* renamed from: b */
        int f4041b;

        /* renamed from: c */
        int f4042c;

        /* renamed from: d */
        int f4043d;

        /* renamed from: e */
        int f4044e;

        /* renamed from: f */
        int f4045f;

        C8639c() {
        }
    }

    /* renamed from: com.tencent.smtt.utils.e$d */
    /* loaded from: classes9.dex */
    static class C8640d extends AbstractC8647k {

        /* renamed from: a */
        int f4046a;

        /* renamed from: b */
        int f4047b;

        /* renamed from: c */
        int f4048c;

        /* renamed from: d */
        int f4049d;

        /* renamed from: e */
        int f4050e;

        /* renamed from: f */
        int f4051f;

        C8640d() {
        }

        @Override // com.tencent.smtt.utils.C8636e.AbstractC8647k
        /* renamed from: a */
        public int mo325a() {
            return this.f4049d;
        }

        @Override // com.tencent.smtt.utils.C8636e.AbstractC8647k
        /* renamed from: b */
        public long mo324b() {
            return this.f4048c;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.tencent.smtt.utils.e$e */
    /* loaded from: classes9.dex */
    public static class C8641e extends AbstractC8648l {

        /* renamed from: a */
        int f4052a;

        /* renamed from: b */
        int f4053b;

        C8641e() {
        }
    }

    /* renamed from: com.tencent.smtt.utils.e$f */
    /* loaded from: classes9.dex */
    static class C8642f extends AbstractC8637a {

        /* renamed from: k */
        long f4054k;

        /* renamed from: l */
        long f4055l;

        /* renamed from: m */
        long f4056m;

        C8642f() {
        }

        @Override // com.tencent.smtt.utils.C8636e.AbstractC8637a
        /* renamed from: a */
        long mo327a() {
            return this.f4056m;
        }

        @Override // com.tencent.smtt.utils.C8636e.AbstractC8637a
        /* renamed from: b */
        long mo326b() {
            return this.f4055l;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.tencent.smtt.utils.e$g */
    /* loaded from: classes9.dex */
    public static class C8643g extends AbstractC8646j {

        /* renamed from: a */
        long f4057a;

        /* renamed from: b */
        long f4058b;

        /* renamed from: c */
        long f4059c;

        /* renamed from: d */
        long f4060d;

        /* renamed from: e */
        long f4061e;

        /* renamed from: f */
        long f4062f;

        C8643g() {
        }
    }

    /* renamed from: com.tencent.smtt.utils.e$h */
    /* loaded from: classes9.dex */
    static class C8644h extends AbstractC8647k {

        /* renamed from: a */
        long f4063a;

        /* renamed from: b */
        long f4064b;

        /* renamed from: c */
        long f4065c;

        /* renamed from: d */
        long f4066d;

        /* renamed from: e */
        long f4067e;

        /* renamed from: f */
        long f4068f;

        C8644h() {
        }

        @Override // com.tencent.smtt.utils.C8636e.AbstractC8647k
        /* renamed from: a */
        public int mo325a() {
            return (int) this.f4066d;
        }

        @Override // com.tencent.smtt.utils.C8636e.AbstractC8647k
        /* renamed from: b */
        public long mo324b() {
            return this.f4065c;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.tencent.smtt.utils.e$i */
    /* loaded from: classes9.dex */
    public static class C8645i extends AbstractC8648l {

        /* renamed from: a */
        long f4069a;

        /* renamed from: b */
        long f4070b;

        C8645i() {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.tencent.smtt.utils.e$j */
    /* loaded from: classes9.dex */
    public static abstract class AbstractC8646j {

        /* renamed from: g */
        int f4071g;

        /* renamed from: h */
        int f4072h;

        AbstractC8646j() {
        }
    }

    /* renamed from: com.tencent.smtt.utils.e$k */
    /* loaded from: classes9.dex */
    public static abstract class AbstractC8647k {

        /* renamed from: g */
        int f4073g;

        /* renamed from: h */
        int f4074h;

        /* renamed from: i */
        int f4075i;

        /* renamed from: j */
        int f4076j;

        /* renamed from: a */
        public abstract int mo325a();

        /* renamed from: b */
        public abstract long mo324b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.tencent.smtt.utils.e$l */
    /* loaded from: classes9.dex */
    public static abstract class AbstractC8648l {

        /* renamed from: c */
        int f4077c;

        /* renamed from: d */
        char f4078d;

        /* renamed from: e */
        char f4079e;

        /* renamed from: f */
        short f4080f;

        AbstractC8648l() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C8636e(File file) throws IOException, UnknownFormatConversionException {
        C8638b bVar;
        C8628c cVar = new C8628c(file);
        this.f4023g = cVar;
        cVar.m349a(this.f4018b);
        if (m338a()) {
            cVar.m351a(m330e());
            boolean d = m331d();
            if (d) {
                C8642f fVar = new C8642f();
                fVar.f4027a = cVar.m353a();
                fVar.f4028b = cVar.m353a();
                fVar.f4029c = cVar.m348b();
                fVar.f4054k = cVar.m347c();
                fVar.f4055l = cVar.m347c();
                fVar.f4056m = cVar.m347c();
                bVar = fVar;
            } else {
                C8638b bVar2 = new C8638b();
                bVar2.f4027a = cVar.m353a();
                bVar2.f4028b = cVar.m353a();
                bVar2.f4029c = cVar.m348b();
                bVar2.f4037k = cVar.m348b();
                bVar2.f4038l = cVar.m348b();
                bVar2.f4039m = cVar.m348b();
                bVar = bVar2;
            }
            this.f4024h = bVar;
            AbstractC8637a aVar = this.f4024h;
            aVar.f4030d = cVar.m348b();
            aVar.f4031e = cVar.m353a();
            aVar.f4032f = cVar.m353a();
            aVar.f4033g = cVar.m353a();
            aVar.f4034h = cVar.m353a();
            aVar.f4035i = cVar.m353a();
            aVar.f4036j = cVar.m353a();
            this.f4025i = new AbstractC8647k[aVar.f4035i];
            for (int i = 0; i < aVar.f4035i; i++) {
                cVar.m352a(aVar.mo327a() + (aVar.f4034h * i));
                if (d) {
                    C8644h hVar = new C8644h();
                    hVar.f4073g = cVar.m348b();
                    hVar.f4074h = cVar.m348b();
                    hVar.f4063a = cVar.m347c();
                    hVar.f4064b = cVar.m347c();
                    hVar.f4065c = cVar.m347c();
                    hVar.f4066d = cVar.m347c();
                    hVar.f4075i = cVar.m348b();
                    hVar.f4076j = cVar.m348b();
                    hVar.f4067e = cVar.m347c();
                    hVar.f4068f = cVar.m347c();
                    this.f4025i[i] = hVar;
                } else {
                    C8640d dVar = new C8640d();
                    dVar.f4073g = cVar.m348b();
                    dVar.f4074h = cVar.m348b();
                    dVar.f4046a = cVar.m348b();
                    dVar.f4047b = cVar.m348b();
                    dVar.f4048c = cVar.m348b();
                    dVar.f4049d = cVar.m348b();
                    dVar.f4075i = cVar.m348b();
                    dVar.f4076j = cVar.m348b();
                    dVar.f4050e = cVar.m348b();
                    dVar.f4051f = cVar.m348b();
                    this.f4025i[i] = dVar;
                }
            }
            short s = aVar.f4036j;
            if (s > -1) {
                AbstractC8647k[] kVarArr = this.f4025i;
                if (s < kVarArr.length) {
                    AbstractC8647k kVar = kVarArr[s];
                    if (kVar.f4074h == 3) {
                        this.f4026j = new byte[kVar.mo325a()];
                        cVar.m352a(kVar.mo324b());
                        cVar.m350a(this.f4026j);
                        if (this.f4019c) {
                            m329f();
                            return;
                        }
                        return;
                    }
                    throw new UnknownFormatConversionException("Wrong string section e_shstrndx=" + ((int) aVar.f4036j));
                }
            }
            throw new UnknownFormatConversionException("Invalid e_shstrndx=" + ((int) aVar.f4036j));
        }
        throw new UnknownFormatConversionException("Invalid elf magic: " + file);
    }

    /* renamed from: a */
    public static boolean m336a(File file) {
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
    public static boolean m333b(File file) {
        UnknownFormatConversionException th;
        String str;
        StringBuilder sb;
        if (!m328g() || !m336a(file)) {
            return true;
        }
        try {
            new C8636e(file);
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
    private void m329f() throws IOException {
        AbstractC8637a aVar = this.f4024h;
        C8628c cVar = this.f4023g;
        boolean d = m331d();
        AbstractC8647k a = m335a(".dynsym");
        if (a != null) {
            cVar.m352a(a.mo324b());
            int a2 = a.mo325a() / (d ? 24 : 16);
            this.f4021e = new AbstractC8648l[a2];
            char[] cArr = new char[1];
            for (int i = 0; i < a2; i++) {
                if (d) {
                    C8645i iVar = new C8645i();
                    iVar.f4077c = cVar.m348b();
                    cVar.m349a(cArr);
                    iVar.f4078d = cArr[0];
                    cVar.m349a(cArr);
                    iVar.f4079e = cArr[0];
                    iVar.f4069a = cVar.m347c();
                    iVar.f4070b = cVar.m347c();
                    iVar.f4080f = cVar.m353a();
                    this.f4021e[i] = iVar;
                } else {
                    C8641e eVar = new C8641e();
                    eVar.f4077c = cVar.m348b();
                    eVar.f4052a = cVar.m348b();
                    eVar.f4053b = cVar.m348b();
                    cVar.m349a(cArr);
                    eVar.f4078d = cArr[0];
                    cVar.m349a(cArr);
                    eVar.f4079e = cArr[0];
                    eVar.f4080f = cVar.m353a();
                    this.f4021e[i] = eVar;
                }
            }
            AbstractC8647k kVar = this.f4025i[a.f4075i];
            cVar.m352a(kVar.mo324b());
            this.f4022f = new byte[kVar.mo325a()];
            cVar.m350a(this.f4022f);
        }
        this.f4020d = new AbstractC8646j[aVar.f4033g];
        for (int i2 = 0; i2 < aVar.f4033g; i2++) {
            cVar.m352a(aVar.mo326b() + (aVar.f4032f * i2));
            if (d) {
                C8643g gVar = new C8643g();
                gVar.f4071g = cVar.m348b();
                gVar.f4072h = cVar.m348b();
                gVar.f4057a = cVar.m347c();
                gVar.f4058b = cVar.m347c();
                gVar.f4059c = cVar.m347c();
                gVar.f4060d = cVar.m347c();
                gVar.f4061e = cVar.m347c();
                gVar.f4062f = cVar.m347c();
                this.f4020d[i2] = gVar;
            } else {
                C8639c cVar2 = new C8639c();
                cVar2.f4071g = cVar.m348b();
                cVar2.f4072h = cVar.m348b();
                cVar2.f4040a = cVar.m348b();
                cVar2.f4041b = cVar.m348b();
                cVar2.f4042c = cVar.m348b();
                cVar2.f4043d = cVar.m348b();
                cVar2.f4044e = cVar.m348b();
                cVar2.f4045f = cVar.m348b();
                this.f4020d[i2] = cVar2;
            }
        }
    }

    /* renamed from: g */
    private static boolean m328g() {
        String property = System.getProperty("java.vm.version");
        return property != null && property.startsWith("2");
    }

    /* renamed from: a */
    public final AbstractC8647k m335a(String str) {
        AbstractC8647k[] kVarArr;
        for (AbstractC8647k kVar : this.f4025i) {
            if (str.equals(m337a(kVar.f4073g))) {
                return kVar;
            }
        }
        return null;
    }

    /* renamed from: a */
    public final String m337a(int i) {
        if (i == 0) {
            return "SHN_UNDEF";
        }
        int i2 = i;
        while (true) {
            byte[] bArr = this.f4026j;
            if (bArr[i2] == 0) {
                return new String(bArr, i, i2 - i);
            }
            i2++;
        }
    }

    /* renamed from: a */
    final boolean m338a() {
        return this.f4018b[0] == f4017a[0];
    }

    /* renamed from: b */
    final char m334b() {
        return this.f4018b[4];
    }

    /* renamed from: c */
    final char m332c() {
        return this.f4018b[5];
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f4023g.close();
    }

    /* renamed from: d */
    public final boolean m331d() {
        return m334b() == 2;
    }

    /* renamed from: e */
    public final boolean m330e() {
        return m332c() == 1;
    }
}
