package com.liulishuo.filedownloader;

import android.app.Notification;

/* renamed from: com.liulishuo.filedownloader.j */
/* loaded from: classes2.dex */
public class FileDownloadLineAsync {
    /* renamed from: a */
    public boolean m11254a(final int i, final Notification notification) {
        if (FileDownloader.m10981a().m10945j()) {
            FileDownloader.m10981a().m10979a(i, notification);
            return true;
        }
        FileDownloader.m10981a().m10970a(new Runnable() { // from class: com.liulishuo.filedownloader.j.1
            @Override // java.lang.Runnable
            public void run() {
                FileDownloader.m10981a().m10979a(i, notification);
            }
        });
        return false;
    }
}
