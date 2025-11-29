package com.blankj.utilcode.util;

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
import androidx.core.content.ContextCompat;
import com.blankj.utilcode.constant.PermissionConstants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* loaded from: classes.dex */
public final class PermissionUtils {

    /* renamed from: a */
    private static final List<String> f10814a = m27573a();

    /* renamed from: b */
    private static PermissionUtils f10815b;

    /* renamed from: l */
    private static AbstractC1659c f10816l;

    /* renamed from: m */
    private static AbstractC1659c f10817m;

    /* renamed from: c */
    private AbstractC1657b f10818c;

    /* renamed from: d */
    private AbstractC1659c f10819d;

    /* renamed from: e */
    private AbstractC1656a f10820e;

    /* renamed from: f */
    private AbstractC1660d f10821f;

    /* renamed from: g */
    private Set<String> f10822g = new LinkedHashSet();

    /* renamed from: h */
    private List<String> f10823h;

    /* renamed from: i */
    private List<String> f10824i;

    /* renamed from: j */
    private List<String> f10825j;

    /* renamed from: k */
    private List<String> f10826k;

    /* renamed from: com.blankj.utilcode.util.PermissionUtils$a */
    /* loaded from: classes.dex */
    public interface AbstractC1656a {
        void onDenied(List<String> list, List<String> list2);

        void onGranted(List<String> list);
    }

    /* renamed from: com.blankj.utilcode.util.PermissionUtils$b */
    /* loaded from: classes.dex */
    public interface AbstractC1657b {

        /* renamed from: com.blankj.utilcode.util.PermissionUtils$b$a */
        /* loaded from: classes.dex */
        public interface AbstractC1658a {
            /* renamed from: a */
            void mo27536a(boolean z);
        }

        void rationale(AbstractC1658a aVar);
    }

    /* renamed from: com.blankj.utilcode.util.PermissionUtils$c */
    /* loaded from: classes.dex */
    public interface AbstractC1659c {
        /* renamed from: a */
        void m27535a();

        /* renamed from: b */
        void m27534b();
    }

    /* renamed from: com.blankj.utilcode.util.PermissionUtils$d */
    /* loaded from: classes.dex */
    public interface AbstractC1660d {
        /* renamed from: a */
        void m27533a(Activity activity);
    }

    /* renamed from: a */
    public static List<String> m27573a() {
        return m27563a(Utils.m27424a().getPackageName());
    }

    /* renamed from: a */
    public static List<String> m27563a(String str) {
        try {
            return Arrays.asList(Utils.m27424a().getPackageManager().getPackageInfo(str, 4096).requestedPermissions);
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            return Collections.emptyList();
        }
    }

