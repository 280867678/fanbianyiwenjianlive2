package com.google.android.gms.internal;

import java.io.IOException;

enum zzfje {
    LOOSE {
        /* access modifiers changed from: package-private */
        @Override // com.google.android.gms.internal.zzfje
        public final Object zza(zzffb zzffb) throws IOException {
            return zzffb.readString();
        }
    },
    STRICT {
        /* access modifiers changed from: package-private */
        @Override // com.google.android.gms.internal.zzfje
        public final Object zza(zzffb zzffb) throws IOException {
            return zzffb.zzcwa();
        }
    },
    LAZY {
        /* access modifiers changed from: package-private */
        @Override // com.google.android.gms.internal.zzfje
        public final Object zza(zzffb zzffb) throws IOException {
            return zzffb.zzcwb();
        }
    };

    /* synthetic */ zzfje(zzfix zzfix) {
        this();
    }

    /* access modifiers changed from: package-private */
    public abstract Object zza(zzffb zzffb) throws IOException;
}
