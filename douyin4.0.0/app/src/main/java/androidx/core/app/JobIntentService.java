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
import androidx.annotation.RequiresApi;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes.dex */
public abstract class JobIntentService extends Service {

    /* renamed from: a */
    static final String f4097a = "JobIntentService";

    /* renamed from: b */
    static final boolean f4098b = false;

    /* renamed from: j */
    static final Object f4099j = new Object();

    /* renamed from: k */
    static final HashMap<ComponentName, AbstractC0457h> f4100k = new HashMap<>();

    /* renamed from: c */
    AbstractC0450b f4101c;

    /* renamed from: d */
    AbstractC0457h f4102d;

    /* renamed from: e */
    AsyncTaskC0449a f4103e;

    /* renamed from: f */
    boolean f4104f = false;

    /* renamed from: g */
    boolean f4105g = false;

    /* renamed from: h */
    boolean f4106h = false;

    /* renamed from: i */
    final ArrayList<C0452d> f4107i;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.core.app.JobIntentService$b */
    /* loaded from: classes.dex */
    public interface AbstractC0450b {
        /* renamed from: a */
        IBinder mo40313a();

        /* renamed from: b */
        AbstractC0453e mo40312b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.core.app.JobIntentService$e */
    /* loaded from: classes.dex */
    public interface AbstractC0453e {
        /* renamed from: a */
        Intent mo40311a();

        /* renamed from: b */
        void mo40310b();
    }

    /* renamed from: a */
    protected abstract void m40323a(@NonNull Intent intent);