    /* renamed from: a */
    public static boolean m27562a(String... strArr) {
        for (String str : strArr) {
            if (!m27555b(str)) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: b */
    private static boolean m27555b(String str) {
        return Build.VERSION.SDK_INT < 23 || ContextCompat.m35930b(Utils.m27424a(), str) == 0;
    }

    @RequiresApi(api = 23)
    /* renamed from: b */
    public static boolean m27561b() {
        return Settings.System.canWrite(Utils.m27424a());
    }

    @RequiresApi(api = 23)
    /* renamed from: a */
    public static void m27567a(AbstractC1659c cVar) {
        if (!m27561b()) {
            f10816l = cVar;
            PermissionActivity.m27537a(Utils.m27424a(), 2);
        } else if (cVar != null) {
            cVar.m27535a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @TargetApi(23)
    /* renamed from: c */
    public static void m27551c(Activity activity, int i) {
        Intent intent = new Intent("android.settings.action.MANAGE_WRITE_SETTINGS");
        intent.setData(Uri.parse("package:" + Utils.m27424a().getPackageName()));
        if (!m27570a(intent)) {
            m27548d();
        } else {
            activity.startActivityForResult(intent, i);
        }
    }

    @RequiresApi(api = 23)
    /* renamed from: c */
    public static boolean m27553c() {
        if (Build.VERSION.SDK_INT < 26) {
            return Settings.canDrawOverlays(Utils.m27424a());
        }
        AppOpsManager appOpsManager = (AppOpsManager) Utils.m27424a().getSystemService("appops");
        if (appOpsManager == null) {
            return false;
        }
        int checkOpNoThrow = appOpsManager.checkOpNoThrow("android:system_alert_window", Process.myUid(), Utils.m27424a().getPackageName());
        return checkOpNoThrow == 0 || checkOpNoThrow == 1;
    }

    @RequiresApi(api = 23)
    /* renamed from: b */
    public static void m27558b(AbstractC1659c cVar) {
        if (!m27553c()) {
            f10817m = cVar;
            PermissionActivity.m27537a(Utils.m27424a(), 3);
        } else if (cVar != null) {
            cVar.m27535a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @TargetApi(23)
    /* renamed from: d */
    public static void m27547d(Activity activity, int i) {
        Intent intent = new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION");
        intent.setData(Uri.parse("package:" + Utils.m27424a().getPackageName()));
        if (!m27570a(intent)) {
            m27548d();
        } else {
            activity.startActivityForResult(intent, i);
        }
    }

    /* renamed from: d */
    public static void m27548d() {
        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.setData(Uri.parse("package:" + Utils.m27424a().getPackageName()));
        if (m27570a(intent)) {
            Utils.m27424a().startActivity(intent.addFlags(268435456));
        }
    }

    /* renamed from: b */
    public static PermissionUtils m27554b(String... strArr) {
        return new PermissionUtils(strArr);
    }

    /* renamed from: a */
    private static boolean m27570a(Intent intent) {
        return Utils.m27424a().getPackageManager().queryIntentActivities(intent, 65536).size() > 0;
    }

    private PermissionUtils(String... strArr) {
        String[] a;
        for (String str : strArr) {
            for (String str2 : PermissionConstants.m27704a(str)) {
                if (f10814a.contains(str2)) {
                    this.f10822g.add(str2);
                }
            }
        }
        f10815b = this;
    }

    /* renamed from: a */
    public PermissionUtils m27568a(AbstractC1657b bVar) {
        this.f10818c = bVar;
        return this;
    }

    /* renamed from: c */
    public PermissionUtils m27550c(AbstractC1659c cVar) {
        this.f10819d = cVar;
        return this;
    }

    /* renamed from: a */
    public PermissionUtils m27569a(AbstractC1656a aVar) {
        this.f10820e = aVar;
        return this;
    }

    /* renamed from: a */
    public PermissionUtils m27566a(AbstractC1660d dVar) {
        this.f10821f = dVar;
        return this;
    }

    /* renamed from: e */
    public void m27544e() {
        this.f10824i = new ArrayList();
        this.f10823h = new ArrayList();
        if (Build.VERSION.SDK_INT < 23) {
            this.f10824i.addAll(this.f10822g);
            m27538j();
            return;
        }
        for (String str : this.f10822g) {
            if (m27555b(str)) {
                this.f10824i.add(str);
            } else {
                this.f10823h.add(str);
            }
        }
        if (this.f10823h.isEmpty()) {
            m27538j();
        } else {
            m27539i();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @RequiresApi(api = 23)
    /* renamed from: i */
    public void m27539i() {
        this.f10825j = new ArrayList();
        this.f10826k = new ArrayList();
        PermissionActivity.m27537a(Utils.m27424a(), 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @RequiresApi(api = 23)
    /* renamed from: a */
    public boolean m27572a(Activity activity) {
        boolean z = false;
        if (this.f10818c != null) {
            Iterator<String> it = this.f10823h.iterator();
            while (true) {
                if (it.hasNext()) {
                    if (activity.shouldShowRequestPermissionRationale(it.next())) {
                        m27560b(activity);
                        this.f10818c.rationale(new AbstractC1657b.AbstractC1658a() { // from class: com.blankj.utilcode.util.PermissionUtils.1
                            @Override // com.blankj.utilcode.util.PermissionUtils.AbstractC1657b.AbstractC1658a
                            /* renamed from: a */
                            public void mo27536a(boolean z2) {
                                if (z2) {
                                    PermissionUtils.this.m27539i();
                                } else {
                                    PermissionUtils.this.m27538j();
                                }
                            }
                        });
                        z = true;
                        break;
                    }
                } else {
                    break;
                }
            }
            this.f10818c = null;
        }
        return z;
    }

    /* renamed from: b */
    private void m27560b(Activity activity) {
        for (String str : this.f10823h) {
            if (m27555b(str)) {
                this.f10824i.add(str);
            } else {
                this.f10825j.add(str);
                if (!activity.shouldShowRequestPermissionRationale(str)) {
                    this.f10826k.add(str);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: j */
    public void m27538j() {
        if (this.f10819d != null) {
            if (this.f10823h.size() == 0 || this.f10822g.size() == this.f10824i.size()) {
                this.f10819d.m27535a();
            } else if (!this.f10825j.isEmpty()) {
                this.f10819d.m27534b();
            }
            this.f10819d = null;
        }
        if (this.f10820e != null) {
            if (this.f10823h.size() == 0 || this.f10822g.size() == this.f10824i.size()) {
                this.f10820e.onGranted(this.f10824i);
            } else if (!this.f10825j.isEmpty()) {
                this.f10820e.onDenied(this.f10826k, this.f10825j);
            }
            this.f10820e = null;
        }
        this.f10818c = null;
        this.f10821f = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m27552c(Activity activity) {
        m27560b(activity);
        m27538j();
    }

    @RequiresApi(api = 23)
    /* loaded from: classes.dex */
    public static class PermissionActivity extends Activity {

        /* renamed from: a */
        public static final int f10828a = 1;

        /* renamed from: b */
        public static final int f10829b = 2;

        /* renamed from: c */
        public static final int f10830c = 3;

        /* renamed from: d */
        private static final String f10831d = "TYPE";

        /* renamed from: a */
        public static void m27537a(Context context, int i) {
            Intent intent = new Intent(context, PermissionActivity.class);
            intent.addFlags(268435456);
            intent.putExtra(f10831d, i);
            context.startActivity(intent);
        }

        @Override // android.app.Activity
        protected void onCreate(@Nullable Bundle bundle) {
            getWindow().addFlags(262160);
            int intExtra = getIntent().getIntExtra(f10831d, 1);
            if (intExtra == 1) {
                if (PermissionUtils.f10815b == null) {
                    super.onCreate(bundle);
                    Log.e("PermissionUtils", "request permissions failed");
                    finish();
                    return;
                }
                if (PermissionUtils.f10815b.f10821f != null) {
                    PermissionUtils.f10815b.f10821f.m27533a(this);
                }
                super.onCreate(bundle);
                if (PermissionUtils.f10815b.m27572a(this)) {
                    finish();
                } else if (PermissionUtils.f10815b.f10823h != null) {
                    int size = PermissionUtils.f10815b.f10823h.size();
                    if (size <= 0) {
                        finish();
                    } else {
                        requestPermissions((String[]) PermissionUtils.f10815b.f10823h.toArray(new String[size]), 1);
                    }
                }
            } else if (intExtra == 2) {
                super.onCreate(bundle);
                PermissionUtils.m27551c(this, 2);
            } else if (intExtra == 3) {
                super.onCreate(bundle);
                PermissionUtils.m27547d(this, 3);
            }
        }

        @Override // android.app.Activity
        public void onRequestPermissionsResult(int i, @NonNull String[] strArr, @NonNull int[] iArr) {
            if (strArr == null) {
                throw new NullPointerException("Argument 'permissions' of type String[] (#1 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
            } else if (iArr != null) {
                PermissionUtils.f10815b.m27552c(this);
                finish();
            } else {
                throw new NullPointerException("Argument 'grantResults' of type int[] (#2 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
            }
        }

        @Override // android.app.Activity, android.view.Window.Callback
        public boolean dispatchTouchEvent(MotionEvent motionEvent) {
            finish();
            return true;
        }

        @Override // android.app.Activity
        protected void onActivityResult(int i, int i2, Intent intent) {
            if (i == 2) {
                if (PermissionUtils.f10816l != null) {
                    if (PermissionUtils.m27561b()) {
                        PermissionUtils.f10816l.m27535a();
                    } else {
                        PermissionUtils.f10816l.m27534b();
                    }
                    AbstractC1659c unused = PermissionUtils.f10816l = null;
                } else {
                    return;
                }
            } else if (i == 3) {
                if (PermissionUtils.f10817m != null) {
                    if (PermissionUtils.m27553c()) {
                        PermissionUtils.f10817m.m27535a();
                    } else {
                        PermissionUtils.f10817m.m27534b();
                    }
                    AbstractC1659c unused2 = PermissionUtils.f10817m = null;
                } else {
                    return;
                }
            }
            finish();
        }
    }
}
