package com.android.p331dx;

import com.android.p331dx.rop.code.Rop;
import com.android.p331dx.rop.code.Rops;
import com.android.p331dx.rop.type.TypeList;

/* renamed from: com.android.dx.Comparison */
/* loaded from: classes.dex */
public enum Comparison {
    LT { // from class: com.android.dx.Comparison.1
        @Override // com.android.p331dx.Comparison
        /* renamed from: a */
        public Rop mo35088a(TypeList typeList) {
            return Rops.m33880h(typeList);
        }
    },
    LE { // from class: com.android.dx.Comparison.2
        @Override // com.android.p331dx.Comparison
        /* renamed from: a */
        public Rop mo35088a(TypeList typeList) {
            return Rops.m33882g(typeList);
        }
    },
    EQ { // from class: com.android.dx.Comparison.3
        @Override // com.android.p331dx.Comparison
        /* renamed from: a */
        public Rop mo35088a(TypeList typeList) {
            return Rops.m33891d(typeList);
        }
    },
    GE { // from class: com.android.dx.Comparison.4
        @Override // com.android.p331dx.Comparison
        /* renamed from: a */
        public Rop mo35088a(TypeList typeList) {
            return Rops.m33888e(typeList);
        }
    },
    GT { // from class: com.android.dx.Comparison.5
        @Override // com.android.p331dx.Comparison
        /* renamed from: a */
        public Rop mo35088a(TypeList typeList) {
            return Rops.m33885f(typeList);
        }
    },
    NE { // from class: com.android.dx.Comparison.6
        @Override // com.android.p331dx.Comparison
        /* renamed from: a */
        public Rop mo35088a(TypeList typeList) {
            return Rops.m33878i(typeList);
        }
    };

    /* renamed from: a */
    public abstract Rop mo35088a(TypeList typeList);
}
