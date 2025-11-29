package com.liulishuo.okdownload;

import com.liulishuo.okdownload.p380a.p381a.BreakpointInfo;
import com.liulishuo.okdownload.p380a.p382b.EndCause;
import com.liulishuo.okdownload.p380a.p382b.ResumeFailedCause;

/* renamed from: com.liulishuo.okdownload.b */
/* loaded from: classes.dex */
public interface DownloadMonitor {
    /* renamed from: a */
    void m7071a(DownloadTask cVar);

    /* renamed from: a */
    void m7070a(DownloadTask cVar, BreakpointInfo bVar);

    /* renamed from: a */
    void m7069a(DownloadTask cVar, BreakpointInfo bVar, ResumeFailedCause bVar2);

    /* renamed from: a */
    void m7068a(DownloadTask cVar, EndCause aVar, Exception exc);
}
