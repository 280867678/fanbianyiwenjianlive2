package com.lxj.xpermission;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.AppOpsManager;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Process;
import android.provider.Settings;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.annotation.RequiresApi;
import android.support.v4.content.ContextCompat;
import android.util.Log;
import android.view.MotionEvent;
import com.alibaba.fastjson.asm.Label;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* loaded from: classes.dex */
public final class XPermission {
    public static List<String> k;
    public static XPermission l;
    public static d m;
    public static d n;

    /* renamed from: a  reason: collision with root package name */
    public Context f2836a;

    /* renamed from: b  reason: collision with root package name */
    public c f2837b;

    /* renamed from: c  reason: collision with root package name */
    public d f2838c;

    /* renamed from: d  reason: collision with root package name */
    public b f2839d;

    /* renamed from: e  reason: collision with root package name */
    public e f2840e;

    /* renamed from: f  reason: collision with root package name */
    public Set<String> f2841f = new LinkedHashSet();

    /* renamed from: g  reason: collision with root package name */
    public List<String> f2842g;

    /* renamed from: h  reason: collision with root package name */
    public List<String> f2843h;

    /* renamed from: i  reason: collision with root package name */
    public List<String> f2844i;
    public List<String> j;

    @RequiresApi(api = 23)
    /* loaded from: classes.dex */
    public static class PermissionActivity extends Activity {
        public static void a(Context context, int i2) {
            Intent intent = new Intent(context, PermissionActivity.class);
            intent.addFlags(Label.FORWARD_REFERENCE_TYPE_SHORT);
            intent.putExtra("TYPE", i2);
            context.startActivity(intent);
        }

        @Override // android.app.Activity, android.view.Window.Callback
        public boolean dispatchTouchEvent(MotionEvent motionEvent) {
            finish();
            return true;
        }

        @Override // android.app.Activity
        public void onActivityResult(int i2, int i3, Intent intent) {
            if (i2 == 2) {
                if (XPermission.m != null) {
                    if (XPermission.l.c()) {
                        XPermission.m.a();
                    } else {
                        XPermission.m.b();
                    }
                    d unused = XPermission.m = null;
                } else {
                    return;
                }
            } else if (i2 == 3) {
                if (XPermission.n != null) {
                    if (XPermission.l.b()) {
                        XPermission.n.a();
                    } else {
                        XPermission.n.b();
                    }
                    d unused2 = XPermission.n = null;
                } else {
                    return;
                }
            }
            finish();
        }

        @Override // android.app.Activity
        public void onCreate(@Nullable Bundle bundle) {
            getWindow().addFlags(262672);
            getWindow().getAttributes().alpha = 0.0f;
            int intExtra = getIntent().getIntExtra("TYPE", 1);
            if (intExtra == 1) {
                if (XPermission.l == null) {
                    super.onCreate(bundle);
                    Log.e("XPermission", "request permissions failed");
                    finish();
                    return;
                }
                if (XPermission.l.f2840e != null) {
                    XPermission.l.f2840e.a(this);
                }
                super.onCreate(bundle);
                if (XPermission.l.c(this)) {
                    finish();
                } else if (XPermission.l.f2842g != null) {
                    int size = XPermission.l.f2842g.size();
                    if (size <= 0) {
                        finish();
                    } else {
                        requestPermissions((String[]) XPermission.l.f2842g.toArray(new String[size]), 1);
                    }
                }
            } else if (intExtra == 2) {
                super.onCreate(bundle);
                XPermission.l.b(this, 2);
            } else if (intExtra == 3) {
                super.onCreate(bundle);
                XPermission.l.a(this, 3);
            }
        }

        @Override // android.app.Activity
        public void onRequestPermissionsResult(int i2, @NonNull String[] strArr, @NonNull int[] iArr) {
            XPermission.l.b(this);
            finish();
        }
    }

    /* loaded from: classes.dex */
    public class a implements c.a {
        public a(XPermission xPermission) {
        }
    }

    /* loaded from: classes.dex */
    public interface b {
        void a(List<String> list);

        void a(List<String> list, List<String> list2);
    }

    /* loaded from: classes.dex */
    public interface c {

        /* loaded from: classes.dex */
        public interface a {
        }

        void a(a aVar);
    }

    /* loaded from: classes.dex */
    public interface d {
        void a();

        void b();
    }

    /* loaded from: classes.dex */
    public interface e {
        void a(Activity activity);
    }

    public XPermission(Context context, String... strArr) {
        String[] a2;
        l = this;
        this.f2836a = context;
        k = a();
        if (strArr != null) {
            for (String str : strArr) {
                for (String str2 : e.q.b.a.a(str)) {
                    if (k.contains(str2)) {
                        this.f2841f.add(str2);
                    }
                }
            }
        }
    }

