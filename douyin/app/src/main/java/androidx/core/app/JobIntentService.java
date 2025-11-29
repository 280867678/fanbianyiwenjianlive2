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
    static final String v0 = "JobIntentService";
    static final boolean w0 = false;
    static final Object x0 = new Object();
    static final HashMap<ComponentName, h> y0 = new HashMap<>();
    b o0;
    h p0;
    a q0;
    boolean r0 = false;
    boolean s0 = false;
    boolean t0 = false;
    final ArrayList<d> u0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public interface b {
        IBinder a();

        e b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public final class d implements e {

        /* renamed from: a  reason: collision with root package name */
        final Intent f657a;

        /* renamed from: b  reason: collision with root package name */
        final int f658b;

        d(Intent intent, int i) {
            this.f657a = intent;
            this.f658b = i;
        }

        @Override // androidx.core.app.JobIntentService.e
        public void S() {
            JobIntentService.this.stopSelf(this.f658b);
        }

        @Override // androidx.core.app.JobIntentService.e
        public Intent getIntent() {
            return this.f657a;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public interface e {
        void S();

        Intent getIntent();
    }

    @RequiresApi(26)
    /* loaded from: classes.dex */
    static final class f extends JobServiceEngine implements b {

        /* renamed from: d  reason: collision with root package name */
        static final String f660d = "JobServiceEngineImpl";
        static final boolean e = false;

        /* renamed from: a  reason: collision with root package name */
        final JobIntentService f661a;

        /* renamed from: b  reason: collision with root package name */
        final Object f662b = new Object();

        /* renamed from: c  reason: collision with root package name */
        JobParameters f663c;

        /* loaded from: classes.dex */
        final class a implements e {

            /* renamed from: a  reason: collision with root package name */
            final JobWorkItem f664a;

            a(JobWorkItem jobWorkItem) {
                this.f664a = jobWorkItem;
            }

            @Override // androidx.core.app.JobIntentService.e
            public void S() {
                synchronized (f.this.f662b) {
                    if (f.this.f663c != null) {
                        f.this.f663c.completeWork(this.f664a);
                    }
                }
            }

            @Override // androidx.core.app.JobIntentService.e
            public Intent getIntent() {
                return this.f664a.getIntent();
            }
        }

        f(JobIntentService jobIntentService) {
            super(jobIntentService);
            this.f661a = jobIntentService;
        }

        @Override // androidx.core.app.JobIntentService.b
        public IBinder a() {
            return getBinder();
        }

        @Override // androidx.core.app.JobIntentService.b
        public e b() {
            synchronized (this.f662b) {
                if (this.f663c == null) {
                    return null;
                }
                JobWorkItem dequeueWork = this.f663c.dequeueWork();
                if (dequeueWork == null) {
                    return null;
                }
                dequeueWork.getIntent().setExtrasClassLoader(this.f661a.getClassLoader());
                return new a(dequeueWork);
            }
        }

        @Override // android.app.job.JobServiceEngine
        public boolean onStartJob(JobParameters jobParameters) {
            this.f663c = jobParameters;
            this.f661a.a(false);
            return true;
        }

        @Override // android.app.job.JobServiceEngine
        public boolean onStopJob(JobParameters jobParameters) {
            boolean b2 = this.f661a.b();
            synchronized (this.f662b) {
                this.f663c = null;
            }
            return b2;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @RequiresApi(26)
    /* loaded from: classes.dex */
    public static final class g extends h {

        /* renamed from: d  reason: collision with root package name */
        private final JobInfo f666d;
        private final JobScheduler e;

        g(Context context, ComponentName componentName, int i) {
            super(componentName);
            a(i);
            this.f666d = new JobInfo.Builder(i, this.f667a).setOverrideDeadline(0L).build();
            this.e = (JobScheduler) context.getApplicationContext().getSystemService("jobscheduler");
        }

        @Override // androidx.core.app.JobIntentService.h
        void a(Intent intent) {
            this.e.enqueue(this.f666d, new JobWorkItem(intent));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static abstract class h {

        /* renamed from: a  reason: collision with root package name */
        final ComponentName f667a;

        /* renamed from: b  reason: collision with root package name */
        boolean f668b;

        /* renamed from: c  reason: collision with root package name */
        int f669c;

        h(ComponentName componentName) {
            this.f667a = componentName;
        }

        public void a() {
        }

        void a(int i) {
            if (!this.f668b) {
                this.f668b = true;
                this.f669c = i;
            } else if (this.f669c != i) {
                throw new IllegalArgumentException("Given job ID " + i + " is different than previous " + this.f669c);
            }
        }

        abstract void a(Intent intent);

        public void b() {
        }

        public void c() {
        }
    }

    public JobIntentService() {
        if (Build.VERSION.SDK_INT >= 26) {
            this.u0 = null;
        } else {
            this.u0 = new ArrayList<>();
        }
    }

    public static void a(@NonNull Context context, @NonNull Class<?> cls, int i, @NonNull Intent intent) {
        a(context, new ComponentName(context, cls), i, intent);
    }

    protected abstract void a(@NonNull Intent intent);

    public void b(boolean z) {
        this.r0 = z;
    }

    public boolean c() {
        return this.s0;
    }

    public boolean d() {
        return true;
    }

    void e() {
        ArrayList<d> arrayList = this.u0;
        if (arrayList != null) {
            synchronized (arrayList) {
                this.q0 = null;
                if (this.u0 != null && this.u0.size() > 0) {
                    a(false);
                } else if (!this.t0) {
                    this.p0.a();
                }
            }
        }
    }

    @Override // android.app.Service
    public IBinder onBind(@NonNull Intent intent) {
        b bVar = this.o0;
        if (bVar != null) {
            return bVar.a();
        }
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        if (Build.VERSION.SDK_INT >= 26) {
            this.o0 = new f(this);
            this.p0 = null;
            return;
        }
        this.o0 = null;
        this.p0 = a((Context) this, new ComponentName(this, JobIntentService.class), false, 0);
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        ArrayList<d> arrayList = this.u0;
        if (arrayList != null) {
            synchronized (arrayList) {
                this.t0 = true;
                this.p0.a();
            }
        }
    }

    @Override // android.app.Service
    public int onStartCommand(@Nullable Intent intent, int i, int i2) {
        if (this.u0 == null) {
            return 2;
        }
        this.p0.c();
        synchronized (this.u0) {
            ArrayList<d> arrayList = this.u0;
            if (intent == null) {
                intent = new Intent();
            }
            arrayList.add(new d(intent, i2));
            a(true);
        }
        return 3;
    }

    public static void a(@NonNull Context context, @NonNull ComponentName componentName, int i, @NonNull Intent intent) {
        if (intent != null) {
            synchronized (x0) {
                h a2 = a(context, componentName, true, i);
                a2.a(i);
                a2.a(intent);
            }
            return;
        }
        throw new IllegalArgumentException("work must not be null");
    }

    boolean b() {
        a aVar = this.q0;
        if (aVar != null) {
            aVar.cancel(this.r0);
        }
        this.s0 = true;
        return d();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public final class a extends AsyncTask<Void, Void, Void> {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public Void doInBackground(Void... voidArr) {
            while (true) {
                e a2 = JobIntentService.this.a();
                if (a2 == null) {
                    return null;
                }
                JobIntentService.this.a(a2.getIntent());
                a2.S();
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: b */
        public void onPostExecute(Void r1) {
            JobIntentService.this.e();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public void onCancelled(Void r1) {
            JobIntentService.this.e();
        }
    }

    static h a(Context context, ComponentName componentName, boolean z, int i) {
        h hVar;
        h hVar2 = y0.get(componentName);
        if (hVar2 != null) {
            return hVar2;
        }
        if (Build.VERSION.SDK_INT < 26) {
            hVar = new c(context, componentName);
        } else if (z) {
            hVar = new g(context, componentName, i);
        } else {
            throw new IllegalArgumentException("Can't be here without a job id");
        }
        y0.put(componentName, hVar);
        return hVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class c extends h {

        /* renamed from: d  reason: collision with root package name */
        private final Context f656d;
        private final PowerManager.WakeLock e;
        private final PowerManager.WakeLock f;
        boolean g;
        boolean h;

        c(Context context, ComponentName componentName) {
            super(componentName);
            this.f656d = context.getApplicationContext();
            PowerManager powerManager = (PowerManager) context.getSystemService("power");
            this.e = powerManager.newWakeLock(1, componentName.getClassName() + ":launch");
            this.e.setReferenceCounted(false);
            this.f = powerManager.newWakeLock(1, componentName.getClassName() + ":run");
            this.f.setReferenceCounted(false);
        }

        @Override // androidx.core.app.JobIntentService.h
        void a(Intent intent) {
            Intent intent2 = new Intent(intent);
            intent2.setComponent(this.f667a);
            if (this.f656d.startService(intent2) != null) {
                synchronized (this) {
                    if (!this.g) {
                        this.g = true;
                        if (!this.h) {
                            this.e.acquire(60000L);
                        }
                    }
                }
            }
        }

        @Override // androidx.core.app.JobIntentService.h
        public void b() {
            synchronized (this) {
                if (!this.h) {
                    this.h = true;
                    this.f.acquire(600000L);
                    this.e.release();
                }
            }
        }

        @Override // androidx.core.app.JobIntentService.h
        public void c() {
            synchronized (this) {
                this.g = false;
            }
        }

        @Override // androidx.core.app.JobIntentService.h
        public void a() {
            synchronized (this) {
                if (this.h) {
                    if (this.g) {
                        this.e.acquire(60000L);
                    }
                    this.h = false;
                    this.f.release();
                }
            }
        }
    }

    void a(boolean z) {
        if (this.q0 == null) {
            this.q0 = new a();
            h hVar = this.p0;
            if (hVar != null && z) {
                hVar.b();
            }
            this.q0.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
        }
    }

    e a() {
        b bVar = this.o0;
        if (bVar != null) {
            return bVar.b();
        }
        synchronized (this.u0) {
            if (this.u0.size() <= 0) {
                return null;
            }
            return this.u0.remove(0);
        }
    }
}
