package com.tencent.smtt.utils;

import android.util.Log;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.UnknownFormatConversionException;

/* renamed from: com.tencent.smtt.utils.e */
public class C4735e implements Closeable {

    /* renamed from: a */
    static final char[] f2767a = {127, 'E', 'L', 'F', 0};

    /* renamed from: b */
    final char[] f2768b = new char[16];

    /* renamed from: c */
    boolean f2769c;

    /* renamed from: d */
    AbstractC4745j[] f2770d;

    /* renamed from: e */
    AbstractC4747l[] f2771e;

    /* renamed from: f */
    byte[] f2772f;

    /* renamed from: g */
    private final C4727c f2773g;

    /* renamed from: h */
    private final AbstractC4736a f2774h;

    /* renamed from: i */
    private final AbstractC4746k[] f2775i;

    /* renamed from: j */
    private byte[] f2776j;

    /* renamed from: com.tencent.smtt.utils.e$a */
    public static abstract class AbstractC4736a {

        /* renamed from: a */
        short f2777a;

        /* renamed from: b */
        short f2778b;

        /* renamed from: c */
        int f2779c;

        /* renamed from: d */
        int f2780d;

        /* renamed from: e */
        short f2781e;

        /* renamed from: f */
        short f2782f;

        /* renamed from: g */
        short f2783g;

        /* renamed from: h */
        short f2784h;

        /* renamed from: i */
        short f2785i;

        /* renamed from: j */
        short f2786j;

        /* access modifiers changed from: package-private */
        /* renamed from: a */
        public abstract long mo52620a();

        /* access modifiers changed from: package-private */
        /* renamed from: b */
        public abstract long mo52621b();
    }

    /* renamed from: com.tencent.smtt.utils.e$b */
    static class C4737b extends AbstractC4736a {

        /* renamed from: k */
        int f2787k;

        /* renamed from: l */
        int f2788l;

        /* renamed from: m */
        int f2789m;

        C4737b() {
        }

        /* access modifiers changed from: package-private */
        @Override // com.tencent.smtt.utils.C4735e.AbstractC4736a
        /* renamed from: a */
        public long mo52620a() {
            return (long) this.f2789m;
        }

        /* access modifiers changed from: package-private */
        @Override // com.tencent.smtt.utils.C4735e.AbstractC4736a
        /* renamed from: b */
        public long mo52621b() {
            return (long) this.f2788l;
        }
    }

    /* access modifiers changed from: package-private */
    /* renamed from: com.tencent.smtt.utils.e$c */
    public static class C4738c extends AbstractC4745j {

        /* renamed from: a */
        int f2790a;

        /* renamed from: b */
        int f2791b;

        /* renamed from: c */
        int f2792c;

        /* renamed from: d */
        int f2793d;

        /* renamed from: e */
        int f2794e;

        /* renamed from: f */
        int f2795f;

        C4738c() {
        }
    }

    /* renamed from: com.tencent.smtt.utils.e$d */
    static class C4739d extends AbstractC4746k {

        /* renamed from: a */
        int f2796a;

        /* renamed from: b */
        int f2797b;

        /* renamed from: c */
        int f2798c;

        /* renamed from: d */
        int f2799d;

        /* renamed from: e */
        int f2800e;

        /* renamed from: f */
        int f2801f;

        C4739d() {
        }

        @Override // com.tencent.smtt.utils.C4735e.AbstractC4746k
        /* renamed from: a */
        public int mo52622a() {
            return this.f2799d;
        }

        @Override // com.tencent.smtt.utils.C4735e.AbstractC4746k
        /* renamed from: b */
        public long mo52623b() {
            return (long) this.f2798c;
        }
    }

    /* access modifiers changed from: package-private */
    /* renamed from: com.tencent.smtt.utils.e$e */
    public static class C4740e extends AbstractC4747l {

        /* renamed from: a */
        int f2802a;

        /* renamed from: b */
        int f2803b;

        C4740e() {
        }
    }

    /* renamed from: com.tencent.smtt.utils.e$f */
    static class C4741f extends AbstractC4736a {

        /* renamed from: k */
        long f2804k;

        /* renamed from: l */
        long f2805l;

