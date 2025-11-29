package com.android.p331dx;

import com.android.p331dx.rop.code.Rop;
import com.android.p331dx.rop.code.Rops;
import com.android.p331dx.rop.type.TypeList;

/* renamed from: com.android.dx.BinaryOp */
/* loaded from: classes.dex */
public enum BinaryOp {
    ADD { // from class: com.android.dx.BinaryOp.1
        @Override // com.android.p331dx.BinaryOp
        /* renamed from: a */
        public Rop mo35131a(TypeList typeList) {
            return Rops.m33902a(typeList);
        }
    },
    SUBTRACT { // from class: com.android.dx.BinaryOp.2
        @Override // com.android.p331dx.BinaryOp
        /* renamed from: a */
        public Rop mo35131a(TypeList typeList) {
            return Rops.m33866o(typeList);
        }
    },
    MULTIPLY { // from class: com.android.dx.BinaryOp.3
        @Override // com.android.p331dx.BinaryOp
        /* renamed from: a */
        public Rop mo35131a(TypeList typeList) {
            return Rops.m33876j(typeList);
        }
    },
    DIVIDE { // from class: com.android.dx.BinaryOp.4
        @Override // com.android.p331dx.BinaryOp
        /* renamed from: a */
        public Rop mo35131a(TypeList typeList) {
            return Rops.m33894c(typeList);
        }
    },
    REMAINDER { // from class: com.android.dx.BinaryOp.5
        @Override // com.android.p331dx.BinaryOp
        /* renamed from: a */
        public Rop mo35131a(TypeList typeList) {
            return Rops.m33872l(typeList);
        }
    },
    AND { // from class: com.android.dx.BinaryOp.6
        @Override // com.android.p331dx.BinaryOp
        /* renamed from: a */
        public Rop mo35131a(TypeList typeList) {
            return Rops.m33897b(typeList);
        }
    },
    OR { // from class: com.android.dx.BinaryOp.7
        @Override // com.android.p331dx.BinaryOp
        /* renamed from: a */
        public Rop mo35131a(TypeList typeList) {
            return Rops.m33874k(typeList);
        }
    },
    XOR { // from class: com.android.dx.BinaryOp.8
        @Override // com.android.p331dx.BinaryOp
        /* renamed from: a */
        public Rop mo35131a(TypeList typeList) {
            return Rops.m33862q(typeList);
        }
    },
    SHIFT_LEFT { // from class: com.android.dx.BinaryOp.9
        @Override // com.android.p331dx.BinaryOp
        /* renamed from: a */
        public Rop mo35131a(TypeList typeList) {
            return Rops.m33870m(typeList);
        }
    },
    SHIFT_RIGHT { // from class: com.android.dx.BinaryOp.10
        @Override // com.android.p331dx.BinaryOp
        /* renamed from: a */
        public Rop mo35131a(TypeList typeList) {
            return Rops.m33868n(typeList);
        }
    },
    UNSIGNED_SHIFT_RIGHT { // from class: com.android.dx.BinaryOp.11
        @Override // com.android.p331dx.BinaryOp
        /* renamed from: a */
        public Rop mo35131a(TypeList typeList) {
            return Rops.m33864p(typeList);
        }
    };

    /* renamed from: a */
    public abstract Rop mo35131a(TypeList typeList);
}
