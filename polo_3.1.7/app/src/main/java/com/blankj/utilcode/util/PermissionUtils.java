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
import android.support.v4.content.ContextCompat;
import android.util.Log;
import android.view.MotionEvent;
import com.alibaba.fastjson.asm.Label;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public final class PermissionUtils {

    /* renamed from: c  reason: collision with root package name */
    public static PermissionUtils f161c;

    /* renamed from: d  reason: collision with root package name */
    public static a f162d;

    /* renamed from: e  reason: collision with root package name */
    public static a f163e;

    /* renamed from: a  reason: collision with root package name */
    public b f164a;

    /* renamed from: b  reason: collision with root package name */
    public List<String> f165b;

    @RequiresApi(api = 23)
    /* loaded from: classes.dex */
    public static class PermissionActivity extends Activity {

        /* loaded from: classes.dex */
        public class a implements Runnable {
            public a(PermissionActivity permissionActivity) {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (PermissionUtils.e()) {
                    PermissionUtils.f163e.a();
                } else {
                    PermissionUtils.f163e.b();
                }
                a unused = PermissionUtils.f163e = null;
            }
        }

        @Override // android.app.Activity, android.view.Window.Callback
        public boolean dispatchTouchEvent(MotionEvent motionEvent) {
            finish();
            return true;
        }

        @Override // android.app.Activity
        public void onActivityResult(int i2, int i3, Intent intent) {
            if (i2 == 2) {
                if (PermissionUtils.f162d != null) {
                    if (PermissionUtils.f()) {
                        PermissionUtils.f162d.a();
                    } else {
                        PermissionUtils.f162d.b();
                    }
                    a unused = PermissionUtils.f162d = null;
                } else {
                    return;
                }
            } else if (i2 == 3) {
                if (PermissionUtils.f163e != null) {
                    Utils.a(new a(this), 100L);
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
                if (PermissionUtils.f161c == null) {
                    super.onCreate(bundle);
                    Log.e("PermissionUtils", "request permissions failed");
                    finish();
                    return;
                }
                if (PermissionUtils.f161c.f164a != null) {
                    PermissionUtils.f161c.f164a.a(this);
                }
                super.onCreate(bundle);
                if (!PermissionUtils.f161c.b(this) && PermissionUtils.f161c.f165b != null) {
                    int size = PermissionUtils.f161c.f165b.size();
                    if (size <= 0) {
                        finish();
                    } else {
                        requestPermissions((String[]) PermissionUtils.f161c.f165b.toArray(new String[size]), 1);
                    }
                }
            } else if (intExtra == 2) {
                super.onCreate(bundle);
                PermissionUtils.d(this, 2);
            } else if (intExtra == 3) {
                super.onCreate(bundle);
                PermissionUtils.c(this, 3);
            }
        }

        @Override // android.app.Activity
        public void onRequestPermissionsResult(int i2, @NonNull String[] strArr, @NonNull int[] iArr) {
            if (strArr == null) {
                throw new NullPointerException("Argument 'permissions' of type String[] (#1 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
            } else if (iArr != null) {
                if (!(PermissionUtils.f161c == null || PermissionUtils.f161c.f165b == null)) {
                    PermissionUtils.f161c.a(this);
                }
                finish();
            } else {
                throw new NullPointerException("Argument 'grantResults' of type int[] (#2 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
            }
        }
    }

    /* loaded from: classes.dex */
    public interface a {
        void a();

        void b();
    }

    /* loaded from: classes.dex */
    public interface b {
        void a(Activity activity);
    }

    static {
        d();
    }

    public static List<String> d() {
        return a(Utils.c().getPackageName());
    }

    @RequiresApi(api = 23)
    public static boolean e() {
        return Settings.canDrawOverlays(Utils.c());
    }

    @RequiresApi(api = 23)
    public static boolean f() {
        return Settings.System.canWrite(Utils.c());
    }

    public static void g() {
        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.setData(Uri.parse("package:" + Utils.c().getPackageName()));
        if (a(intent)) {
            Utils.c().startActivity(intent.addFlags(Label.FORWARD_REFERENCE_TYPE_SHORT));
        }
    }

    public final void a(Activity activity) {
        throw null;
    }

    @RequiresApi(api = 23)
    public final boolean b(Activity activity) {
        throw null;
    }

    @TargetApi(23)
    public static void c(Activity activity, int i2) {
        Intent intent = new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION");
        intent.setData(Uri.parse("package:" + Utils.c().getPackageName()));
        if (!a(intent)) {
            g();
        } else {
            activity.startActivityForResult(intent, i2);
        }
    }

    @TargetApi(23)
    public static void d(Activity activity, int i2) {
        Intent intent = new Intent("android.settings.action.MANAGE_WRITE_SETTINGS");
        intent.setData(Uri.parse("package:" + Utils.c().getPackageName()));
        if (!a(intent)) {
            g();
        } else {
            activity.startActivityForResult(intent, i2);
        }
    }

    public static List<String> a(String str) {
        try {
            String[] strArr = Utils.c().getPackageManager().getPackageInfo(str, 4096).requestedPermissions;
            if (strArr == null) {
                return Collections.emptyList();
            }
            return Arrays.asList(strArr);
        } catch (PackageManager.NameNotFoundException e2) {
            e2.printStackTrace();
            return Collections.emptyList();
        }
    }

    public static boolean b(String str) {
        return Build.VERSION.SDK_INT < 23 || ContextCompat.checkSelfPermission(Utils.c(), str) == 0;
    }

    public static boolean a(String... strArr) {
        for (String str : strArr) {
            if (!b(str)) {
                return false;
            }
        }
        return true;
    }

    public static boolean a(Intent intent) {
        return Utils.c().getPackageManager().queryIntentActivities(intent, 65536).size() > 0;
    }
}
