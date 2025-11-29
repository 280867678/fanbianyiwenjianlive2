package p513l;

import cc.binmt.signature.Hook;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

/* renamed from: l.۠ۙ۠  reason: contains not printable characters */
/* loaded from: mthook/hook.dex */
public class C23058 implements Closeable {

    /* renamed from: ۘ۠ۥ  reason: not valid java name and contains not printable characters */
    public static final int f69832 = 0;

    /* renamed from: ۛۖۨ  reason: not valid java name and contains not printable characters */
    public static final int f69833 = 8;

    /* renamed from: ۧۘۧ  reason: not valid java name and contains not printable characters */
    public static final int f69834 = -1;

    /* renamed from: ۙۖۛ  reason: not valid java name and contains not printable characters */
    private boolean f69836;

    /* renamed from: ۥ۫ۢ  reason: contains not printable characters */
    private C23071 f69840;

    /* renamed from: ۦۢۗ  reason: contains not printable characters */
    private final AbstractC23063 f69841;

    /* renamed from: ۧۜۚ  reason: not valid java name and contains not printable characters */
    private C23064 f69842;

    /* renamed from: ۧ۟ۡ  reason: not valid java name and contains not printable characters */
    private String f69844;

    /* renamed from: ۧ۟ۤ  reason: not valid java name and contains not printable characters */
    private C23070 f69845;

    /* renamed from: ۠ۖۚ  reason: not valid java name and contains not printable characters */
    private final ArrayList<C23064> f69837 = new ArrayList<>();

    /* renamed from: ۤۚۥ  reason: not valid java name and contains not printable characters */
    private int f69839 = 8;

    /* renamed from: ۧ۟۠  reason: not valid java name and contains not printable characters */
    private int f69843 = -1;

    /* renamed from: ۗۡۢ  reason: not valid java name and contains not printable characters */
    private Charset f69835 = C23052.f69816;

    /* renamed from: ۢۖ۫  reason: not valid java name and contains not printable characters */
    private final byte[] f69838 = new byte[4096];

    public C23058(File file) {
        if (file.exists()) {
            file.delete();
        }
        short[] sArr = C23054.m73612(2);
        // fill-array-data instruction
        sArr[0] = 76;
        sArr[1] = -121;
        this.f69841 = C23059.m73658(file, C23054.m73615(sArr));
        this.f69836 = true;
    }

    /* renamed from: ۖۡ۫  reason: not valid java name and contains not printable characters */
    private void m73621(long j, long j2) {
        String str = this.f69844;
        byte[] bytes = str == null ? new byte[0] : str.getBytes(this.f69835);
        m73633(AbstractC23060.f69851);
        m73632(0);
        m73632(0);
        m73632(this.f69837.size());
        m73632(this.f69837.size());
        m73633((int) j);
        m73633((int) j2);
        m73632(bytes.length);
        m73628(bytes);
    }

    /* renamed from: ۗۨۘ  reason: not valid java name and contains not printable characters */
    private static boolean m73622(long j, int i) {
        return j % ((long) i) == 0;
    }

    /* renamed from: ۙ۟ۚ  reason: not valid java name and contains not printable characters */
    private long m73623() {
        return this.f69841.mo73724();
    }

    /* renamed from: ۛ۬ۘ  reason: not valid java name and contains not printable characters */
    private void m73624(C23064 r6) {
        OutputStream outputStream;
        if (this.f69842 != null) {
            m73641();
        }
        r6.f69884 = m73623();
        this.f69837.add(r6);
        int i = 2048;
        if (!r6.f69897) {
            this.f69842 = r6;
            int i2 = this.f69839;
            this.f69840 = new C23071(this.f69841);
            C23071 r3 = this.f69840;
            if (!r6.f69893) {
                i = 0;
            }
            int i3 = this.f69839;
            if (i3 == 0) {
                outputStream = r3;
            } else if (i3 == 8) {
                outputStream = new C23066(r3, this.f69843);
            } else {
                StringBuilder sb = new StringBuilder();
                short[] sArr = C23054.m73612(31);
                // fill-array-data instruction
                sArr[0] = 105;
                sArr[1] = 119;
                sArr[2] = -86;
                sArr[3] = 49;
                sArr[4] = 68;
                sArr[5] = 76;
                sArr[6] = 118;
                sArr[7] = -85;
                sArr[8] = 48;
                sArr[9] = 81;
                sArr[10] = 88;
                sArr[11] = 57;
                sArr[12] = -70;
                sArr[13] = 43;
                sArr[14] = 89;
                sArr[15] = 76;
                sArr[16] = 107;
                sArr[17] = -68;
                sArr[18] = 55;
                sArr[19] = 71;
                sArr[20] = 85;
                sArr[21] = 118;
                sArr[22] = -73;
                sArr[23] = 100;
                sArr[24] = 89;
                sArr[25] = 89;
                sArr[26] = 109;
                sArr[27] = -79;
                sArr[28] = 43;
                sArr[29] = 80;
                sArr[30] = 28;
                sb.append(Hook.m72595(sArr));
                sb.append(i2);
                throw new IOException(sb.toString());
            }
            this.f69845 = new C23070(outputStream);
            r6.f69890 = i;
            r6.f69896 = i2;
        } else {
            r6.f69896 = 0;
            if (r6.f69893) {
                r6.f69890 = 2048;
            }
        }
        m73631(r6);
        r6.f69886 = m73623();
    }

