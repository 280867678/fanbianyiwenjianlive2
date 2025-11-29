package com.google.android.datatransport.cct.p336a;

import androidx.annotation.NonNull;
import java.util.List;

/* renamed from: com.google.android.datatransport.cct.a.zze */
/* loaded from: classes.dex */
public final class zze extends zzo {

    /* renamed from: a */
    public final List<zzr> f13337a;

    public zze(List<zzr> list) {
        if (list != null) {
            this.f13337a = list;
            return;
        }
        throw new NullPointerException("Null logRequests");
    }

    @Override // com.google.android.datatransport.cct.p336a.zzo
    @NonNull
    /* renamed from: a */
    public List<zzr> mo31153a() {
        return this.f13337a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzo) {
            return this.f13337a.equals(((zzo) obj).mo31153a());
        }
        return false;
    }

    public int hashCode() {
        return this.f13337a.hashCode() ^ 1000003;
    }

    public String toString() {
        return "BatchedLogRequest{logRequests=" + this.f13337a + "}";
    }
}
