package org.apache.mina.core.future;

import org.apache.mina.core.session.IoSession;

/* loaded from: classes2.dex */
public class DefaultWriteFuture extends DefaultIoFuture implements WriteFuture {
    public static WriteFuture newWrittenFuture(IoSession ioSession) {
        DefaultWriteFuture defaultWriteFuture = new DefaultWriteFuture(ioSession);
        defaultWriteFuture.setWritten();
        return defaultWriteFuture;
    }

    public static WriteFuture newNotWrittenFuture(IoSession ioSession, Throwable th) {
        DefaultWriteFuture defaultWriteFuture = new DefaultWriteFuture(ioSession);
        defaultWriteFuture.setException(th);
        return defaultWriteFuture;
    }

    public DefaultWriteFuture(IoSession ioSession) {
        super(ioSession);
    }

    @Override // org.apache.mina.core.future.WriteFuture
    public boolean isWritten() {
        if (!isDone()) {
            return false;
        }
        Object value = getValue();
        if (value instanceof Boolean) {
            return ((Boolean) value).booleanValue();
        }
        return false;
    }

    @Override // org.apache.mina.core.future.WriteFuture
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

    @Override // org.apache.mina.core.future.WriteFuture
    public void setWritten() {
        setValue(Boolean.TRUE);
    }

    @Override // org.apache.mina.core.future.WriteFuture
    public void setException(Throwable th) {
        if (th != null) {
            setValue(th);
            return;
        }
        throw new IllegalArgumentException("exception");
    }

    @Override // org.apache.mina.core.future.DefaultIoFuture, org.apache.mina.core.future.IoFuture
    public WriteFuture await() throws InterruptedException {
        return (WriteFuture) super.await();
    }

    @Override // org.apache.mina.core.future.DefaultIoFuture, org.apache.mina.core.future.IoFuture
    public WriteFuture awaitUninterruptibly() {
        return (WriteFuture) super.awaitUninterruptibly();
    }

    @Override // org.apache.mina.core.future.DefaultIoFuture, org.apache.mina.core.future.IoFuture
    public WriteFuture addListener(IoFutureListener<?> ioFutureListener) {
        return (WriteFuture) super.addListener(ioFutureListener);
    }

    @Override // org.apache.mina.core.future.DefaultIoFuture, org.apache.mina.core.future.IoFuture
    public WriteFuture removeListener(IoFutureListener<?> ioFutureListener) {
        return (WriteFuture) super.removeListener(ioFutureListener);
    }
}