        /* renamed from: m */
        long f2806m;

        C4741f() {
        }

        /* access modifiers changed from: package-private */
        @Override // com.tencent.smtt.utils.C4735e.AbstractC4736a
        /* renamed from: a */
        public long mo52620a() {
            return this.f2806m;
        }

        /* access modifiers changed from: package-private */
        @Override // com.tencent.smtt.utils.C4735e.AbstractC4736a
        /* renamed from: b */
        public long mo52621b() {
            return this.f2805l;
        }
    }

    /* access modifiers changed from: package-private */
    /* renamed from: com.tencent.smtt.utils.e$g */
    public static class C4742g extends AbstractC4745j {

        /* renamed from: a */
        long f2807a;

        /* renamed from: b */
        long f2808b;

        /* renamed from: c */
        long f2809c;

        /* renamed from: d */
        long f2810d;

        /* renamed from: e */
        long f2811e;

        /* renamed from: f */
        long f2812f;

        C4742g() {
        }
    }

    /* renamed from: com.tencent.smtt.utils.e$h */
    static class C4743h extends AbstractC4746k {

        /* renamed from: a */
        long f2813a;

        /* renamed from: b */
        long f2814b;

        /* renamed from: c */
        long f2815c;

        /* renamed from: d */
        long f2816d;

        /* renamed from: e */
        long f2817e;

        /* renamed from: f */
        long f2818f;

        C4743h() {
        }

        @Override // com.tencent.smtt.utils.C4735e.AbstractC4746k
        /* renamed from: a */
        public int mo52622a() {
            return (int) this.f2816d;
        }

        @Override // com.tencent.smtt.utils.C4735e.AbstractC4746k
        /* renamed from: b */
        public long mo52623b() {
            return this.f2815c;
        }
    }

    /* access modifiers changed from: package-private */
    /* renamed from: com.tencent.smtt.utils.e$i */
    public static class C4744i extends AbstractC4747l {

        /* renamed from: a */
        long f2819a;

        /* renamed from: b */
        long f2820b;

        C4744i() {
        }
    }

    /* access modifiers changed from: package-private */
    /* renamed from: com.tencent.smtt.utils.e$j */
    public static abstract class AbstractC4745j {

        /* renamed from: g */
        int f2821g;

        /* renamed from: h */
        int f2822h;

        AbstractC4745j() {
        }
    }

    /* renamed from: com.tencent.smtt.utils.e$k */
    public static abstract class AbstractC4746k {

        /* renamed from: g */
        int f2823g;

        /* renamed from: h */
        int f2824h;

        /* renamed from: i */
        int f2825i;

        /* renamed from: j */
        int f2826j;

        /* renamed from: a */
        public abstract int mo52622a();

        /* renamed from: b */
        public abstract long mo52623b();
    }

    /* access modifiers changed from: package-private */
    /* renamed from: com.tencent.smtt.utils.e$l */
    public static abstract class AbstractC4747l {

        /* renamed from: c */
        int f2827c;

        /* renamed from: d */
        char f2828d;

        /* renamed from: e */
        char f2829e;

        /* renamed from: f */
        short f2830f;

