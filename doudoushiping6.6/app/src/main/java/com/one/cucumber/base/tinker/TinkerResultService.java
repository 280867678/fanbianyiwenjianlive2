package com.one.cucumber.base.tinker;

import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import com.one.cucumber.C8932e;
import com.one.cucumber.base.tinker.C8861d;
import com.one.cucumber.constants.C8890b;
import com.one.cucumber.constants.C8911g;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.p290i.C9025c;
import com.one.cucumber.utils.C10633an;
import com.one.cucumber.utils.C10680c;
import com.tencent.tinker.lib.service.DefaultTinkerResultService;
import com.tencent.tinker.lib.service.PatchResult;
import com.tencent.tinker.lib.util.TinkerLog;
import com.tencent.tinker.lib.util.TinkerServiceInternals;
import java.io.File;

/* loaded from: classes3.dex */
public class TinkerResultService extends DefaultTinkerResultService {

    /* renamed from: a */
    private static final String f28791a = "Tinker.SampleResultService";

    @Override // com.tencent.tinker.lib.service.DefaultTinkerResultService, com.tencent.tinker.lib.service.AbstractResultService
    public void onPatchResult(final PatchResult patchResult) {
        if (patchResult == null) {
            TinkerLog.m26427e(f28791a, "SampleResultService received null result!!!!", new Object[0]);
            return;
        }
        TinkerLog.m26426i(f28791a, "SampleResultService receive result: %s", patchResult.toString());
        TinkerServiceInternals.killTinkerPatchServiceProcess(getApplicationContext());
        final int s = C10633an.m36595a().m36551s();
        final int i = C8890b.f28912j;
        final int parseInt = Integer.parseInt(C8915i.f29237c.replace("dd", ""));
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.one.cucumber.base.tinker.-$$Lambda$TinkerResultService$iCZO3_3WyxWqKZjjRCMZCPl-xHo
            @Override // java.lang.Runnable
            public final void run() {
                TinkerResultService.m41481a(PatchResult.this, parseInt, s, i);
            }
        });
        if (patchResult.isSuccess) {
            deleteRawPatchFile(new File(patchResult.rawPatchFilePath));
            if (!checkIfNeedKill(patchResult)) {
                TinkerLog.m26426i(f28791a, "I have already install the newly patch version!", new Object[0]);
            } else if (C8861d.m41474b()) {
                TinkerLog.m26426i(f28791a, "it is in background, just restart process", new Object[0]);
                m41483a();
            } else {
                TinkerLog.m26426i(f28791a, "tinker wait screen to restart process", new Object[0]);
                new C8861d.C8862a(getApplicationContext(), new C8861d.C8862a.AbstractC8864a() { // from class: com.one.cucumber.base.tinker.TinkerResultService.1
                    @Override // com.one.cucumber.base.tinker.C8861d.C8862a.AbstractC8864a
                    /* renamed from: a */
                    public void mo41472a() {
                        TinkerResultService.this.m41483a();
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static /* synthetic */ void m41481a(PatchResult patchResult, int i, int i2, int i3) {
        if (!patchResult.isSuccess) {
            C8932e.m41311a("补丁", "补丁", C9025c.C9027aa.C9028a.f29749e, "失败", Integer.toString(C10680c.m36267s()), Integer.toString(i), Integer.toString(i2), Integer.toString(i3));
        } else if (C8890b.f28912j != -1) {
            C10633an.m36595a().m36593a(C8890b.f28912j);
            C8932e.m41311a("补丁", "补丁", C9025c.C9027aa.C9028a.f29749e, "成功", Integer.toString(C10680c.m36267s()), Integer.toString(i), Integer.toString(i2), Integer.toString(i3));
            C10633an.m36595a().m36582a(C8911g.f29024aG, "work");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m41483a() {
        TinkerLog.m26426i(f28791a, "app is background now, i can kill quietly", new Object[0]);
        Process.killProcess(Process.myPid());
    }
}
