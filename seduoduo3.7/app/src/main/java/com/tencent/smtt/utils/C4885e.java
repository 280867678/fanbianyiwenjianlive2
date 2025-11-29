package com.tencent.smtt.utils;

import android.util.Log;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.UnknownFormatConversionException;

/* renamed from: com.tencent.smtt.utils.e */
/* loaded from: classes2.dex */
public class C4885e implements Closeable {

    /* renamed from: a */
    public static final char[] f33784a = {127, 'E', 'L', 'F', 0};

    /* renamed from: b */
    public final char[] f33785b = new char[16];

    /* renamed from: c */
    public boolean f33786c;

    /* renamed from: d */
    public AbstractC4895j[] f33787d;

    /* renamed from: e */
    public AbstractC4897l[] f33788e;

    /* renamed from: f */
    public byte[] f33789f;

    /* renamed from: g */
    public final C4877c f33790g;

    /* renamed from: h */
    public final AbstractC4886a f33791h;

    /* renamed from: i */
    public final AbstractC4896k[] f33792i;

    /* renamed from: j */
    public byte[] f33793j;

    /* renamed from: com.tencent.smtt.utils.e$a */
    /* loaded from: classes2.dex */
    public static abstract class AbstractC4886a {

        /* renamed from: a */
        public short f33794a;

        /* renamed from: b */
        public short f33795b;

        /* renamed from: c */
        public int f33796c;

        /* renamed from: d */
        public int f33797d;

        /* renamed from: e */
        public short f33798e;

        /* renamed from: f */
        public short f33799f;

        /* renamed from: g */
        public short f33800g;

        /* renamed from: h */
        public short f33801h;

        /* renamed from: i */
        public short f33802i;

        /* renamed from: j */
        public short f33803j;

        /* renamed from: a */
        public abstract long mo7548a();

        /* renamed from: b */
        public abstract long mo7547b();
    }

    /* renamed from: com.tencent.smtt.utils.e$b */
    /* loaded from: classes2.dex */
    static class C4887b extends AbstractC4886a {

        /* renamed from: k */
        public int f33804k;

        /* renamed from: l */
        public int f33805l;

        /* renamed from: m */
        public int f33806m;

        @Override // com.tencent.smtt.utils.C4885e.AbstractC4886a
        /* renamed from: a */
        public long mo7548a() {
            return this.f33806m;
        }

