package com.liulishuo.filedownloader.services;

import android.content.Intent;
import com.liulishuo.filedownloader.model.FileDownloadModel;
import com.liulishuo.filedownloader.n0.d;
import com.liulishuo.filedownloader.n0.h;

/* compiled from: FileDownloadBroadcastHandler.java */
/* loaded from: classes2.dex */
public class f {

    /* renamed from: a  reason: collision with root package name */
    public static final String f7998a = "filedownloader.intent.action.completed";

    /* renamed from: b  reason: collision with root package name */
    public static final String f7999b = "model";

    public static FileDownloadModel a(Intent intent) {
        if (f7998a.equals(intent.getAction())) {
            return (FileDownloadModel) intent.getParcelableExtra(f7999b);
        }
        throw new IllegalArgumentException(h.a("can't recognize the intent with action %s, on the current version we only support action [%s]", intent.getAction(), f7998a));
    }

    public static void a(FileDownloadModel fileDownloadModel) {
        if (fileDownloadModel == null) {
            throw new IllegalArgumentException();
        } else if (fileDownloadModel.k() == -3) {
            Intent intent = new Intent(f7998a);
            intent.putExtra(f7999b, fileDownloadModel);
            d.a().sendBroadcast(intent);
        } else {
            throw new IllegalStateException();
        }
    }
}
