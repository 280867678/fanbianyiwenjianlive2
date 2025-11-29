package p054c.p055a;

import java.net.Socket;
import javax.net.ssl.SSLSocket;
import p054c.Address;
import p054c.ConnectionPool;
import p054c.ConnectionSpec;
import p054c.Headers;
import p054c.Response;
import p054c.Route;
import p054c.p055a.p057b.RealConnection;
import p054c.p055a.p057b.RouteDatabase;
import p054c.p055a.p057b.StreamAllocation;

/* renamed from: c.a.a */
/* loaded from: classes.dex */
public abstract class Internal {

    /* renamed from: a */
    public static Internal f4425a;

    /* renamed from: a */
    public abstract int mo20926a(Response.C0876a aVar);

    /* renamed from: a */
    public abstract RealConnection mo20922a(ConnectionPool jVar, Address aVar, StreamAllocation gVar, Route aeVar);

    /* renamed from: a */
    public abstract RouteDatabase mo20925a(ConnectionPool jVar);

    /* renamed from: a */
    public abstract Socket mo20923a(ConnectionPool jVar, Address aVar, StreamAllocation gVar);

    /* renamed from: a */
    public abstract void mo20921a(ConnectionSpec kVar, SSLSocket sSLSocket, boolean z);

    /* renamed from: a */
    public abstract void mo20920a(Headers.C0892a aVar, String str);

    /* renamed from: a */
    public abstract void mo20919a(Headers.C0892a aVar, String str, String str2);

    /* renamed from: a */
    public abstract boolean mo20927a(Address aVar, Address aVar2);

    /* renamed from: a */
    public abstract boolean mo20924a(ConnectionPool jVar, RealConnection cVar);

    /* renamed from: b */
    public abstract void mo20918b(ConnectionPool jVar, RealConnection cVar);
}
