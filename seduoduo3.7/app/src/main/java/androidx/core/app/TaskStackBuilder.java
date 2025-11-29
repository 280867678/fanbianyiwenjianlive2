package androidx.core.app;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import com.lody.virtual.remote.InstalledAppInfo;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class TaskStackBuilder implements Iterable<Intent> {

    /* renamed from: a */
    public final ArrayList<Intent> f3192a = new ArrayList<>();

    /* renamed from: b */
    public final Context f3193b;

    /* loaded from: classes.dex */
    public interface SupportParentable {
        @Nullable
        Intent getSupportParentActivityIntent();
    }

    public TaskStackBuilder(Context context) {
        this.f3193b = context;
    }

    @NonNull
    /* renamed from: a */
    public static TaskStackBuilder m40154a(@NonNull Context context) {
        return new TaskStackBuilder(context);
    }

    @Override // java.lang.Iterable
    @Deprecated
    public Iterator<Intent> iterator() {
        return this.f3192a.iterator();
    }

    @NonNull
    /* renamed from: a */
    public TaskStackBuilder m40153a(@NonNull Intent intent) {
        this.f3192a.add(intent);
        return this;
    }

    @NonNull
    /* renamed from: a */
    public TaskStackBuilder m40156a(@NonNull Activity activity) {
        Intent supportParentActivityIntent = activity instanceof SupportParentable ? ((SupportParentable) activity).getSupportParentActivityIntent() : null;
        if (supportParentActivityIntent == null) {
            supportParentActivityIntent = NavUtils.m40299a(activity);
        }
        if (supportParentActivityIntent != null) {
            ComponentName component = supportParentActivityIntent.getComponent();
            if (component == null) {
                component = supportParentActivityIntent.resolveActivity(this.f3193b.getPackageManager());
            }
            m40155a(component);
            m40153a(supportParentActivityIntent);
        }
        return this;
    }

    /* renamed from: a */
    public TaskStackBuilder m40155a(ComponentName componentName) {
        int size = this.f3192a.size();
        try {
            Intent a = NavUtils.m40297a(this.f3193b, componentName);
            while (a != null) {
                this.f3192a.add(size, a);
                a = NavUtils.m40297a(this.f3193b, a.getComponent());
            }
            return this;
        } catch (PackageManager.NameNotFoundException e) {
            Log.e("TaskStackBuilder", "Bad ComponentName while traversing activity parent metadata");
            throw new IllegalArgumentException(e);
        }
    }

    /* renamed from: a */
    public void m40157a() {
        m40152a((Bundle) null);
    }

    /* renamed from: a */
    public void m40152a(@Nullable Bundle bundle) {
        if (!this.f3192a.isEmpty()) {
            ArrayList<Intent> arrayList = this.f3192a;
            Intent[] intentArr = (Intent[]) arrayList.toArray(new Intent[arrayList.size()]);
            intentArr[0] = new Intent(intentArr[0]).addFlags(268484608);
            if (!ContextCompat.m40145a(this.f3193b, intentArr, bundle)) {
                Intent intent = new Intent(intentArr[intentArr.length - 1]);
                intent.addFlags(InstalledAppInfo.FLAG_XPOSED_MODULE);
                this.f3193b.startActivity(intent);
                return;
            }
            return;
        }
        throw new IllegalStateException("No intents added to TaskStackBuilder; cannot startActivities");
    }
}
