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
import android.support.p001v4.content.ContextCompat;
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
import p067e.p273q.p275b.PermissionConstants;

/* loaded from: classes.dex */
public final class XPermission {

    /* renamed from: k */
    public static List<String> f4038k;

    /* renamed from: l */
    public static XPermission f4039l;

    /* renamed from: m */
    public static AbstractC1730d f4040m;

    /* renamed from: n */
    public static AbstractC1730d f4041n;

    /* renamed from: a */
    public Context f4042a;

    /* renamed from: b */
    public AbstractC1728c f4043b;

    /* renamed from: c */
    public AbstractC1730d f4044c;

    /* renamed from: d */
    public AbstractC1727b f4045d;

    /* renamed from: e */
    public AbstractC1731e f4046e;

    /* renamed from: f */
    public Set<String> f4047f = new LinkedHashSet();

    /* renamed from: g */
    public List<String> f4048g;

    /* renamed from: h */
    public List<String> f4049h;

    /* renamed from: i */
    public List<String> f4050i;

    /* renamed from: j */
    public List<String> f4051j;

    @RequiresApi(api = 23)
    /* loaded from: classes.dex */
    public static class PermissionActivity extends Activity {
        /* renamed from: a */
        public static void m18636a(Context context, int i) {
            Intent intent = new Intent(context, PermissionActivity.class);
            intent.addFlags(Label.FORWARD_REFERENCE_TYPE_SHORT);
            intent.putExtra("TYPE", i);
            context.startActivity(intent);
        }

        @Override // android.app.Activity, android.view.Window.Callback
        public boolean dispatchTouchEvent(MotionEvent motionEvent) {
            finish();
            return true;
        }

        @Override // android.app.Activity
        public void onActivityResult(int i, int i2, Intent intent) {
            if (i == 2) {
                if (XPermission.f4040m != null) {
                    if (XPermission.f4039l.m18646c()) {
                        XPermission.f4040m.mo18603a();
                    } else {
                        XPermission.f4040m.mo18602b();
                    }
                    AbstractC1730d unused = XPermission.f4040m = null;
                } else {
                    return;
                }
            } else if (i == 3) {
                if (XPermission.f4041n != null) {
                    if (XPermission.f4039l.m18654b()) {
                        XPermission.f4041n.mo18603a();
                    } else {
                        XPermission.f4041n.mo18602b();
                    }
                    AbstractC1730d unused2 = XPermission.f4041n = null;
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
                if (XPermission.f4039l == null) {
                    super.onCreate(bundle);
                    Log.e("XPermission", "request permissions failed");
                    finish();
                    return;
                }
                if (XPermission.f4039l.f4046e != null) {
                    XPermission.f4039l.f4046e.m18632a(this);
                }
                super.onCreate(bundle);
                if (XPermission.f4039l.m18645c(this)) {
                    finish();
                } else if (XPermission.f4039l.f4048g != null) {
                    int size = XPermission.f4039l.f4048g.size();
                    if (size <= 0) {
                        finish();
                    } else {
                        requestPermissions((String[]) XPermission.f4039l.f4048g.toArray(new String[size]), 1);
                    }
                }
            } else if (intExtra == 2) {
                super.onCreate(bundle);
                XPermission.f4039l.m18652b(this, 2);
            } else if (intExtra == 3) {
                super.onCreate(bundle);
                XPermission.f4039l.m18662a(this, 3);
            }
        }

        @Override // android.app.Activity
        public void onRequestPermissionsResult(int i, @NonNull String[] strArr, @NonNull int[] iArr) {
            XPermission.f4039l.m18653b(this);
            finish();
        }
    }

    /* renamed from: com.lxj.xpermission.XPermission$a */
    /* loaded from: classes.dex */
    public class C1726a implements AbstractC1728c.AbstractC1729a {
        public C1726a(XPermission xPermission) {
        }
    }

    /* renamed from: com.lxj.xpermission.XPermission$b */
    /* loaded from: classes.dex */
    public interface AbstractC1727b {
        /* renamed from: a */
        void m18635a(List<String> list);

        /* renamed from: a */
        void m18634a(List<String> list, List<String> list2);
    }

    /* renamed from: com.lxj.xpermission.XPermission$c */
    /* loaded from: classes.dex */
    public interface AbstractC1728c {

        /* renamed from: com.lxj.xpermission.XPermission$c$a */
        /* loaded from: classes.dex */
        public interface AbstractC1729a {
        }

        /* renamed from: a */
        void m18633a(AbstractC1729a aVar);
    }

    /* renamed from: com.lxj.xpermission.XPermission$d */
    /* loaded from: classes.dex */
    public interface AbstractC1730d {
        /* renamed from: a */
        void mo18603a();

        /* renamed from: b */
        void mo18602b();
    }

    /* renamed from: com.lxj.xpermission.XPermission$e */
    /* loaded from: classes.dex */
    public interface AbstractC1731e {
        /* renamed from: a */
        void m18632a(Activity activity);
    }

    public XPermission(Context context, String... strArr) {
        String[] a;
        f4039l = this;
        this.f4042a = context;
        f4038k = m18664a();
        if (strArr != null) {
            for (String str : strArr) {
                for (String str2 : PermissionConstants.m4899a(str)) {
                    if (f4038k.contains(str2)) {
                        this.f4047f.add(str2);
                    }
                }
            }
        }
    }

