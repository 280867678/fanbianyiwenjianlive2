package okhttp3.internal;

import javax.net.ssl.SSLSocket;
import okhttp3.Address;
import okhttp3.ConnectionPool;
import okhttp3.ConnectionSpec;
import okhttp3.Headers;
import okhttp3.Response;
import okhttp3.internal.connection.Exchange;
import okhttp3.internal.connection.RealConnectionPool;

/* loaded from: classes3.dex */
public abstract class Internal {

    /* renamed from: a */
    public static Internal f41690a;

    /* renamed from: a */
    public abstract int mo3077a(Response.Builder builder);

    /* renamed from: a */
    public abstract Exchange mo3075a(Response response);

    /* renamed from: a */
    public abstract RealConnectionPool mo3081a(ConnectionPool connectionPool);

    /* renamed from: a */
    public abstract void mo3080a(ConnectionSpec connectionSpec, SSLSocket sSLSocket, boolean z);

    /* renamed from: a */
    public abstract void mo3079a(Headers.Builder builder, String str);

    /* renamed from: a */
    public abstract void mo3078a(Headers.Builder builder, String str, String str2);

    /* renamed from: a */
    public abstract void mo3076a(Response.Builder builder, Exchange exchange);

    /* renamed from: a */
    public abstract boolean mo3082a(Address address, Address address2);
}
