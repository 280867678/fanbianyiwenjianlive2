package com.qq.ssw.v2.nidongde.engine.aiqu.model.request;

/* renamed from: com.qq.ssw.v2.nidongde.engine.aiqu.model.request.AiQuHomeRequest */
/* loaded from: classes.dex */
public class AiQuHomeRequest {
    private String classifyId;
    private int pageNo;
    private int pageSize = 20;
    private String sort = "time";

    public AiQuHomeRequest(String str, int i) {
        this.classifyId = str;
        this.pageNo = i;
    }
}
