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
    public static final EventListener f37295a = new EventListener() { // from class: okhttp3.r.1
    };

    /* compiled from: EventListener.java */
    /* renamed from: okhttp3.r$a */
    /* loaded from: classes2.dex */
    public interface AbstractC7578a {
        /* renamed from: a */
        EventListener mo1083a(AbstractC7499e eVar);
    }

    /* renamed from: a */
    public void m1104a(AbstractC7499e eVar) {
    }

    /* renamed from: a */
    public void m1103a(AbstractC7499e eVar, long j) {
    }

    /* renamed from: a */
    public void m1102a(AbstractC7499e eVar, IOException iOException) {
    }

    /* renamed from: a */
    public void m1101a(AbstractC7499e eVar, String str) {
    }

    /* renamed from: a */
    public void m1100a(AbstractC7499e eVar, String str, List<InetAddress> list) {
    }

    /* renamed from: a */
    public void m1099a(AbstractC7499e eVar, InetSocketAddress inetSocketAddress, Proxy proxy) {
    }

    /* renamed from: a */
    public void m1098a(AbstractC7499e eVar, InetSocketAddress inetSocketAddress, Proxy proxy, @Nullable Protocol protocol) {
    }

    /* renamed from: a */
    public void m1097a(AbstractC7499e eVar, InetSocketAddress inetSocketAddress, Proxy proxy, @Nullable Protocol protocol, IOException iOException) {
    }

    /* renamed from: a */
    public void m1096a(AbstractC7499e eVar, C7478ab abVar) {
    }

    /* renamed from: a */
    public void m1095a(AbstractC7499e eVar, C7483ad adVar) {
    }

    /* renamed from: a */
    public void m1094a(AbstractC7499e eVar, Connection jVar) {
    }

    /* renamed from: a */
    public void m1093a(AbstractC7499e eVar, @Nullable Handshake tVar) {
    }

    /* renamed from: b */
    public void m1091b(AbstractC7499e eVar) {
    }

    /* renamed from: b */
    public void m1090b(AbstractC7499e eVar, long j) {
    }

    /* renamed from: b */
    public void m1089b(AbstractC7499e eVar, Connection jVar) {
    }

    /* renamed from: c */
    public void m1088c(AbstractC7499e eVar) {
    }

    /* renamed from: d */
    public void m1087d(AbstractC7499e eVar) {
    }

    /* renamed from: e */
    public void m1086e(AbstractC7499e eVar) {
    }

    /* renamed from: f */
    public void m1085f(AbstractC7499e eVar) {
    }

    /* renamed from: g */
    public void m1084g(AbstractC7499e eVar) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static AbstractC7578a m1092a(EventListener rVar) {
        return new AbstractC7578a() { // from class: okhttp3.r.2
            @Override // okhttp3.EventListener.AbstractC7578a
            /* renamed from: a */
            public EventListener mo1083a(AbstractC7499e eVar) {
                return EventListener.this;
            }
        };
    }
}
