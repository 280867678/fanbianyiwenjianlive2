package org.java_websocket.p586e;

import java.io.IOException;
import java.nio.channels.ByteChannel;
import java.nio.channels.SelectionKey;
import java.nio.channels.SocketChannel;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLEngine;
import org.java_websocket.C21149d;

/* renamed from: org.java_websocket.e.a */
/* loaded from: classes.dex */
public class C21154a extends C21155b {

    /* renamed from: c */
    private final String[] f65669c;

    /* renamed from: d */
    private final String[] f65670d;

    public C21154a(SSLContext sSLContext, String[] strArr, String[] strArr2) {
        this(sSLContext, Executors.newSingleThreadScheduledExecutor(), strArr, strArr2);
    }

    public C21154a(SSLContext sSLContext, ExecutorService executorService, String[] strArr, String[] strArr2) {
        super(sSLContext, executorService);
        this.f65669c = strArr;
        this.f65670d = strArr2;
    }

    @Override // org.java_websocket.p586e.C21155b, org.java_websocket.AbstractC21179j
    /* renamed from: a */
    public ByteChannel mo2581a(SocketChannel socketChannel, SelectionKey selectionKey) throws IOException {
        SSLEngine createSSLEngine = this.f65671a.createSSLEngine();
        String[] strArr = this.f65669c;
        if (strArr != null) {
            createSSLEngine.setEnabledProtocols(strArr);
        }
        String[] strArr2 = this.f65670d;
        if (strArr2 != null) {
            createSSLEngine.setEnabledCipherSuites(strArr2);
        }
        createSSLEngine.setUseClientMode(false);
        return new C21149d(socketChannel, createSSLEngine, this.f65672b, selectionKey);
    }
}
