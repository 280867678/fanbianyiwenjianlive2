package com.tencent.smtt.sdk;

import com.tencent.smtt.export.external.jscore.interfaces.IX5JsError;

/* loaded from: classes3.dex */
public class JsError {

    /* renamed from: a */
    private final IX5JsError f661a;

    public JsError(IX5JsError iX5JsError) {
        this.f661a = iX5JsError;
    }

    public String getMessage() {
        return this.f661a.getMessage();
    }

    public String getStack() {
        return this.f661a.getStack();
    }
}
