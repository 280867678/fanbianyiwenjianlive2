package com.liulishuo.filedownloader.services;

import android.text.TextUtils;
import com.liulishuo.filedownloader.IThreadPoolMonitor;
import com.liulishuo.filedownloader.PauseAllMarker;
import com.liulishuo.filedownloader.model.ConnectionModel;
import com.liulishuo.filedownloader.model.FileDownloadHeader;
import com.liulishuo.filedownloader.model.FileDownloadModel;
import com.liulishuo.filedownloader.model.FileDownloadStatus;
import com.liulishuo.filedownloader.p269b.FileDownloadDatabase;
import com.liulishuo.filedownloader.p270c.CustomComponentHolder;
import com.liulishuo.filedownloader.p270c.DownloadLaunchRunnable;
import com.liulishuo.filedownloader.p274g.FileDownloadHelper;
import com.liulishuo.filedownloader.p274g.FileDownloadLog;
import com.liulishuo.filedownloader.p274g.FileDownloadUtils;
import java.util.List;

/* renamed from: com.liulishuo.filedownloader.services.g */
/* loaded from: classes2.dex */
class FileDownloadManager implements IThreadPoolMonitor {

    /* renamed from: a */
    private final FileDownloadDatabase f27634a;

    /* renamed from: b */
    private final FileDownloadThreadPool f27635b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public FileDownloadManager() {
        CustomComponentHolder a = CustomComponentHolder.m14049a();
        this.f27634a = a.m14042c();
        this.f27635b = new FileDownloadThreadPool(a.m14040e());
    }

    /* renamed from: a */
    public synchronized void m13444a(String str, String str2, boolean z, int i, int i2, int i3, boolean z2, FileDownloadHeader fileDownloadHeader, boolean z3) {
        List<ConnectionModel> list;
        FileDownloadModel fileDownloadModel;
        boolean z4;
        String str3;
        String str4;
        boolean z5 = true;
        if (FileDownloadLog.f27424a) {
            FileDownloadLog.m13737c(this, "request start the task with url(%s) path(%s) isDirectory(%B)", str, str2, Boolean.valueOf(z));
        }
        PauseAllMarker.m14135b();
        int a = FileDownloadUtils.m13708a(str, str2, z);
        FileDownloadModel b = this.f27634a.mo14087b(a);
        if (z || b != null) {
            fileDownloadModel = b;
            list = null;
        } else {
            int a2 = FileDownloadUtils.m13708a(str, FileDownloadUtils.m13677k(str2), true);
            FileDownloadModel b2 = this.f27634a.mo14087b(a2);
            if (b2 == null || !str2.equals(b2.m13576d())) {
                list = null;
                fileDownloadModel = b2;
            } else {
                if (FileDownloadLog.f27424a) {
                    FileDownloadLog.m13737c(this, "task[%d] find model by dirCaseId[%d]", Integer.valueOf(a), Integer.valueOf(a2));
                }
                list = this.f27634a.mo14082c(a2);
                fileDownloadModel = b2;
            }
        }
        if (FileDownloadHelper.m13750a(a, fileDownloadModel, (IThreadPoolMonitor) this, true)) {
            if (FileDownloadLog.f27424a) {
                FileDownloadLog.m13737c(this, "has already started download %d", Integer.valueOf(a));
            }
            return;
        }
        if (fileDownloadModel != null) {
            z4 = z2;
            str3 = fileDownloadModel.m13576d();
        } else {
            z4 = z2;
            str3 = FileDownloadUtils.m13707a(str2, z, (String) null);
        }
        if (FileDownloadHelper.m13749a(a, str3, z4, true)) {
            if (FileDownloadLog.f27424a) {
                FileDownloadLog.m13737c(this, "has already completed downloading %d", Integer.valueOf(a));
            }
            return;
        }
        long j = 0;
        if (fileDownloadModel != null) {
            j = fileDownloadModel.m13572g();
        }
        if (fileDownloadModel != null) {
            str4 = fileDownloadModel.m13574e();
        } else {
            str4 = FileDownloadUtils.m13685e(str3);
        }
        if (FileDownloadHelper.m13751a(a, j, str4, str3, this)) {
            if (FileDownloadLog.f27424a) {
                FileDownloadLog.m13737c(this, "there is an another task with the same target-file-path %d %s", Integer.valueOf(a), str3);
            }
            if (fileDownloadModel != null) {
                this.f27634a.mo14079e(a);
                this.f27634a.mo14080d(a);
            }
            return;
        }
        if (fileDownloadModel == null || !(fileDownloadModel.m13573f() == -2 || fileDownloadModel.m13573f() == -1 || fileDownloadModel.m13573f() == 1 || fileDownloadModel.m13573f() == 6 || fileDownloadModel.m13573f() == 2)) {
            if (fileDownloadModel == null) {
                fileDownloadModel = new FileDownloadModel();
            }
            fileDownloadModel.m13585a(str);
            fileDownloadModel.m13584a(str2, z);
            fileDownloadModel.m13587a(a);
            fileDownloadModel.m13586a(0L);
            fileDownloadModel.m13578c(0L);
            fileDownloadModel.m13588a((byte) 1);
            fileDownloadModel.m13582b(1);
        } else if (fileDownloadModel.m13589a() != a) {
            this.f27634a.mo14079e(fileDownloadModel.m13589a());
            this.f27634a.mo14080d(fileDownloadModel.m13589a());
            fileDownloadModel.m13587a(a);
            fileDownloadModel.m13584a(str2, z);
            if (list != null) {
                for (ConnectionModel aVar : list) {
                    aVar.m13546a(a);
                    this.f27634a.mo14089a(aVar);
                }
            }
        } else if (!TextUtils.equals(str, fileDownloadModel.m13583b())) {
            fileDownloadModel.m13585a(str);
        } else {
            z5 = false;
        }
        if (z5) {
            this.f27634a.mo14084b(fileDownloadModel);
        }
        this.f27635b.m13433a(new DownloadLaunchRunnable.C4794a().m14011a(fileDownloadModel).m14012a(fileDownloadHeader).m14013a(this).m14009a(Integer.valueOf(i2)).m14007b(Integer.valueOf(i)).m14010a(Boolean.valueOf(z2)).m14008b(Boolean.valueOf(z3)).m14006c(Integer.valueOf(i3)).m14014a());
    }

