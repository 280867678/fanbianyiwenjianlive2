package com.xiaomi.push;

import android.text.TextUtils;
import com.xiaomi.p446a.p447a.p448a.AbstractC6188c;
import com.xiaomi.push.C6422du;
import com.xiaomi.push.service.C6689be;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;

/* renamed from: com.xiaomi.push.fa */
/* loaded from: classes2.dex */
public class C6469fa {

    /* renamed from: a */
    int f24574a;

    /* renamed from: a */
    private C6422du.C6423a f24575a;

    /* renamed from: a */
    String f24576a;

    /* renamed from: a */
    private short f24577a;

    /* renamed from: b */
    private byte[] f24578b;

    /* renamed from: b */
    private static String f24573b = C6520gn.m1728a(5) + "-";

    /* renamed from: a */
    private static long f24571a = 0;

    /* renamed from: a */
    private static final byte[] f24572a = new byte[0];

    public C6469fa() {
        this.f24577a = (short) 2;
        this.f24578b = f24572a;
        this.f24576a = null;
        this.f24575a = new C6422du.C6423a();
        this.f24574a = 1;
    }

    C6469fa(C6422du.C6423a aVar, short s, byte[] bArr) {
        this.f24577a = (short) 2;
        this.f24578b = f24572a;
        this.f24576a = null;
        this.f24575a = aVar;
        this.f24577a = s;
        this.f24578b = bArr;
        this.f24574a = 2;
    }

    @Deprecated
    /* renamed from: a */
    public static C6469fa m1932a(AbstractC6506gc gcVar, String str) {
        int i;
        C6469fa faVar = new C6469fa();
        try {
            i = Integer.parseInt(gcVar.m1767k());
        } catch (Exception e) {
            AbstractC6188c.m3173a("Blob parse chid err " + e.getMessage());
            i = 1;
        }
        faVar.m1934a(i);
        faVar.m1931a(gcVar.m1768j());
        faVar.m1921c(gcVar.m1763m());
        faVar.m1923b(gcVar.m1761n());
        faVar.m1929a("XMLMSG", (String) null);
        try {
            faVar.m1926a(gcVar.m1775a().getBytes("utf8"), str);
            if (TextUtils.isEmpty(str)) {
                faVar.m1927a((short) 3);
            } else {
                faVar.m1927a((short) 2);
                faVar.m1929a("SECMSG", (String) null);
            }
        } catch (UnsupportedEncodingException e2) {
            AbstractC6188c.m3173a("Blob setPayload err： " + e2.getMessage());
        }
        return faVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static C6469fa m1928a(ByteBuffer byteBuffer) {
        try {
            ByteBuffer slice = byteBuffer.slice();
            short s = slice.getShort(0);
            short s2 = slice.getShort(2);
            int i = slice.getInt(4);
            C6422du.C6423a aVar = new C6422du.C6423a();
            aVar.m2082a(slice.array(), slice.arrayOffset() + 8, (int) s2);
            byte[] bArr = new byte[i];
            slice.position(s2 + 8);
            slice.get(bArr, 0, i);
            return new C6469fa(aVar, s, bArr);
        } catch (Exception e) {
            AbstractC6188c.m3173a("read Blob err :" + e.getMessage());
            throw new IOException("Malformed Input");
        }
    }

    /* renamed from: d */
    public static synchronized String m1920d() {
        String sb;
        synchronized (C6469fa.class) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(f24573b);
            long j = f24571a;
            f24571a = 1 + j;
            sb2.append(Long.toString(j));
            sb = sb2.toString();
        }
        return sb;
    }

    /* renamed from: a */
    public int m1939a() {
        return this.f24575a.m2226c();
    }

