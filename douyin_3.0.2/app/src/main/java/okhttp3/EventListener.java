package okhttp3;

import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.util.List;
import javax.annotation.Nullable;

/* renamed from: okhttp3.r */
/* loaded from: classes2.dex */
public abstract class EventListener {

    /* renamed from: a */
    public static final EventListener f33777a = new EventListener() { // from class: okhttp3.r.1
    };

    /* compiled from: EventListener.java */
    /* renamed from: okhttp3.r$a */
    /* loaded from: classes2.dex */
    public interface AbstractC6510a {
        /* renamed from: a */
        EventListener mo1083a(AbstractC6431e eVar);
    }

    /* renamed from: a */
    public void m1104a(AbstractC6431e eVar) {
    }

    /* renamed from: a */
    public void m1103a(AbstractC6431e eVar, long j) {
    }

    /* renamed from: a */
    public void m1102a(AbstractC6431e eVar, IOException iOException) {
    }

    /* renamed from: a */
    public void m1101a(AbstractC6431e eVar, String str) {
    }

    /* renamed from: a */
    public void m1100a(AbstractC6431e eVar, String str, List<InetAddress> list) {
    }

    /* renamed from: a */
    public void m1099a(AbstractC6431e eVar, InetSocketAddress inetSocketAddress, Proxy proxy) {
    }

    /* renamed from: a */
    public void m1098a(AbstractC6431e eVar, InetSocketAddress inetSocketAddress, Proxy proxy, @Nullable Protocol protocol) {
    }

    /* renamed from: a */
    public void m1097a(AbstractC6431e eVar, InetSocketAddress inetSocketAddress, Proxy proxy, @Nullable Protocol protocol, IOException iOException) {
    }

    /* renamed from: a */
    public void m1096a(AbstractC6431e eVar, C6410ab abVar) {
    }

    /* renamed from: a */
    public void m1095a(AbstractC6431e eVar, C6415ad adVar) {
    }

    /* renamed from: a */
    public void m1094a(AbstractC6431e eVar, Connection jVar) {
    }

    /* renamed from: a */
    public void m1093a(AbstractC6431e eVar, @Nullable Handshake tVar) {
    }

    /* renamed from: b */
    public void m1091b(AbstractC6431e eVar) {
    }

    /* renamed from: b */
    public void m1090b(AbstractC6431e eVar, long j) {
    }

    /* renamed from: b */
    public void m1089b(AbstractC6431e eVar, Connection jVar) {
    }

    /* renamed from: c */
    public void m1088c(AbstractC6431e eVar) {
    }

    /* renamed from: d */
    public void m1087d(AbstractC6431e eVar) {
    }

    /* renamed from: e */
    public void m1086e(AbstractC6431e eVar) {
    }

    /* renamed from: f */
    public void m1085f(AbstractC6431e eVar) {
    }

    /* renamed from: g */
    public void m1084g(AbstractC6431e eVar) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static AbstractC6510a m1092a(EventListener rVar) {
        return new AbstractC6510a() { // from class: okhttp3.r.2
            @Override // okhttp3.EventListener.AbstractC6510a
            /* renamed from: a */
            public EventListener mo1083a(AbstractC6431e eVar) {
                return EventListener.this;
            }
        };
    }
}
