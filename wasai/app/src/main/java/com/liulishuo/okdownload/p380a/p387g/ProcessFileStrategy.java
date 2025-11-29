package com.liulishuo.okdownload.p380a.p387g;

import com.liulishuo.okdownload.DownloadTask;
import com.liulishuo.okdownload.OkDownload;
import com.liulishuo.okdownload.p380a.p381a.BreakpointInfo;
import com.liulishuo.okdownload.p380a.p381a.DownloadStore;
import java.io.File;
import java.io.IOException;

/* renamed from: com.liulishuo.okdownload.a.g.e */
/* loaded from: classes.dex */
public class ProcessFileStrategy {

    /* renamed from: a */
    private final FileLock f16906a = new FileLock();

    /* renamed from: a */
    public void m7079a(MultiPointOutputStream dVar, DownloadTask cVar) {
    }

    /* renamed from: a */
    public MultiPointOutputStream m7077a(DownloadTask cVar, BreakpointInfo bVar, DownloadStore eVar) {
        return new MultiPointOutputStream(cVar, bVar, eVar);
    }

    /* renamed from: a */
    public void m7078a(DownloadTask cVar) throws IOException {
        File m = cVar.m7052m();
        if (m != null && m.exists() && !m.delete()) {
            throw new IOException("Delete file failed!");
        }
    }

    /* renamed from: a */
    public FileLock m7080a() {
        return this.f16906a;
    }

    /* renamed from: b */
    public boolean m7076b(DownloadTask cVar) {
        if (!OkDownload.m7017j().m7022e().mo7108a()) {
            return false;
        }
        if (cVar.m7044u() != null) {
            return cVar.m7044u().booleanValue();
        }
        return true;
    }
}
