package p451h;

import com.arialyy.aria.core.inf.IOptionConstant;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.util.List;
import p426f.p440x.p442c.C7598g;
import p426f.p440x.p442c.C7603l;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* renamed from: h.s */
/* loaded from: classes2.dex */
public abstract class AbstractC7902s {
    public static final C7904b Companion = new C7904b(null);
    public static final AbstractC7902s NONE = new C7903a();

    /* renamed from: h.s$a */
    /* loaded from: classes2.dex */
    public static final class C7903a extends AbstractC7902s {
        C7903a() {
        }
    }

    /* renamed from: h.s$b */
    /* loaded from: classes2.dex */
    public static final class C7904b {
        private C7904b() {
        }

        public /* synthetic */ C7904b(C7598g c7598g) {
            this();
        }
    }

    /* renamed from: h.s$c */
    /* loaded from: classes2.dex */
    public interface AbstractC7905c {
        AbstractC7902s create(AbstractC7661e abstractC7661e);
    }

    public void cacheConditionalHit(AbstractC7661e abstractC7661e, C7663e0 c7663e0) {
        C7603l.m1980e(abstractC7661e, "call");
        C7603l.m1980e(c7663e0, "cachedResponse");
    }

    public void cacheHit(AbstractC7661e abstractC7661e, C7663e0 c7663e0) {
        C7603l.m1980e(abstractC7661e, "call");
        C7603l.m1980e(c7663e0, "response");
    }

    public void cacheMiss(AbstractC7661e abstractC7661e) {
        C7603l.m1980e(abstractC7661e, "call");
    }

    public void callEnd(AbstractC7661e abstractC7661e) {
        C7603l.m1980e(abstractC7661e, "call");
    }

    public void callFailed(AbstractC7661e abstractC7661e, IOException iOException) {
        C7603l.m1980e(abstractC7661e, "call");
        C7603l.m1980e(iOException, "ioe");
    }

    public void callStart(AbstractC7661e abstractC7661e) {
        C7603l.m1980e(abstractC7661e, "call");
    }

    public void canceled(AbstractC7661e abstractC7661e) {
        C7603l.m1980e(abstractC7661e, "call");
    }

    public void connectEnd(AbstractC7661e abstractC7661e, InetSocketAddress inetSocketAddress, Proxy proxy, EnumC7641b0 enumC7641b0) {
        C7603l.m1980e(abstractC7661e, "call");
        C7603l.m1980e(inetSocketAddress, "inetSocketAddress");
        C7603l.m1980e(proxy, IOptionConstant.proxy);
    }

    public void connectFailed(AbstractC7661e abstractC7661e, InetSocketAddress inetSocketAddress, Proxy proxy, EnumC7641b0 enumC7641b0, IOException iOException) {
        C7603l.m1980e(abstractC7661e, "call");
        C7603l.m1980e(inetSocketAddress, "inetSocketAddress");
        C7603l.m1980e(proxy, IOptionConstant.proxy);
        C7603l.m1980e(iOException, "ioe");
    }

    public void connectStart(AbstractC7661e abstractC7661e, InetSocketAddress inetSocketAddress, Proxy proxy) {
        C7603l.m1980e(abstractC7661e, "call");
        C7603l.m1980e(inetSocketAddress, "inetSocketAddress");
        C7603l.m1980e(proxy, IOptionConstant.proxy);
    }

    public void connectionAcquired(AbstractC7661e abstractC7661e, AbstractC7683j abstractC7683j) {
        C7603l.m1980e(abstractC7661e, "call");
        C7603l.m1980e(abstractC7683j, "connection");
    }

    public void connectionReleased(AbstractC7661e abstractC7661e, AbstractC7683j abstractC7683j) {
        C7603l.m1980e(abstractC7661e, "call");
        C7603l.m1980e(abstractC7683j, "connection");
    }

    public void dnsEnd(AbstractC7661e abstractC7661e, String str, List<InetAddress> list) {
        C7603l.m1980e(abstractC7661e, "call");
        C7603l.m1980e(str, "domainName");
        C7603l.m1980e(list, "inetAddressList");
    }

    public void dnsStart(AbstractC7661e abstractC7661e, String str) {
        C7603l.m1980e(abstractC7661e, "call");
        C7603l.m1980e(str, "domainName");
    }

    public void proxySelectEnd(AbstractC7661e abstractC7661e, C7917w c7917w, List<Proxy> list) {
        C7603l.m1980e(abstractC7661e, "call");
        C7603l.m1980e(c7917w, IjkMediaPlayer.OnNativeInvokeListener.ARG_URL);
        C7603l.m1980e(list, "proxies");
    }

    public void proxySelectStart(AbstractC7661e abstractC7661e, C7917w c7917w) {
        C7603l.m1980e(abstractC7661e, "call");
        C7603l.m1980e(c7917w, IjkMediaPlayer.OnNativeInvokeListener.ARG_URL);
    }

    public void requestBodyEnd(AbstractC7661e abstractC7661e, long j) {
        C7603l.m1980e(abstractC7661e, "call");
    }

    public void requestBodyStart(AbstractC7661e abstractC7661e) {
        C7603l.m1980e(abstractC7661e, "call");
    }

    public void requestFailed(AbstractC7661e abstractC7661e, IOException iOException) {
        C7603l.m1980e(abstractC7661e, "call");
        C7603l.m1980e(iOException, "ioe");
    }

    public void requestHeadersEnd(AbstractC7661e abstractC7661e, C7651c0 c7651c0) {
        C7603l.m1980e(abstractC7661e, "call");
        C7603l.m1980e(c7651c0, "request");
    }

    public void requestHeadersStart(AbstractC7661e abstractC7661e) {
        C7603l.m1980e(abstractC7661e, "call");
    }

    public void responseBodyEnd(AbstractC7661e abstractC7661e, long j) {
        C7603l.m1980e(abstractC7661e, "call");
    }

    public void responseBodyStart(AbstractC7661e abstractC7661e) {
        C7603l.m1980e(abstractC7661e, "call");
    }

    public void responseFailed(AbstractC7661e abstractC7661e, IOException iOException) {
        C7603l.m1980e(abstractC7661e, "call");
        C7603l.m1980e(iOException, "ioe");
    }

    public void responseHeadersEnd(AbstractC7661e abstractC7661e, C7663e0 c7663e0) {
        C7603l.m1980e(abstractC7661e, "call");
        C7603l.m1980e(c7663e0, "response");
    }

    public void responseHeadersStart(AbstractC7661e abstractC7661e) {
        C7603l.m1980e(abstractC7661e, "call");
    }

    public void satisfactionFailure(AbstractC7661e abstractC7661e, C7663e0 c7663e0) {
        C7603l.m1980e(abstractC7661e, "call");
        C7603l.m1980e(c7663e0, "response");
    }

    public void secureConnectEnd(AbstractC7661e abstractC7661e, C7909u c7909u) {
        C7603l.m1980e(abstractC7661e, "call");
    }

    public void secureConnectStart(AbstractC7661e abstractC7661e) {
        C7603l.m1980e(abstractC7661e, "call");
    }
}
