package com.liulishuo.filedownloader;

import android.app.Application;
import android.app.Notification;
import android.content.Context;
import com.liulishuo.filedownloader.BaseDownloadTask;
import com.liulishuo.filedownloader.event.DownloadServiceConnectChangedEvent;
import com.liulishuo.filedownloader.model.FileDownloadTaskAtom;
import com.liulishuo.filedownloader.p270c.CustomComponentHolder;
import com.liulishuo.filedownloader.p274g.FileDownloadHelper;
import com.liulishuo.filedownloader.p274g.FileDownloadLog;
import com.liulishuo.filedownloader.p274g.FileDownloadUtils;
import com.liulishuo.filedownloader.services.DownloadMgrInitialParams;
import java.io.File;
import java.util.List;

/* renamed from: com.liulishuo.filedownloader.w */
/* loaded from: classes2.dex */
public class FileDownloader {

    /* renamed from: a */
    private static final Object f27664a = new Object();

    /* renamed from: c */
    private static final Object f27665c = new Object();

    /* renamed from: b */
    private IQueuesHandler f27666b;

    /* renamed from: d */
    private ILostServiceConnectedHandler f27667d;

    /* renamed from: a */
    public static void m13377a(Context context) {
        FileDownloadHelper.m13748a(context.getApplicationContext());
    }

    /* renamed from: a */
    public static DownloadMgrInitialParams.C4849a m13378a(Application application) {
        FileDownloadHelper.m13748a(application.getApplicationContext());
        DownloadMgrInitialParams.C4849a aVar = new DownloadMgrInitialParams.C4849a();
        CustomComponentHolder.m14049a().m14046a(aVar);
        return aVar;
    }

    /* renamed from: b */
    public static void m13361b(Context context) {
        if (context != null) {
            m13377a(context);
            return;
        }
        throw new IllegalArgumentException("the provided context must not be null!");
    }

    /* renamed from: a */
    public static void m13376a(Context context, DownloadMgrInitialParams.C4849a aVar) {
        if (FileDownloadLog.f27424a) {
            FileDownloadLog.m13737c(FileDownloader.class, "init Downloader with params: %s %s", context, aVar);
        }
        if (context != null) {
            FileDownloadHelper.m13748a(context.getApplicationContext());
            CustomComponentHolder.m14049a().m14046a(aVar);
            return;
        }
        throw new IllegalArgumentException("the provided context must not be null!");
    }

    /* compiled from: FileDownloader.java */
    /* renamed from: com.liulishuo.filedownloader.w$a */
    /* loaded from: classes2.dex */
    private static final class C4857a {

        /* renamed from: a */
        private static final FileDownloader f27668a = new FileDownloader();

        private C4857a() {
        }
    }

    /* renamed from: a */
    public static FileDownloader m13383a() {
        return C4857a.f27668a;
    }

    /* renamed from: a */
    public static void m13382a(int i) {
        FileDownloadMessageStation.f27491e = i;
    }

    /* renamed from: b */
    public static void m13363b(int i) {
        if (i > 0) {
            FileDownloadMessageStation.f27492f = i;
            return;
        }
        throw new IllegalArgumentException("sub package size must more than 0");
    }

    /* renamed from: b */
    public static void m13364b() {
        m13382a(10);
    }

    /* renamed from: c */
    public static void m13359c() {
        m13382a(-1);
    }

    /* renamed from: d */
    public static boolean m13357d() {
        return FileDownloadMessageStation.m13634b();
    }

    /* renamed from: a */
    public BaseDownloadTask m13371a(String str) {
        return new DownloadTask(str);
    }

    /* renamed from: a */
    public boolean m13373a(FileDownloadListener lVar, boolean z) {
        if (lVar == null) {
            FileDownloadLog.m13736d(this, "Tasks with the listener can't start, because the listener provided is null: [null, %B]", Boolean.valueOf(z));
            return false;
        } else if (z) {
            return m13344m().mo14121b(lVar);
        } else {
            return m13344m().mo14125a(lVar);
        }
    }

