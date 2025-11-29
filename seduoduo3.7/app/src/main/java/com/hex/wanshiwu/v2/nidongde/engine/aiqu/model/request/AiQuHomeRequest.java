package com.hex.wanshiwu.v2.nidongde.engine.aiqu.model.request;

/* renamed from: com.hex.wanshiwu.v2.nidongde.engine.aiqu.model.request.AiQuHomeRequest */
/* loaded from: classes2.dex */
public class AiQuHomeRequest {
    public String classifyId;
    public int pageNo;
    public int pageSize = 20;
    public String sort = "time";

    public AiQuHomeRequest(String str, int i) {
        this.classifyId = str;
        this.pageNo = i;
    }
}
