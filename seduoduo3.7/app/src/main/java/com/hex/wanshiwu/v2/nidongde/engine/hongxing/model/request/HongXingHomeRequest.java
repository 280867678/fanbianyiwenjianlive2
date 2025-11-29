package com.hex.wanshiwu.v2.nidongde.engine.hongxing.model.request;

/* renamed from: com.hex.wanshiwu.v2.nidongde.engine.hongxing.model.request.HongXingHomeRequest */
/* loaded from: classes2.dex */
public class HongXingHomeRequest {
    public String cate_id;
    public String page;
    public String page_size = "10";

    public HongXingHomeRequest() {
    }

    public String getCateId() {
        return this.cate_id;
    }

    public String getPage() {
        return this.page;
    }

    public String getPageSize() {
        return this.page_size;
    }

    public void setCateId(String str) {
        this.cate_id = str;
    }

    public void setPage(String str) {
        this.page = str;
    }

    public void setPageSize(String str) {
        this.page_size = str;
    }

    public HongXingHomeRequest(String str, String str2) {
        this.cate_id = str;
        this.page = str2;
    }
}
