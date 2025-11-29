package com.ss.android.downloadlib.addownload;

import android.content.Context;
import android.os.Environment;
import android.os.Message;
import android.text.TextUtils;
import com.ss.android.download.api.config.s;
import com.ss.android.download.api.download.DownloadStatusChangeListener;
import com.ss.android.download.api.model.DownloadShortInfo;
import com.ss.android.downloadad.api.constant.AdBaseConstants;
import com.ss.android.downloadlib.g.j;
import com.ss.android.downloadlib.g.m;
import com.ss.android.socialbase.downloader.depend.IDownloadListener;
import com.ss.android.socialbase.downloader.downloader.Downloader;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import java.io.File;
import java.lang.ref.SoftReference;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: DownloadHelper.java */
/* loaded from: classes6.dex */
public class g implements m.a {

    /* renamed from: a  reason: collision with root package name */
    private long f4290a;

    /* renamed from: b  reason: collision with root package name */
    private com.ss.android.downloadlib.addownload.b.e f4291b;
    private boolean c = false;
    private e d;
    private b e;

    /* compiled from: DownloadHelper.java */
    /* loaded from: classes6.dex */
    public interface b {
        void a(DownloadInfo downloadInfo);
    }

    @Override // com.ss.android.downloadlib.g.m.a
    public void a(Message message) {
    }

    public g(e eVar) {
        this.d = eVar;
    }

    public void a(long j) {
        this.f4290a = j;
        com.ss.android.downloadlib.addownload.b.e e = com.ss.android.downloadlib.addownload.b.f.a().e(j);
        this.f4291b = e;
        if (e.x()) {
            com.ss.android.downloadlib.e.c.a().a("setAdId ModelBox notValid");
        }
    }

    public void a(DownloadInfo downloadInfo) {
        this.c = false;
        b(downloadInfo);
    }

