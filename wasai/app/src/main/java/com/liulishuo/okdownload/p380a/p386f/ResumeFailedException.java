package com.liulishuo.okdownload.p380a.p386f;

import com.liulishuo.okdownload.p380a.p382b.ResumeFailedCause;
import java.io.IOException;

/* renamed from: com.liulishuo.okdownload.a.f.f */
/* loaded from: classes.dex */
public class ResumeFailedException extends IOException {

    /* renamed from: a */
    private final ResumeFailedCause f16868a;

    public ResumeFailedException(ResumeFailedCause bVar) {
        super("Resume failed because of " + bVar);
        this.f16868a = bVar;
    }
}
