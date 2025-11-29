package org.java_websocket;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;

/* renamed from: org.java_websocket.e */
/* loaded from: classes.dex */
public class C21153e {
    /* renamed from: a */
    public static boolean m2701a(ByteBuffer byteBuffer, C21177h hVar, ByteChannel byteChannel) throws IOException {
        byteBuffer.clear();
        int read = byteChannel.read(byteBuffer);
        byteBuffer.flip();
        if (read != -1) {
            return read != 0;
        }
        hVar.m2592b();
        return false;
    }

    /* renamed from: a */
    public static boolean m2700a(ByteBuffer byteBuffer, C21177h hVar, AbstractC21180k kVar) throws IOException {
        byteBuffer.clear();
        int a = kVar.mo2577a(byteBuffer);
        byteBuffer.flip();
        if (a != -1) {
            return kVar.mo2575c();
        }
        hVar.m2592b();
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0063 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean m2699a(org.java_websocket.C21177h r4, java.nio.channels.ByteChannel r5) throws java.io.IOException {
        /*
            java.util.concurrent.BlockingQueue<java.nio.ByteBuffer> r0 = r4.f65767e
            java.lang.Object r0 = r0.peek()
            java.nio.ByteBuffer r0 = (java.nio.ByteBuffer) r0
            r1 = 0
            if (r0 != 0) goto L1c
            boolean r0 = r5 instanceof org.java_websocket.AbstractC21180k
            if (r0 == 0) goto L35
            r0 = r5
            org.java_websocket.k r0 = (org.java_websocket.AbstractC21180k) r0
            boolean r2 = r0.mo2578a()
            if (r2 == 0) goto L36
            r0.mo2576b()
            goto L36
        L1c:
            r5.write(r0)
            int r0 = r0.remaining()
            if (r0 <= 0) goto L26
            return r1
        L26:
            java.util.concurrent.BlockingQueue<java.nio.ByteBuffer> r0 = r4.f65767e
            r0.poll()
            java.util.concurrent.BlockingQueue<java.nio.ByteBuffer> r0 = r4.f65767e
            java.lang.Object r0 = r0.peek()
            java.nio.ByteBuffer r0 = (java.nio.ByteBuffer) r0
            if (r0 != 0) goto L1c
        L35:
            r0 = 0
        L36:
            if (r4 == 0) goto L6b
            java.util.concurrent.BlockingQueue<java.nio.ByteBuffer> r2 = r4.f65767e
            boolean r2 = r2.isEmpty()
            if (r2 == 0) goto L6b
            boolean r2 = r4.isFlushAndClose()
            if (r2 == 0) goto L6b
            org.java_websocket.drafts.Draft r2 = r4.getDraft()
            if (r2 == 0) goto L6b
            org.java_websocket.drafts.Draft r2 = r4.getDraft()
            org.java_websocket.WebSocket$Role r2 = r2.m2728d()
            if (r2 == 0) goto L6b
            org.java_websocket.drafts.Draft r2 = r4.getDraft()
            org.java_websocket.WebSocket$Role r2 = r2.m2728d()
            org.java_websocket.WebSocket$Role r3 = org.java_websocket.WebSocket.Role.SERVER
            if (r2 != r3) goto L6b
            monitor-enter(r4)
            r4.m2604a()     // Catch: java.lang.Throwable -> L68
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L68
            goto L6b
        L68:
            r5 = move-exception
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L68
            throw r5
        L6b:
            if (r0 == 0) goto L75
            org.java_websocket.k r5 = (org.java_websocket.AbstractC21180k) r5
            boolean r4 = r5.mo2578a()
            if (r4 != 0) goto L76
        L75:
            r1 = 1
        L76:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.java_websocket.C21153e.m2699a(org.java_websocket.h, java.nio.channels.ByteChannel):boolean");
    }
}
