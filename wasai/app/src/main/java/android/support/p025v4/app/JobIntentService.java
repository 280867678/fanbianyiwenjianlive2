package android.support.p025v4.app;

import android.app.Service;
import android.content.ComponentName;
import android.os.Build;
import java.util.ArrayList;
import java.util.HashMap;

/* renamed from: android.support.v4.app.JobIntentService */
/* loaded from: classes.dex */
public abstract class JobIntentService extends Service {

    /* renamed from: e */
    static final Object f1540e = new Object();

    /* renamed from: f */
    static final HashMap<ComponentName, Object> f1541f = new HashMap<>();

    /* renamed from: a */
    boolean f1542a = false;

    /* renamed from: b */
    boolean f1543b = false;

    /* renamed from: c */
    boolean f1544c = false;

    /* renamed from: d */
    final ArrayList<Object> f1545d;

    public JobIntentService() {
        if (Build.VERSION.SDK_INT >= 26) {
            this.f1545d = null;
        } else {
            this.f1545d = new ArrayList<>();
        }
    }
}
