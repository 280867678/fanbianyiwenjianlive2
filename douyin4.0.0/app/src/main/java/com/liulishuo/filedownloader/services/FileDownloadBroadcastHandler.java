package com.liulishuo.filedownloader.services;

import android.content.Intent;
import com.liulishuo.filedownloader.model.FileDownloadModel;
import com.liulishuo.filedownloader.p274g.FileDownloadHelper;
import com.liulishuo.filedownloader.p274g.FileDownloadUtils;

/* renamed from: com.liulishuo.filedownloader.services.f */
/* loaded from: classes2.dex */
public class FileDownloadBroadcastHandler {

    /* renamed from: a */
    public static final String f27632a = "filedownloader.intent.action.completed";

    /* renamed from: b */
    public static final String f27633b = "model";

    /* renamed from: a */
    public static FileDownloadModel m13451a(Intent intent) {
        if (f27632a.equals(intent.getAction())) {
            return (FileDownloadModel) intent.getParcelableExtra(f27633b);
        }
        throw new IllegalArgumentException(FileDownloadUtils.m13706a("can't recognize the intent with action %s, on the current version we only support action [%s]", intent.getAction(), f27632a));
    }

    /* renamed from: a */
    public static void m13450a(FileDownloadModel fileDownloadModel) {
        if (fileDownloadModel == null) {
            throw new IllegalArgumentException();
        } else if (fileDownloadModel.m13573f() == -3) {
            Intent intent = new Intent(f27632a);
            intent.putExtra(f27633b, fileDownloadModel);
            FileDownloadHelper.m13752a().sendBroadcast(intent);
        } else {
            throw new IllegalStateException();
        }
    }
}
