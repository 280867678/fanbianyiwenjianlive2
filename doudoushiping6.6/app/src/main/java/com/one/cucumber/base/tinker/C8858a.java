package com.one.cucumber.base.tinker;

import android.content.Context;
import com.tencent.tinker.lib.reporter.DefaultLoadReporter;
import java.io.File;
import p026c.p027a.C1002b;

/* renamed from: com.one.cucumber.base.tinker.a */
/* loaded from: classes3.dex */
public class C8858a extends DefaultLoadReporter {

    /* renamed from: a */
    private static final String f28793a = "热修复检测";

    public C8858a(Context context) {
        super(context);
    }

    @Override // com.tencent.tinker.lib.reporter.DefaultLoadReporter, com.tencent.tinker.lib.reporter.LoadReporter
    public void onLoadResult(File file, int i, long j) {
        super.onLoadResult(file, i, j);
        C1002b.AbstractC1005b a = C1002b.m70391a(f28793a);
        a.mo70352c("onLoadResult: loadCode = " + i + ", 耗时 = " + j, new Object[0]);
    }

    @Override // com.tencent.tinker.lib.reporter.DefaultLoadReporter, com.tencent.tinker.lib.reporter.LoadReporter
    public void onLoadPatchListenerReceiveFail(File file, int i) {
        super.onLoadPatchListenerReceiveFail(file, i);
        C1002b.AbstractC1005b a = C1002b.m70391a(f28793a);
        a.mo70346e("onLoadPatchListenerReceiveFail: 补丁加载失败，patchFile = " + file + ", errorCode = " + i, new Object[0]);
    }

    @Override // com.tencent.tinker.lib.reporter.DefaultLoadReporter, com.tencent.tinker.lib.reporter.LoadReporter
    public void onLoadPatchVersionChanged(String str, String str2, File file, String str3) {
        super.onLoadPatchVersionChanged(str, str2, file, str3);
        C1002b.AbstractC1005b a = C1002b.m70391a(f28793a);
        a.mo70352c("onLoadPatchVersionChanged: oldVersion = " + str + ", newVersion = " + str2 + ", patchDirectoryFile = " + file.getAbsolutePath() + ", currentPatchName = " + str3, new Object[0]);
    }

    @Override // com.tencent.tinker.lib.reporter.DefaultLoadReporter, com.tencent.tinker.lib.reporter.LoadReporter
    public void onLoadFileNotFound(File file, int i, boolean z) {
        super.onLoadFileNotFound(file, i, z);
        C1002b.AbstractC1005b a = C1002b.m70391a(f28793a);
        a.mo70346e("onLoadFileNotFound: file = " + file.getAbsolutePath() + ", fileType = " + i + ", isDirectory = " + z, new Object[0]);
    }

    @Override // com.tencent.tinker.lib.reporter.DefaultLoadReporter, com.tencent.tinker.lib.reporter.LoadReporter
    public void onLoadFileMd5Mismatch(File file, int i) {
        super.onLoadFileMd5Mismatch(file, i);
        C1002b.AbstractC1005b a = C1002b.m70391a(f28793a);
        a.mo70352c("onLoadFileMd5Mismatch: file = " + file.getAbsolutePath() + " fileType = " + i, new Object[0]);
    }

    @Override // com.tencent.tinker.lib.reporter.DefaultLoadReporter, com.tencent.tinker.lib.reporter.LoadReporter
    public void onLoadPatchInfoCorrupted(String str, String str2, File file) {
        super.onLoadPatchInfoCorrupted(str, str2, file);
        C1002b.AbstractC1005b a = C1002b.m70391a(f28793a);
        a.mo70352c("onLoadPatchInfoCorrupted: oldVersion = " + str + ", newVersion = " + str2 + ", patchInfoFile = " + file.getAbsolutePath(), new Object[0]);
    }

    @Override // com.tencent.tinker.lib.reporter.DefaultLoadReporter, com.tencent.tinker.lib.reporter.LoadReporter
    public void onLoadPackageCheckFail(File file, int i) {
        super.onLoadPackageCheckFail(file, i);
        C1002b.AbstractC1005b a = C1002b.m70391a(f28793a);
        a.mo70346e("onLoadPackageCheckFail: patchFile = " + file.getAbsolutePath() + ", errorCode = " + i, new Object[0]);
    }

    @Override // com.tencent.tinker.lib.reporter.DefaultLoadReporter, com.tencent.tinker.lib.reporter.LoadReporter
    public void onLoadException(Throwable th, int i) {
        super.onLoadException(th, i);
        C1002b.AbstractC1005b a = C1002b.m70391a(f28793a);
        a.mo70346e("onLoadException: " + th.getMessage() + ", errorCode = " + i, new Object[0]);
        th.printStackTrace();
    }

    @Override // com.tencent.tinker.lib.reporter.DefaultLoadReporter, com.tencent.tinker.lib.reporter.LoadReporter
    public void onLoadInterpret(int i, Throwable th) {
        super.onLoadInterpret(i, th);
        C1002b.AbstractC1005b a = C1002b.m70391a(f28793a);
        a.mo70352c("onLoadInterpret: type = " + i + ", e = " + th.getMessage(), new Object[0]);
        th.printStackTrace();
    }
}
