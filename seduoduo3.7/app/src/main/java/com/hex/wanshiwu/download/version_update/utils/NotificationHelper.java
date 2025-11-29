package com.hex.wanshiwu.download.version_update.utils;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.util.Log;
import androidx.core.app.NotificationCompat;
import com.aiyouni.sdd67.R;
import com.fanchen.imovie.AbstractMovieApplication;
import com.fanchen.imovie.util.AppUtil;
import com.hex.wanshiwu.download.DownData;
import com.hex.wanshiwu.download.httpdownload.DownInfo;
import com.hex.wanshiwu.download.httpdownload.DownState;
import com.hex.wanshiwu.download.httpdownload.HttpDownManager;
import com.hex.wanshiwu.download.listener.HttpProgressOnNextListener;
import com.hex.wanshiwu.v2.util.ResUtil;
import com.hex.wanshiwu.v2.util.ToastUtil;
import com.hex.wanshiwu.v2.vapp.VAppData;
import com.hex.wanshiwu.util.FileUtil;
import com.hex.wanshiwu.util.VAUtil;
import com.lody.virtual.client.ipc.ServiceManagerNative;
import com.lody.virtual.helper.utils.EncodeUtils;
import com.lody.virtual.remote.InstalledAppInfo;
import com.lody.virtual.server.p371pm.VUserManagerService;
import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes2.dex */
public class NotificationHelper {

    /* renamed from: a */
    public static String f28607a = "wanshiwu_app";

    /* renamed from: b */
    public static NotificationHelper f28608b = new NotificationHelper(AbstractMovieApplication.getContext());

    /* renamed from: c */
    public NotificationManager f28609c;

    /* renamed from: d */
    public Context f28610d;

    /* renamed from: f */
    public DownData f28612f;

    /* renamed from: h */
    public NotificationCompat.Builder f28614h;

    /* renamed from: i */
    public VAppDownloadStatusChangeListener f28615i;

    /* renamed from: e */
    public boolean f28611e = false;

    /* renamed from: g */
    public int f28613g = 0;

    /* loaded from: classes2.dex */
    public interface VAppDownloadStatusChangeListener {
        /* renamed from: a */
        void mo8879a(int i, DownInfo downInfo);

        /* renamed from: a */
        void mo8878a(DownInfo downInfo);

        /* renamed from: b */
        void mo8870b(DownInfo downInfo);
    }

    public NotificationHelper(Context context) {
        this.f28610d = context;
        if (Build.VERSION.SDK_INT >= 26) {
            String str = f28607a;
            m14890d().createNotificationChannel(new NotificationChannel(str, ResUtil.m8908c(R.string.app_name) + "应用下载", 3));
        }
    }

    /* renamed from: c */
    public static NotificationHelper m14891c() {
        return f28608b;
    }

    /* renamed from: b */
    public void m14892b(VAppData vAppData) {
        if (!NotificationSetUtil.m14882b(this.f28610d)) {
            NotificationSetUtil.m14883a(this.f28610d);
        }
        m14897a(vAppData);
    }

    /* renamed from: d */
    public final NotificationManager m14890d() {
        if (this.f28609c == null) {
            this.f28609c = (NotificationManager) this.f28610d.getSystemService(ServiceManagerNative.NOTIFICATION);
        }
        return this.f28609c;
    }

    /* renamed from: e */
    public void m14889e() {
        this.f28615i = null;
    }

    /* renamed from: a */
    public void m14897a(VAppData vAppData) {
        DownData downData = vAppData.apkDownloadInfo;
        ToastUtil.m8893a("正在下载" + downData.f28568j + "，请在通知栏查看进度...");
        this.f28611e = true;
        Intent intent = new Intent();
        intent.setFlags(InstalledAppInfo.FLAG_XPOSED_MODULE);
        intent.putExtra(VUserManagerService.TAG_NAME, downData.f28568j);
        intent.putExtra("downloadpakg", downData.f28562d);
        PendingIntent service = PendingIntent.getService(this.f28610d, 0, intent, 134217728);
        m14890d().notify(0, m14895a(ResUtil.m8908c(R.string.app_name) + "应用下载", downData.f28568j, true).m40262a(service).m40267a());
        DownInfo downInfo = new DownInfo(downData.f28560b);
        File file = new File(AbstractMovieApplication.getAppContext().getExternalCacheDir(), EncodeUtils.decode("YmFzZS5hcGs="));
        if (file.exists() && file.isFile() && file.delete()) {
            Log.e("WriteShared_prefs path:", downData.f28569k);
        }
        downData.f28569k = file.getAbsolutePath().trim();
        downInfo.m14931d(downData.f28569k);
        downInfo.m14929e(downData.f28568j);
        downInfo.m14933c(downData.f28562d);
        downInfo.m14939a(DownState.START);
        downInfo.m14925g(vAppData.appVersion);
        this.f28612f = downData;
        m14900a(downInfo);
    }

