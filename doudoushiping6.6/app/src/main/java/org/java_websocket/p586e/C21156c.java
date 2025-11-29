package org.java_websocket.p586e;

import java.nio.channels.SelectionKey;
import java.nio.channels.SocketChannel;
import java.util.List;
import org.java_websocket.AbstractC21160f;
import org.java_websocket.AbstractC21179j;
import org.java_websocket.C21177h;
import org.java_websocket.drafts.Draft;

/* renamed from: org.java_websocket.e.c */
/* loaded from: classes.dex */
public class C21156c implements AbstractC21179j {
    @Override // org.java_websocket.AbstractC21179j
    /* renamed from: a */
    public void mo2582a() {
    }

    /* renamed from: b */
    public SocketChannel mo2581a(SocketChannel socketChannel, SelectionKey selectionKey) {
        return socketChannel;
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
}
