package com.liulishuo.filedownloader;

import android.app.Notification;

/* compiled from: FileDownloadLineAsync.java */
/* loaded from: classes2.dex */
public class j {

    /* compiled from: FileDownloadLineAsync.java */
    /* loaded from: classes2.dex */
    class a implements Runnable {
        final /* synthetic */ int o0;
        final /* synthetic */ Notification p0;

        a(int i, Notification notification) {
            this.o0 = i;
            this.p0 = notification;
        }

        @Override // java.lang.Runnable
        public void run() {
            v.m().a(this.o0, this.p0);
        }
    }

    public boolean a(int i, Notification notification) {
        if (v.m().g()) {
            v.m().a(i, notification);
            return true;
        }
        v.m().a(new a(i, notification));
        return false;
    }
}
