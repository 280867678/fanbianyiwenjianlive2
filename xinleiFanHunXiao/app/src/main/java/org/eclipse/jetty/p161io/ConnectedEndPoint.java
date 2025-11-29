package org.eclipse.jetty.p161io;

/* renamed from: org.eclipse.jetty.io.ConnectedEndPoint */
/* loaded from: classes6.dex */
public interface ConnectedEndPoint extends EndPoint {
    Connection getConnection();

    void setConnection(Connection connection);
}
