package androidx.core.app;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import androidx.core.content.C0453b;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: androidx.core.app.m */
/* loaded from: classes.dex */
public final class C0448m implements Iterable<Intent> {

    /* renamed from: a */
    private final ArrayList<Intent> f2782a = new ArrayList<>();

    /* renamed from: b */
    private final Context f2783b;

    /* renamed from: androidx.core.app.m$a */
    /* loaded from: classes.dex */
    public interface AbstractC0449a {
        /* renamed from: t */
        Intent mo218t();
    }

    private C0448m(Context context) {
        this.f2783b = context;
    }

    /* renamed from: e */
    public static C0448m m2452e(Context context) {
        return new C0448m(context);
    }

    /* renamed from: b */
    public C0448m mo2662b(Intent intent) {
        this.f2782a.add(intent);
        return this;
    }

    /* renamed from: c */
    public C0448m mo2663c(Activity activity) {
        Intent mo218t = activity instanceof AbstractC0449a ? ((AbstractC0449a) activity).mo218t() : null;
        if (mo218t == null) {
            mo218t = C0437f.m2402a(activity);
        }
        if (mo218t != null) {
            ComponentName component = mo218t.getComponent();
            if (component == null) {
                component = mo218t.resolveActivity(this.f2783b.getPackageManager());
            }
            mo2664d(component);
            mo2662b(mo218t);
        }
        return this;
    }

    /* renamed from: d */
    public C0448m mo2664d(ComponentName componentName) {
        int size = this.f2782a.size();
        try {
            Context context = this.f2783b;
            while (true) {
                Intent m2403b = C0437f.m2403b(context, componentName);
                if (m2403b == null) {
                    return this;
                }
                this.f2782a.add(size, m2403b);
                context = this.f2783b;
                componentName = m2403b.getComponent();
            }
        } catch (PackageManager.NameNotFoundException e) {
            Log.e("TaskStackBuilder", "Bad ComponentName while traversing activity parent metadata");
            throw new IllegalArgumentException(e);
        }
    }

    /* renamed from: f */
    public void mo2665f() {
        mo2666g(null);
    }

    /* renamed from: g */
    public void mo2666g(Bundle bundle) {
        if (!this.f2782a.isEmpty()) {
            ArrayList<Intent> arrayList = this.f2782a;
            Intent[] intentArr = (Intent[]) arrayList.toArray(new Intent[arrayList.size()]);
            intentArr[0] = new Intent(intentArr[0]).addFlags(268484608);
            if (C0453b.m2473i(this.f2783b, intentArr, bundle)) {
                return;
            }
            Intent intent = new Intent(intentArr[intentArr.length - 1]);
            intent.addFlags(268435456);
            this.f2783b.startActivity(intent);
            return;
        }
        throw new IllegalStateException("No intents added to TaskStackBuilder; cannot startActivities");
    }

    @Override // java.lang.Iterable
    @Deprecated
    public Iterator<Intent> iterator() {
        return this.f2782a.iterator();
    }
}
