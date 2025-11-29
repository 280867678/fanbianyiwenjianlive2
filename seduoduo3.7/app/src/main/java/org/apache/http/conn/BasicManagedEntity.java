package org.apache.http.conn;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.SocketException;
import org.apache.http.HttpEntity;
import org.apache.http.entity.HttpEntityWrapper;
import org.apache.http.util.Args;
import org.apache.http.util.EntityUtils;

@Deprecated
/* loaded from: classes3.dex */
public class BasicManagedEntity extends HttpEntityWrapper implements ConnectionReleaseTrigger, EofSensorWatcher {

    /* renamed from: b */
    public ManagedClientConnection f42826b;

    /* renamed from: c */
    public final boolean f42827c;

    public BasicManagedEntity(HttpEntity httpEntity, ManagedClientConnection managedClientConnection, boolean z) {
        super(httpEntity);
        Args.m475a(managedClientConnection, "Connection");
        this.f42826b = managedClientConnection;
        this.f42827c = z;
    }

    @Override // org.apache.http.conn.ConnectionReleaseTrigger
    /* renamed from: a */
    public void mo834a() throws IOException {
        ManagedClientConnection managedClientConnection = this.f42826b;
        if (managedClientConnection != null) {
            try {
                managedClientConnection.mo834a();
            } finally {
                this.f42826b = null;
            }
        }
    }

    @Override // org.apache.http.conn.EofSensorWatcher
    /* renamed from: b */
    public boolean mo809b(InputStream inputStream) throws IOException {
        ManagedClientConnection managedClientConnection = this.f42826b;
        if (managedClientConnection == null) {
            return false;
        }
        managedClientConnection.mo834a();
        return false;
    }

    /* JADX WARN: Finally extract failed */
    @Override // org.apache.http.conn.EofSensorWatcher
    /* renamed from: c */
    public boolean mo808c(InputStream inputStream) throws IOException {
        try {
            if (this.f42826b != null) {
                if (this.f42827c) {
                    boolean isOpen = this.f42826b.isOpen();
                    try {
                        inputStream.close();
                        this.f42826b.mo1022y();
                    } catch (SocketException e) {
                        if (isOpen) {
                            throw e;
                        }
                    }
                } else {
                    this.f42826b.mo1042B();
                }
            }
            m1863f();
            return false;
        } catch (Throwable th) {
            m1863f();
            throw th;
        }
    }

    /* renamed from: e */
    public final void m1864e() throws IOException {
        ManagedClientConnection managedClientConnection = this.f42826b;
        if (managedClientConnection != null) {
            try {
                if (this.f42827c) {
                    EntityUtils.m438a(this.f42969a);
                    this.f42826b.mo1022y();
                } else {
                    managedClientConnection.mo1042B();
                }
            } finally {
                m1863f();
            }
        }
    }

    /* renamed from: f */
    public void m1863f() throws IOException {
        ManagedClientConnection managedClientConnection = this.f42826b;
        if (managedClientConnection != null) {
            try {
                managedClientConnection.mo831b();
            } finally {
                this.f42826b = null;
            }
        }
    }

    @Override // org.apache.http.entity.HttpEntityWrapper, org.apache.http.HttpEntity
    public InputStream getContent() throws IOException {
        return new EofSensorInputStream(this.f42969a.getContent(), this);
    }

    @Override // org.apache.http.entity.HttpEntityWrapper, org.apache.http.HttpEntity
    public boolean isRepeatable() {
        return false;
    }

    @Override // org.apache.http.entity.HttpEntityWrapper, org.apache.http.HttpEntity
    public void writeTo(OutputStream outputStream) throws IOException {
        super.writeTo(outputStream);
        m1864e();
    }

    /* JADX WARN: Finally extract failed */
    @Override // org.apache.http.conn.EofSensorWatcher
    /* renamed from: a */
    public boolean mo812a(InputStream inputStream) throws IOException {
        try {
            if (this.f42826b != null) {
                if (this.f42827c) {
                    inputStream.close();
                    this.f42826b.mo1022y();
                } else {
                    this.f42826b.mo1042B();
                }
            }
            m1863f();
            return false;
        } catch (Throwable th) {
            m1863f();
            throw th;
        }
    }
}