        AbstractC4747l() {
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v11, resolved type: com.tencent.smtt.utils.e$f */
    /* JADX WARN: Multi-variable type inference failed */
    public C4735e(File file) throws IOException, UnknownFormatConversionException {
        C4737b bVar;
        C4727c cVar = new C4727c(file);
        this.f2773g = cVar;
        cVar.mo52596a(this.f2768b);
        if (mo52614a()) {
            cVar.mo52599a(mo52619e());
            boolean d = mo52618d();
            if (d) {
                C4741f fVar = new C4741f();
                fVar.f2777a = cVar.mo52597a();
                fVar.f2778b = cVar.mo52597a();
                fVar.f2779c = cVar.mo52600b();
                fVar.f2804k = cVar.mo52601c();
                fVar.f2805l = cVar.mo52601c();
                fVar.f2806m = cVar.mo52601c();
                bVar = fVar;
            } else {
                C4737b bVar2 = new C4737b();
                bVar2.f2777a = cVar.mo52597a();
                bVar2.f2778b = cVar.mo52597a();
                bVar2.f2779c = cVar.mo52600b();
                bVar2.f2787k = cVar.mo52600b();
                bVar2.f2788l = cVar.mo52600b();
                bVar2.f2789m = cVar.mo52600b();
                bVar = bVar2;
            }
            this.f2774h = bVar;
            AbstractC4736a aVar = this.f2774h;
            aVar.f2780d = cVar.mo52600b();
            aVar.f2781e = cVar.mo52597a();
            aVar.f2782f = cVar.mo52597a();
            aVar.f2783g = cVar.mo52597a();
            aVar.f2784h = cVar.mo52597a();
            aVar.f2785i = cVar.mo52597a();
            aVar.f2786j = cVar.mo52597a();
            this.f2775i = new AbstractC4746k[aVar.f2785i];
            for (int i = 0; i < aVar.f2785i; i++) {
                cVar.mo52598a(aVar.mo52620a() + ((long) (aVar.f2784h * i)));
                if (d) {
                    C4743h hVar = new C4743h();
                    hVar.f2823g = cVar.mo52600b();
                    hVar.f2824h = cVar.mo52600b();
                    hVar.f2813a = cVar.mo52601c();
                    hVar.f2814b = cVar.mo52601c();
                    hVar.f2815c = cVar.mo52601c();
                    hVar.f2816d = cVar.mo52601c();
                    hVar.f2825i = cVar.mo52600b();
                    hVar.f2826j = cVar.mo52600b();
                    hVar.f2817e = cVar.mo52601c();
                    hVar.f2818f = cVar.mo52601c();
                    this.f2775i[i] = hVar;
                } else {
                    C4739d dVar = new C4739d();
                    dVar.f2823g = cVar.mo52600b();
                    dVar.f2824h = cVar.mo52600b();
                    dVar.f2796a = cVar.mo52600b();
                    dVar.f2797b = cVar.mo52600b();
                    dVar.f2798c = cVar.mo52600b();
                    dVar.f2799d = cVar.mo52600b();
                    dVar.f2825i = cVar.mo52600b();
                    dVar.f2826j = cVar.mo52600b();
                    dVar.f2800e = cVar.mo52600b();
                    dVar.f2801f = cVar.mo52600b();
                    this.f2775i[i] = dVar;
                }
            }
            short s = aVar.f2786j;
            if (s > -1) {
                AbstractC4746k[] kVarArr = this.f2775i;
                if (s < kVarArr.length) {
                    AbstractC4746k kVar = kVarArr[s];
                    if (kVar.f2824h == 3) {
                        this.f2776j = new byte[kVar.mo52622a()];
                        cVar.mo52598a(kVar.mo52623b());
                        cVar.mo52595a(this.f2776j);
                        if (this.f2769c) {
                            m3036f();
                            return;
                        }
                        return;
                    }
                    throw new UnknownFormatConversionException("Wrong string section e_shstrndx=" + ((int) aVar.f2786j));
                }
            }
            throw new UnknownFormatConversionException("Invalid e_shstrndx=" + ((int) aVar.f2786j));
        }
        throw new UnknownFormatConversionException("Invalid elf magic: " + file);
    }

    /* renamed from: a */
    public static boolean m3034a(File file) {
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, "r");
            long readInt = (long) randomAccessFile.readInt();
            randomAccessFile.close();
            return readInt == 2135247942;
        } catch (Throwable th) {
            th.printStackTrace();
            return false;
        }
    }

