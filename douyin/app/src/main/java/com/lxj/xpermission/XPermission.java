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
import android.util.Log;
import android.view.MotionEvent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* loaded from: classes2.dex */
public final class XPermission {
    private static List<String> k;
    private static XPermission l;
    private static d m;
    private static d n;

    /* renamed from: a  reason: collision with root package name */
    private Context f8041a;

    /* renamed from: b  reason: collision with root package name */
    private c f8042b;

    /* renamed from: c  reason: collision with root package name */
    private d f8043c;

    /* renamed from: d  reason: collision with root package name */
    private b f8044d;
    private e e;
    private Set<String> f;
    private List<String> g;
    private List<String> h;
    private List<String> i;
    private List<String> j;

    @RequiresApi(api = 23)
    /* loaded from: classes2.dex */
    public static class PermissionActivity extends Activity {
        private static final String o0 = "TYPE";
        public static final int p0 = 1;
        public static final int q0 = 2;
        public static final int r0 = 3;

        public static void a(Context context, int i) {
            Intent intent = new Intent(context, PermissionActivity.class);
            intent.addFlags(268435456);
            intent.putExtra(o0, i);
            context.startActivity(intent);
        }

        @Override // android.app.Activity, android.view.Window.Callback
        public boolean dispatchTouchEvent(MotionEvent motionEvent) {
            finish();
            return true;
        }

