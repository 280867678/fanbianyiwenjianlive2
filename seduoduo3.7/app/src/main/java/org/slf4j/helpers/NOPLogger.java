package org.slf4j.helpers;

/* loaded from: classes3.dex */
public class NOPLogger extends MarkerIgnoringBase {

    /* renamed from: b */
    public static final NOPLogger f44439b = new NOPLogger();

    @Override // org.slf4j.Logger
    /* renamed from: a */
    public final void mo269a(String str) {
    }

    @Override // org.slf4j.Logger
    /* renamed from: a */
    public final void mo268a(String str, Throwable th) {
    }

    @Override // org.slf4j.helpers.NamedLoggerBase
    public String getName() {
        return "NOP";
    }
}
