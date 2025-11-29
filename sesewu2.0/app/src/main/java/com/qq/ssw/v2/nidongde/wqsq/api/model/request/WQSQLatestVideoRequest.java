package com.qq.ssw.v2.nidongde.wqsq.api.model.request;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;
import tencent.p703vs.DefaultConstructorMarker;

/* compiled from: WQSQLatestVideoRequest.kt */
/* renamed from: com.qq.ssw.v2.nidongde.wqsq.api.model.request.WQSQLatestVideoRequest */
/* loaded from: classes.dex */
public final class WQSQLatestVideoRequest {
    private final String current;
    private final String order;
    private final String page;
    private final String type;
    private final String user_id;

    public WQSQLatestVideoRequest(String str, String str2, String str3, String str4, String str5) {
        C5964j.m2153e(str, "current");
        C5964j.m2153e(str2, "user_id");
        C5964j.m2153e(str3, "page");
        C5964j.m2153e(str4, "type");
        C5964j.m2153e(str5, "order");
        this.current = str;
        this.user_id = str2;
        this.page = str3;
        this.type = str4;
        this.order = str5;
    }

    public static /* synthetic */ WQSQLatestVideoRequest copy$default(WQSQLatestVideoRequest wQSQLatestVideoRequest, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            str = wQSQLatestVideoRequest.current;
        }
        if ((i & 2) != 0) {
            str2 = wQSQLatestVideoRequest.user_id;
        }
        String str6 = str2;
        if ((i & 4) != 0) {
            str3 = wQSQLatestVideoRequest.page;
        }
        String str7 = str3;
        if ((i & 8) != 0) {
            str4 = wQSQLatestVideoRequest.type;
        }
        String str8 = str4;
        if ((i & 16) != 0) {
            str5 = wQSQLatestVideoRequest.order;
        }
        return wQSQLatestVideoRequest.copy(str, str6, str7, str8, str5);
    }

    public final String component1() {
        return this.current;
    }

    public final String component2() {
        return this.user_id;
    }

    public final String component3() {
        return this.page;
    }

    public final String component4() {
        return this.type;
    }

    public final String component5() {
        return this.order;
    }

    public final WQSQLatestVideoRequest copy(String str, String str2, String str3, String str4, String str5) {
        C5964j.m2153e(str, "current");
        C5964j.m2153e(str2, "user_id");
        C5964j.m2153e(str3, "page");
        C5964j.m2153e(str4, "type");
        C5964j.m2153e(str5, "order");
        return new WQSQLatestVideoRequest(str, str2, str3, str4, str5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WQSQLatestVideoRequest)) {
            return false;
        }
        WQSQLatestVideoRequest wQSQLatestVideoRequest = (WQSQLatestVideoRequest) obj;
        return C5964j.m2157a(this.current, wQSQLatestVideoRequest.current) && C5964j.m2157a(this.user_id, wQSQLatestVideoRequest.user_id) && C5964j.m2157a(this.page, wQSQLatestVideoRequest.page) && C5964j.m2157a(this.type, wQSQLatestVideoRequest.type) && C5964j.m2157a(this.order, wQSQLatestVideoRequest.order);
    }

    public final String getCurrent() {
        return this.current;
    }

    public final String getOrder() {
        return this.order;
    }

    public final String getPage() {
        return this.page;
    }

    public final String getType() {
        return this.type;
    }

    public final String getUser_id() {
        return this.user_id;
    }

    public int hashCode() {
        return this.order.hashCode() + outline.m3647S(this.type, outline.m3647S(this.page, outline.m3647S(this.user_id, this.current.hashCode() * 31, 31), 31), 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("WQSQLatestVideoRequest(current=");
        T.append(this.current);
        T.append(", user_id=");
        T.append(this.user_id);
        T.append(", page=");
        T.append(this.page);
        T.append(", type=");
        T.append(this.type);
        T.append(", order=");
        return outline.m3654L(T, this.order, ')');
    }

    public /* synthetic */ WQSQLatestVideoRequest(String str, String str2, String str3, String str4, String str5, int i, DefaultConstructorMarker fVar) {
        this(str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "10" : str3, (i & 8) != 0 ? "0" : str4, (i & 16) != 0 ? "3" : str5);
    }
}
