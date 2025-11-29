package okhttp3.internal;

import java.io.IOException;
import java.net.Socket;
import javax.annotation.Nullable;
import javax.net.ssl.SSLSocket;
import okhttp3.AbstractC7499e;
import okhttp3.Address;
import okhttp3.C7478ab;
import okhttp3.C7483ad;
import okhttp3.C7580u;
import okhttp3.ConnectionPool;
import okhttp3.ConnectionSpec;
import okhttp3.OkHttpClient;
import okhttp3.Route;
import okhttp3.internal.connection.RealConnection;
import okhttp3.internal.connection.RouteDatabase;
import okhttp3.internal.connection.StreamAllocation;
import okhttp3.internal.p347a.InternalCache;

/* renamed from: okhttp3.internal.a */
/* loaded from: classes2.dex */
public abstract class Internal {

    /* renamed from: a */
    public static Internal f36645a;

    /* renamed from: a */
    public abstract int mo879a(C7483ad.C7484a aVar);

    @Nullable
    /* renamed from: a */
    public abstract IOException mo877a(AbstractC7499e eVar, @Nullable IOException iOException);

    /* renamed from: a */
    public abstract Socket mo875a(ConnectionPool kVar, Address aVar, StreamAllocation fVar);

    /* renamed from: a */
    public abstract AbstractC7499e mo868a(OkHttpClient zVar, C7478ab abVar);

    /* renamed from: a */
    public abstract RealConnection mo874a(ConnectionPool kVar, Address aVar, StreamAllocation fVar, Route afVar);

    /* renamed from: a */
    public abstract RouteDatabase mo876a(ConnectionPool kVar);

    /* renamed from: a */
    public abstract StreamAllocation mo878a(AbstractC7499e eVar);

    /* renamed from: a */
    public abstract void mo872a(ConnectionSpec lVar, SSLSocket sSLSocket, boolean z);

    /* renamed from: a */
    public abstract void mo871a(C7580u.C7581a aVar, String str);

    /* renamed from: a */
    public abstract void mo870a(C7580u.C7581a aVar, String str, String str2);

    /* renamed from: a */
    public abstract void mo869a(OkHttpClient.C7587a aVar, InternalCache fVar);

    /* renamed from: a */
    public abstract boolean mo881a(IllegalArgumentException illegalArgumentException);

    /* renamed from: a */
    public abstract boolean mo880a(Address aVar, Address aVar2);

    /* renamed from: a */
    public abstract boolean mo873a(ConnectionPool kVar, RealConnection cVar);

    /* renamed from: b */
    public abstract void mo867b(ConnectionPool kVar, RealConnection cVar);

    /* renamed from: a */
    public static void m1717a() {
        new OkHttpClient();
    }
}
