package cn.jiguang.d.c;

import java.net.SocketTimeoutException;
import java.nio.channels.SelectableChannel;
import java.nio.channels.SelectionKey;
import java.nio.channels.Selector;

/* loaded from: classes.dex */
class a {
    protected long a;
    protected SelectionKey b;

    /* JADX INFO: Access modifiers changed from: protected */
    public a(SelectableChannel selectableChannel, long j) {
        Throwable th;
        Selector selector;
        this.a = j;
        try {
            selector = Selector.open();
            try {
                selectableChannel.configureBlocking(false);
                this.b = selectableChannel.register(selector, 1);
            } catch (Throwable th2) {
                th = th2;
                if (selector != null) {
                    selector.close();
                }
                selectableChannel.close();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            selector = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static void a(SelectionKey selectionKey, long j) {
        long currentTimeMillis = j - System.currentTimeMillis();
        int i = (currentTimeMillis > 0L ? 1 : (currentTimeMillis == 0L ? 0 : -1));
        if ((i > 0 ? selectionKey.selector().select(currentTimeMillis) : i == 0 ? selectionKey.selector().selectNow() : 0) == 0) {
            throw new SocketTimeoutException();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void a() {
        this.b.selector().close();
        this.b.channel().close();
    }
}
