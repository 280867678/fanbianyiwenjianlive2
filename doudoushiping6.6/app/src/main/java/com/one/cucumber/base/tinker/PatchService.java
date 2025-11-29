package com.one.cucumber.base.tinker;

import android.app.IntentService;
import android.content.Context;
import android.content.Intent;
import com.one.cucumber.C8932e;
import com.one.cucumber.constants.C8890b;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.StartUpCombine;
import com.one.cucumber.p290i.C9025c;
import com.one.cucumber.utils.C10633an;
import com.one.cucumber.utils.C10680c;
import com.tencent.tinker.lib.tinker.TinkerInstaller;
import java.io.File;
import org.xutils.C21620x;
import org.xutils.common.Callback;
import org.xutils.http.RequestParams;

/* loaded from: classes4.dex */
public class PatchService extends IntentService {

    /* renamed from: a */
    private static final String f28783a = "PatchService";

    /* renamed from: b */
    private static final String f28784b = "com.one.cucumber.base.tinker.action.install";

    /* renamed from: c */
    private static final String f28785c = "com.one.cucumber.base.tinker.extra.PARAM1";

    /* renamed from: d */
    private static final String f28786d = "com.one.cucumber.base.tinker.extra.PARAM2";

    public PatchService() {
        super(f28783a);
    }

    /* renamed from: a */
    public static void m41486a(Context context, StartUpCombine.PatchData patchData) {
        if (patchData != null) {
            if (patchData.getIsCancel() == 1) {
                C10633an.m36595a().m36593a(-1);
                TinkerInstaller.cleanPatch(context);
                return;
            }
            Intent intent = new Intent(context, PatchService.class);
            intent.setAction(f28784b);
            intent.putExtra(f28785c, patchData.getPatchLink());
            intent.putExtra(f28786d, patchData.getPatchCode());
            context.startService(intent);
        }
    }

    @Override // android.app.IntentService
    protected void onHandleIntent(Intent intent) {
        if (intent != null && f28784b.equals(intent.getAction())) {
            m41485a(C8915i.m41417a(1014) + "/" + intent.getStringExtra(f28785c), intent.getIntExtra(f28786d, 0));
        }
    }

    /* renamed from: a */
    private void m41485a(String str, final int i) {
        final int parseInt = Integer.parseInt(C8915i.f29237c.replace("dd", ""));
        final int s = C10633an.m36595a().m36551s();
        m41484a(str, "sdcard/Android/data/" + getPackageName() + "/patch", new Callback.SampleCallback<File>() { // from class: com.one.cucumber.base.tinker.PatchService.1
            @Override // org.xutils.common.Callback.SampleCallback, org.xutils.common.Callback.ProgressCallback
            public void onStarted() {
                super.onStarted();
                C8932e.m41311a("补丁", "补丁", C9025c.C9027aa.C9028a.f29746b, Integer.toString(C10680c.m36267s()), Integer.toString(parseInt), Integer.toString(s), Integer.toString(i));
            }

            public void onSuccess(File file) {
                C8932e.m41311a("补丁", "补丁", C9025c.C9027aa.C9028a.f29747c, "成功", Integer.toString(C10680c.m36267s()), Integer.toString(parseInt), Integer.toString(s), Integer.toString(i));
                C8932e.m41311a("补丁", "补丁", C9025c.C9027aa.C9028a.f29748d, Integer.toString(C10680c.m36267s()), Integer.toString(parseInt), Integer.toString(s), Integer.toString(i));
                TinkerInstaller.onReceiveUpgradePatch(PatchService.this, file.getAbsolutePath());
                C8890b.f28912j = i;
            }

            @Override // org.xutils.common.Callback.CommonCallback
            public void onError(Throwable th, boolean z) {
                C8932e.m41311a("补丁", "补丁", C9025c.C9027aa.C9028a.f29747c, "失败", Integer.toString(C10680c.m36267s()), Integer.toString(parseInt), Integer.toString(s), Integer.toString(i));
            }
        });
    }

    /* renamed from: a */
    private void m41484a(String str, String str2, Callback.ProgressCallback<File> progressCallback) {
        RequestParams requestParams = new RequestParams(str);
        requestParams.setSaveFilePath(str2);
        requestParams.setAutoRename(true);
        C21620x.http().get(requestParams, progressCallback);
    }
}
