package p448h;

import com.arialyy.aria.core.inf.IOptionConstant;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.util.List;
import p423f.p437x.p439c.C7229g;
import p423f.p437x.p439c.C7234l;
import p485tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* renamed from: h.s */
/* loaded from: classes2.dex */
public abstract class AbstractC7511s {
    public static final C7513b Companion = new C7513b(null);
    public static final AbstractC7511s NONE = new C7512a();

    /* renamed from: h.s$a */
    /* loaded from: classes2.dex */
    public static final class C7512a extends AbstractC7511s {
        C7512a() {
        }
    }

    /* renamed from: h.s$b */
    /* loaded from: classes2.dex */
    public static final class C7513b {
        private C7513b() {
        }

        public /* synthetic */ C7513b(C7229g c7229g) {
            this();
        }
    }

    /* renamed from: h.s$c */
    /* loaded from: classes2.dex */
    public interface AbstractC7514c {
        AbstractC7511s create(AbstractC7291e abstractC7291e);
    }

    public void cacheConditionalHit(AbstractC7291e abstractC7291e, C7293e0 c7293e0) {
        C7234l.m30617e(abstractC7291e, "call");
        C7234l.m30617e(c7293e0, "cachedResponse");
    }

    public void cacheHit(AbstractC7291e abstractC7291e, C7293e0 c7293e0) {
        C7234l.m30617e(abstractC7291e, "call");
        C7234l.m30617e(c7293e0, "response");
    }

    public void cacheMiss(AbstractC7291e abstractC7291e) {
        C7234l.m30617e(abstractC7291e, "call");
    }

    public void callEnd(AbstractC7291e abstractC7291e) {
        C7234l.m30617e(abstractC7291e, "call");
    }

    public void callFailed(AbstractC7291e abstractC7291e, IOException iOException) {
        C7234l.m30617e(abstractC7291e, "call");
        C7234l.m30617e(iOException, "ioe");
    }

    public void callStart(AbstractC7291e abstractC7291e) {
        C7234l.m30617e(abstractC7291e, "call");
    }

    public void canceled(AbstractC7291e abstractC7291e) {
        C7234l.m30617e(abstractC7291e, "call");
    }

    public void connectEnd(AbstractC7291e abstractC7291e, InetSocketAddress inetSocketAddress, Proxy proxy, EnumC7271b0 enumC7271b0) {
        C7234l.m30617e(abstractC7291e, "call");
        C7234l.m30617e(inetSocketAddress, "inetSocketAddress");
        C7234l.m30617e(proxy, IOptionConstant.proxy);
    }

    public void connectFailed(AbstractC7291e abstractC7291e, InetSocketAddress inetSocketAddress, Proxy proxy, EnumC7271b0 enumC7271b0, IOException iOException) {
        C7234l.m30617e(abstractC7291e, "call");
        C7234l.m30617e(inetSocketAddress, "inetSocketAddress");
        C7234l.m30617e(proxy, IOptionConstant.proxy);
        C7234l.m30617e(iOException, "ioe");
    }

    public void connectStart(AbstractC7291e abstractC7291e, InetSocketAddress inetSocketAddress, Proxy proxy) {
        C7234l.m30617e(abstractC7291e, "call");
        C7234l.m30617e(inetSocketAddress, "inetSocketAddress");
        C7234l.m30617e(proxy, IOptionConstant.proxy);
    }

    public void connectionAcquired(AbstractC7291e abstractC7291e, AbstractC7495j abstractC7495j) {
        C7234l.m30617e(abstractC7291e, "call");
        C7234l.m30617e(abstractC7495j, "connection");
    }

    public void connectionReleased(AbstractC7291e abstractC7291e, AbstractC7495j abstractC7495j) {
        C7234l.m30617e(abstractC7291e, "call");
        C7234l.m30617e(abstractC7495j, "connection");
    }

    public void dnsEnd(AbstractC7291e abstractC7291e, String str, List<InetAddress> list) {
        C7234l.m30617e(abstractC7291e, "call");
        C7234l.m30617e(str, "domainName");
        C7234l.m30617e(list, "inetAddressList");
    }

    public void dnsStart(AbstractC7291e abstractC7291e, String str) {
        C7234l.m30617e(abstractC7291e, "call");
        C7234l.m30617e(str, "domainName");
    }

    public void proxySelectEnd(AbstractC7291e abstractC7291e, C7526w c7526w, List<Proxy> list) {
        C7234l.m30617e(abstractC7291e, "call");
        C7234l.m30617e(c7526w, IjkMediaPlayer.OnNativeInvokeListener.ARG_URL);
        C7234l.m30617e(list, "proxies");
    }

    public void proxySelectStart(AbstractC7291e abstractC7291e, C7526w c7526w) {
        C7234l.m30617e(abstractC7291e, "call");
        C7234l.m30617e(c7526w, IjkMediaPlayer.OnNativeInvokeListener.ARG_URL);
    }

    public void requestBodyEnd(AbstractC7291e abstractC7291e, long j) {
        C7234l.m30617e(abstractC7291e, "call");
    }

    public void requestBodyStart(AbstractC7291e abstractC7291e) {
        C7234l.m30617e(abstractC7291e, "call");
    }

    public void requestFailed(AbstractC7291e abstractC7291e, IOException iOException) {
        C7234l.m30617e(abstractC7291e, "call");
        C7234l.m30617e(iOException, "ioe");
    }

    public void requestHeadersEnd(AbstractC7291e abstractC7291e, C7281c0 c7281c0) {
        C7234l.m30617e(abstractC7291e, "call");
        C7234l.m30617e(c7281c0, "request");
    }

    public void requestHeadersStart(AbstractC7291e abstractC7291e) {
        C7234l.m30617e(abstractC7291e, "call");
    }

    public void responseBodyEnd(AbstractC7291e abstractC7291e, long j) {
        C7234l.m30617e(abstractC7291e, "call");
    }

    public void responseBodyStart(AbstractC7291e abstractC7291e) {
        C7234l.m30617e(abstractC7291e, "call");
    }

    public void responseFailed(AbstractC7291e abstractC7291e, IOException iOException) {
        C7234l.m30617e(abstractC7291e, "call");
        C7234l.m30617e(iOException, "ioe");
    }

    public void responseHeadersEnd(AbstractC7291e abstractC7291e, C7293e0 c7293e0) {
        C7234l.m30617e(abstractC7291e, "call");
        C7234l.m30617e(c7293e0, "response");
    }

    public void responseHeadersStart(AbstractC7291e abstractC7291e) {
        C7234l.m30617e(abstractC7291e, "call");
    }

    public void satisfactionFailure(AbstractC7291e abstractC7291e, C7293e0 c7293e0) {
        C7234l.m30617e(abstractC7291e, "call");
        C7234l.m30617e(c7293e0, "response");
    }

    public void secureConnectEnd(AbstractC7291e abstractC7291e, C7518u c7518u) {
        C7234l.m30617e(abstractC7291e, "call");
    }

    public void secureConnectStart(AbstractC7291e abstractC7291e) {
        C7234l.m30617e(abstractC7291e, "call");
    }
}
