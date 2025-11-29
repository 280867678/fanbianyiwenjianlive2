package com.hex.wanshiwu.home;

import android.app.ActivityManager;
import android.app.AlertDialog;
import android.content.ComponentName;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.ResolveInfo;
import android.graphics.drawable.AnimationDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Process;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import com.aiyouni.sdd67.R;
import com.fanchen.imovie.AbstractMovieApplication;
import com.fanchen.imovie.util.AppUtil;
import com.hex.utils.util.ShareUtil;
import com.hex.wanshiwu.abs.ui.VUiKit;
import com.hex.wanshiwu.base.BaseActivityWithNavBar;
import com.hex.wanshiwu.download.version_update.utils.StorageUtils;
import com.hex.wanshiwu.home.models.PackageAppData;
import com.hex.wanshiwu.home.repo.PackageAppDataStorage;
import com.hex.wanshiwu.v2.util.ToastUtil;
import com.hex.wanshiwu.util.FileUtil;
import com.hex.wanshiwu.util.VAUtil;
import com.lody.virtual.client.core.VirtualCore;
import com.lody.virtual.client.env.Constants;
import com.lody.virtual.client.ipc.ServiceManagerNative;
import com.lody.virtual.client.ipc.VActivityManager;
import com.lody.virtual.client.ipc.VPackageManager;
import com.lody.virtual.helper.utils.VLog;
import com.lody.virtual.remote.InstalledAppInfo;
import com.lody.virtual.server.p371pm.parser.VPackage;
import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import jonathanfinerty.once.Once;
import org.jdeferred.DoneCallback;
import org.jetbrains.annotations.NotNull;
import p013c.p059c.p060a.p061a.RunnableC1037b;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* loaded from: classes2.dex */
public class LoadingActivity extends BaseActivityWithNavBar {

    /* renamed from: A */
    public PackageAppData f28620A;

    /* renamed from: B */
    public AnimationDrawable f28621B;

    /* renamed from: C */
    public View f28622C;

    /* renamed from: E */
    public Intent f28624E;

    /* renamed from: F */
    public int f28625F;

    /* renamed from: G */
    public long f28626G;

    /* renamed from: H */
    public ApplicationInfo f28627H;

    /* renamed from: D */
    public int f28623D = 0;

    /* renamed from: I */
    public final VirtualCore.UiCallback f28628I = new BinderC42053();

    /* renamed from: com.hex.wanshiwu.home.LoadingActivity$3 */
    /* loaded from: classes2.dex */
    public class BinderC42053 extends VirtualCore.UiCallback {
        public BinderC42053() {
        }

        /* renamed from: a */
        public static /* synthetic */ void m14856a() {
        }

        /* renamed from: a */
        public /* synthetic */ void m14855a(Void r6) {
            if (!LoadingActivity.this.isFinishing()) {
                Toast.makeText(LoadingActivity.this.getApplicationContext(), LoadingActivity.this.getResources().getString(R.string.start_app_failed, LoadingActivity.this.f28620A.f28644b), 0).show();
            }
        }

        @Override // com.lody.virtual.server.interfaces.IUiCallback
        public void onAppOpened(String str, int i) throws RemoteException {
            LoadingActivity.this.finish();
        }

        @Override // com.lody.virtual.server.interfaces.IUiCallback
        public void onOpenFailed(String str, int i) throws RemoteException {
            VUiKit.m14977a().m347b(RunnableC1037b.f6988a).mo326b(new DoneCallback() { // from class: c.c.a.a.a
                @Override // org.jdeferred.DoneCallback
                /* renamed from: a */
                public final void mo314a(Object obj) {
                    LoadingActivity.BinderC42053.this.m14855a((Void) obj);
                }
            });
            LoadingActivity.this.finish();
        }
    }

    /* renamed from: l */
    public static void m14858l() {
        if (!VirtualCore.get().isEngineLaunched()) {
            VirtualCore.get().waitForEngine();
        }
    }

