package com.ss.android.socialbase.appdownloader.d;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.ss.android.socialbase.appdownloader.c;
import com.ss.android.socialbase.appdownloader.c.g;
import com.ss.android.socialbase.appdownloader.d;
import com.ss.android.socialbase.downloader.downloader.Downloader;
import com.ss.android.socialbase.downloader.downloader.l;
import com.ss.android.socialbase.downloader.downloader.r;
import com.ss.android.socialbase.downloader.i.f;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import java.util.ArrayList;
import java.util.List;

/* compiled from: DefaultDownloadLaunchHandler.java */
/* loaded from: classes6.dex */
public class b implements l {

    /* renamed from: a */
    private List<Integer> f4468a;

    /* renamed from: b */
    private BroadcastReceiver f4469b;

    @Override // com.ss.android.socialbase.downloader.downloader.l
    public List<String> a() {
        return c.c();
    }

    @Override // com.ss.android.socialbase.downloader.downloader.l
    public void a(final List<DownloadInfo> list, final int i) {
        if (f.d()) {
            com.ss.android.socialbase.downloader.downloader.c.l().execute(new Runnable() { // from class: com.ss.android.socialbase.appdownloader.d.b.1
                {
                    b.this = this;
                }

                @Override // java.lang.Runnable
                public void run() {
                    try {
                        b.this.b(list, i);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            });
        } else {
            b(list, i);
        }
    }

    public void b(List<DownloadInfo> list, int i) {
        if (list == null || list.isEmpty()) {
            return;
        }
        g l = d.j().l();
        if (l != null) {
            l.a(list);
        }
        Context N = com.ss.android.socialbase.downloader.downloader.c.N();
        if (N == null) {
            return;
        }
        boolean b2 = f.b(N);
        for (DownloadInfo downloadInfo : list) {
            a(N, downloadInfo, b2, i);
        }
        List<Integer> list2 = this.f4468a;
        if (list2 == null || list2.isEmpty() || this.f4469b != null) {
            return;
        }
        this.f4469b = new BroadcastReceiver() { // from class: com.ss.android.socialbase.appdownloader.d.b.2
            {
                b.this = this;
            }

            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                final Context applicationContext = context.getApplicationContext();
                if (!f.b(applicationContext)) {
                    return;
                }
                com.ss.android.socialbase.downloader.c.a.b("LaunchResume", "onReceive : wifi connected !!!");
                com.ss.android.socialbase.downloader.downloader.c.l().execute(new Runnable() { // from class: com.ss.android.socialbase.appdownloader.d.b.2.1
                    {
                        AnonymousClass2.this = this;
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            if (b.this.f4468a != null && !b.this.f4468a.isEmpty()) {
                                int size = b.this.f4468a.size();
                                Integer[] numArr = new Integer[size];
                                b.this.f4468a.toArray(numArr);
                                b.this.f4468a.clear();
                                for (int i2 = 0; i2 < size; i2++) {
                                    DownloadInfo downloadInfo2 = Downloader.getInstance(applicationContext).getDownloadInfo(numArr[i2].intValue());
                                    if (downloadInfo2 != null && (downloadInfo2.getRealStatus() == -5 || (downloadInfo2.getRealStatus() == -2 && downloadInfo2.isPauseReserveOnWifi()))) {
                                        b.this.a(applicationContext, downloadInfo2, true, 2);
                                    }
                                }
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                });
                try {
                    applicationContext.unregisterReceiver(b.this.f4469b);
                } catch (Throwable th) {
                    th.printStackTrace();
                }
                b.this.f4469b = null;
            }
        };
        try {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
            N.registerReceiver(this.f4469b, intentFilter);
        } catch (Throwable th) {
            th.printStackTrace();
            this.f4469b = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:50:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:78:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void a(Context context, DownloadInfo downloadInfo, boolean z, int i) {
        String str;
        boolean z2;
        int i2;
        String str2;
        String str3;
        boolean z3;
        boolean z4;
        g l;
        if (downloadInfo == null || !downloadInfo.isShowNotification()) {
            return;
        }
        int realStatus = downloadInfo.getRealStatus();
        if (realStatus == -5 && ("application/ttpatch".equalsIgnoreCase(downloadInfo.getMimeType()) || !downloadInfo.isDownloaded())) {
            com.ss.android.socialbase.downloader.g.a a2 = com.ss.android.socialbase.downloader.g.a.a(downloadInfo.getId());
            int a3 = a2.a("failed_resume_max_count", 0);
            double a4 = a2.a("failed_resume_max_hours", 72.0d);
            double a5 = a2.a("failed_resume_min_hours", 12.0d);
            long currentTimeMillis = System.currentTimeMillis();
            if (downloadInfo.getFailedResumeCount() < a3) {
                str2 = ", canShowNotification = ";
                str3 = "LaunchResume";
                if (currentTimeMillis - downloadInfo.getLastDownloadTime() < a4 * 3600000.0d && currentTimeMillis - downloadInfo.getLastFailedResumeTime() > a5 * 3600000.0d) {
                    z3 = true;
                    if (downloadInfo.isPauseReserveOnWifi() && z) {
                        z3 = true;
                    }
                    if (z3) {
                        boolean z5 = a2.a("failed_resume_need_wifi", 1) == 1;
                        boolean z6 = a2.a("failed_resume_need_wait_wifi", 0) == 1;
                        if (z || !z5 || !z6) {
                            z4 = true;
                            c.a(downloadInfo, true, z5);
                            downloadInfo.setLastFailedResumeTime(currentTimeMillis);
                            downloadInfo.setFailedResumeCount(downloadInfo.getFailedResumeCount() + 1);
                            downloadInfo.updateSpData();
                            if (downloadInfo.isPauseReserveOnWifi() && z) {
                                downloadInfo.setDownloadFromReserveWifi(true);
                                r m = d.j().m();
                                if (m != null) {
                                    m.a(downloadInfo, 5, i);
                                }
                            }
                            com.ss.android.socialbase.downloader.c.a.c(str3, "launchResume, name = " + downloadInfo.getTitle() + str2 + z3 + ", downloadResumed = " + z4);
                            l = d.j().l();
                            if (l == null) {
                                return;
                            }
                            l.a(downloadInfo, z4);
                            return;
                        }
                        if (this.f4468a == null) {
                            this.f4468a = new ArrayList();
                        }
                        int id = downloadInfo.getId();
                        if (!this.f4468a.contains(Integer.valueOf(id))) {
                            this.f4468a.add(Integer.valueOf(id));
                        }
                        downloadInfo.setOnlyWifi(true);
                        com.ss.android.socialbase.downloader.impls.r.a().a(downloadInfo);
                    }
                    z4 = false;
                    com.ss.android.socialbase.downloader.c.a.c(str3, "launchResume, name = " + downloadInfo.getTitle() + str2 + z3 + ", downloadResumed = " + z4);
                    l = d.j().l();
                    if (l == null) {
                    }
                }
            } else {
                str2 = ", canShowNotification = ";
                str3 = "LaunchResume";
            }
            z3 = false;
            if (downloadInfo.isPauseReserveOnWifi()) {
                z3 = true;
            }
            if (z3) {
            }
            z4 = false;
            com.ss.android.socialbase.downloader.c.a.c(str3, "launchResume, name = " + downloadInfo.getTitle() + str2 + z3 + ", downloadResumed = " + z4);
            l = d.j().l();
            if (l == null) {
            }
        } else if (realStatus != -3 || !a(downloadInfo)) {
            if (realStatus != -2) {
                return;
            }
            if (!downloadInfo.isPauseReserveOnWifi()) {
                a(downloadInfo, context);
            } else if (z) {
                c.a(downloadInfo, true, true);
                downloadInfo.updateSpData();
                downloadInfo.setDownloadFromReserveWifi(true);
                g l2 = d.j().l();
                if (l2 != null) {
                    l2.a(downloadInfo, true);
                }
                r m2 = d.j().m();
                if (m2 == null) {
                    return;
                }
                m2.a(downloadInfo, 5, i);
            } else {
                if (this.f4468a == null) {
                    this.f4468a = new ArrayList();
                }
                int id2 = downloadInfo.getId();
                if (!this.f4468a.contains(Integer.valueOf(id2))) {
                    this.f4468a.add(Integer.valueOf(id2));
                }
                com.ss.android.socialbase.downloader.impls.r.a().a(downloadInfo);
                a(downloadInfo, context);
            }
        } else {
            com.ss.android.socialbase.downloader.g.a a6 = com.ss.android.socialbase.downloader.g.a.a(downloadInfo.getId());
            if (c.a(context, downloadInfo)) {
                return;
            }
            int a7 = a6.a("uninstall_resume_max_count", 0);
            double a8 = a6.a("uninstall_resume_max_hours", 72.0d);
            double a9 = a6.a("uninstall_resume_min_hours", 12.0d);
            long currentTimeMillis2 = System.currentTimeMillis();
            if (downloadInfo.getUninstallResumeCount() < a7) {
                str = "LaunchResume";
                if (currentTimeMillis2 - downloadInfo.getLastDownloadTime() < a8 * 3600000.0d && currentTimeMillis2 - downloadInfo.getLastUninstallResumeTime() > a9 * 3600000.0d) {
                    z2 = true;
                    com.ss.android.socialbase.downloader.c.a.c(str, "uninstallResume, name = " + downloadInfo.getTitle() + ", canShowNotification = " + z2);
                    if (z2) {
                        return;
                    }
                    com.ss.android.socialbase.downloader.notification.a e = com.ss.android.socialbase.downloader.notification.b.a().e(downloadInfo.getId());
                    if (e == null) {
                        i2 = 1;
                        com.ss.android.socialbase.appdownloader.e.a aVar = new com.ss.android.socialbase.appdownloader.e.a(context, downloadInfo.getId(), downloadInfo.getTitle(), downloadInfo.getSavePath(), downloadInfo.getName(), downloadInfo.getExtra());
                        com.ss.android.socialbase.downloader.notification.b.a().a(aVar);
                        e = aVar;
                    } else {
                        i2 = 1;
                        e.a(downloadInfo);
                    }
                    e.b(downloadInfo.getTotalBytes());
                    e.a(downloadInfo.getTotalBytes());
                    e.a(downloadInfo.getStatus(), null, false, false);
                    downloadInfo.setLastUninstallResumeTime(currentTimeMillis2);
                    downloadInfo.setUninstallResumeCount(downloadInfo.getUninstallResumeCount() + i2);
                    downloadInfo.updateSpData();
                    return;
                }
            } else {
                str = "LaunchResume";
            }
            z2 = false;
            com.ss.android.socialbase.downloader.c.a.c(str, "uninstallResume, name = " + downloadInfo.getTitle() + ", canShowNotification = " + z2);
            if (z2) {
            }
        }
    }

    private void a(DownloadInfo downloadInfo, Context context) {
        com.ss.android.socialbase.downloader.g.a a2 = com.ss.android.socialbase.downloader.g.a.a(downloadInfo.getId());
        int a3 = a2.a("paused_resume_max_count", 0);
        double a4 = a2.a("paused_resume_max_hours", 72.0d);
        int pausedResumeCount = downloadInfo.getPausedResumeCount();
        if (pausedResumeCount < a3 && ((double) (System.currentTimeMillis() - downloadInfo.getLastDownloadTime())) < a4 * 3600000.0d) {
            com.ss.android.socialbase.downloader.notification.a e = com.ss.android.socialbase.downloader.notification.b.a().e(downloadInfo.getId());
            if (e == null) {
                e = new com.ss.android.socialbase.appdownloader.e.a(context, downloadInfo.getId(), downloadInfo.getTitle(), downloadInfo.getSavePath(), downloadInfo.getName(), downloadInfo.getExtra());
                com.ss.android.socialbase.downloader.notification.b.a().a(e);
            } else {
                e.a(downloadInfo);
            }
            e.b(downloadInfo.getTotalBytes());
            e.a(downloadInfo.getCurBytes());
            e.a(downloadInfo.getStatus(), null, false, false);
            downloadInfo.setPausedResumeCount(pausedResumeCount + 1);
            downloadInfo.updateSpData();
        }
    }

    private boolean a(DownloadInfo downloadInfo) {
        if (com.ss.android.socialbase.downloader.g.a.a(downloadInfo.getId()).b("uninstall_can_not_resume_for_force_task", false)) {
            return f.a(downloadInfo, false, downloadInfo.getMd5());
        }
        return downloadInfo.isDownloaded();
    }
}
