package com.qq.ssw.v2.nidongde.xfb.api.model;

import java.util.List;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;

/* compiled from: XFBVideosResponse.kt */
/* renamed from: com.qq.ssw.v2.nidongde.xfb.api.model.XFBVideosResponse */
/* loaded from: classes.dex */
public final class XFBVideosResponse {
    private final List<XFBVideo> data;

    public XFBVideosResponse(List<XFBVideo> list) {
        C5964j.m2153e(list, "data");
        this.data = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ XFBVideosResponse copy$default(XFBVideosResponse xFBVideosResponse, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = xFBVideosResponse.data;
        }
        return xFBVideosResponse.copy(list);
    }

    public final List<XFBVideo> component1() {
        return this.data;
    }

    public final XFBVideosResponse copy(List<XFBVideo> list) {
        C5964j.m2153e(list, "data");
        return new XFBVideosResponse(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof XFBVideosResponse) && C5964j.m2157a(this.data, ((XFBVideosResponse) obj).data);
    }

    public final List<XFBVideo> getData() {
        return this.data;
    }

    public int hashCode() {
        return this.data.hashCode();
    }

    public String toString() {
        return outline.m3651O(outline.m3646T("XFBVideosResponse(data="), this.data, ')');
    }
}