    public static boolean launch(Context context, String str, int i) {
        String str2;
        ApplicationInfo applicationInfo = VPackageManager.get().getApplicationInfo(str, 0, i);
        if (applicationInfo != null && (str2 = applicationInfo.className) != null && str2.trim().equals("com.hex.proxy.ProxyApplication") && m14878a(context, str)) {
            try {
                String a = ShareUtil.m14979a(AbstractMovieApplication.getContext(), "bootloadpath", "");
                a = ShareUtil.f28524a + "/bootload.sh";
                if (!a.equals("")) {
                }
                File file = new File(a);
                File file2 = new File("/sdcard/Android/data/" + str + "/files/bootload.sh");
                StorageUtils.m14879a("/sdcard/Android/data/" + str + "/files/");
                StorageUtils.m14880a(file, file2);
                m14877a(context, str, i);
                return true;
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        m14858l();
        Intent launchIntent = VirtualCore.get().getLaunchIntent(str, i);
        if (launchIntent != null) {
            Intent intent = new Intent(context, LoadingActivity.class);
            intent.putExtra(Constants.PASS_PKG_NAME_ARGUMENT, str);
            intent.addFlags(InstalledAppInfo.FLAG_XPOSED_MODULE);
            intent.putExtra(Constants.PASS_KEY_INTENT, launchIntent);
            intent.putExtra(Constants.PASS_KEY_USER, i);
            context.startActivity(intent);
            return true;
        }
        ToastUtil.m8893a("黑科技打开失败,请联系客服.");
        return false;
    }

    /* renamed from: c */
    public final void m14867b(final Intent intent, final int i) {
        Completable.m5756a(new Runnable() { // from class: com.hex.wanshiwu.home.LoadingActivity.2
            @Override // java.lang.Runnable
            public void run() {
                LoadingActivity loadingActivity = LoadingActivity.this;
                loadingActivity.m14869a(loadingActivity.f28620A.f28643a, LoadingActivity.this.f28620A.f28645c);
            }
        }).m5754b(Schedulers.m4529b()).m5757a(AndroidSchedulers.m5648a()).mo5750a(new CompletableObserver() { // from class: com.hex.wanshiwu.home.LoadingActivity.1
            @Override // io.reactivex.CompletableObserver
            /* renamed from: a */
            public void mo4508a(@NotNull Disposable disposable) {
            }

            @Override // io.reactivex.CompletableObserver
            /* renamed from: a */
            public void mo4506a(@NotNull Throwable th) {
                LoadingActivity.this.m14863e(intent, i);
            }

            @Override // io.reactivex.CompletableObserver
            /* renamed from: c */
            public void mo4503c() {
                LoadingActivity.this.m14863e(intent, i);
            }
        });
    }

    /* renamed from: d */
    public final void m14864d(final Intent intent, final int i) {
        long elapsedRealtime = 1000 - (SystemClock.elapsedRealtime() - this.f28626G);
        if (elapsedRealtime <= 0) {
            m14867b(intent, i);
        } else {
            this.f28622C.postDelayed(new Runnable() { // from class: c.c.a.a.e
                @Override // java.lang.Runnable
                public final void run() {
                    LoadingActivity.this.m14867b(intent, i);
                }
            }, elapsedRealtime);
        }
    }

    /* renamed from: e */
    public final void m14863e(Intent intent, int i) {
        try {
            VActivityManager.get().startActivity(intent, i);
        } catch (Throwable th) {
            VLog.m8613e("LoadingActivity", "start activity failed:", th);
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.start_app_failed, this.f28620A.f28644b), 0).show();
        }
    }

    @Override // com.hex.wanshiwu.base.BaseActivity
    /* renamed from: g */
    public int mo14862g() {
        return R.layout.activity_loading;
    }

    @Override // com.hex.wanshiwu.base.BaseActivity
    /* renamed from: h */
    public void mo14861h() {
    }

    @Override // com.hex.wanshiwu.base.BaseActivity
    /* renamed from: i */
    public void mo14860i() {
        try {
            getWindow().setFlags(1024, 1024);
            requestWindowFeature(1);
        } catch (Exception unused) {
        }
    }

    @Override // com.hex.wanshiwu.base.BaseActivityWithNavBar
    /* renamed from: k */
    public void mo14859k() {
        this.f28533x.setBackgroundColor(ContextCompat.m40149a(this, (int) R.color.white));
        this.f28533x.setVisibility(8);
    }

    /* renamed from: m */
    public final boolean m14857m() {
        return FileUtil.m14709a() > IjkMediaMeta.AV_CH_STEREO_RIGHT;
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        Process.killProcess(Process.myPid());
    }

