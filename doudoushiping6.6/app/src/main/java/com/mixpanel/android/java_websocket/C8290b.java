package com.mixpanel.android.java_websocket;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;

/* renamed from: com.mixpanel.android.java_websocket.b */
/* loaded from: classes4.dex */
public class C8290b {
    /* renamed from: a */
    public static boolean m43239a(ByteBuffer byteBuffer, C8310e eVar, ByteChannel byteChannel) throws IOException {
        byteBuffer.clear();
        int read = byteChannel.read(byteBuffer);
        byteBuffer.flip();
        if (read != -1) {
            return read != 0;
        }
        eVar.m43114n();
        return false;
    }

    /* renamed from: a */
    public static boolean m43240a(ByteBuffer byteBuffer, C8310e eVar, AbstractC8316g gVar) throws IOException {
        byteBuffer.clear();
        int a = gVar.mo43081a(byteBuffer);
        byteBuffer.flip();
        if (a != -1) {
            return gVar.mo43079c();
        }
        eVar.m43114n();
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0051 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean m43241a(com.mixpanel.android.java_websocket.C8310e r4, java.nio.channels.ByteChannel r5) throws java.io.IOException {
        /*
            java.util.concurrent.BlockingQueue<java.nio.ByteBuffer> r0 = r4.f26660h
            java.lang.Object r0 = r0.peek()
            java.nio.ByteBuffer r0 = (java.nio.ByteBuffer) r0
            r1 = 0
            if (r0 != 0) goto L1c
            boolean r0 = r5 instanceof com.mixpanel.android.java_websocket.AbstractC8316g
            if (r0 == 0) goto L35
            r0 = r5
            com.mixpanel.android.java_websocket.g r0 = (com.mixpanel.android.java_websocket.AbstractC8316g) r0
            boolean r2 = r0.mo43082a()
            if (r2 == 0) goto L36
            r0.mo43080b()
            goto L36
        L1c:
            r5.write(r0)
            int r0 = r0.remaining()
            if (r0 <= 0) goto L26
            return r1
        L26:
            java.util.concurrent.BlockingQueue<java.nio.ByteBuffer> r0 = r4.f26660h
            r0.poll()
            java.util.concurrent.BlockingQueue<java.nio.ByteBuffer> r0 = r4.f26660h
            java.lang.Object r0 = r0.peek()
            java.nio.ByteBuffer r0 = (java.nio.ByteBuffer) r0
            if (r0 != 0) goto L1c
        L35:
            r0 = 0
        L36:
            java.util.concurrent.BlockingQueue<java.nio.ByteBuffer> r2 = r4.f26660h
            boolean r2 = r2.isEmpty()
            if (r2 == 0) goto L59
            boolean r2 = r4.mo43120h()
            if (r2 == 0) goto L59
            com.mixpanel.android.java_websocket.drafts.Draft r2 = r4.mo43118j()
            com.mixpanel.android.java_websocket.WebSocket$Role r2 = r2.m43174d()
            com.mixpanel.android.java_websocket.WebSocket$Role r3 = com.mixpanel.android.java_websocket.WebSocket.Role.SERVER
            if (r2 != r3) goto L59
            monitor-enter(r4)
            r4.m43115m()     // Catch: java.lang.Throwable -> L56
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L56
            goto L59
        L56:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L56
            throw r5
        L59:
            r4 = 1
            if (r0 == 0) goto L66
            com.mixpanel.android.java_websocket.g r5 = (com.mixpanel.android.java_websocket.AbstractC8316g) r5
            boolean r5 = r5.mo43082a()
            if (r5 != 0) goto L65
            goto L66
        L65:
            r4 = 0
        L66:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mixpanel.android.java_websocket.C8290b.m43241a(com.mixpanel.android.java_websocket.e, java.nio.channels.ByteChannel):boolean");
    }
}
