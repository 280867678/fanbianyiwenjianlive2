package com.liulishuo.filedownloader.services;

import android.content.Intent;
import com.liulishuo.filedownloader.model.FileDownloadModel;
import com.liulishuo.filedownloader.p250g.FileDownloadHelper;
import com.liulishuo.filedownloader.p250g.FileDownloadUtils;

/* renamed from: com.liulishuo.filedownloader.services.f */
/* loaded from: classes2.dex */
public class FileDownloadBroadcastHandler {

    /* renamed from: a */
    public static final String f25448a = "filedownloader.intent.action.completed";

    /* renamed from: b */
    public static final String f25449b = "model";

    /* renamed from: a */
    public static FileDownloadModel m11049a(Intent intent) {
        if (f25448a.equals(intent.getAction())) {
            return (FileDownloadModel) intent.getParcelableExtra(f25449b);
        }
        throw new IllegalArgumentException(FileDownloadUtils.m11304a("can't recognize the intent with action %s, on the current version we only support action [%s]", intent.getAction(), f25448a));
    }

    /* renamed from: a */
    public static void m11048a(FileDownloadModel fileDownloadModel) {
        if (fileDownloadModel == null) {
            throw new IllegalArgumentException();
        } else if (fileDownloadModel.m11171f() == -3) {
            Intent intent = new Intent(f25448a);
            intent.putExtra(f25449b, fileDownloadModel);
            FileDownloadHelper.m11350a().sendBroadcast(intent);
        } else {
            throw new IllegalStateException();
        }
    }
}
