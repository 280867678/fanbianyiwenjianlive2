package com.amazonaws.handlers;

import com.amazonaws.Request;
import com.amazonaws.util.TimingInfo;

@Deprecated
/* loaded from: classes2.dex */
public interface RequestHandler {
    /* renamed from: a */
    void mo66014a(Request<?> request);

    /* renamed from: a */
    void mo66013a(Request<?> request, Exception exc);

    /* renamed from: a */
    void mo66012a(Request<?> request, Object obj, TimingInfo timingInfo);
}
