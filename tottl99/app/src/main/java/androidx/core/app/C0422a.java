package androidx.core.app;

import android.app.Activity;
import android.content.Intent;
import android.content.IntentSender;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import androidx.core.content.C0453b;

/* renamed from: androidx.core.app.a */
/* loaded from: classes.dex */
public class C0422a extends C0453b {

    /* renamed from: c */
    private static AbstractC0426d f2684c;

    /* renamed from: androidx.core.app.a$a */
    /* loaded from: classes.dex */
    class RunnableC0423a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ String[] f2685a;

        /* renamed from: b */
        final /* synthetic */ Activity f2686b;

        /* renamed from: c */
        final /* synthetic */ int f2687c;

        RunnableC0423a(String[] strArr, Activity activity, int i) {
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
            ((AbstractC0425c) this.f2686b).onRequestPermissionsResult(this.f2687c, this.f2685a, iArr);
        }
    }

    /* renamed from: androidx.core.app.a$b */
    /* loaded from: classes.dex */
    class RunnableC0424b implements Runnable {

        /* renamed from: a */
        final /* synthetic */ Activity f2688a;

        RunnableC0424b(Activity activity) {
            this.f2688a = activity;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f2688a.isFinishing() || C0429c.m2396i(this.f2688a)) {
                return;
            }
            this.f2688a.recreate();
        }
    }

    /* renamed from: androidx.core.app.a$c */
    /* loaded from: classes.dex */
    public interface AbstractC0425c {
        void onRequestPermissionsResult(int i, String[] strArr, int[] iArr);
    }

    /* renamed from: androidx.core.app.a$d */
    /* loaded from: classes.dex */
    public interface AbstractC0426d {
        /* renamed from: a */
        boolean mo2620a(Activity activity, int i, int i2, Intent intent);

        /* renamed from: b */
        boolean mo2621b(Activity activity, String[] strArr, int i);
    }

    /* renamed from: androidx.core.app.a$e */
    /* loaded from: classes.dex */
    public interface AbstractC0427e {
        /* renamed from: c */
        void mo2622c(int i);
    }

    /* renamed from: k */
    public static void m2378k(Activity activity) {
        if (Build.VERSION.SDK_INT >= 16) {
            activity.finishAffinity();
        } else {
            activity.finish();
        }
    }

    /* renamed from: l */
    public static AbstractC0426d m2379l() {
        return f2684c;
    }

    /* renamed from: m */
    public static void m2380m(Activity activity) {
        int i = Build.VERSION.SDK_INT;
        if (i < 28) {
            if (i <= 23) {
                new Handler(activity.getMainLooper()).post(new RunnableC0424b(activity));
                return;
            } else if (C0429c.m2396i(activity)) {
                return;
            }
        }
        activity.recreate();
    }

    /* renamed from: n */
    public static void m2381n(Activity activity, String[] strArr, int i) {
        AbstractC0426d abstractC0426d = f2684c;
        if (abstractC0426d == null || !abstractC0426d.mo2621b(activity, strArr, i)) {
            if (Build.VERSION.SDK_INT >= 23) {
                if (activity instanceof AbstractC0427e) {
                    ((AbstractC0427e) activity).mo2622c(i);
                }
                activity.requestPermissions(strArr, i);
            } else if (!(activity instanceof AbstractC0425c)) {
            } else {
                new Handler(Looper.getMainLooper()).post(new RunnableC0423a(strArr, activity, i));
            }
        }
    }

    /* renamed from: o */
    public static boolean m2382o(Activity activity, String str) {
        if (Build.VERSION.SDK_INT >= 23) {
            return activity.shouldShowRequestPermissionRationale(str);
        }
        return false;
    }

    /* renamed from: p */
    public static void m2383p(Activity activity, Intent intent, int i, Bundle bundle) {
        if (Build.VERSION.SDK_INT >= 16) {
            activity.startActivityForResult(intent, i, bundle);
        } else {
            activity.startActivityForResult(intent, i);
        }
    }

    /* renamed from: q */
    public static void m2384q(Activity activity, IntentSender intentSender, int i, Intent intent, int i2, int i3, int i4, Bundle bundle) {
        if (Build.VERSION.SDK_INT >= 16) {
            activity.startIntentSenderForResult(intentSender, i, intent, i2, i3, i4, bundle);
        } else {
            activity.startIntentSenderForResult(intentSender, i, intent, i2, i3, i4);
        }
    }
}
