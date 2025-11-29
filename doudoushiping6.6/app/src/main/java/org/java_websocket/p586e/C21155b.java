package org.java_websocket.p586e;

import java.io.IOException;
import java.nio.channels.ByteChannel;
import java.nio.channels.SelectionKey;
import java.nio.channels.SocketChannel;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLEngine;
import org.java_websocket.AbstractC21160f;
import org.java_websocket.AbstractC21179j;
import org.java_websocket.C21149d;
import org.java_websocket.C21177h;
import org.java_websocket.drafts.Draft;

/* renamed from: org.java_websocket.e.b */
/* loaded from: classes.dex */
public class C21155b implements AbstractC21179j {

    /* renamed from: a */
    protected SSLContext f65671a;

    /* renamed from: b */
    protected ExecutorService f65672b;

    public C21155b(SSLContext sSLContext) {
        this(sSLContext, Executors.newSingleThreadScheduledExecutor());
    }

    public C21155b(SSLContext sSLContext, ExecutorService executorService) {
        if (sSLContext == null || executorService == null) {
            throw new IllegalArgumentException();
        }
        this.f65671a = sSLContext;
        this.f65672b = executorService;
    }

    @Override // org.java_websocket.AbstractC21179j
    /* renamed from: a */
    public ByteChannel mo2581a(SocketChannel socketChannel, SelectionKey selectionKey) throws IOException {
        SSLEngine createSSLEngine = this.f65671a.createSSLEngine();
        ArrayList arrayList = new ArrayList(Arrays.asList(createSSLEngine.getEnabledCipherSuites()));
        arrayList.remove("TLS_ECDHE_RSA_WITH_AES_128_GCM_SHA256");
        createSSLEngine.setEnabledCipherSuites((String[]) arrayList.toArray(new String[arrayList.size()]));
        createSSLEngine.setUseClientMode(false);
        return new C21149d(socketChannel, createSSLEngine, this.f65672b, selectionKey);
    }

    @Override // org.java_websocket.AbstractC21179j
    /* renamed from: b */
    public C21177h mo2605a(AbstractC21160f fVar, Draft draft) {
        return new C21177h(fVar, draft);
    }

    @Override // org.java_websocket.AbstractC21179j
    /* renamed from: b */
    public C21177h mo2606a(AbstractC21160f fVar, List<Draft> list) {
        return new C21177h(fVar, list);
    }

    @Override // org.java_websocket.AbstractC21179j
    /* renamed from: a */
    public void mo2582a() {
        this.f65672b.shutdown();
    }
}