    /* renamed from: ۠۬ۘ  reason: not valid java name and contains not printable characters */
    private static boolean m73625(byte[] bArr) {
        for (byte b : bArr) {
            if (b != 0) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: ۢ۟ۥ  reason: not valid java name and contains not printable characters */
    private void m73626(C23064 r3) {
        m73633(AbstractC23060.f69857);
        m73632(r3.f69885);
        m73632(r3.f69894);
        m73632(r3.f69890);
        m73632(r3.f69896);
        m73633(r3.f69888);
        m73633(r3.f69881);
        m73633(r3.f69883);
        m73633(r3.f69895);
        m73632(r3.f69882.length);
        m73632(r3.f69889.length);
        m73632(r3.f69892.length);
        m73632(r3.f69887);
        m73632(r3.f69898);
        m73633(r3.f69891);
        m73633((int) r3.f69884);
        m73628(r3.f69882);
        m73628(r3.f69889);
        m73628(r3.f69892);
    }

    /* renamed from: ۤۗ۬  reason: not valid java name and contains not printable characters */
    private static int m73627(long j, int i) {
        long j2 = i;
        return ((int) (j2 - (j % j2))) % i;
    }

    /* renamed from: ۤۨۘ  reason: not valid java name and contains not printable characters */
    private void m73628(byte[] bArr) {
        if (bArr.length > 0) {
            this.f69841.mo73721(bArr);
        }
    }

    /* renamed from: ۥۨۛ  reason: contains not printable characters */
    private void m73629(long j) {
        this.f69841.mo73728(j);
    }

    /* renamed from: ۧۗۜ  reason: not valid java name and contains not printable characters */
    private void m73630(C23064 r4, long j) {
        String str = new String(r4.f69882, C23052.f69816);
        short[] sArr = C23054.m73612(3);
        // fill-array-data instruction
        sArr[0] = 106;
        sArr[1] = 71;
        sArr[2] = 83;
        int i = str.endsWith(Hook.m72595(sArr)) ? 4096 : 4;
        if (!m73622(r4.f69889.length + j, i)) {
            if (m73625(r4.f69889)) {
                r4.f69889 = new byte[m73627(j, i)];
            } else {
                r4.f69889 = Arrays.copyOf(r4.f69889, r4.f69889.length + m73627(j + r4.f69889.length, i));
            }
        }
    }

    /* renamed from: ۨۨۢ  reason: not valid java name and contains not printable characters */
    private void m73631(C23064 r5) {
        m73633(AbstractC23060.f69861);
        m73632(r5.f69894);
        m73632(r5.f69890);
        m73632(r5.f69896);
        m73633(r5.f69888);
        m73633(r5.f69881);
        m73633(r5.f69883);
        m73633(r5.f69895);
        m73632(r5.f69882.length);
        if (this.f69836 && r5.f69896 == 0) {
            m73630(r5, m73623() + 2 + r5.f69882.length);
        }
        m73632(r5.f69889.length);
        m73628(r5.f69882);
        m73628(r5.f69889);
    }

    /* renamed from: ۬۠۬  reason: not valid java name and contains not printable characters */
    private void m73632(int i) {
        this.f69841.mo73722(i & 255);
        this.f69841.mo73722((i >>> 8) & 255);
    }

    /* renamed from: ۬ۧۘ  reason: not valid java name and contains not printable characters */
    private void m73633(int i) {
        this.f69841.mo73722(i & 255);
        this.f69841.mo73722((i >>> 8) & 255);
        this.f69841.mo73722((i >>> 16) & 255);
        this.f69841.mo73722((i >>> 24) & 255);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (!this.f69841.mo73723()) {
            if (this.f69842 != null) {
                m73641();
            }
            long j = m73623();
            Iterator<C23064> it2 = this.f69837.iterator();
            while (it2.hasNext()) {
                m73626(it2.next());
            }
            m73621(m73623() - j, j);
            this.f69841.close();
        }
    }

    /* renamed from: ۖۢۤ  reason: not valid java name and contains not printable characters */
    public void m73634(byte[] bArr) {
        this.f69845.write(bArr);
    }

    /* renamed from: ۗ۬ۡ  reason: not valid java name and contains not printable characters */
    public void m73635(byte[] bArr, int i, int i2) {
        this.f69845.write(bArr, i, i2);
    }

    /* renamed from: ۙۗۥ  reason: not valid java name and contains not printable characters */
    public int m73636() {
        return this.f69839;
    }

    /* renamed from: ۙ۠ۧ  reason: not valid java name and contains not printable characters */
    public String m73637() {
        return this.f69844;
    }

    /* renamed from: ۚۗۢ  reason: not valid java name and contains not printable characters */
    public void m73638(int i) {
        this.f69839 = i;
    }

    /* renamed from: ۜۡۧ  reason: not valid java name and contains not printable characters */
    public int m73639() {
        return this.f69843;
    }

    /* renamed from: ۠ۖۛ  reason: not valid java name and contains not printable characters */
    public void m73640(InputStream inputStream) {
        byte[] bArr = new byte[4096];
        while (true) {
            int read = inputStream.read(bArr);
            if (read > 0) {
                m73635(bArr, 0, read);
            } else {
                return;
            }
        }
    }

    /* renamed from: ۠ۡۘ  reason: not valid java name and contains not printable characters */
    public void m73641() {
        if (this.f69842 != null) {
            this.f69845.close();
            this.f69842.f69881 = this.f69845.m73769();
            this.f69842.f69883 = this.f69840.m73771();
            this.f69842.f69895 = this.f69845.m73770();
            long j = m73623();
            m73629(this.f69842.f69884 + 4 + 2 + 2 + 2 + 4);
            m73633(this.f69842.f69881);
            m73633(this.f69842.f69883);
            m73633(this.f69842.f69895);
            this.f69841.mo73728(j);
            this.f69845 = null;
            this.f69840 = null;
            this.f69842 = null;
        }
    }

    /* renamed from: ۡۘۧ  reason: not valid java name and contains not printable characters */
    public void m73642(C23061 r4) {
        if (this.f69842 != null) {
            m73641();
        }
        C23064 r0 = new C23064(r4, this.f69835);
        if (r4.m73694()) {
            r0.f69890 |= 1;
        }
        if (r0.f69893) {
            r0.f69890 |= 2048;
        }
        r0.f69896 = r4.m73690();
        r0.f69881 = r4.m73699();
        r0.f69883 = (int) r4.m73700();
        r0.f69895 = (int) r4.m73677();
        r0.f69884 = m73623();
        this.f69837.add(r0);
        m73631(r0);
    }

    /* renamed from: ۡۥ۫  reason: not valid java name and contains not printable characters */
    public void m73643(int i) {
        this.f69843 = i;
    }

    /* renamed from: ۤۗ۬  reason: not valid java name and contains not printable characters */
    public void m73644(byte[] bArr, int i, int i2) {
        this.f69841.mo73725(bArr, i, i2);
    }

    /* renamed from: ۤۢۙ  reason: not valid java name and contains not printable characters */
    public void m73645(String str) {
        this.f69844 = str;
    }

    /* renamed from: ۥۗۙ  reason: contains not printable characters */
    public void m73646(Charset charset) {
        this.f69835 = charset;
    }

    /* renamed from: ۦۡ۫  reason: contains not printable characters */
    public void m73647(C23061 r3, C23072 r4) {
        m73642(r3);
        InputStream inputStream = r4.m73784(r3);
        byte[] bArr = this.f69838;
        while (true) {
            int read = inputStream.read(bArr);
            if (read != -1) {
                m73644(bArr, 0, read);
            } else {
                return;
            }
        }
    }

    /* renamed from: ۦۢۗ  reason: contains not printable characters */
    public void m73648(String str) {
        this.f69835 = Charset.forName(str);
    }

    /* renamed from: ۦۥۚ  reason: contains not printable characters */
    public void m73649(String str) {
        m73624(new C23064(str, this.f69835));
    }

    /* renamed from: ۧۜ۫  reason: not valid java name and contains not printable characters */
    public void m73650(int i) {
        this.f69845.write(i);
    }
}
