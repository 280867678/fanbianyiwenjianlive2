package com.coloros.ocs.base.common.api;

import android.os.Looper;
import android.os.Message;
import com.coloros.ocs.base.common.HandlerC1210a;
import com.coloros.ocs.base.common.constant.CommonStatusCodes;
import com.coloros.ocs.base.p055a.C1203b;
import com.coloros.ocs.base.task.TaskImpl;

public class TaskListenerHolder<T> {

    /* renamed from: a */
    private final String f1286a = TaskListenerHolder.class.getSimpleName();

    /* renamed from: b */
    private Looper f1287b;

    /* renamed from: c */
    private TaskImpl<T> f1288c;

    /* renamed from: d */
    private int f1289d;

    /* renamed from: e */
    private SuccessNotifier<T> f1290e;

    /* renamed from: f */
    private FailureNotifier<T> f1291f;

    /* renamed from: g */
    private TaskListenerHolder<T>.TaskListenerHandler f1292g;

    public interface FailureNotifier<T> {
        void onNotifyListenerFailed(TaskImpl<T> taskImpl, int i, String str);
    }

    public interface SuccessNotifier<T> {
        void notifyListener(TaskImpl<T> taskImpl);
    }

    public TaskListenerHolder(Looper looper, TaskImpl<T> taskImpl, SuccessNotifier<T> successNotifier, FailureNotifier<T> failureNotifier) {
        this.f1287b = looper;
        this.f1288c = taskImpl;
        this.f1290e = successNotifier;
        this.f1291f = failureNotifier;
        this.f1292g = new TaskListenerHandler(this.f1287b);
    }

    public TaskImpl<T> getTask() {
        return this.f1288c;
    }

    public FailureNotifier<T> getFailureNotifier() {
        return this.f1291f;
    }

    public void setErrorCode(int i) {
        this.f1289d = i;
        Message obtain = Message.obtain();
        obtain.what = 1;
        obtain.arg1 = this.f1289d;
        this.f1292g.sendMessage(obtain);
    }

    class TaskListenerHandler extends HandlerC1210a {
        public TaskListenerHandler(Looper looper) {
            super(looper);
        }

        public void handleMessage(Message message) {
            super.handleMessage(message);
            boolean z = true;
            if (message.what != 1) {
                z = false;
            }
            if (z) {
                TaskListenerHolder.m1623a(TaskListenerHolder.this, message.arg1);
                return;
            }
            throw new IllegalArgumentException();
        }
    }

    /* renamed from: a */
    static /* synthetic */ void m1623a(TaskListenerHolder taskListenerHolder, int i) {
        C1203b.m1595c(taskListenerHolder.f1286a, "errorCode ".concat(String.valueOf(i)));
        if (i != 0) {
            FailureNotifier<T> failureNotifier = taskListenerHolder.f1291f;
            if (failureNotifier != null) {
                failureNotifier.onNotifyListenerFailed(taskListenerHolder.f1288c, i, CommonStatusCodes.getStatusCodeString(i));
            }
        } else if (taskListenerHolder.f1290e != null) {
            C1203b.m1594b(taskListenerHolder.f1286a, "notifier is not null ");
            taskListenerHolder.f1290e.notifyListener(taskListenerHolder.f1288c);
        }
    }
}
