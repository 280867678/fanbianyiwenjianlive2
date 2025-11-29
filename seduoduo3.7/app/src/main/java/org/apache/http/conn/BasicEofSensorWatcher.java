package org.apache.http.conn;

import java.io.IOException;
import java.io.InputStream;

@Deprecated
/* loaded from: classes3.dex */
public class BasicEofSensorWatcher implements EofSensorWatcher {

    /* renamed from: a */
    public final ManagedClientConnection f42824a;

    /* renamed from: b */
    public final boolean f42825b;

    /* JADX WARN: Finally extract failed */
    @Override // org.apache.http.conn.EofSensorWatcher
    /* renamed from: a */
    public boolean mo812a(InputStream inputStream) throws IOException {
        try {
            if (this.f42825b) {
                inputStream.close();
                this.f42824a.mo1022y();
            }
            this.f42824a.mo831b();
            return false;
        } catch (Throwable th) {
            this.f42824a.mo831b();
            throw th;
        }
    }

    @Override // org.apache.http.conn.EofSensorWatcher
    /* renamed from: b */
    public boolean mo809b(InputStream inputStream) throws IOException {
        this.f42824a.mo834a();
        return false;
    }

    /* JADX WARN: Finally extract failed */
    @Override // org.apache.http.conn.EofSensorWatcher
    /* renamed from: c */
    public boolean mo808c(InputStream inputStream) throws IOException {
        try {
            if (this.f42825b) {
                inputStream.close();
                this.f42824a.mo1022y();
            }
            this.f42824a.mo831b();
            return false;
        } catch (Throwable th) {
            this.f42824a.mo831b();
            throw th;
        }
    }
}
