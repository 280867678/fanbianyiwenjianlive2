package com.googlecode.mp4parser.p249d.p250a;

import java.util.Arrays;
import java.util.List;

/* renamed from: com.googlecode.mp4parser.d.a.g */
/* loaded from: classes4.dex */
public class C7451g {

    /* renamed from: a */
    public C7450f[] f24841a;

    /* renamed from: b */
    public C7450f[] f24842b;

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("ScalingMatrix{ScalingList4x4=");
        C7450f[] fVarArr = this.f24841a;
        List list = null;
        sb.append(fVarArr == null ? null : Arrays.asList(fVarArr));
        sb.append("\n, ScalingList8x8=");
        C7450f[] fVarArr2 = this.f24842b;
        if (fVarArr2 != null) {
            list = Arrays.asList(fVarArr2);
        }
        sb.append(list);
        sb.append("\n");
        sb.append('}');
        return sb.toString();
    }
}
