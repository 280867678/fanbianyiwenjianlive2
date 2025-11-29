package com.hex.wanshiwu.v2.nidongde.engine.yaboyule.model.search;

/* renamed from: com.hex.wanshiwu.v2.nidongde.engine.yaboyule.model.search.YaBoYuLeSearchResponse */
/* loaded from: classes2.dex */
public class YaBoYuLeSearchResponse {
    public String message;
    public Result result;
    public long status;

    public String getMessage() {
        return this.message;
    }

    public Result getResult() {
        return this.result;
    }

    public long getStatus() {
        return this.status;
    }

    public void setMessage(String str) {
        this.message = str;
    }

    public void setResult(Result result) {
        this.result = result;
    }

    public void setStatus(long j) {
        this.status = j;
    }
}
