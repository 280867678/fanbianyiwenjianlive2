package org.greenrobot.eventbus.util;

import android.annotation.TargetApi;
import android.app.Activity;
import android.os.Build;
import android.os.Bundle;
import android.support.p019v4.app.DialogFragment;
import android.support.p019v4.app.Fragment;
import android.support.p019v4.app.FragmentActivity;
import android.support.p019v4.app.FragmentManager;
import android.util.Log;
import org.greenrobot.eventbus.C21094c;

/* loaded from: classes.dex */
public class ErrorDialogManager {

    /* renamed from: a */
    public static AbstractC21122c<?> f65577a = null;

    /* renamed from: b */
    protected static final String f65578b = "de.greenrobot.eventbus.error_dialog";

    /* renamed from: c */
    protected static final String f65579c = "de.greenrobot.eventbus.error_dialog_manager";

    /* renamed from: d */
    public static final String f65580d = "de.greenrobot.eventbus.errordialog.title";

    /* renamed from: e */
    public static final String f65581e = "de.greenrobot.eventbus.errordialog.message";

    /* renamed from: f */
    public static final String f65582f = "de.greenrobot.eventbus.errordialog.finish_after_dialog";

    /* renamed from: g */
    public static final String f65583g = "de.greenrobot.eventbus.errordialog.icon_id";

    /* renamed from: h */
    public static final String f65584h = "de.greenrobot.eventbus.errordialog.event_type_on_close";

    /* loaded from: classes.dex */
    public static class SupportManagerFragment extends Fragment {

        /* renamed from: a */
        protected boolean f65589a;

        /* renamed from: b */
        protected Bundle f65590b;

        /* renamed from: c */
        private C21094c f65591c;

        /* renamed from: d */
        private boolean f65592d;

        /* renamed from: e */
        private Object f65593e;

        @Override // android.support.p019v4.app.Fragment
        public void onCreate(Bundle bundle) {
            super.onCreate(bundle);
            this.f65591c = ErrorDialogManager.f65577a.f65612a.m2799b();
            this.f65591c.m2905a(this);
            this.f65592d = true;
        }

        @Override // android.support.p019v4.app.Fragment
        public void onResume() {
            super.onResume();
            if (this.f65592d) {
                this.f65592d = false;
                return;
            }
            this.f65591c = ErrorDialogManager.f65577a.f65612a.m2799b();
            this.f65591c.m2905a(this);
        }

        @Override // android.support.p019v4.app.Fragment
        public void onPause() {
            this.f65591c.m2889c(this);
            super.onPause();
        }

        public void onEventMainThread(C21127f fVar) {
            if (ErrorDialogManager.m2822b(this.f65593e, fVar)) {
                ErrorDialogManager.m2824a(fVar);
                FragmentManager fragmentManager = getFragmentManager();
                fragmentManager.executePendingTransactions();
                DialogFragment dialogFragment = (DialogFragment) fragmentManager.findFragmentByTag(ErrorDialogManager.f65578b);
                if (dialogFragment != null) {
                    dialogFragment.dismiss();
                }
                DialogFragment dialogFragment2 = (DialogFragment) ErrorDialogManager.f65577a.m2798a(fVar, this.f65589a, this.f65590b);
                if (dialogFragment2 != null) {
                    dialogFragment2.show(fragmentManager, ErrorDialogManager.f65578b);
                }
            }
        }

        /* renamed from: a */
        public static void m2819a(Activity activity, Object obj, boolean z, Bundle bundle) {
            FragmentManager supportFragmentManager = ((FragmentActivity) activity).getSupportFragmentManager();
            SupportManagerFragment supportManagerFragment = (SupportManagerFragment) supportFragmentManager.findFragmentByTag(ErrorDialogManager.f65579c);
            if (supportManagerFragment == null) {
                supportManagerFragment = new SupportManagerFragment();
                supportFragmentManager.beginTransaction().add(supportManagerFragment, ErrorDialogManager.f65579c).commit();
                supportFragmentManager.executePendingTransactions();
            }
            supportManagerFragment.f65589a = z;
            supportManagerFragment.f65590b = bundle;
            supportManagerFragment.f65593e = obj;
        }
    }

    @TargetApi(11)
    /* loaded from: classes.dex */
    public static class HoneycombManagerFragment extends android.app.Fragment {

        /* renamed from: a */
        protected boolean f65585a;

        /* renamed from: b */
        protected Bundle f65586b;

        /* renamed from: c */
        private C21094c f65587c;