        @Override // com.tencent.smtt.utils.C4885e.AbstractC4886a
        /* renamed from: b */
        public long mo7547b() {
            return this.f33805l;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.tencent.smtt.utils.e$c */
    /* loaded from: classes2.dex */
    public static class C4888c extends AbstractC4895j {

        /* renamed from: a */
        public int f33807a;

        /* renamed from: b */
        public int f33808b;

        /* renamed from: c */
        public int f33809c;

        /* renamed from: d */
        public int f33810d;

        /* renamed from: e */
        public int f33811e;

        /* renamed from: f */
        public int f33812f;
    }

    /* renamed from: com.tencent.smtt.utils.e$d */
    /* loaded from: classes2.dex */
    static class C4889d extends AbstractC4896k {

        /* renamed from: a */
        public int f33813a;

        /* renamed from: b */
        public int f33814b;

        /* renamed from: c */
        public int f33815c;

        /* renamed from: d */
        public int f33816d;

        /* renamed from: e */
        public int f33817e;

        /* renamed from: f */
        public int f33818f;

        @Override // com.tencent.smtt.utils.C4885e.AbstractC4896k
        /* renamed from: a */
        public int mo7546a() {
            return this.f33816d;
        }

        @Override // com.tencent.smtt.utils.C4885e.AbstractC4896k
        /* renamed from: b */
        public long mo7545b() {
            return this.f33815c;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.tencent.smtt.utils.e$e */
    /* loaded from: classes2.dex */
    public static class C4890e extends AbstractC4897l {

        /* renamed from: a */
        public int f33819a;

        /* renamed from: b */
        public int f33820b;
    }

    /* renamed from: com.tencent.smtt.utils.e$f */
    /* loaded from: classes2.dex */
    static class C4891f extends AbstractC4886a {

        /* renamed from: k */
        public long f33821k;

        /* renamed from: l */
        public long f33822l;

        /* renamed from: m */
        public long f33823m;

        @Override // com.tencent.smtt.utils.C4885e.AbstractC4886a
        /* renamed from: a */
        public long mo7548a() {
            return this.f33823m;
        }

        @Override // com.tencent.smtt.utils.C4885e.AbstractC4886a
        /* renamed from: b */
        public long mo7547b() {
            return this.f33822l;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.tencent.smtt.utils.e$g */
    /* loaded from: classes2.dex */
    public static class C4892g extends AbstractC4895j {

        /* renamed from: a */
        public long f33824a;

        /* renamed from: b */
        public long f33825b;

        /* renamed from: c */
        public long f33826c;

        /* renamed from: d */
        public long f33827d;

        /* renamed from: e */
        public long f33828e;

        /* renamed from: f */
        public long f33829f;
    }

    /* renamed from: com.tencent.smtt.utils.e$h */
    /* loaded from: classes2.dex */
    static class C4893h extends AbstractC4896k {

        /* renamed from: a */
        public long f33830a;

        /* renamed from: b */
        public long f33831b;

        /* renamed from: c */
        public long f33832c;

        /* renamed from: d */
        public long f33833d;

        /* renamed from: e */
        public long f33834e;

        /* renamed from: f */
        public long f33835f;

        @Override // com.tencent.smtt.utils.C4885e.AbstractC4896k
        /* renamed from: a */
        public int mo7546a() {
            return (int) this.f33833d;
        }

        @Override // com.tencent.smtt.utils.C4885e.AbstractC4896k
        /* renamed from: b */
        public long mo7545b() {
            return this.f33832c;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.tencent.smtt.utils.e$i */
    /* loaded from: classes2.dex */
    public static class C4894i extends AbstractC4897l {

        /* renamed from: a */
        public long f33836a;

        /* renamed from: b */
        public long f33837b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.tencent.smtt.utils.e$j */
    /* loaded from: classes2.dex */
    public static abstract class AbstractC4895j {

        /* renamed from: g */
        public int f33838g;

        /* renamed from: h */
        public int f33839h;
    }

    /* renamed from: com.tencent.smtt.utils.e$k */
    /* loaded from: classes2.dex */
    public static abstract class AbstractC4896k {

        /* renamed from: g */
        public int f33840g;

        /* renamed from: h */
        public int f33841h;

        /* renamed from: i */
        public int f33842i;

        /* renamed from: j */
        public int f33843j;

        /* renamed from: a */
        public abstract int mo7546a();

        /* renamed from: b */
        public abstract long mo7545b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.tencent.smtt.utils.e$l */
    /* loaded from: classes2.dex */
    public static abstract class AbstractC4897l {

        /* renamed from: c */
        public int f33844c;

        /* renamed from: d */
        public char f33845d;

        /* renamed from: e */
        public char f33846e;

        /* renamed from: f */
        public short f33847f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C4885e(File file) throws IOException, UnknownFormatConversionException {
        C4887b bVar;
        C4877c cVar = new C4877c(file);
        this.f33790g = cVar;
        cVar.m7570a(this.f33785b);
        if (m7559a()) {
            cVar.m7572a(m7551e());
            boolean d = m7552d();
            if (d) {
                C4891f fVar = new C4891f();
                fVar.f33794a = cVar.m7574a();
                fVar.f33795b = cVar.m7574a();
                fVar.f33796c = cVar.m7569b();
                fVar.f33821k = cVar.m7568c();
                fVar.f33822l = cVar.m7568c();
                fVar.f33823m = cVar.m7568c();
                bVar = fVar;
            } else {
                C4887b bVar2 = new C4887b();
                bVar2.f33794a = cVar.m7574a();
                bVar2.f33795b = cVar.m7574a();
                bVar2.f33796c = cVar.m7569b();
                bVar2.f33804k = cVar.m7569b();
                bVar2.f33805l = cVar.m7569b();
                bVar2.f33806m = cVar.m7569b();
                bVar = bVar2;
            }
            this.f33791h = bVar;
            AbstractC4886a aVar = this.f33791h;
            aVar.f33797d = cVar.m7569b();
            aVar.f33798e = cVar.m7574a();
            aVar.f33799f = cVar.m7574a();
            aVar.f33800g = cVar.m7574a();
            aVar.f33801h = cVar.m7574a();
            aVar.f33802i = cVar.m7574a();
            aVar.f33803j = cVar.m7574a();
            this.f33792i = new AbstractC4896k[aVar.f33802i];
            for (int i = 0; i < aVar.f33802i; i++) {
                cVar.m7573a(aVar.mo7548a() + (aVar.f33801h * i));
                if (d) {
                    C4893h hVar = new C4893h();
                    hVar.f33840g = cVar.m7569b();
                    hVar.f33841h = cVar.m7569b();
                    hVar.f33830a = cVar.m7568c();
                    hVar.f33831b = cVar.m7568c();
                    hVar.f33832c = cVar.m7568c();
                    hVar.f33833d = cVar.m7568c();
                    hVar.f33842i = cVar.m7569b();
                    hVar.f33843j = cVar.m7569b();
                    hVar.f33834e = cVar.m7568c();
                    hVar.f33835f = cVar.m7568c();
                    this.f33792i[i] = hVar;
                } else {
                    C4889d dVar = new C4889d();
                    dVar.f33840g = cVar.m7569b();
                    dVar.f33841h = cVar.m7569b();
                    dVar.f33813a = cVar.m7569b();
                    dVar.f33814b = cVar.m7569b();
                    dVar.f33815c = cVar.m7569b();
                    dVar.f33816d = cVar.m7569b();
                    dVar.f33842i = cVar.m7569b();
                    dVar.f33843j = cVar.m7569b();
                    dVar.f33817e = cVar.m7569b();
                    dVar.f33818f = cVar.m7569b();
                    this.f33792i[i] = dVar;
                }
            }
            short s = aVar.f33803j;
            if (s > -1) {
                AbstractC4896k[] kVarArr = this.f33792i;
                if (s < kVarArr.length) {
                    AbstractC4896k kVar = kVarArr[s];
                    if (kVar.f33841h == 3) {
                        this.f33793j = new byte[kVar.mo7546a()];
                        cVar.m7573a(kVar.mo7545b());
                        cVar.m7571a(this.f33793j);
                        if (this.f33786c) {
                            m7550f();
                            return;
                        }
                        return;
                    }
                    throw new UnknownFormatConversionException("Wrong string section e_shstrndx=" + ((int) aVar.f33803j));
                }
            }
            throw new UnknownFormatConversionException("Invalid e_shstrndx=" + ((int) aVar.f33803j));
        }
        throw new UnknownFormatConversionException("Invalid elf magic: " + file);
    }

    /* renamed from: a */
    public static boolean m7557a(File file) {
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
    public static boolean m7554b(File file) {
        Object th;
        String str;
        StringBuilder sb;
        if (!m7549g() || !m7557a(file)) {
            return true;
        }
        try {
            new C4885e(file);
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
    private void m7550f() throws IOException {
        AbstractC4886a aVar = this.f33791h;
        C4877c cVar = this.f33790g;
        boolean d = m7552d();
        AbstractC4896k a = m7556a(".dynsym");
        if (a != null) {
            cVar.m7573a(a.mo7545b());
            int a2 = a.mo7546a() / (d ? 24 : 16);
            this.f33788e = new AbstractC4897l[a2];
            char[] cArr = new char[1];
            for (int i = 0; i < a2; i++) {
                if (d) {
                    C4894i iVar = new C4894i();
                    iVar.f33844c = cVar.m7569b();
                    cVar.m7570a(cArr);
                    iVar.f33845d = cArr[0];
                    cVar.m7570a(cArr);
                    iVar.f33846e = cArr[0];
                    iVar.f33836a = cVar.m7568c();
                    iVar.f33837b = cVar.m7568c();
                    iVar.f33847f = cVar.m7574a();
                    this.f33788e[i] = iVar;
                } else {
                    C4890e eVar = new C4890e();
                    eVar.f33844c = cVar.m7569b();
                    eVar.f33819a = cVar.m7569b();
                    eVar.f33820b = cVar.m7569b();
                    cVar.m7570a(cArr);
                    eVar.f33845d = cArr[0];
                    cVar.m7570a(cArr);
                    eVar.f33846e = cArr[0];
                    eVar.f33847f = cVar.m7574a();
                    this.f33788e[i] = eVar;
                }
            }
            AbstractC4896k kVar = this.f33792i[a.f33842i];
            cVar.m7573a(kVar.mo7545b());
            this.f33789f = new byte[kVar.mo7546a()];
            cVar.m7571a(this.f33789f);
        }
        this.f33787d = new AbstractC4895j[aVar.f33800g];
        for (int i2 = 0; i2 < aVar.f33800g; i2++) {
            cVar.m7573a(aVar.mo7547b() + (aVar.f33799f * i2));
            if (d) {
                C4892g gVar = new C4892g();
                gVar.f33838g = cVar.m7569b();
                gVar.f33839h = cVar.m7569b();
                gVar.f33824a = cVar.m7568c();
                gVar.f33825b = cVar.m7568c();
                gVar.f33826c = cVar.m7568c();
                gVar.f33827d = cVar.m7568c();
                gVar.f33828e = cVar.m7568c();
                gVar.f33829f = cVar.m7568c();
                this.f33787d[i2] = gVar;
            } else {
                C4888c cVar2 = new C4888c();
                cVar2.f33838g = cVar.m7569b();
                cVar2.f33839h = cVar.m7569b();
                cVar2.f33807a = cVar.m7569b();
                cVar2.f33808b = cVar.m7569b();
                cVar2.f33809c = cVar.m7569b();
                cVar2.f33810d = cVar.m7569b();
                cVar2.f33811e = cVar.m7569b();
                cVar2.f33812f = cVar.m7569b();
                this.f33787d[i2] = cVar2;
            }
        }
    }

    /* renamed from: g */
    public static boolean m7549g() {
        String property = System.getProperty("java.vm.version");
        return property != null && property.startsWith("2");
    }

    /* renamed from: a */
    public final AbstractC4896k m7556a(String str) {
        AbstractC4896k[] kVarArr;
        for (AbstractC4896k kVar : this.f33792i) {
            if (str.equals(m7558a(kVar.f33840g))) {
                return kVar;
            }
        }
        return null;
    }

    /* renamed from: a */
    public final String m7558a(int i) {
        if (i == 0) {
            return "SHN_UNDEF";
        }
        int i2 = i;
        while (true) {
            byte[] bArr = this.f33793j;
            if (bArr[i2] == 0) {
                return new String(bArr, i, i2 - i);
            }
            i2++;
        }
    }

    /* renamed from: a */
    public final boolean m7559a() {
        return this.f33785b[0] == f33784a[0];
    }

    /* renamed from: b */
    public final char m7555b() {
        return this.f33785b[4];
    }

    /* renamed from: c */
    public final char m7553c() {
        return this.f33785b[5];
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f33790g.close();
    }

    /* renamed from: d */
    public final boolean m7552d() {
        return m7555b() == 2;
    }

    /* renamed from: e */
    public final boolean m7551e() {
        return m7553c() == 1;
    }
}
