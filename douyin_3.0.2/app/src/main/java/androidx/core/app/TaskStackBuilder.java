package androidx.core.app;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: androidx.core.app.t */
/* loaded from: classes.dex */
public final class TaskStackBuilder implements Iterable<Intent> {

    /* renamed from: a */
    private static final String f3265a = "TaskStackBuilder";

    /* renamed from: b */
    private final ArrayList<Intent> f3266b = new ArrayList<>();

    /* renamed from: c */
    private final Context f3267c;

    /* compiled from: TaskStackBuilder.java */
    /* renamed from: androidx.core.app.t$a */
    /* loaded from: classes.dex */
    public interface AbstractC0385a {
        @Nullable
        Intent getSupportParentActivityIntent();
    }

    private TaskStackBuilder(Context context) {
        this.f3267c = context;
    }

    @NonNull
    /* renamed from: a */
    public static TaskStackBuilder m35990a(@NonNull Context context) {
        return new TaskStackBuilder(context);
    }

    @Deprecated
    /* renamed from: b */
    public static TaskStackBuilder m35984b(Context context) {
        return m35990a(context);
    }

    @NonNull
    /* renamed from: a */
    public TaskStackBuilder m35989a(@NonNull Intent intent) {
        this.f3266b.add(intent);
        return this;
    }

    @NonNull
    /* renamed from: b */
    public TaskStackBuilder m35983b(@NonNull Intent intent) {
        ComponentName component = intent.getComponent();
        if (component == null) {
            component = intent.resolveActivity(this.f3267c.getPackageManager());
        }
        if (component != null) {
            m35991a(component);
        }
        m35989a(intent);
        return this;
    }

    @NonNull
    /* renamed from: a */
    public TaskStackBuilder m35992a(@NonNull Activity activity) {
        Intent supportParentActivityIntent = activity instanceof AbstractC0385a ? ((AbstractC0385a) activity).getSupportParentActivityIntent() : null;
        if (supportParentActivityIntent == null) {
            supportParentActivityIntent = NavUtils.m36129b(activity);
        }
        if (supportParentActivityIntent != null) {
            ComponentName component = supportParentActivityIntent.getComponent();
            if (component == null) {
                component = supportParentActivityIntent.resolveActivity(this.f3267c.getPackageManager());
            }
            m35991a(component);
            m35989a(supportParentActivityIntent);
        }
        return this;
    }

    @NonNull
    /* renamed from: a */
    public TaskStackBuilder m35987a(@NonNull Class<?> cls) {
        return m35991a(new ComponentName(this.f3267c, cls));
    }

    /* renamed from: a */
    public TaskStackBuilder m35991a(ComponentName componentName) {
        int size = this.f3266b.size();
        try {
            Intent a = NavUtils.m36131a(this.f3267c, componentName);
            while (a != null) {
                this.f3266b.add(size, a);
                a = NavUtils.m36131a(this.f3267c, a.getComponent());
            }
            return this;
        } catch (PackageManager.NameNotFoundException e) {
            Log.e(f3265a, "Bad ComponentName while traversing activity parent metadata");
            throw new IllegalArgumentException(e);
        }
    }

    /* renamed from: a */
    public int m35996a() {
        return this.f3266b.size();
    }

    @Deprecated
    /* renamed from: a */
    public Intent m35995a(int i) {
        return m35985b(i);
    }

    @Nullable
    /* renamed from: b */
    public Intent m35985b(int i) {
        return this.f3266b.get(i);
    }

    @Override // java.lang.Iterable
    @Deprecated
    public Iterator<Intent> iterator() {
        return this.f3266b.iterator();
    }

    /* renamed from: b */
    public void m35986b() {
        m35988a((Bundle) null);
    }

    /* renamed from: a */
    public void m35988a(@Nullable Bundle bundle) {
        if (!this.f3266b.isEmpty()) {
            ArrayList<Intent> arrayList = this.f3266b;
            Intent[] intentArr = (Intent[]) arrayList.toArray(new Intent[arrayList.size()]);
            intentArr[0] = new Intent(intentArr[0]).addFlags(268484608);
            if (!ContextCompat.m35935a(this.f3267c, intentArr, bundle)) {
                Intent intent = new Intent(intentArr[intentArr.length - 1]);
                intent.addFlags(268435456);
                this.f3267c.startActivity(intent);
                return;
            }
            return;
        }
        throw new IllegalStateException("No intents added to TaskStackBuilder; cannot startActivities");
    }

    @Nullable
    /* renamed from: a */
    public PendingIntent m35994a(int i, int i2) {
        return m35993a(i, i2, null);
    }

    @Nullable
    /* renamed from: a */
    public PendingIntent m35993a(int i, int i2, @Nullable Bundle bundle) {
        if (!this.f3266b.isEmpty()) {
            ArrayList<Intent> arrayList = this.f3266b;
            Intent[] intentArr = (Intent[]) arrayList.toArray(new Intent[arrayList.size()]);
            intentArr[0] = new Intent(intentArr[0]).addFlags(268484608);
            if (Build.VERSION.SDK_INT >= 16) {
                return PendingIntent.getActivities(this.f3267c, i, intentArr, i2, bundle);
            }
            return PendingIntent.getActivities(this.f3267c, i, intentArr, i2);
        }
        throw new IllegalStateException("No intents added to TaskStackBuilder; cannot getPendingIntent");
    }

    @NonNull
    /* renamed from: c */
    public Intent[] m35982c() {
        Intent[] intentArr = new Intent[this.f3266b.size()];
        if (intentArr.length == 0) {
            return intentArr;
        }
        intentArr[0] = new Intent(this.f3266b.get(0)).addFlags(268484608);
        for (int i = 1; i < intentArr.length; i++) {
            intentArr[i] = new Intent(this.f3266b.get(i));
        }
        return intentArr;
    }
}