    /* renamed from: d */
    public void m18643d() {
        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.setData(Uri.parse("package:" + this.f4042a.getPackageName()));
        if (m18660a(intent)) {
            this.f4042a.startActivity(intent.addFlags(Label.FORWARD_REFERENCE_TYPE_SHORT));
        }
    }

    /* renamed from: e */
    public void m18642e() {
        this.f4049h = new ArrayList();
        this.f4048g = new ArrayList();
        if (Build.VERSION.SDK_INT < 23) {
            this.f4049h.addAll(this.f4047f);
            m18641f();
            return;
        }
        for (String str : this.f4047f) {
            if (m18647b(str)) {
                this.f4049h.add(str);
            } else {
                this.f4048g.add(str);
            }
        }
        if (this.f4048g.isEmpty()) {
            m18641f();
        } else {
            m18640g();
        }
    }

    /* renamed from: f */
    public final void m18641f() {
        if (this.f4044c != null) {
            if (this.f4048g.size() == 0 || this.f4047f.size() == this.f4049h.size()) {
                this.f4044c.mo18603a();
            } else if (!this.f4050i.isEmpty()) {
                this.f4044c.mo18602b();
            }
            this.f4044c = null;
        }
        if (this.f4045d != null) {
            if (this.f4048g.size() == 0 || this.f4047f.size() == this.f4049h.size()) {
                this.f4045d.m18635a(this.f4049h);
            } else if (!this.f4050i.isEmpty()) {
                this.f4045d.m18634a(this.f4051j, this.f4050i);
            }
            this.f4045d = null;
        }
        this.f4043b = null;
        this.f4046e = null;
    }

    @RequiresApi(api = 23)
    /* renamed from: g */
    public final void m18640g() {
        this.f4050i = new ArrayList();
        this.f4051j = new ArrayList();
        PermissionActivity.m18636a(this.f4042a, 1);
    }

    @RequiresApi(api = 23)
    /* renamed from: c */
    public boolean m18646c() {
        return Settings.System.canWrite(this.f4042a);
    }

    @RequiresApi(api = 23)
    /* renamed from: c */
    public final boolean m18645c(Activity activity) {
        boolean z = false;
        if (this.f4043b != null) {
            Iterator<String> it = this.f4048g.iterator();
            while (true) {
                if (it.hasNext()) {
                    if (activity.shouldShowRequestPermissionRationale(it.next())) {
                        m18663a(activity);
                        this.f4043b.m18633a(new C1726a(this));
                        z = true;
                        break;
                    }
                } else {
                    break;
                }
            }
            this.f4043b = null;
        }
        return z;
    }

    /* renamed from: a */
    public List<String> m18664a() {
        return m18655a(this.f4042a.getPackageName());
    }

    /* renamed from: a */
    public List<String> m18655a(String str) {
        try {
            String[] strArr = this.f4042a.getPackageManager().getPackageInfo(str, 4096).requestedPermissions;
            if (strArr == null) {
                return Collections.emptyList();
            }
            return Arrays.asList(strArr);
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            return Collections.emptyList();
        }
    }

    /* renamed from: b */
    public final boolean m18647b(String str) {
        return Build.VERSION.SDK_INT < 23 || ContextCompat.checkSelfPermission(this.f4042a, str) == 0;
    }

    @TargetApi(23)
    /* renamed from: b */
    public final void m18652b(Activity activity, int i) {
        Intent intent = new Intent("android.settings.action.MANAGE_WRITE_SETTINGS");
        intent.setData(Uri.parse("package:" + this.f4042a.getPackageName()));
        if (!m18660a(intent)) {
            m18643d();
        } else {
            activity.startActivityForResult(intent, i);
        }
    }

    @TargetApi(23)
    /* renamed from: a */
    public final void m18662a(Activity activity, int i) {
        Intent intent = new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION");
        intent.setData(Uri.parse("package:" + this.f4042a.getPackageName()));
        if (!m18660a(intent)) {
            m18643d();
        } else {
            activity.startActivityForResult(intent, i);
        }
    }

    @RequiresApi(api = 23)
    /* renamed from: b */
    public boolean m18654b() {
        if (Build.VERSION.SDK_INT < 26) {
            return Settings.canDrawOverlays(this.f4042a);
        }
        AppOpsManager appOpsManager = (AppOpsManager) this.f4042a.getSystemService("appops");
        if (appOpsManager == null) {
            return false;
        }
        int checkOpNoThrow = appOpsManager.checkOpNoThrow("android:system_alert_window", Process.myUid(), this.f4042a.getPackageName());
        return checkOpNoThrow == 0 || checkOpNoThrow == 1;
    }

    /* renamed from: a */
    public static XPermission m18661a(Context context, String... strArr) {
        XPermission xPermission = f4039l;
        return xPermission == null ? new XPermission(context, strArr) : xPermission;
    }

    /* renamed from: a */
    public final boolean m18660a(Intent intent) {
        return this.f4042a.getPackageManager().queryIntentActivities(intent, 65536).size() > 0;
    }

    /* renamed from: b */
    public final void m18653b(Activity activity) {
        m18663a(activity);
        m18641f();
    }

    /* renamed from: a */
    public XPermission m18659a(AbstractC1730d dVar) {
        this.f4044c = dVar;
        return this;
    }

    /* renamed from: a */
    public final void m18663a(Activity activity) {
        for (String str : this.f4048g) {
            if (m18647b(str)) {
                this.f4049h.add(str);
            } else {
                this.f4050i.add(str);
                if (!activity.shouldShowRequestPermissionRationale(str)) {
                    this.f4051j.add(str);
                }
            }
        }
    }
}
