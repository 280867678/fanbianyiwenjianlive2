package com.android.p331dx.dex.code;

import com.android.dex.util.ExceptionWithContext;
import com.android.p331dx.rop.cst.Constant;
import com.android.p331dx.rop.cst.CstBaseMethodRef;
import com.android.p331dx.rop.cst.CstCallSiteRef;
import com.android.p331dx.rop.cst.CstProtoRef;
import com.android.p331dx.util.AnnotatedOutput;
import com.android.p331dx.util.FixedSizeList;
import java.util.ArrayList;

/* renamed from: com.android.dx.dex.code.DalvInsnList */
/* loaded from: classes.dex */
public final class DalvInsnList extends FixedSizeList {

    /* renamed from: c */
    public final int f9641c;

    public DalvInsnList(int i, int i2) {
        super(i);
        this.f9641c = i2;
    }

    /* renamed from: a */
    public static DalvInsnList m34520a(ArrayList<DalvInsn> arrayList, int i) {
        int size = arrayList.size();
        DalvInsnList dalvInsnList = new DalvInsnList(size, i);
        for (int i2 = 0; i2 < size; i2++) {
            dalvInsnList.m34523a(i2, arrayList.get(i2));
        }
        dalvInsnList.mo33273j();
        return dalvInsnList;
    }

    public DalvInsn get(int i) {
        return (DalvInsn) m33318c(i);
    }

    /* renamed from: r */
    public int m34519r() {
        int size = size();
        if (size == 0) {
            return 0;
        }
        return get(size - 1).m34530g();
    }

    /* renamed from: s */
    public int m34518s() {
        int i;
        int size = size();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            DalvInsn dalvInsn = (DalvInsn) m33318c(i3);
            boolean z = true;
            if (dalvInsn instanceof CstInsn) {
                Constant n = ((CstInsn) dalvInsn).m34553n();
                if (n instanceof CstBaseMethodRef) {
                    CstBaseMethodRef cstBaseMethodRef = (CstBaseMethodRef) n;
                    if (dalvInsn.m34529h().m34516a() != 113) {
                        z = false;
                    }
                    i = cstBaseMethodRef.m33838a(z);
                } else {
                    i = n instanceof CstCallSiteRef ? ((CstCallSiteRef) n).m33825j().m33743d().m33731r() : 0;
                }
            } else if (!(dalvInsn instanceof MultiCstInsn)) {
                continue;
            } else if (dalvInsn.m34529h().m34516a() == 250) {
                i = ((CstProtoRef) ((MultiCstInsn) dalvInsn).m34449c(1)).m33780i().m33743d().m33731r() + 1;
            } else {
                throw new RuntimeException("Expecting invoke-polymorphic");
            }
            if (i > i2) {
                i2 = i;
            }
        }
        return i2;
    }

    /* renamed from: t */
    public int m34517t() {
        return this.f9641c;
    }

    /* renamed from: a */
    public void m34523a(int i, DalvInsn dalvInsn) {
        m33322a(i, (Object) dalvInsn);
    }

    /* renamed from: a */
    public void m34522a(AnnotatedOutput annotatedOutput) {
        int a = annotatedOutput.mo33270a();
        int size = size();
        if (annotatedOutput.mo33334e()) {
            boolean c = annotatedOutput.mo33336c();
            for (int i = 0; i < size; i++) {
                DalvInsn dalvInsn = (DalvInsn) m33318c(i);
                int b = dalvInsn.mo34363b() * 2;
                String a2 = (b != 0 || c) ? dalvInsn.m34537a("  ", annotatedOutput.mo33337b(), true) : null;
                if (a2 != null) {
                    annotatedOutput.mo33342a(b, a2);
                } else if (b != 0) {
                    annotatedOutput.mo33342a(b, "");
                }
            }
        }
        for (int i2 = 0; i2 < size; i2++) {
            DalvInsn dalvInsn2 = (DalvInsn) m33318c(i2);
            try {
                dalvInsn2.mo34364a(annotatedOutput);
            } catch (RuntimeException e) {
                throw ExceptionWithContext.m35147a(e, "...while writing " + dalvInsn2);
            }
        }
        int a3 = (annotatedOutput.mo33270a() - a) / 2;
        if (a3 != m34519r()) {
            throw new RuntimeException("write length mismatch; expected " + m34519r() + " but actually wrote " + a3);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0026 A[Catch: IOException -> 0x0030, TryCatch #0 {IOException -> 0x0030, blocks: (B:4:0x000d, B:9:0x001e, B:11:0x0026, B:12:0x0029, B:13:0x002c), top: B:18:0x000d }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0029 A[SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m34521a(java.io.Writer r5, java.lang.String r6, boolean r7) {
        /*
            r4 = this;
            com.android.dx.util.IndentingWriter r0 = new com.android.dx.util.IndentingWriter
            r1 = 0
            r0.<init>(r5, r1, r6)
            int r5 = r4.size()
            r6 = 0
        Lb:
            if (r6 >= r5) goto L2c
            java.lang.Object r2 = r4.m33318c(r6)     // Catch: java.io.IOException -> L30
            com.android.dx.dex.code.DalvInsn r2 = (com.android.p331dx.dex.code.DalvInsn) r2     // Catch: java.io.IOException -> L30
            int r3 = r2.mo34363b()     // Catch: java.io.IOException -> L30
            if (r3 != 0) goto L1e
            if (r7 == 0) goto L1c
            goto L1e
        L1c:
            r2 = 0
            goto L24
        L1e:
            java.lang.String r3 = ""
            java.lang.String r2 = r2.m34537a(r3, r1, r7)     // Catch: java.io.IOException -> L30
        L24:
            if (r2 == 0) goto L29
            r0.write(r2)     // Catch: java.io.IOException -> L30
        L29:
            int r6 = r6 + 1
            goto Lb
        L2c:
            r0.flush()     // Catch: java.io.IOException -> L30
            return
        L30:
            r5 = move-exception
            java.lang.RuntimeException r6 = new java.lang.RuntimeException
            r6.<init>(r5)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.p331dx.dex.code.DalvInsnList.m34521a(java.io.Writer, java.lang.String, boolean):void");
    }
}
