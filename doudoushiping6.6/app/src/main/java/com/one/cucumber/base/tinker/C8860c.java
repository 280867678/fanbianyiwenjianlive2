package com.one.cucumber.base.tinker;

import android.content.Context;
import android.content.Intent;
import com.tencent.tinker.lib.reporter.DefaultPatchReporter;
import com.tencent.tinker.loader.shareutil.SharePatchInfo;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import p026c.p027a.C1002b;

/* renamed from: com.one.cucumber.base.tinker.c */
/* loaded from: classes3.dex */
public class C8860c extends DefaultPatchReporter {

    /* renamed from: a */
    private static final String f28794a = "热修复检测";

    public C8860c(Context context) {
        super(context);
    }

    @Override // com.tencent.tinker.lib.reporter.DefaultPatchReporter, com.tencent.tinker.lib.reporter.PatchReporter
    public void onPatchResult(File file, boolean z, long j) {
        super.onPatchResult(file, z, j);
        C1002b.AbstractC1005b a = C1002b.m70391a(f28794a);
        a.mo70352c("onPatchResult: patchFile = " + file.getAbsolutePath() + ", success = " + z + ", 耗时 = " + j, new Object[0]);
    }

    @Override // com.tencent.tinker.lib.reporter.DefaultPatchReporter, com.tencent.tinker.lib.reporter.PatchReporter
    public void onPatchServiceStart(Intent intent) {
        super.onPatchServiceStart(intent);
        C1002b.m70391a(f28794a).mo70352c("onPatchServiceStart: ", new Object[0]);
    }

    @Override // com.tencent.tinker.lib.reporter.DefaultPatchReporter, com.tencent.tinker.lib.reporter.PatchReporter
    public void onPatchPackageCheckFail(File file, int i) {
        super.onPatchPackageCheckFail(file, i);
        C1002b.AbstractC1005b a = C1002b.m70391a(f28794a);
        a.mo70346e("onPatchPackageCheckFail: " + file.getAbsolutePath() + " errorCode = " + i, new Object[0]);
    }

    @Override // com.tencent.tinker.lib.reporter.DefaultPatchReporter, com.tencent.tinker.lib.reporter.PatchReporter
    public void onPatchVersionCheckFail(File file, SharePatchInfo sharePatchInfo, String str) {
        super.onPatchVersionCheckFail(file, sharePatchInfo, str);
        C1002b.AbstractC1005b a = C1002b.m70391a(f28794a);
        a.mo70346e("onPatchVersionCheckFail: patchFile = " + file.getAbsolutePath() + ", oldPatchInfo = " + sharePatchInfo + ", patchFileVersion = " + str, new Object[0]);
    }

    @Override // com.tencent.tinker.lib.reporter.DefaultPatchReporter, com.tencent.tinker.lib.reporter.PatchReporter
    public void onPatchTypeExtractFail(File file, File file2, String str, int i) {
        super.onPatchTypeExtractFail(file, file2, str, i);
        C1002b.AbstractC1005b a = C1002b.m70391a(f28794a);
        a.mo70346e("onPatchTypeExtractFail: patchFile = " + file.getAbsolutePath() + ", extractTo = " + file2.getAbsolutePath() + ", filename = " + str + ", fileType = " + i, new Object[0]);
    }

    @Override // com.tencent.tinker.lib.reporter.DefaultPatchReporter, com.tencent.tinker.lib.reporter.PatchReporter
    public void onPatchDexOptFail(File file, List<File> list, Throwable th) {
        super.onPatchDexOptFail(file, list, th);
        C1002b.m70391a(f28794a).mo70346e("onPatchDexOptFail: patchFile = %s", file.getAbsolutePath());
        Iterator<File> it2 = list.iterator();
        while (it2.hasNext()) {
            C1002b.m70391a(f28794a).mo70346e("file: %s", it2.next().getAbsolutePath());
        }
        C1002b.m70391a(f28794a).mo70346e("onPatchDexOptFail: e = %s", th.getMessage());
        th.printStackTrace();
    }

    @Override // com.tencent.tinker.lib.reporter.DefaultPatchReporter, com.tencent.tinker.lib.reporter.PatchReporter
    public void onPatchInfoCorrupted(File file, String str, String str2) {
        super.onPatchInfoCorrupted(file, str, str2);
        C1002b.AbstractC1005b a = C1002b.m70391a(f28794a);
        a.mo70352c("onPatchInfoCorrupted: patchFile = " + file.getAbsolutePath() + ", oldVersion = " + str + ", newVersion = " + str2, new Object[0]);
    }

    @Override // com.tencent.tinker.lib.reporter.DefaultPatchReporter, com.tencent.tinker.lib.reporter.PatchReporter
    public void onPatchException(File file, Throwable th) {
        super.onPatchException(file, th);
        C1002b.AbstractC1005b a = C1002b.m70391a(f28794a);
        a.mo70346e("onPatchException: patchFile = " + file.getAbsolutePath() + ", e = " + th.getMessage(), new Object[0]);
        th.printStackTrace();
    }
}
