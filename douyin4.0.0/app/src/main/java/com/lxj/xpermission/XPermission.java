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
import androidx.core.content.ContextCompat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* loaded from: classes2.dex */
public final class XPermission {

    /* renamed from: a */
    private static List<String> f27718a;

    /* renamed from: b */
    private static XPermission f27719b;

    /* renamed from: m */
    private static AbstractC4882c f27720m;

    /* renamed from: n */
    private static AbstractC4882c f27721n;

    /* renamed from: c */
    private Context f27722c;

    /* renamed from: d */
    private AbstractC4880b f27723d;

    /* renamed from: e */
    private AbstractC4882c f27724e;

    /* renamed from: f */
    private AbstractC4879a f27725f;

    /* renamed from: g */
    private AbstractC4883d f27726g;

    /* renamed from: h */
    private Set<String> f27727h;

    /* renamed from: i */
    private List<String> f27728i;

    /* renamed from: j */
    private List<String> f27729j;

    /* renamed from: k */
    private List<String> f27730k;

    /* renamed from: l */
    private List<String> f27731l;

    /* renamed from: com.lxj.xpermission.XPermission$a */
    /* loaded from: classes2.dex */
    public interface AbstractC4879a {
        /* renamed from: a */
        void m13210a(List<String> list);

        /* renamed from: a */
        void m13209a(List<String> list, List<String> list2);
    }

    /* renamed from: com.lxj.xpermission.XPermission$b */
    /* loaded from: classes2.dex */
    public interface AbstractC4880b {

        /* renamed from: com.lxj.xpermission.XPermission$b$a */
        /* loaded from: classes2.dex */
        public interface AbstractC4881a {
            /* renamed from: a */
            void mo13207a(boolean z);
        }

        /* renamed from: a */
        void m13208a(AbstractC4881a aVar);
    }

    /* renamed from: com.lxj.xpermission.XPermission$c */
    /* loaded from: classes2.dex */
    public interface AbstractC4882c {
        /* renamed from: a */
        void mo12992a();

        /* renamed from: b */
        void mo12991b();
    }

    /* renamed from: com.lxj.xpermission.XPermission$d */
    /* loaded from: classes2.dex */
    public interface AbstractC4883d {
        /* renamed from: a */
        void m13206a(Activity activity);
    }

    /* renamed from: a */
    public List<String> m13249a() {
        return m13236a(this.f27722c.getPackageName());
    }

    /* renamed from: a */
    public List<String> m13236a(String str) {
        try {
            String[] strArr = this.f27722c.getPackageManager().getPackageInfo(str, 4096).requestedPermissions;
            if (strArr == null) {
                return Collections.emptyList();
            }
            return Arrays.asList(strArr);
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            return Collections.emptyList();
        }
    }

