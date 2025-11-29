package org.apache.http.impl.conn;

import java.io.IOException;
import org.apache.http.Consts;
import org.apache.http.p396io.HttpTransportMetrics;
import org.apache.http.p396io.SessionOutputBuffer;
import org.apache.http.util.CharArrayBuffer;

@Deprecated
/* loaded from: classes3.dex */
public class LoggingSessionOutputBuffer implements SessionOutputBuffer {

    /* renamed from: a */
    public final SessionOutputBuffer f43718a;

    /* renamed from: b */
    public final Wire f43719b;

    /* renamed from: c */
    public final String f43720c;

    public LoggingSessionOutputBuffer(SessionOutputBuffer sessionOutputBuffer, Wire wire, String str) {
        this.f43718a = sessionOutputBuffer;
        this.f43719b = wire;
        this.f43720c = str == null ? Consts.f42555b.name() : str;
    }

    @Override // org.apache.http.p396io.SessionOutputBuffer
    /* renamed from: a */
    public void mo741a(CharArrayBuffer charArrayBuffer) throws IOException {
        this.f43718a.mo741a(charArrayBuffer);
        if (this.f43719b.m965a()) {
            String str = new String(charArrayBuffer.m445b(), 0, charArrayBuffer.length());
            this.f43719b.m957b((str + "\r\n").getBytes(this.f43720c));
        }
    }

    @Override // org.apache.http.p396io.SessionOutputBuffer
    public void flush() throws IOException {
        this.f43718a.flush();
    }

    @Override // org.apache.http.p396io.SessionOutputBuffer
    public void write(byte[] bArr, int i, int i2) throws IOException {
        this.f43718a.write(bArr, i, i2);
        if (this.f43719b.m965a()) {
            this.f43719b.m956b(bArr, i, i2);
        }
    }

    @Override // org.apache.http.p396io.SessionOutputBuffer
    public void write(int i) throws IOException {
        this.f43718a.write(i);
        if (this.f43719b.m965a()) {
            this.f43719b.m959b(i);
        }
    }

    @Override // org.apache.http.p396io.SessionOutputBuffer
    /* renamed from: a */
    public void mo742a(String str) throws IOException {
        this.f43718a.mo742a(str);
        if (this.f43719b.m965a()) {
            this.f43719b.m957b((str + "\r\n").getBytes(this.f43720c));
        }
    }

    @Override // org.apache.http.p396io.SessionOutputBuffer
    /* renamed from: a */
    public HttpTransportMetrics mo743a() {
        return this.f43718a.mo743a();
    }
}
