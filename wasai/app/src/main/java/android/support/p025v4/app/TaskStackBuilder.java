package android.support.p025v4.app;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.support.p025v4.content.ContextCompat;
import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: android.support.v4.app.af */
/* loaded from: classes.dex */
public final class TaskStackBuilder implements Iterable<Intent> {

    /* renamed from: a */
    private final ArrayList<Intent> f1596a = new ArrayList<>();

    /* renamed from: b */
    private final Context f1597b;

    /* compiled from: TaskStackBuilder.java */
    /* renamed from: android.support.v4.app.af$a */
    /* loaded from: classes.dex */
    public interface AbstractC0249a {
        Intent getSupportParentActivityIntent();
    }

    private TaskStackBuilder(Context context) {
        this.f1597b = context;
    }

    /* renamed from: a */
    public static TaskStackBuilder m24826a(Context context) {
        return new TaskStackBuilder(context);
    }

    /* renamed from: a */
    public TaskStackBuilder m24825a(Intent intent) {
        this.f1596a.add(intent);
        return this;
    }

    /* renamed from: a */
    public TaskStackBuilder m24828a(Activity activity) {
        Intent supportParentActivityIntent = activity instanceof AbstractC0249a ? ((AbstractC0249a) activity).getSupportParentActivityIntent() : null;
        if (supportParentActivityIntent == null) {
            supportParentActivityIntent = NavUtils.m24531a(activity);
        }
        if (supportParentActivityIntent != null) {
            ComponentName component = supportParentActivityIntent.getComponent();
            if (component == null) {
                component = supportParentActivityIntent.resolveActivity(this.f1597b.getPackageManager());
            }
            m24827a(component);
            m24825a(supportParentActivityIntent);
        }
        return this;
    }

    /* renamed from: a */
    public TaskStackBuilder m24827a(ComponentName componentName) {
        int size = this.f1596a.size();
        try {
            Intent a = NavUtils.m24529a(this.f1597b, componentName);
            while (a != null) {
                this.f1596a.add(size, a);
                a = NavUtils.m24529a(this.f1597b, a.getComponent());
            }
            return this;
        } catch (PackageManager.NameNotFoundException e) {
            Log.e("TaskStackBuilder", "Bad ComponentName while traversing activity parent metadata");
            throw new IllegalArgumentException(e);
        }
    }

    @Override // java.lang.Iterable
    @Deprecated
    public Iterator<Intent> iterator() {
        return this.f1596a.iterator();
    }

    /* renamed from: a */
    public void m24829a() {
        m24824a((Bundle) null);
    }

    /* renamed from: a */
    public void m24824a(Bundle bundle) {
        if (!this.f1596a.isEmpty()) {
            ArrayList<Intent> arrayList = this.f1596a;
            Intent[] intentArr = (Intent[]) arrayList.toArray(new Intent[arrayList.size()]);
            intentArr[0] = new Intent(intentArr[0]).addFlags(268484608);
            if (!ContextCompat.m24402a(this.f1597b, intentArr, bundle)) {
                Intent intent = new Intent(intentArr[intentArr.length - 1]);
                intent.addFlags(268435456);
                this.f1597b.startActivity(intent);
                return;
            }
            return;
        }
        throw new IllegalStateException("No intents added to TaskStackBuilder; cannot startActivities");
    }
}