    /* renamed from: b */
    public boolean m40321b() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.core.app.JobIntentService$h */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0457h {

        /* renamed from: c */
        final ComponentName f4126c;

        /* renamed from: d */
        boolean f4127d;

        /* renamed from: e */
        int f4128e;

        /* renamed from: a */
        public void mo40309a() {
        }

        /* renamed from: a */
        abstract void mo40307a(Intent intent);

        /* renamed from: b */
        public void mo40306b() {
        }

        /* renamed from: c */
        public void mo40305c() {
        }

        AbstractC0457h(ComponentName componentName) {
            this.f4126c = componentName;
        }

        /* renamed from: a */
        void m40308a(int i) {
            if (!this.f4127d) {
                this.f4127d = true;
                this.f4128e = i;
            } else if (this.f4128e != i) {
                throw new IllegalArgumentException("Given job ID " + i + " is different than previous " + this.f4128e);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.core.app.JobIntentService$c */
    /* loaded from: classes.dex */
    public static final class C0451c extends AbstractC0457h {

        /* renamed from: a */
        boolean f4109a;

        /* renamed from: b */
        boolean f4110b;

        /* renamed from: f */
        private final Context f4111f;

        /* renamed from: g */
        private final PowerManager.WakeLock f4112g;

        /* renamed from: h */
        private final PowerManager.WakeLock f4113h;

        C0451c(Context context, ComponentName componentName) {
            super(componentName);
            this.f4111f = context.getApplicationContext();
            PowerManager powerManager = (PowerManager) context.getSystemService("power");
            this.f4112g = powerManager.newWakeLock(1, componentName.getClassName() + ":launch");
            this.f4112g.setReferenceCounted(false);
            this.f4113h = powerManager.newWakeLock(1, componentName.getClassName() + ":run");
            this.f4113h.setReferenceCounted(false);
        }

        @Override // androidx.core.app.JobIntentService.AbstractC0457h
        /* renamed from: a */
        void mo40307a(Intent intent) {
            Intent intent2 = new Intent(intent);
            intent2.setComponent(this.f4126c);
            if (this.f4111f.startService(intent2) != null) {
                synchronized (this) {
                    if (!this.f4109a) {
                        this.f4109a = true;
                        if (!this.f4110b) {
                            this.f4112g.acquire(60000L);
                        }
                    }
                }
            }
        }

        @Override // androidx.core.app.JobIntentService.AbstractC0457h
        /* renamed from: a */
        public void mo40309a() {
            synchronized (this) {
                this.f4109a = false;
            }
        }

        @Override // androidx.core.app.JobIntentService.AbstractC0457h
        /* renamed from: b */
        public void mo40306b() {
            synchronized (this) {
                if (!this.f4110b) {
                    this.f4110b = true;
                    this.f4113h.acquire(600000L);
                    this.f4112g.release();
                }
            }
        }

        @Override // androidx.core.app.JobIntentService.AbstractC0457h
        /* renamed from: c */
        public void mo40305c() {
            synchronized (this) {
                if (this.f4110b) {
                    if (this.f4109a) {
                        this.f4112g.acquire(60000L);
                    }
                    this.f4110b = false;
                    this.f4113h.release();
                }
            }
        }
    }

    @RequiresApi(26)
    /* renamed from: androidx.core.app.JobIntentService$f  reason: invalid class name */
    /* loaded from: classes.dex */
    static final class jobJobServiceEngineC0454f extends JobServiceEngine implements AbstractC0450b {

        /* renamed from: a */
        static final String f4117a = "JobServiceEngineImpl";

        /* renamed from: b */
        static final boolean f4118b = false;

        /* renamed from: c */
        final JobIntentService f4119c;

        /* renamed from: d */
        final Object f4120d = new Object();

        /* renamed from: e */
        JobParameters f4121e;

        /* renamed from: androidx.core.app.JobIntentService$f$a */
        /* loaded from: classes.dex */
        final class C0455a implements AbstractC0453e {

            /* renamed from: a */
            final JobWorkItem f4122a;

            C0455a(JobWorkItem jobWorkItem) {
                this.f4122a = jobWorkItem;
            }

            @Override // androidx.core.app.JobIntentService.AbstractC0453e
            /* renamed from: a */
            public Intent mo40311a() {
                return this.f4122a.getIntent();
            }

            @Override // androidx.core.app.JobIntentService.AbstractC0453e
            /* renamed from: b */
            public void mo40310b() {
                synchronized (jobJobServiceEngineC0454f.this.f4120d) {
                    if (jobJobServiceEngineC0454f.this.f4121e != null) {
                        jobJobServiceEngineC0454f.this.f4121e.completeWork(this.f4122a);
                    }
                }
            }
        }

        jobJobServiceEngineC0454f(JobIntentService jobIntentService) {
            super(jobIntentService);
            this.f4119c = jobIntentService;
        }

        @Override // androidx.core.app.JobIntentService.AbstractC0450b
        /* renamed from: a */
        public IBinder mo40313a() {
            return getBinder();
        }

        @Override // android.app.job.JobServiceEngine
        public boolean onStartJob(JobParameters jobParameters) {
            this.f4121e = jobParameters;
            this.f4119c.m40320b(false);
            return true;
        }

        @Override // android.app.job.JobServiceEngine
        public boolean onStopJob(JobParameters jobParameters) {
            boolean c = this.f4119c.m40319c();
            synchronized (this.f4120d) {
                this.f4121e = null;
            }
            return c;
        }

        @Override // androidx.core.app.JobIntentService.AbstractC0450b
        /* renamed from: b */
        public AbstractC0453e mo40312b() {
            synchronized (this.f4120d) {
                if (this.f4121e == null) {
                    return null;
                }
                JobWorkItem dequeueWork = this.f4121e.dequeueWork();
                if (dequeueWork == null) {
                    return null;
                }
                dequeueWork.getIntent().setExtrasClassLoader(this.f4119c.getClassLoader());
                return new C0455a(dequeueWork);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @RequiresApi(26)
    /* renamed from: androidx.core.app.JobIntentService$g */
    /* loaded from: classes.dex */
    public static final class C0456g extends AbstractC0457h {

        /* renamed from: a */
        private final JobInfo f4124a;

        /* renamed from: b */
        private final JobScheduler f4125b;

        C0456g(Context context, ComponentName componentName, int i) {
            super(componentName);
            m40308a(i);
            this.f4124a = new JobInfo.Builder(i, this.f4126c).setOverrideDeadline(0L).build();
            this.f4125b = (JobScheduler) context.getApplicationContext().getSystemService("jobscheduler");
        }

        @Override // androidx.core.app.JobIntentService.AbstractC0457h
        /* renamed from: a */
        void mo40307a(Intent intent) {
            this.f4125b.enqueue(this.f4124a, new JobWorkItem(intent));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.core.app.JobIntentService$d */
    /* loaded from: classes.dex */
    public final class C0452d implements AbstractC0453e {

        /* renamed from: a */
        final Intent f4114a;

        /* renamed from: b */
        final int f4115b;

        C0452d(Intent intent, int i) {
            this.f4114a = intent;
            this.f4115b = i;
        }

        @Override // androidx.core.app.JobIntentService.AbstractC0453e
        /* renamed from: a */
        public Intent mo40311a() {
            return this.f4114a;
        }

        @Override // androidx.core.app.JobIntentService.AbstractC0453e
        /* renamed from: b */
        public void mo40310b() {
            JobIntentService.this.stopSelf(this.f4115b);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.core.app.JobIntentService$a */
    /* loaded from: classes.dex */
    public final class AsyncTaskC0449a extends AsyncTask<Void, Void, Void> {
        AsyncTaskC0449a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public Void doInBackground(Void... voidArr) {
            while (true) {
                AbstractC0453e e = JobIntentService.this.m40317e();
                if (e == null) {
                    return null;
                }
                JobIntentService.this.m40323a(e.mo40311a());
                e.mo40310b();
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public void onCancelled(Void r1) {
            JobIntentService.this.m40318d();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: b */
        public void onPostExecute(Void r1) {
            JobIntentService.this.m40318d();
        }
    }

    public JobIntentService() {
        if (Build.VERSION.SDK_INT >= 26) {
            this.f4107i = null;
        } else {
            this.f4107i = new ArrayList<>();
        }
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        if (Build.VERSION.SDK_INT >= 26) {
            this.f4101c = new jobJobServiceEngineC0454f(this);
            this.f4102d = null;
            return;
        }
        this.f4101c = null;
        this.f4102d = m40325a((Context) this, new ComponentName(this, getClass()), false, 0);
    }

    @Override // android.app.Service
    public int onStartCommand(@Nullable Intent intent, int i, int i2) {
        if (this.f4107i == null) {
            return 2;
        }
        this.f4102d.mo40309a();
        synchronized (this.f4107i) {
            ArrayList<C0452d> arrayList = this.f4107i;
            if (intent == null) {
                intent = new Intent();
            }
            arrayList.add(new C0452d(intent, i2));
            m40320b(true);
        }
        return 3;
    }

    @Override // android.app.Service
    public IBinder onBind(@NonNull Intent intent) {
        AbstractC0450b bVar = this.f4101c;
        if (bVar != null) {
            return bVar.mo40313a();
        }
        return null;
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        ArrayList<C0452d> arrayList = this.f4107i;
        if (arrayList != null) {
            synchronized (arrayList) {
                this.f4106h = true;
                this.f4102d.mo40305c();
            }
        }
    }

    /* renamed from: a */
    public static void m40324a(@NonNull Context context, @NonNull Class<?> cls, int i, @NonNull Intent intent) {
        m40326a(context, new ComponentName(context, cls), i, intent);
    }

    /* renamed from: a */
    public static void m40326a(@NonNull Context context, @NonNull ComponentName componentName, int i, @NonNull Intent intent) {
        if (intent != null) {
            synchronized (f4099j) {
                AbstractC0457h a = m40325a(context, componentName, true, i);
                a.m40308a(i);
                a.mo40307a(intent);
            }
            return;
        }
        throw new IllegalArgumentException("work must not be null");
    }

    /* renamed from: a */
    static AbstractC0457h m40325a(Context context, ComponentName componentName, boolean z, int i) {
        AbstractC0457h hVar = f4100k.get(componentName);
        if (hVar == null) {
            if (Build.VERSION.SDK_INT < 26) {
                hVar = new C0451c(context, componentName);
            } else if (z) {
                hVar = new C0456g(context, componentName, i);
            } else {
                throw new IllegalArgumentException("Can't be here without a job id");
            }
            f4100k.put(componentName, hVar);
        }
        return hVar;
    }

    /* renamed from: a */
    public void m40322a(boolean z) {
        this.f4104f = z;
    }

    /* renamed from: a */
    public boolean m40327a() {
        return this.f4105g;
    }

    /* renamed from: c */
    boolean m40319c() {
        AsyncTaskC0449a aVar = this.f4103e;
        if (aVar != null) {
            aVar.cancel(this.f4104f);
        }
        this.f4105g = true;
        return m40321b();
    }

    /* renamed from: b */
    void m40320b(boolean z) {
        if (this.f4103e == null) {
            this.f4103e = new AsyncTaskC0449a();
            AbstractC0457h hVar = this.f4102d;
            if (hVar != null && z) {
                hVar.mo40306b();
            }
            this.f4103e.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
        }
    }

    /* renamed from: d */
    void m40318d() {
        ArrayList<C0452d> arrayList = this.f4107i;
        if (arrayList != null) {
            synchronized (arrayList) {
                this.f4103e = null;
                if (this.f4107i != null && this.f4107i.size() > 0) {
                    m40320b(false);
                } else if (!this.f4106h) {
                    this.f4102d.mo40305c();
                }
            }
        }
    }

    /* renamed from: e */
    AbstractC0453e m40317e() {
        AbstractC0450b bVar = this.f4101c;
        if (bVar != null) {
            return bVar.mo40312b();
        }
        synchronized (this.f4107i) {
            if (this.f4107i.size() <= 0) {
                return null;
            }
            return this.f4107i.remove(0);
        }
    }
}
