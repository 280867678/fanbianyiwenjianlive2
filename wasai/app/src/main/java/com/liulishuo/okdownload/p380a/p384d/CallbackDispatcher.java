package com.liulishuo.okdownload.p380a.p384d;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import com.liulishuo.okdownload.DownloadListener;
import com.liulishuo.okdownload.DownloadMonitor;
import com.liulishuo.okdownload.DownloadTask;
import com.liulishuo.okdownload.OkDownload;
import com.liulishuo.okdownload.p380a.C3609c;
import com.liulishuo.okdownload.p380a.p381a.BreakpointInfo;
import com.liulishuo.okdownload.p380a.p382b.EndCause;
import com.liulishuo.okdownload.p380a.p382b.ResumeFailedCause;
import java.util.List;
import java.util.Map;

/* renamed from: com.liulishuo.okdownload.a.d.a */
/* loaded from: classes.dex */
public class CallbackDispatcher {

    /* renamed from: b */
    private final Handler f16746b = new Handler(Looper.getMainLooper());

    /* renamed from: a */
    private final DownloadListener f16745a = new C3618a(this.f16746b);

    /* renamed from: a */
    public boolean m7235a(DownloadTask cVar) {
        long s = cVar.m7046s();
        return s <= 0 || SystemClock.uptimeMillis() - DownloadTask.C3646c.m7032a(cVar) >= s;
    }

    /* renamed from: a */
    public DownloadListener m7236a() {
        return this.f16745a;
    }

    /* compiled from: CallbackDispatcher.java */
    /* renamed from: com.liulishuo.okdownload.a.d.a$a */
    /* loaded from: classes.dex */
    static class C3618a implements DownloadListener {

        /* renamed from: a */
        private final Handler f16747a;

        C3618a(Handler handler) {
            this.f16747a = handler;
        }

        @Override // com.liulishuo.okdownload.DownloadListener
        public void taskStart(final DownloadTask cVar) {
            C3609c.m7258b("CallbackDispatcher", "taskStart: " + cVar.mo7037c());
            m7234a(cVar);
            if (cVar.m7047r()) {
                this.f16747a.post(new Runnable() { // from class: com.liulishuo.okdownload.a.d.a.a.1
                    @Override // java.lang.Runnable
                    public void run() {
                        cVar.m7042w().taskStart(cVar);
                    }
                });
            } else {
                cVar.m7042w().taskStart(cVar);
            }
        }

        @Override // com.liulishuo.okdownload.DownloadListener
        public void connectTrialStart(final DownloadTask cVar, final Map<String, List<String>> map) {
            C3609c.m7258b("CallbackDispatcher", "-----> start trial task(" + cVar.mo7037c() + ") " + map);
            if (cVar.m7047r()) {
                this.f16747a.post(new Runnable() { // from class: com.liulishuo.okdownload.a.d.a.a.4
                    @Override // java.lang.Runnable
                    public void run() {
                        cVar.m7042w().connectTrialStart(cVar, map);
                    }
                });
            } else {
                cVar.m7042w().connectTrialStart(cVar, map);
            }
        }

        @Override // com.liulishuo.okdownload.DownloadListener
        public void connectTrialEnd(final DownloadTask cVar, final int i, final Map<String, List<String>> map) {
            C3609c.m7258b("CallbackDispatcher", "<----- finish trial task(" + cVar.mo7037c() + ") code[" + i + "]" + map);
            if (cVar.m7047r()) {
                this.f16747a.post(new Runnable() { // from class: com.liulishuo.okdownload.a.d.a.a.5
                    @Override // java.lang.Runnable
                    public void run() {
                        cVar.m7042w().connectTrialEnd(cVar, i, map);
                    }
                });
            } else {
                cVar.m7042w().connectTrialEnd(cVar, i, map);
            }
        }

        @Override // com.liulishuo.okdownload.DownloadListener
        public void downloadFromBeginning(final DownloadTask cVar, final BreakpointInfo bVar, final ResumeFailedCause bVar2) {
            C3609c.m7258b("CallbackDispatcher", "downloadFromBeginning: " + cVar.mo7037c());
            m7232a(cVar, bVar, bVar2);
            if (cVar.m7047r()) {
                this.f16747a.post(new Runnable() { // from class: com.liulishuo.okdownload.a.d.a.a.6
                    @Override // java.lang.Runnable
                    public void run() {
                        cVar.m7042w().downloadFromBeginning(cVar, bVar, bVar2);
                    }
                });
            } else {
                cVar.m7042w().downloadFromBeginning(cVar, bVar, bVar2);
            }
        }

        @Override // com.liulishuo.okdownload.DownloadListener
        public void downloadFromBreakpoint(final DownloadTask cVar, final BreakpointInfo bVar) {
            C3609c.m7258b("CallbackDispatcher", "downloadFromBreakpoint: " + cVar.mo7037c());
            m7233a(cVar, bVar);
            if (cVar.m7047r()) {
                this.f16747a.post(new Runnable() { // from class: com.liulishuo.okdownload.a.d.a.a.7
                    @Override // java.lang.Runnable
                    public void run() {
                        cVar.m7042w().downloadFromBreakpoint(cVar, bVar);
                    }
                });
            } else {
                cVar.m7042w().downloadFromBreakpoint(cVar, bVar);
            }
        }

