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
import androidx.core.content.c;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: TaskStackBuilder.java */
/* loaded from: classes.dex */
public final class t implements Iterable<Intent> {
    private static final String q0 = "TaskStackBuilder";
    private final ArrayList<Intent> o0 = new ArrayList<>();
    private final Context p0;

    /* compiled from: TaskStackBuilder.java */
    /* loaded from: classes.dex */
    public interface a {
        @Nullable
        Intent getSupportParentActivityIntent();
    }

    private t(Context context) {
        this.p0 = context;
    }

    @NonNull
    public static t a(@NonNull Context context) {
        return new t(context);
    }

    @Deprecated
    public static t b(Context context) {
        return a(context);
    }

    public void c() {
        a((Bundle) null);
    }

    @Override // java.lang.Iterable
    @Deprecated
    public Iterator<Intent> iterator() {
        return this.o0.iterator();
    }

    @NonNull
    public t a(@NonNull Intent intent) {
        this.o0.add(intent);
        return this;
    }

    @NonNull
    public t b(@NonNull Intent intent) {
        ComponentName component = intent.getComponent();
        if (component == null) {
            component = intent.resolveActivity(this.p0.getPackageManager());
        }
        if (component != null) {
            a(component);
        }
        a(intent);
        return this;
    }

    @NonNull
    public t a(@NonNull Activity activity) {
        Intent supportParentActivityIntent = activity instanceof a ? ((a) activity).getSupportParentActivityIntent() : null;
        if (supportParentActivityIntent == null) {
            supportParentActivityIntent = k.a(activity);
        }
        if (supportParentActivityIntent != null) {
            ComponentName component = supportParentActivityIntent.getComponent();
            if (component == null) {
                component = supportParentActivityIntent.resolveActivity(this.p0.getPackageManager());
            }
            a(component);
            a(supportParentActivityIntent);
        }
        return this;
    }

    @Deprecated
    public Intent b(int i) {
        return a(i);
    }

    @NonNull
    public Intent[] b() {
        Intent[] intentArr = new Intent[this.o0.size()];
        if (intentArr.length == 0) {
            return intentArr;
        }
        intentArr[0] = new Intent(this.o0.get(0)).addFlags(268484608);
        for (int i = 1; i < intentArr.length; i++) {
            intentArr[i] = new Intent(this.o0.get(i));
        }
        return intentArr;
    }

    @NonNull
    public t a(@NonNull Class<?> cls) {
        return a(new ComponentName(this.p0, cls));
    }

    public t a(ComponentName componentName) {
        int size = this.o0.size();
        try {
            Intent a2 = k.a(this.p0, componentName);
            while (a2 != null) {
                this.o0.add(size, a2);
                a2 = k.a(this.p0, a2.getComponent());
            }
            return this;
        } catch (PackageManager.NameNotFoundException e) {
            Log.e(q0, "Bad ComponentName while traversing activity parent metadata");
            throw new IllegalArgumentException(e);
        }
    }

    public int a() {
        return this.o0.size();
    }

    @Nullable
    public Intent a(int i) {
        return this.o0.get(i);
    }

    public void a(@Nullable Bundle bundle) {
        if (!this.o0.isEmpty()) {
            ArrayList<Intent> arrayList = this.o0;
            Intent[] intentArr = (Intent[]) arrayList.toArray(new Intent[arrayList.size()]);
            intentArr[0] = new Intent(intentArr[0]).addFlags(268484608);
            if (!c.a(this.p0, intentArr, bundle)) {
                Intent intent = new Intent(intentArr[intentArr.length - 1]);
                intent.addFlags(268435456);
                this.p0.startActivity(intent);
                return;
            }
            return;
        }
        throw new IllegalStateException("No intents added to TaskStackBuilder; cannot startActivities");
    }

    @Nullable
    public PendingIntent a(int i, int i2) {
        return a(i, i2, null);
    }

    @Nullable
    public PendingIntent a(int i, int i2, @Nullable Bundle bundle) {
        if (!this.o0.isEmpty()) {
            ArrayList<Intent> arrayList = this.o0;
            Intent[] intentArr = (Intent[]) arrayList.toArray(new Intent[arrayList.size()]);
            intentArr[0] = new Intent(intentArr[0]).addFlags(268484608);
            if (Build.VERSION.SDK_INT >= 16) {
                return PendingIntent.getActivities(this.p0, i, intentArr, i2, bundle);
            }
            return PendingIntent.getActivities(this.p0, i, intentArr, i2);
        }
        throw new IllegalStateException("No intents added to TaskStackBuilder; cannot getPendingIntent");
    }
}
