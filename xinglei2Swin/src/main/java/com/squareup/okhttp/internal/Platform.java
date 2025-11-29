package com.squareup.okhttp.internal;

import com.squareup.okhttp.Protocol;
import com.squareup.okhttp.internal.http.RouteSelector;
import java.io.IOException;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.SocketException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import javax.net.ssl.SSLSocket;
import okio.Buffer;

public class Platform {
    private static final Platform PLATFORM = findPlatform();

    private static class Android extends Platform {
        private final Method getNpnSelectedProtocol;
        protected final Class<?> openSslSocketClass;
        private final Method setHostname;
        private final Method setNpnProtocols;
        private final Method setUseSessionTickets;
        private final Method trafficStatsTagSocket;
        private final Method trafficStatsUntagSocket;

        private Android(Class<?> cls, Method method, Method method2, Method method3, Method method4, Method method5, Method method6) {
            this.openSslSocketClass = cls;
            this.setUseSessionTickets = method;
            this.setHostname = method2;
            this.trafficStatsTagSocket = method3;
            this.trafficStatsUntagSocket = method4;
            this.setNpnProtocols = method5;
            this.getNpnSelectedProtocol = method6;
        }

        public void connectSocket(Socket socket, InetSocketAddress inetSocketAddress, int i) throws IOException {
            try {
                socket.connect(inetSocketAddress, i);
            } catch (Socket socket2) {
                inetSocketAddress = new IOException("Exception in connect");
                inetSocketAddress.initCause(socket2);
                throw inetSocketAddress;
            }
        }

        public void configureTls(SSLSocket sSLSocket, String str, String str2) {
            super.configureTls(sSLSocket, str, str2);
            if (str2.equals(RouteSelector.TLS_V1) != null && this.openSslSocketClass.isInstance(sSLSocket) != null) {
                try {
                    this.setUseSessionTickets.invoke(sSLSocket, new Object[]{Boolean.valueOf(true)});
                    this.setHostname.invoke(sSLSocket, new Object[]{str});
                } catch (SSLSocket sSLSocket2) {
                    throw new RuntimeException(sSLSocket2);
                } catch (SSLSocket sSLSocket22) {
                    throw new AssertionError(sSLSocket22);
                }
            }
        }

        public void setProtocols(SSLSocket sSLSocket, List<Protocol> list) {
            if (this.setNpnProtocols != null && this.openSslSocketClass.isInstance(sSLSocket)) {
                try {
                    this.setNpnProtocols.invoke(sSLSocket, new Object[]{Platform.concatLengthPrefixed(list)});
                } catch (SSLSocket sSLSocket2) {
                    throw new AssertionError(sSLSocket2);
                } catch (SSLSocket sSLSocket22) {
                    throw new RuntimeException(sSLSocket22);
                }
            }
        }

        public String getSelectedProtocol(SSLSocket sSLSocket) {
            if (this.getNpnSelectedProtocol == null || !this.openSslSocketClass.isInstance(sSLSocket)) {
                return null;
            }
            try {
                byte[] bArr = (byte[]) this.getNpnSelectedProtocol.invoke(sSLSocket, new Object[0]);
                if (bArr == null) {
                    return null;
                }
                return new String(bArr, Util.UTF_8);
            } catch (SSLSocket sSLSocket2) {
                throw new RuntimeException(sSLSocket2);
            } catch (SSLSocket sSLSocket22) {
                throw new AssertionError(sSLSocket22);
            }
        }

        public void tagSocket(Socket socket) throws SocketException {
            Method method = this.trafficStatsTagSocket;
            if (method != null) {
                try {
                    method.invoke(null, new Object[]{socket});
                } catch (Socket socket2) {
                    throw new RuntimeException(socket2);
                } catch (Socket socket22) {
                    throw new RuntimeException(socket22);
                }
            }
        }

        public void untagSocket(Socket socket) throws SocketException {
            Method method = this.trafficStatsUntagSocket;
            if (method != null) {
                try {
                    method.invoke(null, new Object[]{socket});
                } catch (Socket socket2) {
                    throw new RuntimeException(socket2);
                } catch (Socket socket22) {
                    throw new RuntimeException(socket22);
                }
            }
        }
    }

