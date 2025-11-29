package i.b.a.q;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.DialogFragment;
import android.app.Fragment;
import android.app.FragmentManager;
import android.os.Build;
import android.os.Bundle;
import android.support.v4.app.FragmentActivity;
import android.support.v4.app.k;
import android.support.v4.app.o;
import android.util.Log;
import i.b.a.c;

/* compiled from: ErrorDialogManager.java */
/* loaded from: classes.dex */
public class e {
    public static final String KEY_EVENT_TYPE_ON_CLOSE = "de.greenrobot.eventbus.errordialog.event_type_on_close";
    public static final String KEY_FINISH_AFTER_DIALOG = "de.greenrobot.eventbus.errordialog.finish_after_dialog";
    public static final String KEY_ICON_ID = "de.greenrobot.eventbus.errordialog.icon_id";
    public static final String KEY_MESSAGE = "de.greenrobot.eventbus.errordialog.message";
    public static final String KEY_TITLE = "de.greenrobot.eventbus.errordialog.title";

    /* renamed from: a  reason: collision with root package name */
    protected static final String f12697a = "de.greenrobot.eventbus.error_dialog";

    /* renamed from: b  reason: collision with root package name */
    protected static final String f12698b = "de.greenrobot.eventbus.error_dialog_manager";
    public static c<?> factory;

    private static boolean b(Activity activity) {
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

    public static void a(Activity activity) {
        a(activity, false, null);
    }

    public static void a(Activity activity, boolean z) {
        a(activity, z, null);
    }

    public static void a(Activity activity, boolean z, Bundle bundle) {
        a(activity, activity.getClass(), z, bundle);
    }

    public static void a(Activity activity, Object obj, boolean z, Bundle bundle) {
        if (factory == null) {
            throw new RuntimeException("You must set the static factory field to configure error dialogs for your app.");
        } else if (b(activity)) {
            b.a(activity, obj, z, bundle);
        } else {
            a.a(activity, obj, z, bundle);
        }
    }

    /* compiled from: ErrorDialogManager.java */
    @TargetApi(11)
    /* loaded from: classes.dex */
    public static class a extends Fragment {

        /* renamed from: a  reason: collision with root package name */
        protected boolean f12699a;

        /* renamed from: b  reason: collision with root package name */
        protected Bundle f12700b;

        /* renamed from: c  reason: collision with root package name */
        private c f12701c;

        /* renamed from: d  reason: collision with root package name */
        private Object f12702d;

        public void a(h hVar) {
            if (e.b(this.f12702d, hVar)) {
                e.a(hVar);
                FragmentManager fragmentManager = getFragmentManager();
                fragmentManager.executePendingTransactions();
                DialogFragment dialogFragment = (DialogFragment) fragmentManager.findFragmentByTag(e.f12697a);
                if (dialogFragment != null) {
                    dialogFragment.dismiss();
                }
                DialogFragment dialogFragment2 = (DialogFragment) e.factory.a(hVar, this.f12699a, this.f12700b);
                if (dialogFragment2 != null) {
                    dialogFragment2.show(fragmentManager, e.f12697a);
                }
            }
        }

        @Override // android.app.Fragment
        public void onPause() {
            this.f12701c.g(this);
            super.onPause();
        }

        @Override // android.app.Fragment
        public void onResume() {
            super.onResume();
            this.f12701c = e.factory.f12696a.b();
            this.f12701c.e(this);
        }

        public static void a(Activity activity, Object obj, boolean z, Bundle bundle) {
            FragmentManager fragmentManager = activity.getFragmentManager();
            a aVar = (a) fragmentManager.findFragmentByTag(e.f12698b);
            if (aVar == null) {
                aVar = new a();
                fragmentManager.beginTransaction().add(aVar, e.f12698b).commit();
                fragmentManager.executePendingTransactions();
            }
            aVar.f12699a = z;
            aVar.f12700b = bundle;
            aVar.f12702d = obj;
        }
    }

    /* compiled from: ErrorDialogManager.java */
    /* loaded from: classes.dex */
    public static class b extends android.support.v4.app.Fragment {
        protected boolean d0;
        protected Bundle e0;
        private c f0;
        private boolean g0;
        private Object h0;

        public void a(h hVar) {
            if (e.b(this.h0, hVar)) {
                e.a(hVar);
                o n = n();
                n.b();
                k a2 = n.a(e.f12697a);
                if (a2 != null) {
                    a2.x0();
                }
                k kVar = (k) e.factory.a(hVar, this.d0, this.e0);
                if (kVar != null) {
                    kVar.a(n, e.f12697a);
                }
            }
        }

        public void c(Bundle bundle) {
            e.super.c(bundle);
            this.f0 = e.factory.f12696a.b();
            this.f0.e(this);
            this.g0 = true;
        }

        public void e0() {
            this.f0.g(this);
            e.super.e0();
        }

        public void f0() {
            e.super.f0();
            if (this.g0) {
                this.g0 = false;
                return;
            }
            this.f0 = e.factory.f12696a.b();
            this.f0.e(this);
        }

        public static void a(Activity activity, Object obj, boolean z, Bundle bundle) {
            o supportFragmentManager = ((FragmentActivity) activity).getSupportFragmentManager();
            b a2 = supportFragmentManager.a(e.f12698b);
            if (a2 == null) {
                a2 = new b();
                supportFragmentManager.a().a(a2, e.f12698b).e();
                supportFragmentManager.b();
            }
            a2.d0 = z;
            a2.e0 = bundle;
            a2.h0 = obj;
        }
    }

    protected static void a(h hVar) {
        i.b.a.q.b bVar = factory.f12696a;
        if (bVar.f12692f) {
            String str = bVar.f12693g;
            if (str == null) {
                str = c.TAG;
            }
            Log.i(str, "Error dialog manager received exception", hVar.f12704a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean b(Object obj, h hVar) {
        Object a2;
        return hVar == null || (a2 = hVar.a()) == null || a2.equals(obj);
    }
}
