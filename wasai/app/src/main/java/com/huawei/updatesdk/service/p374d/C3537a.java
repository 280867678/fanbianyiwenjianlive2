package com.huawei.updatesdk.service.p374d;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import com.huawei.updatesdk.p353a.p354a.p356b.p357a.p358a.C3484a;
import com.huawei.updatesdk.service.p374d.C3539c;
import com.huawei.updatesdk.support.p379pm.PackageInstallerActivity;
import com.tencent.imsdk.BaseConstants;
import java.io.File;

/* renamed from: com.huawei.updatesdk.service.d.a */
/* loaded from: classes.dex */
public class C3537a {
    /* renamed from: a */
    private static void m7523a() {
        C3546g.m7501a(4, -10002);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public static void m7522a(Context context, C3538b bVar) {
        m7521b(context, bVar);
    }

    /* renamed from: b */
    private static void m7521b(Context context, C3538b bVar) {
        if (bVar == null) {
            C3484a.m7777d("InstallProcess", "system install failed,task is null");
            return;
        }
        C3484a.m7781a("InstallProcess", "systemInstall begin!!!task:" + bVar.toString());
        bVar.m7517a(C3539c.EnumC3540a.NOT_HANDLER);
        C3546g.m7501a(3, 1);
        File file = new File(bVar.m7509d());
        if (!file.exists() || !file.isFile() || file.length() <= 0) {
            C3484a.m7777d("InstallProcess", "system install failed,file not existed filePath:" + bVar.m7509d());
            C3546g.m7501a(4, (int) BaseConstants.ERR_SVR_SSO_A2_UP_INVALID);
            return;
        }
        Intent intent = new Intent(context, PackageInstallerActivity.class);
        intent.putExtra("install_path", bVar.m7509d());
        intent.putExtra("install_packagename", bVar.m7510c());
        intent.putExtra("install_change_path_times", bVar.m7507f());
        if (!(context instanceof Activity)) {
            intent.setFlags(402653184);
        }
        try {
            context.startActivity(intent);
        } catch (ActivityNotFoundException e) {
            m7523a();
            C3484a.m7780a("InstallProcess", " can not start install !", e);
        }
    }
}
