package com.blankj.utilcode.util;

import android.annotation.TargetApi;
import android.app.Activity;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import android.util.Log;
import android.util.Pair;
import android.view.MotionEvent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.blankj.utilcode.constant.PermissionConstants;
import com.blankj.utilcode.util.UtilsTransActivity;
import com.blankj.utilcode.util.g1;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* compiled from: PermissionUtils.java */
/* loaded from: classes.dex */
public final class m0 {
    private static m0 m;
    private static f n;
    private static f o;

    /* renamed from: a  reason: collision with root package name */
    private String[] f3600a;

    /* renamed from: b  reason: collision with root package name */
    private c f3601b;

    /* renamed from: c  reason: collision with root package name */
    private d f3602c;

    /* renamed from: d  reason: collision with root package name */
    private g f3603d;
    private f e;
    private b f;
    private h g;
    private Set<String> h;
    private List<String> i;
    private List<String> j;
    private List<String> k;
    private List<String> l;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PermissionUtils.java */
    /* loaded from: classes.dex */
    public class a implements d.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Runnable f3604a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ UtilsTransActivity f3605b;

        a(Runnable runnable, UtilsTransActivity utilsTransActivity) {
            this.f3604a = runnable;
            this.f3605b = utilsTransActivity;
        }

        @Override // com.blankj.utilcode.util.m0.d.a
        public void a(boolean z) {
            if (z) {
                m0.this.k = new ArrayList();
                m0.this.l = new ArrayList();
                this.f3604a.run();
                return;
            }
            this.f3605b.finish();
            m0.this.i();
        }
    }

    /* compiled from: PermissionUtils.java */
    /* loaded from: classes.dex */
    public interface b {
        void onDenied(@NonNull List<String> list, @NonNull List<String> list2);

        void onGranted(@NonNull List<String> list);
    }

    /* compiled from: PermissionUtils.java */
    /* loaded from: classes.dex */
    public interface c {

        /* compiled from: PermissionUtils.java */
        /* loaded from: classes.dex */
        public interface a {
            void a(boolean z);
        }

        void a(@NonNull UtilsTransActivity utilsTransActivity, @NonNull List<String> list, @NonNull a aVar);
    }

    /* compiled from: PermissionUtils.java */
    /* loaded from: classes.dex */
    public interface d {

        /* compiled from: PermissionUtils.java */
        /* loaded from: classes.dex */
        public interface a {
            void a(boolean z);
        }

        void rationale(@NonNull UtilsTransActivity utilsTransActivity, @NonNull a aVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PermissionUtils.java */
    @RequiresApi(api = 23)
    /* loaded from: classes.dex */
    public static final class e extends UtilsTransActivity.TransActivityDelegate {
        private static final String o0 = "TYPE";
        private static final int p0 = 1;
        private static final int q0 = 2;
        private static final int r0 = 3;
        private static int s0 = -1;
        private static e t0 = new e();

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: PermissionUtils.java */
        /* loaded from: classes.dex */
        public static class a implements g1.b<Intent> {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ int f3607a;

            a(int i) {
                this.f3607a = i;
            }

            public void a(Intent intent) {
                intent.putExtra(e.o0, this.f3607a);
            }
        }

        /* compiled from: PermissionUtils.java */
        /* loaded from: classes.dex */
        class b implements c.a {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ UtilsTransActivity f3608a;

            b(UtilsTransActivity utilsTransActivity) {
                this.f3608a = utilsTransActivity;
            }

            @Override // com.blankj.utilcode.util.m0.c.a
            public void a(boolean z) {
                if (!z) {
                    this.f3608a.finish();
                } else {
                    e.this.a(this.f3608a);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: PermissionUtils.java */
        /* loaded from: classes.dex */
        public class c implements Runnable {
            final /* synthetic */ UtilsTransActivity o0;

            c(UtilsTransActivity utilsTransActivity) {
                this.o0 = utilsTransActivity;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.o0.requestPermissions((String[]) m0.m.i.toArray(new String[0]), 1);
            }
        }

        e() {
        }

        public static void b(int i) {
            UtilsTransActivity.a(new a(i), t0);
        }

        @Override // com.blankj.utilcode.util.UtilsTransActivity.TransActivityDelegate
        public boolean dispatchTouchEvent(@NonNull UtilsTransActivity utilsTransActivity, MotionEvent motionEvent) {
            if (utilsTransActivity != null) {
                utilsTransActivity.finish();
                return true;
            }
            throw new NullPointerException("Argument 'activity' of type UtilsTransActivity (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }

        @Override // com.blankj.utilcode.util.UtilsTransActivity.TransActivityDelegate
        public void onActivityResult(@NonNull UtilsTransActivity utilsTransActivity, int i, int i2, Intent intent) {
            if (utilsTransActivity != null) {
                utilsTransActivity.finish();
                return;
            }
            throw new NullPointerException("Argument 'activity' of type UtilsTransActivity (#0 out of 4, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }

        @Override // com.blankj.utilcode.util.UtilsTransActivity.TransActivityDelegate
        public void onCreated(@NonNull UtilsTransActivity utilsTransActivity, @Nullable Bundle bundle) {
            if (utilsTransActivity != null) {
                utilsTransActivity.getWindow().addFlags(262160);
                int intExtra = utilsTransActivity.getIntent().getIntExtra(o0, -1);
                if (intExtra == 1) {
                    if (m0.m == null) {
                        Log.e("PermissionUtils", "sInstance is null.");
                        utilsTransActivity.finish();
                    } else if (m0.m.i == null) {
                        Log.e("PermissionUtils", "mPermissionsRequest is null.");
                        utilsTransActivity.finish();
                    } else if (m0.m.i.size() <= 0) {
                        Log.e("PermissionUtils", "mPermissionsRequest's size is no more than 0.");
                        utilsTransActivity.finish();
                    } else {
                        if (m0.m.g != null) {
                            m0.m.g.a(utilsTransActivity);
                        }
                        if (m0.m.f3601b != null) {
                            m0.m.f3601b.a(utilsTransActivity, m0.m.i, new b(utilsTransActivity));
                            m0.m.f3601b = null;
                            return;
                        }
                        a(utilsTransActivity);
                    }
                } else if (intExtra == 2) {
                    s0 = 2;
                    m0.d(utilsTransActivity, 2);
                } else if (intExtra == 3) {
                    s0 = 3;
                    m0.c(utilsTransActivity, 3);
                } else {
                    utilsTransActivity.finish();
                    Log.e("PermissionUtils", "type is wrong.");
                }
            } else {
                throw new NullPointerException("Argument 'activity' of type UtilsTransActivity (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
            }
        }

        @Override // com.blankj.utilcode.util.UtilsTransActivity.TransActivityDelegate
        public void onDestroy(@NonNull UtilsTransActivity utilsTransActivity) {
            if (utilsTransActivity != null) {
                int i = s0;
                if (i != -1) {
                    a(i);
                    s0 = -1;
                }
                super.onDestroy(utilsTransActivity);
                return;
            }
            throw new NullPointerException("Argument 'activity' of type UtilsTransActivity (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }

        @Override // com.blankj.utilcode.util.UtilsTransActivity.TransActivityDelegate
        public void onRequestPermissionsResult(@NonNull UtilsTransActivity utilsTransActivity, int i, @NonNull String[] strArr, @NonNull int[] iArr) {
            if (utilsTransActivity == null) {
                throw new NullPointerException("Argument 'activity' of type UtilsTransActivity (#0 out of 4, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
            } else if (strArr == null) {
                throw new NullPointerException("Argument 'permissions' of type String[] (#2 out of 4, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
            } else if (iArr != null) {
                utilsTransActivity.finish();
                if (m0.m != null && m0.m.i != null) {
                    m0.m.b(utilsTransActivity);
                }
            } else {
                throw new NullPointerException("Argument 'grantResults' of type int[] (#3 out of 4, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a(UtilsTransActivity utilsTransActivity) {
            if (!m0.m.b(utilsTransActivity, new c(utilsTransActivity))) {
                utilsTransActivity.requestPermissions((String[]) m0.m.i.toArray(new String[0]), 1);
            }
        }

        private void a(int i) {
            if (i == 2) {
                if (m0.n != null) {
                    if (m0.g()) {
                        m0.n.a();
                    } else {
                        m0.n.b();
                    }
                    f unused = m0.n = null;
                }
            } else if (i == 3 && m0.o != null) {
                if (m0.f()) {
                    m0.o.a();
                } else {
                    m0.o.b();
                }
                f unused2 = m0.o = null;
            }
        }
    }

    /* compiled from: PermissionUtils.java */
    /* loaded from: classes.dex */
    public interface f {
        void a();

        void b();
    }

    /* compiled from: PermissionUtils.java */
    /* loaded from: classes.dex */
    public interface g {
        void a(boolean z, @NonNull List<String> list, @NonNull List<String> list2, @NonNull List<String> list3);
    }

    /* compiled from: PermissionUtils.java */
    /* loaded from: classes.dex */
    public interface h {
        void a(@NonNull Activity activity);
    }

    private m0(String... strArr) {
        this.f3600a = strArr;
        m = this;
    }

    public static List<String> e() {
        return a(g1.a().getPackageName());
    }

    @RequiresApi(api = 23)
    public static boolean f() {
        return Settings.canDrawOverlays(g1.a());
    }

    @RequiresApi(api = 23)
    public static boolean g() {
        return Settings.System.canWrite(g1.a());
    }

    public static void h() {
        Intent b2 = i1.b(g1.a().getPackageName(), true);
        if (i1.a(b2)) {
            g1.a().startActivity(b2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i() {
        g gVar = this.f3603d;
        if (gVar != null) {
            gVar.a(this.k.isEmpty(), this.j, this.l, this.k);
            this.f3603d = null;
        }
        if (this.e != null) {
            if (this.k.isEmpty()) {
                this.e.a();
            } else {
                this.e.b();
            }
            this.e = null;
        }
        if (this.f != null) {
            if (this.i.size() == 0 || this.j.size() > 0) {
                this.f.onGranted(this.j);
            }
            if (!this.k.isEmpty()) {
                this.f.onDenied(this.l, this.k);
            }
            this.f = null;
        }
        this.f3602c = null;
        this.g = null;
    }

    @RequiresApi(api = 23)
    private void j() {
        e.b(1);
    }

    @RequiresApi(api = 23)
    public static void e(f fVar) {
        if (!g()) {
            n = fVar;
            e.b(2);
        } else if (fVar != null) {
            fVar.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @TargetApi(23)
    public static void d(Activity activity, int i) {
        Intent intent = new Intent("android.settings.action.MANAGE_WRITE_SETTINGS");
        intent.setData(Uri.parse("package:" + g1.a().getPackageName()));
        if (!i1.a(intent)) {
            h();
        } else {
            activity.startActivityForResult(intent, i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @TargetApi(23)
    public static void c(Activity activity, int i) {
        Intent intent = new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION");
        intent.setData(Uri.parse("package:" + g1.a().getPackageName()));
        if (!i1.a(intent)) {
            h();
        } else {
            activity.startActivityForResult(intent, i);
        }
    }

    public static boolean b(String... strArr) {
        Pair<List<String>, List<String>> a2 = a(strArr);
        if (!((List) a2.second).isEmpty()) {
            return false;
        }
        for (String str : (List) a2.first) {
            if (!b(str)) {
                return false;
            }
        }
        return true;
    }

    public static List<String> a(String str) {
        try {
            String[] strArr = g1.a().getPackageManager().getPackageInfo(str, 4096).requestedPermissions;
            if (strArr == null) {
                return Collections.emptyList();
            }
            return Arrays.asList(strArr);
        } catch (PackageManager.NameNotFoundException e2) {
            e2.printStackTrace();
            return Collections.emptyList();
        }
    }

    @RequiresApi(api = 23)
    public static void d(f fVar) {
        if (!f()) {
            o = fVar;
            e.b(3);
        } else if (fVar != null) {
            fVar.a();
        }
    }

    public static m0 c(String... strArr) {
        return new m0(strArr);
    }

    private static boolean b(String str) {
        return Build.VERSION.SDK_INT < 23 || androidx.core.content.c.a(g1.a(), str) == 0;
    }

    public static m0 d(String... strArr) {
        return c(strArr);
    }

    private static Pair<List<String>, List<String>> a(String... strArr) {
        String[] a2;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        List<String> e2 = e();
        for (String str : strArr) {
            boolean z = false;
            for (String str2 : PermissionConstants.a(str)) {
                if (e2.contains(str2)) {
                    arrayList.add(str2);
                    z = true;
                }
            }
            if (!z) {
                arrayList2.add(str);
                Log.e("PermissionUtils", "U should add the permission of " + str + " in manifest.");
            }
        }
        return Pair.create(arrayList, arrayList2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @RequiresApi(api = 23)
    public boolean b(UtilsTransActivity utilsTransActivity, Runnable runnable) {
        boolean z = false;
        if (this.f3602c != null) {
            Iterator<String> it = this.i.iterator();
            while (true) {
                if (it.hasNext()) {
                    if (utilsTransActivity.shouldShowRequestPermissionRationale(it.next())) {
                        a(utilsTransActivity, runnable);
                        z = true;
                        break;
                    }
                } else {
                    break;
                }
            }
            this.f3602c = null;
        }
        return z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(Activity activity) {
        a(activity);
        i();
    }

    public m0 a(c cVar) {
        this.f3601b = cVar;
        return this;
    }

    public m0 a(d dVar) {
        this.f3602c = dVar;
        return this;
    }

    public m0 a(g gVar) {
        this.f3603d = gVar;
        return this;
    }

    public m0 a(f fVar) {
        this.e = fVar;
        return this;
    }

    public m0 a(b bVar) {
        this.f = bVar;
        return this;
    }

    public m0 a(h hVar) {
        this.g = hVar;
        return this;
    }

    public void a() {
        String[] strArr = this.f3600a;
        if (strArr == null || strArr.length <= 0) {
            Log.w("PermissionUtils", "No permissions to request.");
            return;
        }
        this.h = new LinkedHashSet();
        this.i = new ArrayList();
        this.j = new ArrayList();
        this.k = new ArrayList();
        this.l = new ArrayList();
        Pair<List<String>, List<String>> a2 = a(this.f3600a);
        this.h.addAll((Collection) a2.first);
        this.k.addAll((Collection) a2.second);
        if (Build.VERSION.SDK_INT < 23) {
            this.j.addAll(this.h);
            i();
            return;
        }
        for (String str : this.h) {
            if (b(str)) {
                this.j.add(str);
            } else {
                this.i.add(str);
            }
        }
        if (this.i.isEmpty()) {
            i();
        } else {
            j();
        }
    }

    private void a(UtilsTransActivity utilsTransActivity, Runnable runnable) {
        a(utilsTransActivity);
        this.f3602c.rationale(utilsTransActivity, new a(runnable, utilsTransActivity));
    }

    private void a(Activity activity) {
        for (String str : this.i) {
            if (b(str)) {
                this.j.add(str);
            } else {
                this.k.add(str);
                if (!activity.shouldShowRequestPermissionRationale(str)) {
                    this.l.add(str);
                }
            }
        }
    }
}
