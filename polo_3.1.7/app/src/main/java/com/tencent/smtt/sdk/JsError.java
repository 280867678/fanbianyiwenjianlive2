package com.tencent.smtt.sdk;

import com.tencent.smtt.export.external.jscore.interfaces.IX5JsError;

/* loaded from: classes2.dex */
public class JsError {

    /* renamed from: a  reason: collision with root package name */
    public final IX5JsError f6742a;

    public JsError(IX5JsError iX5JsError) {
        this.f6742a = iX5JsError;
    }

    public String getMessage() {
        return this.f6742a.getMessage();
    }

    public String getStack() {
        return this.f6742a.getStack();
    }
}
