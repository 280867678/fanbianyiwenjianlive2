package com.liulishuo.filedownloader;

import android.app.Application;
import android.app.Notification;
import android.content.Context;
import com.liulishuo.filedownloader.BaseDownloadTask;
import com.liulishuo.filedownloader.event.DownloadServiceConnectChangedEvent;
import com.liulishuo.filedownloader.model.FileDownloadTaskAtom;
import com.liulishuo.filedownloader.p246c.CustomComponentHolder;
import com.liulishuo.filedownloader.p250g.FileDownloadHelper;
import com.liulishuo.filedownloader.p250g.FileDownloadLog;
import com.liulishuo.filedownloader.p250g.FileDownloadUtils;
import com.liulishuo.filedownloader.services.DownloadMgrInitialParams;
import java.io.File;
import java.util.List;

/* renamed from: com.liulishuo.filedownloader.w */
/* loaded from: classes2.dex */
public class FileDownloader {

    /* renamed from: a */
    private static final Object f25480a = new Object();

    /* renamed from: c */
    private static final Object f25481c = new Object();

    /* renamed from: b */
    private IQueuesHandler f25482b;

    /* renamed from: d */
    private ILostServiceConnectedHandler f25483d;

    /* renamed from: a */
    public static void m10975a(Context context) {
        FileDownloadHelper.m11346a(context.getApplicationContext());
    }

    /* renamed from: a */
    public static DownloadMgrInitialParams.C4460a m10976a(Application application) {
        FileDownloadHelper.m11346a(application.getApplicationContext());
        DownloadMgrInitialParams.C4460a aVar = new DownloadMgrInitialParams.C4460a();
        CustomComponentHolder.m11647a().m11644a(aVar);
        return aVar;
    }

    /* renamed from: b */
    public static void m10959b(Context context) {
        if (context != null) {
            m10975a(context);
            return;
        }
        throw new IllegalArgumentException("the provided context must not be null!");
    }

    /* renamed from: a */
    public static void m10974a(Context context, DownloadMgrInitialParams.C4460a aVar) {
        if (FileDownloadLog.f25240a) {
            FileDownloadLog.m11335c(FileDownloader.class, "init Downloader with params: %s %s", context, aVar);
        }
        if (context != null) {
            FileDownloadHelper.m11346a(context.getApplicationContext());
            CustomComponentHolder.m11647a().m11644a(aVar);
            return;
        }
        throw new IllegalArgumentException("the provided context must not be null!");
    }

    /* compiled from: FileDownloader.java */
    /* renamed from: com.liulishuo.filedownloader.w$a */
    /* loaded from: classes2.dex */
    private static final class C4468a {

        /* renamed from: a */
        private static final FileDownloader f25484a = new FileDownloader();

        private C4468a() {
        }
    }

    /* renamed from: a */
    public static FileDownloader m10981a() {
        return C4468a.f25484a;
    }

    /* renamed from: a */
    public static void m10980a(int i) {
        FileDownloadMessageStation.f25307e = i;
    }

    /* renamed from: b */
    public static void m10961b(int i) {
        if (i > 0) {
            FileDownloadMessageStation.f25308f = i;
            return;
        }
        throw new IllegalArgumentException("sub package size must more than 0");
    }

    /* renamed from: b */
    public static void m10962b() {
        m10980a(10);
    }

    /* renamed from: c */
    public static void m10957c() {
        m10980a(-1);
    }

    /* renamed from: d */
    public static boolean m10955d() {
        return FileDownloadMessageStation.m11232b();
    }

    /* renamed from: a */
    public BaseDownloadTask m10969a(String str) {
        return new DownloadTask(str);
    }

    /* renamed from: a */
    public boolean m10971a(FileDownloadListener lVar, boolean z) {
        if (lVar == null) {
            FileDownloadLog.m11334d(this, "Tasks with the listener can't start, because the listener provided is null: [null, %B]", Boolean.valueOf(z));
            return false;
        } else if (z) {
            return m10942m().mo11719b(lVar);
        } else {
            return m10942m().mo11723a(lVar);
        }
    }

    /* renamed from: a */
    public void m10972a(FileDownloadListener lVar) {
        FileDownloadTaskLauncher.m10994a().m10992a(lVar);
        for (BaseDownloadTask.AbstractC4378b bVar : FileDownloadList.m11253a().m11248a(lVar)) {
            bVar.mo11525P().mo11480i();
        }
    }

    /* renamed from: e */
    public void m10953e() {
        FileDownloadTaskLauncher.m10994a().m10991b();
        for (BaseDownloadTask.AbstractC4378b bVar : FileDownloadList.m11253a().m11240d()) {
            bVar.mo11525P().mo11480i();
        }
        if (FileDownloadServiceProxy.m11099a().mo10904e()) {
            FileDownloadServiceProxy.m11099a().mo10908c();
        } else {
            PauseAllMarker.m11734a();
        }
    }

    /* renamed from: c */
    public int m10956c(int i) {
        List<BaseDownloadTask.AbstractC4378b> d = FileDownloadList.m11253a().m11239d(i);
        if (d == null || d.isEmpty()) {
            FileDownloadLog.m11334d(this, "request pause but not exist %d", Integer.valueOf(i));
            return 0;
        }
        for (BaseDownloadTask.AbstractC4378b bVar : d) {
            bVar.mo11525P().mo11480i();
        }
        return d.size();
    }

