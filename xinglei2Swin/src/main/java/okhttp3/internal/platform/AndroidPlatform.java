package okhttp3.internal.platform;

import android.os.Build.VERSION;
import com.seven.movie.commonsdk.core.EventBusHub.RED;
import com.seven.movie.commonservice.api.ApiConstant.PHONE;
import java.io.IOException;
import java.lang.reflect.Method;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Protocol;
import okhttp3.internal.platform.android.CloseGuard;
import okhttp3.internal.platform.android.ConscryptSocketAdapter;
import okhttp3.internal.platform.android.DeferredSocketAdapter;
import okhttp3.internal.platform.android.SocketAdapter;
import okhttp3.internal.platform.android.StandardAndroidSocketAdapter;
import okhttp3.internal.platform.android.UtilKt;
import okhttp3.internal.tls.CertificateChainCleaner;
import okhttp3.internal.tls.TrustRootIndex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 22\u00020\u0001:\u0003123B\u0005¢\u0006\u0002\u0010\u0002J$\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\n\u0010\f\u001a\u0006\u0012\u0002\b\u00030\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J$\u0010\u0010\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\n\u0010\f\u001a\u0006\u0012\u0002\b\u00030\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J(\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001c0\u0006H\u0016J \u0010\u001d\u001a\u00020\u00182\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#H\u0016J\u0012\u0010$\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J\u0012\u0010%\u001a\u0004\u0018\u00010\u000f2\u0006\u0010&\u001a\u00020\u000bH\u0016J\u0010\u0010'\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\"\u0010(\u001a\u00020\u00182\u0006\u0010)\u001a\u00020#2\u0006\u0010*\u001a\u00020\u000b2\b\u0010+\u001a\u0004\u0018\u00010,H\u0016J\u001a\u0010-\u001a\u00020\u00182\u0006\u0010*\u001a\u00020\u000b2\b\u0010.\u001a\u0004\u0018\u00010\u000fH\u0016J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0006\u0010/\u001a\u000200H\u0014R\u000e\u0010\u0003\u001a\u00020\u0004X\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0004¢\u0006\u0002\n\u0000¨\u00064"}, d2 = {"Lokhttp3/internal/platform/AndroidPlatform;", "Lokhttp3/internal/platform/Platform;", "()V", "closeGuard", "Lokhttp3/internal/platform/android/CloseGuard;", "socketAdapters", "", "Lokhttp3/internal/platform/android/SocketAdapter;", "api23IsCleartextTrafficPermitted", "", "hostname", "", "networkPolicyClass", "Ljava/lang/Class;", "networkSecurityPolicy", "", "api24IsCleartextTrafficPermitted", "buildCertificateChainCleaner", "Lokhttp3/internal/tls/CertificateChainCleaner;", "trustManager", "Ljavax/net/ssl/X509TrustManager;", "buildTrustRootIndex", "Lokhttp3/internal/tls/TrustRootIndex;", "configureTlsExtensions", "", "sslSocket", "Ljavax/net/ssl/SSLSocket;", "protocols", "Lokhttp3/Protocol;", "connectSocket", "socket", "Ljava/net/Socket;", "address", "Ljava/net/InetSocketAddress;", "connectTimeout", "", "getSelectedProtocol", "getStackTraceForCloseable", "closer", "isCleartextTrafficPermitted", "log", "level", "message", "t", "", "logCloseableLeak", "stackTrace", "sslSocketFactory", "Ljavax/net/ssl/SSLSocketFactory;", "AndroidCertificateChainCleaner", "Companion", "CustomTrustRootIndex", "okhttp"}, k = 1, mv = {1, 1, 15})
public final class AndroidPlatform extends Platform {
    public static final Companion Companion = new Companion();
    private static final boolean isSupported;
    private final CloseGuard closeGuard;
    private final List<SocketAdapter> socketAdapters;

    @Metadata(bv = {1, 0, 3}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J$\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003H\u0002J\b\u0010\u0010\u001a\u00020\u0011H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lokhttp3/internal/platform/AndroidPlatform$AndroidCertificateChainCleaner;", "Lokhttp3/internal/tls/CertificateChainCleaner;", "x509TrustManagerExtensions", "", "checkServerTrusted", "Ljava/lang/reflect/Method;", "(Ljava/lang/Object;Ljava/lang/reflect/Method;)V", "clean", "", "Ljava/security/cert/Certificate;", "chain", "hostname", "", "equals", "", "other", "hashCode", "", "okhttp"}, k = 1, mv = {1, 1, 15})
    public static final class AndroidCertificateChainCleaner extends CertificateChainCleaner {
        private final Method checkServerTrusted;
        private final Object x509TrustManagerExtensions;

        public int hashCode() {
            return 0;
        }

        public AndroidCertificateChainCleaner(@NotNull Object obj, @NotNull Method method) {
            Intrinsics.checkParameterIsNotNull(obj, "x509TrustManagerExtensions");
            Intrinsics.checkParameterIsNotNull(method, "checkServerTrusted");
            this.x509TrustManagerExtensions = obj;
            this.checkServerTrusted = method;
        }

        public boolean equals(@Nullable Object obj) {
            return obj instanceof AndroidCertificateChainCleaner;
        }

        @NotNull
        public List<Certificate> clean(@NotNull List<? extends Certificate> list, @NotNull String str) throws SSLPeerUnverifiedException {
            Intrinsics.checkParameterIsNotNull(list, "chain");
            Intrinsics.checkParameterIsNotNull(str, "hostname");
            try {
                list = list.toArray(new X509Certificate[0]);
                if (list != null) {
                    X509Certificate[] x509CertificateArr = (X509Certificate[]) list;
                    list = this.checkServerTrusted.invoke(this.x509TrustManagerExtensions, new Object[]{x509CertificateArr, "RSA", str});
                    if (list != null) {
                        return list;
                    }
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.List<java.security.cert.Certificate>");
                }
                throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
            } catch (List<? extends Certificate> list2) {
                str = new SSLPeerUnverifiedException(list2.getMessage());
                str.initCause(list2);
                throw str;
            } catch (List<? extends Certificate> list22) {
                throw new AssertionError(list22);
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0003\u0010\u0005¨\u0006\b"}, d2 = {"Lokhttp3/internal/platform/AndroidPlatform$Companion;", "", "()V", "isSupported", "", "()Z", "buildIfSupported", "Lokhttp3/internal/platform/Platform;", "okhttp"}, k = 1, mv = {1, 1, 15})
    public static final class Companion {
        private Companion() {
        }

        public final boolean isSupported() {
            return AndroidPlatform.isSupported;
        }

        @Nullable
        public final Platform buildIfSupported() {
            return isSupported() ? new AndroidPlatform() : null;
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u0007\u001a\u00020\u0003HÂ\u0003J\t\u0010\b\u001a\u00020\u0005HÂ\u0003J\u001d\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u000e\u0010\u0004\u001a\u00020\u0005X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lokhttp3/internal/platform/AndroidPlatform$CustomTrustRootIndex;", "Lokhttp3/internal/tls/TrustRootIndex;", "trustManager", "Ljavax/net/ssl/X509TrustManager;", "findByIssuerAndSignatureMethod", "Ljava/lang/reflect/Method;", "(Ljavax/net/ssl/X509TrustManager;Ljava/lang/reflect/Method;)V", "component1", "component2", "copy", "equals", "", "other", "", "findByIssuerAndSignature", "Ljava/security/cert/X509Certificate;", "cert", "hashCode", "", "toString", "", "okhttp"}, k = 1, mv = {1, 1, 15})
    public static final class CustomTrustRootIndex implements TrustRootIndex {
        private final Method findByIssuerAndSignatureMethod;
        private final X509TrustManager trustManager;

        private final X509TrustManager component1() {
            return this.trustManager;
        }

        private final Method component2() {
            return this.findByIssuerAndSignatureMethod;
        }

        public static /* synthetic */ CustomTrustRootIndex copy$default(CustomTrustRootIndex customTrustRootIndex, X509TrustManager x509TrustManager, Method method, int i, Object obj) {
            if ((i & 1) != 0) {
                x509TrustManager = customTrustRootIndex.trustManager;
            }
            if ((i & 2) != 0) {
                method = customTrustRootIndex.findByIssuerAndSignatureMethod;
            }
            return customTrustRootIndex.copy(x509TrustManager, method);
        }

        @NotNull
        public final CustomTrustRootIndex copy(@NotNull X509TrustManager x509TrustManager, @NotNull Method method) {
            Intrinsics.checkParameterIsNotNull(x509TrustManager, "trustManager");
            Intrinsics.checkParameterIsNotNull(method, "findByIssuerAndSignatureMethod");
            return new CustomTrustRootIndex(x509TrustManager, method);
        }

        public boolean equals(@Nullable Object obj) {
            if (this != obj) {
                if (obj instanceof CustomTrustRootIndex) {
                    CustomTrustRootIndex customTrustRootIndex = (CustomTrustRootIndex) obj;
                    if (Intrinsics.areEqual(this.trustManager, customTrustRootIndex.trustManager) && Intrinsics.areEqual(this.findByIssuerAndSignatureMethod, customTrustRootIndex.findByIssuerAndSignatureMethod)) {
                    }
                }
                return false;
            }
            return true;
        }

        public int hashCode() {
            X509TrustManager x509TrustManager = this.trustManager;
            int i = 0;
            int hashCode = (x509TrustManager != null ? x509TrustManager.hashCode() : 0) * 31;
            Method method = this.findByIssuerAndSignatureMethod;
            if (method != null) {
                i = method.hashCode();
            }
            return hashCode + i;
        }

        @NotNull
        public String toString() {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("CustomTrustRootIndex(trustManager=");
            stringBuilder.append(this.trustManager);
            stringBuilder.append(", findByIssuerAndSignatureMethod=");
            stringBuilder.append(this.findByIssuerAndSignatureMethod);
            stringBuilder.append(")");
            return stringBuilder.toString();
        }

        public CustomTrustRootIndex(@NotNull X509TrustManager x509TrustManager, @NotNull Method method) {
            Intrinsics.checkParameterIsNotNull(x509TrustManager, "trustManager");
            Intrinsics.checkParameterIsNotNull(method, "findByIssuerAndSignatureMethod");
            this.trustManager = x509TrustManager;
            this.findByIssuerAndSignatureMethod = method;
        }

        @org.jetbrains.annotations.Nullable
        public java.security.cert.X509Certificate findByIssuerAndSignature(@org.jetbrains.annotations.NotNull java.security.cert.X509Certificate r5) {
            /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
            /*
            r4 = this;
            r0 = "cert";
            kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(r5, r0);
            r0 = r4.findByIssuerAndSignatureMethod;	 Catch:{ IllegalAccessException -> 0x0026, InvocationTargetException -> 0x0024 }
            r1 = r4.trustManager;	 Catch:{ IllegalAccessException -> 0x0026, InvocationTargetException -> 0x0024 }
            r2 = 1;	 Catch:{ IllegalAccessException -> 0x0026, InvocationTargetException -> 0x0024 }
            r2 = new java.lang.Object[r2];	 Catch:{ IllegalAccessException -> 0x0026, InvocationTargetException -> 0x0024 }
            r3 = 0;	 Catch:{ IllegalAccessException -> 0x0026, InvocationTargetException -> 0x0024 }
            r2[r3] = r5;	 Catch:{ IllegalAccessException -> 0x0026, InvocationTargetException -> 0x0024 }
            r5 = r0.invoke(r1, r2);	 Catch:{ IllegalAccessException -> 0x0026, InvocationTargetException -> 0x0024 }
            if (r5 == 0) goto L_0x001c;	 Catch:{ IllegalAccessException -> 0x0026, InvocationTargetException -> 0x0024 }
        L_0x0015:
            r5 = (java.security.cert.TrustAnchor) r5;	 Catch:{ IllegalAccessException -> 0x0026, InvocationTargetException -> 0x0024 }
            r5 = r5.getTrustedCert();	 Catch:{ IllegalAccessException -> 0x0026, InvocationTargetException -> 0x0024 }
            goto L_0x0025;	 Catch:{ IllegalAccessException -> 0x0026, InvocationTargetException -> 0x0024 }
        L_0x001c:
            r5 = new kotlin.TypeCastException;	 Catch:{ IllegalAccessException -> 0x0026, InvocationTargetException -> 0x0024 }
            r0 = "null cannot be cast to non-null type java.security.cert.TrustAnchor";	 Catch:{ IllegalAccessException -> 0x0026, InvocationTargetException -> 0x0024 }
            r5.<init>(r0);	 Catch:{ IllegalAccessException -> 0x0026, InvocationTargetException -> 0x0024 }
            throw r5;	 Catch:{ IllegalAccessException -> 0x0026, InvocationTargetException -> 0x0024 }
        L_0x0024:
            r5 = 0;
        L_0x0025:
            return r5;
        L_0x0026:
            r5 = move-exception;
            r0 = new java.lang.AssertionError;
            r1 = "unable to get issues and signature";
            r0.<init>(r1, r5);
            throw r0;
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.platform.AndroidPlatform.CustomTrustRootIndex.findByIssuerAndSignature(java.security.cert.X509Certificate):java.security.cert.X509Certificate");
        }
    }

    public AndroidPlatform() {
        Iterable listOfNotNull = CollectionsKt__CollectionsKt.listOfNotNull(new SocketAdapter[]{okhttp3.internal.platform.android.StandardAndroidSocketAdapter.Companion.buildIfSupported$default(StandardAndroidSocketAdapter.Companion, null, 1, null), ConscryptSocketAdapter.INSTANCE.buildIfSupported(), new DeferredSocketAdapter("com.google.android.gms.org.conscrypt")});
        Object arrayList = new ArrayList();
        for (Object next : listOfNotNull) {
            if (((SocketAdapter) next).isSupported()) {
                arrayList.add(next);
            }
        }
        this.socketAdapters = arrayList;
        this.closeGuard = CloseGuard.Companion.get();
    }

    public void connectSocket(@NotNull Socket socket, @NotNull InetSocketAddress inetSocketAddress, int i) throws IOException {
        Intrinsics.checkParameterIsNotNull(socket, "socket");
        Intrinsics.checkParameterIsNotNull(inetSocketAddress, PHONE.ADDRESS);
        try {
            socket.connect(inetSocketAddress, i);
        } catch (Socket socket2) {
            if (VERSION.SDK_INT == 26) {
                throw new IOException("Exception in connect", socket2);
            }
            throw socket2;
        }
    }

    @Nullable
    protected X509TrustManager trustManager(@NotNull SSLSocketFactory sSLSocketFactory) {
        Intrinsics.checkParameterIsNotNull(sSLSocketFactory, "sslSocketFactory");
        for (Object next : this.socketAdapters) {
            if (((SocketAdapter) next).matchesSocketFactory(sSLSocketFactory)) {
                break;
            }
        }
        Object next2 = null;
        SocketAdapter socketAdapter = (SocketAdapter) next2;
        if (socketAdapter != null) {
            return socketAdapter.trustManager(sSLSocketFactory);
        }
        return null;
    }

    public void configureTlsExtensions(@NotNull SSLSocket sSLSocket, @Nullable String str, @NotNull List<? extends Protocol> list) {
        Intrinsics.checkParameterIsNotNull(sSLSocket, "sslSocket");
        Intrinsics.checkParameterIsNotNull(list, "protocols");
        for (Object next : this.socketAdapters) {
            if (((SocketAdapter) next).matchesSocket(sSLSocket)) {
                break;
            }
        }
        Object next2 = null;
        SocketAdapter socketAdapter = (SocketAdapter) next2;
        if (socketAdapter != null) {
            socketAdapter.configureTlsExtensions(sSLSocket, str, list);
        }
    }

    @Nullable
    public String getSelectedProtocol(@NotNull SSLSocket sSLSocket) {
        Intrinsics.checkParameterIsNotNull(sSLSocket, "sslSocket");
        for (Object next : this.socketAdapters) {
            if (((SocketAdapter) next).matchesSocket(sSLSocket)) {
                break;
            }
        }
        Object next2 = null;
        SocketAdapter socketAdapter = (SocketAdapter) next2;
        return socketAdapter != null ? socketAdapter.getSelectedProtocol(sSLSocket) : null;
    }

    public void log(int i, @NotNull String str, @Nullable Throwable th) {
        Intrinsics.checkParameterIsNotNull(str, RED.MESSAGE);
        UtilKt.androidLog(i, str, th);
    }

    @Nullable
    public Object getStackTraceForCloseable(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "closer");
        return this.closeGuard.createAndOpen(str);
    }

    public void logCloseableLeak(@NotNull String str, @Nullable Object obj) {
        Intrinsics.checkParameterIsNotNull(str, RED.MESSAGE);
        if (this.closeGuard.warnIfOpen(obj) == null) {
            log(5, str, null);
        }
    }

    public boolean isCleartextTrafficPermitted(@org.jetbrains.annotations.NotNull java.lang.String r6) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r5 = this;
        r0 = "unable to determine cleartext support";
        r1 = "hostname";
        kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(r6, r1);
        r1 = "android.security.NetworkSecurityPolicy";	 Catch:{ ClassNotFoundException -> 0x0046, NoSuchMethodException -> 0x0041, IllegalAccessException -> 0x003a, IllegalArgumentException -> 0x0033, InvocationTargetException -> 0x002c }
        r1 = java.lang.Class.forName(r1);	 Catch:{ ClassNotFoundException -> 0x0046, NoSuchMethodException -> 0x0041, IllegalAccessException -> 0x003a, IllegalArgumentException -> 0x0033, InvocationTargetException -> 0x002c }
        r2 = "getInstance";	 Catch:{ ClassNotFoundException -> 0x0046, NoSuchMethodException -> 0x0041, IllegalAccessException -> 0x003a, IllegalArgumentException -> 0x0033, InvocationTargetException -> 0x002c }
        r3 = 0;	 Catch:{ ClassNotFoundException -> 0x0046, NoSuchMethodException -> 0x0041, IllegalAccessException -> 0x003a, IllegalArgumentException -> 0x0033, InvocationTargetException -> 0x002c }
        r4 = new java.lang.Class[r3];	 Catch:{ ClassNotFoundException -> 0x0046, NoSuchMethodException -> 0x0041, IllegalAccessException -> 0x003a, IllegalArgumentException -> 0x0033, InvocationTargetException -> 0x002c }
        r2 = r1.getMethod(r2, r4);	 Catch:{ ClassNotFoundException -> 0x0046, NoSuchMethodException -> 0x0041, IllegalAccessException -> 0x003a, IllegalArgumentException -> 0x0033, InvocationTargetException -> 0x002c }
        r4 = 0;	 Catch:{ ClassNotFoundException -> 0x0046, NoSuchMethodException -> 0x0041, IllegalAccessException -> 0x003a, IllegalArgumentException -> 0x0033, InvocationTargetException -> 0x002c }
        r3 = new java.lang.Object[r3];	 Catch:{ ClassNotFoundException -> 0x0046, NoSuchMethodException -> 0x0041, IllegalAccessException -> 0x003a, IllegalArgumentException -> 0x0033, InvocationTargetException -> 0x002c }
        r2 = r2.invoke(r4, r3);	 Catch:{ ClassNotFoundException -> 0x0046, NoSuchMethodException -> 0x0041, IllegalAccessException -> 0x003a, IllegalArgumentException -> 0x0033, InvocationTargetException -> 0x002c }
        r3 = "networkPolicyClass";	 Catch:{ ClassNotFoundException -> 0x0046, NoSuchMethodException -> 0x0041, IllegalAccessException -> 0x003a, IllegalArgumentException -> 0x0033, InvocationTargetException -> 0x002c }
        kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r1, r3);	 Catch:{ ClassNotFoundException -> 0x0046, NoSuchMethodException -> 0x0041, IllegalAccessException -> 0x003a, IllegalArgumentException -> 0x0033, InvocationTargetException -> 0x002c }
        r3 = "networkSecurityPolicy";	 Catch:{ ClassNotFoundException -> 0x0046, NoSuchMethodException -> 0x0041, IllegalAccessException -> 0x003a, IllegalArgumentException -> 0x0033, InvocationTargetException -> 0x002c }
        kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r2, r3);	 Catch:{ ClassNotFoundException -> 0x0046, NoSuchMethodException -> 0x0041, IllegalAccessException -> 0x003a, IllegalArgumentException -> 0x0033, InvocationTargetException -> 0x002c }
        r6 = r5.api24IsCleartextTrafficPermitted(r6, r1, r2);	 Catch:{ ClassNotFoundException -> 0x0046, NoSuchMethodException -> 0x0041, IllegalAccessException -> 0x003a, IllegalArgumentException -> 0x0033, InvocationTargetException -> 0x002c }
        goto L_0x004a;
    L_0x002c:
        r6 = move-exception;
        r1 = new java.lang.AssertionError;
        r1.<init>(r0, r6);
        throw r1;
    L_0x0033:
        r6 = move-exception;
        r1 = new java.lang.AssertionError;
        r1.<init>(r0, r6);
        throw r1;
    L_0x003a:
        r6 = move-exception;
        r1 = new java.lang.AssertionError;
        r1.<init>(r0, r6);
        throw r1;
    L_0x0041:
        r6 = super.isCleartextTrafficPermitted(r6);
        goto L_0x004a;
    L_0x0046:
        r6 = super.isCleartextTrafficPermitted(r6);
    L_0x004a:
        return r6;
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.platform.AndroidPlatform.isCleartextTrafficPermitted(java.lang.String):boolean");
    }

    private final boolean api24IsCleartextTrafficPermitted(java.lang.String r6, java.lang.Class<?> r7, java.lang.Object r8) throws java.lang.reflect.InvocationTargetException, java.lang.IllegalAccessException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r5 = this;
        r0 = "isCleartextTrafficPermitted";	 Catch:{ NoSuchMethodException -> 0x0027 }
        r1 = 1;	 Catch:{ NoSuchMethodException -> 0x0027 }
        r2 = new java.lang.Class[r1];	 Catch:{ NoSuchMethodException -> 0x0027 }
        r3 = java.lang.String.class;	 Catch:{ NoSuchMethodException -> 0x0027 }
        r4 = 0;	 Catch:{ NoSuchMethodException -> 0x0027 }
        r2[r4] = r3;	 Catch:{ NoSuchMethodException -> 0x0027 }
        r0 = r7.getMethod(r0, r2);	 Catch:{ NoSuchMethodException -> 0x0027 }
        r1 = new java.lang.Object[r1];	 Catch:{ NoSuchMethodException -> 0x0027 }
        r1[r4] = r6;	 Catch:{ NoSuchMethodException -> 0x0027 }
        r0 = r0.invoke(r8, r1);	 Catch:{ NoSuchMethodException -> 0x0027 }
        if (r0 == 0) goto L_0x001f;	 Catch:{ NoSuchMethodException -> 0x0027 }
    L_0x0018:
        r0 = (java.lang.Boolean) r0;	 Catch:{ NoSuchMethodException -> 0x0027 }
        r6 = r0.booleanValue();	 Catch:{ NoSuchMethodException -> 0x0027 }
        goto L_0x002b;	 Catch:{ NoSuchMethodException -> 0x0027 }
    L_0x001f:
        r0 = new kotlin.TypeCastException;	 Catch:{ NoSuchMethodException -> 0x0027 }
        r1 = "null cannot be cast to non-null type kotlin.Boolean";	 Catch:{ NoSuchMethodException -> 0x0027 }
        r0.<init>(r1);	 Catch:{ NoSuchMethodException -> 0x0027 }
        throw r0;	 Catch:{ NoSuchMethodException -> 0x0027 }
    L_0x0027:
        r6 = r5.api23IsCleartextTrafficPermitted(r6, r7, r8);
    L_0x002b:
        return r6;
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.platform.AndroidPlatform.api24IsCleartextTrafficPermitted(java.lang.String, java.lang.Class, java.lang.Object):boolean");
    }

    private final boolean api23IsCleartextTrafficPermitted(java.lang.String r4, java.lang.Class<?> r5, java.lang.Object r6) throws java.lang.reflect.InvocationTargetException, java.lang.IllegalAccessException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r3 = this;
        r0 = "isCleartextTrafficPermitted";	 Catch:{ NoSuchMethodException -> 0x0020 }
        r1 = 0;	 Catch:{ NoSuchMethodException -> 0x0020 }
        r2 = new java.lang.Class[r1];	 Catch:{ NoSuchMethodException -> 0x0020 }
        r5 = r5.getMethod(r0, r2);	 Catch:{ NoSuchMethodException -> 0x0020 }
        r0 = new java.lang.Object[r1];	 Catch:{ NoSuchMethodException -> 0x0020 }
        r5 = r5.invoke(r6, r0);	 Catch:{ NoSuchMethodException -> 0x0020 }
        if (r5 == 0) goto L_0x0018;	 Catch:{ NoSuchMethodException -> 0x0020 }
    L_0x0011:
        r5 = (java.lang.Boolean) r5;	 Catch:{ NoSuchMethodException -> 0x0020 }
        r4 = r5.booleanValue();	 Catch:{ NoSuchMethodException -> 0x0020 }
        goto L_0x0024;	 Catch:{ NoSuchMethodException -> 0x0020 }
    L_0x0018:
        r5 = new kotlin.TypeCastException;	 Catch:{ NoSuchMethodException -> 0x0020 }
        r6 = "null cannot be cast to non-null type kotlin.Boolean";	 Catch:{ NoSuchMethodException -> 0x0020 }
        r5.<init>(r6);	 Catch:{ NoSuchMethodException -> 0x0020 }
        throw r5;	 Catch:{ NoSuchMethodException -> 0x0020 }
    L_0x0020:
        r4 = super.isCleartextTrafficPermitted(r4);
    L_0x0024:
        return r4;
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.platform.AndroidPlatform.api23IsCleartextTrafficPermitted(java.lang.String, java.lang.Class, java.lang.Object):boolean");
    }

    @org.jetbrains.annotations.NotNull
    public okhttp3.internal.tls.CertificateChainCleaner buildCertificateChainCleaner(@org.jetbrains.annotations.NotNull javax.net.ssl.X509TrustManager r8) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r7 = this;
        r0 = "checkServerTrusted";
        r1 = "trustManager";
        kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(r8, r1);
        r1 = "android.net.http.X509TrustManagerExtensions";	 Catch:{ Exception -> 0x0043 }
        r1 = java.lang.Class.forName(r1);	 Catch:{ Exception -> 0x0043 }
        r2 = 1;	 Catch:{ Exception -> 0x0043 }
        r3 = new java.lang.Class[r2];	 Catch:{ Exception -> 0x0043 }
        r4 = javax.net.ssl.X509TrustManager.class;	 Catch:{ Exception -> 0x0043 }
        r5 = 0;	 Catch:{ Exception -> 0x0043 }
        r3[r5] = r4;	 Catch:{ Exception -> 0x0043 }
        r3 = r1.getConstructor(r3);	 Catch:{ Exception -> 0x0043 }
        r4 = new java.lang.Object[r2];	 Catch:{ Exception -> 0x0043 }
        r4[r5] = r8;	 Catch:{ Exception -> 0x0043 }
        r3 = r3.newInstance(r4);	 Catch:{ Exception -> 0x0043 }
        r4 = 3;	 Catch:{ Exception -> 0x0043 }
        r4 = new java.lang.Class[r4];	 Catch:{ Exception -> 0x0043 }
        r6 = java.security.cert.X509Certificate[].class;	 Catch:{ Exception -> 0x0043 }
        r4[r5] = r6;	 Catch:{ Exception -> 0x0043 }
        r5 = java.lang.String.class;	 Catch:{ Exception -> 0x0043 }
        r4[r2] = r5;	 Catch:{ Exception -> 0x0043 }
        r2 = 2;	 Catch:{ Exception -> 0x0043 }
        r5 = java.lang.String.class;	 Catch:{ Exception -> 0x0043 }
        r4[r2] = r5;	 Catch:{ Exception -> 0x0043 }
        r1 = r1.getMethod(r0, r4);	 Catch:{ Exception -> 0x0043 }
        r2 = new okhttp3.internal.platform.AndroidPlatform$AndroidCertificateChainCleaner;	 Catch:{ Exception -> 0x0043 }
        r4 = "extensions";	 Catch:{ Exception -> 0x0043 }
        kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r3, r4);	 Catch:{ Exception -> 0x0043 }
        kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r1, r0);	 Catch:{ Exception -> 0x0043 }
        r2.<init>(r3, r1);	 Catch:{ Exception -> 0x0043 }
        goto L_0x0047;
    L_0x0043:
        r2 = super.buildCertificateChainCleaner(r8);
    L_0x0047:
        return r2;
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.platform.AndroidPlatform.buildCertificateChainCleaner(javax.net.ssl.X509TrustManager):okhttp3.internal.tls.CertificateChainCleaner");
    }

    @org.jetbrains.annotations.NotNull
    public okhttp3.internal.tls.TrustRootIndex buildTrustRootIndex(@org.jetbrains.annotations.NotNull javax.net.ssl.X509TrustManager r7) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r6 = this;
        r0 = "trustManager";
        kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(r7, r0);
        r0 = r7.getClass();	 Catch:{ NoSuchMethodException -> 0x0025 }
        r1 = "findTrustAnchorByIssuerAndSignature";	 Catch:{ NoSuchMethodException -> 0x0025 }
        r2 = 1;	 Catch:{ NoSuchMethodException -> 0x0025 }
        r3 = new java.lang.Class[r2];	 Catch:{ NoSuchMethodException -> 0x0025 }
        r4 = 0;	 Catch:{ NoSuchMethodException -> 0x0025 }
        r5 = java.security.cert.X509Certificate.class;	 Catch:{ NoSuchMethodException -> 0x0025 }
        r3[r4] = r5;	 Catch:{ NoSuchMethodException -> 0x0025 }
        r0 = r0.getDeclaredMethod(r1, r3);	 Catch:{ NoSuchMethodException -> 0x0025 }
        r1 = "method";	 Catch:{ NoSuchMethodException -> 0x0025 }
        kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r0, r1);	 Catch:{ NoSuchMethodException -> 0x0025 }
        r0.setAccessible(r2);	 Catch:{ NoSuchMethodException -> 0x0025 }
        r1 = new okhttp3.internal.platform.AndroidPlatform$CustomTrustRootIndex;	 Catch:{ NoSuchMethodException -> 0x0025 }
        r1.<init>(r7, r0);	 Catch:{ NoSuchMethodException -> 0x0025 }
        goto L_0x0029;
    L_0x0025:
        r1 = super.buildTrustRootIndex(r7);
    L_0x0029:
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.platform.AndroidPlatform.buildTrustRootIndex(javax.net.ssl.X509TrustManager):okhttp3.internal.tls.TrustRootIndex");
    }

    static {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = new okhttp3.internal.platform.AndroidPlatform$Companion;
        r1 = 0;
        r0.<init>();
        Companion = r0;
        r0 = 1;
        r1 = 0;
        r2 = "com.android.org.conscrypt.OpenSSLSocketImpl";	 Catch:{ ClassNotFoundException -> 0x0038 }
        java.lang.Class.forName(r2);	 Catch:{ ClassNotFoundException -> 0x0038 }
        r2 = android.os.Build.VERSION.SDK_INT;	 Catch:{ ClassNotFoundException -> 0x0038 }
        r3 = 21;	 Catch:{ ClassNotFoundException -> 0x0038 }
        if (r2 < r3) goto L_0x0017;	 Catch:{ ClassNotFoundException -> 0x0038 }
    L_0x0015:
        r2 = 1;	 Catch:{ ClassNotFoundException -> 0x0038 }
        goto L_0x0018;	 Catch:{ ClassNotFoundException -> 0x0038 }
    L_0x0017:
        r2 = 0;	 Catch:{ ClassNotFoundException -> 0x0038 }
    L_0x0018:
        if (r2 == 0) goto L_0x001b;	 Catch:{ ClassNotFoundException -> 0x0038 }
    L_0x001a:
        goto L_0x0039;	 Catch:{ ClassNotFoundException -> 0x0038 }
    L_0x001b:
        r0 = new java.lang.StringBuilder;	 Catch:{ ClassNotFoundException -> 0x0038 }
        r0.<init>();	 Catch:{ ClassNotFoundException -> 0x0038 }
        r2 = "Expected Android API level 21+ but was ";	 Catch:{ ClassNotFoundException -> 0x0038 }
        r0.append(r2);	 Catch:{ ClassNotFoundException -> 0x0038 }
        r2 = android.os.Build.VERSION.SDK_INT;	 Catch:{ ClassNotFoundException -> 0x0038 }
        r0.append(r2);	 Catch:{ ClassNotFoundException -> 0x0038 }
        r0 = r0.toString();	 Catch:{ ClassNotFoundException -> 0x0038 }
        r2 = new java.lang.IllegalStateException;	 Catch:{ ClassNotFoundException -> 0x0038 }
        r0 = r0.toString();	 Catch:{ ClassNotFoundException -> 0x0038 }
        r2.<init>(r0);	 Catch:{ ClassNotFoundException -> 0x0038 }
        throw r2;	 Catch:{ ClassNotFoundException -> 0x0038 }
    L_0x0038:
        r0 = 0;
    L_0x0039:
        isSupported = r0;
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.platform.AndroidPlatform.<clinit>():void");
    }
}
