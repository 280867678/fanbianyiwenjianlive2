package com.tencent.smtt.sdk;

import com.tencent.smtt.export.external.jscore.interfaces.IX5JsError;

/* loaded from: classes5.dex */
public class JsError {

    /* renamed from: a */
    private final IX5JsError f45812a;

    /* JADX INFO: Access modifiers changed from: protected */
    public JsError(IX5JsError iX5JsError) {
        this.f45812a = iX5JsError;
    }

    public String getMessage() {
        return this.f45812a.getMessage();
    }

    public String getStack() {
        return this.f45812a.getStack();
    }
}