    /* renamed from: a */
    public boolean m10977a(int i, String str) {
        m10956c(i);
        if (!FileDownloadServiceProxy.m11099a().mo10901f(i)) {
            return false;
        }
        File file = new File(FileDownloadUtils.m11283e(str));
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
    public void m10951f() {
        m10953e();
        FileDownloadServiceProxy.m11099a().mo10902f();
    }

    /* renamed from: d */
    public long m10954d(int i) {
        BaseDownloadTask.AbstractC4378b b = FileDownloadList.m11253a().m11245b(i);
        if (b == null) {
            return FileDownloadServiceProxy.m11099a().mo10910b(i);
        }
        return b.mo11525P().mo11466w();
    }

    /* renamed from: e */
    public long m10952e(int i) {
        BaseDownloadTask.AbstractC4378b b = FileDownloadList.m11253a().m11245b(i);
        if (b == null) {
            return FileDownloadServiceProxy.m11099a().mo10907c(i);
        }
        return b.mo11525P().mo11463z();
    }

    /* renamed from: f */
    public byte m10950f(int i) {
        return m10960b(i, null);
    }

    /* renamed from: a */
    public byte m10967a(String str, String str2) {
        return m10960b(FileDownloadUtils.m11296b(str, str2), str2);
    }

    /* renamed from: b */
    public byte m10960b(int i, String str) {
        byte b;
        BaseDownloadTask.AbstractC4378b b2 = FileDownloadList.m11253a().m11245b(i);
        if (b2 == null) {
            b = FileDownloadServiceProxy.m11099a().mo10905d(i);
        } else {
            b = b2.mo11525P().mo11539B();
        }
        if (str == null || b != 0 || !FileDownloadUtils.m11293c(FileDownloadHelper.m11350a()) || !new File(str).exists()) {
            return b;
        }
        return (byte) -3;
    }

    /* renamed from: a */
    public int m10968a(String str, FileDownloadListener lVar) {
        return m10965a(str, FileDownloadUtils.m11297b(str), lVar);
    }

    /* renamed from: a */
    public int m10965a(String str, String str2, FileDownloadListener lVar) {
        return m10978a(FileDownloadUtils.m11296b(str, str2), lVar);
    }

    /* renamed from: a */
    public int m10978a(int i, FileDownloadListener lVar) {
        BaseDownloadTask.AbstractC4378b b = FileDownloadList.m11253a().m11245b(i);
        if (b == null) {
            return 0;
        }
        b.mo11525P().mo11509a(lVar);
        return b.mo11525P().mo11478k();
    }

    /* renamed from: g */
    public void m10949g() {
        if (!m10945j()) {
            FileDownloadServiceProxy.m11099a().mo10915a(FileDownloadHelper.m11350a());
        }
    }

    /* renamed from: a */
    public void m10970a(Runnable runnable) {
        if (m10945j()) {
            runnable.run();
        } else {
            FileDownloadServiceProxy.m11099a().mo10914a(FileDownloadHelper.m11350a(), runnable);
        }
    }

    /* renamed from: h */
    public void m10947h() {
        if (m10945j()) {
            FileDownloadServiceProxy.m11099a().mo10909b(FileDownloadHelper.m11350a());
        }
    }

    /* renamed from: i */
    public boolean m10946i() {
        if (!m10945j() || !FileDownloadList.m11253a().m11246b() || !FileDownloadServiceProxy.m11099a().mo10906d()) {
            return false;
        }
        m10947h();
        return true;
    }

    /* renamed from: j */
    public boolean m10945j() {
        return FileDownloadServiceProxy.m11099a().mo10904e();
    }

    /* renamed from: a */
    public void m10973a(FileDownloadConnectListener fVar) {
        FileDownloadEventPool.m11369a().mo11383a(DownloadServiceConnectChangedEvent.f25215a, fVar);
    }

    /* renamed from: b */
    public void m10958b(FileDownloadConnectListener fVar) {
        FileDownloadEventPool.m11369a().mo11381b(DownloadServiceConnectChangedEvent.f25215a, fVar);
    }

    /* renamed from: a */
    public void m10979a(int i, Notification notification) {
        FileDownloadServiceProxy.m11099a().mo10916a(i, notification);
    }

    /* renamed from: a */
    public void m10963a(boolean z) {
        FileDownloadServiceProxy.m11099a().mo10911a(z);
    }

    /* renamed from: a */
    public boolean m10966a(String str, String str2, long j) {
        FileDownloadLog.m11334d(this, "If you invoked this method, please remove it directly feel free, it doesn't need any longer", new Object[0]);
        return true;
    }

    /* renamed from: a */
    public boolean m10964a(List<FileDownloadTaskAtom> list) {
        FileDownloadLog.m11334d(this, "If you invoked this method, please remove it directly feel free, it doesn't need any longer", new Object[0]);
        return true;
    }

    /* renamed from: g */
    public boolean m10948g(int i) {
        if (FileDownloadList.m11253a().m11246b()) {
            return FileDownloadServiceProxy.m11099a().mo10903e(i);
        }
        FileDownloadLog.m11334d(this, "Can't change the max network thread count, because there are actively executing tasks in FileDownloader, please try again after all actively executing tasks are completed or invoking FileDownloader#pauseAll directly.", new Object[0]);
        return false;
    }

    /* renamed from: k */
    public FileDownloadLine m10944k() {
        return new FileDownloadLine();
    }

    /* renamed from: l */
    public FileDownloadLineAsync m10943l() {
        return new FileDownloadLineAsync();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: m */
    public IQueuesHandler m10942m() {
        if (this.f25482b == null) {
            synchronized (f25480a) {
                if (this.f25482b == null) {
                    this.f25482b = new QueuesHandler();
                }
            }
        }
        return this.f25482b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: n */
    public ILostServiceConnectedHandler m10941n() {
        if (this.f25483d == null) {
            synchronized (f25481c) {
                if (this.f25483d == null) {
                    this.f25483d = new LostServiceConnectedHandler();
                    m10973a((FileDownloadConnectListener) this.f25483d);
                }
            }
        }
        return this.f25483d;
    }
}
