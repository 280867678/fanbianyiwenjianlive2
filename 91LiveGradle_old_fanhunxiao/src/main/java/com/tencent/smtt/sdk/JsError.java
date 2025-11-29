package com.tencent.smtt.sdk;

import com.tencent.smtt.export.external.jscore.interfaces.IX5JsError;

public class JsError {

    /* renamed from: a */
    private final IX5JsError f2105a;

    protected JsError(IX5JsError iX5JsError) {
        this.f2105a = iX5JsError;
    }

    public String getMessage() {
        return this.f2105a.getMessage();
    }

    public String getStack() {
        return this.f2105a.getStack();
    }
}
