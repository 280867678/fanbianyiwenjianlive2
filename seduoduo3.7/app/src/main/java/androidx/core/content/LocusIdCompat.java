package androidx.core.content;

import android.content.LocusId;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* loaded from: classes.dex */
public final class LocusIdCompat {

    /* renamed from: a */
    public final String f3204a;

    /* renamed from: b */
    public final LocusId f3205b;

    /* loaded from: classes.dex */
    private static class Api29Impl {
    }

    @NonNull
    /* renamed from: a */
    public final String m40129a() {
        int length = this.f3204a.length();
        return length + "_chars";
    }

    @NonNull
    /* renamed from: b */
    public LocusId m40128b() {
        return this.f3205b;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || LocusIdCompat.class != obj.getClass()) {
            return false;
        }
        LocusIdCompat locusIdCompat = (LocusIdCompat) obj;
        String str = this.f3204a;
        if (str == null) {
            return locusIdCompat.f3204a == null;
        }
        return str.equals(locusIdCompat.f3204a);
    }

    public int hashCode() {
        String str = this.f3204a;
        return 31 + (str == null ? 0 : str.hashCode());
    }

    @NonNull
    public String toString() {
        return "LocusIdCompat[" + m40129a() + "]";
    }
}