    /* renamed from: a */
    public void m13374a(FileDownloadListener lVar) {
        FileDownloadTaskLauncher.m13396a().m13394a(lVar);
        for (BaseDownloadTask.AbstractC4767b bVar : FileDownloadList.m13655a().m13650a(lVar)) {
            bVar.mo13927P().mo13882i();
        }
    }

    /* renamed from: e */
    public void m13355e() {
        FileDownloadTaskLauncher.m13396a().m13393b();
        for (BaseDownloadTask.AbstractC4767b bVar : FileDownloadList.m13655a().m13642d()) {
            bVar.mo13927P().mo13882i();
        }
        if (FileDownloadServiceProxy.m13501a().mo13306e()) {
            FileDownloadServiceProxy.m13501a().mo13310c();
        } else {
            PauseAllMarker.m14136a();
        }
    }

    /* renamed from: c */
    public int m13358c(int i) {
        List<BaseDownloadTask.AbstractC4767b> d = FileDownloadList.m13655a().m13641d(i);
        if (d == null || d.isEmpty()) {
            FileDownloadLog.m13736d(this, "request pause but not exist %d", Integer.valueOf(i));
            return 0;
        }
        for (BaseDownloadTask.AbstractC4767b bVar : d) {
            bVar.mo13927P().mo13882i();
        }
        return d.size();
    }

    /* renamed from: a */
    public boolean m13379a(int i, String str) {
        m13358c(i);
        if (!FileDownloadServiceProxy.m13501a().mo13303f(i)) {
            return false;
        }
        File file = new File(FileDownloadUtils.m13685e(str));
        if (file.exists()) {
            file.delete();
        }
        File file2 = new File(str);
        if (!file2.exists()) {
            return true;
        }
        file2.delete();
        return true;
    }

    /* renamed from: f */
    public void m13353f() {
        m13355e();
        FileDownloadServiceProxy.m13501a().mo13304f();
    }

    /* renamed from: d */
    public long m13356d(int i) {
        BaseDownloadTask.AbstractC4767b b = FileDownloadList.m13655a().m13647b(i);
        if (b == null) {
            return FileDownloadServiceProxy.m13501a().mo13312b(i);
        }
        return b.mo13927P().mo13868w();
    }

    /* renamed from: e */
    public long m13354e(int i) {
        BaseDownloadTask.AbstractC4767b b = FileDownloadList.m13655a().m13647b(i);
        if (b == null) {
            return FileDownloadServiceProxy.m13501a().mo13309c(i);
        }
        return b.mo13927P().mo13865z();
    }

    /* renamed from: f */
    public byte m13352f(int i) {
        return m13362b(i, null);
    }

    /* renamed from: a */
    public byte m13369a(String str, String str2) {
        return m13362b(FileDownloadUtils.m13698b(str, str2), str2);
    }

    /* renamed from: b */
    public byte m13362b(int i, String str) {
        byte b;
        BaseDownloadTask.AbstractC4767b b2 = FileDownloadList.m13655a().m13647b(i);
        if (b2 == null) {
            b = FileDownloadServiceProxy.m13501a().mo13307d(i);
        } else {
            b = b2.mo13927P().mo13941B();
        }
        if (str == null || b != 0 || !FileDownloadUtils.m13695c(FileDownloadHelper.m13752a()) || !new File(str).exists()) {
            return b;
        }
        return (byte) -3;
    }

    /* renamed from: a */
    public int m13370a(String str, FileDownloadListener lVar) {
        return m13367a(str, FileDownloadUtils.m13699b(str), lVar);
    }

    /* renamed from: a */
    public int m13367a(String str, String str2, FileDownloadListener lVar) {
        return m13380a(FileDownloadUtils.m13698b(str, str2), lVar);
    }

