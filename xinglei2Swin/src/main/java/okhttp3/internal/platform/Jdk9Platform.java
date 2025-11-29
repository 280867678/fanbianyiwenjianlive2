package okhttp3.internal.platform;

import java.lang.reflect.Method;
import java.util.List;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Protocol;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J(\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0016J\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0010\u001a\u00020\tH\u0016J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0016R\u0010\u0010\u0004\u001a\u00020\u00038\u0006X\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0002\u001a\u00020\u00038\u0006X\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lokhttp3/internal/platform/Jdk9Platform;", "Lokhttp3/internal/platform/Platform;", "setProtocolMethod", "Ljava/lang/reflect/Method;", "getProtocolMethod", "(Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;)V", "configureTlsExtensions", "", "sslSocket", "Ljavax/net/ssl/SSLSocket;", "hostname", "", "protocols", "", "Lokhttp3/Protocol;", "getSelectedProtocol", "socket", "trustManager", "Ljavax/net/ssl/X509TrustManager;", "sslSocketFactory", "Ljavax/net/ssl/SSLSocketFactory;", "Companion", "okhttp"}, k = 1, mv = {1, 1, 15})
public final class Jdk9Platform extends Platform {
    public static final Companion Companion = new Companion();
    @NotNull
    @JvmField
    public final Method getProtocolMethod;
    @NotNull
    @JvmField
    public final Method setProtocolMethod;

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004¨\u0006\u0005"}, d2 = {"Lokhttp3/internal/platform/Jdk9Platform$Companion;", "", "()V", "buildIfSupported", "Lokhttp3/internal/platform/Jdk9Platform;", "okhttp"}, k = 1, mv = {1, 1, 15})
    public static final class Companion {
        private Companion() {
        }

        @org.jetbrains.annotations.Nullable
        public final okhttp3.internal.platform.Jdk9Platform buildIfSupported() {
            /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
            /*
            r5 = this;
            r0 = javax.net.ssl.SSLParameters.class;	 Catch:{ NoSuchMethodException -> 0x002a }
            r1 = "setApplicationProtocols";	 Catch:{ NoSuchMethodException -> 0x002a }
            r2 = 1;	 Catch:{ NoSuchMethodException -> 0x002a }
            r2 = new java.lang.Class[r2];	 Catch:{ NoSuchMethodException -> 0x002a }
            r3 = java.lang.String[].class;	 Catch:{ NoSuchMethodException -> 0x002a }
            r4 = 0;	 Catch:{ NoSuchMethodException -> 0x002a }
            r2[r4] = r3;	 Catch:{ NoSuchMethodException -> 0x002a }
            r0 = r0.getMethod(r1, r2);	 Catch:{ NoSuchMethodException -> 0x002a }
            r1 = javax.net.ssl.SSLSocket.class;	 Catch:{ NoSuchMethodException -> 0x002a }
            r2 = "getApplicationProtocol";	 Catch:{ NoSuchMethodException -> 0x002a }
            r3 = new java.lang.Class[r4];	 Catch:{ NoSuchMethodException -> 0x002a }
            r1 = r1.getMethod(r2, r3);	 Catch:{ NoSuchMethodException -> 0x002a }
            r2 = new okhttp3.internal.platform.Jdk9Platform;	 Catch:{ NoSuchMethodException -> 0x002a }
            r3 = "setProtocolMethod";	 Catch:{ NoSuchMethodException -> 0x002a }
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r0, r3);	 Catch:{ NoSuchMethodException -> 0x002a }
            r3 = "getProtocolMethod";	 Catch:{ NoSuchMethodException -> 0x002a }
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r1, r3);	 Catch:{ NoSuchMethodException -> 0x002a }
            r2.<init>(r0, r1);	 Catch:{ NoSuchMethodException -> 0x002a }
            goto L_0x002b;
        L_0x002a:
            r2 = 0;
        L_0x002b:
            return r2;
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.platform.Jdk9Platform.Companion.buildIfSupported():okhttp3.internal.platform.Jdk9Platform");
        }
    }

    public Jdk9Platform(@NotNull Method method, @NotNull Method method2) {
        Intrinsics.checkParameterIsNotNull(method, "setProtocolMethod");
        Intrinsics.checkParameterIsNotNull(method2, "getProtocolMethod");
        this.setProtocolMethod = method;
        this.getProtocolMethod = method2;
    }

    public void configureTlsExtensions(@NotNull SSLSocket sSLSocket, @Nullable String str, @NotNull List<? extends Protocol> list) {
        str = "failed to set SSL parameters";
        Intrinsics.checkParameterIsNotNull(sSLSocket, "sslSocket");
        Intrinsics.checkParameterIsNotNull(list, "protocols");
        try {
            SSLParameters sSLParameters = sSLSocket.getSSLParameters();
            list = Platform.Companion.alpnProtocolNames(list);
            Method method = this.setProtocolMethod;
            Object[] objArr = new Object[1];
            list = list.toArray(new String[0]);
            if (list != null) {
                objArr[0] = list;
                method.invoke(sSLParameters, objArr);
                sSLSocket.setSSLParameters(sSLParameters);
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
        } catch (SSLSocket sSLSocket2) {
            throw new AssertionError(str, sSLSocket2);
        } catch (SSLSocket sSLSocket22) {
            throw new AssertionError(str, sSLSocket22);
        }
    }

    @Nullable
    public String getSelectedProtocol(@NotNull SSLSocket sSLSocket) {
        String str = "failed to get ALPN selected protocol";
        Intrinsics.checkParameterIsNotNull(sSLSocket, "socket");
        try {
            Object obj = (String) this.getProtocolMethod.invoke(sSLSocket, new Object[0]);
            if (obj != null) {
                if (!Intrinsics.areEqual(obj, (Object) "")) {
                    return obj;
                }
            }
            return null;
        } catch (SSLSocket sSLSocket2) {
            throw new AssertionError(str, sSLSocket2);
        } catch (SSLSocket sSLSocket22) {
            throw new AssertionError(str, sSLSocket22);
        }
    }

    @Nullable
    public X509TrustManager trustManager(@NotNull SSLSocketFactory sSLSocketFactory) {
        Intrinsics.checkParameterIsNotNull(sSLSocketFactory, "sslSocketFactory");
        throw new UnsupportedOperationException("clientBuilder.sslSocketFactory(SSLSocketFactory) not supported on JDK 9+");
    }
}
