package com.google.android.exoplayer2.util;

import java.util.concurrent.CancellationException;

/* loaded from: classes5.dex */
public final class d10 extends CancellationException implements AbstractC1802qz<d10> {
    public final c10 OooO0Oo;

    public d10(String str, Throwable th, c10 c10Var) {
        super(str);
        this.OooO0Oo = c10Var;
        if (th != null) {
            initCause(th);
        }
    }

    /* renamed from: OooO0O0 */
    public d10 OooO00o() {
        if (!c00.OooO0OO()) {
            return null;
        }
        String message = getMessage();
        C1907tw.OooO0OO(message);
        return new d10(message, this, this.OooO0Oo);
    }

    public boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof d10) {
                d10 d10Var = (d10) obj;
                if (!C1907tw.OooO00o(d10Var.getMessage(), getMessage()) || !C1907tw.OooO00o(d10Var.OooO0Oo, this.OooO0Oo) || !C1907tw.OooO00o(d10Var.getCause(), getCause())) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // java.lang.Throwable
    public Throwable fillInStackTrace() {
        if (c00.OooO0OO()) {
            return super.fillInStackTrace();
        }
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    public int hashCode() {
        String message = getMessage();
        C1907tw.OooO0OO(message);
        int hashCode = ((message.hashCode() * 31) + this.OooO0Oo.hashCode()) * 31;
        Throwable cause = getCause();
        return hashCode + (cause != null ? cause.hashCode() : 0);
    }

    @Override // java.lang.Throwable
    public String toString() {
        return super.toString() + "; job=" + this.OooO0Oo;
    }
}