    /* renamed from: a */
    public String m1938a() {
        return this.f24575a.m2225c();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public ByteBuffer mo1893a(ByteBuffer byteBuffer) {
        if (byteBuffer == null) {
            byteBuffer = ByteBuffer.allocate(mo1892c());
        }
        byteBuffer.putShort(this.f24577a);
        byteBuffer.putShort((short) this.f24575a.mo26326a());
        byteBuffer.putInt(this.f24578b.length);
        int position = byteBuffer.position();
        this.f24575a.m2082a(byteBuffer.array(), byteBuffer.arrayOffset() + position, this.f24575a.mo26326a());
        byteBuffer.position(position + this.f24575a.mo26326a());
        byteBuffer.put(this.f24578b);
        return byteBuffer;
    }

    /* renamed from: a */
    public short m1937a() {
        return this.f24577a;
    }

    /* renamed from: a */
    public void m1934a(int i) {
        this.f24575a.m2231a(i);
    }

    /* renamed from: a */
    public void m1933a(long j, String str, String str2) {
        if (j != 0) {
            this.f24575a.m2230a(j);
        }
        if (!TextUtils.isEmpty(str)) {
            this.f24575a.m2229a(str);
        }
        if (!TextUtils.isEmpty(str2)) {
            this.f24575a.m2227b(str2);
        }
    }

    /* renamed from: a */
    public void m1931a(String str) {
        this.f24575a.m2213e(str);
    }

    /* renamed from: a */
    public void m1929a(String str, String str2) {
        if (!TextUtils.isEmpty(str)) {
            this.f24575a.m2222c(str);
            this.f24575a.mo26326a();
            if (!TextUtils.isEmpty(str2)) {
                this.f24575a.m2217d(str2);
                return;
            }
            return;
        }
        throw new IllegalArgumentException("command should not be empty");
    }

    /* renamed from: a */
    public void m1927a(short s) {
        this.f24577a = s;
    }

    /* renamed from: a */
    public void m1926a(byte[] bArr, String str) {
        if (!TextUtils.isEmpty(str)) {
            this.f24575a.m2223c(1);
            bArr = C6689be.m603a(C6689be.m607a(str, m1919e()), bArr);
        } else {
            this.f24575a.m2223c(0);
        }
        this.f24578b = bArr;
    }

    /* renamed from: a */
    public boolean m1936a() {
        return this.f24575a.m2205j();
    }

    /* renamed from: a */
    public byte[] m1935a() {
        return C6470fb.m1916a(this, this.f24578b);
    }

    /* renamed from: a */
    public byte[] m1930a(String str) {
        byte[] bArr;
        if (this.f24575a.m2216e() == 1) {
            bArr = C6689be.m603a(C6689be.m607a(str, m1919e()), this.f24578b);
        } else {
            if (this.f24575a.m2216e() != 0) {
                AbstractC6188c.m3173a("unknow cipher = " + this.f24575a.m2216e());
            }
            bArr = this.f24578b;
        }
        return C6470fb.m1916a(this, bArr);
    }

    /* renamed from: b */
    public int m1925b() {
        return this.f24575a.m2212f();
    }

    /* renamed from: b */
    public String m1924b() {
        return this.f24575a.m2220d();
    }

    /* renamed from: b */
    public void m1923b(String str) {
        this.f24576a = str;
    }

    /* renamed from: c */
    public int mo1892c() {
        return this.f24575a.mo26328b() + 8 + this.f24578b.length;
    }

    /* renamed from: c */
    public String m1922c() {
        return this.f24575a.m2211f();
    }

    /* renamed from: c */
    public void m1921c(String str) {
        if (!TextUtils.isEmpty(str)) {
            int indexOf = str.indexOf("@");
            try {
                long parseLong = Long.parseLong(str.substring(0, indexOf));
                int indexOf2 = str.indexOf("/", indexOf);
                String substring = str.substring(indexOf + 1, indexOf2);
                String substring2 = str.substring(indexOf2 + 1);
                this.f24575a.m2230a(parseLong);
                this.f24575a.m2229a(substring);
                this.f24575a.m2227b(substring2);
            } catch (Exception e) {
                AbstractC6188c.m3173a("Blob parse user err " + e.getMessage());
            }
        }
    }

    /* renamed from: e */
    public String m1919e() {
        String e = this.f24575a.m2215e();
        if ("ID_NOT_AVAILABLE".equals(e)) {
            return null;
        }
        if (this.f24575a.m2208g()) {
            return e;
        }
        String d = m1920d();
        this.f24575a.m2213e(d);
        return d;
    }

    /* renamed from: f */
    public String m1918f() {
        return this.f24576a;
    }

    /* renamed from: g */
    public String m1917g() {
        if (!this.f24575a.mo26328b()) {
            return null;
        }
        return Long.toString(this.f24575a.mo26326a()) + "@" + this.f24575a.mo26326a() + "/" + this.f24575a.mo26328b();
    }

    public String toString() {
        return "Blob [chid=" + m1939a() + "; Id=" + m1919e() + "; cmd=" + m1938a() + "; type=" + ((int) m1937a()) + "; from=" + m1917g() + " ]";
    }
}