        @Override // android.app.Activity
        protected void onActivityResult(int i, int i2, Intent intent) {
            if (i == 2) {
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
            } else if (i == 3) {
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
        protected void onCreate(@Nullable Bundle bundle) {
            getWindow().addFlags(262672);
            getWindow().getAttributes().alpha = 0.0f;
            int intExtra = getIntent().getIntExtra(o0, 1);
            if (intExtra == 1) {
                if (XPermission.l == null) {
                    super.onCreate(bundle);
                    Log.e("XPermission", "request permissions failed");
                    finish();
                    return;
                }
                if (XPermission.l.e != null) {
                    XPermission.l.e.a(this);
                }
                super.onCreate(bundle);
                if (XPermission.l.c(this)) {
                    finish();
                } else if (XPermission.l.g != null) {
                    int size = XPermission.l.g.size();
                    if (size <= 0) {
                        finish();
                    } else {
                        requestPermissions((String[]) XPermission.l.g.toArray(new String[size]), 1);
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
        public void onRequestPermissionsResult(int i, @NonNull String[] strArr, @NonNull int[] iArr) {
            XPermission.l.b(this);
            finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class a implements c.a {
        a() {
        }

        @Override // com.lxj.xpermission.XPermission.c.a
        public void a(boolean z) {
            if (z) {
                XPermission.this.j();
            } else {
                XPermission.this.i();
            }
        }
    }

    /* loaded from: classes2.dex */
    public interface b {
        void onDenied(List<String> list, List<String> list2);

        void onGranted(List<String> list);
    }

    /* loaded from: classes2.dex */
    public interface c {

        /* loaded from: classes2.dex */
        public interface a {
            void a(boolean z);
        }

        void a(a aVar);
    }

    /* loaded from: classes2.dex */
    public interface d {
        void a();

        void b();
    }

    /* loaded from: classes2.dex */
    public interface e {
        void a(Activity activity);
    }

    private XPermission(Context context, String... strArr) {
        l = this;
        this.f8041a = context;
        b(strArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i() {
        if (this.f8043c != null) {
            if (this.g.size() == 0 || this.f.size() == this.h.size()) {
                this.f8043c.a();
            } else if (!this.i.isEmpty()) {
                this.f8043c.b();
            }
            this.f8043c = null;
        }
        if (this.f8044d != null) {
            if (this.g.size() == 0 || this.f.size() == this.h.size()) {
                this.f8044d.onGranted(this.h);
            } else if (!this.i.isEmpty()) {
                this.f8044d.onDenied(this.j, this.i);
            }
            this.f8044d = null;
        }
        this.f8042b = null;
        this.e = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @RequiresApi(api = 23)
    public void j() {
        this.i = new ArrayList();
        this.j = new ArrayList();
        PermissionActivity.a(this.f8041a, 1);
    }

    @RequiresApi(api = 23)
    public boolean c() {
        return Settings.System.canWrite(this.f8041a);
    }

    public void e() {
        this.h = new ArrayList();
        this.g = new ArrayList();
        if (Build.VERSION.SDK_INT < 23) {
            this.h.addAll(this.f);
            i();
            return;
        }
        for (String str : this.f) {
            if (b(str)) {
                this.h.add(str);
            } else {
                this.g.add(str);
            }
        }
        if (this.g.isEmpty()) {
            i();
        } else {
            j();
        }
    }

    @RequiresApi(api = 23)
    public void c(d dVar) {
        if (!c()) {
            m = dVar;
            PermissionActivity.a(this.f8041a, 2);
        } else if (dVar != null) {
            dVar.a();
        }
    }

    public void d() {
        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.setData(Uri.parse("package:" + this.f8041a.getPackageName()));
        if (a(intent)) {
            this.f8041a.startActivity(intent.addFlags(268435456));
        }
    }

    private boolean b(String str) {
        return Build.VERSION.SDK_INT < 23 || androidx.core.content.c.a(this.f8041a, str) == 0;
    }

    public List<String> a() {
        return a(this.f8041a.getPackageName());
    }

    public List<String> a(String str) {
        try {
            String[] strArr = this.f8041a.getPackageManager().getPackageInfo(str, 4096).requestedPermissions;
            if (strArr == null) {
                return Collections.emptyList();
            }
            return Arrays.asList(strArr);
        } catch (PackageManager.NameNotFoundException e2) {
            e2.printStackTrace();
            return Collections.emptyList();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @TargetApi(23)
    public void b(Activity activity, int i) {
        Intent intent = new Intent("android.settings.action.MANAGE_WRITE_SETTINGS");
        intent.setData(Uri.parse("package:" + this.f8041a.getPackageName()));
        if (!a(intent)) {
            d();
        } else {
            activity.startActivityForResult(intent, i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @RequiresApi(api = 23)
    public boolean c(Activity activity) {
        boolean z = false;
        if (this.f8042b != null) {
            Iterator<String> it = this.g.iterator();
            while (true) {
                if (it.hasNext()) {
                    if (activity.shouldShowRequestPermissionRationale(it.next())) {
                        a(activity);
                        this.f8042b.a(new a());
                        z = true;
                        break;
                    }
                } else {
                    break;
                }
            }
            this.f8042b = null;
        }
        return z;
    }

    public boolean a(String... strArr) {
        for (String str : strArr) {
            if (!b(str)) {
                return false;
            }
        }
        return true;
    }

    @RequiresApi(api = 23)
    public boolean b() {
        if (Build.VERSION.SDK_INT < 26) {
            return Settings.canDrawOverlays(this.f8041a);
        }
        AppOpsManager appOpsManager = (AppOpsManager) this.f8041a.getSystemService("appops");
        if (appOpsManager == null) {
            return false;
        }
        int checkOpNoThrow = appOpsManager.checkOpNoThrow("android:system_alert_window", Process.myUid(), this.f8041a.getPackageName());
        return checkOpNoThrow == 0 || checkOpNoThrow == 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @TargetApi(23)
    public void a(Activity activity, int i) {
        Intent intent = new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION");
        intent.setData(Uri.parse("package:" + this.f8041a.getPackageName()));
        if (!a(intent)) {
            d();
        } else {
            activity.startActivityForResult(intent, i);
        }
    }

    @RequiresApi(api = 23)
    public void b(d dVar) {
        if (!b()) {
            n = dVar;
            PermissionActivity.a(this.f8041a, 3);
        } else if (dVar != null) {
            dVar.a();
        }
    }

    public static XPermission a(Context context, String... strArr) {
        XPermission xPermission = l;
        if (xPermission == null) {
            return new XPermission(context, strArr);
        }
        xPermission.b(strArr);
        return l;
    }

    public static XPermission a(Context context) {
        return a(context, (String[]) null);
    }

    private void b(String... strArr) {
        String[] a2;
        this.f = new LinkedHashSet();
        k = a();
        if (strArr != null) {
            for (String str : strArr) {
                for (String str2 : PermissionConstants.a(str)) {
                    if (k.contains(str2)) {
                        this.f.add(str2);
                    }
                }
            }
        }
    }

    private boolean a(Intent intent) {
        return this.f8041a.getPackageManager().queryIntentActivities(intent, 65536).size() > 0;
    }

    public XPermission a(c cVar) {
        this.f8042b = cVar;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(Activity activity) {
        a(activity);
        i();
    }

    public XPermission a(d dVar) {
        this.f8043c = dVar;
        return this;
    }

    public XPermission a(b bVar) {
        this.f8044d = bVar;
        return this;
    }

    public XPermission a(e eVar) {
        this.e = eVar;
        return this;
    }

    private void a(Activity activity) {
        for (String str : this.g) {
            if (b(str)) {
                this.h.add(str);
            } else {
                this.i.add(str);
                if (!activity.shouldShowRequestPermissionRationale(str)) {
                    this.j.add(str);
                }
            }
        }
    }
}