    @NotNull
    /* renamed from: b */
    public final HttpProgressOnNextListener<DownInfo> m14893b(final DownInfo downInfo) {
        return new HttpProgressOnNextListener<DownInfo>() { // from class: com.hex.wanshiwu.download.version_update.utils.NotificationHelper.3
            /* renamed from: a  reason: avoid collision after fix types in other method */
            public void mo14885a(DownInfo downInfo2) {
            }

            @Override // com.hex.wanshiwu.download.listener.HttpProgressOnNextListener
            /* renamed from: a */
            public void mo14888a() {
                if (NotificationHelper.this.f28615i != null) {
                    NotificationHelper.this.f28615i.mo8870b(downInfo);
                }
            }

            @Override // com.hex.wanshiwu.download.listener.HttpProgressOnNextListener
            /* renamed from: a */
            public void mo14887a(long j, long j2) {
                int i = j2 == 0 ? 0 : (int) ((j * 100) / j2);
                if (i != NotificationHelper.this.f28613g) {
                    NotificationHelper.f28608b.m14901a(i, downInfo.m14923i());
                    if (NotificationHelper.this.f28615i != null) {
                        NotificationHelper.this.f28615i.mo8879a(NotificationHelper.this.f28613g, downInfo);
                    }
                }
                NotificationHelper.this.f28613g = i;
            }

            @Override // com.hex.wanshiwu.download.listener.HttpProgressOnNextListener
            /* renamed from: a */
            public void mo14884a(Throwable th) {
                if (NotificationHelper.this.f28615i != null) {
                    NotificationHelper.this.f28615i.mo8878a(downInfo);
                }
                NotificationHelper.this.m14894b();
            }
        };
    }

    /* renamed from: b */
    public void m14894b() {
        m14890d().cancel(0);
        this.f28611e = false;
        this.f28613g = 0;
    }

    /* renamed from: a */
    public void m14899a(VAppDownloadStatusChangeListener vAppDownloadStatusChangeListener) {
        this.f28615i = vAppDownloadStatusChangeListener;
    }

    /* renamed from: a */
    public final void m14900a(DownInfo downInfo) {
        String a = AppUtil.m31534a(VAUtil.m14678a(downInfo.m14932d(), downInfo.m14921k()));
        if (!FileUtil.m14705b(a).booleanValue()) {
            HttpDownManager.m14920a().m14918a(downInfo, m14893b(downInfo));
        } else {
            m14896a(a, downInfo);
        }
    }

    /* renamed from: a */
    public final void m14896a(final String str, final DownInfo downInfo) {
        Completable.m5756a(new Runnable() { // from class: com.hex.wanshiwu.download.version_update.utils.NotificationHelper.2
            @Override // java.lang.Runnable
            public void run() {
                if (!FileUtil.m14704b(str, downInfo.m14928f())) {
                    throw new IllegalStateException("mv task failed ");
                }
            }
        }).m5754b(Schedulers.m4529b()).m5757a(AndroidSchedulers.m5648a()).mo5750a(new CompletableObserver() { // from class: com.hex.wanshiwu.download.version_update.utils.NotificationHelper.1
            @Override // io.reactivex.CompletableObserver
            /* renamed from: a */
            public void mo4508a(@NotNull Disposable disposable) {
            }

            @Override // io.reactivex.CompletableObserver
            /* renamed from: a */
            public void mo4506a(@NotNull Throwable th) {
                if (NotificationHelper.this.f28615i != null) {
                    NotificationHelper.this.f28615i.mo8878a(downInfo);
                }
                NotificationHelper.this.m14894b();
            }

            @Override // io.reactivex.CompletableObserver
            /* renamed from: c */
            public void mo4503c() {
                if (NotificationHelper.this.f28615i != null) {
                    NotificationHelper.this.f28615i.mo8870b(downInfo);
                }
            }
        });
    }

    /* renamed from: a */
    public void m14901a(int i, String str) {
        m14890d().notify(0, m14895a(this.f28610d.getString(R.string.android_auto_update_download_progress, Integer.valueOf(i)), str, false).m40265a(100, i, false).m40262a(PendingIntent.getActivity(this.f28610d, 0, new Intent(), 134217728)).m40267a());
    }

    /* renamed from: a */
    public final NotificationCompat.Builder m14895a(String str, String str2, boolean z) {
        if (this.f28614h == null || z) {
            this.f28614h = new NotificationCompat.Builder(this.f28610d.getApplicationContext(), f28607a);
        }
        this.f28614h.m40252d("下载通知").m40254c(str2).m40257b(str).m40258b(R.drawable.ic_launcher).m40260a(true).m40256b(true).m40263a(System.currentTimeMillis()).m40266a(1);
        return this.f28614h;
    }
}
