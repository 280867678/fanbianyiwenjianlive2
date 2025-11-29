package com.coloros.ocs.base.common.api;

import android.os.Looper;
import android.os.Message;
import com.coloros.ocs.base.common.HandlerC1611a;
import com.coloros.ocs.base.common.constant.CommonStatusCodes;
import com.coloros.ocs.base.p026a.C1603b;
import com.coloros.ocs.base.task.TaskImpl;

/* loaded from: classes7.dex */
public class TaskListenerHolder<T> {

    /* renamed from: a */
    private final String f972a = TaskListenerHolder.class.getSimpleName();

    /* renamed from: b */
    private Looper f973b;

    /* renamed from: c */
    private TaskImpl<T> f974c;

    /* renamed from: d */
    private int f975d;

    /* renamed from: e */
    private SuccessNotifier<T> f976e;

    /* renamed from: f */
    private FailureNotifier<T> f977f;

    /* renamed from: g */
    private TaskListenerHolder<T>.TaskListenerHandler f978g;

    /* loaded from: classes7.dex */
    public interface FailureNotifier<T> {
        void onNotifyListenerFailed(TaskImpl<T> taskImpl, int i, String str);
    }

    /* loaded from: classes7.dex */
    public interface SuccessNotifier<T> {
        void notifyListener(TaskImpl<T> taskImpl);
    }

    public TaskListenerHolder(Looper looper, TaskImpl<T> taskImpl, SuccessNotifier<T> successNotifier, FailureNotifier<T> failureNotifier) {
        this.f973b = looper;
        this.f974c = taskImpl;
        this.f976e = successNotifier;
        this.f977f = failureNotifier;
        this.f978g = new TaskListenerHandler(this.f973b);
    }

    public TaskImpl<T> getTask() {
        return this.f974c;
    }

    public SuccessNotifier getOnTaskSuccessListener() {
        return this.f976e;
    }

    public FailureNotifier<T> getFailureNotifier() {
        return this.f977f;
    }

    public Looper getLooper() {
        return this.f973b;
    }

    public void setErrorCode(int i) {
        this.f975d = i;
        Message obtain = Message.obtain();
        obtain.what = 1;
        obtain.arg1 = this.f975d;
        this.f978g.sendMessage(obtain);
    }

    /* loaded from: classes7.dex */
    class TaskListenerHandler extends HandlerC1611a {
        public TaskListenerHandler(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            boolean z = true;
            if (message.what != 1) {
                z = false;
            }
            if (z) {
                TaskListenerHolder.m1711a(TaskListenerHolder.this, message.arg1);
                return;
            }
            throw new IllegalArgumentException();
        }
    }

    /* renamed from: a */
    static /* synthetic */ void m1711a(TaskListenerHolder taskListenerHolder, int i) {
        C1603b.m1742c(taskListenerHolder.f972a, "errorCode ".concat(String.valueOf(i)));
        if (i != 0) {
            FailureNotifier<T> failureNotifier = taskListenerHolder.f977f;
            if (failureNotifier != null) {
                failureNotifier.onNotifyListenerFailed(taskListenerHolder.f974c, i, CommonStatusCodes.getStatusCodeString(i));
            }
        } else if (taskListenerHolder.f976e != null) {
            C1603b.m1743b(taskListenerHolder.f972a, "notifier is not null ");
            taskListenerHolder.f976e.notifyListener(taskListenerHolder.f974c);
        }
    }
}
