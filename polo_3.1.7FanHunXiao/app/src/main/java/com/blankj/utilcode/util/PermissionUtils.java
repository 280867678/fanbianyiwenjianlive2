package com.blankj.utilcode.util;

import android.annotation.TargetApi;
import android.app.Activity;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.annotation.RequiresApi;
import android.support.p001v4.content.ContextCompat;
import android.util.Log;
import android.view.MotionEvent;
import com.alibaba.fastjson.asm.Label;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public final class PermissionUtils {

    /* renamed from: c */
    public static PermissionUtils f319c;

    /* renamed from: d */
    public static AbstractC0583a f320d;

    /* renamed from: e */
    public static AbstractC0583a f321e;

    /* renamed from: a */
    public AbstractC0584b f322a;

    /* renamed from: b */
    public List<String> f323b;

    @RequiresApi(api = 23)
    /* loaded from: classes.dex */
    public static class PermissionActivity extends Activity {

        /* renamed from: com.blankj.utilcode.util.PermissionUtils$PermissionActivity$a */
        /* loaded from: classes.dex */
        public class RunnableC0582a implements Runnable {
            public RunnableC0582a(PermissionActivity permissionActivity) {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (PermissionUtils.m21332e()) {
                    PermissionUtils.f321e.m21329a();
                } else {
                    PermissionUtils.f321e.m21328b();
                }
                AbstractC0583a unused = PermissionUtils.f321e = null;
            }
        }

        @Override // android.app.Activity, android.view.Window.Callback
        public boolean dispatchTouchEvent(MotionEvent motionEvent) {
            finish();
            return true;
        }

        @Override // android.app.Activity
        public void onActivityResult(int i, int i2, Intent intent) {
            if (i == 2) {
                if (PermissionUtils.f320d != null) {
                    if (PermissionUtils.m21331f()) {
                        PermissionUtils.f320d.m21329a();
                    } else {
                        PermissionUtils.f320d.m21328b();
                    }
                    AbstractC0583a unused = PermissionUtils.f320d = null;
                } else {
                    return;
                }
            } else if (i == 3) {
                if (PermissionUtils.f321e != null) {
                    Utils.m21320a(new RunnableC0582a(this), 100L);
                } else {
                    return;
                }
            }
            finish();
        }

        @Override // android.app.Activity
        public void onCreate(@Nullable Bundle bundle) {
            getWindow().addFlags(262160);
            int intExtra = getIntent().getIntExtra("TYPE", 1);
            if (intExtra == 1) {
                if (PermissionUtils.f319c == null) {
                    super.onCreate(bundle);
                    Log.e("PermissionUtils", "request permissions failed");
                    finish();
                    return;
                }
                if (PermissionUtils.f319c.f322a != null) {
                    PermissionUtils.f319c.f322a.m21327a(this);
                }
                super.onCreate(bundle);
                if (!PermissionUtils.f319c.m21342b(this) && PermissionUtils.f319c.f323b != null) {
                    int size = PermissionUtils.f319c.f323b.size();
                    if (size <= 0) {
                        finish();
                    } else {
                        requestPermissions((String[]) PermissionUtils.f319c.f323b.toArray(new String[size]), 1);
                    }
                }
            } else if (intExtra == 2) {
                super.onCreate(bundle);
                PermissionUtils.m21333d(this, 2);
            } else if (intExtra == 3) {
                super.onCreate(bundle);
                PermissionUtils.m21335c(this, 3);
            }
        }

        @Override // android.app.Activity
        public void onRequestPermissionsResult(int i, @NonNull String[] strArr, @NonNull int[] iArr) {
            if (strArr == null) {
                throw new NullPointerException("Argument 'permissions' of type String[] (#1 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
            } else if (iArr != null) {
                if (!(PermissionUtils.f319c == null || PermissionUtils.f319c.f323b == null)) {
                    PermissionUtils.f319c.m21351a(this);
                }
                finish();
            } else {
                throw new NullPointerException("Argument 'grantResults' of type int[] (#2 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
            }
        }
    }

    /* renamed from: com.blankj.utilcode.util.PermissionUtils$a */
    /* loaded from: classes.dex */
    public interface AbstractC0583a {
        /* renamed from: a */
        void m21329a();

        /* renamed from: b */
        void m21328b();
    }

    /* renamed from: com.blankj.utilcode.util.PermissionUtils$b */
    /* loaded from: classes.dex */
    public interface AbstractC0584b {
        /* renamed from: a */
        void m21327a(Activity activity);
    }

    static {
        m21334d();
    }

    /* renamed from: d */
    public static List<String> m21334d() {
        return m21345a(Utils.m21318c().getPackageName());
    }

    @RequiresApi(api = 23)
    /* renamed from: e */
    public static boolean m21332e() {
        return Settings.canDrawOverlays(Utils.m21318c());
    }

    @RequiresApi(api = 23)
    /* renamed from: f */
    public static boolean m21331f() {
        return Settings.System.canWrite(Utils.m21318c());
    }

    /* renamed from: g */
    public static void m21330g() {
        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.setData(Uri.parse("package:" + Utils.m21318c().getPackageName()));
        if (m21349a(intent)) {
            Utils.m21318c().startActivity(intent.addFlags(Label.FORWARD_REFERENCE_TYPE_SHORT));
        }
    }

    /* renamed from: a */
    public final void m21351a(Activity activity) {
        throw null;
    }

    @RequiresApi(api = 23)
    /* renamed from: b */
    public final boolean m21342b(Activity activity) {
        throw null;
    }

    @TargetApi(23)
    /* renamed from: c */
    public static void m21335c(Activity activity, int i) {
        Intent intent = new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION");
        intent.setData(Uri.parse("package:" + Utils.m21318c().getPackageName()));
        if (!m21349a(intent)) {
            m21330g();
        } else {
            activity.startActivityForResult(intent, i);
        }
    }

    @TargetApi(23)
    /* renamed from: d */
    public static void m21333d(Activity activity, int i) {
        Intent intent = new Intent("android.settings.action.MANAGE_WRITE_SETTINGS");
        intent.setData(Uri.parse("package:" + Utils.m21318c().getPackageName()));
        if (!m21349a(intent)) {
            m21330g();
        } else {
            activity.startActivityForResult(intent, i);
        }
    }

    /* renamed from: a */
    public static List<String> m21345a(String str) {
        try {
            String[] strArr = Utils.m21318c().getPackageManager().getPackageInfo(str, 4096).requestedPermissions;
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
    public static boolean m21337b(String str) {
        return Build.VERSION.SDK_INT < 23 || ContextCompat.checkSelfPermission(Utils.m21318c(), str) == 0;
    }

    /* renamed from: a */
    public static boolean m21344a(String... strArr) {
        for (String str : strArr) {
            if (!m21337b(str)) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: a */
    public static boolean m21349a(Intent intent) {
        return Utils.m21318c().getPackageManager().queryIntentActivities(intent, 65536).size() > 0;
    }
}
