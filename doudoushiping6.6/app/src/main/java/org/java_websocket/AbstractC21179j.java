package org.java_websocket;

import java.io.IOException;
import java.nio.channels.ByteChannel;
import java.nio.channels.SelectionKey;
import java.nio.channels.SocketChannel;
import java.util.List;
import org.java_websocket.drafts.Draft;

/* renamed from: org.java_websocket.j */
/* loaded from: classes.dex */
public interface AbstractC21179j extends AbstractC21176g {
    /* renamed from: a */
    ByteChannel mo2581a(SocketChannel socketChannel, SelectionKey selectionKey) throws IOException;

    /* renamed from: a */
    void mo2582a();

    /* renamed from: b */
    C21177h mo2580b(AbstractC21160f fVar, List<Draft> list);

    /* renamed from: b */
    C21177h mo2579b(AbstractC21160f fVar, Draft draft);
}