    @Override // com.hex.wanshiwu.base.BaseActivity, me.imid.swipebacklayout.lib.app.SwipeBackActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        String str;
        super.onCreate(bundle);
        this.f28626G = SystemClock.elapsedRealtime();
        this.f28623D = getIntent().getIntExtra(Constants.PASS_KEY_USER, -1);
        String stringExtra = getIntent().getStringExtra(Constants.PASS_PKG_NAME_ARGUMENT);
        this.f28620A = PackageAppDataStorage.m14852a().m14850a(stringExtra);
        this.f28627H = VPackageManager.get().getApplicationInfo(stringExtra, 0, this.f28623D);
        ((ImageView) findViewById(R.id.app_Loadingicon)).setImageDrawable(this.f28620A.f28647e);
        this.f28622C = findViewById(R.id.hei_ke_ji_loading);
        this.f28621B = (AnimationDrawable) this.f28622C.getBackground();
        this.f28621B.start();
        TextView textView = (TextView) findViewById(R.id.app_Loadingname);
        textView.setTextColor(getResources().getColor(R.color.white));
        ApplicationInfo applicationInfo = this.f28627H;
        boolean z = true;
        if (applicationInfo == null || (str = applicationInfo.className) == null || !str.trim().equals("com.hex.proxy.ProxyApplication")) {
            Locale locale = Locale.ENGLISH;
            String str2 = this.f28620A.f28644b;
            textView.setText(String.format(locale, "%s超过30秒打不开请退出再试（申请的权限完全由%s申请，如出现更新提示框，切勿更新）", str2, str2));
        } else {
            Locale locale2 = Locale.ENGLISH;
            String str3 = this.f28620A.f28644b;
            textView.setText(String.format(locale2, "%s支持安装到系统，打开失败可在大厅长按图标安装到系统中打开...", str3, str3));
        }
        Intent intent = (Intent) getIntent().getParcelableExtra(Constants.PASS_KEY_INTENT);
        if (intent == null) {
            finish();
            return;
        }
        ((ImageView) findViewById(R.id.app_LoadingClose)).setOnClickListener(new View.OnClickListener() { // from class: c.c.a.a.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LoadingActivity.this.m14875a(view);
            }
        });
        VirtualCore.get().setUiCallback(intent, this.f28628I);
        try {
            ActivityManager activityManager = (ActivityManager) getSystemService(ServiceManagerNative.ACTIVITY);
            if (activityManager != null) {
                for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : activityManager.getRunningAppProcesses()) {
                    String appProcessName = VActivityManager.get().getAppProcessName(runningAppProcessInfo.pid);
                    if (TextUtils.equals(appProcessName, stringExtra)) {
                        break;
                    }
                    VActivityManager.get().killAppByPkg(appProcessName, 0);
                }
            }
            z = false;
            VLog.m8611i("LoadingActivity", stringExtra + "is running: " + z, new Object[0]);
            if (z) {
                m14867b(intent, this.f28623D);
                return;
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        m14876a(intent, this.f28623D);
    }

    @Override // com.hex.wanshiwu.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        AnimationDrawable animationDrawable = this.f28621B;
        if (animationDrawable != null) {
            animationDrawable.stop();
            this.f28621B.setCallback(null);
            this.f28621B = null;
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i, @NonNull String[] strArr, @NonNull int[] iArr) {
        boolean z;
        super.onRequestPermissionsResult(i, strArr, iArr);
        if (i == 100) {
            int length = iArr.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    z = true;
                    break;
                } else if (iArr[i2] == -1) {
                    z = false;
                    break;
                } else {
                    i2++;
                }
            }
            if (z) {
                Intent intent = this.f28624E;
                if (intent == null) {
                    Toast.makeText(this, getResources().getString(R.string.start_app_failed, this.f28620A.f28644b), 0).show();
                } else {
                    m14864d(intent, this.f28625F);
                }
            } else {
                Log.i("LoadingActivity", "can not use runtime permission, you must grant all permission, otherwise the app may not work!");
                final String str = "permission_tips_" + this.f28620A.f28643a.replaceAll("\\.", "_");
                if (!Once.m4443a(str)) {
                    try {
                        new AlertDialog.Builder(this, R.style.AlertDialogCustom).setTitle(17039380).setMessage(getResources().getString(R.string.permission_tips_content, this.f28620A.f28644b)).setPositiveButton("我知道了", new DialogInterface.OnClickListener() { // from class: c.c.a.a.c
                            @Override // android.content.DialogInterface.OnClickListener
                            public final void onClick(DialogInterface dialogInterface, int i3) {
                                LoadingActivity.this.m14870a(str, dialogInterface, i3);
                            }
                        }).create().show();
                    } catch (Throwable unused) {
                        Toast.makeText(this, getResources().getString(R.string.start_app_failed, this.f28620A.f28644b), 0).show();
                    }
                } else {
                    m14864d(this.f28624E, this.f28625F);
                }
            }
        }
    }

    /* renamed from: b */
    public final void m14866b(String str, String str2) {
        boolean a = FileUtil.m14706a(VPackageManager.get().getApplicationInfo(str, 0, 0).publicSourceDir, AppUtil.m31534a(str2));
        Log.d("LoadingActivity", "pkg " + str + " export " + a);
    }

    /* renamed from: a */
    public static boolean m14878a(Context context, String str) {
        List<PackageInfo> installedPackages = context.getPackageManager().getInstalledPackages(0);
        ArrayList arrayList = new ArrayList();
        if (installedPackages != null) {
            for (int i = 0; i < installedPackages.size(); i++) {
                arrayList.add(installedPackages.get(i).packageName);
            }
        }
        return arrayList.contains(str);
    }

    /* renamed from: a */
    public /* synthetic */ void m14875a(View view) {
        finish();
    }

    /* renamed from: a */
    public static void m14877a(Context context, String str, int i) {
        try {
            VPackageManager.get().getPackageInfo(str, 0, i);
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(str, 0);
            Intent intent = new Intent("android.intent.action.MAIN", (Uri) null);
            intent.addCategory("android.intent.category.LAUNCHER");
            intent.setPackage(packageInfo.packageName);
            ResolveInfo next = context.getPackageManager().queryIntentActivities(intent, 0).iterator().next();
            if (next != null) {
                String str2 = next.activityInfo.packageName;
                String str3 = next.activityInfo.name;
                Intent intent2 = new Intent("android.intent.action.MAIN");
                intent2.addCategory("android.intent.category.LAUNCHER");
                intent2.setComponent(new ComponentName(str2, str3));
                context.startActivity(intent2);
            }
        } catch (Exception unused) {
        }
    }

    /* renamed from: a */
    public final void m14876a(Intent intent, int i) {
        if (Build.VERSION.SDK_INT < 23) {
            Log.i("LoadingActivity", "device's api level below Android M, do not need runtime permission.");
            m14864d(intent, i);
            return;
        }
        PackageAppData packageAppData = this.f28620A;
        String str = packageAppData.f28643a;
        String str2 = packageAppData.f28644b;
        try {
            int i2 = VPackageManager.get().getApplicationInfo(str, 0, 0).targetSdkVersion;
            Log.i("LoadingActivity", "target package: " + str + " targetSdkVersion: " + i2);
            if (i2 >= 23) {
                Log.i("LoadingActivity", "target package support runtime permission, launch directly.");
                m14864d(intent, i);
                return;
            }
            this.f28624E = intent;
            this.f28625F = i;
            String[] strArr = VPackageManager.get().getPackageInfo(str, 4096, 0).requestedPermissions;
            final HashSet hashSet = new HashSet();
            for (String str3 : strArr) {
                if (VPackage.PermissionComponent.DANGEROUS_PERMISSION.contains(str3)) {
                    if (ContextCompat.m40146a(this, str3) != 0) {
                        hashSet.add(str3);
                    } else {
                        Log.i("LoadingActivity", "permission: " + str3 + " is granted, ignore.");
                    }
                }
            }
            if (hashSet.isEmpty()) {
                Log.i("LoadingActivity", "all permission are granted, launch directly.");
                m14864d(intent, i);
                return;
            }
            Log.i("LoadingActivity", "request permission: " + hashSet);
            new AlertDialog.Builder(this, R.style.AlertDialogCustom).setTitle("重要提示：").setMessage(getResources().getString(R.string.permission_tips_content, str2)).setPositiveButton("我知道了", new DialogInterface.OnClickListener() { // from class: c.c.a.a.f
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i3) {
                    LoadingActivity.this.m14868a(hashSet, dialogInterface, i3);
                }
            }).create().show();
        } catch (Throwable th) {
            Log.e("LoadingActivity", "check permission failed: ", th);
            m14864d(intent, i);
        }
    }

    /* renamed from: a */
    public /* synthetic */ void m14868a(Set set, DialogInterface dialogInterface, int i) {
        try {
            ActivityCompat.m40347a(this, (String[]) set.toArray(new String[set.size()]), 100);
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    public final void m14869a(String str, String str2) {
        String a = VAUtil.m14678a(str, str2);
        if (!m14871a(a)) {
            if (!m14857m()) {
                Log.d("LoadingActivity", "pkg need export but free space less 1G , do not do copy task");
            } else {
                m14866b(str, a);
            }
        }
    }

    /* renamed from: a */
    public final boolean m14871a(String str) {
        boolean booleanValue = FileUtil.m14705b(AppUtil.m31534a(str)).booleanValue();
        Log.d("LoadingActivity", "pkg need export " + booleanValue);
        return booleanValue;
    }

    /* renamed from: a */
    public /* synthetic */ void m14870a(String str, DialogInterface dialogInterface, int i) {
        finish();
        Once.m4442b(str);
        m14864d(this.f28624E, this.f28625F);
    }
}
