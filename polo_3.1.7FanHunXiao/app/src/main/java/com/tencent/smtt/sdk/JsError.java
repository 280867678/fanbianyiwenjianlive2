package com.tencent.smtt.sdk;

import com.tencent.smtt.export.external.jscore.interfaces.IX5JsError;

/* loaded from: classes2.dex */
public class JsError {

    /* renamed from: a */
    public final IX5JsError f10760a;

    public JsError(IX5JsError iX5JsError) {
        this.f10760a = iX5JsError;
    }

    public String getMessage() {
        return this.f10760a.getMessage();
    }

    public String getStack() {
        return this.f10760a.getStack();
    }
}
