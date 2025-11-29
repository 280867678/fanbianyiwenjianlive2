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
        /* renamed from: x */
        Intent mo25688x();
    }

    private C0459m(Context context) {
        this.f2783b = context;
    }

    /* renamed from: e */
    public static C0459m m25691e(Context context) {
        return new C0459m(context);
    }

    /* renamed from: b */
    public C0459m m25694b(Intent intent) {
        this.f2782a.add(intent);
        return this;
    }

    /* renamed from: c */
    public C0459m m25693c(Activity activity) {
        Intent mo25688x = activity instanceof AbstractC0460a ? ((AbstractC0460a) activity).mo25688x() : null;
        if (mo25688x == null) {
            mo25688x = C0448f.m25744a(activity);
        }
        if (mo25688x != null) {
            ComponentName component = mo25688x.getComponent();
            if (component == null) {
                component = mo25688x.resolveActivity(this.f2783b.getPackageManager());
            }
            m25692d(component);
            m25694b(mo25688x);
        }
        return this;
    }

    /* renamed from: d */
    public C0459m m25692d(ComponentName componentName) {
        int size = this.f2782a.size();
        try {
            Context context = this.f2783b;
            while (true) {
                Intent m25743b = C0448f.m25743b(context, componentName);
                if (m25743b == null) {
                    return this;
                }
                this.f2782a.add(size, m25743b);
                context = this.f2783b;
                componentName = m25743b.getComponent();
            }
        } catch (PackageManager.NameNotFoundException e) {
            Log.e("TaskStackBuilder", "Bad ComponentName while traversing activity parent metadata");
            throw new IllegalArgumentException(e);
        }
    }

    /* renamed from: f */
    public void m25690f() {
        m25689g(null);
    }

    /* renamed from: g */
    public void m25689g(Bundle bundle) {
        if (!this.f2782a.isEmpty()) {
            ArrayList<Intent> arrayList = this.f2782a;
            Intent[] intentArr = (Intent[]) arrayList.toArray(new Intent[arrayList.size()]);
            intentArr[0] = new Intent(intentArr[0]).addFlags(268484608);
            if (C0464b.m25675i(this.f2783b, intentArr, bundle)) {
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
