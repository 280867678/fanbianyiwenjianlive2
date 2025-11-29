package org.eclipse.jetty.io;

/* loaded from: classes6.dex */
public interface ConnectedEndPoint extends EndPoint {
    Connection getConnection();

    void setConnection(Connection connection);
}
