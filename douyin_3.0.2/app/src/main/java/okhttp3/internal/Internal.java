package okhttp3.internal;

import java.io.IOException;
import java.net.Socket;
import javax.annotation.Nullable;
import javax.net.ssl.SSLSocket;
import okhttp3.AbstractC6431e;
import okhttp3.Address;
import okhttp3.C6410ab;
import okhttp3.C6415ad;
import okhttp3.C6512u;
import okhttp3.ConnectionPool;
import okhttp3.ConnectionSpec;
import okhttp3.OkHttpClient;
import okhttp3.Route;
import okhttp3.internal.connection.RealConnection;
import okhttp3.internal.connection.RouteDatabase;
import okhttp3.internal.connection.StreamAllocation;
import okhttp3.internal.p320a.InternalCache;

/* renamed from: okhttp3.internal.a */
/* loaded from: classes2.dex */
public abstract class Internal {

    /* renamed from: a */
    public static Internal f33127a;

    /* renamed from: a */
    public abstract int mo879a(C6415ad.C6416a aVar);

    @Nullable
    /* renamed from: a */
    public abstract IOException mo877a(AbstractC6431e eVar, @Nullable IOException iOException);

    /* renamed from: a */
    public abstract Socket mo875a(ConnectionPool kVar, Address aVar, StreamAllocation fVar);

    /* renamed from: a */
    public abstract AbstractC6431e mo868a(OkHttpClient zVar, C6410ab abVar);

    /* renamed from: a */
    public abstract RealConnection mo874a(ConnectionPool kVar, Address aVar, StreamAllocation fVar, Route afVar);

    /* renamed from: a */
    public abstract RouteDatabase mo876a(ConnectionPool kVar);

    /* renamed from: a */
    public abstract StreamAllocation mo878a(AbstractC6431e eVar);

    /* renamed from: a */
    public abstract void mo872a(ConnectionSpec lVar, SSLSocket sSLSocket, boolean z);

    /* renamed from: a */
    public abstract void mo871a(C6512u.C6513a aVar, String str);

    /* renamed from: a */
    public abstract void mo870a(C6512u.C6513a aVar, String str, String str2);

    /* renamed from: a */
    public abstract void mo869a(OkHttpClient.C6519a aVar, InternalCache fVar);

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
