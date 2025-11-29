package com.liulishuo.filedownloader;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.os.RemoteException;
import com.liulishuo.filedownloader.p247d.IFileDownloadIPCService;
import com.liulishuo.filedownloader.p250g.FileDownloadHelper;
import com.liulishuo.filedownloader.p250g.FileDownloadLog;
import java.io.File;
import java.io.IOException;

/* renamed from: com.liulishuo.filedownloader.ag */
/* loaded from: classes2.dex */
public class PauseAllMarker implements Handler.Callback {

    /* renamed from: a */
    private static final String f24962a = ".filedownloader_pause_all_marker.b";

    /* renamed from: b */
    private static File f24963b;

    /* renamed from: c */
    private static final Long f24964c = 1000L;

    /* renamed from: d */
    private static final int f24965d = 0;

    /* renamed from: e */
    private HandlerThread f24966e;

    /* renamed from: f */
    private Handler f24967f;

    /* renamed from: g */
    private final IFileDownloadIPCService f24968g;

    public PauseAllMarker(IFileDownloadIPCService bVar) {
        this.f24968g = bVar;
    }

    /* renamed from: a */
    public static void m11734a() {
        File e = m11730e();
        if (!e.getParentFile().exists()) {
            e.getParentFile().mkdirs();
        }
        if (e.exists()) {
            FileDownloadLog.m11334d(PauseAllMarker.class, "marker file " + e.getAbsolutePath() + " exists", new Object[0]);
            return;
        }
        try {
            boolean createNewFile = e.createNewFile();
            FileDownloadLog.m11335c(PauseAllMarker.class, "create marker file" + e.getAbsolutePath() + " " + createNewFile, new Object[0]);
        } catch (IOException e2) {
            FileDownloadLog.m11338a(PauseAllMarker.class, "create marker file failed", e2);
        }
    }

    /* renamed from: e */
    private static File m11730e() {
        if (f24963b == null) {
            Context a = FileDownloadHelper.m11350a();
            f24963b = new File(a.getCacheDir() + File.separator + f24962a);
        }
        return f24963b;
    }

    /* renamed from: f */
    private static boolean m11729f() {
        return m11730e().exists();
    }

    /* renamed from: b */
    public static void m11733b() {
        File e = m11730e();
        if (e.exists()) {
            FileDownloadLog.m11335c(PauseAllMarker.class, "delete marker file " + e.delete(), new Object[0]);
        }
    }

    /* renamed from: c */
    public void m11732c() {
        this.f24966e = new HandlerThread("PauseAllChecker");
        this.f24966e.start();
        this.f24967f = new Handler(this.f24966e.getLooper(), this);
        this.f24967f.sendEmptyMessageDelayed(0, f24964c.longValue());
    }

    /* renamed from: d */
    public void m11731d() {
        this.f24967f.removeMessages(0);
        this.f24966e.quit();
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        try {
            if (m11729f()) {
                try {
                    this.f24968g.mo11064a();
                } catch (RemoteException e) {
                    FileDownloadLog.m11337a(this, e, "pause all failed", new Object[0]);
                }
            }
            this.f24967f.sendEmptyMessageDelayed(0, f24964c.longValue());
            return true;
        } finally {
            m11733b();
        }
    }
}
