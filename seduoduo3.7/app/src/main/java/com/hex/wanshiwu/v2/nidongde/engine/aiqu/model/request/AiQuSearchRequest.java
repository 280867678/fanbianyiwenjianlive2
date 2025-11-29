package com.hex.wanshiwu.v2.nidongde.engine.aiqu.model.request;

/* renamed from: com.hex.wanshiwu.v2.nidongde.engine.aiqu.model.request.AiQuSearchRequest */
/* loaded from: classes2.dex */
public class AiQuSearchRequest {
    public String keywords;
    public long pageNo;
    public long pageSize = 20;
    public String tagId = "";

    public AiQuSearchRequest(String str, long j) {
        this.keywords = str;
        this.pageNo = j;
    }
}
