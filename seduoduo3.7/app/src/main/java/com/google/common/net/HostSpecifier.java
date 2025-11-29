package com.google.common.net;

import com.google.common.annotations.Beta;
import com.google.common.annotations.GwtIncompatible;

@Beta
@GwtIncompatible
/* loaded from: classes2.dex */
public final class HostSpecifier {

    /* renamed from: a */
    public final String f26091a;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof HostSpecifier) {
            return this.f26091a.equals(((HostSpecifier) obj).f26091a);
        }
        return false;
    }

    public int hashCode() {
        return this.f26091a.hashCode();
    }

    public String toString() {
        return this.f26091a;
    }
}
