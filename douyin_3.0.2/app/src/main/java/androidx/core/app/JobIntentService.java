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
    static final String f2769a = "JobIntentService";

    /* renamed from: b */
    static final boolean f2770b = false;

    /* renamed from: j */
    static final Object f2771j = new Object();

    /* renamed from: k */
    static final HashMap<ComponentName, AbstractC0344h> f2772k = new HashMap<>();

    /* renamed from: c */
    AbstractC0337b f2773c;

    /* renamed from: d */
    AbstractC0344h f2774d;

    /* renamed from: e */
    AsyncTaskC0336a f2775e;

    /* renamed from: f */
    boolean f2776f = false;

    /* renamed from: g */
    boolean f2777g = false;

    /* renamed from: h */
    boolean f2778h = false;

    /* renamed from: i */
    final ArrayList<C0339d> f2779i;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.core.app.JobIntentService$b */
    /* loaded from: classes.dex */
    public interface AbstractC0337b {
        /* renamed from: a */
        IBinder mo36478a();

        /* renamed from: b */
        AbstractC0340e mo36477b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.core.app.JobIntentService$e */
    /* loaded from: classes.dex */
    public interface AbstractC0340e {
        /* renamed from: a */
        Intent mo36476a();

        /* renamed from: b */
        void mo36475b();
    }

    /* renamed from: a */
    protected abstract void m36488a(@NonNull Intent intent);

    /* renamed from: b */
    public boolean m36486b() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.core.app.JobIntentService$h */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0344h {

        /* renamed from: c */
        final ComponentName f2798c;

        /* renamed from: d */
        boolean f2799d;

        /* renamed from: e */
        int f2800e;

        /* renamed from: a */
        public void mo36474a() {
        }

        /* renamed from: a */
        abstract void mo36472a(Intent intent);

        /* renamed from: b */
        public void mo36471b() {
        }

        /* renamed from: c */
        public void mo36470c() {
        }

        AbstractC0344h(ComponentName componentName) {
            this.f2798c = componentName;
        }

        /* renamed from: a */
        void m36473a(int i) {
            if (!this.f2799d) {
                this.f2799d = true;
                this.f2800e = i;
            } else if (this.f2800e != i) {
                throw new IllegalArgumentException("Given job ID " + i + " is different than previous " + this.f2800e);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.core.app.JobIntentService$c */
    /* loaded from: classes.dex */
    public static final class C0338c extends AbstractC0344h {

        /* renamed from: a */
        boolean f2781a;

        /* renamed from: b */
        boolean f2782b;

        /* renamed from: f */
        private final Context f2783f;

        /* renamed from: g */
        private final PowerManager.WakeLock f2784g;

        /* renamed from: h */
        private final PowerManager.WakeLock f2785h;

        C0338c(Context context, ComponentName componentName) {
            super(componentName);
            this.f2783f = context.getApplicationContext();
            PowerManager powerManager = (PowerManager) context.getSystemService("power");
            this.f2784g = powerManager.newWakeLock(1, componentName.getClassName() + ":launch");
            this.f2784g.setReferenceCounted(false);
            this.f2785h = powerManager.newWakeLock(1, componentName.getClassName() + ":run");
            this.f2785h.setReferenceCounted(false);
        }

        @Override // androidx.core.app.JobIntentService.AbstractC0344h
        /* renamed from: a */
        void mo36472a(Intent intent) {
            Intent intent2 = new Intent(intent);
            intent2.setComponent(this.f2798c);
            if (this.f2783f.startService(intent2) != null) {
                synchronized (this) {
                    if (!this.f2781a) {
                        this.f2781a = true;
                        if (!this.f2782b) {
                            this.f2784g.acquire(60000L);
                        }
                    }
                }
            }
        }

        @Override // androidx.core.app.JobIntentService.AbstractC0344h
        /* renamed from: a */
        public void mo36474a() {
            synchronized (this) {
                this.f2781a = false;
            }
        }

        @Override // androidx.core.app.JobIntentService.AbstractC0344h
        /* renamed from: b */
        public void mo36471b() {
            synchronized (this) {
                if (!this.f2782b) {
                    this.f2782b = true;
                    this.f2785h.acquire(600000L);
                    this.f2784g.release();
                }
            }
        }

        @Override // androidx.core.app.JobIntentService.AbstractC0344h
        /* renamed from: c */
        public void mo36470c() {
            synchronized (this) {
                if (this.f2782b) {
                    if (this.f2781a) {
                        this.f2784g.acquire(60000L);
                    }
                    this.f2782b = false;
                    this.f2785h.release();
                }
            }
        }
    }

    @RequiresApi(26)
    /* renamed from: androidx.core.app.JobIntentService$f  reason: invalid class name */
    /* loaded from: classes.dex */
    static final class jobJobServiceEngineC0341f extends JobServiceEngine implements AbstractC0337b {

        /* renamed from: a */
        static final String f2789a = "JobServiceEngineImpl";

        /* renamed from: b */
        static final boolean f2790b = false;

        /* renamed from: c */
        final JobIntentService f2791c;

        /* renamed from: d */
        final Object f2792d = new Object();

        /* renamed from: e */
        JobParameters f2793e;

        /* renamed from: androidx.core.app.JobIntentService$f$a */
        /* loaded from: classes.dex */
        final class C0342a implements AbstractC0340e {

            /* renamed from: a */
            final JobWorkItem f2794a;

            C0342a(JobWorkItem jobWorkItem) {
                this.f2794a = jobWorkItem;
            }

            @Override // androidx.core.app.JobIntentService.AbstractC0340e
            /* renamed from: a */
            public Intent mo36476a() {
                return this.f2794a.getIntent();
            }

            @Override // androidx.core.app.JobIntentService.AbstractC0340e
            /* renamed from: b */
            public void mo36475b() {
                synchronized (jobJobServiceEngineC0341f.this.f2792d) {
                    if (jobJobServiceEngineC0341f.this.f2793e != null) {
                        jobJobServiceEngineC0341f.this.f2793e.completeWork(this.f2794a);
                    }
                }
            }
        }

        jobJobServiceEngineC0341f(JobIntentService jobIntentService) {
            super(jobIntentService);
            this.f2791c = jobIntentService;
        }

        @Override // androidx.core.app.JobIntentService.AbstractC0337b
        /* renamed from: a */
        public IBinder mo36478a() {
            return getBinder();
        }

        @Override // android.app.job.JobServiceEngine
        public boolean onStartJob(JobParameters jobParameters) {
            this.f2793e = jobParameters;
            this.f2791c.m36485b(false);
            return true;
        }

        @Override // android.app.job.JobServiceEngine
        public boolean onStopJob(JobParameters jobParameters) {
            boolean c = this.f2791c.m36484c();
            synchronized (this.f2792d) {
                this.f2793e = null;
            }
            return c;
        }

        @Override // androidx.core.app.JobIntentService.AbstractC0337b
        /* renamed from: b */
        public AbstractC0340e mo36477b() {
            synchronized (this.f2792d) {
                if (this.f2793e == null) {
                    return null;
                }
                JobWorkItem dequeueWork = this.f2793e.dequeueWork();
                if (dequeueWork == null) {
                    return null;
                }
                dequeueWork.getIntent().setExtrasClassLoader(this.f2791c.getClassLoader());
                return new C0342a(dequeueWork);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @RequiresApi(26)
    /* renamed from: androidx.core.app.JobIntentService$g */
    /* loaded from: classes.dex */
    public static final class C0343g extends AbstractC0344h {

        /* renamed from: a */
        private final JobInfo f2796a;

        /* renamed from: b */
        private final JobScheduler f2797b;

        C0343g(Context context, ComponentName componentName, int i) {
            super(componentName);
            m36473a(i);
            this.f2796a = new JobInfo.Builder(i, this.f2798c).setOverrideDeadline(0L).build();
            this.f2797b = (JobScheduler) context.getApplicationContext().getSystemService("jobscheduler");
        }

        @Override // androidx.core.app.JobIntentService.AbstractC0344h
        /* renamed from: a */
        void mo36472a(Intent intent) {
            this.f2797b.enqueue(this.f2796a, new JobWorkItem(intent));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.core.app.JobIntentService$d */
    /* loaded from: classes.dex */
    public final class C0339d implements AbstractC0340e {

        /* renamed from: a */
        final Intent f2786a;

        /* renamed from: b */
        final int f2787b;

        C0339d(Intent intent, int i) {
            this.f2786a = intent;
            this.f2787b = i;
        }

        @Override // androidx.core.app.JobIntentService.AbstractC0340e
        /* renamed from: a */
        public Intent mo36476a() {
            return this.f2786a;
        }

        @Override // androidx.core.app.JobIntentService.AbstractC0340e
        /* renamed from: b */
        public void mo36475b() {
            JobIntentService.this.stopSelf(this.f2787b);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: androidx.core.app.JobIntentService$a */
    /* loaded from: classes.dex */
    public final class AsyncTaskC0336a extends AsyncTask<Void, Void, Void> {
        AsyncTaskC0336a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public Void doInBackground(Void... voidArr) {
            while (true) {
                AbstractC0340e e = JobIntentService.this.m36482e();
                if (e == null) {
                    return null;
                }
                JobIntentService.this.m36488a(e.mo36476a());
                e.mo36475b();
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public void onCancelled(Void r1) {
            JobIntentService.this.m36483d();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: b */
        public void onPostExecute(Void r1) {
            JobIntentService.this.m36483d();
        }
    }

    public JobIntentService() {
        if (Build.VERSION.SDK_INT >= 26) {
            this.f2779i = null;
        } else {
            this.f2779i = new ArrayList<>();
        }
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        if (Build.VERSION.SDK_INT >= 26) {
            this.f2773c = new jobJobServiceEngineC0341f(this);
            this.f2774d = null;
            return;
        }
        this.f2773c = null;
        this.f2774d = m36490a((Context) this, new ComponentName(this, getClass()), false, 0);
    }

    @Override // android.app.Service
    public int onStartCommand(@Nullable Intent intent, int i, int i2) {
        if (this.f2779i == null) {
            return 2;
        }
        this.f2774d.mo36474a();
        synchronized (this.f2779i) {
            ArrayList<C0339d> arrayList = this.f2779i;
            if (intent == null) {
                intent = new Intent();
            }
            arrayList.add(new C0339d(intent, i2));
            m36485b(true);
        }
        return 3;
    }

    @Override // android.app.Service
    public IBinder onBind(@NonNull Intent intent) {
        AbstractC0337b bVar = this.f2773c;
        if (bVar != null) {
            return bVar.mo36478a();
        }
        return null;
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        ArrayList<C0339d> arrayList = this.f2779i;
        if (arrayList != null) {
            synchronized (arrayList) {
                this.f2778h = true;
                this.f2774d.mo36470c();
            }
        }
    }

    /* renamed from: a */
    public static void m36489a(@NonNull Context context, @NonNull Class cls, int i, @NonNull Intent intent) {
        m36491a(context, new ComponentName(context, cls), i, intent);
    }

    /* renamed from: a */
    public static void m36491a(@NonNull Context context, @NonNull ComponentName componentName, int i, @NonNull Intent intent) {
        if (intent != null) {
            synchronized (f2771j) {
                AbstractC0344h a = m36490a(context, componentName, true, i);
                a.m36473a(i);
                a.mo36472a(intent);
            }
            return;
        }
        throw new IllegalArgumentException("work must not be null");
    }

    /* renamed from: a */
    static AbstractC0344h m36490a(Context context, ComponentName componentName, boolean z, int i) {
        AbstractC0344h hVar = f2772k.get(componentName);
        if (hVar == null) {
            if (Build.VERSION.SDK_INT < 26) {
                hVar = new C0338c(context, componentName);
            } else if (z) {
                hVar = new C0343g(context, componentName, i);
            } else {
                throw new IllegalArgumentException("Can't be here without a job id");
            }
            f2772k.put(componentName, hVar);
        }
        return hVar;
    }

    /* renamed from: a */
    public void m36487a(boolean z) {
        this.f2776f = z;
    }

    /* renamed from: a */
    public boolean m36492a() {
        return this.f2777g;
    }

    /* renamed from: c */
    boolean m36484c() {
        AsyncTaskC0336a aVar = this.f2775e;
        if (aVar != null) {
            aVar.cancel(this.f2776f);
        }
        this.f2777g = true;
        return m36486b();
    }

    /* renamed from: b */
    void m36485b(boolean z) {
        if (this.f2775e == null) {
            this.f2775e = new AsyncTaskC0336a();
            AbstractC0344h hVar = this.f2774d;
            if (hVar != null && z) {
                hVar.mo36471b();
            }
            this.f2775e.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
        }
    }

    /* renamed from: d */
    void m36483d() {
        ArrayList<C0339d> arrayList = this.f2779i;
        if (arrayList != null) {
            synchronized (arrayList) {
                this.f2775e = null;
                if (this.f2779i != null && this.f2779i.size() > 0) {
                    m36485b(false);
                } else if (!this.f2778h) {
                    this.f2774d.mo36470c();
                }
            }
        }
    }

    /* renamed from: e */
    AbstractC0340e m36482e() {
        AbstractC0337b bVar = this.f2773c;
        if (bVar != null) {
            return bVar.mo36477b();
        }
        synchronized (this.f2779i) {
            if (this.f2779i.size() <= 0) {
                return null;
            }
            return this.f2779i.remove(0);
        }
    }
}
