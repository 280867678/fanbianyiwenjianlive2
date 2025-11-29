package p477jc.dtoast.inner;

import android.os.Handler;
import android.os.Message;
import android.support.annotation.AbstractC0208af;
import java.util.LinkedList;

/* renamed from: jc.dtoast.inner.SystemTN */
/* loaded from: classes3.dex */
class SystemTN extends Handler {
    static final int REMOVE = 2;
    private final LinkedList<SystemToast> toastQueue;

    private SystemTN() {
        this.toastQueue = new LinkedList<>();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static SystemTN instance() {
        return SingletonHolder.mTn;
    }

    /* renamed from: jc.dtoast.inner.SystemTN$SingletonHolder */
    /* loaded from: classes2.dex */
    private static class SingletonHolder {
        private static final SystemTN mTn = new SystemTN();

        private SingletonHolder() {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void add(SystemToast systemToast) {
        SystemToast clone;
        if (systemToast != null && (clone = systemToast.clone()) != null) {
            notifyNewToastComeIn(clone);
        }
    }

    private boolean isShowing() {
        return this.toastQueue.size() > 0;
    }

    private void notifyNewToastComeIn(@AbstractC0208af SystemToast systemToast) {
        boolean isShowing = isShowing();
        this.toastQueue.add(systemToast);
        if (!isShowing) {
            showNextToast();
        } else if (this.toastQueue.size() == 2) {
            SystemToast peek = this.toastQueue.peek();
            if (systemToast.getPriority() >= peek.getPriority()) {
                sendRemoveMsg(peek);
            }
        }
    }

    private void remove(SystemToast systemToast) {
        this.toastQueue.remove(systemToast);
        systemToast.cancelInternal();
        showNextToast();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void cancelAll() {
        removeMessages(2);
        if (!this.toastQueue.isEmpty()) {
            this.toastQueue.peek().cancelInternal();
        }
        this.toastQueue.clear();
    }

    private void showNextToast() {
        if (!this.toastQueue.isEmpty()) {
            SystemToast peek = this.toastQueue.peek();
            if (peek == null) {
                this.toastQueue.poll();
                showNextToast();
            } else if (this.toastQueue.size() <= 1) {
                displayToast(peek);
            } else if (this.toastQueue.get(1).getPriority() >= peek.getPriority()) {
                this.toastQueue.remove(peek);
                showNextToast();
            } else {
                displayToast(peek);
            }
        }
    }

    private void sendRemoveMsgDelay(SystemToast systemToast) {
        removeMessages(2);
        Message obtainMessage = obtainMessage(2);
        obtainMessage.obj = systemToast;
        sendMessageDelayed(obtainMessage, systemToast.getDuration());
    }

    private void sendRemoveMsg(SystemToast systemToast) {
        removeMessages(2);
        Message obtainMessage = obtainMessage(2);
        obtainMessage.obj = systemToast;
        sendMessage(obtainMessage);
    }

    private void displayToast(@AbstractC0208af SystemToast systemToast) {
        systemToast.showInternal();
        sendRemoveMsgDelay(systemToast);
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        if (message != null && message.what == 2) {
            remove((SystemToast) message.obj);
        }
    }
}
