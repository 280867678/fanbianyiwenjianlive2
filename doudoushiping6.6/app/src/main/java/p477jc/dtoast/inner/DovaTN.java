package p477jc.dtoast.inner;

import android.app.Activity;
import android.os.Handler;
import android.os.Message;
import android.support.annotation.AbstractC0208af;
import android.view.View;
import android.view.ViewManager;
import android.view.ViewParent;
import android.view.WindowManager;
import java.util.Comparator;
import java.util.Iterator;
import p477jc.dtoast.DUtil;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: jc.dtoast.inner.DovaTN */
/* loaded from: classes3.dex */
public class DovaTN extends Handler {
    private static final int REMOVE = 2;
    private final DPriorityQueue<DovaToast> toastQueue;

    private DovaTN() {
        this.toastQueue = new DPriorityQueue<>(new Comparator<DovaToast>() { // from class: jc.dtoast.inner.DovaTN.1
            public int compare(DovaToast dovaToast, DovaToast dovaToast2) {
                if (dovaToast2.isShowing()) {
                    return 1;
                }
                if (dovaToast.getTimestamp() == dovaToast2.getTimestamp()) {
                    return 0;
                }
                return dovaToast.getTimestamp() < dovaToast2.getTimestamp() ? -1 : 1;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static DovaTN instance() {
        return SingletonHolder.mTn;
    }

    /* renamed from: jc.dtoast.inner.DovaTN$SingletonHolder */
    /* loaded from: classes3.dex */
    private static class SingletonHolder {
        private static final DovaTN mTn = new DovaTN();

        private SingletonHolder() {
        }
    }

    public void add(DovaToast dovaToast) {
        DovaToast clone;
        if (dovaToast != null && (clone = dovaToast.clone()) != null) {
            notifyNewToastComeIn(clone);
        }
    }

    private boolean isShowing() {
        return this.toastQueue.size() > 0;
    }

    private void notifyNewToastComeIn(@AbstractC0208af DovaToast dovaToast) {
        boolean isShowing = isShowing();
        if (dovaToast.getTimestamp() <= 0) {
            dovaToast.setTimestamp(System.currentTimeMillis());
        }
        this.toastQueue.add(dovaToast);
        if (!isShowing) {
            showNextToast();
        } else if (this.toastQueue.size() == 2) {
            DovaToast peek = this.toastQueue.peek();
            if (dovaToast.getPriority() >= peek.getPriority()) {
                sendRemoveMsg(peek);
            }
        }
    }

    private void remove(DovaToast dovaToast) {
        this.toastQueue.remove(dovaToast);
        removeInternal(dovaToast);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void cancelAll() {
        removeMessages(2);
        if (!this.toastQueue.isEmpty()) {
            removeInternal(this.toastQueue.peek());
        }
        this.toastQueue.clear();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void cancelActivityToast(Activity activity) {
        if (activity != null) {
            Iterator<DovaToast> it2 = this.toastQueue.iterator();
            while (it2.hasNext()) {
                DovaToast next = it2.next();
                if ((next instanceof ActivityToast) && next.getContext() == activity) {
                    remove(next);
                }
            }
        }
    }

    private void removeInternal(DovaToast dovaToast) {
        if (dovaToast != null && dovaToast.isShowing()) {
            WindowManager wMManager = dovaToast.getWMManager();
            if (wMManager != null) {
                try {
                    DUtil.log("removeInternal: removeView");
                    wMManager.removeViewImmediate(dovaToast.getViewInternal());
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            dovaToast.isShowing = false;
        }
    }

    private void showNextToast() {
        if (!this.toastQueue.isEmpty()) {
            DovaToast peek = this.toastQueue.peek();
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

    private void sendRemoveMsgDelay(DovaToast dovaToast) {
        removeMessages(2);
        Message obtainMessage = obtainMessage(2);
        obtainMessage.obj = dovaToast;
        sendMessageDelayed(obtainMessage, dovaToast.getDuration());
    }

    private void sendRemoveMsg(DovaToast dovaToast) {
        removeMessages(2);
        Message obtainMessage = obtainMessage(2);
        obtainMessage.obj = dovaToast;
        sendMessage(obtainMessage);
    }

    private void displayToast(@AbstractC0208af DovaToast dovaToast) {
        WindowManager wMManager = dovaToast.getWMManager();
        if (wMManager != null) {
            View viewInternal = dovaToast.getViewInternal();
            if (viewInternal == null) {
                this.toastQueue.remove(dovaToast);
                showNextToast();
                return;
            }
            ViewParent parent = viewInternal.getParent();
            if (parent instanceof ViewManager) {
                ((ViewManager) parent).removeView(viewInternal);
            }
            try {
                DUtil.log("displayToast: addView");
                wMManager.addView(viewInternal, dovaToast.getWMParams());
                dovaToast.isShowing = true;
                sendRemoveMsgDelay(dovaToast);
            } catch (Exception e) {
                if ((e instanceof WindowManager.BadTokenException) && e.getMessage() != null && (e.getMessage().contains("token null is not valid") || e.getMessage().contains("is your activity running"))) {
                    if (dovaToast instanceof ActivityToast) {
                        DovaToast.Count4BadTokenException = 0L;
                    } else {
                        DovaToast.Count4BadTokenException++;
                        if (dovaToast.getContext() instanceof Activity) {
                            this.toastQueue.remove(dovaToast);
                            removeMessages(2);
                            dovaToast.isShowing = false;
                            try {
                                wMManager.removeViewImmediate(viewInternal);
                            } catch (Exception unused) {
                                DUtil.log("windowManager removeViewImmediate error.Do not care this!");
                            }
                            new ActivityToast(dovaToast.getContext()).setTimestamp(dovaToast.getTimestamp()).setView(viewInternal).setDuration(dovaToast.getDuration()).setGravity(dovaToast.getGravity(), dovaToast.getXOffset(), dovaToast.getYOffset()).show();
                            return;
                        }
                    }
                }
                e.printStackTrace();
            }
        }
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        if (message != null && message.what == 2) {
            remove((DovaToast) message.obj);
            showNextToast();
        }
    }
}
