package p446h;

import com.arialyy.aria.core.inf.IOptionConstant;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.util.List;
import p421f.p435x.p437c.C7256g;
import p421f.p435x.p437c.C7261l;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* renamed from: h.s */
/* loaded from: classes2.dex */
public abstract class AbstractC7538s {
    public static final C7540b Companion = new C7540b(null);
    public static final AbstractC7538s NONE = new C7539a();

    /* renamed from: h.s$a */
    /* loaded from: classes2.dex */
    public static final class C7539a extends AbstractC7538s {
        C7539a() {
        }
    }

    /* renamed from: h.s$b */
    /* loaded from: classes2.dex */
    public static final class C7540b {
        private C7540b() {
        }

        public /* synthetic */ C7540b(C7256g c7256g) {
            this();
        }
    }

    /* renamed from: h.s$c */
    /* loaded from: classes2.dex */
    public interface AbstractC7541c {
        AbstractC7538s create(AbstractC7318e abstractC7318e);
    }

    public void cacheConditionalHit(AbstractC7318e abstractC7318e, C7320e0 c7320e0) {
        C7261l.m1863e(abstractC7318e, "call");
        C7261l.m1863e(c7320e0, "cachedResponse");
    }

    public void cacheHit(AbstractC7318e abstractC7318e, C7320e0 c7320e0) {
        C7261l.m1863e(abstractC7318e, "call");
        C7261l.m1863e(c7320e0, "response");
    }

    public void cacheMiss(AbstractC7318e abstractC7318e) {
        C7261l.m1863e(abstractC7318e, "call");
    }

    public void callEnd(AbstractC7318e abstractC7318e) {
        C7261l.m1863e(abstractC7318e, "call");
    }

    public void callFailed(AbstractC7318e abstractC7318e, IOException iOException) {
        C7261l.m1863e(abstractC7318e, "call");
        C7261l.m1863e(iOException, "ioe");
    }

    public void callStart(AbstractC7318e abstractC7318e) {
        C7261l.m1863e(abstractC7318e, "call");
    }

    public void canceled(AbstractC7318e abstractC7318e) {
        C7261l.m1863e(abstractC7318e, "call");
    }

    public void connectEnd(AbstractC7318e abstractC7318e, InetSocketAddress inetSocketAddress, Proxy proxy, EnumC7298b0 enumC7298b0) {
        C7261l.m1863e(abstractC7318e, "call");
        C7261l.m1863e(inetSocketAddress, "inetSocketAddress");
        C7261l.m1863e(proxy, IOptionConstant.proxy);
    }

    public void connectFailed(AbstractC7318e abstractC7318e, InetSocketAddress inetSocketAddress, Proxy proxy, EnumC7298b0 enumC7298b0, IOException iOException) {
        C7261l.m1863e(abstractC7318e, "call");
        C7261l.m1863e(inetSocketAddress, "inetSocketAddress");
        C7261l.m1863e(proxy, IOptionConstant.proxy);
        C7261l.m1863e(iOException, "ioe");
    }

    public void connectStart(AbstractC7318e abstractC7318e, InetSocketAddress inetSocketAddress, Proxy proxy) {
        C7261l.m1863e(abstractC7318e, "call");
        C7261l.m1863e(inetSocketAddress, "inetSocketAddress");
        C7261l.m1863e(proxy, IOptionConstant.proxy);
    }

    public void connectionAcquired(AbstractC7318e abstractC7318e, AbstractC7522j abstractC7522j) {
        C7261l.m1863e(abstractC7318e, "call");
        C7261l.m1863e(abstractC7522j, "connection");
    }

    public void connectionReleased(AbstractC7318e abstractC7318e, AbstractC7522j abstractC7522j) {
        C7261l.m1863e(abstractC7318e, "call");
        C7261l.m1863e(abstractC7522j, "connection");
    }

    public void dnsEnd(AbstractC7318e abstractC7318e, String str, List<InetAddress> list) {
        C7261l.m1863e(abstractC7318e, "call");
        C7261l.m1863e(str, "domainName");
        C7261l.m1863e(list, "inetAddressList");
    }

    public void dnsStart(AbstractC7318e abstractC7318e, String str) {
        C7261l.m1863e(abstractC7318e, "call");
        C7261l.m1863e(str, "domainName");
    }

    public void proxySelectEnd(AbstractC7318e abstractC7318e, C7553w c7553w, List<Proxy> list) {
        C7261l.m1863e(abstractC7318e, "call");
        C7261l.m1863e(c7553w, IjkMediaPlayer.OnNativeInvokeListener.ARG_URL);
        C7261l.m1863e(list, "proxies");
    }

    public void proxySelectStart(AbstractC7318e abstractC7318e, C7553w c7553w) {
        C7261l.m1863e(abstractC7318e, "call");
        C7261l.m1863e(c7553w, IjkMediaPlayer.OnNativeInvokeListener.ARG_URL);
    }

    public void requestBodyEnd(AbstractC7318e abstractC7318e, long j) {
        C7261l.m1863e(abstractC7318e, "call");
    }

    public void requestBodyStart(AbstractC7318e abstractC7318e) {
        C7261l.m1863e(abstractC7318e, "call");
    }

    public void requestFailed(AbstractC7318e abstractC7318e, IOException iOException) {
        C7261l.m1863e(abstractC7318e, "call");
        C7261l.m1863e(iOException, "ioe");
    }

    public void requestHeadersEnd(AbstractC7318e abstractC7318e, C7308c0 c7308c0) {
        C7261l.m1863e(abstractC7318e, "call");
        C7261l.m1863e(c7308c0, "request");
    }

    public void requestHeadersStart(AbstractC7318e abstractC7318e) {
        C7261l.m1863e(abstractC7318e, "call");
    }

    public void responseBodyEnd(AbstractC7318e abstractC7318e, long j) {
        C7261l.m1863e(abstractC7318e, "call");
    }

    public void responseBodyStart(AbstractC7318e abstractC7318e) {
        C7261l.m1863e(abstractC7318e, "call");
    }

    public void responseFailed(AbstractC7318e abstractC7318e, IOException iOException) {
        C7261l.m1863e(abstractC7318e, "call");
        C7261l.m1863e(iOException, "ioe");
    }

    public void responseHeadersEnd(AbstractC7318e abstractC7318e, C7320e0 c7320e0) {
        C7261l.m1863e(abstractC7318e, "call");
        C7261l.m1863e(c7320e0, "response");
    }

    public void responseHeadersStart(AbstractC7318e abstractC7318e) {
        C7261l.m1863e(abstractC7318e, "call");
    }

    public void satisfactionFailure(AbstractC7318e abstractC7318e, C7320e0 c7320e0) {
        C7261l.m1863e(abstractC7318e, "call");
        C7261l.m1863e(c7320e0, "response");
    }

    public void secureConnectEnd(AbstractC7318e abstractC7318e, C7545u c7545u) {
        C7261l.m1863e(abstractC7318e, "call");
    }

    public void secureConnectStart(AbstractC7318e abstractC7318e) {
        C7261l.m1863e(abstractC7318e, "call");
    }
}
