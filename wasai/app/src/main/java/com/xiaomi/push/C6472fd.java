package com.xiaomi.push;

import android.os.Build;
import com.xiaomi.p446a.p447a.p448a.AbstractC6188c;
import com.xiaomi.push.C6422du;
import com.xiaomi.push.service.C6689be;
import com.xiaomi.push.service.C6693bi;
import java.io.BufferedOutputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.util.Locale;
import java.util.TimeZone;
import java.util.zip.Adler32;

/* renamed from: com.xiaomi.push.fd */
/* loaded from: classes2.dex */
public class C6472fd {

    /* renamed from: a */
    private int f24588a;

    /* renamed from: a */
    private C6480fh f24589a;

    /* renamed from: a */
    private OutputStream f24590a;

    /* renamed from: a */
    private byte[] f24593a;

    /* renamed from: b */
    private int f24594b;

    /* renamed from: a */
    ByteBuffer f24591a = ByteBuffer.allocate(2048);

    /* renamed from: b */
    private ByteBuffer f24595b = ByteBuffer.allocate(4);

    /* renamed from: a */
    private Adler32 f24592a = new Adler32();

    /* JADX INFO: Access modifiers changed from: package-private */
    public C6472fd(OutputStream outputStream, C6480fh fhVar) {
        this.f24590a = new BufferedOutputStream(outputStream);
        this.f24589a = fhVar;
        TimeZone timeZone = TimeZone.getDefault();
        this.f24588a = timeZone.getRawOffset() / 3600000;
        this.f24594b = timeZone.useDaylightTime() ? 1 : 0;
    }

    /* renamed from: a */
    public int m1908a(C6469fa faVar) {
        int c = faVar.mo1892c();
        if (c > 32768) {
            AbstractC6188c.m3173a("Blob size=" + c + " should be less than 32768 Drop blob chid=" + faVar.m1939a() + " id=" + faVar.m1919e());
            return 0;
        }
        this.f24591a.clear();
        int i = c + 8 + 4;
        if (i > this.f24591a.capacity() || this.f24591a.capacity() > 4096) {
            this.f24591a = ByteBuffer.allocate(i);
        }
        this.f24591a.putShort((short) -15618);
        this.f24591a.putShort((short) 5);
        this.f24591a.putInt(c);
        int position = this.f24591a.position();
        this.f24591a = faVar.mo1893a(this.f24591a);
        if (!"CONN".equals(faVar.m1938a())) {
            if (this.f24593a == null) {
                this.f24593a = this.f24589a.mo26338a();
            }
            C6689be.m602a(this.f24593a, this.f24591a.array(), true, position, c);
        }
        this.f24592a.reset();
        this.f24592a.update(this.f24591a.array(), 0, this.f24591a.position());
        this.f24595b.putInt(0, (int) this.f24592a.getValue());
        this.f24590a.write(this.f24591a.array(), 0, this.f24591a.position());
        this.f24590a.write(this.f24595b.array(), 0, 4);
        this.f24590a.flush();
        int position2 = this.f24591a.position() + 4;
        AbstractC6188c.m3165c("[Slim] Wrote {cmd=" + faVar.m1938a() + ";chid=" + faVar.m1939a() + ";len=" + position2 + "}");
        return position2;
    }

    /* renamed from: a */
    public void m1909a() {
        C6422du.C6427e eVar = new C6422du.C6427e();
        eVar.m2169a(106);
        eVar.m2167a(Build.MODEL);
        eVar.m2165b(C6749t.m422a());
        eVar.m2160c(C6693bi.m595a());
        eVar.m2166b(43);
        eVar.m2156d(this.f24589a.m1868b());
        eVar.m2152e(this.f24589a.mo26338a());
        eVar.m2149f(Locale.getDefault().toString());
        eVar.m2161c(Build.VERSION.SDK_INT);
        byte[] a = this.f24589a.mo26338a().m1855a();
        if (a != null) {
            eVar.m2168a(C6422du.C6424b.m2201a(a));
        }
        C6469fa faVar = new C6469fa();
        faVar.m1934a(0);
        faVar.m1929a("CONN", (String) null);
        faVar.m1933a(0L, "xiaomi.com", null);
        faVar.m1926a(eVar.mo26326a(), (String) null);
        m1908a(faVar);
        AbstractC6188c.m3173a("[slim] open conn: andver=" + Build.VERSION.SDK_INT + " sdk=43 hash=" + C6693bi.m595a() + " tz=" + this.f24588a + ":" + this.f24594b + " Model=" + Build.MODEL + " os=" + Build.VERSION.INCREMENTAL);
    }

    /* renamed from: b */
    public void m1907b() {
        C6469fa faVar = new C6469fa();
        faVar.m1929a("CLOSE", (String) null);
        m1908a(faVar);
        this.f24590a.close();
    }
}
