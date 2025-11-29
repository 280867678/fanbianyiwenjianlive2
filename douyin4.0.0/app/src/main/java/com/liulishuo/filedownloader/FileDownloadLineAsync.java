package com.liulishuo.filedownloader;

import android.app.Notification;

/* renamed from: com.liulishuo.filedownloader.j */
/* loaded from: classes2.dex */
public class FileDownloadLineAsync {
    /* renamed from: a */
    public boolean m13656a(final int i, final Notification notification) {
        if (FileDownloader.m13383a().m13347j()) {
            FileDownloader.m13383a().m13381a(i, notification);
            return true;
        }
        FileDownloader.m13383a().m13372a(new Runnable() { // from class: com.liulishuo.filedownloader.j.1
            @Override // java.lang.Runnable
            public void run() {
                FileDownloader.m13383a().m13381a(i, notification);
            }
        });
        return false;
    }
}
