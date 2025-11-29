package com.huawei.updatesdk.support.p379pm;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import com.huawei.updatesdk.fileprovider.UpdateSdkFileProvider;
import com.huawei.updatesdk.p353a.p354a.p356b.p357a.p358a.C3484a;
import com.huawei.updatesdk.p353a.p363b.p367c.C3512b;
import com.huawei.updatesdk.service.p374d.C3546g;
import com.huawei.updatesdk.service.p374d.C3548h;
import com.p416ut.device.AidConstants;
import com.tencent.imsdk.BaseConstants;
import java.io.File;

/* renamed from: com.huawei.updatesdk.support.pm.PackageInstallerActivity */
/* loaded from: classes.dex */
public class PackageInstallerActivity extends Activity {

    /* renamed from: a */
    private String f16690a = "";

    /* renamed from: b */
    private String f16691b = "";

    /* renamed from: c */
    private int f16692c = -1;

    /* renamed from: a */
    private Intent m7326a(Context context, String str) {
        Uri uri;
        if (TextUtils.isEmpty(str) || str.contains("../") || str.contains("..") || str.contains("%00") || str.contains(".\\.\\") || str.contains("./")) {
            throw new IllegalArgumentException("getNomalInstallIntent: Not a standard path");
        }
        Intent intent = new Intent();
        intent.setAction("android.intent.action.INSTALL_PACKAGE");
        if (Build.VERSION.SDK_INT >= 24) {
            intent.addFlags(1);
            uri = UpdateSdkFileProvider.m7610a(context, context.getApplicationContext().getPackageName() + ".updateSdk.fileProvider", new File(str));
        } else {
            uri = Uri.fromFile(new File(str));
        }
        intent.setData(uri);
        if (!(context instanceof Activity)) {
            intent.addFlags(268435456);
        }
        return intent;
    }

    @Override // android.app.Activity
    protected void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (1000 == i) {
            if (i2 == 0) {
                C3546g.m7501a(7, 0);
            } else {
                int i3 = BaseConstants.ERR_SVR_SSO_A2_DOWN_INVALID;
                if (intent != null) {
                    i3 = C3512b.m7666a(intent).m7661b("android.intent.extra.INSTALL_RESULT", BaseConstants.ERR_SVR_SSO_A2_DOWN_INVALID);
                }
                String[] a = C3548h.m7487a();
                if (Build.VERSION.SDK_INT < 24 && -3 == i3 && this.f16692c < a.length - 1) {
                    C3546g.AsyncTaskC3547a.m7491a(this.f16691b, -3, true);
                } else if (!(i3 == 0 || i3 == 1)) {
                    C3546g.m7501a(4, i3);
                }
            }
        }
        finish();
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        String str;
        String str2;
        requestWindowFeature(1);
        super.onCreate(bundle);
        Intent intent = getIntent();
        if (intent == null) {
            finish();
            str = "PackageInstallerActivity";
            str2 = "PackageInstallerActivity error intent";
        } else {
            C3512b a = C3512b.m7666a(intent);
            this.f16690a = a.m7665a("install_path");
            this.f16691b = a.m7665a("install_packagename");
            if (TextUtils.isEmpty(this.f16690a)) {
                C3546g.m7501a(4, -3);
                finish();
                str = "PackageInstallerActivity";
                str2 = "PackageInstallerActivity can not find filePath.";
            } else {
                this.f16692c = a.m7661b("install_change_path_times", -1);
                try {
                    Intent a2 = m7326a(this, this.f16690a);
                    a2.putExtra("android.intent.extra.NOT_UNKNOWN_SOURCE", true);
                    a2.putExtra("android.intent.extra.RETURN_RESULT", true);
                    C3484a.m7778c("PackageInstallerActivity", " onCreate filePath:" + this.f16690a + ",packageName:" + this.f16691b + ",taskId:" + getTaskId());
                    startActivityForResult(a2, AidConstants.EVENT_REQUEST_STARTED);
                    return;
                } catch (Exception unused) {
                    C3484a.m7777d("PackageInstallerActivity", "can not start install action");
                    C3546g.m7501a(4, -2);
                    finish();
                    return;
                }
            }
        }
        C3484a.m7777d(str, str2);
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        finishActivity(AidConstants.EVENT_REQUEST_STARTED);
        super.onDestroy();
        C3484a.m7778c("PackageInstallerActivity", " onDestroy removeTaskId:" + this.f16690a);
    }
}
