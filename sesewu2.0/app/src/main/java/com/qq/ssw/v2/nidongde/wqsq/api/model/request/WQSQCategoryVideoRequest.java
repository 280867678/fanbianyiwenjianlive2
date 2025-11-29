package com.qq.ssw.v2.nidongde.wqsq.api.model.request;

import tencent.p583s1.outline;
import tencent.p703vs.C5964j;
import tencent.p703vs.DefaultConstructorMarker;

/* compiled from: WQSQCategoryVideoRequest.kt */
/* renamed from: com.qq.ssw.v2.nidongde.wqsq.api.model.request.WQSQCategoryVideoRequest */
/* loaded from: classes.dex */
public final class WQSQCategoryVideoRequest {
    private final String category_id;
    private final String current;
    private final String page;
    private final String type;
    private final String user_id;

    public WQSQCategoryVideoRequest(String str, String str2, String str3, String str4, String str5) {
        C5964j.m2153e(str, "current");
        C5964j.m2153e(str2, "category_id");
        C5964j.m2153e(str3, "user_id");
        C5964j.m2153e(str4, "page");
        C5964j.m2153e(str5, "type");
        this.current = str;
        this.category_id = str2;
        this.user_id = str3;
        this.page = str4;
        this.type = str5;
    }

    public static /* synthetic */ WQSQCategoryVideoRequest copy$default(WQSQCategoryVideoRequest wQSQCategoryVideoRequest, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
        if ((i & 1) != 0) {
            str = wQSQCategoryVideoRequest.current;
        }
        if ((i & 2) != 0) {
            str2 = wQSQCategoryVideoRequest.category_id;
        }
        String str6 = str2;
        if ((i & 4) != 0) {
            str3 = wQSQCategoryVideoRequest.user_id;
        }
        String str7 = str3;
        if ((i & 8) != 0) {
            str4 = wQSQCategoryVideoRequest.page;
        }
        String str8 = str4;
        if ((i & 16) != 0) {
            str5 = wQSQCategoryVideoRequest.type;
        }
        return wQSQCategoryVideoRequest.copy(str, str6, str7, str8, str5);
    }

    public final String component1() {
        return this.current;
    }

    public final String component2() {
        return this.category_id;
    }

    public final String component3() {
        return this.user_id;
    }

    public final String component4() {
        return this.page;
    }

    public final String component5() {
        return this.type;
    }

    public final WQSQCategoryVideoRequest copy(String str, String str2, String str3, String str4, String str5) {
        C5964j.m2153e(str, "current");
        C5964j.m2153e(str2, "category_id");
        C5964j.m2153e(str3, "user_id");
        C5964j.m2153e(str4, "page");
        C5964j.m2153e(str5, "type");
        return new WQSQCategoryVideoRequest(str, str2, str3, str4, str5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WQSQCategoryVideoRequest)) {
            return false;
        }
        WQSQCategoryVideoRequest wQSQCategoryVideoRequest = (WQSQCategoryVideoRequest) obj;
        return C5964j.m2157a(this.current, wQSQCategoryVideoRequest.current) && C5964j.m2157a(this.category_id, wQSQCategoryVideoRequest.category_id) && C5964j.m2157a(this.user_id, wQSQCategoryVideoRequest.user_id) && C5964j.m2157a(this.page, wQSQCategoryVideoRequest.page) && C5964j.m2157a(this.type, wQSQCategoryVideoRequest.type);
    }

    public final String getCategory_id() {
        return this.category_id;
    }

    public final String getCurrent() {
        return this.current;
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
        return this.type.hashCode() + outline.m3647S(this.page, outline.m3647S(this.user_id, outline.m3647S(this.category_id, this.current.hashCode() * 31, 31), 31), 31);
    }

    public String toString() {
        StringBuilder T = outline.m3646T("WQSQCategoryVideoRequest(current=");
        T.append(this.current);
        T.append(", category_id=");
        T.append(this.category_id);
        T.append(", user_id=");
        T.append(this.user_id);
        T.append(", page=");
        T.append(this.page);
        T.append(", type=");
        return outline.m3654L(T, this.type, ')');
    }

    public /* synthetic */ WQSQCategoryVideoRequest(String str, String str2, String str3, String str4, String str5, int i, DefaultConstructorMarker fVar) {
        this(str, str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? "10" : str4, str5);
    }
}
