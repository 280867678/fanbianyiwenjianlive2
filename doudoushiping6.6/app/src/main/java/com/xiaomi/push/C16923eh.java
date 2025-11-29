package com.xiaomi.push;

import android.os.Build;
import com.alipay.sdk.util.C2794j;
import com.blankj.utilcode.p116a.C3550e;
import com.xiaomi.mipush.sdk.C16737c;
import com.xiaomi.p442a.p443a.p444a.AbstractC16662c;
import com.xiaomi.push.C16876da;
import com.xiaomi.push.service.C17128ag;
import com.xiaomi.push.service.C17132ak;
import java.io.BufferedOutputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.util.Locale;
import java.util.TimeZone;
import java.util.zip.Adler32;

/* renamed from: com.xiaomi.push.eh */
/* loaded from: classes5.dex */
public class C16923eh {

    /* renamed from: a */
    ByteBuffer f53158a = ByteBuffer.allocate(2048);

    /* renamed from: b */
    private ByteBuffer f53159b = ByteBuffer.allocate(4);

    /* renamed from: c */
    private Adler32 f53160c = new Adler32();

    /* renamed from: d */
    private C16931el f53161d;

    /* renamed from: e */
    private OutputStream f53162e;

    /* renamed from: f */
    private int f53163f;

    /* renamed from: g */
    private int f53164g;

    /* renamed from: h */
    private byte[] f53165h;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C16923eh(OutputStream outputStream, C16931el elVar) {
        this.f53162e = new BufferedOutputStream(outputStream);
        this.f53161d = elVar;
        TimeZone timeZone = TimeZone.getDefault();
        this.f53163f = timeZone.getRawOffset() / C3550e.f10644d;
        this.f53164g = timeZone.useDaylightTime() ? 1 : 0;
    }

    /* renamed from: a */
    public int m20696a(C16920ee eeVar) {
        int l = eeVar.mo20680l();
        if (l > 32768) {
            AbstractC16662c.m22023a("Blob size=" + l + " should be less than 32768 Drop blob chid=" + eeVar.m20716c() + " id=" + eeVar.m20709h());
            return 0;
        }
        this.f53158a.clear();
        int i = l + 8 + 4;
        if (i > this.f53158a.capacity() || this.f53158a.capacity() > 4096) {
            this.f53158a = ByteBuffer.allocate(i);
        }
        this.f53158a.putShort((short) -15618);
        this.f53158a.putShort((short) 5);
        this.f53158a.putInt(l);
        int position = this.f53158a.position();
        this.f53158a = eeVar.mo20681a(this.f53158a);
        if (!"CONN".equals(eeVar.m20727a())) {
            if (this.f53165h == null) {
                this.f53165h = this.f53161d.m20679a();
            }
            C17128ag.m19457a(this.f53165h, this.f53158a.array(), true, position, l);
        }
        this.f53160c.reset();
        this.f53160c.update(this.f53158a.array(), 0, this.f53158a.position());
        this.f53159b.putInt(0, (int) this.f53160c.getValue());
        this.f53162e.write(this.f53158a.array(), 0, this.f53158a.position());
        this.f53162e.write(this.f53159b.array(), 0, 4);
        this.f53162e.flush();
        int position2 = this.f53158a.position() + 4;
        AbstractC16662c.m22015c("[Slim] Wrote {cmd=" + eeVar.m20727a() + ";chid=" + eeVar.m20716c() + ";len=" + position2 + C2794j.f5766d);
        return position2;
    }

    /* renamed from: a */
    public void m20697a() {
        C16876da.C16881e eVar = new C16876da.C16881e();
        eVar.m20965a(106);
        eVar.m20962a(Build.MODEL);
        eVar.m20959b(C17076je.m19641e());
        eVar.m20956c(C17132ak.m19441e());
        eVar.m20960b(43);
        eVar.m20954d(this.f53161d.m20654f());
        eVar.m20952e(this.f53161d.mo20573e());
        eVar.m20950f(Locale.getDefault().toString());
        eVar.m20957c(Build.VERSION.SDK_INT);
        byte[] c = this.f53161d.m20655d().mo19377c();
        if (c != null) {
            eVar.m20963a(C16876da.C16878b.m21009a(c));
        }
        C16920ee eeVar = new C16920ee();
        eeVar.m20726a(0);
        eeVar.m20722a("CONN", (String) null);
        eeVar.m20725a(0L, "xiaomi.com", null);
        eeVar.m20720a(eVar.m20841z(), (String) null);
        m20696a(eeVar);
        AbstractC16662c.m22023a("[slim] open conn: andver=" + Build.VERSION.SDK_INT + " sdk=43 hash=" + C17132ak.m19441e() + " tz=" + this.f53163f + C16737c.f52579I + this.f53164g + " Model=" + Build.MODEL + " os=" + Build.VERSION.INCREMENTAL);
    }

    /* renamed from: b */
    public void m20695b() {
        C16920ee eeVar = new C16920ee();
        eeVar.m20722a("CLOSE", (String) null);
        m20696a(eeVar);
        this.f53162e.close();
    }
}
