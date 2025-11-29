package com;

import arm.jj;
import java.io.IOException;
import java.io.StringWriter;

/* compiled from: ۖۖۢۖۢۖۖۢۖۢۢۖۢۖۢۖۢۢۖۢۢۢۖۢۢۢۢۖۖۖ */
/* renamed from: com.mz */
/* loaded from: classes6.dex */
public abstract class AbstractC8512mz {
    /* renamed from: a */
    public C11496sW m42205a() {
        if (this instanceof C11496sW) {
            return (C11496sW) this;
        }
        throw new IllegalStateException("Not a JSON Primitive: " + this);
    }

    public String toString() {
        try {
            StringWriter stringWriter = new StringWriter();
            jj hqVar = new C7606hq(stringWriter);
            hqVar.f25365e = true;
            C11478sE.f39255X.m67778a(hqVar, this);
            return stringWriter.toString();
        } catch (IOException e) {
            throw new AssertionError(e);
        }
    }
}