        /* renamed from: d */
        private Object f65588d;

        @Override // android.app.Fragment
        public void onResume() {
            super.onResume();
            this.f65587c = ErrorDialogManager.f65577a.f65612a.m2799b();
            this.f65587c.m2905a(this);
        }

        @Override // android.app.Fragment
        public void onPause() {
            this.f65587c.m2889c(this);
            super.onPause();
        }

        /* renamed from: a */
        public void m2820a(C21127f fVar) {
            if (ErrorDialogManager.m2822b(this.f65588d, fVar)) {
                ErrorDialogManager.m2824a(fVar);
                android.app.FragmentManager fragmentManager = getFragmentManager();
                fragmentManager.executePendingTransactions();
                android.app.DialogFragment dialogFragment = (android.app.DialogFragment) fragmentManager.findFragmentByTag(ErrorDialogManager.f65578b);
                if (dialogFragment != null) {
                    dialogFragment.dismiss();
                }
                android.app.DialogFragment dialogFragment2 = (android.app.DialogFragment) ErrorDialogManager.f65577a.m2798a(fVar, this.f65585a, this.f65586b);
                if (dialogFragment2 != null) {
                    dialogFragment2.show(fragmentManager, ErrorDialogManager.f65578b);
                }
            }
        }

        /* renamed from: a */
        public static void m2821a(Activity activity, Object obj, boolean z, Bundle bundle) {
            android.app.FragmentManager fragmentManager = activity.getFragmentManager();
            HoneycombManagerFragment honeycombManagerFragment = (HoneycombManagerFragment) fragmentManager.findFragmentByTag(ErrorDialogManager.f65579c);
            if (honeycombManagerFragment == null) {
                honeycombManagerFragment = new HoneycombManagerFragment();
                fragmentManager.beginTransaction().add(honeycombManagerFragment, ErrorDialogManager.f65579c).commit();
                fragmentManager.executePendingTransactions();
            }
            honeycombManagerFragment.f65585a = z;
            honeycombManagerFragment.f65586b = bundle;
            honeycombManagerFragment.f65588d = obj;
        }
    }

    /* renamed from: a */
    public static void m2829a(Activity activity) {
        m2826a(activity, false, null);
    }

    /* renamed from: a */
    public static void m2827a(Activity activity, boolean z) {
        m2826a(activity, z, null);
    }

    /* renamed from: a */
    public static void m2826a(Activity activity, boolean z, Bundle bundle) {
        m2828a(activity, activity.getClass(), z, bundle);
    }

    /* renamed from: a */
    public static void m2828a(Activity activity, Object obj, boolean z, Bundle bundle) {
        if (f65577a == null) {
            throw new RuntimeException("You must set the static factory field to configure error dialogs for your app.");
        } else if (m2823b(activity)) {
            SupportManagerFragment.m2819a(activity, obj, z, bundle);
        } else {
            HoneycombManagerFragment.m2821a(activity, obj, z, bundle);
        }
    }

    /* renamed from: b */
    private static boolean m2823b(Activity activity) {
        String name;
        Class<?> cls = activity.getClass();
        do {
            cls = cls.getSuperclass();
            if (cls != null) {
                name = cls.getName();
                if (name.equals("android.support.v4.app.FragmentActivity")) {
                    return true;
                }
                if (name.startsWith("com.actionbarsherlock.app") && (name.endsWith(".SherlockActivity") || name.endsWith(".SherlockListActivity") || name.endsWith(".SherlockPreferenceActivity"))) {
                    throw new RuntimeException("Please use SherlockFragmentActivity. Illegal activity: " + name);
                }
            } else {
                throw new RuntimeException("Illegal activity type: " + activity.getClass());
            }
        } while (!name.equals("android.app.Activity"));
        if (Build.VERSION.SDK_INT >= 11) {
            return false;
        }
        throw new RuntimeException("Illegal activity without fragment support. Either use Android 3.0+ or android.support.v4.app.FragmentActivity.");
    }

    /* renamed from: a */
    protected static void m2824a(C21127f fVar) {
        if (f65577a.f65612a.f65608f) {
            String str = f65577a.f65612a.f65609g;
            if (str == null) {
                str = C21094c.f65485a;
            }
            Log.i(str, "Error dialog manager received exception", fVar.f65614a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static boolean m2822b(Object obj, C21127f fVar) {
        Object a;
        return fVar == null || (a = fVar.mo2789a()) == null || a.equals(obj);
    }
}
