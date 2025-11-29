package com.coloros.ocs.base.common.api;

import android.os.Looper;
import android.os.Message;
import com.coloros.ocs.base.a.b;
import com.coloros.ocs.base.common.a;
import com.coloros.ocs.base.common.constant.CommonStatusCodes;
import com.coloros.ocs.base.task.TaskImpl;

/* loaded from: classes2.dex */
public class TaskListenerHolder<T> {

    /* renamed from: a */
    private final String f476a = TaskListenerHolder.class.getSimpleName();

    /* renamed from: b */
    private Looper f477b;
    private TaskImpl<T> c;
    private int d;
    private SuccessNotifier<T> e;
    private FailureNotifier<T> f;
    private TaskListenerHolder<T>.TaskListenerHandler g;

    /* loaded from: classes2.dex */
    public interface FailureNotifier<T> {
        void onNotifyListenerFailed(TaskImpl<T> taskImpl, int i, String str);
    }

    /* loaded from: classes2.dex */
    public interface SuccessNotifier<T> {
        void notifyListener(TaskImpl<T> taskImpl);
    }

    public TaskListenerHolder(Looper looper, TaskImpl<T> taskImpl, SuccessNotifier<T> successNotifier, FailureNotifier<T> failureNotifier) {
        this.f477b = looper;
        this.c = taskImpl;
        this.e = successNotifier;
        this.f = failureNotifier;
        this.g = new TaskListenerHandler(this.f477b);
    }

    public TaskImpl<T> getTask() {
        return this.c;
    }

    public FailureNotifier<T> getFailureNotifier() {
        return this.f;
    }

    public void setErrorCode(int i) {
        this.d = i;
        Message obtain = Message.obtain();
        obtain.what = 1;
        obtain.arg1 = this.d;
        this.g.sendMessage(obtain);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class TaskListenerHandler extends a {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TaskListenerHandler(Looper looper) {
            super(looper);
            TaskListenerHolder.this = r1;
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            boolean z = true;
            if (message.what != 1) {
                z = false;
            }
            if (z) {
                TaskListenerHolder.a(TaskListenerHolder.this, message.arg1);
                return;
            }
            throw new IllegalArgumentException();
        }
    }

    static /* synthetic */ void a(TaskListenerHolder taskListenerHolder, int i) {
        b.c(taskListenerHolder.f476a, "errorCode ".concat(String.valueOf(i)));
        if (i != 0) {
            FailureNotifier<T> failureNotifier = taskListenerHolder.f;
            if (failureNotifier != null) {
                failureNotifier.onNotifyListenerFailed(taskListenerHolder.c, i, CommonStatusCodes.getStatusCodeString(i));
            }
        } else if (taskListenerHolder.e != null) {
            b.b(taskListenerHolder.f476a, "notifier is not null ");
            taskListenerHolder.e.notifyListener(taskListenerHolder.c);
        }
    }
}
