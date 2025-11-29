package com.lody.virtual.client.hook.proxies.job;

import android.annotation.TargetApi;
import android.app.job.JobInfo;
import android.os.Build;
import com.lody.virtual.client.hook.base.BinderInvocationProxy;
import com.lody.virtual.client.hook.base.MethodProxy;
import com.lody.virtual.client.ipc.VJobScheduler;
import com.lody.virtual.helper.utils.ComponentUtils;
import java.lang.reflect.Method;
import mirror.RefInt;
import mirror.RefObject;
import mirror.android.app.job.IJobScheduler;
import mirror.android.app.job.JobWorkItem;

@TargetApi(21)
/* loaded from: classes2.dex */
public class JobServiceStub extends BinderInvocationProxy {

    /* loaded from: classes2.dex */
    private class cancel extends MethodProxy {
        public cancel() {
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public Object call(Object obj, Method method, Object... objArr) throws Throwable {
            VJobScheduler.get().cancel(((Integer) objArr[0]).intValue());
            return 0;
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public String getMethodName() {
            return "cancel";
        }
    }

    /* loaded from: classes2.dex */
    private class cancelAll extends MethodProxy {
        public cancelAll() {
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public Object call(Object obj, Method method, Object... objArr) throws Throwable {
            VJobScheduler.get().cancelAll();
            return 0;
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public String getMethodName() {
            return "cancelAll";
        }
    }

    /* loaded from: classes2.dex */
    private class enqueue extends MethodProxy {
        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public Object call(Object obj, Method method, Object... objArr) throws Throwable {
            return Integer.valueOf(VJobScheduler.get().enqueue((JobInfo) objArr[0], JobServiceStub.this.redirect(objArr[1], MethodProxy.getAppPkg())));
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public String getMethodName() {
            return "enqueue";
        }

        public enqueue() {
        }
    }

    /* loaded from: classes2.dex */
    private class getAllPendingJobs extends MethodProxy {
        public getAllPendingJobs() {
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public Object call(Object obj, Method method, Object... objArr) throws Throwable {
            return VJobScheduler.get().getAllPendingJobs();
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public String getMethodName() {
            return "getAllPendingJobs";
        }
    }

    /* loaded from: classes2.dex */
    private class getPendingJob extends MethodProxy {
        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public Object call(Object obj, Method method, Object... objArr) throws Throwable {
            return VJobScheduler.get().getPendingJob(((Integer) objArr[0]).intValue());
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public String getMethodName() {
            return "getPendingJob";
        }

        public getPendingJob() {
        }
    }

    /* loaded from: classes2.dex */
    private class schedule extends MethodProxy {
        public schedule() {
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public Object call(Object obj, Method method, Object... objArr) throws Throwable {
            return Integer.valueOf(VJobScheduler.get().schedule((JobInfo) objArr[0]));
        }

        @Override // com.lody.virtual.client.hook.base.MethodProxy
        public String getMethodName() {
            return "schedule";
        }
    }

    public JobServiceStub() {
        super(IJobScheduler.Stub.asInterface, "jobscheduler");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Object redirect(Object obj, String str) {
        if (obj == null) {
            return null;
        }
        Object newInstance = JobWorkItem.ctor.newInstance(ComponentUtils.redirectIntentSender(4, str, JobWorkItem.getIntent.call(obj, new Object[0]), null));
        RefInt refInt = JobWorkItem.mWorkId;
        refInt.set(newInstance, refInt.get(obj));
        RefObject<Object> refObject = JobWorkItem.mGrants;
        refObject.set(newInstance, refObject.get(obj));
        RefInt refInt2 = JobWorkItem.mDeliveryCount;
        refInt2.set(newInstance, refInt2.get(obj));
        return newInstance;
    }

    @Override // com.lody.virtual.client.hook.base.MethodInvocationProxy
    public void onBindMethods() {
        super.onBindMethods();
        addMethodProxy(new schedule());
        addMethodProxy(new getAllPendingJobs());
        addMethodProxy(new cancelAll());
        addMethodProxy(new cancel());
        if (Build.VERSION.SDK_INT >= 24) {
            addMethodProxy(new getPendingJob());
        }
        if (Build.VERSION.SDK_INT >= 26) {
            addMethodProxy(new enqueue());
        }
    }
}
