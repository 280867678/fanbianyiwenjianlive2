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
import android.view.MotionEvent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.core.content.ContextCompat;
import com.blankj.utilcode.constant.PermissionConstants;
import com.blankj.utilcode.util.C1973bg;
import com.blankj.utilcode.util.UtilsTransActivity;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* renamed from: com.blankj.utilcode.util.al */
/* loaded from: classes.dex */
public final class PermissionUtils {

    /* renamed from: a */
    private static PermissionUtils f12595a;

    /* renamed from: m */
    private static AbstractC1926d f12596m;

    /* renamed from: n */
    private static AbstractC1926d f12597n;

    /* renamed from: b */
    private String[] f12598b;

    /* renamed from: c */
    private AbstractC1921b f12599c;

    /* renamed from: d */
    private AbstractC1927e f12600d;

    /* renamed from: e */
    private AbstractC1926d f12601e;

    /* renamed from: f */
    private AbstractC1920a f12602f;

    /* renamed from: g */
    private AbstractC1928f f12603g;

    /* renamed from: h */
    private Set<String> f12604h;

    /* renamed from: i */
    private List<String> f12605i;

    /* renamed from: j */
    private List<String> f12606j;

    /* renamed from: k */
    private List<String> f12607k;

    /* renamed from: l */
    private List<String> f12608l;

    /* compiled from: PermissionUtils.java */
    /* renamed from: com.blankj.utilcode.util.al$a */
    /* loaded from: classes.dex */
    public interface AbstractC1920a {
        void onDenied(@NonNull List<String> list, @NonNull List<String> list2);

        void onGranted(@NonNull List<String> list);
    }

    /* compiled from: PermissionUtils.java */
    /* renamed from: com.blankj.utilcode.util.al$b */
    /* loaded from: classes.dex */
    public interface AbstractC1921b {

        /* compiled from: PermissionUtils.java */
        /* renamed from: com.blankj.utilcode.util.al$b$a */
        /* loaded from: classes.dex */
        public interface AbstractC1922a {
            /* renamed from: a */
            void mo30608a(boolean z);
        }

        void rationale(UtilsTransActivity utilsTransActivity, AbstractC1922a aVar);
    }

    /* compiled from: PermissionUtils.java */
    /* renamed from: com.blankj.utilcode.util.al$d */
    /* loaded from: classes.dex */
    public interface AbstractC1926d {
        /* renamed from: a */
        void m30602a();

        /* renamed from: b */
        void m30601b();
    }

    /* compiled from: PermissionUtils.java */
    /* renamed from: com.blankj.utilcode.util.al$e */
    /* loaded from: classes.dex */
    public interface AbstractC1927e {
        /* renamed from: a */
        void m30600a(boolean z, @NonNull List<String> list, @NonNull List<String> list2, @NonNull List<String> list3);
    }

    /* compiled from: PermissionUtils.java */
    /* renamed from: com.blankj.utilcode.util.al$f */
    /* loaded from: classes.dex */
    public interface AbstractC1928f {
        /* renamed from: a */
        void m30599a(Activity activity);
    }

    /* renamed from: a */
    public static List<String> m30646a() {
        return m30633a(C1973bg.m29992a().getPackageName());
    }

