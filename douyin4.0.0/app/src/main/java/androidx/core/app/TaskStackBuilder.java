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
    private static final String f4622a = "TaskStackBuilder";

    /* renamed from: b */
    private final ArrayList<Intent> f4623b = new ArrayList<>();

    /* renamed from: c */
    private final Context f4624c;

    /* compiled from: TaskStackBuilder.java */
    /* renamed from: androidx.core.app.t$a */
    /* loaded from: classes.dex */
    public interface AbstractC0501a {
        @Nullable
        Intent getSupportParentActivityIntent();
    }

    private TaskStackBuilder(Context context) {
        this.f4624c = context;
    }

    @NonNull
    /* renamed from: a */
    public static TaskStackBuilder m39787a(@NonNull Context context) {
        return new TaskStackBuilder(context);
    }

    @Deprecated
    /* renamed from: b */
    public static TaskStackBuilder m39781b(Context context) {
        return m39787a(context);
    }

    @NonNull
    /* renamed from: a */
    public TaskStackBuilder m39786a(@NonNull Intent intent) {
        this.f4623b.add(intent);
        return this;
    }

    @NonNull
    /* renamed from: b */
    public TaskStackBuilder m39780b(@NonNull Intent intent) {
        ComponentName component = intent.getComponent();
        if (component == null) {
            component = intent.resolveActivity(this.f4624c.getPackageManager());
        }
        if (component != null) {
            m39788a(component);
        }
        m39786a(intent);
        return this;
    }

    @NonNull
    /* renamed from: a */
    public TaskStackBuilder m39789a(@NonNull Activity activity) {
        Intent supportParentActivityIntent = activity instanceof AbstractC0501a ? ((AbstractC0501a) activity).getSupportParentActivityIntent() : null;
        if (supportParentActivityIntent == null) {
            supportParentActivityIntent = NavUtils.m39930b(activity);
        }
        if (supportParentActivityIntent != null) {
            ComponentName component = supportParentActivityIntent.getComponent();
            if (component == null) {
                component = supportParentActivityIntent.resolveActivity(this.f4624c.getPackageManager());
            }
            m39788a(component);
            m39786a(supportParentActivityIntent);
        }
        return this;
    }

    @NonNull
    /* renamed from: a */
    public TaskStackBuilder m39784a(@NonNull Class<?> cls) {
        return m39788a(new ComponentName(this.f4624c, cls));
    }

    /* renamed from: a */
    public TaskStackBuilder m39788a(ComponentName componentName) {
        int size = this.f4623b.size();
        try {
            Intent a = NavUtils.m39932a(this.f4624c, componentName);
            while (a != null) {
                this.f4623b.add(size, a);
                a = NavUtils.m39932a(this.f4624c, a.getComponent());
            }
            return this;
        } catch (PackageManager.NameNotFoundException e) {
            Log.e(f4622a, "Bad ComponentName while traversing activity parent metadata");
            throw new IllegalArgumentException(e);
        }
    }

    /* renamed from: a */
    public int m39793a() {
        return this.f4623b.size();
    }

    @Deprecated
    /* renamed from: a */
    public Intent m39792a(int i) {
        return m39782b(i);
    }

    @Nullable
    /* renamed from: b */
    public Intent m39782b(int i) {
        return this.f4623b.get(i);
    }

    @Override // java.lang.Iterable
    @Deprecated
    public Iterator<Intent> iterator() {
        return this.f4623b.iterator();
    }

    /* renamed from: b */
    public void m39783b() {
        m39785a((Bundle) null);
    }

    /* renamed from: a */
    public void m39785a(@Nullable Bundle bundle) {
        if (!this.f4623b.isEmpty()) {
            ArrayList<Intent> arrayList = this.f4623b;
            Intent[] intentArr = (Intent[]) arrayList.toArray(new Intent[arrayList.size()]);
            intentArr[0] = new Intent(intentArr[0]).addFlags(268484608);
            if (!ContextCompat.m39731a(this.f4624c, intentArr, bundle)) {
                Intent intent = new Intent(intentArr[intentArr.length - 1]);
                intent.addFlags(268435456);
                this.f4624c.startActivity(intent);
                return;
            }
            return;
        }
        throw new IllegalStateException("No intents added to TaskStackBuilder; cannot startActivities");
    }

    @Nullable
    /* renamed from: a */
    public PendingIntent m39791a(int i, int i2) {
        return m39790a(i, i2, null);
    }

    @Nullable
    /* renamed from: a */
    public PendingIntent m39790a(int i, int i2, @Nullable Bundle bundle) {
        if (!this.f4623b.isEmpty()) {
            ArrayList<Intent> arrayList = this.f4623b;
            Intent[] intentArr = (Intent[]) arrayList.toArray(new Intent[arrayList.size()]);
            intentArr[0] = new Intent(intentArr[0]).addFlags(268484608);
            if (Build.VERSION.SDK_INT >= 16) {
                return PendingIntent.getActivities(this.f4624c, i, intentArr, i2, bundle);
            }
            return PendingIntent.getActivities(this.f4624c, i, intentArr, i2);
        }
        throw new IllegalStateException("No intents added to TaskStackBuilder; cannot getPendingIntent");
    }

    @NonNull
    /* renamed from: c */
    public Intent[] m39779c() {
        Intent[] intentArr = new Intent[this.f4623b.size()];
        if (intentArr.length == 0) {
            return intentArr;
        }
        intentArr[0] = new Intent(this.f4623b.get(0)).addFlags(268484608);
        for (int i = 1; i < intentArr.length; i++) {
            intentArr[i] = new Intent(this.f4623b.get(i));
        }
        return intentArr;
    }
}
