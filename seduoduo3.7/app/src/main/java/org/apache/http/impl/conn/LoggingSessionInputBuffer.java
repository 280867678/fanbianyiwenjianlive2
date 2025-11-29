package org.apache.http.impl.conn;

import java.io.IOException;
import org.apache.http.Consts;
import org.apache.http.p396io.EofSensor;
import org.apache.http.p396io.HttpTransportMetrics;
import org.apache.http.p396io.SessionInputBuffer;
import org.apache.http.util.CharArrayBuffer;

@Deprecated
/* loaded from: classes3.dex */
public class LoggingSessionInputBuffer implements SessionInputBuffer, EofSensor {

    /* renamed from: a */
    public final SessionInputBuffer f43714a;

    /* renamed from: b */
    public final EofSensor f43715b;

    /* renamed from: c */
    public final Wire f43716c;

    /* renamed from: d */
    public final String f43717d;

    public LoggingSessionInputBuffer(SessionInputBuffer sessionInputBuffer, Wire wire, String str) {
        this.f43714a = sessionInputBuffer;
        this.f43715b = sessionInputBuffer instanceof EofSensor ? (EofSensor) sessionInputBuffer : null;
        this.f43716c = wire;
        this.f43717d = str == null ? Consts.f42555b.name() : str;
    }

    @Override // org.apache.http.p396io.SessionInputBuffer
    /* renamed from: a */
    public boolean mo745a(int i) throws IOException {
        return this.f43714a.mo745a(i);
    }

    @Override // org.apache.http.p396io.EofSensor
    /* renamed from: b */
    public boolean mo751b() {
        EofSensor eofSensor = this.f43715b;
        if (eofSensor != null) {
            return eofSensor.mo751b();
        }
        return false;
    }

    @Override // org.apache.http.p396io.SessionInputBuffer
    public int read(byte[] bArr, int i, int i2) throws IOException {
        int read = this.f43714a.read(bArr, i, i2);
        if (this.f43716c.m965a() && read > 0) {
            this.f43716c.m960a(bArr, i, read);
        }
        return read;
    }

    @Override // org.apache.http.p396io.SessionInputBuffer
    /* renamed from: a */
    public int mo744a(CharArrayBuffer charArrayBuffer) throws IOException {
        int a = this.f43714a.mo744a(charArrayBuffer);
        if (this.f43716c.m965a() && a >= 0) {
            String str = new String(charArrayBuffer.m445b(), charArrayBuffer.length() - a, a);
            this.f43716c.m961a((str + "\r\n").getBytes(this.f43717d));
        }
        return a;
    }

    @Override // org.apache.http.p396io.SessionInputBuffer
    public int read() throws IOException {
        int read = this.f43714a.read();
        if (this.f43716c.m965a() && read != -1) {
            this.f43716c.m964a(read);
        }
        return read;
    }

    @Override // org.apache.http.p396io.SessionInputBuffer
    /* renamed from: a */
    public HttpTransportMetrics mo746a() {
        return this.f43714a.mo746a();
    }
}
