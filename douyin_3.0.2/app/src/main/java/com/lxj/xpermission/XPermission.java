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
    private static List<String> f25534a;

    /* renamed from: b */
    private static XPermission f25535b;

    /* renamed from: m */
    private static AbstractC4493c f25536m;

    /* renamed from: n */
    private static AbstractC4493c f25537n;

    /* renamed from: c */
    private Context f25538c;

    /* renamed from: d */
    private AbstractC4491b f25539d;

    /* renamed from: e */
    private AbstractC4493c f25540e;

    /* renamed from: f */
    private AbstractC4490a f25541f;

    /* renamed from: g */
    private AbstractC4494d f25542g;

    /* renamed from: h */
    private Set<String> f25543h;

    /* renamed from: i */
    private List<String> f25544i;

    /* renamed from: j */
    private List<String> f25545j;

    /* renamed from: k */
    private List<String> f25546k;

    /* renamed from: l */
    private List<String> f25547l;

    /* renamed from: com.lxj.xpermission.XPermission$a */
    /* loaded from: classes2.dex */
    public interface AbstractC4490a {
        /* renamed from: a */
        void m10808a(List<String> list);

        /* renamed from: a */
        void m10807a(List<String> list, List<String> list2);
    }

    /* renamed from: com.lxj.xpermission.XPermission$b */
    /* loaded from: classes2.dex */
    public interface AbstractC4491b {

        /* renamed from: com.lxj.xpermission.XPermission$b$a */
        /* loaded from: classes2.dex */
        public interface AbstractC4492a {
            /* renamed from: a */
            void mo10805a(boolean z);
        }

        /* renamed from: a */
        void m10806a(AbstractC4492a aVar);
    }

    /* renamed from: com.lxj.xpermission.XPermission$c */
    /* loaded from: classes2.dex */
    public interface AbstractC4493c {
        /* renamed from: a */
        void mo10580a();

        /* renamed from: b */
        void mo10579b();
    }

    /* renamed from: com.lxj.xpermission.XPermission$d */
    /* loaded from: classes2.dex */
    public interface AbstractC4494d {
        /* renamed from: a */
        void m10804a(Activity activity);
    }

    /* renamed from: a */
    public List<String> m10847a() {
        return m10834a(this.f25538c.getPackageName());
    }

    /* renamed from: a */
    public List<String> m10834a(String str) {
        try {
            String[] strArr = this.f25538c.getPackageManager().getPackageInfo(str, 4096).requestedPermissions;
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
    public boolean m10833a(String... strArr) {
        for (String str : strArr) {
            if (!m10825b(str)) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: b */
    private boolean m10825b(String str) {
        return Build.VERSION.SDK_INT < 23 || ContextCompat.m35930b(this.f25538c, str) == 0;
    }

    @RequiresApi(api = 23)
    /* renamed from: b */
    public boolean m10832b() {
        return Settings.System.canWrite(this.f25538c);
    }

    @RequiresApi(api = 23)
    /* renamed from: a */
    public void m10839a(AbstractC4493c cVar) {
        if (!m10832b()) {
            f25536m = cVar;
            PermissionActivity.m10809a(this.f25538c, 2);
        } else if (cVar != null) {
            cVar.mo10580a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @TargetApi(23)
    /* renamed from: a */
    public void m10845a(Activity activity, int i) {
        Intent intent = new Intent("android.settings.action.MANAGE_WRITE_SETTINGS");
        intent.setData(Uri.parse("package:" + this.f25538c.getPackageName()));
        if (!m10842a(intent)) {
            m10819d();
        } else {
            activity.startActivityForResult(intent, i);
        }
    }

    @RequiresApi(api = 23)
    /* renamed from: c */
    public boolean m10823c() {
        if (Build.VERSION.SDK_INT < 26) {
            return Settings.canDrawOverlays(this.f25538c);
        }
        AppOpsManager appOpsManager = (AppOpsManager) this.f25538c.getSystemService("appops");
        if (appOpsManager == null) {
            return false;
        }
        int checkOpNoThrow = appOpsManager.checkOpNoThrow("android:system_alert_window", Process.myUid(), this.f25538c.getPackageName());
        return checkOpNoThrow == 0 || checkOpNoThrow == 1;
    }

    @RequiresApi(api = 23)
    /* renamed from: b */
    public void m10829b(AbstractC4493c cVar) {
        if (!m10823c()) {
            f25537n = cVar;
            PermissionActivity.m10809a(this.f25538c, 3);
        } else if (cVar != null) {
            cVar.mo10580a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @TargetApi(23)
    /* renamed from: b */
    public void m10830b(Activity activity, int i) {
        Intent intent = new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION");
        intent.setData(Uri.parse("package:" + this.f25538c.getPackageName()));
        if (!m10842a(intent)) {
            m10819d();
        } else {
            activity.startActivityForResult(intent, i);
        }
    }

    /* renamed from: d */
    public void m10819d() {
        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.setData(Uri.parse("package:" + this.f25538c.getPackageName()));
        if (m10842a(intent)) {
            this.f25538c.startActivity(intent.addFlags(268435456));
        }
    }

    /* renamed from: a */
    public static XPermission m10843a(Context context, String... strArr) {
        XPermission xPermission = f25535b;
        if (xPermission == null) {
            return new XPermission(context, strArr);
        }
        xPermission.m10824b(strArr);
        return f25535b;
    }

    /* renamed from: a */
    public static XPermission m10844a(Context context) {
        return m10843a(context, (String[]) null);
    }

    /* renamed from: a */
    private boolean m10842a(Intent intent) {
        return this.f25538c.getPackageManager().queryIntentActivities(intent, 65536).size() > 0;
    }

    private XPermission(Context context, String... strArr) {
        f25535b = this;
        this.f25538c = context;
        m10824b(strArr);
    }

    /* renamed from: b */
    private void m10824b(String... strArr) {
        String[] a;
        this.f25543h = new LinkedHashSet();
        f25534a = m10847a();
        if (strArr != null) {
            for (String str : strArr) {
                for (String str2 : PermissionConstants.m10848a(str)) {
                    if (f25534a.contains(str2)) {
                        this.f25543h.add(str2);
                    }
                }
            }
        }
    }

    /* renamed from: a */
    public XPermission m10840a(AbstractC4491b bVar) {
        this.f25539d = bVar;
        return this;
    }

    /* renamed from: c */
    public XPermission m10821c(AbstractC4493c cVar) {
        this.f25540e = cVar;
        return this;
    }

    /* renamed from: a */
    public XPermission m10841a(AbstractC4490a aVar) {
        this.f25541f = aVar;
        return this;
    }

    /* renamed from: a */
    public XPermission m10838a(AbstractC4494d dVar) {
        this.f25542g = dVar;
        return this;
    }

    /* renamed from: e */
    public void m10816e() {
        this.f25545j = new ArrayList();
        this.f25544i = new ArrayList();
        if (Build.VERSION.SDK_INT < 23) {
            this.f25545j.addAll(this.f25543h);
            m10810j();
            return;
        }
        for (String str : this.f25543h) {
            if (m10825b(str)) {
                this.f25545j.add(str);
            } else {
                this.f25544i.add(str);
            }
        }
        if (this.f25544i.isEmpty()) {
            m10810j();
        } else {
            m10811i();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @RequiresApi(api = 23)
    /* renamed from: i */
    public void m10811i() {
        this.f25546k = new ArrayList();
        this.f25547l = new ArrayList();
        PermissionActivity.m10809a(this.f25538c, 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @RequiresApi(api = 23)
    /* renamed from: a */
    public boolean m10846a(Activity activity) {
        boolean z = false;
        if (this.f25539d != null) {
            Iterator<String> it = this.f25544i.iterator();
            while (true) {
                if (it.hasNext()) {
                    if (activity.shouldShowRequestPermissionRationale(it.next())) {
                        m10831b(activity);
                        this.f25539d.m10806a(new AbstractC4491b.AbstractC4492a() { // from class: com.lxj.xpermission.XPermission.1
                            @Override // com.lxj.xpermission.XPermission.AbstractC4491b.AbstractC4492a
                            /* renamed from: a */
                            public void mo10805a(boolean z2) {
                                if (z2) {
                                    XPermission.this.m10811i();
                                } else {
                                    XPermission.this.m10810j();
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
            this.f25539d = null;
        }
        return z;
    }

    /* renamed from: b */
    private void m10831b(Activity activity) {
        for (String str : this.f25544i) {
            if (m10825b(str)) {
                this.f25545j.add(str);
            } else {
                this.f25546k.add(str);
                if (!activity.shouldShowRequestPermissionRationale(str)) {
                    this.f25547l.add(str);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: j */
    public void m10810j() {
        if (this.f25540e != null) {
            if (this.f25544i.size() == 0 || this.f25543h.size() == this.f25545j.size()) {
                this.f25540e.mo10580a();
            } else if (!this.f25546k.isEmpty()) {
                this.f25540e.mo10579b();
            }
            this.f25540e = null;
        }
        if (this.f25541f != null) {
            if (this.f25544i.size() == 0 || this.f25543h.size() == this.f25545j.size()) {
                this.f25541f.m10808a(this.f25545j);
            } else if (!this.f25546k.isEmpty()) {
                this.f25541f.m10807a(this.f25547l, this.f25546k);
            }
            this.f25541f = null;
        }
        this.f25539d = null;
        this.f25542g = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m10822c(Activity activity) {
        m10831b(activity);
        m10810j();
    }

    @RequiresApi(api = 23)
    /* loaded from: classes2.dex */
    public static class PermissionActivity extends Activity {

        /* renamed from: a */
        public static final int f25549a = 1;

        /* renamed from: b */
        public static final int f25550b = 2;

        /* renamed from: c */
        public static final int f25551c = 3;

        /* renamed from: d */
        private static final String f25552d = "TYPE";

        /* renamed from: a */
        public static void m10809a(Context context, int i) {
            Intent intent = new Intent(context, PermissionActivity.class);
            intent.addFlags(268435456);
            intent.putExtra(f25552d, i);
            context.startActivity(intent);
        }

        @Override // android.app.Activity
        protected void onCreate(@Nullable Bundle bundle) {
            getWindow().addFlags(262672);
            getWindow().getAttributes().alpha = 0.0f;
            int intExtra = getIntent().getIntExtra(f25552d, 1);
            if (intExtra == 1) {
                if (XPermission.f25535b == null) {
                    super.onCreate(bundle);
                    Log.e("XPermission", "request permissions failed");
                    finish();
                    return;
                }
                if (XPermission.f25535b.f25542g != null) {
                    XPermission.f25535b.f25542g.m10804a(this);
                }
                super.onCreate(bundle);
                if (XPermission.f25535b.m10846a((Activity) this)) {
                    finish();
                } else if (XPermission.f25535b.f25544i != null) {
                    int size = XPermission.f25535b.f25544i.size();
                    if (size <= 0) {
                        finish();
                    } else {
                        requestPermissions((String[]) XPermission.f25535b.f25544i.toArray(new String[size]), 1);
                    }
                }
            } else if (intExtra == 2) {
                super.onCreate(bundle);
                XPermission.f25535b.m10845a(this, 2);
            } else if (intExtra == 3) {
                super.onCreate(bundle);
                XPermission.f25535b.m10830b(this, 3);
            }
        }

        @Override // android.app.Activity
        public void onRequestPermissionsResult(int i, @NonNull String[] strArr, @NonNull int[] iArr) {
            XPermission.f25535b.m10822c(this);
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
                if (XPermission.f25536m != null) {
                    if (XPermission.f25535b.m10832b()) {
                        XPermission.f25536m.mo10580a();
                    } else {
                        XPermission.f25536m.mo10579b();
                    }
                    AbstractC4493c unused = XPermission.f25536m = null;
                } else {
                    return;
                }
            } else if (i == 3) {
                if (XPermission.f25537n != null) {
                    if (XPermission.f25535b.m10823c()) {
                        XPermission.f25537n.mo10580a();
                    } else {
                        XPermission.f25537n.mo10579b();
                    }
                    AbstractC4493c unused2 = XPermission.f25537n = null;
                } else {
                    return;
                }
            }
            finish();
        }
    }
}
