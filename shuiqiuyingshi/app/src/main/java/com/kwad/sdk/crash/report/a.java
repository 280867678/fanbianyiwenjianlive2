package com.kwad.sdk.crash.report;

import com.kwad.sdk.core.report.m;
import com.kwad.sdk.crash.model.message.ExceptionMessage;

/* loaded from: classes6.dex */
public final class a {
    public static void a(ExceptionMessage exceptionMessage) {
        m mVar = new m(10211L);
        mVar.R = exceptionMessage.getReportMsg();
        com.kwad.sdk.core.report.e.a2(mVar);
    }
}
