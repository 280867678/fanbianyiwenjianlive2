package d.l.c;

import android.text.TextUtils;
import com.github.mjdev.libaums.e.e;
import com.xiaomi.push.service.v;
import d.l.a.a.a.c;
import d.l.c.j3;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public class l4 {

    /* renamed from: e  reason: collision with root package name */
    private static String f10563e = v5.a(5) + "-";

    /* renamed from: f  reason: collision with root package name */
    private static long f10564f = 0;

    /* renamed from: g  reason: collision with root package name */
    private static final byte[] f10565g = new byte[0];

    /* renamed from: a  reason: collision with root package name */
    private j3.a f10566a;

    /* renamed from: b  reason: collision with root package name */
    private short f10567b;

    /* renamed from: c  reason: collision with root package name */
    private byte[] f10568c;

    /* renamed from: d  reason: collision with root package name */
    String f10569d;

    public l4() {
        this.f10567b = (short) 2;
        this.f10568c = f10565g;
        this.f10569d = null;
        this.f10566a = new j3.a();
    }

    l4(j3.a aVar, short s, byte[] bArr) {
        this.f10567b = (short) 2;
        this.f10568c = f10565g;
        this.f10569d = null;
        this.f10566a = aVar;
        this.f10567b = s;
        this.f10568c = bArr;
    }

    @Deprecated
    public static l4 a(k5 k5Var, String str) {
        int i2;
        l4 l4Var = new l4();
        try {
            i2 = Integer.parseInt(k5Var.d());
        } catch (Exception e2) {
            c.m5604a("Blob parse chid err " + e2.getMessage());
            i2 = 1;
        }
        l4Var.a(i2);
        l4Var.a(k5Var.c());
        l4Var.c(k5Var.f());
        l4Var.b(k5Var.g());
        l4Var.a("XMLMSG", (String) null);
        try {
            l4Var.a(k5Var.m5812a().getBytes("utf8"), str);
            if (TextUtils.isEmpty(str)) {
                l4Var.a((short) 3);
            } else {
                l4Var.a((short) 2);
                l4Var.a("SECMSG", (String) null);
            }
        } catch (UnsupportedEncodingException e3) {
            c.m5604a("Blob setPayload err： " + e3.getMessage());
        }
        return l4Var;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static l4 a(ByteBuffer byteBuffer) {
        try {
            ByteBuffer slice = byteBuffer.slice();
            short s = slice.getShort(0);
            short s2 = slice.getShort(2);
            int i2 = slice.getInt(4);
            j3.a aVar = new j3.a();
            aVar.a(slice.array(), slice.arrayOffset() + 8, (int) s2);
            byte[] bArr = new byte[i2];
            slice.position(s2 + 8);
            slice.get(bArr, 0, i2);
            return new l4(aVar, s, bArr);
        } catch (Exception e2) {
            c.m5604a("read Blob err :" + e2.getMessage());
            throw new IOException("Malformed Input");
        }
    }

    public static synchronized String g() {
        String sb;
        synchronized (l4.class) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(f10563e);
            long j2 = f10564f;
            f10564f = 1 + j2;
            sb2.append(Long.toString(j2));
            sb = sb2.toString();
        }
        return sb;
    }

    public int a() {
        return this.f10566a.c();
    }

    /* renamed from: a  reason: collision with other method in class */
    public String m5819a() {
        return this.f10566a.m5753c();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a  reason: collision with other method in class */
    public ByteBuffer mo5820a(ByteBuffer byteBuffer) {
        if (byteBuffer == null) {
            byteBuffer = ByteBuffer.allocate(c());
        }
        byteBuffer.putShort(this.f10567b);
        byteBuffer.putShort((short) this.f10566a.mo5798a());
        byteBuffer.putInt(this.f10568c.length);
        int position = byteBuffer.position();
        this.f10566a.m5685a(byteBuffer.array(), byteBuffer.arrayOffset() + position, this.f10566a.mo5798a());
        byteBuffer.position(position + this.f10566a.mo5798a());
        byteBuffer.put(this.f10568c);
        return byteBuffer;
    }

    /* renamed from: a  reason: collision with other method in class */
    public short m5821a() {
        return this.f10567b;
    }

    public void a(int i2) {
        this.f10566a.a(i2);
    }

    public void a(long j2, String str, String str2) {
        if (j2 != 0) {
            this.f10566a.a(j2);
        }
        if (!TextUtils.isEmpty(str)) {
            this.f10566a.a(str);
        }
        if (!TextUtils.isEmpty(str2)) {
            this.f10566a.b(str2);
        }
    }

    public void a(String str) {
        this.f10566a.e(str);
    }

    public void a(String str, String str2) {
        if (!TextUtils.isEmpty(str)) {
            this.f10566a.c(str);
            this.f10566a.mo5798a();
            if (!TextUtils.isEmpty(str2)) {
                this.f10566a.d(str2);
                return;
            }
            return;
        }
        throw new IllegalArgumentException("command should not be empty");
    }

    public void a(short s) {
        this.f10567b = s;
    }

    public void a(byte[] bArr, String str) {
        if (!TextUtils.isEmpty(str)) {
            this.f10566a.c(1);
            this.f10568c = v.a(v.a(str, d()), bArr);
            return;
        }
        this.f10566a.c(0);
        this.f10568c = bArr;
    }

    /* renamed from: a  reason: collision with other method in class */
    public boolean m5822a() {
        return this.f10566a.j();
    }

    /* renamed from: a  reason: collision with other method in class */
    public byte[] m5823a() {
        return this.f10568c;
    }

    /* renamed from: a  reason: collision with other method in class */
    public byte[] m5824a(String str) {
        if (this.f10566a.e() == 1) {
            return v.a(v.a(str, d()), this.f10568c);
        }
        if (this.f10566a.e() == 0) {
            return this.f10568c;
        }
        c.m5604a("unknow cipher = " + this.f10566a.e());
        return this.f10568c;
    }

    public int b() {
        return this.f10566a.f();
    }

    /* renamed from: b  reason: collision with other method in class */
    public String m5825b() {
        return this.f10566a.m5755d();
    }

    public void b(String str) {
        this.f10569d = str;
    }

    public int c() {
        return this.f10566a.mo5800b() + 8 + this.f10568c.length;
    }

    /* renamed from: c  reason: collision with other method in class */
    public String m5826c() {
        return this.f10566a.m5759f();
    }

    public void c(String str) {
        if (!TextUtils.isEmpty(str)) {
            int indexOf = str.indexOf("@");
            try {
                long parseLong = Long.parseLong(str.substring(0, indexOf));
                int indexOf2 = str.indexOf(e.separator, indexOf);
                String substring = str.substring(indexOf + 1, indexOf2);
                String substring2 = str.substring(indexOf2 + 1);
                this.f10566a.a(parseLong);
                this.f10566a.a(substring);
                this.f10566a.b(substring2);
            } catch (Exception e2) {
                c.m5604a("Blob parse user err " + e2.getMessage());
            }
        }
    }

    public String d() {
        String e2 = this.f10566a.m5757e();
        if ("ID_NOT_AVAILABLE".equals(e2)) {
            return null;
        }
        if (this.f10566a.g()) {
            return e2;
        }
        String g2 = g();
        this.f10566a.e(g2);
        return g2;
    }

    public String e() {
        return this.f10569d;
    }

    public String f() {
        if (!this.f10566a.mo5800b()) {
            return null;
        }
        return Long.toString(this.f10566a.mo5798a()) + "@" + this.f10566a.mo5798a() + e.separator + this.f10566a.mo5800b();
    }

    public String toString() {
        return "Blob [chid=" + a() + "; Id=" + d() + "; cmd=" + m5819a() + "; type=" + ((int) m5821a()) + "; from=" + f() + " ]";
    }
}
