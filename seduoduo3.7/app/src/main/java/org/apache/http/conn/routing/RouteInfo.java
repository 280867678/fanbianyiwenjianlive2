package org.apache.http.conn.routing;

import java.net.InetAddress;
import org.apache.http.HttpHost;

/* loaded from: classes3.dex */
public interface RouteInfo {

    /* loaded from: classes3.dex */
    public enum LayerType {
        PLAIN,
        LAYERED
    }

    /* loaded from: classes3.dex */
    public enum TunnelType {
        PLAIN,
        TUNNELLED
    }

    /* renamed from: A */
    boolean mo1840A();

    /* renamed from: a */
    int mo1839a();

    /* renamed from: a */
    HttpHost mo1838a(int i);

    /* renamed from: c */
    boolean mo1833c();

    /* renamed from: d */
    HttpHost mo1831d();

    /* renamed from: e */
    HttpHost mo1830e();

    /* renamed from: f */
    boolean mo1829f();

    InetAddress getLocalAddress();
}
