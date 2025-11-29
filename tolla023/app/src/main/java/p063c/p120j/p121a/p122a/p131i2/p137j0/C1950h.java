package p063c.p099g.p100a;

import android.text.TextUtils;
import java.io.BufferedOutputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.util.Locale;
import p063c.p099g.p100a.p101t.C1533b;

/* renamed from: c.g.a.e */
/* loaded from: classes.dex */
class C1508e extends C1524n {

    /* renamed from: i */
    private final C1517i f6923i;

    /* renamed from: j */
    private final C1533b f6924j;

    /* renamed from: k */
    private AbstractC1505b f6925k;

    public C1508e(C1517i c1517i, C1533b c1533b) {
        super(c1517i, c1533b);
        this.f6924j = c1533b;
        this.f6923i = c1517i;
    }

    /* renamed from: p */
    private String m21604p(String str, Object... objArr) {
        return String.format(Locale.US, str, objArr);
    }

    /* renamed from: q */
    private boolean m21603q(C1507d c1507d) {
        long length = this.f6923i.length();
        return !((length > 0L ? 1 : (length == 0L ? 0 : -1)) > 0) || !c1507d.f6922e || ((float) c1507d.f6921d) <= ((float) this.f6924j.available()) + (((float) length) * 0.2f);
    }

    /* renamed from: r */
    private String m21602r(C1507d c1507d) {
        String m21549e = this.f6923i.m21549e();
        boolean z = !TextUtils.isEmpty(m21549e);
        long available = this.f6924j.mo21501c() ? this.f6924j.available() : this.f6923i.length();
        boolean z2 = available >= 0;
        boolean z3 = c1507d.f6922e;
        long j = z3 ? available - c1507d.f6921d : available;
        boolean z4 = z2 && z3;
        StringBuilder sb = new StringBuilder();
        sb.append(c1507d.f6922e ? "HTTP/1.1 206 PARTIAL CONTENT\n" : "HTTP/1.1 200 OK\n");
        sb.append("Accept-Ranges: bytes\n");
        String str = "";
        sb.append(z2 ? m21604p("Content-Length: %d\n", Long.valueOf(j)) : str);
        sb.append(z4 ? m21604p("Content-Range: bytes %d-%d/%d\n", Long.valueOf(c1507d.f6921d), Long.valueOf(available - 1), Long.valueOf(available)) : str);
        if (z) {
            str = m21604p("Content-Type: %s\n", m21549e);
        }
        sb.append(str);
        sb.append("\n");
        return sb.toString();
    }

    /* renamed from: u */
    private void m21599u(OutputStream outputStream, long j) {
        byte[] bArr = new byte[8192];
        while (true) {
            int m21521j = m21521j(bArr, j, 8192);
            if (m21521j == -1) {
                outputStream.flush();
                return;
            } else {
                outputStream.write(bArr, 0, m21521j);
                j += m21521j;
            }
        }
    }

    /* renamed from: v */
    private void m21598v(OutputStream outputStream, long j) {
        C1517i c1517i = new C1517i(this.f6923i);
        try {
            c1517i.mo21507b((int) j);
            byte[] bArr = new byte[8192];
            while (true) {
                int mo21508a = c1517i.mo21508a(bArr);
                if (mo21508a == -1) {
                    outputStream.flush();
                    return;
                }
                outputStream.write(bArr, 0, mo21508a);
            }
        } finally {
            c1517i.close();
        }
    }

    @Override // p063c.p099g.p100a.C1524n
    /* renamed from: g */
    protected void mo21524g(int i) {
        AbstractC1505b abstractC1505b = this.f6925k;
        if (abstractC1505b != null) {
            abstractC1505b.mo5136a(this.f6924j.f6982b, this.f6923i.m21548f(), i);
        }
    }

    /* renamed from: s */
    public void m21601s(C1507d c1507d, Socket socket) {
        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(socket.getOutputStream());
        bufferedOutputStream.write(m21602r(c1507d).getBytes("UTF-8"));
        long j = c1507d.f6921d;
        if (m21603q(c1507d)) {
            m21599u(bufferedOutputStream, j);
        } else {
            m21598v(bufferedOutputStream, j);
        }
    }

    /* renamed from: t */
    public void m21600t(AbstractC1505b abstractC1505b) {
        this.f6925k = abstractC1505b;
    }
}