        @Override // com.liulishuo.okdownload.DownloadListener
        public void connectStart(final DownloadTask cVar, final int i, final Map<String, List<String>> map) {
            C3609c.m7258b("CallbackDispatcher", "-----> start connection task(" + cVar.mo7037c() + ") block(" + i + ") " + map);
            if (cVar.m7047r()) {
                this.f16747a.post(new Runnable() { // from class: com.liulishuo.okdownload.a.d.a.a.8
                    @Override // java.lang.Runnable
                    public void run() {
                        cVar.m7042w().connectStart(cVar, i, map);
                    }
                });
            } else {
                cVar.m7042w().connectStart(cVar, i, map);
            }
        }

        @Override // com.liulishuo.okdownload.DownloadListener
        public void connectEnd(final DownloadTask cVar, final int i, final int i2, final Map<String, List<String>> map) {
            C3609c.m7258b("CallbackDispatcher", "<----- finish connection task(" + cVar.mo7037c() + ") block(" + i + ") code[" + i2 + "]" + map);
            if (cVar.m7047r()) {
                this.f16747a.post(new Runnable() { // from class: com.liulishuo.okdownload.a.d.a.a.9
                    @Override // java.lang.Runnable
                    public void run() {
                        cVar.m7042w().connectEnd(cVar, i, i2, map);
                    }
                });
            } else {
                cVar.m7042w().connectEnd(cVar, i, i2, map);
            }
        }

        @Override // com.liulishuo.okdownload.DownloadListener
        public void fetchStart(final DownloadTask cVar, final int i, final long j) {
            C3609c.m7258b("CallbackDispatcher", "fetchStart: " + cVar.mo7037c());
            if (cVar.m7047r()) {
                this.f16747a.post(new Runnable() { // from class: com.liulishuo.okdownload.a.d.a.a.10
                    @Override // java.lang.Runnable
                    public void run() {
                        cVar.m7042w().fetchStart(cVar, i, j);
                    }
                });
            } else {
                cVar.m7042w().fetchStart(cVar, i, j);
            }
        }

        @Override // com.liulishuo.okdownload.DownloadListener
        public void fetchProgress(final DownloadTask cVar, final int i, final long j) {
            if (cVar.m7046s() > 0) {
                DownloadTask.C3646c.m7031a(cVar, SystemClock.uptimeMillis());
            }
            if (cVar.m7047r()) {
                this.f16747a.post(new Runnable() { // from class: com.liulishuo.okdownload.a.d.a.a.11
                    @Override // java.lang.Runnable
                    public void run() {
                        cVar.m7042w().fetchProgress(cVar, i, j);
                    }
                });
            } else {
                cVar.m7042w().fetchProgress(cVar, i, j);
            }
        }

        @Override // com.liulishuo.okdownload.DownloadListener
        public void fetchEnd(final DownloadTask cVar, final int i, final long j) {
            C3609c.m7258b("CallbackDispatcher", "fetchEnd: " + cVar.mo7037c());
            if (cVar.m7047r()) {
                this.f16747a.post(new Runnable() { // from class: com.liulishuo.okdownload.a.d.a.a.2
                    @Override // java.lang.Runnable
                    public void run() {
                        cVar.m7042w().fetchEnd(cVar, i, j);
                    }
                });
            } else {
                cVar.m7042w().fetchEnd(cVar, i, j);
            }
        }

        @Override // com.liulishuo.okdownload.DownloadListener
        public void taskEnd(final DownloadTask cVar, final EndCause aVar, final Exception exc) {
            if (aVar == EndCause.ERROR) {
                C3609c.m7258b("CallbackDispatcher", "taskEnd: " + cVar.mo7037c() + " " + aVar + " " + exc);
            }
            m7231a(cVar, aVar, exc);
            if (cVar.m7047r()) {
                this.f16747a.post(new Runnable() { // from class: com.liulishuo.okdownload.a.d.a.a.3
                    @Override // java.lang.Runnable
                    public void run() {
                        cVar.m7042w().taskEnd(cVar, aVar, exc);
                    }
                });
            } else {
                cVar.m7042w().taskEnd(cVar, aVar, exc);
            }
        }

        /* renamed from: a */
        void m7233a(DownloadTask cVar, BreakpointInfo bVar) {
            DownloadMonitor i = OkDownload.m7017j().m7018i();
            if (i != null) {
                i.m7070a(cVar, bVar);
            }
        }

        /* renamed from: a */
        void m7232a(DownloadTask cVar, BreakpointInfo bVar, ResumeFailedCause bVar2) {
            DownloadMonitor i = OkDownload.m7017j().m7018i();
            if (i != null) {
                i.m7069a(cVar, bVar, bVar2);
            }
        }

        /* renamed from: a */
        void m7234a(DownloadTask cVar) {
            DownloadMonitor i = OkDownload.m7017j().m7018i();
            if (i != null) {
                i.m7071a(cVar);
            }
        }

        /* renamed from: a */
        void m7231a(DownloadTask cVar, EndCause aVar, Exception exc) {
            DownloadMonitor i = OkDownload.m7017j().m7018i();
            if (i != null) {
                i.m7068a(cVar, aVar, exc);
            }
        }
    }
}
