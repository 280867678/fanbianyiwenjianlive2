package com.lody.virtual.client.stub;

import android.annotation.TargetApi;
import android.app.Service;
import android.app.job.IJobCallback;
import android.app.job.IJobService;
import android.app.job.JobParameters;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.Log;
import com.lody.virtual.client.core.InvocationStubManager;
import com.lody.virtual.client.hook.proxies.p367am.ActivityManagerStub;
import com.lody.virtual.helper.collection.SparseArray;
import com.lody.virtual.p369os.VUserHandle;
import com.lody.virtual.server.job.VJobSchedulerService;
import java.util.Map;

@TargetApi(21)
/* loaded from: classes2.dex */
public class StubJob extends Service {
    public static final String TAG = "StubJob";
    public JobScheduler mScheduler;
    public final SparseArray<JobSession> mJobSessions = new SparseArray<>();
    public final IJobService mService = new IJobService.Stub() { // from class: com.lody.virtual.client.stub.StubJob.1
        @Override // android.app.job.IJobService
        public void startJob(JobParameters jobParameters) throws RemoteException {
            int jobId = jobParameters.getJobId();
            IJobCallback asInterface = IJobCallback.Stub.asInterface(mirror.android.app.job.JobParameters.callback.get(jobParameters));
            Map.Entry<VJobSchedulerService.JobId, VJobSchedulerService.JobConfig> findJobByVirtualJobId = VJobSchedulerService.get().findJobByVirtualJobId(jobId);
            if (findJobByVirtualJobId == null) {
                StubJob.this.emptyCallback(asInterface, jobId);
                StubJob.this.mScheduler.cancel(jobId);
                return;
            }
            VJobSchedulerService.JobId key = findJobByVirtualJobId.getKey();
            VJobSchedulerService.JobConfig value = findJobByVirtualJobId.getValue();
            synchronized (StubJob.this.mJobSessions) {
                if (((JobSession) StubJob.this.mJobSessions.get(jobId)) != null) {
                    StubJob.this.emptyCallback(asInterface, jobId);
                } else {
                    JobSession jobSession = new JobSession(jobId, asInterface, jobParameters);
                    mirror.android.app.job.JobParameters.callback.set(jobParameters, jobSession.asBinder());
                    mirror.android.app.job.JobParameters.jobId.set(jobParameters, key.clientJobId);
                    Intent intent = new Intent();
                    intent.setComponent(new ComponentName(key.packageName, value.serviceName));
                    intent.putExtra("_VA_|_user_id_", VUserHandle.getUserId(key.vuid));
                    if (StubJob.this.bindService(intent, jobSession, 0)) {
                        StubJob.this.mJobSessions.put(jobId, jobSession);
                    } else {
                        StubJob.this.emptyCallback(asInterface, jobId);
                        StubJob.this.mScheduler.cancel(jobId);
                        VJobSchedulerService.get().cancel(jobId);
                    }
                }
            }
        }

        @Override // android.app.job.IJobService
        public void stopJob(JobParameters jobParameters) throws RemoteException {
            int jobId = jobParameters.getJobId();
            synchronized (StubJob.this.mJobSessions) {
                JobSession jobSession = (JobSession) StubJob.this.mJobSessions.get(jobId);
                if (jobSession != null) {
                    jobSession.stopSession();
                }
            }
        }
    };

    /* loaded from: classes2.dex */
    private final class JobSession extends IJobCallback.Stub implements ServiceConnection {
        public IJobCallback clientCallback;
        public IJobService clientJobService;
        public int jobId;
        public JobParameters jobParams;

        public JobSession(int i, IJobCallback iJobCallback, JobParameters jobParameters) {
            this.jobId = i;
            this.clientCallback = iJobCallback;
            this.jobParams = jobParameters;
        }

        @Override // android.app.job.IJobCallback
        public void acknowledgeStartMessage(int i, boolean z) throws RemoteException {
            this.clientCallback.acknowledgeStartMessage(i, z);
        }

        @Override // android.app.job.IJobCallback
        public void acknowledgeStopMessage(int i, boolean z) throws RemoteException {
            this.clientCallback.acknowledgeStopMessage(i, z);
        }

        public void forceFinishJob() {
            try {
                try {
                    this.clientCallback.jobFinished(this.jobId, false);
                } catch (RemoteException e) {
                    e.printStackTrace();
                }
            } finally {
                stopSession();
            }
        }

        @Override // android.app.job.IJobCallback
        public void jobFinished(int i, boolean z) throws RemoteException {
            this.clientCallback.jobFinished(i, z);
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            this.clientJobService = IJobService.Stub.asInterface(iBinder);
            IJobService iJobService = this.clientJobService;
            if (iJobService == null) {
                StubJob.this.emptyCallback(this.clientCallback, this.jobId);
                stopSession();
                return;
            }
            try {
                iJobService.startJob(this.jobParams);
            } catch (RemoteException e) {
                forceFinishJob();
                e.printStackTrace();
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
        }

        public void stopSession() {
            IJobService iJobService = this.clientJobService;
            if (iJobService != null) {
                try {
                    iJobService.stopJob(this.jobParams);
                } catch (RemoteException e) {
                    e.printStackTrace();
                }
            }
            StubJob.this.mJobSessions.remove(this.jobId);
            StubJob.this.unbindService(this);
        }
    }

    public static /* synthetic */ String access$300() {
        return TAG;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void emptyCallback(IJobCallback iJobCallback, int i) {
        try {
            iJobCallback.acknowledgeStartMessage(i, false);
            iJobCallback.jobFinished(i, false);
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return this.mService.asBinder();
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        InvocationStubManager.getInstance().checkEnv(ActivityManagerStub.class);
        this.mScheduler = (JobScheduler) getSystemService("jobscheduler");
        Log.d("Q_M", "StubJob-->onCreate");
    }
}