    /* renamed from: b */
    public static boolean m3035b(File file) {
        UnknownFormatConversionException th;
        String str;
        StringBuilder sb;
        if (!m3037g() || !m3034a(file)) {
            return true;
        }
        try {
            new C4735e(file);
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
    private void m3036f() throws IOException {
        AbstractC4736a aVar = this.f2774h;
        C4727c cVar = this.f2773g;
        boolean d = mo52618d();
        AbstractC4746k a = mo52612a(".dynsym");
        if (a != null) {
            cVar.mo52598a(a.mo52623b());
            int a2 = a.mo52622a() / (d ? 24 : 16);
            this.f2771e = new AbstractC4747l[a2];
            char[] cArr = new char[1];
            for (int i = 0; i < a2; i++) {
                if (d) {
                    C4744i iVar = new C4744i();
                    iVar.f2827c = cVar.mo52600b();
                    cVar.mo52596a(cArr);
                    iVar.f2828d = cArr[0];
                    cVar.mo52596a(cArr);
                    iVar.f2829e = cArr[0];
                    iVar.f2819a = cVar.mo52601c();
                    iVar.f2820b = cVar.mo52601c();
                    iVar.f2830f = cVar.mo52597a();
                    this.f2771e[i] = iVar;
                } else {
                    C4740e eVar = new C4740e();
                    eVar.f2827c = cVar.mo52600b();
                    eVar.f2802a = cVar.mo52600b();
                    eVar.f2803b = cVar.mo52600b();
                    cVar.mo52596a(cArr);
                    eVar.f2828d = cArr[0];
                    cVar.mo52596a(cArr);
                    eVar.f2829e = cArr[0];
                    eVar.f2830f = cVar.mo52597a();
                    this.f2771e[i] = eVar;
                }
            }
            AbstractC4746k kVar = this.f2775i[a.f2825i];
            cVar.mo52598a(kVar.mo52623b());
            this.f2772f = new byte[kVar.mo52622a()];
            cVar.mo52595a(this.f2772f);
        }
        this.f2770d = new AbstractC4745j[aVar.f2783g];
        for (int i2 = 0; i2 < aVar.f2783g; i2++) {
            cVar.mo52598a(aVar.mo52621b() + ((long) (aVar.f2782f * i2)));
            if (d) {
                C4742g gVar = new C4742g();
                gVar.f2821g = cVar.mo52600b();
                gVar.f2822h = cVar.mo52600b();
                gVar.f2807a = cVar.mo52601c();
                gVar.f2808b = cVar.mo52601c();
                gVar.f2809c = cVar.mo52601c();
                gVar.f2810d = cVar.mo52601c();
                gVar.f2811e = cVar.mo52601c();
                gVar.f2812f = cVar.mo52601c();
                this.f2770d[i2] = gVar;
            } else {
                C4738c cVar2 = new C4738c();
                cVar2.f2821g = cVar.mo52600b();
                cVar2.f2822h = cVar.mo52600b();
                cVar2.f2790a = cVar.mo52600b();
                cVar2.f2791b = cVar.mo52600b();
                cVar2.f2792c = cVar.mo52600b();
                cVar2.f2793d = cVar.mo52600b();
                cVar2.f2794e = cVar.mo52600b();
                cVar2.f2795f = cVar.mo52600b();
                this.f2770d[i2] = cVar2;
            }
        }
    }

    /* renamed from: g */
    private static boolean m3037g() {
        String property = System.getProperty("java.vm.version");
        return property != null && property.startsWith("2");
    }

    /* renamed from: a */
    public final AbstractC4746k mo52612a(String str) {
        AbstractC4746k[] kVarArr = this.f2775i;
        for (AbstractC4746k kVar : kVarArr) {
            if (str.equals(mo52613a(kVar.f2823g))) {
                return kVar;
            }
        }
        return null;
    }

    /* renamed from: a */
    public final String mo52613a(int i) {
        if (i == 0) {
            return "SHN_UNDEF";
        }
        int i2 = i;
        while (true) {
            byte[] bArr = this.f2776j;
            if (bArr[i2] == 0) {
                return new String(bArr, i, i2 - i);
            }
            i2++;
        }
    }

    /* access modifiers changed from: package-private */
    /* renamed from: a */
    public final boolean mo52614a() {
        return this.f2768b[0] == f2767a[0];
    }

    /* access modifiers changed from: package-private */
    /* renamed from: b */
    public final char mo52615b() {
        return this.f2768b[4];
    }

    /* access modifiers changed from: package-private */
    /* renamed from: c */
    public final char mo52616c() {
        return this.f2768b[5];
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f2773g.close();
    }

    /* renamed from: d */
    public final boolean mo52618d() {
        return mo52615b() == 2;
    }

    /* renamed from: e */
    public final boolean mo52619e() {
        return mo52616c() == 1;
    }
}
