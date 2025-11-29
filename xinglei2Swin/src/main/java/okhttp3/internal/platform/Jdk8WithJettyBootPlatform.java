package okhttp3.internal.platform;

import com.alipay.sdk.packet.e;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.Arrays;
import java.util.List;
import javax.net.ssl.SSLSocket;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Protocol;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00172\u00020\u0001:\u0002\u0016\u0017B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u0007\u0012\n\u0010\b\u001a\u0006\u0012\u0002\b\u00030\u0007¢\u0006\u0002\u0010\tJ\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016J(\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0016J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0015\u001a\u00020\rH\u0016R\u0012\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u0007X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0003X\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\b\u001a\u0006\u0012\u0002\b\u00030\u0007X\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lokhttp3/internal/platform/Jdk8WithJettyBootPlatform;", "Lokhttp3/internal/platform/Platform;", "putMethod", "Ljava/lang/reflect/Method;", "getMethod", "removeMethod", "clientProviderClass", "Ljava/lang/Class;", "serverProviderClass", "(Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/Class;Ljava/lang/Class;)V", "afterHandshake", "", "sslSocket", "Ljavax/net/ssl/SSLSocket;", "configureTlsExtensions", "hostname", "", "protocols", "", "Lokhttp3/Protocol;", "getSelectedProtocol", "socket", "AlpnProvider", "Companion", "okhttp"}, k = 1, mv = {1, 1, 15})
public final class Jdk8WithJettyBootPlatform extends Platform {
    public static final Companion Companion = new Companion();
    private final Class<?> clientProviderClass;
    private final Method getMethod;
    private final Method putMethod;
    private final Method removeMethod;
    private final Class<?> serverProviderClass;

    @Metadata(bv = {1, 0, 3}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0015\b\u0000\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0005J0\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00152\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0017H\u0002¢\u0006\u0002\u0010\u0018R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u000b\u001a\u00020\fX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u0019"}, d2 = {"Lokhttp3/internal/platform/Jdk8WithJettyBootPlatform$AlpnProvider;", "Ljava/lang/reflect/InvocationHandler;", "protocols", "", "", "(Ljava/util/List;)V", "selected", "getSelected$okhttp", "()Ljava/lang/String;", "setSelected$okhttp", "(Ljava/lang/String;)V", "unsupported", "", "getUnsupported$okhttp", "()Z", "setUnsupported$okhttp", "(Z)V", "invoke", "", "proxy", "method", "Ljava/lang/reflect/Method;", "args", "", "(Ljava/lang/Object;Ljava/lang/reflect/Method;[Ljava/lang/Object;)Ljava/lang/Object;", "okhttp"}, k = 1, mv = {1, 1, 15})
    private static final class AlpnProvider implements InvocationHandler {
        private final List<String> protocols;
        @Nullable
        private String selected;
        private boolean unsupported;

        public AlpnProvider(@NotNull List<String> list) {
            Intrinsics.checkParameterIsNotNull(list, "protocols");
            this.protocols = list;
        }

        public final boolean getUnsupported$okhttp() {
            return this.unsupported;
        }

        public final void setUnsupported$okhttp(boolean z) {
            this.unsupported = z;
        }

        @Nullable
        public final String getSelected$okhttp() {
            return this.selected;
        }

        public final void setSelected$okhttp(@Nullable String str) {
            this.selected = str;
        }

        @Nullable
        public Object invoke(@NotNull Object obj, @NotNull Method method, @Nullable Object[] objArr) throws Throwable {
            Intrinsics.checkParameterIsNotNull(obj, "proxy");
            Intrinsics.checkParameterIsNotNull(method, e.q);
            if (objArr == null) {
                objArr = new Object[0];
            }
            Object name = method.getName();
            Object returnType = method.getReturnType();
            if (Intrinsics.areEqual(name, (Object) "supports") && Intrinsics.areEqual(Boolean.TYPE, returnType)) {
                return Boolean.valueOf(true);
            }
            if (Intrinsics.areEqual(name, (Object) "unsupported") && Intrinsics.areEqual(Void.TYPE, returnType)) {
                this.unsupported = true;
                return null;
            }
            if (Intrinsics.areEqual(name, (Object) "protocols")) {
                if ((objArr.length == 0 ? 1 : null) != null) {
                    return this.protocols;
                }
            }
            String str = "null cannot be cast to non-null type kotlin.String";
            if ((Intrinsics.areEqual(name, (Object) "selectProtocol") || Intrinsics.areEqual(name, (Object) "select")) && Intrinsics.areEqual((Object) String.class, returnType) && objArr.length == 1 && (objArr[0] instanceof List)) {
                method = objArr[0];
                if (method != null) {
                    List list = (List) method;
                    objArr = list.size();
                    if (objArr >= null) {
                        int i = 0;
                        while (true) {
                            returnType = list.get(i);
                            if (returnType != null) {
                                String str2 = (String) returnType;
                                if (!this.protocols.contains(str2)) {
                                    if (i == objArr) {
                                        break;
                                    }
                                    i++;
                                } else {
                                    this.selected = str2;
                                    return this.selected;
                                }
                            }
                            throw new TypeCastException(str);
                        }
                    }
                    this.selected = (String) this.protocols.get(0);
                    return this.selected;
                }
                throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.List<*>");
            } else if ((!Intrinsics.areEqual(name, (Object) "protocolSelected") && !Intrinsics.areEqual(name, (Object) "selected")) || objArr.length != 1) {
                return method.invoke(this, Arrays.copyOf(objArr, objArr.length));
            } else {
                obj = objArr[0];
                if (obj != null) {
                    this.selected = (String) obj;
                    return null;
                }
                throw new TypeCastException(str);
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004¨\u0006\u0005"}, d2 = {"Lokhttp3/internal/platform/Jdk8WithJettyBootPlatform$Companion;", "", "()V", "buildIfSupported", "Lokhttp3/internal/platform/Platform;", "okhttp"}, k = 1, mv = {1, 1, 15})
    public static final class Companion {
        private Companion() {
        }

        @org.jetbrains.annotations.Nullable
        public final okhttp3.internal.platform.Platform buildIfSupported() {
            /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
            /*
            r12 = this;
            r0 = "java.specification.version";
            r1 = "unknown";
            r0 = java.lang.System.getProperty(r0, r1);
            r1 = 0;
            r2 = "jvmVersion";	 Catch:{ NumberFormatException -> 0x0017 }
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r0, r2);	 Catch:{ NumberFormatException -> 0x0017 }
            r0 = java.lang.Integer.parseInt(r0);	 Catch:{ NumberFormatException -> 0x0017 }
            r2 = 9;
            if (r0 < r2) goto L_0x0017;
        L_0x0016:
            return r1;
        L_0x0017:
            r0 = "org.eclipse.jetty.alpn.ALPN";	 Catch:{ ClassNotFoundException -> 0x00a6, ClassNotFoundException -> 0x00a6 }
            r2 = 1;	 Catch:{ ClassNotFoundException -> 0x00a6, ClassNotFoundException -> 0x00a6 }
            r3 = java.lang.Class.forName(r0, r2, r1);	 Catch:{ ClassNotFoundException -> 0x00a6, ClassNotFoundException -> 0x00a6 }
            r4 = new java.lang.StringBuilder;	 Catch:{ ClassNotFoundException -> 0x00a6, ClassNotFoundException -> 0x00a6 }
            r4.<init>();	 Catch:{ ClassNotFoundException -> 0x00a6, ClassNotFoundException -> 0x00a6 }
            r4.append(r0);	 Catch:{ ClassNotFoundException -> 0x00a6, ClassNotFoundException -> 0x00a6 }
            r5 = "$Provider";	 Catch:{ ClassNotFoundException -> 0x00a6, ClassNotFoundException -> 0x00a6 }
            r4.append(r5);	 Catch:{ ClassNotFoundException -> 0x00a6, ClassNotFoundException -> 0x00a6 }
            r4 = r4.toString();	 Catch:{ ClassNotFoundException -> 0x00a6, ClassNotFoundException -> 0x00a6 }
            r4 = java.lang.Class.forName(r4, r2, r1);	 Catch:{ ClassNotFoundException -> 0x00a6, ClassNotFoundException -> 0x00a6 }
            r5 = new java.lang.StringBuilder;	 Catch:{ ClassNotFoundException -> 0x00a6, ClassNotFoundException -> 0x00a6 }
            r5.<init>();	 Catch:{ ClassNotFoundException -> 0x00a6, ClassNotFoundException -> 0x00a6 }
            r5.append(r0);	 Catch:{ ClassNotFoundException -> 0x00a6, ClassNotFoundException -> 0x00a6 }
            r6 = "$ClientProvider";	 Catch:{ ClassNotFoundException -> 0x00a6, ClassNotFoundException -> 0x00a6 }
            r5.append(r6);	 Catch:{ ClassNotFoundException -> 0x00a6, ClassNotFoundException -> 0x00a6 }
            r5 = r5.toString();	 Catch:{ ClassNotFoundException -> 0x00a6, ClassNotFoundException -> 0x00a6 }
            r10 = java.lang.Class.forName(r5, r2, r1);	 Catch:{ ClassNotFoundException -> 0x00a6, ClassNotFoundException -> 0x00a6 }
            r5 = new java.lang.StringBuilder;	 Catch:{ ClassNotFoundException -> 0x00a6, ClassNotFoundException -> 0x00a6 }
            r5.<init>();	 Catch:{ ClassNotFoundException -> 0x00a6, ClassNotFoundException -> 0x00a6 }
            r5.append(r0);	 Catch:{ ClassNotFoundException -> 0x00a6, ClassNotFoundException -> 0x00a6 }
            r0 = "$ServerProvider";	 Catch:{ ClassNotFoundException -> 0x00a6, ClassNotFoundException -> 0x00a6 }
            r5.append(r0);	 Catch:{ ClassNotFoundException -> 0x00a6, ClassNotFoundException -> 0x00a6 }
            r0 = r5.toString();	 Catch:{ ClassNotFoundException -> 0x00a6, ClassNotFoundException -> 0x00a6 }
            r11 = java.lang.Class.forName(r0, r2, r1);	 Catch:{ ClassNotFoundException -> 0x00a6, ClassNotFoundException -> 0x00a6 }
            r0 = "put";	 Catch:{ ClassNotFoundException -> 0x00a6, ClassNotFoundException -> 0x00a6 }
            r5 = 2;	 Catch:{ ClassNotFoundException -> 0x00a6, ClassNotFoundException -> 0x00a6 }
            r5 = new java.lang.Class[r5];	 Catch:{ ClassNotFoundException -> 0x00a6, ClassNotFoundException -> 0x00a6 }
            r6 = javax.net.ssl.SSLSocket.class;	 Catch:{ ClassNotFoundException -> 0x00a6, ClassNotFoundException -> 0x00a6 }
            r7 = 0;	 Catch:{ ClassNotFoundException -> 0x00a6, ClassNotFoundException -> 0x00a6 }
            r5[r7] = r6;	 Catch:{ ClassNotFoundException -> 0x00a6, ClassNotFoundException -> 0x00a6 }
            r5[r2] = r4;	 Catch:{ ClassNotFoundException -> 0x00a6, ClassNotFoundException -> 0x00a6 }
            r0 = r3.getMethod(r0, r5);	 Catch:{ ClassNotFoundException -> 0x00a6, ClassNotFoundException -> 0x00a6 }
            r4 = "get";	 Catch:{ ClassNotFoundException -> 0x00a6, ClassNotFoundException -> 0x00a6 }
            r5 = new java.lang.Class[r2];	 Catch:{ ClassNotFoundException -> 0x00a6, ClassNotFoundException -> 0x00a6 }
            r6 = javax.net.ssl.SSLSocket.class;	 Catch:{ ClassNotFoundException -> 0x00a6, ClassNotFoundException -> 0x00a6 }
            r5[r7] = r6;	 Catch:{ ClassNotFoundException -> 0x00a6, ClassNotFoundException -> 0x00a6 }
            r8 = r3.getMethod(r4, r5);	 Catch:{ ClassNotFoundException -> 0x00a6, ClassNotFoundException -> 0x00a6 }
            r4 = "remove";	 Catch:{ ClassNotFoundException -> 0x00a6, ClassNotFoundException -> 0x00a6 }
            r2 = new java.lang.Class[r2];	 Catch:{ ClassNotFoundException -> 0x00a6, ClassNotFoundException -> 0x00a6 }
            r5 = javax.net.ssl.SSLSocket.class;	 Catch:{ ClassNotFoundException -> 0x00a6, ClassNotFoundException -> 0x00a6 }
            r2[r7] = r5;	 Catch:{ ClassNotFoundException -> 0x00a6, ClassNotFoundException -> 0x00a6 }
            r9 = r3.getMethod(r4, r2);	 Catch:{ ClassNotFoundException -> 0x00a6, ClassNotFoundException -> 0x00a6 }
            r2 = new okhttp3.internal.platform.Jdk8WithJettyBootPlatform;	 Catch:{ ClassNotFoundException -> 0x00a6, ClassNotFoundException -> 0x00a6 }
            r3 = "putMethod";	 Catch:{ ClassNotFoundException -> 0x00a6, ClassNotFoundException -> 0x00a6 }
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r0, r3);	 Catch:{ ClassNotFoundException -> 0x00a6, ClassNotFoundException -> 0x00a6 }
            r3 = "getMethod";	 Catch:{ ClassNotFoundException -> 0x00a6, ClassNotFoundException -> 0x00a6 }
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r8, r3);	 Catch:{ ClassNotFoundException -> 0x00a6, ClassNotFoundException -> 0x00a6 }
            r3 = "removeMethod";	 Catch:{ ClassNotFoundException -> 0x00a6, ClassNotFoundException -> 0x00a6 }
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r9, r3);	 Catch:{ ClassNotFoundException -> 0x00a6, ClassNotFoundException -> 0x00a6 }
            r3 = "clientProviderClass";	 Catch:{ ClassNotFoundException -> 0x00a6, ClassNotFoundException -> 0x00a6 }
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r10, r3);	 Catch:{ ClassNotFoundException -> 0x00a6, ClassNotFoundException -> 0x00a6 }
            r3 = "serverProviderClass";	 Catch:{ ClassNotFoundException -> 0x00a6, ClassNotFoundException -> 0x00a6 }
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r11, r3);	 Catch:{ ClassNotFoundException -> 0x00a6, ClassNotFoundException -> 0x00a6 }
            r6 = r2;	 Catch:{ ClassNotFoundException -> 0x00a6, ClassNotFoundException -> 0x00a6 }
            r7 = r0;	 Catch:{ ClassNotFoundException -> 0x00a6, ClassNotFoundException -> 0x00a6 }
            r6.<init>(r7, r8, r9, r10, r11);	 Catch:{ ClassNotFoundException -> 0x00a6, ClassNotFoundException -> 0x00a6 }
            return r2;
        L_0x00a6:
            return r1;
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.platform.Jdk8WithJettyBootPlatform.Companion.buildIfSupported():okhttp3.internal.platform.Platform");
        }
    }

    public Jdk8WithJettyBootPlatform(@NotNull Method method, @NotNull Method method2, @NotNull Method method3, @NotNull Class<?> cls, @NotNull Class<?> cls2) {
        Intrinsics.checkParameterIsNotNull(method, "putMethod");
        Intrinsics.checkParameterIsNotNull(method2, "getMethod");
        Intrinsics.checkParameterIsNotNull(method3, "removeMethod");
        Intrinsics.checkParameterIsNotNull(cls, "clientProviderClass");
        Intrinsics.checkParameterIsNotNull(cls2, "serverProviderClass");
        this.putMethod = method;
        this.getMethod = method2;
        this.removeMethod = method3;
        this.clientProviderClass = cls;
        this.serverProviderClass = cls2;
    }

    public void configureTlsExtensions(@NotNull SSLSocket sSLSocket, @Nullable String str, @NotNull List<? extends Protocol> list) {
        str = "failed to set ALPN";
        Intrinsics.checkParameterIsNotNull(sSLSocket, "sslSocket");
        Intrinsics.checkParameterIsNotNull(list, "protocols");
        list = Platform.Companion.alpnProtocolNames(list);
        try {
            list = Proxy.newProxyInstance(Platform.class.getClassLoader(), new Class[]{this.clientProviderClass, this.serverProviderClass}, new AlpnProvider(list));
            this.putMethod.invoke(null, new Object[]{sSLSocket, list});
        } catch (SSLSocket sSLSocket2) {
            throw new AssertionError(str, sSLSocket2);
        } catch (SSLSocket sSLSocket22) {
            throw new AssertionError(str, sSLSocket22);
        }
    }

    public void afterHandshake(@NotNull SSLSocket sSLSocket) {
        String str = "failed to remove ALPN";
        Intrinsics.checkParameterIsNotNull(sSLSocket, "sslSocket");
        try {
            this.removeMethod.invoke(null, new Object[]{sSLSocket});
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
            Object[] objArr = new Object[]{sSLSocket};
            sSLSocket = null;
            InvocationHandler invocationHandler = Proxy.getInvocationHandler(this.getMethod.invoke(null, objArr));
            if (invocationHandler != null) {
                AlpnProvider alpnProvider = (AlpnProvider) invocationHandler;
                if (alpnProvider.getUnsupported$okhttp() || alpnProvider.getSelected$okhttp() != null) {
                    if (!alpnProvider.getUnsupported$okhttp()) {
                        sSLSocket = alpnProvider.getSelected$okhttp();
                    }
                    return sSLSocket;
                }
                Platform.Companion.get().log(4, "ALPN callback dropped: HTTP/2 is disabled. Is alpn-boot on the boot class path?", null);
                return null;
            }
            throw new TypeCastException("null cannot be cast to non-null type okhttp3.internal.platform.Jdk8WithJettyBootPlatform.AlpnProvider");
        } catch (SSLSocket sSLSocket2) {
            throw new AssertionError(str, sSLSocket2);
        } catch (SSLSocket sSLSocket22) {
            throw new AssertionError(str, sSLSocket22);
        }
    }
}
