package org.eclipse.jetty.p144io;

/* renamed from: org.eclipse.jetty.io.ConnectedEndPoint */
/* loaded from: classes12.dex */
public interface ConnectedEndPoint extends EndPoint {
    Connection getConnection();

    void setConnection(Connection connection);
}
