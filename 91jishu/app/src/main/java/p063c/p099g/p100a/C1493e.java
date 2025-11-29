package p063c.p099g.p100a;

import android.text.TextUtils;
import java.io.BufferedOutputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.util.Locale;
import p063c.p099g.p100a.p101t.C1518b;

/* renamed from: c.g.a.e */
/* loaded from: classes.dex */
class C1493e extends C1509n {

    /* renamed from: i */
    private final C1502i f6918i;

    /* renamed from: j */
    private final C1518b f6919j;

    /* renamed from: k */
    private AbstractC1490b f6920k;

    public C1493e(C1502i c1502i, C1518b c1518b) {
        super(c1502i, c1518b);
        this.f6919j = c1518b;
        this.f6918i = c1502i;
    }

    /* renamed from: p */
    private String m20574p(String str, Object... objArr) {
        return String.format(Locale.US, str, objArr);
    }

    /* renamed from: q */
    private boolean m20573q(C1492d c1492d) {
        long length = this.f6918i.length();
        return !((length > 0L ? 1 : (length == 0L ? 0 : -1)) > 0) || !c1492d.f6917e || ((float) c1492d.f6916d) <= ((float) this.f6919j.available()) + (((float) length) * 0.2f);
    }

    /* renamed from: r */
    private String m20572r(C1492d c1492d) {
        String m20519e = this.f6918i.m20519e();
        boolean z = !TextUtils.isEmpty(m20519e);
        long available = this.f6919j.mo20471c() ? this.f6919j.available() : this.f6918i.length();
        boolean z2 = available >= 0;
        boolean z3 = c1492d.f6917e;
        long j = z3 ? available - c1492d.f6916d : available;
        boolean z4 = z2 && z3;
        StringBuilder sb = new StringBuilder();
        sb.append(c1492d.f6917e ? "HTTP/1.1 206 PARTIAL CONTENT\n" : "HTTP/1.1 200 OK\n");
        sb.append("Accept-Ranges: bytes\n");
        String str = "";
        sb.append(z2 ? m20574p("Content-Length: %d\n", Long.valueOf(j)) : str);
        sb.append(z4 ? m20574p("Content-Range: bytes %d-%d/%d\n", Long.valueOf(c1492d.f6916d), Long.valueOf(available - 1), Long.valueOf(available)) : str);
        if (z) {
            str = m20574p("Content-Type: %s\n", m20519e);
        }
        sb.append(str);
        sb.append("\n");
        return sb.toString();
    }

    /* renamed from: u */
    private void m20569u(OutputStream outputStream, long j) {
        byte[] bArr = new byte[8192];
        while (true) {
            int m20491j = m20491j(bArr, j, 8192);
            if (m20491j == -1) {
                outputStream.flush();
                return;
            } else {
                outputStream.write(bArr, 0, m20491j);
                j += m20491j;
            }
        }
    }

    /* renamed from: v */
    private void m20568v(OutputStream outputStream, long j) {
        C1502i c1502i = new C1502i(this.f6918i);
        try {
            c1502i.mo20477b((int) j);
            byte[] bArr = new byte[8192];
            while (true) {
                int mo20478a = c1502i.mo20478a(bArr);
                if (mo20478a == -1) {
                    outputStream.flush();
                    return;
                }
                outputStream.write(bArr, 0, mo20478a);
            }
        } finally {
            c1502i.close();
        }
    }

    @Override // p063c.p099g.p100a.C1509n
    /* renamed from: g */
    protected void mo20494g(int i) {
        AbstractC1490b abstractC1490b = this.f6920k;
        if (abstractC1490b != null) {
            abstractC1490b.mo5009a(this.f6919j.f6977b, this.f6918i.m20518f(), i);
        }
    }

    /* renamed from: s */
    public void m20571s(C1492d c1492d, Socket socket) {
        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(socket.getOutputStream());
        bufferedOutputStream.write(m20572r(c1492d).getBytes("UTF-8"));
        long j = c1492d.f6916d;
        if (m20573q(c1492d)) {
            m20569u(bufferedOutputStream, j);
        } else {
            m20568v(bufferedOutputStream, j);
        }
    }

    /* renamed from: t */
    public void m20570t(AbstractC1490b abstractC1490b) {
        this.f6920k = abstractC1490b;
    }
}
