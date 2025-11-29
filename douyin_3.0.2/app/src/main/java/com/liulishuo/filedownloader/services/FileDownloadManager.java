package com.liulishuo.filedownloader.services;

import android.text.TextUtils;
import com.liulishuo.filedownloader.IThreadPoolMonitor;
import com.liulishuo.filedownloader.PauseAllMarker;
import com.liulishuo.filedownloader.model.ConnectionModel;
import com.liulishuo.filedownloader.model.FileDownloadHeader;
import com.liulishuo.filedownloader.model.FileDownloadModel;
import com.liulishuo.filedownloader.model.FileDownloadStatus;
import com.liulishuo.filedownloader.p245b.FileDownloadDatabase;
import com.liulishuo.filedownloader.p246c.CustomComponentHolder;
import com.liulishuo.filedownloader.p246c.DownloadLaunchRunnable;
import com.liulishuo.filedownloader.p250g.FileDownloadHelper;
import com.liulishuo.filedownloader.p250g.FileDownloadLog;
import com.liulishuo.filedownloader.p250g.FileDownloadUtils;
import java.util.List;

/* renamed from: com.liulishuo.filedownloader.services.g */
/* loaded from: classes2.dex */
class FileDownloadManager implements IThreadPoolMonitor {

    /* renamed from: a */
    private final FileDownloadDatabase f25450a;

    /* renamed from: b */
    private final FileDownloadThreadPool f25451b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public FileDownloadManager() {
        CustomComponentHolder a = CustomComponentHolder.m11647a();
        this.f25450a = a.m11640c();
        this.f25451b = new FileDownloadThreadPool(a.m11638e());
    }

    /* renamed from: a */
    public synchronized void m11042a(String str, String str2, boolean z, int i, int i2, int i3, boolean z2, FileDownloadHeader fileDownloadHeader, boolean z3) {
        List<ConnectionModel> list;
        FileDownloadModel fileDownloadModel;
        boolean z4;
        String str3;
        String str4;
        boolean z5 = true;
        if (FileDownloadLog.f25240a) {
            FileDownloadLog.m11335c(this, "request start the task with url(%s) path(%s) isDirectory(%B)", str, str2, Boolean.valueOf(z));
        }
        PauseAllMarker.m11733b();
        int a = FileDownloadUtils.m11306a(str, str2, z);
        FileDownloadModel b = this.f25450a.mo11685b(a);
        if (z || b != null) {
            fileDownloadModel = b;
            list = null;
        } else {
            int a2 = FileDownloadUtils.m11306a(str, FileDownloadUtils.m11275k(str2), true);
            FileDownloadModel b2 = this.f25450a.mo11685b(a2);
            if (b2 == null || !str2.equals(b2.m11174d())) {
                list = null;
                fileDownloadModel = b2;
            } else {
                if (FileDownloadLog.f25240a) {
                    FileDownloadLog.m11335c(this, "task[%d] find model by dirCaseId[%d]", Integer.valueOf(a), Integer.valueOf(a2));
                }
                list = this.f25450a.mo11680c(a2);
                fileDownloadModel = b2;
            }
        }
        if (FileDownloadHelper.m11348a(a, fileDownloadModel, (IThreadPoolMonitor) this, true)) {
            if (FileDownloadLog.f25240a) {
                FileDownloadLog.m11335c(this, "has already started download %d", Integer.valueOf(a));
            }
            return;
        }
        if (fileDownloadModel != null) {
            z4 = z2;
            str3 = fileDownloadModel.m11174d();
        } else {
            z4 = z2;
            str3 = FileDownloadUtils.m11305a(str2, z, (String) null);
        }
        if (FileDownloadHelper.m11347a(a, str3, z4, true)) {
            if (FileDownloadLog.f25240a) {
                FileDownloadLog.m11335c(this, "has already completed downloading %d", Integer.valueOf(a));
            }
            return;
        }
        long j = 0;
        if (fileDownloadModel != null) {
            j = fileDownloadModel.m11170g();
        }
        if (fileDownloadModel != null) {
            str4 = fileDownloadModel.m11172e();
        } else {
            str4 = FileDownloadUtils.m11283e(str3);
        }
        if (FileDownloadHelper.m11349a(a, j, str4, str3, this)) {
            if (FileDownloadLog.f25240a) {
                FileDownloadLog.m11335c(this, "there is an another task with the same target-file-path %d %s", Integer.valueOf(a), str3);
            }
            if (fileDownloadModel != null) {
                this.f25450a.mo11677e(a);
                this.f25450a.mo11678d(a);
            }
            return;
        }
        if (fileDownloadModel == null || !(fileDownloadModel.m11171f() == -2 || fileDownloadModel.m11171f() == -1 || fileDownloadModel.m11171f() == 1 || fileDownloadModel.m11171f() == 6 || fileDownloadModel.m11171f() == 2)) {
            if (fileDownloadModel == null) {
                fileDownloadModel = new FileDownloadModel();
            }
            fileDownloadModel.m11183a(str);
            fileDownloadModel.m11182a(str2, z);
            fileDownloadModel.m11185a(a);
            fileDownloadModel.m11184a(0L);
            fileDownloadModel.m11176c(0L);
            fileDownloadModel.m11186a((byte) 1);
            fileDownloadModel.m11180b(1);
        } else if (fileDownloadModel.m11187a() != a) {
            this.f25450a.mo11677e(fileDownloadModel.m11187a());
            this.f25450a.mo11678d(fileDownloadModel.m11187a());
            fileDownloadModel.m11185a(a);
            fileDownloadModel.m11182a(str2, z);
            if (list != null) {
                for (ConnectionModel aVar : list) {
                    aVar.m11144a(a);
                    this.f25450a.mo11687a(aVar);
                }
            }
        } else if (!TextUtils.equals(str, fileDownloadModel.m11181b())) {
            fileDownloadModel.m11183a(str);
        } else {
            z5 = false;
        }
        if (z5) {
            this.f25450a.mo11682b(fileDownloadModel);
        }
        this.f25451b.m11031a(new DownloadLaunchRunnable.C4405a().m11609a(fileDownloadModel).m11610a(fileDownloadHeader).m11611a(this).m11607a(Integer.valueOf(i2)).m11605b(Integer.valueOf(i)).m11608a(Boolean.valueOf(z2)).m11606b(Boolean.valueOf(z3)).m11604c(Integer.valueOf(i3)).m11612a());
    }

