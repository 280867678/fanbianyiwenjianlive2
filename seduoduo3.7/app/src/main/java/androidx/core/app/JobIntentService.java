package androidx.core.app;

import android.app.Service;
import android.app.job.JobInfo;
import android.app.job.JobParameters;
import android.app.job.JobScheduler;
import android.app.job.JobServiceEngine;
import android.app.job.JobWorkItem;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.AsyncTask;
import android.os.Build;
import android.os.IBinder;
import android.os.PowerManager;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes.dex */
public abstract class JobIntentService extends Service {

    /* renamed from: a */
    public static final Object f3001a = new Object();

    /* renamed from: b */
    public static final HashMap<ComponentName, WorkEnqueuer> f3002b = new HashMap<>();

    /* renamed from: c */
    public CompatJobEngine f3003c;

    /* renamed from: d */
    public WorkEnqueuer f3004d;

    /* renamed from: e */
    public CommandProcessor f3005e;

    /* renamed from: f */
    public boolean f3006f = false;

    /* renamed from: g */
    public boolean f3007g = false;

    /* renamed from: h */
    public boolean f3008h = false;

    /* renamed from: i */
    public final ArrayList<CompatWorkItem> f3009i;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public interface CompatJobEngine {
        /* renamed from: a */
        IBinder mo40306a();

        /* renamed from: b */
        GenericWorkItem mo40305b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class CompatWorkEnqueuer extends WorkEnqueuer {

        /* renamed from: d */
        public final Context f3010d;

        /* renamed from: e */
        public final PowerManager.WakeLock f3011e;

        /* renamed from: f */
        public final PowerManager.WakeLock f3012f;

        /* renamed from: g */
        public boolean f3013g;

        /* renamed from: h */
        public boolean f3014h;

        public CompatWorkEnqueuer(Context context, ComponentName componentName) {
            super(componentName);
            this.f3010d = context.getApplicationContext();
            PowerManager powerManager = (PowerManager) context.getSystemService("power");
            this.f3011e = powerManager.newWakeLock(1, componentName.getClassName() + ":launch");
            this.f3011e.setReferenceCounted(false);
            this.f3012f = powerManager.newWakeLock(1, componentName.getClassName() + ":run");
            this.f3012f.setReferenceCounted(false);
        }

        @Override // androidx.core.app.JobIntentService.WorkEnqueuer
        /* renamed from: a */
        public void mo40303a() {
            synchronized (this) {
                if (this.f3014h) {
                    if (this.f3013g) {
                        this.f3011e.acquire(60000L);
                    }
                    this.f3014h = false;
                    this.f3012f.release();
                }
            }
        }

        @Override // androidx.core.app.JobIntentService.WorkEnqueuer
        /* renamed from: b */
        public void mo40301b() {
            synchronized (this) {
                if (!this.f3014h) {
                    this.f3014h = true;
                    this.f3012f.acquire(600000L);
                    this.f3011e.release();
                }
            }
        }

        @Override // androidx.core.app.JobIntentService.WorkEnqueuer
        /* renamed from: c */
        public void mo40300c() {
            synchronized (this) {
                this.f3013g = false;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public final class CompatWorkItem implements GenericWorkItem {

        /* renamed from: a */
        public final Intent f3015a;

        /* renamed from: b */
        public final int f3016b;

        public CompatWorkItem(Intent intent, int i) {
            this.f3015a = intent;
            this.f3016b = i;
        }

        @Override // androidx.core.app.JobIntentService.GenericWorkItem
        /* renamed from: e */
        public void mo40304e() {
            JobIntentService.this.stopSelf(this.f3016b);
        }

        @Override // androidx.core.app.JobIntentService.GenericWorkItem
        public Intent getIntent() {
            return this.f3015a;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public interface GenericWorkItem {
        /* renamed from: e */
        void mo40304e();

        Intent getIntent();
    }

    /* loaded from: classes.dex */
    static final class JobServiceEngineImpl extends JobServiceEngine implements CompatJobEngine {

        /* renamed from: a */
        public final JobIntentService f3017a;

        /* renamed from: b */
        public final Object f3018b = new Object();

        /* renamed from: c */
        public JobParameters f3019c;

        /* loaded from: classes.dex */
        final class WrapperWorkItem implements GenericWorkItem {

            /* renamed from: a */
            public final JobWorkItem f3020a;

            public WrapperWorkItem(JobWorkItem jobWorkItem) {
                this.f3020a = jobWorkItem;
            }

            @Override // androidx.core.app.JobIntentService.GenericWorkItem
            /* renamed from: e */
            public void mo40304e() {
                synchronized (JobServiceEngineImpl.this.f3018b) {
                    if (JobServiceEngineImpl.this.f3019c != null) {
                        JobServiceEngineImpl.this.f3019c.completeWork(this.f3020a);
                    }
                }
            }

            @Override // androidx.core.app.JobIntentService.GenericWorkItem
            public Intent getIntent() {
                return this.f3020a.getIntent();
            }
        }

        public JobServiceEngineImpl(JobIntentService jobIntentService) {
            super(jobIntentService);
            this.f3017a = jobIntentService;
        }

        @Override // androidx.core.app.JobIntentService.CompatJobEngine
        /* renamed from: a */
        public IBinder mo40306a() {
            return getBinder();
        }

        @Override // androidx.core.app.JobIntentService.CompatJobEngine
        /* renamed from: b */
        public GenericWorkItem mo40305b() {
            synchronized (this.f3018b) {
                if (this.f3019c == null) {
                    return null;
                }
                JobWorkItem dequeueWork = this.f3019c.dequeueWork();
                if (dequeueWork == null) {
                    return null;
                }
                dequeueWork.getIntent().setExtrasClassLoader(this.f3017a.getClassLoader());
                return new WrapperWorkItem(dequeueWork);
            }
        }

        @Override // android.app.job.JobServiceEngine
        public boolean onStartJob(JobParameters jobParameters) {
            this.f3019c = jobParameters;
            this.f3017a.m40313a(false);
            return true;
        }

        @Override // android.app.job.JobServiceEngine
        public boolean onStopJob(JobParameters jobParameters) {
            boolean b = this.f3017a.m40312b();
            synchronized (this.f3018b) {
                this.f3019c = null;
            }
            return b;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class JobWorkEnqueuer extends WorkEnqueuer {

        /* renamed from: d */
        public final JobInfo f3021d;

        /* renamed from: e */
        public final JobScheduler f3022e;

        public JobWorkEnqueuer(Context context, ComponentName componentName, int i) {
            super(componentName);
            m40302a(i);
            this.f3021d = new JobInfo.Builder(i, this.f3023a).setOverrideDeadline(0L).build();
            this.f3022e = (JobScheduler) context.getApplicationContext().getSystemService("jobscheduler");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static abstract class WorkEnqueuer {

        /* renamed from: a */
        public final ComponentName f3023a;

        /* renamed from: b */
        public boolean f3024b;

        /* renamed from: c */
        public int f3025c;

        public WorkEnqueuer(ComponentName componentName) {
            this.f3023a = componentName;
        }

        /* renamed from: a */
        public void mo40303a() {
        }

        /* renamed from: a */
        public void m40302a(int i) {
            if (!this.f3024b) {
                this.f3024b = true;
                this.f3025c = i;
            } else if (this.f3025c != i) {
                throw new IllegalArgumentException("Given job ID " + i + " is different than previous " + this.f3025c);
            }
        }

        /* renamed from: b */
        public void mo40301b() {
        }

        /* renamed from: c */
        public void mo40300c() {
        }
    }

    public JobIntentService() {
        if (Build.VERSION.SDK_INT >= 26) {
            this.f3009i = null;
        } else {
            this.f3009i = new ArrayList<>();
        }
    }

    /* renamed from: a */
    public static WorkEnqueuer m40315a(Context context, ComponentName componentName, boolean z, int i) {
        WorkEnqueuer workEnqueuer;
        WorkEnqueuer workEnqueuer2 = f3002b.get(componentName);
        if (workEnqueuer2 != null) {
            return workEnqueuer2;
        }
        if (Build.VERSION.SDK_INT < 26) {
            workEnqueuer = new CompatWorkEnqueuer(context, componentName);
        } else if (z) {
            workEnqueuer = new JobWorkEnqueuer(context, componentName, i);
        } else {
            throw new IllegalArgumentException("Can't be here without a job id");
        }
        WorkEnqueuer workEnqueuer3 = workEnqueuer;
        f3002b.put(componentName, workEnqueuer3);
        return workEnqueuer3;
    }

    /* renamed from: a */
    public abstract void m40314a(@NonNull Intent intent);

    /* renamed from: b */
    public boolean m40312b() {
        CommandProcessor commandProcessor = this.f3005e;
        if (commandProcessor != null) {
            commandProcessor.cancel(this.f3006f);
        }
        this.f3007g = true;
        return m40311c();
    }

    /* renamed from: c */
    public boolean m40311c() {
        return true;
    }

    /* renamed from: d */
    public void m40310d() {
        ArrayList<CompatWorkItem> arrayList = this.f3009i;
        if (arrayList != null) {
            synchronized (arrayList) {
                this.f3005e = null;
                if (this.f3009i != null && this.f3009i.size() > 0) {
                    m40313a(false);
                } else if (!this.f3008h) {
                    this.f3004d.mo40303a();
                }
            }
        }
    }

    @Override // android.app.Service
    public IBinder onBind(@NonNull Intent intent) {
        CompatJobEngine compatJobEngine = this.f3003c;
        if (compatJobEngine != null) {
            return compatJobEngine.mo40306a();
        }
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        if (Build.VERSION.SDK_INT >= 26) {
            this.f3003c = new JobServiceEngineImpl(this);
            this.f3004d = null;
            return;
        }
        this.f3003c = null;
        this.f3004d = m40315a(this, new ComponentName(this, JobIntentService.class), false, 0);
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        ArrayList<CompatWorkItem> arrayList = this.f3009i;
        if (arrayList != null) {
            synchronized (arrayList) {
                this.f3008h = true;
                this.f3004d.mo40303a();
            }
        }
    }

    @Override // android.app.Service
    public int onStartCommand(@Nullable Intent intent, int i, int i2) {
        if (this.f3009i == null) {
            return 2;
        }
        this.f3004d.mo40300c();
        synchronized (this.f3009i) {
            ArrayList<CompatWorkItem> arrayList = this.f3009i;
            if (intent == null) {
                intent = new Intent();
            }
            arrayList.add(new CompatWorkItem(intent, i2));
            m40313a(true);
        }
        return 3;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public final class CommandProcessor extends AsyncTask<Void, Void, Void> {
        public CommandProcessor() {
        }

        /* renamed from: a */
        public Void doInBackground(Void... voidArr) {
            while (true) {
                GenericWorkItem a = JobIntentService.this.m40316a();
                if (a == null) {
                    return null;
                }
                JobIntentService.this.m40314a(a.getIntent());
                a.mo40304e();
            }
        }

        /* renamed from: b */
        public void onPostExecute(Void r1) {
            JobIntentService.this.m40310d();
        }

        /* renamed from: a */
        public void onCancelled(Void r1) {
            JobIntentService.this.m40310d();
        }
    }

    /* renamed from: a */
    public void m40313a(boolean z) {
        if (this.f3005e == null) {
            this.f3005e = new CommandProcessor();
            WorkEnqueuer workEnqueuer = this.f3004d;
            if (workEnqueuer != null && z) {
                workEnqueuer.mo40301b();
            }
            this.f3005e.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
        }
    }

    /* renamed from: a */
    public GenericWorkItem m40316a() {
        CompatJobEngine compatJobEngine = this.f3003c;
        if (compatJobEngine != null) {
            return compatJobEngine.mo40305b();
        }
        synchronized (this.f3009i) {
            if (this.f3009i.size() <= 0) {
                return null;
            }
            return this.f3009i.remove(0);
        }
    }
}
