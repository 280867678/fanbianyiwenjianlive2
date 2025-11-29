package okhttp3;

import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.util.List;
import okhttp3.Call;
import okhttp3.EventListener;

/* loaded from: classes3.dex */
public abstract class EventListener {

    /* renamed from: a */
    public static final EventListener f41498a = new EventListener() { // from class: okhttp3.EventListener.1
    };

    /* loaded from: classes3.dex */
    public interface Factory {
        /* renamed from: a */
        EventListener mo3321a(Call call);
    }

    /* renamed from: a */
    public static Factory m3333a(final EventListener eventListener) {
        return new Factory() { // from class: d.d
            @Override // okhttp3.EventListener.Factory
            /* renamed from: a */
            public final EventListener mo3321a(Call call) {
                EventListener eventListener2 = EventListener.this;
                EventListener.m3332a(eventListener2, call);
                return eventListener2;
            }
        };
    }

    /* renamed from: a */
    public static /* synthetic */ EventListener m3332a(EventListener eventListener, Call call) {
        return eventListener;
    }

    /* renamed from: a */
    public void m3345a(Call call) {
    }

    /* renamed from: a */
    public void m3344a(Call call, long j) {
    }

    /* renamed from: a */
    public void m3343a(Call call, IOException iOException) {
    }

    /* renamed from: a */
    public void m3342a(Call call, String str) {
    }

    /* renamed from: a */
    public void m3341a(Call call, String str, List<InetAddress> list) {
    }

    /* renamed from: a */
    public void m3340a(Call call, InetSocketAddress inetSocketAddress, Proxy proxy) {
    }

    /* renamed from: a */
    public void m3339a(Call call, InetSocketAddress inetSocketAddress, Proxy proxy, Protocol protocol) {
    }

    /* renamed from: a */
    public void m3338a(Call call, InetSocketAddress inetSocketAddress, Proxy proxy, Protocol protocol, IOException iOException) {
    }

    /* renamed from: a */
    public void m3337a(Call call, Connection connection) {
    }

    /* renamed from: a */
    public void m3336a(Call call, Handshake handshake) {
    }

    /* renamed from: a */
    public void m3335a(Call call, Request request) {
    }

    /* renamed from: a */
    public void m3334a(Call call, Response response) {
    }

    /* renamed from: b */
    public void m3331b(Call call) {
    }

    /* renamed from: b */
    public void m3330b(Call call, long j) {
    }

    /* renamed from: b */
    public void m3329b(Call call, IOException iOException) {
    }

    /* renamed from: b */
    public void m3328b(Call call, Connection connection) {
    }

    /* renamed from: c */
    public void m3327c(Call call) {
    }

    /* renamed from: c */
    public void m3326c(Call call, IOException iOException) {
    }

    /* renamed from: d */
    public void m3325d(Call call) {
    }

    /* renamed from: e */
    public void m3324e(Call call) {
    }

    /* renamed from: f */
    public void m3323f(Call call) {
    }

    /* renamed from: g */
    public void m3322g(Call call) {
    }
}