    /* renamed from: a */
    public boolean m11043a(String str, String str2) {
        return m11046a(FileDownloadUtils.m11296b(str, str2));
    }

    /* renamed from: a */
    public boolean m11046a(int i) {
        return mo11045a(this.f25450a.mo11685b(i));
    }

    /* renamed from: b */
    public boolean m11040b(int i) {
        if (FileDownloadLog.f25240a) {
            FileDownloadLog.m11335c(this, "request pause the task %d", Integer.valueOf(i));
        }
        FileDownloadModel b = this.f25450a.mo11685b(i);
        if (b == null) {
            return false;
        }
        b.m11186a((byte) -2);
        this.f25451b.m11028b(i);
        return true;
    }

    /* renamed from: a */
    public void m11047a() {
        List<Integer> b = this.f25451b.m11029b();
        if (FileDownloadLog.f25240a) {
            FileDownloadLog.m11335c(this, "pause all tasks %d", Integer.valueOf(b.size()));
        }
        for (Integer num : b) {
            m11040b(num.intValue());
        }
    }

    /* renamed from: c */
    public long m11038c(int i) {
        FileDownloadModel b = this.f25450a.mo11685b(i);
        if (b == null) {
            return 0L;
        }
        int n = b.m11163n();
        if (n <= 1) {
            return b.m11170g();
        }
        List<ConnectionModel> c = this.f25450a.mo11680c(i);
        if (c == null || c.size() != n) {
            return 0L;
        }
        return ConnectionModel.m11142a(c);
    }

    /* renamed from: d */
    public long m11037d(int i) {
        FileDownloadModel b = this.f25450a.mo11685b(i);
        if (b == null) {
            return 0L;
        }
        return b.m11169h();
    }

    /* renamed from: e */
    public byte m11036e(int i) {
        FileDownloadModel b = this.f25450a.mo11685b(i);
        if (b == null) {
            return (byte) 0;
        }
        return b.m11171f();
    }

    /* renamed from: b */
    public boolean m11041b() {
        return this.f25451b.m11033a() <= 0;
    }

    /* renamed from: f */
    public synchronized boolean m11035f(int i) {
        return this.f25451b.m11032a(i);
    }

    @Override // com.liulishuo.filedownloader.IThreadPoolMonitor
    /* renamed from: a */
    public boolean mo11045a(FileDownloadModel fileDownloadModel) {
        if (fileDownloadModel == null) {
            return false;
        }
        boolean c = this.f25451b.m11026c(fileDownloadModel.m11187a());
        if (FileDownloadStatus.m11133a(fileDownloadModel.m11171f())) {
            return c;
        }
        if (c) {
            return true;
        }
        FileDownloadLog.m11338a(this, "%d status is[%s](not finish) & but not in the pool", Integer.valueOf(fileDownloadModel.m11187a()), Byte.valueOf(fileDownloadModel.m11171f()));
        return false;
    }

    @Override // com.liulishuo.filedownloader.IThreadPoolMonitor
    /* renamed from: a */
    public int mo11044a(String str, int i) {
        return this.f25451b.m11030a(str, i);
    }

    /* renamed from: g */
    public boolean m11034g(int i) {
        if (i == 0) {
            FileDownloadLog.m11334d(this, "The task[%d] id is invalid, can't clear it.", Integer.valueOf(i));
            return false;
        } else if (m11046a(i)) {
            FileDownloadLog.m11334d(this, "The task[%d] is downloading, can't clear it.", Integer.valueOf(i));
            return false;
        } else {
            this.f25450a.mo11677e(i);
            this.f25450a.mo11678d(i);
            return true;
        }
    }

    /* renamed from: c */
    public void m11039c() {
        this.f25450a.mo11701a();
    }
}
