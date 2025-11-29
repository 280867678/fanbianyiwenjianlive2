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
import androidx.work.f;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.m.c;
import androidx.work.impl.m.d;
import androidx.work.impl.n.r;
import androidx.work.j;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

/* compiled from: SystemForegroundDispatcher.java */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* loaded from: classes.dex */
public class b implements c, androidx.work.impl.b {
    private static final String A0 = "KEY_NOTIFICATION";
    private static final String B0 = "KEY_NOTIFICATION_ID";
    private static final String C0 = "KEY_FOREGROUND_SERVICE_TYPE";
    private static final String D0 = "KEY_WORKSPEC_ID";
    private static final String E0 = "ACTION_START_FOREGROUND";
    private static final String F0 = "ACTION_NOTIFY";
    private static final String G0 = "ACTION_CANCEL_WORK";
    static final String z0 = j.a("SystemFgDispatcher");
    private Context o0;
    private androidx.work.impl.j p0;
    private final androidx.work.impl.utils.t.a q0;
    final Object r0;
    String s0;
    f t0;
    final Map<String, f> u0;
    final Map<String, r> v0;
    final Set<r> w0;
    final d x0;
    @Nullable
    private AbstractC0068b y0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SystemForegroundDispatcher.java */
    /* loaded from: classes.dex */
    public class a implements Runnable {
        final /* synthetic */ WorkDatabase o0;
        final /* synthetic */ String p0;

