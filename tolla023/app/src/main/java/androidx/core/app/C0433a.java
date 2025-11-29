package androidx.core.app;

import android.app.Activity;
import android.content.Intent;
import android.content.IntentSender;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import androidx.core.content.C0464b;

/* renamed from: androidx.core.app.a */
/* loaded from: classes.dex */
public class C0433a extends C0464b {

    /* renamed from: c */
    private static AbstractC0437d f2684c;

    /* renamed from: androidx.core.app.a$a */
    /* loaded from: classes.dex */
    class RunnableC0434a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ String[] f2685a;

        /* renamed from: b */
        final /* synthetic */ Activity f2686b;

        /* renamed from: c */
        final /* synthetic */ int f2687c;

        RunnableC0434a(String[] strArr, Activity activity, int i) {
            this.f2685a = strArr;
            this.f2686b = activity;
            this.f2687c = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            int[] iArr = new int[this.f2685a.length];
            PackageManager packageManager = this.f2686b.getPackageManager();
            String packageName = this.f2686b.getPackageName();
            int length = this.f2685a.length;
            for (int i = 0; i < length; i++) {
                iArr[i] = packageManager.checkPermission(this.f2685a[i], packageName);
            }
            ((AbstractC0436c) this.f2686b).onRequestPermissionsResult(this.f2687c, this.f2685a, iArr);
        }
    }

    /* renamed from: androidx.core.app.a$b */
    /* loaded from: classes.dex */
    class RunnableC0435b implements Runnable {

        /* renamed from: a */
        final /* synthetic */ Activity f2688a;

        RunnableC0435b(Activity activity) {
            this.f2688a = activity;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f2688a.isFinishing() || C0440c.m25750i(this.f2688a)) {
                return;
            }
            this.f2688a.recreate();
        }
    }

    /* renamed from: androidx.core.app.a$c */
    /* loaded from: classes.dex */
    public interface AbstractC0436c {
        void onRequestPermissionsResult(int i, String[] strArr, int[] iArr);
    }

    /* renamed from: androidx.core.app.a$d */
    /* loaded from: classes.dex */
    public interface AbstractC0437d {
        /* renamed from: a */
        boolean m25760a(Activity activity, int i, int i2, Intent intent);

        /* renamed from: b */
        boolean m25759b(Activity activity, String[] strArr, int i);
    }

    /* renamed from: androidx.core.app.a$e */
    /* loaded from: classes.dex */
    public interface AbstractC0438e {
        /* renamed from: c */
        void mo25374c(int i);
    }

    /* renamed from: k */
    public static void m25767k(Activity activity) {
        if (Build.VERSION.SDK_INT >= 16) {
            activity.finishAffinity();
        } else {
            activity.finish();
        }
    }

    /* renamed from: l */
    public static AbstractC0437d m25766l() {
        return f2684c;
    }

    /* renamed from: m */
    public static void m25765m(Activity activity) {
        int i = Build.VERSION.SDK_INT;
        if (i < 28) {
            if (i <= 23) {
                new Handler(activity.getMainLooper()).post(new RunnableC0435b(activity));
                return;
            } else if (C0440c.m25750i(activity)) {
                return;
            }
        }
        activity.recreate();
    }

    /* renamed from: n */
    public static void m25764n(Activity activity, String[] strArr, int i) {
        AbstractC0437d abstractC0437d = f2684c;
        if (abstractC0437d == null || !abstractC0437d.m25759b(activity, strArr, i)) {
            if (Build.VERSION.SDK_INT >= 23) {
                if (activity instanceof AbstractC0438e) {
                    ((AbstractC0438e) activity).mo25374c(i);
                }
                activity.requestPermissions(strArr, i);
            } else if (!(activity instanceof AbstractC0436c)) {
            } else {
                new Handler(Looper.getMainLooper()).post(new RunnableC0434a(strArr, activity, i));
            }
        }
    }

    /* renamed from: o */
    public static boolean m25763o(Activity activity, String str) {
        if (Build.VERSION.SDK_INT >= 23) {
            return activity.shouldShowRequestPermissionRationale(str);
        }
        return false;
    }

    /* renamed from: p */
    public static void m25762p(Activity activity, Intent intent, int i, Bundle bundle) {
        if (Build.VERSION.SDK_INT >= 16) {
            activity.startActivityForResult(intent, i, bundle);
        } else {
            activity.startActivityForResult(intent, i);
        }
    }

    /* renamed from: q */
    public static void m25761q(Activity activity, IntentSender intentSender, int i, Intent intent, int i2, int i3, int i4, Bundle bundle) {
        if (Build.VERSION.SDK_INT >= 16) {
            activity.startIntentSenderForResult(intentSender, i, intent, i2, i3, i4, bundle);
        } else {
            activity.startIntentSenderForResult(intentSender, i, intent, i2, i3, i4);
        }
    }
}
