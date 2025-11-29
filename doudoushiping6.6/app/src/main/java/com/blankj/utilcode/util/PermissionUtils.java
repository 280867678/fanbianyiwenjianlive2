package com.blankj.utilcode.util;

import android.annotation.TargetApi;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.support.annotation.AbstractC0213ak;
import android.support.p019v4.content.ContextCompat;
import android.util.Log;
import android.view.MotionEvent;
import com.blankj.utilcode.p116a.C3547c;
import com.umeng.socialize.net.dplus.C16398a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* loaded from: classes2.dex */
public final class PermissionUtils {

    /* renamed from: a */
    private static final List<String> f10678a = m60007a();

    /* renamed from: b */
    private static PermissionUtils f10679b;

    /* renamed from: l */
    private static AbstractC3571c f10680l;

    /* renamed from: m */
    private static AbstractC3571c f10681m;

    /* renamed from: c */
    private AbstractC3569b f10682c;

    /* renamed from: d */
    private AbstractC3571c f10683d;

    /* renamed from: e */
    private AbstractC3568a f10684e;

    /* renamed from: f */
    private AbstractC3572d f10685f;

    /* renamed from: g */
    private Set<String> f10686g = new LinkedHashSet();

    /* renamed from: h */
    private List<String> f10687h;

    /* renamed from: i */
    private List<String> f10688i;

    /* renamed from: j */
    private List<String> f10689j;

    /* renamed from: k */
    private List<String> f10690k;

    /* renamed from: com.blankj.utilcode.util.PermissionUtils$a */
    /* loaded from: classes2.dex */
    public interface AbstractC3568a {
        /* renamed from: a */
        void m59970a(List<String> list);

        /* renamed from: a */
        void m59969a(List<String> list, List<String> list2);
    }

    /* renamed from: com.blankj.utilcode.util.PermissionUtils$b */
    /* loaded from: classes2.dex */
    public interface AbstractC3569b {

        /* renamed from: com.blankj.utilcode.util.PermissionUtils$b$a */
        /* loaded from: classes2.dex */
        public interface AbstractC3570a {
            /* renamed from: a */
            void mo59967a(boolean z);
        }

        /* renamed from: a */
        void m59968a(AbstractC3570a aVar);
    }

    /* renamed from: com.blankj.utilcode.util.PermissionUtils$c */
    /* loaded from: classes2.dex */
    public interface AbstractC3571c {
        /* renamed from: a */
        void m59966a();

        /* renamed from: b */
        void m59965b();
    }

    /* renamed from: com.blankj.utilcode.util.PermissionUtils$d */
    /* loaded from: classes2.dex */
    public interface AbstractC3572d {
        /* renamed from: a */
        void m59964a(Activity activity);
    }

    /* renamed from: a */
    public static List<String> m60007a() {
        return m59997a(Utils.m59791a().getPackageName());
    }