    private static class JdkWithJettyBootPlatform extends Platform {
        private final Class<?> clientProviderClass;
        private final Method getMethod;
        private final Method putMethod;
        private final Class<?> serverProviderClass;

        public JdkWithJettyBootPlatform(Method method, Method method2, Class<?> cls, Class<?> cls2) {
            this.putMethod = method;
            this.getMethod = method2;
            this.clientProviderClass = cls;
            this.serverProviderClass = cls2;
        }

        public void setProtocols(SSLSocket sSLSocket, List<Protocol> list) {
            try {
                List arrayList = new ArrayList(list.size());
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    Protocol protocol = (Protocol) list.get(i);
                    if (protocol != Protocol.HTTP_1_0) {
                        arrayList.add(protocol.toString());
                    }
                }
                list = Proxy.newProxyInstance(Platform.class.getClassLoader(), new Class[]{this.clientProviderClass, this.serverProviderClass}, new JettyNegoProvider(arrayList));
                this.putMethod.invoke(null, new Object[]{sSLSocket, list});
            } catch (SSLSocket sSLSocket2) {
                throw new AssertionError(sSLSocket2);
            } catch (SSLSocket sSLSocket22) {
                throw new AssertionError(sSLSocket22);
            }
        }

        public java.lang.String getSelectedProtocol(javax.net.ssl.SSLSocket r4) {
            /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:14)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
            /*
            r3 = this;
            r0 = r3.getMethod;	 Catch:{ InvocationTargetException -> 0x003f, IllegalAccessException -> 0x0039 }
            r1 = 1;	 Catch:{ InvocationTargetException -> 0x003f, IllegalAccessException -> 0x0039 }
            r1 = new java.lang.Object[r1];	 Catch:{ InvocationTargetException -> 0x003f, IllegalAccessException -> 0x0039 }
            r2 = 0;	 Catch:{ InvocationTargetException -> 0x003f, IllegalAccessException -> 0x0039 }
            r1[r2] = r4;	 Catch:{ InvocationTargetException -> 0x003f, IllegalAccessException -> 0x0039 }
            r4 = 0;	 Catch:{ InvocationTargetException -> 0x003f, IllegalAccessException -> 0x0039 }
            r0 = r0.invoke(r4, r1);	 Catch:{ InvocationTargetException -> 0x003f, IllegalAccessException -> 0x0039 }
            r0 = java.lang.reflect.Proxy.getInvocationHandler(r0);	 Catch:{ InvocationTargetException -> 0x003f, IllegalAccessException -> 0x0039 }
            r0 = (com.squareup.okhttp.internal.Platform.JettyNegoProvider) r0;	 Catch:{ InvocationTargetException -> 0x003f, IllegalAccessException -> 0x0039 }
            r1 = r0.unsupported;	 Catch:{ InvocationTargetException -> 0x003f, IllegalAccessException -> 0x0039 }
            if (r1 != 0) goto L_0x002d;	 Catch:{ InvocationTargetException -> 0x003f, IllegalAccessException -> 0x0039 }
        L_0x0019:
            r1 = r0.selected;	 Catch:{ InvocationTargetException -> 0x003f, IllegalAccessException -> 0x0039 }
            if (r1 != 0) goto L_0x002d;	 Catch:{ InvocationTargetException -> 0x003f, IllegalAccessException -> 0x0039 }
        L_0x001f:
            r0 = "com.squareup.okhttp.OkHttpClient";	 Catch:{ InvocationTargetException -> 0x003f, IllegalAccessException -> 0x0039 }
            r0 = java.util.logging.Logger.getLogger(r0);	 Catch:{ InvocationTargetException -> 0x003f, IllegalAccessException -> 0x0039 }
            r1 = java.util.logging.Level.INFO;	 Catch:{ InvocationTargetException -> 0x003f, IllegalAccessException -> 0x0039 }
            r2 = "NPN/ALPN callback dropped: SPDY and HTTP/2 are disabled. Is npn-boot or alpn-boot on the boot class path?";	 Catch:{ InvocationTargetException -> 0x003f, IllegalAccessException -> 0x0039 }
            r0.log(r1, r2);	 Catch:{ InvocationTargetException -> 0x003f, IllegalAccessException -> 0x0039 }
            return r4;	 Catch:{ InvocationTargetException -> 0x003f, IllegalAccessException -> 0x0039 }
        L_0x002d:
            r1 = r0.unsupported;	 Catch:{ InvocationTargetException -> 0x003f, IllegalAccessException -> 0x0039 }
            if (r1 == 0) goto L_0x0034;	 Catch:{ InvocationTargetException -> 0x003f, IllegalAccessException -> 0x0039 }
        L_0x0033:
            goto L_0x0038;	 Catch:{ InvocationTargetException -> 0x003f, IllegalAccessException -> 0x0039 }
        L_0x0034:
            r4 = r0.selected;	 Catch:{ InvocationTargetException -> 0x003f, IllegalAccessException -> 0x0039 }
        L_0x0038:
            return r4;
        L_0x0039:
            r4 = new java.lang.AssertionError;
            r4.<init>();
            throw r4;
        L_0x003f:
            r4 = new java.lang.AssertionError;
            r4.<init>();
            throw r4;
            */
            throw new UnsupportedOperationException("Method not decompiled: com.squareup.okhttp.internal.Platform.JdkWithJettyBootPlatform.getSelectedProtocol(javax.net.ssl.SSLSocket):java.lang.String");
        }
    }

    private static class JettyNegoProvider implements InvocationHandler {
        private final List<String> protocols;
        private String selected;
        private boolean unsupported;

        public JettyNegoProvider(List<String> list) {
            this.protocols = list;
        }

        public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
            obj = method.getName();
            Class returnType = method.getReturnType();
            if (objArr == null) {
                objArr = Util.EMPTY_STRING_ARRAY;
            }
            if (obj.equals("supports") && Boolean.TYPE == returnType) {
                return Boolean.valueOf(true);
            }
            if (obj.equals("unsupported") && Void.TYPE == returnType) {
                this.unsupported = true;
                return null;
            } else if (obj.equals("protocols") && objArr.length == 0) {
                return this.protocols;
            } else {
                if ((obj.equals("selectProtocol") || obj.equals("select")) && String.class == returnType && objArr.length == 1 && (objArr[0] instanceof List)) {
                    String str;
                    List list = (List) objArr[0];
                    method = list.size();
                    for (objArr = null; objArr < method; objArr++) {
                        if (this.protocols.contains(list.get(objArr))) {
                            str = (String) list.get(objArr);
                            this.selected = str;
                            return str;
                        }
                    }
                    str = (String) this.protocols.get(0);
                    this.selected = str;
                    return str;
                } else if ((!obj.equals("protocolSelected") && obj.equals("selected") == null) || objArr.length != 1) {
                    return method.invoke(this, objArr);
                } else {
                    this.selected = (String) objArr[0];
                    return null;
                }
            }
        }
    }

    public String getPrefix() {
        return "OkHttp";
    }

    public String getSelectedProtocol(SSLSocket sSLSocket) {
        return null;
    }

    public void setProtocols(SSLSocket sSLSocket, List<Protocol> list) {
    }

    public void tagSocket(Socket socket) throws SocketException {
    }

    public void untagSocket(Socket socket) throws SocketException {
    }

    public static Platform get() {
        return PLATFORM;
    }

    public void logW(String str) {
        System.out.println(str);
    }

    public URI toUriLenient(URL url) throws URISyntaxException {
        return url.toURI();
    }

    public void configureTls(SSLSocket sSLSocket, String str, String str2) {
        str = RouteSelector.SSL_V3;
        if (str2.equals(str) != null) {
            sSLSocket.setEnabledProtocols(new String[]{str});
        }
    }

    public void connectSocket(Socket socket, InetSocketAddress inetSocketAddress, int i) throws IOException {
        socket.connect(inetSocketAddress, i);
    }

    private static com.squareup.okhttp.internal.Platform findPlatform() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r0 = 1;
        r1 = 0;
        r2 = "com.android.org.conscrypt.OpenSSLSocketImpl";	 Catch:{ ClassNotFoundException -> 0x000a }
        r2 = java.lang.Class.forName(r2);	 Catch:{ ClassNotFoundException -> 0x000a }
    L_0x0008:
        r4 = r2;
        goto L_0x0011;
    L_0x000a:
        r2 = "org.apache.harmony.xnet.provider.jsse.OpenSSLSocketImpl";	 Catch:{ NoSuchMethodException -> 0x006c, NoSuchMethodException -> 0x006c }
        r2 = java.lang.Class.forName(r2);	 Catch:{ NoSuchMethodException -> 0x006c, NoSuchMethodException -> 0x006c }
        goto L_0x0008;	 Catch:{ NoSuchMethodException -> 0x006c, NoSuchMethodException -> 0x006c }
    L_0x0011:
        r2 = "setUseSessionTickets";	 Catch:{ NoSuchMethodException -> 0x006c, NoSuchMethodException -> 0x006c }
        r3 = new java.lang.Class[r0];	 Catch:{ NoSuchMethodException -> 0x006c, NoSuchMethodException -> 0x006c }
        r5 = java.lang.Boolean.TYPE;	 Catch:{ NoSuchMethodException -> 0x006c, NoSuchMethodException -> 0x006c }
        r3[r1] = r5;	 Catch:{ NoSuchMethodException -> 0x006c, NoSuchMethodException -> 0x006c }
        r5 = r4.getMethod(r2, r3);	 Catch:{ NoSuchMethodException -> 0x006c, NoSuchMethodException -> 0x006c }
        r2 = "setHostname";	 Catch:{ NoSuchMethodException -> 0x006c, NoSuchMethodException -> 0x006c }
        r3 = new java.lang.Class[r0];	 Catch:{ NoSuchMethodException -> 0x006c, NoSuchMethodException -> 0x006c }
        r6 = java.lang.String.class;	 Catch:{ NoSuchMethodException -> 0x006c, NoSuchMethodException -> 0x006c }
        r3[r1] = r6;	 Catch:{ NoSuchMethodException -> 0x006c, NoSuchMethodException -> 0x006c }
        r6 = r4.getMethod(r2, r3);	 Catch:{ NoSuchMethodException -> 0x006c, NoSuchMethodException -> 0x006c }
        r2 = 0;
        r3 = "android.net.TrafficStats";	 Catch:{ ClassNotFoundException -> 0x004a, ClassNotFoundException -> 0x004a }
        r3 = java.lang.Class.forName(r3);	 Catch:{ ClassNotFoundException -> 0x004a, ClassNotFoundException -> 0x004a }
        r7 = "tagSocket";	 Catch:{ ClassNotFoundException -> 0x004a, ClassNotFoundException -> 0x004a }
        r8 = new java.lang.Class[r0];	 Catch:{ ClassNotFoundException -> 0x004a, ClassNotFoundException -> 0x004a }
        r9 = java.net.Socket.class;	 Catch:{ ClassNotFoundException -> 0x004a, ClassNotFoundException -> 0x004a }
        r8[r1] = r9;	 Catch:{ ClassNotFoundException -> 0x004a, ClassNotFoundException -> 0x004a }
        r7 = r3.getMethod(r7, r8);	 Catch:{ ClassNotFoundException -> 0x004a, ClassNotFoundException -> 0x004a }
        r8 = "untagSocket";	 Catch:{ ClassNotFoundException -> 0x004b, ClassNotFoundException -> 0x004b }
        r9 = new java.lang.Class[r0];	 Catch:{ ClassNotFoundException -> 0x004b, ClassNotFoundException -> 0x004b }
        r10 = java.net.Socket.class;	 Catch:{ ClassNotFoundException -> 0x004b, ClassNotFoundException -> 0x004b }
        r9[r1] = r10;	 Catch:{ ClassNotFoundException -> 0x004b, ClassNotFoundException -> 0x004b }
        r3 = r3.getMethod(r8, r9);	 Catch:{ ClassNotFoundException -> 0x004b, ClassNotFoundException -> 0x004b }
        r8 = r3;
        goto L_0x004c;
    L_0x004a:
        r7 = r2;
    L_0x004b:
        r8 = r2;
    L_0x004c:
        r3 = "setNpnProtocols";	 Catch:{ NoSuchMethodException -> 0x0061 }
        r9 = new java.lang.Class[r0];	 Catch:{ NoSuchMethodException -> 0x0061 }
        r10 = byte[].class;	 Catch:{ NoSuchMethodException -> 0x0061 }
        r9[r1] = r10;	 Catch:{ NoSuchMethodException -> 0x0061 }
        r3 = r4.getMethod(r3, r9);	 Catch:{ NoSuchMethodException -> 0x0061 }
        r9 = "getNpnSelectedProtocol";	 Catch:{ NoSuchMethodException -> 0x0062 }
        r10 = new java.lang.Class[r1];	 Catch:{ NoSuchMethodException -> 0x0062 }
        r2 = r4.getMethod(r9, r10);	 Catch:{ NoSuchMethodException -> 0x0062 }
        goto L_0x0062;
    L_0x0061:
        r3 = r2;
    L_0x0062:
        r10 = r2;
        r9 = r3;
        r2 = new com.squareup.okhttp.internal.Platform$Android;	 Catch:{ NoSuchMethodException -> 0x006c, NoSuchMethodException -> 0x006c }
        r11 = 0;	 Catch:{ NoSuchMethodException -> 0x006c, NoSuchMethodException -> 0x006c }
        r3 = r2;	 Catch:{ NoSuchMethodException -> 0x006c, NoSuchMethodException -> 0x006c }
        r3.<init>(r4, r5, r6, r7, r8, r9, r10);	 Catch:{ NoSuchMethodException -> 0x006c, NoSuchMethodException -> 0x006c }
        return r2;
    L_0x006c:
        r2 = "org.eclipse.jetty.alpn.ALPN";	 Catch:{ ClassNotFoundException -> 0x00d9, ClassNotFoundException -> 0x00d9 }
        r3 = java.lang.Class.forName(r2);	 Catch:{ ClassNotFoundException -> 0x0073 }
        goto L_0x0079;
    L_0x0073:
        r2 = "org.eclipse.jetty.npn.NextProtoNego";	 Catch:{ ClassNotFoundException -> 0x00d9, ClassNotFoundException -> 0x00d9 }
        r3 = java.lang.Class.forName(r2);	 Catch:{ ClassNotFoundException -> 0x00d9, ClassNotFoundException -> 0x00d9 }
    L_0x0079:
        r4 = new java.lang.StringBuilder;	 Catch:{ ClassNotFoundException -> 0x00d9, ClassNotFoundException -> 0x00d9 }
        r4.<init>();	 Catch:{ ClassNotFoundException -> 0x00d9, ClassNotFoundException -> 0x00d9 }
        r4.append(r2);	 Catch:{ ClassNotFoundException -> 0x00d9, ClassNotFoundException -> 0x00d9 }
        r5 = "$Provider";	 Catch:{ ClassNotFoundException -> 0x00d9, ClassNotFoundException -> 0x00d9 }
        r4.append(r5);	 Catch:{ ClassNotFoundException -> 0x00d9, ClassNotFoundException -> 0x00d9 }
        r4 = r4.toString();	 Catch:{ ClassNotFoundException -> 0x00d9, ClassNotFoundException -> 0x00d9 }
        r4 = java.lang.Class.forName(r4);	 Catch:{ ClassNotFoundException -> 0x00d9, ClassNotFoundException -> 0x00d9 }
        r5 = new java.lang.StringBuilder;	 Catch:{ ClassNotFoundException -> 0x00d9, ClassNotFoundException -> 0x00d9 }
        r5.<init>();	 Catch:{ ClassNotFoundException -> 0x00d9, ClassNotFoundException -> 0x00d9 }
        r5.append(r2);	 Catch:{ ClassNotFoundException -> 0x00d9, ClassNotFoundException -> 0x00d9 }
        r6 = "$ClientProvider";	 Catch:{ ClassNotFoundException -> 0x00d9, ClassNotFoundException -> 0x00d9 }
        r5.append(r6);	 Catch:{ ClassNotFoundException -> 0x00d9, ClassNotFoundException -> 0x00d9 }
        r5 = r5.toString();	 Catch:{ ClassNotFoundException -> 0x00d9, ClassNotFoundException -> 0x00d9 }
        r5 = java.lang.Class.forName(r5);	 Catch:{ ClassNotFoundException -> 0x00d9, ClassNotFoundException -> 0x00d9 }
        r6 = new java.lang.StringBuilder;	 Catch:{ ClassNotFoundException -> 0x00d9, ClassNotFoundException -> 0x00d9 }
        r6.<init>();	 Catch:{ ClassNotFoundException -> 0x00d9, ClassNotFoundException -> 0x00d9 }
        r6.append(r2);	 Catch:{ ClassNotFoundException -> 0x00d9, ClassNotFoundException -> 0x00d9 }
        r2 = "$ServerProvider";	 Catch:{ ClassNotFoundException -> 0x00d9, ClassNotFoundException -> 0x00d9 }
        r6.append(r2);	 Catch:{ ClassNotFoundException -> 0x00d9, ClassNotFoundException -> 0x00d9 }
        r2 = r6.toString();	 Catch:{ ClassNotFoundException -> 0x00d9, ClassNotFoundException -> 0x00d9 }
        r2 = java.lang.Class.forName(r2);	 Catch:{ ClassNotFoundException -> 0x00d9, ClassNotFoundException -> 0x00d9 }
        r6 = "put";	 Catch:{ ClassNotFoundException -> 0x00d9, ClassNotFoundException -> 0x00d9 }
        r7 = 2;	 Catch:{ ClassNotFoundException -> 0x00d9, ClassNotFoundException -> 0x00d9 }
        r7 = new java.lang.Class[r7];	 Catch:{ ClassNotFoundException -> 0x00d9, ClassNotFoundException -> 0x00d9 }
        r8 = javax.net.ssl.SSLSocket.class;	 Catch:{ ClassNotFoundException -> 0x00d9, ClassNotFoundException -> 0x00d9 }
        r7[r1] = r8;	 Catch:{ ClassNotFoundException -> 0x00d9, ClassNotFoundException -> 0x00d9 }
        r7[r0] = r4;	 Catch:{ ClassNotFoundException -> 0x00d9, ClassNotFoundException -> 0x00d9 }
        r4 = r3.getMethod(r6, r7);	 Catch:{ ClassNotFoundException -> 0x00d9, ClassNotFoundException -> 0x00d9 }
        r6 = "get";	 Catch:{ ClassNotFoundException -> 0x00d9, ClassNotFoundException -> 0x00d9 }
        r0 = new java.lang.Class[r0];	 Catch:{ ClassNotFoundException -> 0x00d9, ClassNotFoundException -> 0x00d9 }
        r7 = javax.net.ssl.SSLSocket.class;	 Catch:{ ClassNotFoundException -> 0x00d9, ClassNotFoundException -> 0x00d9 }
        r0[r1] = r7;	 Catch:{ ClassNotFoundException -> 0x00d9, ClassNotFoundException -> 0x00d9 }
        r0 = r3.getMethod(r6, r0);	 Catch:{ ClassNotFoundException -> 0x00d9, ClassNotFoundException -> 0x00d9 }
        r1 = new com.squareup.okhttp.internal.Platform$JdkWithJettyBootPlatform;	 Catch:{ ClassNotFoundException -> 0x00d9, ClassNotFoundException -> 0x00d9 }
        r1.<init>(r4, r0, r5, r2);	 Catch:{ ClassNotFoundException -> 0x00d9, ClassNotFoundException -> 0x00d9 }
        return r1;
    L_0x00d9:
        r0 = new com.squareup.okhttp.internal.Platform;
        r0.<init>();
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.squareup.okhttp.internal.Platform.findPlatform():com.squareup.okhttp.internal.Platform");
    }

    static byte[] concatLengthPrefixed(List<Protocol> list) {
        Buffer buffer = new Buffer();
        int size = list.size();
        for (int i = 0; i < size; i++) {
            Protocol protocol = (Protocol) list.get(i);
            if (protocol != Protocol.HTTP_1_0) {
                buffer.writeByte(protocol.toString().length());
                buffer.writeUtf8(protocol.toString());
            }
        }
        return buffer.readByteArray();
    }
}