    /* renamed from: a */
    public static List<String> m30633a(String str) {
        try {
            String[] strArr = C1973bg.m29992a().getPackageManager().getPackageInfo(str, 4096).requestedPermissions;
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
    public static boolean m30632a(String... strArr) {
        for (String str : strArr) {
            if (!m30624b(str)) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: b */
    private static boolean m30624b(String str) {
        return Build.VERSION.SDK_INT < 23 || ContextCompat.m39726b(C1973bg.m29992a(), str) == 0;
    }

    @RequiresApi(api = 23)
    /* renamed from: b */
    public static boolean m30631b() {
        return Settings.System.canWrite(C1973bg.m29992a());
    }

    @RequiresApi(api = 23)
    /* renamed from: a */
    public static void m30640a(AbstractC1926d dVar) {
        if (!m30631b()) {
            f12596m = dVar;
            C1923c.m30607a(2);
        } else if (dVar != null) {
            dVar.m30602a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @TargetApi(23)
    /* renamed from: c */
    public static void m30621c(Activity activity, int i) {
        Intent intent = new Intent("android.settings.action.MANAGE_WRITE_SETTINGS");
        intent.setData(Uri.parse("package:" + C1973bg.m29992a().getPackageName()));
        if (!UtilsBridge.m29944a(intent)) {
            m30618d();
        } else {
            activity.startActivityForResult(intent, i);
        }
    }

    @RequiresApi(api = 23)
    /* renamed from: c */
    public static boolean m30622c() {
        return Settings.canDrawOverlays(C1973bg.m29992a());
    }

    @RequiresApi(api = 23)
    /* renamed from: b */
    public static void m30627b(AbstractC1926d dVar) {
        if (!m30622c()) {
            f12597n = dVar;
            C1923c.m30607a(3);
        } else if (dVar != null) {
            dVar.m30602a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @TargetApi(23)
    /* renamed from: d */
    public static void m30617d(Activity activity, int i) {
        Intent intent = new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION");
        intent.setData(Uri.parse("package:" + C1973bg.m29992a().getPackageName()));
        if (!UtilsBridge.m29944a(intent)) {
            m30618d();
        } else {
            activity.startActivityForResult(intent, i);
        }
    }

    /* renamed from: d */
    public static void m30618d() {
        Intent a = UtilsBridge.m29919a(C1973bg.m29992a().getPackageName(), true);
        if (UtilsBridge.m29944a(a)) {
            C1973bg.m29992a().startActivity(a);
        }
    }

    /* renamed from: b */
    public static PermissionUtils m30623b(String... strArr) {
        return new PermissionUtils(strArr);
    }

    private PermissionUtils(String... strArr) {
        this.f12598b = strArr;
        f12595a = this;
    }

    /* renamed from: a */
    public PermissionUtils m30641a(AbstractC1921b bVar) {
        this.f12599c = bVar;
        return this;
    }

    /* renamed from: a */
    public PermissionUtils m30639a(AbstractC1927e eVar) {
        this.f12600d = eVar;
        return this;
    }

    /* renamed from: c */
    public PermissionUtils m30620c(AbstractC1926d dVar) {
        this.f12601e = dVar;
        return this;
    }

    /* renamed from: a */
    public PermissionUtils m30642a(AbstractC1920a aVar) {
        this.f12602f = aVar;
        return this;
    }

    /* renamed from: a */
    public PermissionUtils m30638a(AbstractC1928f fVar) {
        this.f12603g = fVar;
        return this;
    }

    /* renamed from: e */
    public void m30615e() {
        String[] strArr;
        String[] a;
        String[] strArr2 = this.f12598b;
        if (strArr2 == null || strArr2.length <= 0) {
            Log.w("PermissionUtils", "No permissions to request.");
            return;
        }
        this.f12604h = new LinkedHashSet();
        this.f12605i = new ArrayList();
        this.f12606j = new ArrayList();
        this.f12607k = new ArrayList();
        this.f12608l = new ArrayList();
        List<String> a2 = m30646a();
        for (String str : this.f12598b) {
            boolean z = false;
            for (String str2 : PermissionConstants.m31583a(str)) {
                if (a2.contains(str2)) {
                    this.f12604h.add(str2);
                    z = true;
                }
            }
            if (!z) {
                this.f12607k.add(str);
                Log.e("PermissionUtils", "U should add the permission of " + str + " in manifest.");
            }
        }
        if (Build.VERSION.SDK_INT < 23) {
            this.f12606j.addAll(this.f12604h);
            m30609j();
            return;
        }
        for (String str3 : this.f12604h) {
            if (m30624b(str3)) {
                this.f12606j.add(str3);
            } else {
                this.f12605i.add(str3);
            }
        }
        if (this.f12605i.isEmpty()) {
            m30609j();
        } else {
            m30610i();
        }
    }

    @RequiresApi(api = 23)
    /* renamed from: i */
    private void m30610i() {
        C1923c.m30607a(1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @RequiresApi(api = 23)
    /* renamed from: a */
    public boolean m30643a(UtilsTransActivity utilsTransActivity, Runnable runnable) {
        boolean z = false;
        if (this.f12599c != null) {
            Iterator<String> it = this.f12605i.iterator();
            while (true) {
                if (it.hasNext()) {
                    if (utilsTransActivity.shouldShowRequestPermissionRationale(it.next())) {
                        m30628b(utilsTransActivity, runnable);
                        z = true;
                        break;
                    }
                } else {
                    break;
                }
            }
            this.f12599c = null;
        }
        return z;
    }

    /* renamed from: b */
    private void m30628b(final UtilsTransActivity utilsTransActivity, final Runnable runnable) {
        m30645a(utilsTransActivity);
        this.f12599c.rationale(utilsTransActivity, new AbstractC1921b.AbstractC1922a() { // from class: com.blankj.utilcode.util.al.1
            @Override // com.blankj.utilcode.util.PermissionUtils.AbstractC1921b.AbstractC1922a
            /* renamed from: a */
            public void mo30608a(boolean z) {
                if (z) {
                    PermissionUtils.this.f12607k = new ArrayList();
                    PermissionUtils.this.f12608l = new ArrayList();
                    runnable.run();
                    return;
                }
                utilsTransActivity.finish();
                PermissionUtils.this.m30609j();
            }
        });
    }

    /* renamed from: a */
    private void m30645a(Activity activity) {
        for (String str : this.f12605i) {
            if (m30624b(str)) {
                this.f12606j.add(str);
            } else {
                this.f12607k.add(str);
                if (!activity.shouldShowRequestPermissionRationale(str)) {
                    this.f12608l.add(str);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: j */
    public void m30609j() {
        AbstractC1927e eVar = this.f12600d;
        if (eVar != null) {
            eVar.m30600a(this.f12607k.isEmpty(), this.f12606j, this.f12608l, this.f12607k);
            this.f12600d = null;
        }
        if (this.f12601e != null) {
            if (this.f12607k.isEmpty()) {
                this.f12601e.m30602a();
            } else {
                this.f12601e.m30601b();
            }
            this.f12601e = null;
        }
        if (this.f12602f != null) {
            if (this.f12605i.size() == 0 || this.f12606j.size() > 0) {
                this.f12602f.onGranted(this.f12606j);
            }
            if (!this.f12607k.isEmpty()) {
                this.f12602f.onDenied(this.f12608l, this.f12607k);
            }
            this.f12602f = null;
        }
        this.f12599c = null;
        this.f12603g = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m30630b(Activity activity) {
        m30645a(activity);
        m30609j();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PermissionUtils.java */
    @RequiresApi(api = 23)
    /* renamed from: com.blankj.utilcode.util.al$c */
    /* loaded from: classes.dex */
    public static final class C1923c extends UtilsTransActivity.TransActivityDelegate {

        /* renamed from: a */
        private static final String f12612a = "TYPE";

        /* renamed from: b */
        private static final int f12613b = 1;

        /* renamed from: c */
        private static final int f12614c = 2;

        /* renamed from: d */
        private static final int f12615d = 3;

        /* renamed from: e */
        private static int f12616e = -1;

        /* renamed from: f */
        private static C1923c f12617f = new C1923c();

        C1923c() {
        }

        /* renamed from: a */
        public static void m30607a(final int i) {
            UtilsTransActivity.m31111a(new C1973bg.AbstractC1975b<Intent>() { // from class: com.blankj.utilcode.util.al.c.1
                /* renamed from: a  reason: avoid collision after fix types in other method */
                public void mo29983a(Intent intent) {
                    intent.putExtra(C1923c.f12612a, i);
                }
            }, f12617f);
        }

        @Override // com.blankj.utilcode.util.UtilsTransActivity.TransActivityDelegate
        public void onCreated(final UtilsTransActivity utilsTransActivity, @Nullable Bundle bundle) {
            utilsTransActivity.getWindow().addFlags(262160);
            int intExtra = utilsTransActivity.getIntent().getIntExtra(f12612a, -1);
            if (intExtra == 1) {
                if (PermissionUtils.f12595a == null) {
                    Log.e("PermissionUtils", "request permissions failed");
                    utilsTransActivity.finish();
                    return;
                }
                if (PermissionUtils.f12595a.f12603g != null) {
                    PermissionUtils.f12595a.f12603g.m30599a(utilsTransActivity);
                }
                if (!PermissionUtils.f12595a.m30643a(utilsTransActivity, new Runnable() { // from class: com.blankj.utilcode.util.al.c.2
                    @Override // java.lang.Runnable
                    public void run() {
                        C1923c.this.m30606a(utilsTransActivity);
                    }
                })) {
                    m30606a(utilsTransActivity);
                }
            } else if (intExtra == 2) {
                f12616e = 2;
                PermissionUtils.m30621c(utilsTransActivity, 2);
            } else if (intExtra == 3) {
                f12616e = 3;
                PermissionUtils.m30617d(utilsTransActivity, 3);
            } else {
                utilsTransActivity.finish();
                Log.e("PermissionUtils", "type is wrong.");
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void m30606a(Activity activity) {
            if (PermissionUtils.f12595a.f12605i != null) {
                int size = PermissionUtils.f12595a.f12605i.size();
                if (size <= 0) {
                    activity.finish();
                } else {
                    activity.requestPermissions((String[]) PermissionUtils.f12595a.f12605i.toArray(new String[size]), 1);
                }
            }
        }

        @Override // com.blankj.utilcode.util.UtilsTransActivity.TransActivityDelegate
        public void onRequestPermissionsResult(UtilsTransActivity utilsTransActivity, int i, String[] strArr, int[] iArr) {
            utilsTransActivity.finish();
            if (PermissionUtils.f12595a != null && PermissionUtils.f12595a.f12605i != null) {
                PermissionUtils.f12595a.m30630b(utilsTransActivity);
            }
        }

        @Override // com.blankj.utilcode.util.UtilsTransActivity.TransActivityDelegate
        public boolean dispatchTouchEvent(UtilsTransActivity utilsTransActivity, MotionEvent motionEvent) {
            utilsTransActivity.finish();
            return true;
        }

        @Override // com.blankj.utilcode.util.UtilsTransActivity.TransActivityDelegate
        public void onDestroy(UtilsTransActivity utilsTransActivity) {
            int i = f12616e;
            if (i != -1) {
                m30604b(i);
                f12616e = -1;
            }
            super.onDestroy(utilsTransActivity);
        }

        @Override // com.blankj.utilcode.util.UtilsTransActivity.TransActivityDelegate
        public void onActivityResult(UtilsTransActivity utilsTransActivity, int i, int i2, Intent intent) {
            utilsTransActivity.finish();
        }

        /* renamed from: b */
        private void m30604b(int i) {
            if (i == 2) {
                if (PermissionUtils.f12596m != null) {
                    if (PermissionUtils.m30631b()) {
                        PermissionUtils.f12596m.m30602a();
                    } else {
                        PermissionUtils.f12596m.m30601b();
                    }
                    AbstractC1926d unused = PermissionUtils.f12596m = null;
                }
            } else if (i == 3 && PermissionUtils.f12597n != null) {
                if (PermissionUtils.m30622c()) {
                    PermissionUtils.f12597n.m30602a();
                } else {
                    PermissionUtils.f12597n.m30601b();
                }
                AbstractC1926d unused2 = PermissionUtils.f12597n = null;
            }
        }
    }
}
