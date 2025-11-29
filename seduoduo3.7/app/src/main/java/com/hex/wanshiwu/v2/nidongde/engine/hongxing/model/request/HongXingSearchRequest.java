package com.hex.wanshiwu.v2.nidongde.engine.hongxing.model.request;

/* renamed from: com.hex.wanshiwu.v2.nidongde.engine.hongxing.model.request.HongXingSearchRequest */
/* loaded from: classes2.dex */
public class HongXingSearchRequest {
    public String keyword;
    public String page;
    public String page_size = "10";

    public HongXingSearchRequest(String str, String str2) {
        this.keyword = str;
        this.page = str2;
    }

    public String getKeyword() {
        return this.keyword;
    }

    public String getPage() {
        return this.page;
    }

    public String getPageSize() {
        return this.page_size;
    }

    public void setKeyword(String str) {
        this.keyword = str;
    }

    public void setPage(String str) {
        this.page = str;
    }

    public void setPageSize(String str) {
        this.page_size = str;
    }

    public HongXingSearchRequest() {
    }
}
