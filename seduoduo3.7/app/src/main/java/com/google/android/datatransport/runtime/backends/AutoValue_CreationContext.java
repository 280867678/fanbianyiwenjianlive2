package com.google.android.datatransport.runtime.backends;

import android.content.Context;
import androidx.annotation.NonNull;
import com.google.android.datatransport.runtime.time.Clock;

/* loaded from: classes.dex */
public final class AutoValue_CreationContext extends CreationContext {

    /* renamed from: a */
    public final Context f13513a;

    /* renamed from: b */
    public final Clock f13514b;

    /* renamed from: c */
    public final Clock f13515c;

    /* renamed from: d */
    public final String f13516d;

    public AutoValue_CreationContext(Context context, Clock clock, Clock clock2, String str) {
        if (context != null) {
            this.f13513a = context;
            if (clock != null) {
                this.f13514b = clock;
                if (clock2 != null) {
                    this.f13515c = clock2;
                    if (str != null) {
                        this.f13516d = str;
                        return;
                    }
                    throw new NullPointerException("Null backendName");
                }
                throw new NullPointerException("Null monotonicClock");
            }
            throw new NullPointerException("Null wallClock");
        }
        throw new NullPointerException("Null applicationContext");
    }

    @Override // com.google.android.datatransport.runtime.backends.CreationContext
    /* renamed from: a */
    public Context mo31014a() {
        return this.f13513a;
    }

    @Override // com.google.android.datatransport.runtime.backends.CreationContext
    @NonNull
    /* renamed from: b */
    public String mo31012b() {
        return this.f13516d;
    }

    @Override // com.google.android.datatransport.runtime.backends.CreationContext
    /* renamed from: c */
    public Clock mo31011c() {
        return this.f13515c;
    }

    @Override // com.google.android.datatransport.runtime.backends.CreationContext
    /* renamed from: d */
    public Clock mo31010d() {
        return this.f13514b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CreationContext)) {
            return false;
        }
        CreationContext creationContext = (CreationContext) obj;
        return this.f13513a.equals(creationContext.mo31014a()) && this.f13514b.equals(creationContext.mo31010d()) && this.f13515c.equals(creationContext.mo31011c()) && this.f13516d.equals(creationContext.mo31012b());
    }

    public int hashCode() {
        return ((((((this.f13513a.hashCode() ^ 1000003) * 1000003) ^ this.f13514b.hashCode()) * 1000003) ^ this.f13515c.hashCode()) * 1000003) ^ this.f13516d.hashCode();
    }

    public String toString() {
        return "CreationContext{applicationContext=" + this.f13513a + ", wallClock=" + this.f13514b + ", monotonicClock=" + this.f13515c + ", backendName=" + this.f13516d + "}";
    }
}
