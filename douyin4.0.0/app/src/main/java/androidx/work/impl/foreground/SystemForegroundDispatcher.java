package androidx.work.impl.foreground;

import android.app.Notification;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.work.ForegroundInfo;
import androidx.work.Logger;
import androidx.work.impl.ExecutionListener;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkManagerImpl;
import androidx.work.impl.p063a.WorkConstraintsCallback;
import androidx.work.impl.p063a.WorkConstraintsTracker;
import androidx.work.impl.p066b.WorkSpec;
import androidx.work.impl.utils.p069b.AbstractC1391a;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: androidx.work.impl.foreground.b */
/* loaded from: classes.dex */
public class SystemForegroundDispatcher implements WorkConstraintsCallback, ExecutionListener {

    /* renamed from: a */
    static final String f9793a = Logger.m34417a("SystemFgDispatcher");

    /* renamed from: i */
    private static final String f9794i = "KEY_NOTIFICATION";

    /* renamed from: j */
    private static final String f9795j = "KEY_NOTIFICATION_ID";

    /* renamed from: k */
    private static final String f9796k = "KEY_FOREGROUND_SERVICE_TYPE";

    /* renamed from: l */
    private static final String f9797l = "KEY_WORKSPEC_ID";

    /* renamed from: m */
    private static final String f9798m = "ACTION_START_FOREGROUND";

    /* renamed from: n */
    private static final String f9799n = "ACTION_NOTIFY";

    /* renamed from: o */
    private static final String f9800o = "ACTION_CANCEL_WORK";

    /* renamed from: b */
    final Object f9801b;

    /* renamed from: c */
    String f9802c;

    /* renamed from: d */
    ForegroundInfo f9803d;

    /* renamed from: e */
    final Map<String, ForegroundInfo> f9804e;

    /* renamed from: f */
    final Map<String, WorkSpec> f9805f;

    /* renamed from: g */
    final Set<WorkSpec> f9806g;

    /* renamed from: h */
    final WorkConstraintsTracker f9807h;

    /* renamed from: p */
    private Context f9808p;

    /* renamed from: q */
    private WorkManagerImpl f9809q;

    /* renamed from: r */
    private final AbstractC1391a f9810r;
    @Nullable

    /* renamed from: s */
    private AbstractC1361a f9811s;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SystemForegroundDispatcher.java */
    /* renamed from: androidx.work.impl.foreground.b$a */
    /* loaded from: classes.dex */
    public interface AbstractC1361a {
        /* renamed from: a */
        void mo34596a();

        /* renamed from: a */
        void mo34595a(int i);

        /* renamed from: a */
        void mo34594a(int i, int i2, @NonNull Notification notification);

        /* renamed from: a */
        void mo34593a(int i, @NonNull Notification notification);
    }

    @Override // androidx.work.impl.p063a.WorkConstraintsCallback
    /* renamed from: a */
    public void mo34432a(@NonNull List<String> list) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public SystemForegroundDispatcher(@NonNull Context context) {
        this.f9808p = context;
        this.f9801b = new Object();
        this.f9809q = WorkManagerImpl.m34569b(this.f9808p);
        this.f9810r = this.f9809q.m34556l();
        this.f9802c = null;
        this.f9803d = null;
        this.f9804e = new LinkedHashMap();
        this.f9806g = new HashSet();
        this.f9805f = new HashMap();
        this.f9807h = new WorkConstraintsTracker(this.f9808p, this.f9810r, this);
        this.f9809q.m34557k().m34631a(this);
    }

    @VisibleForTesting
    SystemForegroundDispatcher(@NonNull Context context, @NonNull WorkManagerImpl jVar, @NonNull WorkConstraintsTracker dVar) {
        this.f9808p = context;
        this.f9801b = new Object();
        this.f9809q = jVar;
        this.f9810r = this.f9809q.m34556l();
        this.f9802c = null;
        this.f9804e = new LinkedHashMap();
        this.f9806g = new HashSet();
        this.f9805f = new HashMap();
        this.f9807h = dVar;
        this.f9809q.m34557k().m34631a(this);
    }

