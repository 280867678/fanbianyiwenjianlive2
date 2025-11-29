package com.liulishuo.okdownload.p380a.p381a;

import com.liulishuo.okdownload.p380a.p382b.EndCause;
import java.io.IOException;

/* renamed from: com.liulishuo.okdownload.a.a.e */
/* loaded from: classes.dex */
public interface DownloadStore extends BreakpointStore {
    /* renamed from: a */
    void mo7288a(int i, EndCause aVar, Exception exc);

    /* renamed from: a */
    void mo7287a(BreakpointInfo bVar, int i, long j) throws IOException;

    /* renamed from: d */
    void mo7286d(int i);

    /* renamed from: e */
    BreakpointInfo mo7285e(int i);

    /* renamed from: f */
    boolean mo7284f(int i);

    /* renamed from: g */
    boolean mo7283g(int i);
}
