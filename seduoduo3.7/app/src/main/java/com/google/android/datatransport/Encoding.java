package com.google.android.datatransport;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* loaded from: classes.dex */
public final class Encoding {

    /* renamed from: a */
    public final String f13301a;

    public Encoding(@NonNull String str) {
        if (str != null) {
            this.f13301a = str;
            return;
        }
        throw new NullPointerException("name is null");
    }

    /* renamed from: a */
    public static Encoding m31182a(@NonNull String str) {
        return new Encoding(str);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Encoding)) {
            return false;
        }
        return this.f13301a.equals(((Encoding) obj).f13301a);
    }

    public int hashCode() {
        return this.f13301a.hashCode() ^ 1000003;
    }

    @NonNull
    public String toString() {
        return "Encoding{name=\"" + this.f13301a + "\"}";
    }

    /* renamed from: a */
    public String m31183a() {
        return this.f13301a;
    }
}