        a(WorkDatabase workDatabase, String str) {
            this.o0 = workDatabase;
            this.p0 = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            r g = this.o0.g().g(this.p0);
            if (g != null && g.b()) {
                synchronized (b.this.r0) {
                    b.this.v0.put(this.p0, g);
                    b.this.w0.add(g);
                    b.this.x0.a(b.this.w0);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SystemForegroundDispatcher.java */
    /* renamed from: androidx.work.impl.foreground.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface AbstractC0068b {
        void a(int i);

        void a(int i, int i2, @NonNull Notification notification);

        void a(int i, @NonNull Notification notification);

        void stop();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public b(@NonNull Context context) {
        this.o0 = context;
        this.r0 = new Object();
        this.p0 = androidx.work.impl.j.a(this.o0);
        this.q0 = this.p0.l();
        this.s0 = null;
        this.t0 = null;
        this.u0 = new LinkedHashMap();
        this.w0 = new HashSet();
        this.v0 = new HashMap();
        this.x0 = new d(this.o0, this.q0, this);
        this.p0.i().a(this);
    }

    @MainThread
    private void d(@NonNull Intent intent) {
        j.a().c(z0, String.format("Started foreground service %s", intent), new Throwable[0]);
        this.q0.b(new a(this.p0.k(), intent.getStringExtra(D0)));
    }

    @Override // androidx.work.impl.b
    @MainThread
    public void a(@NonNull String str, boolean z) {
        AbstractC0068b bVar;
        Map.Entry<String, f> entry;
        synchronized (this.r0) {
            r remove = this.v0.remove(str);
            if (remove != null ? this.w0.remove(remove) : false) {
                this.x0.a(this.w0);
            }
        }
        this.t0 = this.u0.remove(str);
        if (!str.equals(this.s0)) {
            f fVar = this.t0;
            if (fVar != null && (bVar = this.y0) != null) {
                bVar.a(fVar.c());
            }
        } else if (this.u0.size() > 0) {
            Iterator<Map.Entry<String, f>> it = this.u0.entrySet().iterator();
            Map.Entry<String, f> next = it.next();
            while (true) {
                entry = next;
                if (!it.hasNext()) {
                    break;
                }
                next = it.next();
            }
            this.s0 = entry.getKey();
            if (this.y0 != null) {
                f value = entry.getValue();
                this.y0.a(value.c(), value.a(), value.b());
                this.y0.a(value.c());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @MainThread
    public void b() {
        j.a().c(z0, "Stopping foreground service", new Throwable[0]);
        AbstractC0068b bVar = this.y0;
        if (bVar != null) {
            f fVar = this.t0;
            if (fVar != null) {
                bVar.a(fVar.c());
                this.t0 = null;
            }
            this.y0.stop();
        }
    }

    @Override // androidx.work.impl.m.c
    public void b(@NonNull List<String> list) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @MainThread
    public void c() {
        this.y0 = null;
        synchronized (this.r0) {
            this.x0.a();
        }
        this.p0.i().b(this);
    }

    @MainThread
    private void b(@NonNull Intent intent) {
        j.a().c(z0, String.format("Stopping foreground work for %s", intent), new Throwable[0]);
        String stringExtra = intent.getStringExtra(D0);
        if (stringExtra != null && !TextUtils.isEmpty(stringExtra)) {
            this.p0.a(UUID.fromString(stringExtra));
        }
    }

    @MainThread
    private void c(@NonNull Intent intent) {
        int i = 0;
        int intExtra = intent.getIntExtra(B0, 0);
        int intExtra2 = intent.getIntExtra(C0, 0);
        String stringExtra = intent.getStringExtra(D0);
        Notification notification = (Notification) intent.getParcelableExtra(A0);
        j.a().a(z0, String.format("Notifying with (id: %s, workSpecId: %s, notificationType: %s)", Integer.valueOf(intExtra), stringExtra, Integer.valueOf(intExtra2)), new Throwable[0]);
        if (!(notification == null || this.y0 == null)) {
            this.u0.put(stringExtra, new f(intExtra, notification, intExtra2));
            if (TextUtils.isEmpty(this.s0)) {
                this.s0 = stringExtra;
                this.y0.a(intExtra, intExtra2, notification);
                return;
            }
            this.y0.a(intExtra, notification);
            if (intExtra2 != 0 && Build.VERSION.SDK_INT >= 29) {
                for (Map.Entry<String, f> entry : this.u0.entrySet()) {
                    i |= entry.getValue().a();
                }
                f fVar = this.u0.get(this.s0);
                if (fVar != null) {
                    this.y0.a(fVar.c(), i, fVar.b());
                }
            }
        }
    }

    @NonNull
    public static Intent b(@NonNull Context context, @NonNull String str, @NonNull f fVar) {
        Intent intent = new Intent(context, SystemForegroundService.class);
        intent.setAction(E0);
        intent.putExtra(D0, str);
        intent.putExtra(B0, fVar.c());
        intent.putExtra(C0, fVar.a());
        intent.putExtra(A0, fVar.b());
        intent.putExtra(D0, str);
        return intent;
    }

    @VisibleForTesting
    b(@NonNull Context context, @NonNull androidx.work.impl.j jVar, @NonNull d dVar) {
        this.o0 = context;
        this.r0 = new Object();
        this.p0 = jVar;
        this.q0 = this.p0.l();
        this.s0 = null;
        this.u0 = new LinkedHashMap();
        this.w0 = new HashSet();
        this.v0 = new HashMap();
        this.x0 = dVar;
        this.p0.i().a(this);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @MainThread
    public void a(@NonNull AbstractC0068b bVar) {
        if (this.y0 != null) {
            j.a().b(z0, "A callback already exists.", new Throwable[0]);
        } else {
            this.y0 = bVar;
        }
    }

    androidx.work.impl.j a() {
        return this.p0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(@NonNull Intent intent) {
        String action = intent.getAction();
        if (E0.equals(action)) {
            d(intent);
            c(intent);
        } else if (F0.equals(action)) {
            c(intent);
        } else if (G0.equals(action)) {
            b(intent);
        }
    }

    @Override // androidx.work.impl.m.c
    public void a(@NonNull List<String> list) {
        if (!list.isEmpty()) {
            for (String str : list) {
                j.a().a(z0, String.format("Constraints unmet for WorkSpec %s", str), new Throwable[0]);
                this.p0.h(str);
            }
        }
    }

    @NonNull
    public static Intent a(@NonNull Context context, @NonNull String str) {
        Intent intent = new Intent(context, SystemForegroundService.class);
        intent.setAction(G0);
        intent.setData(Uri.parse(String.format("workspec://%s", str)));
        intent.putExtra(D0, str);
        return intent;
    }

    @NonNull
    public static Intent a(@NonNull Context context, @NonNull String str, @NonNull f fVar) {
        Intent intent = new Intent(context, SystemForegroundService.class);
        intent.setAction(F0);
        intent.putExtra(B0, fVar.c());
        intent.putExtra(C0, fVar.a());
        intent.putExtra(A0, fVar.b());
        intent.putExtra(D0, str);
        return intent;
    }
}