    @Override // androidx.work.impl.ExecutionListener
    @MainThread
    /* renamed from: a */
    public void mo34603a(@NonNull String str, boolean z) {
        AbstractC1361a aVar;
        Map.Entry<String, ForegroundInfo> entry;
        synchronized (this.f9801b) {
            WorkSpec remove = this.f9805f.remove(str);
            if (remove != null ? this.f9806g.remove(remove) : false) {
                this.f9807h.m34789a(this.f9806g);
            }
        }
        this.f9803d = this.f9804e.remove(str);
        if (!str.equals(this.f9802c)) {
            ForegroundInfo fVar = this.f9803d;
            if (fVar != null && (aVar = this.f9811s) != null) {
                aVar.mo34595a(fVar.m34865a());
            }
        } else if (this.f9804e.size() > 0) {
            Iterator<Map.Entry<String, ForegroundInfo>> it = this.f9804e.entrySet().iterator();
            Map.Entry<String, ForegroundInfo> next = it.next();
            while (true) {
                entry = next;
                if (!it.hasNext()) {
                    break;
                }
                next = it.next();
            }
            this.f9802c = entry.getKey();
            if (this.f9811s != null) {
                ForegroundInfo value = entry.getValue();
                this.f9811s.mo34594a(value.m34865a(), value.m34864b(), value.m34863c());
                this.f9811s.mo34595a(value.m34865a());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @MainThread
    /* renamed from: a */
    public void m34604a(@NonNull AbstractC1361a aVar) {
        if (this.f9811s != null) {
            Logger.m34419a().mo34412e(f9793a, "A callback already exists.", new Throwable[0]);
        } else {
            this.f9811s = aVar;
        }
    }

    /* renamed from: a */
    WorkManagerImpl m34608a() {
        return this.f9809q;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m34605a(@NonNull Intent intent) {
        String action = intent.getAction();
        if (f9798m.equals(action)) {
            m34600b(intent);
            m34598c(intent);
        } else if (f9799n.equals(action)) {
            m34598c(intent);
        } else if (f9800o.equals(action)) {
            m34597d(intent);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @MainThread
    /* renamed from: b */
    public void m34602b() {
        this.f9811s = null;
        synchronized (this.f9801b) {
            this.f9807h.m34790a();
        }
        this.f9809q.m34557k().m34626b(this);
    }

    @MainThread
    /* renamed from: b */
    private void m34600b(@NonNull Intent intent) {
        Logger.m34419a().mo34414c(f9793a, String.format("Started foreground service %s", intent), new Throwable[0]);
        final String stringExtra = intent.getStringExtra(f9797l);
        final WorkDatabase h = this.f9809q.m34562h();
        this.f9810r.mo34478b(new Runnable() { // from class: androidx.work.impl.foreground.b.1
            @Override // java.lang.Runnable
            public void run() {
                WorkSpec b = h.mo34846d().mo34727b(stringExtra);
                if (b != null && b.m34745d()) {
                    synchronized (SystemForegroundDispatcher.this.f9801b) {
                        SystemForegroundDispatcher.this.f9805f.put(stringExtra, b);
                        SystemForegroundDispatcher.this.f9806g.add(b);
                        SystemForegroundDispatcher.this.f9807h.m34789a(SystemForegroundDispatcher.this.f9806g);
                    }
                }
            }
        });
    }

    @MainThread
    /* renamed from: c */
    private void m34598c(@NonNull Intent intent) {
        int i = 0;
        int intExtra = intent.getIntExtra(f9795j, 0);
        int intExtra2 = intent.getIntExtra(f9796k, 0);
        String stringExtra = intent.getStringExtra(f9797l);
        Notification notification = (Notification) intent.getParcelableExtra(f9794i);
        Logger.m34419a().mo34415b(f9793a, String.format("Notifying with (id: %s, workSpecId: %s, notificationType: %s)", Integer.valueOf(intExtra), stringExtra, Integer.valueOf(intExtra2)), new Throwable[0]);
        if (!(notification == null || this.f9811s == null)) {
            this.f9804e.put(stringExtra, new ForegroundInfo(intExtra, notification, intExtra2));
            if (TextUtils.isEmpty(this.f9802c)) {
                this.f9802c = stringExtra;
                this.f9811s.mo34594a(intExtra, intExtra2, notification);
                return;
            }
            this.f9811s.mo34593a(intExtra, notification);
            if (intExtra2 != 0 && Build.VERSION.SDK_INT >= 29) {
                for (Map.Entry<String, ForegroundInfo> entry : this.f9804e.entrySet()) {
                    i |= entry.getValue().m34864b();
                }
                ForegroundInfo fVar = this.f9804e.get(this.f9802c);
                if (fVar != null) {
                    this.f9811s.mo34594a(fVar.m34865a(), i, fVar.m34863c());
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @MainThread
    /* renamed from: c */
    public void m34599c() {
        Logger.m34419a().mo34414c(f9793a, "Stopping foreground service", new Throwable[0]);
        AbstractC1361a aVar = this.f9811s;
        if (aVar != null) {
            ForegroundInfo fVar = this.f9803d;
            if (fVar != null) {
                aVar.mo34595a(fVar.m34865a());
                this.f9803d = null;
            }
            this.f9811s.mo34596a();
        }
    }

    @MainThread
    /* renamed from: d */
    private void m34597d(@NonNull Intent intent) {
        Logger.m34419a().mo34414c(f9793a, String.format("Stopping foreground work for %s", intent), new Throwable[0]);
        String stringExtra = intent.getStringExtra(f9797l);
        if (stringExtra != null && !TextUtils.isEmpty(stringExtra)) {
            this.f9809q.mo34380a(UUID.fromString(stringExtra));
        }
    }

    @Override // androidx.work.impl.p063a.WorkConstraintsCallback
    /* renamed from: b */
    public void mo34431b(@NonNull List<String> list) {
        if (!list.isEmpty()) {
            for (String str : list) {
                Logger.m34419a().mo34415b(f9793a, String.format("Constraints unmet for WorkSpec %s", str), new Throwable[0]);
                this.f9809q.m34559i(str);
            }
        }
    }

    @NonNull
    /* renamed from: a */
    public static Intent m34606a(@NonNull Context context, @NonNull String str, @NonNull ForegroundInfo fVar) {
        Intent intent = new Intent(context, SystemForegroundService.class);
        intent.setAction(f9798m);
        intent.putExtra(f9797l, str);
        intent.putExtra(f9795j, fVar.m34865a());
        intent.putExtra(f9796k, fVar.m34864b());
        intent.putExtra(f9794i, fVar.m34863c());
        intent.putExtra(f9797l, str);
        return intent;
    }

    @NonNull
    /* renamed from: a */
    public static Intent m34607a(@NonNull Context context, @NonNull String str) {
        Intent intent = new Intent(context, SystemForegroundService.class);
        intent.setAction(f9800o);
        intent.setData(Uri.parse(String.format("workspec://%s", str)));
        intent.putExtra(f9797l, str);
        return intent;
    }

    @NonNull
    /* renamed from: b */
    public static Intent m34601b(@NonNull Context context, @NonNull String str, @NonNull ForegroundInfo fVar) {
        Intent intent = new Intent(context, SystemForegroundService.class);
        intent.setAction(f9799n);
        intent.putExtra(f9795j, fVar.m34865a());
        intent.putExtra(f9796k, fVar.m34864b());
        intent.putExtra(f9794i, fVar.m34863c());
        intent.putExtra(f9797l, str);
        return intent;
    }
}
