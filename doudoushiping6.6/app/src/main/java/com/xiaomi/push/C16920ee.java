package com.xiaomi.push;

import android.text.TextUtils;
import com.xiaomi.mipush.sdk.C16737c;
import com.xiaomi.p442a.p443a.p444a.AbstractC16662c;
import com.xiaomi.push.C16876da;
import com.xiaomi.push.service.C17128ag;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;

/* renamed from: com.xiaomi.push.ee */
/* loaded from: classes5.dex */
public class C16920ee {

    /* renamed from: c */
    private static String f53141c = C16970ft.m20488a(5) + C16737c.f52603s;

    /* renamed from: d */
    private static long f53142d = 0;

    /* renamed from: g */
    private static final byte[] f53143g = new byte[0];

    /* renamed from: a */
    String f53144a;

    /* renamed from: b */
    int f53145b;

    /* renamed from: e */
    private C16876da.C16877a f53146e;

    /* renamed from: f */
    private short f53147f;

    /* renamed from: h */
    private byte[] f53148h;

    public C16920ee() {
        this.f53147f = (short) 2;
        this.f53148h = f53143g;
        this.f53144a = null;
        this.f53146e = new C16876da.C16877a();
        this.f53145b = 1;
    }

    C16920ee(C16876da.C16877a aVar, short s, byte[] bArr) {
        this.f53147f = (short) 2;
        this.f53148h = f53143g;
        this.f53144a = null;
        this.f53146e = aVar;
        this.f53147f = s;
        this.f53148h = bArr;
        this.f53145b = 2;
    }

    @Deprecated
    /* renamed from: a */
    public static C16920ee m20724a(AbstractC16959fj fjVar, String str) {
        int i;
        C16920ee eeVar = new C16920ee();
        try {
            i = Integer.parseInt(fjVar.m20526l());
        } catch (Exception e) {
            AbstractC16662c.m22023a("Blob parse chid err " + e.getMessage());
            i = 1;
        }
        eeVar.m20726a(i);
        eeVar.m20723a(fjVar.m20528k());
        eeVar.m20715c(fjVar.m20522n());
        eeVar.m20718b(fjVar.m20520o());
        eeVar.m20722a("XMLMSG", (String) null);
        try {
            eeVar.m20720a(fjVar.mo20429c().getBytes("utf8"), str);
            if (TextUtils.isEmpty(str)) {
                eeVar.m20721a((short) 3);
            } else {
                eeVar.m20721a((short) 2);
                eeVar.m20722a("SECMSG", (String) null);
            }
        } catch (UnsupportedEncodingException e2) {
            AbstractC16662c.m22023a("Blob setPayload err： " + e2.getMessage());
        }
        return eeVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static C16920ee m20717b(ByteBuffer byteBuffer) {
        try {
            ByteBuffer slice = byteBuffer.slice();
            short s = slice.getShort(0);
            short s2 = slice.getShort(2);
            int i = slice.getInt(4);
            C16876da.C16877a aVar = new C16876da.C16877a();
            aVar.m20845b(slice.array(), slice.arrayOffset() + 8, s2);
            byte[] bArr = new byte[i];
            slice.position(s2 + 8);
            slice.get(bArr, 0, i);
            return new C16920ee(aVar, s, bArr);
        } catch (Exception e) {
            AbstractC16662c.m22023a("read Blob err :" + e.getMessage());
            throw new IOException("Malformed Input");
        }
    }

    /* renamed from: g */
    public static synchronized String m20710g() {
        String sb;
        synchronized (C16920ee.class) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(f53141c);
            long j = f53142d;
            f53142d = 1 + j;
            sb2.append(Long.toString(j));
            sb = sb2.toString();
        }
        return sb;
    }

