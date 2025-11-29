package p063c.p099g.p100a;

import android.text.TextUtils;
import java.io.BufferedOutputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.util.Locale;
import p063c.p099g.p100a.p101t.C1500b;

/* renamed from: c.g.a.e */
/* loaded from: classes.dex */
class C1475e extends C1491n {

    /* renamed from: i */
    private final C1484i f6912i;

    /* renamed from: j */
    private final C1500b f6913j;

    /* renamed from: k */
    private AbstractC1472b f6914k;

    public C1475e(C1484i c1484i, C1500b c1500b) {
        super(c1484i, c1500b);
        this.f6913j = c1500b;
        this.f6912i = c1484i;
    }

    /* renamed from: p */
    private String m7476p(String str, Object... objArr) {
        return String.format(Locale.US, str, objArr);
    }

    /* renamed from: q */
    private boolean m7477q(C1474d c1474d) {
        long length = this.f6912i.length();
        return !((length > 0L ? 1 : (length == 0L ? 0 : -1)) > 0) || !c1474d.f6911e || ((float) c1474d.f6910d) <= ((float) this.f6913j.available()) + (((float) length) * 0.2f);
    }

    /* renamed from: r */
    private String m7478r(C1474d c1474d) {
        String mo6833e = this.f6912i.mo6833e();
        boolean z = !TextUtils.isEmpty(mo6833e);
        long available = this.f6913j.mo6799c() ? this.f6913j.available() : this.f6912i.length();
        boolean z2 = available >= 0;
        boolean z3 = c1474d.f6911e;
        long j = z3 ? available - c1474d.f6910d : available;
        boolean z4 = z2 && z3;
        StringBuilder sb = new StringBuilder();
        sb.append(c1474d.f6911e ? "HTTP/1.1 206 PARTIAL CONTENT\n" : "HTTP/1.1 200 OK\n");
        sb.append("Accept-Ranges: bytes\n");
        String str = "";
        sb.append(z2 ? m7476p("Content-Length: %d\n", Long.valueOf(j)) : str);
        sb.append(z4 ? m7476p("Content-Range: bytes %d-%d/%d\n", Long.valueOf(c1474d.f6910d), Long.valueOf(available - 1), Long.valueOf(available)) : str);
        if (z) {
            str = m7476p("Content-Type: %s\n", mo6833e);
        }
        sb.append(str);
        sb.append("\n");
        return sb.toString();
    }

    /* renamed from: u */
    private void m7479u(OutputStream outputStream, long j) {
        byte[] bArr = new byte[8192];
        while (true) {
            int mo6846j = mo6846j(bArr, j, 8192);
            if (mo6846j == -1) {
                outputStream.flush();
                return;
            } else {
                outputStream.write(bArr, 0, mo6846j);
                j += mo6846j;
            }
        }
    }

    /* renamed from: v */
    private void m7480v(OutputStream outputStream, long j) {
        C1484i c1484i = new C1484i(this.f6912i);
        try {
            c1484i.mo6831b((int) j);
            byte[] bArr = new byte[8192];
            while (true) {
                int mo6830a = c1484i.mo6830a(bArr);
                if (mo6830a == -1) {
                    outputStream.flush();
                    return;
                }
                outputStream.write(bArr, 0, mo6830a);
            }
        } finally {
            c1484i.close();
        }
    }

    @Override // p063c.p099g.p100a.C1491n
    /* renamed from: g */
    protected void mo6805g(int i) {
        AbstractC1472b abstractC1472b = this.f6914k;
        if (abstractC1472b != null) {
            abstractC1472b.mo6802a(this.f6913j.f6971b, this.f6912i.mo6834f(), i);
        }
    }

    /* renamed from: s */
    public void mo6806s(C1474d c1474d, Socket socket) {
        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(socket.getOutputStream());
        bufferedOutputStream.write(m7478r(c1474d).getBytes("UTF-8"));
        long j = c1474d.f6910d;
        if (m7477q(c1474d)) {
            m7479u(bufferedOutputStream, j);
        } else {
            m7480v(bufferedOutputStream, j);
        }
    }

    /* renamed from: t */
    public void mo6807t(AbstractC1472b abstractC1472b) {
        this.f6914k = abstractC1472b;
    }
}