    /* renamed from: a */
    public boolean m13235a(String... strArr) {
        for (String str : strArr) {
            if (!m13227b(str)) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: b */
    private boolean m13227b(String str) {
        return Build.VERSION.SDK_INT < 23 || ContextCompat.m39726b(this.f27722c, str) == 0;
    }

    @RequiresApi(api = 23)
    /* renamed from: b */
    public boolean m13234b() {
        return Settings.System.canWrite(this.f27722c);
    }

    @RequiresApi(api = 23)
    /* renamed from: a */
    public void m13241a(AbstractC4882c cVar) {
        if (!m13234b()) {
            f27720m = cVar;
            PermissionActivity.m13211a(this.f27722c, 2);
        } else if (cVar != null) {
            cVar.mo12992a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @TargetApi(23)
    /* renamed from: a */
    public void m13247a(Activity activity, int i) {
        Intent intent = new Intent("android.settings.action.MANAGE_WRITE_SETTINGS");
        intent.setData(Uri.parse("package:" + this.f27722c.getPackageName()));
        if (!m13244a(intent)) {
            m13221d();
        } else {
            activity.startActivityForResult(intent, i);
        }
    }

    @RequiresApi(api = 23)
    /* renamed from: c */
    public boolean m13225c() {
        if (Build.VERSION.SDK_INT < 26) {
            return Settings.canDrawOverlays(this.f27722c);
        }
        AppOpsManager appOpsManager = (AppOpsManager) this.f27722c.getSystemService("appops");
        if (appOpsManager == null) {
            return false;
        }
        int checkOpNoThrow = appOpsManager.checkOpNoThrow("android:system_alert_window", Process.myUid(), this.f27722c.getPackageName());
        return checkOpNoThrow == 0 || checkOpNoThrow == 1;
    }

    @RequiresApi(api = 23)
    /* renamed from: b */
    public void m13231b(AbstractC4882c cVar) {
        if (!m13225c()) {
            f27721n = cVar;
            PermissionActivity.m13211a(this.f27722c, 3);
        } else if (cVar != null) {
            cVar.mo12992a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @TargetApi(23)
    /* renamed from: b */
    public void m13232b(Activity activity, int i) {
        Intent intent = new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION");
        intent.setData(Uri.parse("package:" + this.f27722c.getPackageName()));
        if (!m13244a(intent)) {
            m13221d();
        } else {
            activity.startActivityForResult(intent, i);
        }
    }

    /* renamed from: d */
    public void m13221d() {
        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.setData(Uri.parse("package:" + this.f27722c.getPackageName()));
        if (m13244a(intent)) {
            this.f27722c.startActivity(intent.addFlags(268435456));
        }
    }

    /* renamed from: a */
    public static XPermission m13245a(Context context, String... strArr) {
        XPermission xPermission = f27719b;
        if (xPermission == null) {
            return new XPermission(context, strArr);
        }
        xPermission.m13226b(strArr);
        return f27719b;
    }

    /* renamed from: a */
    public static XPermission m13246a(Context context) {
        return m13245a(context, (String[]) null);
    }

    /* renamed from: a */
    private boolean m13244a(Intent intent) {
        return this.f27722c.getPackageManager().queryIntentActivities(intent, 65536).size() > 0;
    }

    private XPermission(Context context, String... strArr) {
        f27719b = this;
        this.f27722c = context;
        m13226b(strArr);
    }

    /* renamed from: b */
    private void m13226b(String... strArr) {
        String[] a;
        this.f27727h = new LinkedHashSet();
        f27718a = m13249a();
        if (strArr != null) {
            for (String str : strArr) {
                for (String str2 : PermissionConstants.m13250a(str)) {
                    if (f27718a.contains(str2)) {
                        this.f27727h.add(str2);
                    }
                }
            }
        }
    }

    /* renamed from: a */
    public XPermission m13242a(AbstractC4880b bVar) {
        this.f27723d = bVar;
        return this;
    }

    /* renamed from: c */
    public XPermission m13223c(AbstractC4882c cVar) {
        this.f27724e = cVar;
        return this;
    }

    /* renamed from: a */
    public XPermission m13243a(AbstractC4879a aVar) {
        this.f27725f = aVar;
        return this;
    }

    /* renamed from: a */
    public XPermission m13240a(AbstractC4883d dVar) {
        this.f27726g = dVar;
        return this;
    }

    /* renamed from: e */
    public void m13218e() {
        this.f27729j = new ArrayList();
        this.f27728i = new ArrayList();
        if (Build.VERSION.SDK_INT < 23) {
            this.f27729j.addAll(this.f27727h);
            m13212j();
            return;
        }
        for (String str : this.f27727h) {
            if (m13227b(str)) {
                this.f27729j.add(str);
            } else {
                this.f27728i.add(str);
            }
        }
        if (this.f27728i.isEmpty()) {
            m13212j();
        } else {
            m13213i();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @RequiresApi(api = 23)
    /* renamed from: i */
    public void m13213i() {
        this.f27730k = new ArrayList();
        this.f27731l = new ArrayList();
        PermissionActivity.m13211a(this.f27722c, 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @RequiresApi(api = 23)
    /* renamed from: a */
    public boolean m13248a(Activity activity) {
        boolean z = false;
        if (this.f27723d != null) {
            Iterator<String> it = this.f27728i.iterator();
            while (true) {
                if (it.hasNext()) {
                    if (activity.shouldShowRequestPermissionRationale(it.next())) {
                        m13233b(activity);
                        this.f27723d.m13208a(new AbstractC4880b.AbstractC4881a() { // from class: com.lxj.xpermission.XPermission.1
                            @Override // com.lxj.xpermission.XPermission.AbstractC4880b.AbstractC4881a
                            /* renamed from: a */
                            public void mo13207a(boolean z2) {
                                if (z2) {
                                    XPermission.this.m13213i();
                                } else {
                                    XPermission.this.m13212j();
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
            this.f27723d = null;
        }
        return z;
    }

    /* renamed from: b */
    private void m13233b(Activity activity) {
        for (String str : this.f27728i) {
            if (m13227b(str)) {
                this.f27729j.add(str);
            } else {
                this.f27730k.add(str);
                if (!activity.shouldShowRequestPermissionRationale(str)) {
                    this.f27731l.add(str);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: j */
    public void m13212j() {
        if (this.f27724e != null) {
            if (this.f27728i.size() == 0 || this.f27727h.size() == this.f27729j.size()) {
                this.f27724e.mo12992a();
            } else if (!this.f27730k.isEmpty()) {
                this.f27724e.mo12991b();
            }
            this.f27724e = null;
        }
        if (this.f27725f != null) {
            if (this.f27728i.size() == 0 || this.f27727h.size() == this.f27729j.size()) {
                this.f27725f.m13210a(this.f27729j);
            } else if (!this.f27730k.isEmpty()) {
                this.f27725f.m13209a(this.f27731l, this.f27730k);
            }
            this.f27725f = null;
        }
        this.f27723d = null;
        this.f27726g = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m13224c(Activity activity) {
        m13233b(activity);
        m13212j();
    }

    @RequiresApi(api = 23)
    /* loaded from: classes2.dex */
    public static class PermissionActivity extends Activity {

        /* renamed from: a */
        public static final int f27733a = 1;

        /* renamed from: b */
        public static final int f27734b = 2;

        /* renamed from: c */
        public static final int f27735c = 3;

        /* renamed from: d */
        private static final String f27736d = "TYPE";

        /* renamed from: a */
        public static void m13211a(Context context, int i) {
            Intent intent = new Intent(context, PermissionActivity.class);
            intent.addFlags(268435456);
            intent.putExtra(f27736d, i);
            context.startActivity(intent);
        }

        @Override // android.app.Activity
        protected void onCreate(@Nullable Bundle bundle) {
            getWindow().addFlags(262672);
            getWindow().getAttributes().alpha = 0.0f;
            int intExtra = getIntent().getIntExtra(f27736d, 1);
            if (intExtra == 1) {
                if (XPermission.f27719b == null) {
                    super.onCreate(bundle);
                    Log.e("XPermission", "request permissions failed");
                    finish();
                    return;
                }
                if (XPermission.f27719b.f27726g != null) {
                    XPermission.f27719b.f27726g.m13206a(this);
                }
                super.onCreate(bundle);
                if (XPermission.f27719b.m13248a((Activity) this)) {
                    finish();
                } else if (XPermission.f27719b.f27728i != null) {
                    int size = XPermission.f27719b.f27728i.size();
                    if (size <= 0) {
                        finish();
                    } else {
                        requestPermissions((String[]) XPermission.f27719b.f27728i.toArray(new String[size]), 1);
                    }
                }
            } else if (intExtra == 2) {
                super.onCreate(bundle);
                XPermission.f27719b.m13247a(this, 2);
            } else if (intExtra == 3) {
                super.onCreate(bundle);
                XPermission.f27719b.m13232b(this, 3);
            }
        }

        @Override // android.app.Activity
        public void onRequestPermissionsResult(int i, @NonNull String[] strArr, @NonNull int[] iArr) {
            XPermission.f27719b.m13224c(this);
            finish();
        }

        @Override // android.app.Activity, android.view.Window.Callback
        public boolean dispatchTouchEvent(MotionEvent motionEvent) {
            finish();
            return true;
        }

        @Override // android.app.Activity
        protected void onActivityResult(int i, int i2, Intent intent) {
            if (i == 2) {
                if (XPermission.f27720m != null) {
                    if (XPermission.f27719b.m13234b()) {
                        XPermission.f27720m.mo12992a();
                    } else {
                        XPermission.f27720m.mo12991b();
                    }
                    AbstractC4882c unused = XPermission.f27720m = null;
                } else {
                    return;
                }
            } else if (i == 3) {
                if (XPermission.f27721n != null) {
                    if (XPermission.f27719b.m13225c()) {
                        XPermission.f27721n.mo12992a();
                    } else {
                        XPermission.f27721n.mo12991b();
                    }
                    AbstractC4882c unused2 = XPermission.f27721n = null;
                } else {
                    return;
                }
            }
            finish();
        }
    }
}
