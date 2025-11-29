package org.apache.mina.core.future;

import com.wasai.apk.socket.ConnectManager;
import java.io.IOException;
import org.apache.mina.core.RuntimeIoException;
import org.apache.mina.core.session.IoSession;

/* loaded from: classes2.dex */
public class DefaultReadFuture extends DefaultIoFuture implements ReadFuture {
    private static final Object CLOSED = new Object();

    public DefaultReadFuture(IoSession ioSession) {
        super(ioSession);
    }

    @Override // org.apache.mina.core.future.ReadFuture
    public Object getMessage() {
        Object value;
        if (!isDone() || (value = getValue()) == CLOSED) {
            return null;
        }
        if (value instanceof RuntimeException) {
            throw ((RuntimeException) value);
        } else if (value instanceof Error) {
            throw ((Error) value);
        } else if (!(value instanceof IOException) && !(value instanceof Exception)) {
            return value;
        } else {
            throw new RuntimeIoException((Exception) value);
        }
    }

    @Override // org.apache.mina.core.future.ReadFuture
    public boolean isRead() {
        Object value;
        return isDone() && (value = getValue()) != CLOSED && !(value instanceof Throwable);
    }

    @Override // org.apache.mina.core.future.ReadFuture
    public boolean isClosed() {
        return isDone() && getValue() == CLOSED;
    }

    @Override // org.apache.mina.core.future.ReadFuture
    public Throwable getException() {
        if (!isDone()) {
            return null;
        }
        Object value = getValue();
        if (value instanceof Throwable) {
            return (Throwable) value;
        }
        return null;
    }

    @Override // org.apache.mina.core.future.ReadFuture
    public void setClosed() {
        setValue(CLOSED);
    }

    @Override // org.apache.mina.core.future.ReadFuture
    public void setRead(Object obj) {
        if (obj != null) {
            setValue(obj);
            return;
        }
        throw new IllegalArgumentException(ConnectManager.MESSAGE);
    }

    @Override // org.apache.mina.core.future.ReadFuture
    public void setException(Throwable th) {
        if (th != null) {
            setValue(th);
            return;
        }
        throw new IllegalArgumentException("exception");
    }

    @Override // org.apache.mina.core.future.DefaultIoFuture, org.apache.mina.core.future.IoFuture
    public ReadFuture await() throws InterruptedException {
        return (ReadFuture) super.await();
    }

    @Override // org.apache.mina.core.future.DefaultIoFuture, org.apache.mina.core.future.IoFuture
    public ReadFuture awaitUninterruptibly() {
        return (ReadFuture) super.awaitUninterruptibly();
    }

    @Override // org.apache.mina.core.future.DefaultIoFuture, org.apache.mina.core.future.IoFuture
    public ReadFuture addListener(IoFutureListener<?> ioFutureListener) {
        return (ReadFuture) super.addListener(ioFutureListener);
    }

    @Override // org.apache.mina.core.future.DefaultIoFuture, org.apache.mina.core.future.IoFuture
    public ReadFuture removeListener(IoFutureListener<?> ioFutureListener) {
        return (ReadFuture) super.removeListener(ioFutureListener);
    }
}
