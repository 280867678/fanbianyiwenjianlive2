package d.l.c;

import android.text.TextUtils;
import com.duoduo.util.r;
import com.xiaomi.push.service.m;
import d.l.a.a.a.c;
import d.l.c.j3;
import e.a.a.c.b;
import java.io.BufferedInputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.zip.Adler32;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class m4 {

    /* renamed from: a  reason: collision with root package name */
    private ByteBuffer f10620a = ByteBuffer.allocate(r.MAX_BUFFER_BYTES);

    /* renamed from: b  reason: collision with root package name */
    private ByteBuffer f10621b = ByteBuffer.allocate(4);

    /* renamed from: c  reason: collision with root package name */
    private Adler32 f10622c = new Adler32();

    /* renamed from: d  reason: collision with root package name */
    private o4 f10623d = new o4();

    /* renamed from: e  reason: collision with root package name */
    private InputStream f10624e;

    /* renamed from: f  reason: collision with root package name */
    private q4 f10625f;

    /* renamed from: g  reason: collision with root package name */
    private volatile boolean f10626g;

    /* renamed from: h  reason: collision with root package name */
    private byte[] f10627h;

    /* JADX INFO: Access modifiers changed from: package-private */
    public m4(InputStream inputStream, q4 q4Var) {
        this.f10624e = new BufferedInputStream(inputStream);
        this.f10625f = q4Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00cf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private java.nio.ByteBuffer a() {
        /*
            Method dump skipped, instructions count: 268
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: d.l.c.m4.a():java.nio.ByteBuffer");
    }

    private void a(ByteBuffer byteBuffer, int i2) {
        int position = byteBuffer.position();
        do {
            int read = this.f10624e.read(byteBuffer.array(), position, i2);
            if (read != -1) {
                i2 -= read;
                position += read;
            } else {
                throw new EOFException();
            }
        } while (i2 > 0);
        byteBuffer.position(position);
    }

    private void c() {
        String str;
        StringBuilder sb;
        boolean z = false;
        this.f10626g = false;
        l4 a2 = m5837a();
        if ("CONN".equals(a2.m5819a())) {
            j3.f a3 = j3.f.a(a2.m5823a());
            if (a3.mo5798a()) {
                this.f10625f.a(a3.mo5798a());
                z = true;
            }
            if (a3.c()) {
                j3.b a4 = a3.mo5798a();
                l4 l4Var = new l4();
                l4Var.a("SYNC", "CONF");
                l4Var.a(a4.m5686a(), (String) null);
                this.f10625f.b(l4Var);
            }
            c.m5604a("[Slim] CONN: host = " + a3.mo5800b());
        }
        if (z) {
            this.f10627h = this.f10625f.mo6007a();
            while (!this.f10626g) {
                l4 a5 = m5837a();
                this.f10625f.c();
                short a6 = a5.m5821a();
                if (a6 != 1) {
                    if (a6 != 2) {
                        if (a6 != 3) {
                            str = "[Slim] unknow blob type " + ((int) a5.m5821a());
                            c.m5604a(str);
                        } else {
                            try {
                                this.f10625f.b(this.f10623d.a(a5.m5823a(), this.f10625f));
                            } catch (Exception e2) {
                                e = e2;
                                sb = new StringBuilder();
                                sb.append("[Slim] Parse packet from Blob chid=");
                                sb.append(a5.a());
                                sb.append("; Id=");
                                sb.append(a5.d());
                                sb.append(" failure:");
                                sb.append(e.getMessage());
                                str = sb.toString();
                                c.m5604a(str);
                            }
                        }
                    } else if ("SECMSG".equals(a5.m5819a()) && ((a5.a() == 2 || a5.a() == 3) && TextUtils.isEmpty(a5.m5825b()))) {
                        try {
                            this.f10625f.b(this.f10623d.a(a5.m5824a(m.a().a(Integer.valueOf(a5.a()).toString(), a5.f()).i), this.f10625f));
                        } catch (Exception e3) {
                            e = e3;
                            sb = new StringBuilder();
                            sb.append("[Slim] Parse packet from Blob chid=");
                            sb.append(a5.a());
                            sb.append("; Id=");
                            sb.append(a5.d());
                            sb.append(" failure:");
                            sb.append(e.getMessage());
                            str = sb.toString();
                            c.m5604a(str);
                        }
                    }
                }
                this.f10625f.b(a5);
            }
            return;
        }
        c.m5604a("[Slim] Invalid CONN");
        throw new IOException("Invalid Connection");
    }

    /* renamed from: a  reason: collision with other method in class */
    l4 m5837a() {
        int i2;
        IOException e2;
        ByteBuffer a2;
        try {
            a2 = a();
            i2 = a2.position();
        } catch (IOException e3) {
            e2 = e3;
            i2 = 0;
        }
        try {
            a2.flip();
            a2.position(8);
            l4 p4Var = i2 == 8 ? new p4() : l4.a(a2.slice());
            c.c("[Slim] Read {cmd=" + p4Var.m5819a() + ";chid=" + p4Var.a() + ";len=" + i2 + "}");
            return p4Var;
        } catch (IOException e4) {
            e2 = e4;
            if (i2 == 0) {
                i2 = this.f10620a.position();
            }
            StringBuilder sb = new StringBuilder();
            sb.append("[Slim] read Blob [");
            byte[] array = this.f10620a.array();
            if (i2 > 128) {
                i2 = b.FILTER_TYPE_DUPLICATE_MERGE;
            }
            sb.append(g.a(array, 0, i2));
            sb.append("] Err:");
            sb.append(e2.getMessage());
            c.m5604a(sb.toString());
            throw e2;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a  reason: collision with other method in class */
    public void m5838a() {
        try {
            c();
        } catch (IOException e2) {
            if (!this.f10626g) {
                throw e2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b() {
        this.f10626g = true;
    }
}
