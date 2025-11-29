package com.liulishuo.okdownload;

import com.liulishuo.okdownload.p380a.p381a.BreakpointInfo;
import com.liulishuo.okdownload.p380a.p382b.EndCause;
import com.liulishuo.okdownload.p380a.p382b.ResumeFailedCause;
import java.util.List;
import java.util.Map;

/* renamed from: com.liulishuo.okdownload.a */
/* loaded from: classes.dex */
public interface DownloadListener {
    void connectEnd(DownloadTask cVar, int i, int i2, Map<String, List<String>> map);

    void connectStart(DownloadTask cVar, int i, Map<String, List<String>> map);

    void connectTrialEnd(DownloadTask cVar, int i, Map<String, List<String>> map);

    void connectTrialStart(DownloadTask cVar, Map<String, List<String>> map);

    void downloadFromBeginning(DownloadTask cVar, BreakpointInfo bVar, ResumeFailedCause bVar2);

    void downloadFromBreakpoint(DownloadTask cVar, BreakpointInfo bVar);

    void fetchEnd(DownloadTask cVar, int i, long j);

    void fetchProgress(DownloadTask cVar, int i, long j);

    void fetchStart(DownloadTask cVar, int i, long j);

    void taskEnd(DownloadTask cVar, EndCause aVar, Exception exc);

    void taskStart(DownloadTask cVar);
}
