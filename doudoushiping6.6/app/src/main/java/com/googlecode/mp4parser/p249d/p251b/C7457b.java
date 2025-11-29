package com.googlecode.mp4parser.p249d.p251b;

import com.googlecode.mp4parser.p249d.C7443a;
import com.googlecode.mp4parser.p249d.C7458c;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: com.googlecode.mp4parser.d.b.b */
/* loaded from: classes4.dex */
public class C7457b extends C7456a {
    public C7457b(InputStream inputStream) throws IOException {
        super(inputStream);
    }

    /* renamed from: a */
    public long m45178a(int i, String str) throws IOException {
        long a = m45189a(i);
        m45175a(str, String.valueOf(a));
        return a;
    }

    /* renamed from: m */
    private int m45164m() throws IOException {
        int i = 0;
        while (m45188b() == 0) {
            i++;
        }
        if (i <= 0) {
            return 0;
        }
        return (int) (((1 << i) - 1) + m45189a(i));
    }

    /* renamed from: a */
    public int m45176a(String str) throws IOException {
        int m = m45164m();
        m45175a(str, String.valueOf(m));
        return m;
    }

    /* renamed from: b */
    public int m45173b(String str) throws IOException {
        int m = m45164m();
        int i = m & 1;
        int i2 = ((m >> 1) + i) * ((i << 1) - 1);
        m45175a(str, String.valueOf(i2));
        return i2;
    }

    /* renamed from: c */
    public boolean m45171c(String str) throws IOException {
        boolean z = m45188b() != 0;
        m45175a(str, z ? "1" : "0");
        return z;
    }

    /* renamed from: b */
    public int m45174b(int i, String str) throws IOException {
        return (int) m45178a(i, str);
    }

    /* renamed from: c */
    public byte[] m45172c(int i) throws IOException {
        byte[] bArr = new byte[i];
        for (int i2 = 0; i2 < i; i2++) {
            bArr[i2] = (byte) m45186c();
        }
        return bArr;
    }

    /* renamed from: j */
    public boolean m45167j() {
        throw new UnsupportedOperationException("Stan");
    }

    /* renamed from: d */
    public int m45170d(int i) throws IOException {
        return i > 1 ? m45164m() : (m45188b() ^ (-1)) & 1;
    }

    /* renamed from: k */
    public int m45166k() {
        throw new UnsupportedOperationException("Stan");
    }

    /* renamed from: d */
    public int m45169d(String str) throws IOException {
        return m45176a(str);
    }

    /* renamed from: a */
    public Object m45177a(C7443a aVar, String str) throws IOException {
        Object a;
        do {
            aVar = aVar.m45213a(m45188b());
            if (aVar != null) {
                a = aVar.m45214a();
            } else {
                throw new RuntimeException("Illegal code");
            }
        } while (a == null);
        m45175a(str, a.toString());
        return a;
    }

    /* renamed from: e */
    public int m45168e(String str) throws IOException {
        int i = 0;
        while (m45188b() == 0) {
            i++;
        }
        m45175a(str, String.valueOf(i));
        return i;
    }

    /* renamed from: l */
    public void m45165l() throws IOException {
        m45188b();
        m45183f();
    }

    /* renamed from: a */
    private void m45175a(String str, String str2) {
        StringBuilder sb = new StringBuilder();
        String valueOf = String.valueOf(f24918b - this.f24920c.m45191b());
        int length = 8 - valueOf.length();
        sb.append("@" + valueOf);
        for (int i = 0; i < length; i++) {
            sb.append(' ');
        }
        sb.append(str);
        int length2 = (100 - sb.length()) - this.f24920c.m45191b();
        for (int i2 = 0; i2 < length2; i2++) {
            sb.append(' ');
        }
        sb.append(this.f24920c);
        sb.append(" (" + str2 + ")");
        this.f24920c.m45194a();
        C7458c.m45157b(sb.toString());
    }
}
