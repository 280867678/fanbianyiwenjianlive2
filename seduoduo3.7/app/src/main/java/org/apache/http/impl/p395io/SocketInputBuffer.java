package org.apache.http.impl.p395io;

import java.io.IOException;
import java.net.Socket;
import org.apache.http.p396io.EofSensor;
import org.apache.http.params.HttpParams;
import org.apache.http.util.Args;

@Deprecated
/* renamed from: org.apache.http.impl.io.SocketInputBuffer */
/* loaded from: classes3.dex */
public class SocketInputBuffer extends AbstractSessionInputBuffer implements EofSensor {

    /* renamed from: o */
    public final Socket f44052o;

    /* renamed from: p */
    public boolean f44053p = false;

    public SocketInputBuffer(Socket socket, int i, HttpParams httpParams) throws IOException {
        Args.m475a(socket, "Socket");
        this.f44052o = socket;
        i = i < 0 ? socket.getReceiveBufferSize() : i;
        m802a(socket.getInputStream(), i < 1024 ? 1024 : i, httpParams);
    }

    @Override // org.apache.http.p396io.SessionInputBuffer
    /* renamed from: a */
    public boolean mo745a(int i) throws IOException {
        boolean e = m796e();
        if (e) {
            return e;
        }
        int soTimeout = this.f44052o.getSoTimeout();
        try {
            this.f44052o.setSoTimeout(i);
            mo756d();
            return m796e();
        } finally {
            this.f44052o.setSoTimeout(soTimeout);
        }
    }

    @Override // org.apache.http.p396io.EofSensor
    /* renamed from: b */
    public boolean mo751b() {
        return this.f44053p;
    }

    @Override // org.apache.http.impl.p395io.AbstractSessionInputBuffer
    /* renamed from: d */
    public int mo756d() throws IOException {
        int d = super.mo756d();
        this.f44053p = d == -1;
        return d;
    }
}
