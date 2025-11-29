package com.ss.android.downloadlib.c;

import com.ss.android.downloadlib.addownload.j;
import com.ss.android.downloadlib.g.l;
import com.ss.android.socialbase.downloader.downloader.Downloader;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import org.json.JSONObject;

/* compiled from: NotificationPusher.java */
/* loaded from: classes6.dex */
public class h {

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: NotificationPusher.java */
    /* loaded from: classes6.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private static h f4354a = new h();
    }

    public static h a() {
        return a.f4354a;
    }

    private h() {
    }

    public void a(com.ss.android.downloadad.api.a.b bVar) {
        b(bVar, 5L);
    }

    public void b(com.ss.android.downloadad.api.a.b bVar) {
        if (bVar == null) {
            return;
        }
        b(bVar, com.ss.android.socialbase.downloader.g.a.a(bVar.s()).a("noti_continue_delay_secs", 5));
    }

    private void b(final com.ss.android.downloadad.api.a.b bVar, long j) {
        final int s = bVar.s();
        if (com.ss.android.socialbase.downloader.g.a.a(s).b("notification_opt_2") != 1) {
            return;
        }
        a(s);
        com.ss.android.downloadlib.d.a().a(new Runnable() { // from class: com.ss.android.downloadlib.c.h.1
            @Override // java.lang.Runnable
            public void run() {
                DownloadInfo downloadInfo = Downloader.getInstance(j.getContext()).getDownloadInfo(s);
                JSONObject jSONObject = new JSONObject();
                l.a(jSONObject, "ttdownloader_type", (Object) 1);
                com.ss.android.downloadlib.g.f.c(downloadInfo, jSONObject);
                if (downloadInfo != null && -2 == downloadInfo.getRealStatus() && !downloadInfo.isPauseReserveOnWifi()) {
                    h.this.a(s, bVar, jSONObject);
                } else {
                    l.a(jSONObject, "error_code", (Object) 1001);
                }
                com.ss.android.downloadlib.d.a.a().b("download_notification_try_show", jSONObject, bVar);
            }
        }, j * 1000);
    }

    public void c(com.ss.android.downloadad.api.a.b bVar) {
        c(bVar, 5L);
    }

    public void d(com.ss.android.downloadad.api.a.b bVar) {
        c(bVar, com.ss.android.socialbase.downloader.g.a.a(bVar.s()).a("noti_install_delay_secs", 5));
    }

    private void c(final com.ss.android.downloadad.api.a.b bVar, long j) {
        final int s = bVar.s();
        if (com.ss.android.socialbase.downloader.g.a.a(s).b("notification_opt_2") != 1) {
            return;
        }
        a(s);
        com.ss.android.downloadlib.d.a().a(new Runnable() { // from class: com.ss.android.downloadlib.c.h.2
            @Override // java.lang.Runnable
            public void run() {
                DownloadInfo downloadInfo = Downloader.getInstance(j.getContext()).getDownloadInfo(s);
                JSONObject jSONObject = new JSONObject();
                l.a(jSONObject, "ttdownloader_type", (Object) 2);
                com.ss.android.downloadlib.g.f.c(downloadInfo, jSONObject);
                if (!l.b(bVar)) {
                    h.this.a(s, bVar, jSONObject);
                } else {
                    l.a(jSONObject, "error_code", (Object) 1002);
                }
                com.ss.android.downloadlib.d.a.a().b("download_notification_try_show", jSONObject, bVar);
            }
        }, j * 1000);
    }

    public void e(com.ss.android.downloadad.api.a.b bVar) {
        a(bVar, 5L);
    }

    public void f(com.ss.android.downloadad.api.a.b bVar) {
        a(bVar, com.ss.android.socialbase.downloader.g.a.a(bVar.s()).a("noti_open_delay_secs", 5));
    }

    public void a(final com.ss.android.downloadad.api.a.b bVar, long j) {
        final int s = bVar.s();
        if (com.ss.android.socialbase.downloader.g.a.a(s).b("notification_opt_2") != 1) {
            return;
        }
        a(s);
        com.ss.android.downloadlib.d.a().a(new Runnable() { // from class: com.ss.android.downloadlib.c.h.3
            @Override // java.lang.Runnable
            public void run() {
                DownloadInfo downloadInfo = Downloader.getInstance(j.getContext()).getDownloadInfo(s);
                JSONObject jSONObject = new JSONObject();
                l.a(jSONObject, "ttdownloader_type", (Object) 3);
                com.ss.android.downloadlib.g.f.c(downloadInfo, jSONObject);
                if (!l.c(bVar.e())) {
                    h.this.a(s, bVar, jSONObject);
                } else {
                    l.a(jSONObject, "error_code", (Object) 1003);
                }
                com.ss.android.downloadlib.d.a.a().b("download_notification_try_show", jSONObject, bVar);
            }
        }, j * 1000);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i, com.ss.android.downloadad.api.a.b bVar, JSONObject jSONObject) {
        if (!com.ss.android.socialbase.appdownloader.e.d.a()) {
            l.a(jSONObject, "error_code", (Object) 1004);
            return;
        }
        DownloadInfo downloadInfo = Downloader.getInstance(j.getContext()).getDownloadInfo(i);
        if (downloadInfo == null) {
            l.a(jSONObject, "error_code", (Object) 1005);
            return;
        }
        if (com.ss.android.socialbase.downloader.notification.b.a().e(i) != null) {
            com.ss.android.socialbase.downloader.notification.b.a().f(i);
        }
        com.ss.android.socialbase.appdownloader.e.a aVar = new com.ss.android.socialbase.appdownloader.e.a(j.getContext(), i, downloadInfo.getTitle(), downloadInfo.getSavePath(), downloadInfo.getName(), downloadInfo.getExtra());
        aVar.a(downloadInfo.getCurBytes());
        aVar.b(downloadInfo.getTotalBytes());
        aVar.a(downloadInfo.getStatus(), null, false, false);
        com.ss.android.socialbase.downloader.notification.b.a().a(aVar);
        aVar.a((BaseException) null, false);
        com.ss.android.downloadlib.d.a.a().b("download_notification_show", jSONObject, bVar);
    }

    public void a(int i) {
        DownloadInfo downloadInfo;
        if (com.ss.android.socialbase.appdownloader.e.c.a().a(i) != null || (downloadInfo = Downloader.getInstance(j.getContext()).getDownloadInfo(i)) == null) {
            return;
        }
        com.ss.android.socialbase.appdownloader.e.c.a().a(i, downloadInfo.getIconUrl());
    }
}
