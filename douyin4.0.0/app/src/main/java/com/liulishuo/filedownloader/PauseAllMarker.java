package com.liulishuo.filedownloader;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.os.RemoteException;
import com.liulishuo.filedownloader.p271d.IFileDownloadIPCService;
import com.liulishuo.filedownloader.p274g.FileDownloadHelper;
import com.liulishuo.filedownloader.p274g.FileDownloadLog;
import java.io.File;
import java.io.IOException;

/* renamed from: com.liulishuo.filedownloader.ag */
/* loaded from: classes2.dex */
public class PauseAllMarker implements Handler.Callback {

    /* renamed from: a */
    private static final String f27146a = ".filedownloader_pause_all_marker.b";

    /* renamed from: b */
    private static File f27147b;

    /* renamed from: c */
    private static final Long f27148c = 1000L;

    /* renamed from: d */
    private static final int f27149d = 0;

    /* renamed from: e */
    private HandlerThread f27150e;

    /* renamed from: f */
    private Handler f27151f;

    /* renamed from: g */
    private final IFileDownloadIPCService f27152g;

    public PauseAllMarker(IFileDownloadIPCService bVar) {
        this.f27152g = bVar;
    }

    /* renamed from: a */
    public static void m14136a() {
        File e = m14132e();
        if (!e.getParentFile().exists()) {
            e.getParentFile().mkdirs();
        }
        if (e.exists()) {
            FileDownloadLog.m13736d(PauseAllMarker.class, "marker file " + e.getAbsolutePath() + " exists", new Object[0]);
            return;
        }
        try {
            boolean createNewFile = e.createNewFile();
            FileDownloadLog.m13737c(PauseAllMarker.class, "create marker file" + e.getAbsolutePath() + " " + createNewFile, new Object[0]);
        } catch (IOException e2) {
            FileDownloadLog.m13740a(PauseAllMarker.class, "create marker file failed", e2);
        }
    }

    /* renamed from: e */
    private static File m14132e() {
        if (f27147b == null) {
            Context a = FileDownloadHelper.m13752a();
            f27147b = new File(a.getCacheDir() + File.separator + f27146a);
        }
        return f27147b;
    }

    /* renamed from: f */
    private static boolean m14131f() {
        return m14132e().exists();
    }

    /* renamed from: b */
    public static void m14135b() {
        File e = m14132e();
        if (e.exists()) {
            FileDownloadLog.m13737c(PauseAllMarker.class, "delete marker file " + e.delete(), new Object[0]);
        }
    }

    /* renamed from: c */
    public void m14134c() {
        this.f27150e = new HandlerThread("PauseAllChecker");
        this.f27150e.start();
        this.f27151f = new Handler(this.f27150e.getLooper(), this);
        this.f27151f.sendEmptyMessageDelayed(0, f27148c.longValue());
    }

    /* renamed from: d */
    public void m14133d() {
        this.f27151f.removeMessages(0);
        this.f27150e.quit();
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        try {
            if (m14131f()) {
                try {
                    this.f27152g.mo13466a();
                } catch (RemoteException e) {
                    FileDownloadLog.m13739a(this, e, "pause all failed", new Object[0]);
                }
            }
            this.f27151f.sendEmptyMessageDelayed(0, f27148c.longValue());
            return true;
        } finally {
            m14135b();
        }
    }
}
