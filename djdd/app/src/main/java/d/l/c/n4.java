package d.l.c;

import android.os.Build;
import com.duoduo.util.r;
import com.xiaomi.push.service.c0;
import com.xiaomi.push.service.v;
import d.l.a.a.a.c;
import d.l.c.j3;
import java.io.BufferedOutputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.util.Locale;
import java.util.TimeZone;
import java.util.zip.Adler32;

/* loaded from: classes.dex */
public class n4 {

    /* renamed from: a  reason: collision with root package name */
    ByteBuffer f10660a = ByteBuffer.allocate(r.MAX_BUFFER_BYTES);

    /* renamed from: b  reason: collision with root package name */
    private ByteBuffer f10661b = ByteBuffer.allocate(4);

    /* renamed from: c  reason: collision with root package name */
    private Adler32 f10662c = new Adler32();

    /* renamed from: d  reason: collision with root package name */
    private q4 f10663d;

    /* renamed from: e  reason: collision with root package name */
    private OutputStream f10664e;

    /* renamed from: f  reason: collision with root package name */
    private int f10665f;

    /* renamed from: g  reason: collision with root package name */
    private int f10666g;

    /* renamed from: h  reason: collision with root package name */
    private byte[] f10667h;

    /* JADX INFO: Access modifiers changed from: package-private */
    public n4(OutputStream outputStream, q4 q4Var) {
        this.f10664e = new BufferedOutputStream(outputStream);
        this.f10663d = q4Var;
        TimeZone timeZone = TimeZone.getDefault();
        this.f10665f = timeZone.getRawOffset() / 3600000;
        this.f10666g = timeZone.useDaylightTime() ? 1 : 0;
    }

    public int a(l4 l4Var) {
        int c2 = l4Var.c();
        if (c2 > 32768) {
            c.m5604a("Blob size=" + c2 + " should be less than 32768 Drop blob chid=" + l4Var.a() + " id=" + l4Var.d());
            return 0;
        }
        this.f10660a.clear();
        int i2 = c2 + 8 + 4;
        if (i2 > this.f10660a.capacity() || this.f10660a.capacity() > 4096) {
            this.f10660a = ByteBuffer.allocate(i2);
        }
        this.f10660a.putShort((short) -15618);
        this.f10660a.putShort((short) 5);
        this.f10660a.putInt(c2);
        int position = this.f10660a.position();
        this.f10660a = l4Var.mo5820a(this.f10660a);
        if (!"CONN".equals(l4Var.m5819a())) {
            if (this.f10667h == null) {
                this.f10667h = this.f10663d.mo6007a();
            }
            v.a(this.f10667h, this.f10660a.array(), true, position, c2);
        }
        this.f10662c.reset();
        this.f10662c.update(this.f10660a.array(), 0, this.f10660a.position());
        this.f10661b.putInt(0, (int) this.f10662c.getValue());
        this.f10664e.write(this.f10660a.array(), 0, this.f10660a.position());
        this.f10664e.write(this.f10661b.array(), 0, 4);
        this.f10664e.flush();
        int position2 = this.f10660a.position() + 4;
        c.c("[Slim] Wrote {cmd=" + l4Var.m5819a() + ";chid=" + l4Var.a() + ";len=" + position2 + "}");
        return position2;
    }

    public void a() {
        j3.e eVar = new j3.e();
        eVar.a(106);
        eVar.a(Build.MODEL);
        eVar.b(h9.m5731a());
        eVar.c(c0.a());
        eVar.b(38);
        eVar.d(this.f10663d.m5900b());
        eVar.e(this.f10663d.mo6007a());
        eVar.f(Locale.getDefault().toString());
        eVar.c(Build.VERSION.SDK_INT);
        byte[] a2 = this.f10663d.m5897a().m5940a();
        if (a2 != null) {
            eVar.a(j3.b.a(a2));
        }
        l4 l4Var = new l4();
        l4Var.a(0);
        l4Var.a("CONN", (String) null);
        l4Var.a(0L, "xiaomi.com", null);
        l4Var.a(eVar.m5686a(), (String) null);
        a(l4Var);
        c.m5604a("[slim] open conn: andver=" + Build.VERSION.SDK_INT + " sdk=38 hash=" + c0.a() + " tz=" + this.f10665f + ":" + this.f10666g + " Model=" + Build.MODEL + " os=" + Build.VERSION.INCREMENTAL);
    }

    public void b() {
        l4 l4Var = new l4();
        l4Var.a("CLOSE", (String) null);
        a(l4Var);
        this.f10664e.close();
    }
}