    /* renamed from: a */
    public String m20727a() {
        return this.f53146e.m21028i();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public ByteBuffer mo20681a(ByteBuffer byteBuffer) {
        if (byteBuffer == null) {
            byteBuffer = ByteBuffer.allocate(mo20680l());
        }
        byteBuffer.putShort(this.f53147f);
        byteBuffer.putShort((short) this.f53146e.mo20843k());
        byteBuffer.putInt(this.f53148h.length);
        int position = byteBuffer.position();
        this.f53146e.m20847a(byteBuffer.array(), byteBuffer.arrayOffset() + position, this.f53146e.mo20843k());
        byteBuffer.position(position + this.f53146e.mo20843k());
        byteBuffer.put(this.f53148h);
        return byteBuffer;
    }

    /* renamed from: a */
    public void m20726a(int i) {
        this.f53146e.m21047a(i);
    }

    /* renamed from: a */
    public void m20725a(long j, String str, String str2) {
        if (j != 0) {
            this.f53146e.m21046a(j);
        }
        if (!TextUtils.isEmpty(str)) {
            this.f53146e.m21044a(str);
        }
        if (!TextUtils.isEmpty(str2)) {
            this.f53146e.m21041b(str2);
        }
    }

    /* renamed from: a */
    public void m20723a(String str) {
        this.f53146e.m21033e(str);
    }

    /* renamed from: a */
    public void m20722a(String str, String str2) {
        if (!TextUtils.isEmpty(str)) {
            this.f53146e.m21038c(str);
            this.f53146e.m21024o();
            if (!TextUtils.isEmpty(str2)) {
                this.f53146e.m21035d(str2);
                return;
            }
            return;
        }
        throw new IllegalArgumentException("command should not be empty");
    }

    /* renamed from: a */
    public void m20721a(short s) {
        this.f53147f = s;
    }

    /* renamed from: a */
    public void m20720a(byte[] bArr, String str) {
        if (!TextUtils.isEmpty(str)) {
            this.f53146e.m21039c(1);
            this.f53148h = C17128ag.m19458a(C17128ag.m19462a(str, m20709h()), bArr);
            return;
        }
        this.f53146e.m21039c(0);
        this.f53148h = bArr;
    }

    /* renamed from: b */
    public String m20719b() {
        return this.f53146e.m21026m();
    }

    /* renamed from: b */
    public void m20718b(String str) {
        this.f53144a = str;
    }

    /* renamed from: c */
    public int m20716c() {
        return this.f53146e.m21048a();
    }

    /* renamed from: c */
    public void m20715c(String str) {
        if (!TextUtils.isEmpty(str)) {
            int indexOf = str.indexOf("@");
            try {
                long parseLong = Long.parseLong(str.substring(0, indexOf));
                int indexOf2 = str.indexOf("/", indexOf);
                String substring = str.substring(indexOf + 1, indexOf2);
                String substring2 = str.substring(indexOf2 + 1);
                this.f53146e.m21046a(parseLong);
                this.f53146e.m21044a(substring);
                this.f53146e.m21041b(substring2);
            } catch (Exception e) {
                AbstractC16662c.m22023a("Blob parse user err " + e.getMessage());
            }
        }
    }

    /* renamed from: d */
    public boolean m20714d() {
        return this.f53146e.m21016w();
    }

    /* renamed from: d */
    public byte[] m20713d(String str) {
        if (this.f53146e.m21019t() == 1) {
            return C16921ef.m20704a(this, C17128ag.m19458a(C17128ag.m19462a(str, m20709h()), this.f53148h));
        }
        if (this.f53146e.m21019t() == 0) {
            return C16921ef.m20704a(this, this.f53148h);
        }
        AbstractC16662c.m22023a("unknow cipher = " + this.f53146e.m21019t());
        return C16921ef.m20704a(this, this.f53148h);
    }

    /* renamed from: e */
    public int m20712e() {
        return this.f53146e.m21017v();
    }

    /* renamed from: f */
    public String m20711f() {
        return this.f53146e.m21015x();
    }

    /* renamed from: h */
    public String m20709h() {
        String p = this.f53146e.m21023p();
        if ("ID_NOT_AVAILABLE".equals(p)) {
            return null;
        }
        if (this.f53146e.m21022q()) {
            return p;
        }
        String g = m20710g();
        this.f53146e.m21033e(g);
        return g;
    }

    /* renamed from: i */
    public String m20708i() {
        return this.f53144a;
    }

    /* renamed from: j */
    public String m20707j() {
        if (!this.f53146e.m21037d()) {
            return null;
        }
        return Long.toString(this.f53146e.m21040c()) + "@" + this.f53146e.m21034e() + "/" + this.f53146e.m21030g();
    }

    /* renamed from: k */
    public byte[] m20706k() {
        return C16921ef.m20704a(this, this.f53148h);
    }

    /* renamed from: l */
    public int mo20680l() {
        return this.f53146e.mo20842l() + 8 + this.f53148h.length;
    }

    /* renamed from: m */
    public short m20705m() {
        return this.f53147f;
    }

    public String toString() {
        return "Blob [chid=" + m20716c() + "; Id=" + m20709h() + "; cmd=" + m20727a() + "; type=" + ((int) m20705m()) + "; from=" + m20707j() + " ]";
    }
}