    public void b(DownloadInfo downloadInfo) {
        b bVar = this.e;
        if (bVar != null) {
            bVar.a(downloadInfo);
            this.e = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean a(Context context, int i, boolean z) {
        if (com.ss.android.downloadlib.g.l.a(this.f4291b.f4202b)) {
            com.ss.android.downloadad.api.a.b d = com.ss.android.downloadlib.addownload.b.f.a().d(this.f4291b.f4201a);
            if (d != null) {
                com.ss.android.socialbase.downloader.notification.b.a().f(d.s());
            }
            return com.ss.android.downloadlib.b.a.a(this.f4291b);
        } else if (a(i) && !TextUtils.isEmpty(this.f4291b.f4202b.getPackageName()) && j.i().optInt("disable_market") != 1) {
            if (com.ss.android.downloadlib.b.a.a(this.f4291b, i)) {
                return true;
            }
            return this.d.i() && this.d.d(true);
        } else if (!z || this.f4291b.d.getDownloadMode() != 4 || this.d.e()) {
            return false;
        } else {
            this.d.c(true);
            return true;
        }
    }

    private boolean a(int i) {
        if (this.f4291b.d.getDownloadMode() == 2 && i == 2) {
            return true;
        }
        return this.f4291b.d.getDownloadMode() == 2 && i == 1 && j.i().optInt("disable_lp_if_market", 0) == 1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean a(boolean z) {
        return !z && this.f4291b.d.getDownloadMode() == 1;
    }

    private boolean c() {
        return d() && e();
    }

    private boolean d() {
        return this.f4291b.f4202b != null && !TextUtils.isEmpty(this.f4291b.f4202b.getPackageName()) && !TextUtils.isEmpty(this.f4291b.f4202b.getDownloadUrl());
    }

    private boolean e() {
        return this.f4291b.d.isAddToDownloadManage();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(final s sVar) {
        if (!TextUtils.isEmpty(this.f4291b.f4202b.getFilePath())) {
            String filePath = this.f4291b.f4202b.getFilePath();
            if (filePath.startsWith(Environment.getDataDirectory().getAbsolutePath())) {
                sVar.a();
                return;
            }
            try {
                if (filePath.startsWith(j.getContext().getExternalCacheDir().getParent())) {
                    sVar.a();
                    return;
                }
            } catch (Exception unused) {
            }
        }
        b(new s() { // from class: com.ss.android.downloadlib.addownload.g.1
            @Override // com.ss.android.download.api.config.s
            public void a() {
                sVar.a();
            }

            @Override // com.ss.android.download.api.config.s
            public void a(String str) {
                j.c().a(1, j.getContext(), g.this.f4291b.f4202b, "您已禁止使用存储权限，请授权后再下载", null, 1);
                com.ss.android.downloadlib.d.a.a().b(g.this.f4290a, 1);
                sVar.a(str);
            }
        });
    }

    private void b(final s sVar) {
        if (!com.ss.android.downloadlib.g.j.b("android.permission.WRITE_EXTERNAL_STORAGE")) {
            com.ss.android.downloadlib.g.j.a(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, new j.a() { // from class: com.ss.android.downloadlib.addownload.g.2
                @Override // com.ss.android.downloadlib.g.j.a
                public void a() {
                    s sVar2 = sVar;
                    if (sVar2 != null) {
                        sVar2.a();
                    }
                }

                @Override // com.ss.android.downloadlib.g.j.a
                public void a(String str) {
                    s sVar2 = sVar;
                    if (sVar2 != null) {
                        sVar2.a(str);
                    }
                }
            });
        } else if (sVar == null) {
        } else {
            sVar.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(Message message, DownloadShortInfo downloadShortInfo, Map<Integer, Object> map) {
        b bVar;
        if (message == null || message.what != 3) {
            return;
        }
        DownloadInfo downloadInfo = (DownloadInfo) message.obj;
        int i = 0;
        if (message.arg1 != 1 && message.arg1 != 6 && message.arg1 == 2) {
            if (downloadInfo.getIsFirstDownload()) {
                com.ss.android.downloadlib.f.a().a(this.f4291b.f4202b, this.f4291b.d, this.f4291b.c);
                downloadInfo.setFirstDownload(false);
            }
            com.ss.android.downloadlib.d.a.a().a(downloadInfo);
        }
        downloadShortInfo.updateFromNewDownloadInfo(downloadInfo);
        i.a(downloadShortInfo);
        int a2 = com.ss.android.socialbase.appdownloader.c.a(downloadInfo.getStatus());
        long totalBytes = downloadInfo.getTotalBytes();
        int i2 = (totalBytes > 0L ? 1 : (totalBytes == 0L ? 0 : -1));
        if (i2 > 0) {
            i = (int) ((downloadInfo.getCurBytes() * 100) / totalBytes);
        }
        if ((i2 > 0 || com.ss.android.socialbase.downloader.g.a.c().a("fix_click_start")) && (bVar = this.e) != null) {
            bVar.a(downloadInfo);
            this.e = null;
        }
        for (DownloadStatusChangeListener downloadStatusChangeListener : a(map)) {
            if (a2 != 1) {
                if (a2 == 2) {
                    downloadStatusChangeListener.onDownloadPaused(downloadShortInfo, i.a(downloadInfo.getId(), i));
                } else if (a2 == 3) {
                    if (downloadInfo.getStatus() == -4) {
                        downloadStatusChangeListener.onIdle();
                    } else if (downloadInfo.getStatus() == -1) {
                        downloadStatusChangeListener.onDownloadFailed(downloadShortInfo);
                    } else if (downloadInfo.getStatus() == -3) {
                        if (com.ss.android.downloadlib.g.l.a(this.f4291b.f4202b)) {
                            downloadStatusChangeListener.onInstalled(downloadShortInfo);
                        } else {
                            downloadStatusChangeListener.onDownloadFinished(downloadShortInfo);
                        }
                    }
                }
            } else if (downloadInfo.getStatus() != 11) {
                downloadStatusChangeListener.onDownloadActive(downloadShortInfo, i.a(downloadInfo.getId(), i));
            } else {
                for (com.ss.android.download.api.download.a aVar : b(map)) {
                    aVar.a(downloadInfo);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void c(DownloadInfo downloadInfo) {
        if (!h.a(this.f4291b.f4202b) || this.c) {
            return;
        }
        com.ss.android.downloadlib.d.a.a().a("file_status", (downloadInfo == null || !com.ss.android.downloadlib.g.l.b(downloadInfo.getTargetFilePath())) ? 2 : 1, this.f4291b);
        this.c = true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a() {
        if (this.e == null) {
            this.e = new b() { // from class: com.ss.android.downloadlib.addownload.g.3
                @Override // com.ss.android.downloadlib.addownload.g.b
                public void a(DownloadInfo downloadInfo) {
                    com.ss.android.downloadlib.d.a.a().a(g.this.f4290a, 2, downloadInfo);
                }
            };
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean d(DownloadInfo downloadInfo) {
        return f() || e(downloadInfo);
    }

    private boolean e(DownloadInfo downloadInfo) {
        return !com.ss.android.downloadlib.g.l.a(this.f4291b.f4202b) && f(downloadInfo);
    }

    private boolean f() {
        return com.ss.android.downloadlib.g.l.a(this.f4291b.f4202b) && h.a(this.f4291b.d.getLinkMode());
    }

    private boolean f(DownloadInfo downloadInfo) {
        return downloadInfo != null && downloadInfo.getStatus() == -3 && com.ss.android.socialbase.downloader.i.f.d(downloadInfo.getSavePath(), downloadInfo.getName());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int a(Context context, IDownloadListener iDownloadListener) {
        if (context == null) {
            return 0;
        }
        Map<String, String> headers = this.f4291b.f4202b.getHeaders();
        ArrayList arrayList = new ArrayList();
        if (headers != null) {
            for (Map.Entry<String, String> entry : headers.entrySet()) {
                if (entry != null) {
                    arrayList.add(new com.ss.android.socialbase.downloader.model.c(entry.getKey(), entry.getValue()));
                }
            }
        }
        String a2 = com.ss.android.downloadlib.g.d.a(String.valueOf(this.f4291b.f4202b.getId()), this.f4291b.f4202b.getNotificationJumpUrl(), this.f4291b.f4202b.isShowToast(), String.valueOf(this.f4291b.f4202b.getModelType()));
        com.ss.android.socialbase.downloader.g.a b2 = com.ss.android.downloadlib.g.e.b(this.f4291b.f4202b);
        JSONObject a3 = com.ss.android.downloadlib.g.e.a(this.f4291b.f4202b);
        if (!this.f4291b.d.enableAH()) {
            a3 = com.ss.android.downloadlib.g.l.a(a3);
            com.ss.android.downloadlib.g.l.a(a3, "ah_plans", new JSONArray());
        }
        int executorGroup = this.f4291b.f4202b.getExecutorGroup();
        if (this.f4291b.f4202b.isAd() || h.b(this.f4291b.f4202b)) {
            executorGroup = 4;
        }
        String a4 = a(b2);
        DownloadInfo downloadInfo = Downloader.getInstance(j.getContext()).getDownloadInfo(com.ss.android.socialbase.downloader.downloader.c.a(this.f4291b.f4202b.getDownloadUrl(), a4));
        if (downloadInfo != null && 3 == this.f4291b.f4202b.getModelType()) {
            downloadInfo.setFirstDownload(true);
        }
        com.ss.android.socialbase.appdownloader.f o = new com.ss.android.socialbase.appdownloader.f(context, this.f4291b.f4202b.getDownloadUrl()).b(this.f4291b.f4202b.getBackupUrls()).a(this.f4291b.f4202b.getName()).d(a2).a(arrayList).a(this.f4291b.f4202b.isShowNotification()).c(this.f4291b.f4202b.isNeedWifi()).b(this.f4291b.f4202b.getFileName()).c(a4).j(this.f4291b.f4202b.getAppIcon()).g(this.f4291b.f4202b.getMd5()).i(this.f4291b.f4202b.getSdkMonitorScene()).a(this.f4291b.f4202b.getExpectFileLength()).a(iDownloadListener).l(this.f4291b.f4202b.needIndependentProcess() || b2.a("need_independent_process", 0) == 1).a(this.f4291b.f4202b.getDownloadFileUriProvider()).b(this.f4291b.f4202b.autoInstallWithoutNotification()).f(this.f4291b.f4202b.getPackageName()).d(1000).e(100).a(a3).i(true).j(true).b(b2.a("retry_count", 5)).c(b2.a("backup_url_retry_count", 0)).j(true).m(b2.a("need_head_connection", 0) == 1).d(b2.a("need_https_to_http_retry", 0) == 1).h(b2.a("need_chunk_downgrade_retry", 1) == 1).g(b2.a("need_retry_delay", 0) == 1).h(b2.c("retry_delay_time_array")).k(b2.a("need_reuse_runnable", 0) == 1).f(executorGroup).p(this.f4291b.f4202b.isAutoInstall()).o(this.f4291b.f4202b.distinctDir());
        if (!TextUtils.isEmpty(this.f4291b.f4202b.getMimeType())) {
            o.e(this.f4291b.f4202b.getMimeType());
        } else {
            o.e(AdBaseConstants.MIME_APK);
        }
        if (b2.a("notification_opt_2", 0) == 1) {
            o.a(false);
            o.b(true);
        }
        com.ss.android.downloadlib.addownload.c.a aVar = null;
        if (b2.a("clear_space_use_disk_handler", 0) == 1) {
            aVar = new com.ss.android.downloadlib.addownload.c.a();
            o.a(aVar);
        }
        int a5 = h.a(this.f4291b, c(), o);
        if (aVar != null) {
            aVar.a(a5);
        }
        return a5;
    }

    private String a(com.ss.android.socialbase.downloader.g.a aVar) {
        if (!TextUtils.isEmpty(this.f4291b.f4202b.getFilePath())) {
            return this.f4291b.f4202b.getFilePath();
        }
        DownloadInfo a2 = com.ss.android.socialbase.appdownloader.d.j().a(j.getContext(), this.f4291b.f4202b.getDownloadUrl());
        boolean b2 = com.ss.android.downloadlib.g.j.b("android.permission.WRITE_EXTERNAL_STORAGE");
        String b3 = b();
        if (a2 != null && !TextUtils.isEmpty(a2.getSavePath())) {
            String savePath = a2.getSavePath();
            if (b2 || savePath.startsWith(Environment.getDataDirectory().getAbsolutePath())) {
                return savePath;
            }
            try {
                if (!TextUtils.isEmpty(b3)) {
                    if (savePath.startsWith(b3)) {
                        return savePath;
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            Downloader.getInstance(com.ss.android.socialbase.downloader.downloader.c.N()).cancel(a2.getId());
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("ttdownloader_code", Integer.valueOf(b2 ? 1 : 2));
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        com.ss.android.downloadlib.d.a.a().a("label_external_permission", jSONObject, this.f4291b);
        String str = null;
        try {
            str = com.ss.android.socialbase.appdownloader.c.b();
        } catch (Exception unused) {
        }
        int a3 = com.ss.android.downloadlib.g.e.a(aVar);
        if (a3 != 0) {
            if (a3 == 4 || (!b2 && a3 == 2)) {
                File filesDir = j.getContext().getFilesDir();
                if (!filesDir.exists()) {
                    filesDir.mkdirs();
                }
                if (filesDir.exists()) {
                    return filesDir.getAbsolutePath();
                }
            } else if ((a3 == 3 || (!b2 && a3 == 1)) && !TextUtils.isEmpty(b3)) {
                return b3;
            }
        }
        return str;
    }

    public String b() {
        File externalFilesDir = j.getContext().getExternalFilesDir(Environment.DIRECTORY_DOWNLOADS);
        if (externalFilesDir != null) {
            if (!externalFilesDir.exists()) {
                externalFilesDir.mkdirs();
            }
            if (!externalFilesDir.exists()) {
                return null;
            }
            return externalFilesDir.getAbsolutePath();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(DownloadInfo downloadInfo, boolean z) {
        if (this.f4291b.f4202b == null || downloadInfo == null || downloadInfo.getId() == 0) {
            return;
        }
        int status = downloadInfo.getStatus();
        if (status == -1 || status == -4) {
            com.ss.android.downloadlib.d.a.a().a(this.f4290a, 2);
        } else if (h.a(this.f4291b.f4202b)) {
            com.ss.android.downloadlib.d.a.a().a(this.f4290a, 2);
        } else if (z && com.ss.android.downloadlib.d.c.a().c() && (status == -2 || status == -3)) {
            com.ss.android.downloadlib.d.a.a().a(this.f4290a, 2);
        }
        switch (status) {
            case -4:
            case -1:
                a();
                com.ss.android.downloadlib.addownload.b.f.a().a(new com.ss.android.downloadad.api.a.b(this.f4291b.f4202b, this.f4291b.c, this.f4291b.d, downloadInfo.getId()));
                return;
            case -3:
                if (com.ss.android.downloadlib.g.l.a(this.f4291b.f4202b)) {
                    com.ss.android.downloadlib.e.c.a().b("SUCCESSED isInstalledApp");
                    return;
                }
                com.ss.android.downloadlib.d.a.a().a(this.f4290a, 5, downloadInfo);
                if (!z || !com.ss.android.downloadlib.d.c.a().b() || com.ss.android.downloadlib.d.c.a().b(this.f4290a, this.f4291b.f4202b.getLogExtra())) {
                    return;
                }
                com.ss.android.downloadlib.d.a.a().a(this.f4290a, 2);
                return;
            case -2:
                com.ss.android.downloadlib.d.a.a().a(this.f4290a, 4, downloadInfo);
                if (!z || !com.ss.android.downloadlib.d.c.a().b() || com.ss.android.downloadlib.d.c.a().b(this.f4290a, this.f4291b.f4202b.getLogExtra())) {
                    return;
                }
                com.ss.android.downloadlib.d.a.a().a(this.f4290a, 2);
                return;
            case 0:
            case 6:
            default:
                return;
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 7:
            case 8:
                com.ss.android.downloadlib.d.a.a().a(this.f4290a, 3, downloadInfo);
                return;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:14:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0040  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void a(DownloadInfo downloadInfo, DownloadShortInfo downloadShortInfo, List<DownloadStatusChangeListener> list) {
        int i;
        if (list.isEmpty()) {
            return;
        }
        if (downloadInfo == null || downloadShortInfo == null) {
            for (DownloadStatusChangeListener downloadStatusChangeListener : list) {
                downloadStatusChangeListener.onIdle();
            }
            return;
        }
        int i2 = 0;
        try {
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (downloadInfo.getTotalBytes() > 0) {
            i = (int) ((downloadInfo.getCurBytes() * 100) / downloadInfo.getTotalBytes());
            if (i >= 0) {
                i2 = i;
            }
            downloadShortInfo.updateFromNewDownloadInfo(downloadInfo);
            i.a(downloadShortInfo);
            for (DownloadStatusChangeListener downloadStatusChangeListener2 : list) {
                switch (downloadInfo.getStatus()) {
                    case -4:
                    case 0:
                        if (com.ss.android.downloadlib.g.l.a(this.f4291b.f4202b)) {
                            downloadShortInfo.status = -3;
                            downloadStatusChangeListener2.onInstalled(downloadShortInfo);
                            break;
                        } else {
                            downloadStatusChangeListener2.onIdle();
                            break;
                        }
                    case -3:
                        if (com.ss.android.downloadlib.g.l.a(this.f4291b.f4202b)) {
                            downloadStatusChangeListener2.onInstalled(downloadShortInfo);
                            break;
                        } else {
                            downloadStatusChangeListener2.onDownloadFinished(downloadShortInfo);
                            break;
                        }
                    case -2:
                        downloadStatusChangeListener2.onDownloadPaused(downloadShortInfo, i.a(downloadInfo.getId(), i2));
                        break;
                    case -1:
                        downloadStatusChangeListener2.onDownloadFailed(downloadShortInfo);
                        break;
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 7:
                    case 8:
                        downloadStatusChangeListener2.onDownloadActive(downloadShortInfo, i.a(downloadInfo.getId(), i2));
                        break;
                    case 11:
                        if (downloadStatusChangeListener2 instanceof com.ss.android.download.api.download.a) {
                            ((com.ss.android.download.api.download.a) downloadStatusChangeListener2).a(downloadInfo);
                            break;
                        } else {
                            downloadStatusChangeListener2.onDownloadActive(downloadShortInfo, i.a(downloadInfo.getId(), i2));
                            break;
                        }
                }
            }
        }
        i = 0;
        if (i >= 0) {
        }
        downloadShortInfo.updateFromNewDownloadInfo(downloadInfo);
        i.a(downloadShortInfo);
        while (r9.hasNext()) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DownloadHelper.java */
    /* loaded from: classes6.dex */
    public static class a extends com.ss.android.socialbase.downloader.depend.a {

        /* renamed from: a  reason: collision with root package name */
        private m f4297a;

        /* JADX INFO: Access modifiers changed from: package-private */
        public a(m mVar) {
            this.f4297a = mVar;
        }

        @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
        public void onPrepare(DownloadInfo downloadInfo) {
            a(downloadInfo, 1);
        }

        @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
        public void onStart(DownloadInfo downloadInfo) {
            a(downloadInfo, 2);
        }

        @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
        public void onProgress(DownloadInfo downloadInfo) {
            a(downloadInfo, 4);
        }

        @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
        public void onPause(DownloadInfo downloadInfo) {
            a(downloadInfo, -2);
        }

        @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
        public void onSuccessed(DownloadInfo downloadInfo) {
            a(downloadInfo, -3);
        }

        @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
        public void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
            a(downloadInfo, -1);
        }

        @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
        public void onCanceled(DownloadInfo downloadInfo) {
            a(downloadInfo, -4);
        }

        @Override // com.ss.android.socialbase.downloader.depend.a, com.ss.android.socialbase.downloader.depend.s
        public void a(DownloadInfo downloadInfo) {
            a(downloadInfo, 11);
        }

        private void a(DownloadInfo downloadInfo, int i) {
            Message obtain = Message.obtain();
            obtain.what = 3;
            obtain.obj = downloadInfo;
            obtain.arg1 = i;
            this.f4297a.sendMessage(obtain);
        }
    }

    public static List<DownloadStatusChangeListener> a(Map<Integer, Object> map) {
        ArrayList arrayList = new ArrayList();
        if (map != null && !map.isEmpty()) {
            for (Object obj : map.values()) {
                if (obj instanceof DownloadStatusChangeListener) {
                    arrayList.add((DownloadStatusChangeListener) obj);
                } else if (obj instanceof SoftReference) {
                    SoftReference softReference = (SoftReference) obj;
                    if (softReference.get() instanceof DownloadStatusChangeListener) {
                        arrayList.add((DownloadStatusChangeListener) softReference.get());
                    }
                }
            }
        }
        return arrayList;
    }

    public static List<com.ss.android.download.api.download.a> b(Map<Integer, Object> map) {
        ArrayList arrayList = new ArrayList();
        if (map != null && !map.isEmpty()) {
            for (Object obj : map.values()) {
                if (obj instanceof com.ss.android.download.api.download.a) {
                    arrayList.add((com.ss.android.download.api.download.a) obj);
                } else if (obj instanceof SoftReference) {
                    SoftReference softReference = (SoftReference) obj;
                    if (softReference.get() instanceof com.ss.android.download.api.download.a) {
                        arrayList.add((com.ss.android.download.api.download.a) softReference.get());
                    }
                }
            }
        }
        return arrayList;
    }
}