    /* renamed from: a */
    public static List<String> m59997a(String str) {
        try {
            String[] strArr = Utils.m59791a().getPackageManager().getPackageInfo(str, 4096).requestedPermissions;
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
    public static boolean m59996a(String... strArr) {
        for (String str : strArr) {
            if (!m59989b(str)) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: b */
    private static boolean m59989b(String str) {
        return Build.VERSION.SDK_INT < 23 || ContextCompat.checkSelfPermission(Utils.m59791a(), str) == 0;
    }

    @AbstractC0213ak(m72228b = 23)
    /* renamed from: b */
    public static boolean m59995b() {
        return Settings.System.canWrite(Utils.m59791a());
    }

    @AbstractC0213ak(m72228b = 23)
    /* renamed from: a */
    public static void m60001a(AbstractC3571c cVar) {
        if (!m59995b()) {
            f10680l = cVar;
            PermissionActivity.m59971a(Utils.m59791a(), 2);
        } else if (cVar != null) {
            cVar.m59966a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @TargetApi(23)
    /* renamed from: c */
    public static void m59985c(Activity activity, int i) {
        Intent intent = new Intent("android.settings.action.MANAGE_WRITE_SETTINGS");
        intent.setData(Uri.parse("package:" + Utils.m59791a().getPackageName()));
        if (!m60004a(intent)) {
            m59982d();
        } else {
            activity.startActivityForResult(intent, i);
        }
    }

    @AbstractC0213ak(m72228b = 23)
    /* renamed from: c */
    public static boolean m59987c() {
        return Settings.canDrawOverlays(Utils.m59791a());
    }

    @AbstractC0213ak(m72228b = 23)
    /* renamed from: b */
    public static void m59992b(AbstractC3571c cVar) {
        if (!m59987c()) {
            f10681m = cVar;
            PermissionActivity.m59971a(Utils.m59791a(), 3);
        } else if (cVar != null) {
            cVar.m59966a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @TargetApi(23)
    /* renamed from: d */
    public static void m59981d(Activity activity, int i) {
        Intent intent = new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION");
        intent.setData(Uri.parse("package:" + Utils.m59791a().getPackageName()));
        if (!m60004a(intent)) {
            m59982d();
        } else {
            activity.startActivityForResult(intent, i);
        }
    }

    /* renamed from: d */
    public static void m59982d() {
        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.setData(Uri.parse("package:" + Utils.m59791a().getPackageName()));
        if (m60004a(intent)) {
            Utils.m59791a().startActivity(intent.addFlags(C16398a.f51297ad));
        }
    }

    /* renamed from: b */
    public static PermissionUtils m59988b(String... strArr) {
        return new PermissionUtils(strArr);
    }

    /* renamed from: a */
    private static boolean m60004a(Intent intent) {
        return Utils.m59791a().getPackageManager().queryIntentActivities(intent, 65536).size() > 0;
    }

    private PermissionUtils(String... strArr) {
        String[] a;
        for (String str : strArr) {
            for (String str2 : C3547c.m60084a(str)) {
                if (f10678a.contains(str2)) {
                    this.f10686g.add(str2);
                }
            }
        }
        f10679b = this;
    }

    /* renamed from: a */
    public PermissionUtils m60002a(AbstractC3569b bVar) {
        this.f10682c = bVar;
        return this;
    }

    /* renamed from: c */
    public PermissionUtils m59984c(AbstractC3571c cVar) {
        this.f10683d = cVar;
        return this;
    }

    /* renamed from: a */
    public PermissionUtils m60003a(AbstractC3568a aVar) {
        this.f10684e = aVar;
        return this;
    }

    /* renamed from: a */
    public PermissionUtils m60000a(AbstractC3572d dVar) {
        this.f10685f = dVar;
        return this;
    }

    /* renamed from: e */
    public void m59978e() {
        this.f10688i = new ArrayList();
        this.f10687h = new ArrayList();
        if (Build.VERSION.SDK_INT < 23) {
            this.f10688i.addAll(this.f10686g);
            m59972j();
            return;
        }
        for (String str : this.f10686g) {
            if (m59989b(str)) {
                this.f10688i.add(str);
            } else {
                this.f10687h.add(str);
            }
        }
        if (this.f10687h.isEmpty()) {
            m59972j();
        } else {
            m59973i();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @AbstractC0213ak(m72228b = 23)
    /* renamed from: i */
    public void m59973i() {
        this.f10689j = new ArrayList();
        this.f10690k = new ArrayList();
        PermissionActivity.m59971a(Utils.m59791a(), 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @AbstractC0213ak(m72228b = 23)
    /* renamed from: a */
    public boolean m60006a(final Activity activity) {
        boolean z = false;
        if (this.f10682c != null) {
            Iterator<String> it2 = this.f10687h.iterator();
            while (true) {
                if (it2.hasNext()) {
                    if (activity.shouldShowRequestPermissionRationale(it2.next())) {
                        m59994b(activity);
                        this.f10682c.m59968a(new AbstractC3569b.AbstractC3570a() { // from class: com.blankj.utilcode.util.PermissionUtils.1
                            @Override // com.blankj.utilcode.util.PermissionUtils.AbstractC3569b.AbstractC3570a
                            /* renamed from: a */
                            public void mo59967a(boolean z2) {
                                activity.finish();
                                if (z2) {
                                    PermissionUtils.this.m59973i();
                                } else {
                                    PermissionUtils.this.m59972j();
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
            this.f10682c = null;
        }
        return z;
    }

    /* renamed from: b */
    private void m59994b(Activity activity) {
        for (String str : this.f10687h) {
            if (m59989b(str)) {
                this.f10688i.add(str);
            } else {
                this.f10689j.add(str);
                if (!activity.shouldShowRequestPermissionRationale(str)) {
                    this.f10690k.add(str);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: j */
    public void m59972j() {
        if (this.f10683d != null) {
            if (this.f10687h.size() == 0 || this.f10686g.size() == this.f10688i.size()) {
                this.f10683d.m59966a();
            } else if (!this.f10689j.isEmpty()) {
                this.f10683d.m59965b();
            }
            this.f10683d = null;
        }
        if (this.f10684e != null) {
            if (this.f10687h.size() == 0 || this.f10686g.size() == this.f10688i.size()) {
                this.f10684e.m59970a(this.f10688i);
            } else if (!this.f10689j.isEmpty()) {
                this.f10684e.m59969a(this.f10690k, this.f10689j);
            }
            this.f10684e = null;
        }
        this.f10682c = null;
        this.f10685f = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m59986c(Activity activity) {
        m59994b(activity);
        m59972j();
    }

    @AbstractC0213ak(m72228b = 23)
    /* loaded from: classes2.dex */
    public static class PermissionActivity extends Activity {

        /* renamed from: a */
        public static final int f10693a = 1;

        /* renamed from: b */
        public static final int f10694b = 2;

        /* renamed from: c */
        public static final int f10695c = 3;

        /* renamed from: d */
        private static final String f10696d = "TYPE";

        /* renamed from: a */
        public static void m59971a(Context context, int i) {
            Intent intent = new Intent(context, PermissionActivity.class);
            intent.addFlags(C16398a.f51297ad);
            intent.putExtra("TYPE", i);
            context.startActivity(intent);
        }

        @Override // android.app.Activity
        protected void onCreate(@AbstractC0209ag Bundle bundle) {
            getWindow().addFlags(262160);
            int intExtra = getIntent().getIntExtra("TYPE", 1);
            if (intExtra == 1) {
                if (PermissionUtils.f10679b == null) {
                    super.onCreate(bundle);
                    Log.e("PermissionUtils", "request permissions failed");
                    finish();
                    return;
                }
                if (PermissionUtils.f10679b.f10685f != null) {
                    PermissionUtils.f10679b.f10685f.m59964a(this);
                }
                super.onCreate(bundle);
                if (!PermissionUtils.f10679b.m60006a(this) && PermissionUtils.f10679b.f10687h != null) {
                    int size = PermissionUtils.f10679b.f10687h.size();
                    if (size <= 0) {
                        finish();
                    } else {
                        requestPermissions((String[]) PermissionUtils.f10679b.f10687h.toArray(new String[size]), 1);
                    }
                }
            } else if (intExtra == 2) {
                super.onCreate(bundle);
                PermissionUtils.m59985c(this, 2);
            } else if (intExtra == 3) {
                super.onCreate(bundle);
                PermissionUtils.m59981d(this, 3);
            }
        }

        @Override // android.app.Activity
        public void onRequestPermissionsResult(int i, @AbstractC0208af String[] strArr, @AbstractC0208af int[] iArr) {
            if (strArr == null) {
                throw new NullPointerException("Argument 'permissions' of type String[] (#1 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
            } else if (iArr != null) {
                PermissionUtils.f10679b.m59986c(this);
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
                if (PermissionUtils.f10680l != null) {
                    if (PermissionUtils.m59995b()) {
                        PermissionUtils.f10680l.m59966a();
                    } else {
                        PermissionUtils.f10680l.m59965b();
                    }
                    AbstractC3571c unused = PermissionUtils.f10680l = null;
                } else {
                    return;
                }
            } else if (i == 3) {
                if (PermissionUtils.f10681m != null) {
                    Utils.m59786a(new Runnable() { // from class: com.blankj.utilcode.util.PermissionUtils.PermissionActivity.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (PermissionUtils.m59987c()) {
                                PermissionUtils.f10681m.m59966a();
                            } else {
                                PermissionUtils.f10681m.m59965b();
                            }
                            AbstractC3571c unused2 = PermissionUtils.f10681m = null;
                        }
                    }, 100L);
                } else {
                    return;
                }
            }
            finish();
        }
    }
}