    /* renamed from: a */
    public int m13380a(int i, FileDownloadListener lVar) {
        BaseDownloadTask.AbstractC4767b b = FileDownloadList.m13655a().m13647b(i);
        if (b == null) {
            return 0;
        }
        b.mo13927P().mo13911a(lVar);
        return b.mo13927P().mo13880k();
    }

    /* renamed from: g */
    public void m13351g() {
        if (!m13347j()) {
            FileDownloadServiceProxy.m13501a().mo13317a(FileDownloadHelper.m13752a());
        }
    }

    /* renamed from: a */
    public void m13372a(Runnable runnable) {
        if (m13347j()) {
            runnable.run();
        } else {
            FileDownloadServiceProxy.m13501a().mo13316a(FileDownloadHelper.m13752a(), runnable);
        }
    }

    /* renamed from: h */
    public void m13349h() {
        if (m13347j()) {
            FileDownloadServiceProxy.m13501a().mo13311b(FileDownloadHelper.m13752a());
        }
    }

    /* renamed from: i */
    public boolean m13348i() {
        if (!m13347j() || !FileDownloadList.m13655a().m13648b() || !FileDownloadServiceProxy.m13501a().mo13308d()) {
            return false;
        }
        m13349h();
        return true;
    }

    /* renamed from: j */
    public boolean m13347j() {
        return FileDownloadServiceProxy.m13501a().mo13306e();
    }

    /* renamed from: a */
    public void m13375a(FileDownloadConnectListener fVar) {
        FileDownloadEventPool.m13771a().mo13785a(DownloadServiceConnectChangedEvent.f27399a, fVar);
    }

    /* renamed from: b */
    public void m13360b(FileDownloadConnectListener fVar) {
        FileDownloadEventPool.m13771a().mo13783b(DownloadServiceConnectChangedEvent.f27399a, fVar);
    }

    /* renamed from: a */
    public void m13381a(int i, Notification notification) {
        FileDownloadServiceProxy.m13501a().mo13318a(i, notification);
    }

    /* renamed from: a */
    public void m13365a(boolean z) {
        FileDownloadServiceProxy.m13501a().mo13313a(z);
    }

    /* renamed from: a */
    public boolean m13368a(String str, String str2, long j) {
        FileDownloadLog.m13736d(this, "If you invoked this method, please remove it directly feel free, it doesn't need any longer", new Object[0]);
        return true;
    }

    /* renamed from: a */
    public boolean m13366a(List<FileDownloadTaskAtom> list) {
        FileDownloadLog.m13736d(this, "If you invoked this method, please remove it directly feel free, it doesn't need any longer", new Object[0]);
        return true;
    }

    /* renamed from: g */
    public boolean m13350g(int i) {
        if (FileDownloadList.m13655a().m13648b()) {
            return FileDownloadServiceProxy.m13501a().mo13305e(i);
        }
        FileDownloadLog.m13736d(this, "Can't change the max network thread count, because there are actively executing tasks in FileDownloader, please try again after all actively executing tasks are completed or invoking FileDownloader#pauseAll directly.", new Object[0]);
        return false;
    }

    /* renamed from: k */
    public FileDownloadLine m13346k() {
        return new FileDownloadLine();
    }

    /* renamed from: l */
    public FileDownloadLineAsync m13345l() {
        return new FileDownloadLineAsync();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: m */
    public IQueuesHandler m13344m() {
        if (this.f27666b == null) {
            synchronized (f27664a) {
                if (this.f27666b == null) {
                    this.f27666b = new QueuesHandler();
                }
            }
        }
        return this.f27666b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: n */
    public ILostServiceConnectedHandler m13343n() {
        if (this.f27667d == null) {
            synchronized (f27665c) {
                if (this.f27667d == null) {
                    this.f27667d = new LostServiceConnectedHandler();
                    m13375a((FileDownloadConnectListener) this.f27667d);
                }
            }
        }
        return this.f27667d;
    }
}