    /* renamed from: a */
    public boolean m13445a(String str, String str2) {
        return m13448a(FileDownloadUtils.m13698b(str, str2));
    }

    /* renamed from: a */
    public boolean m13448a(int i) {
        return mo13447a(this.f27634a.mo14087b(i));
    }

    /* renamed from: b */
    public boolean m13442b(int i) {
        if (FileDownloadLog.f27424a) {
            FileDownloadLog.m13737c(this, "request pause the task %d", Integer.valueOf(i));
        }
        FileDownloadModel b = this.f27634a.mo14087b(i);
        if (b == null) {
            return false;
        }
        b.m13588a((byte) -2);
        this.f27635b.m13430b(i);
        return true;
    }

    /* renamed from: a */
    public void m13449a() {
        List<Integer> b = this.f27635b.m13431b();
        if (FileDownloadLog.f27424a) {
            FileDownloadLog.m13737c(this, "pause all tasks %d", Integer.valueOf(b.size()));
        }
        for (Integer num : b) {
            m13442b(num.intValue());
        }
    }

    /* renamed from: c */
    public long m13440c(int i) {
        FileDownloadModel b = this.f27634a.mo14087b(i);
        if (b == null) {
            return 0L;
        }
        int n = b.m13565n();
        if (n <= 1) {
            return b.m13572g();
        }
        List<ConnectionModel> c = this.f27634a.mo14082c(i);
        if (c == null || c.size() != n) {
            return 0L;
        }
        return ConnectionModel.m13544a(c);
    }

    /* renamed from: d */
    public long m13439d(int i) {
        FileDownloadModel b = this.f27634a.mo14087b(i);
        if (b == null) {
            return 0L;
        }
        return b.m13571h();
    }

    /* renamed from: e */
    public byte m13438e(int i) {
        FileDownloadModel b = this.f27634a.mo14087b(i);
        if (b == null) {
            return (byte) 0;
        }
        return b.m13573f();
    }

    /* renamed from: b */
    public boolean m13443b() {
        return this.f27635b.m13435a() <= 0;
    }

    /* renamed from: f */
    public synchronized boolean m13437f(int i) {
        return this.f27635b.m13434a(i);
    }

    @Override // com.liulishuo.filedownloader.IThreadPoolMonitor
    /* renamed from: a */
    public boolean mo13447a(FileDownloadModel fileDownloadModel) {
        if (fileDownloadModel == null) {
            return false;
        }
        boolean c = this.f27635b.m13428c(fileDownloadModel.m13589a());
        if (FileDownloadStatus.m13535a(fileDownloadModel.m13573f())) {
            return c;
        }
        if (c) {
            return true;
        }
        FileDownloadLog.m13740a(this, "%d status is[%s](not finish) & but not in the pool", Integer.valueOf(fileDownloadModel.m13589a()), Byte.valueOf(fileDownloadModel.m13573f()));
        return false;
    }

    @Override // com.liulishuo.filedownloader.IThreadPoolMonitor
    /* renamed from: a */
    public int mo13446a(String str, int i) {
        return this.f27635b.m13432a(str, i);
    }

    /* renamed from: g */
    public boolean m13436g(int i) {
        if (i == 0) {
            FileDownloadLog.m13736d(this, "The task[%d] id is invalid, can't clear it.", Integer.valueOf(i));
            return false;
        } else if (m13448a(i)) {
            FileDownloadLog.m13736d(this, "The task[%d] is downloading, can't clear it.", Integer.valueOf(i));
            return false;
        } else {
            this.f27634a.mo14079e(i);
            this.f27634a.mo14080d(i);
            return true;
        }
    }

    /* renamed from: c */
    public void m13441c() {
        this.f27634a.mo14103a();
    }
}