    public void d() {
        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.setData(Uri.parse("package:" + this.f2836a.getPackageName()));
        if (a(intent)) {
            this.f2836a.startActivity(intent.addFlags(Label.FORWARD_REFERENCE_TYPE_SHORT));
        }
    }

    public void e() {
        this.f2843h = new ArrayList();
        this.f2842g = new ArrayList();
        if (Build.VERSION.SDK_INT < 23) {
            this.f2843h.addAll(this.f2841f);
            f();
            return;
        }
        for (String str : this.f2841f) {
            if (b(str)) {
                this.f2843h.add(str);
            } else {
                this.f2842g.add(str);
            }
        }
        if (this.f2842g.isEmpty()) {
            f();
        } else {
            g();
        }
    }

    public final void f() {
        if (this.f2838c != null) {
            if (this.f2842g.size() == 0 || this.f2841f.size() == this.f2843h.size()) {
                this.f2838c.a();
            } else if (!this.f2844i.isEmpty()) {
                this.f2838c.b();
            }
            this.f2838c = null;
        }
        if (this.f2839d != null) {
            if (this.f2842g.size() == 0 || this.f2841f.size() == this.f2843h.size()) {
                this.f2839d.a(this.f2843h);
            } else if (!this.f2844i.isEmpty()) {
                this.f2839d.a(this.j, this.f2844i);
            }
            this.f2839d = null;
        }
        this.f2837b = null;
        this.f2840e = null;
    }

    @RequiresApi(api = 23)
    public final void g() {
        this.f2844i = new ArrayList();
        this.j = new ArrayList();
        PermissionActivity.a(this.f2836a, 1);
    }

    @RequiresApi(api = 23)
    public boolean c() {
        return Settings.System.canWrite(this.f2836a);
    }

    @RequiresApi(api = 23)
    public final boolean c(Activity activity) {
        boolean z = false;
        if (this.f2837b != null) {
            Iterator<String> it = this.f2842g.iterator();
            while (true) {
                if (it.hasNext()) {
                    if (activity.shouldShowRequestPermissionRationale(it.next())) {
                        a(activity);
                        this.f2837b.a(new a(this));
                        z = true;
                        break;
                    }
                } else {
                    break;
                }
            }
            this.f2837b = null;
        }
        return z;
    }

    public List<String> a() {
        return a(this.f2836a.getPackageName());
    }

    public List<String> a(String str) {
        try {
            String[] strArr = this.f2836a.getPackageManager().getPackageInfo(str, 4096).requestedPermissions;
            if (strArr == null) {
                return Collections.emptyList();
            }
            return Arrays.asList(strArr);
        } catch (PackageManager.NameNotFoundException e2) {
            e2.printStackTrace();
            return Collections.emptyList();
        }
    }

    public final boolean b(String str) {
        return Build.VERSION.SDK_INT < 23 || ContextCompat.checkSelfPermission(this.f2836a, str) == 0;
    }

    @TargetApi(23)
    public final void b(Activity activity, int i2) {
        Intent intent = new Intent("android.settings.action.MANAGE_WRITE_SETTINGS");
        intent.setData(Uri.parse("package:" + this.f2836a.getPackageName()));
        if (!a(intent)) {
            d();
        } else {
            activity.startActivityForResult(intent, i2);
        }
    }

    @TargetApi(23)
    public final void a(Activity activity, int i2) {
        Intent intent = new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION");
        intent.setData(Uri.parse("package:" + this.f2836a.getPackageName()));
        if (!a(intent)) {
            d();
        } else {
            activity.startActivityForResult(intent, i2);
        }
    }

    @RequiresApi(api = 23)
    public boolean b() {
        if (Build.VERSION.SDK_INT < 26) {
            return Settings.canDrawOverlays(this.f2836a);
        }
        AppOpsManager appOpsManager = (AppOpsManager) this.f2836a.getSystemService("appops");
        if (appOpsManager == null) {
            return false;
        }
        int checkOpNoThrow = appOpsManager.checkOpNoThrow("android:system_alert_window", Process.myUid(), this.f2836a.getPackageName());
        return checkOpNoThrow == 0 || checkOpNoThrow == 1;
    }

    public static XPermission a(Context context, String... strArr) {
        XPermission xPermission = l;
        return xPermission == null ? new XPermission(context, strArr) : xPermission;
    }

    public final boolean a(Intent intent) {
        return this.f2836a.getPackageManager().queryIntentActivities(intent, 65536).size() > 0;
    }

    public final void b(Activity activity) {
        a(activity);
        f();
    }

    public XPermission a(d dVar) {
        this.f2838c = dVar;
        return this;
    }

    public final void a(Activity activity) {
        for (String str : this.f2842g) {
            if (b(str)) {
                this.f2843h.add(str);
            } else {
                this.f2844i.add(str);
                if (!activity.shouldShowRequestPermissionRationale(str)) {
                    this.j.add(str);
                }
            }
        }
    }
}
