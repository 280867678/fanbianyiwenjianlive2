package androidx.core.app;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import androidx.core.content.C0464b;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: androidx.core.app.m */
/* loaded from: classes.dex */
public final class C0459m implements Iterable<Intent> {

    /* renamed from: a */
    private final ArrayList<Intent> f2782a = new ArrayList<>();

    /* renamed from: b */
    private final Context f2783b;

    /* renamed from: androidx.core.app.m$a */
    /* loaded from: classes.dex */
    public interface AbstractC0460a {
        /* renamed from: t */
        Intent mo24653t();
    }

    private C0459m(Context context) {
        this.f2783b = context;
    }

    /* renamed from: e */
    public static C0459m m24656e(Context context) {
        return new C0459m(context);
    }

    /* renamed from: b */
    public C0459m m24659b(Intent intent) {
        this.f2782a.add(intent);
        return this;
    }

    /* renamed from: c */
    public C0459m m24658c(Activity activity) {
        Intent mo24653t = activity instanceof AbstractC0460a ? ((AbstractC0460a) activity).mo24653t() : null;
        if (mo24653t == null) {
            mo24653t = C0448f.m24709a(activity);
        }
        if (mo24653t != null) {
            ComponentName component = mo24653t.getComponent();
            if (component == null) {
                component = mo24653t.resolveActivity(this.f2783b.getPackageManager());
            }
            m24657d(component);
            m24659b(mo24653t);
        }
        return this;
    }

    /* renamed from: d */
    public C0459m m24657d(ComponentName componentName) {
        int size = this.f2782a.size();
        try {
            Context context = this.f2783b;
            while (true) {
                Intent m24708b = C0448f.m24708b(context, componentName);
                if (m24708b == null) {
                    return this;
                }
                this.f2782a.add(size, m24708b);
                context = this.f2783b;
                componentName = m24708b.getComponent();
            }
        } catch (PackageManager.NameNotFoundException e) {
            Log.e("TaskStackBuilder", "Bad ComponentName while traversing activity parent metadata");
            throw new IllegalArgumentException(e);
        }
    }

    /* renamed from: f */
    public void m24655f() {
        m24654g(null);
    }

    /* renamed from: g */
    public void m24654g(Bundle bundle) {
        if (!this.f2782a.isEmpty()) {
            ArrayList<Intent> arrayList = this.f2782a;
            Intent[] intentArr = (Intent[]) arrayList.toArray(new Intent[arrayList.size()]);
            intentArr[0] = new Intent(intentArr[0]).addFlags(268484608);
            if (C0464b.m24640i(this.f2783b, intentArr, bundle)) {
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
