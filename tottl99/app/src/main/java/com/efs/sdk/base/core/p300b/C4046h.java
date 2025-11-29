package com.efs.sdk.base.core.p300b;

import com.efs.sdk.base.core.p300b.C4035a;
import com.efs.sdk.base.core.p301c.HandlerC4048b;
import com.efs.sdk.base.core.p304d.C4073b;
import com.efs.sdk.base.core.util.C4103b;
import java.io.File;

/* renamed from: com.efs.sdk.base.core.b.h */
/* loaded from: classes.dex */
public final class C4046h implements AbstractC4043f {
    @Override // com.efs.sdk.base.core.p300b.AbstractC4043f
    /* renamed from: a */
    public final boolean mo14424a(File file) {
        C4035a unused;
        C4073b m17896b = C4103b.m17896b(file.getName());
        if (m17896b != null) {
            return !"wa".equals(m17896b.f15245a.f15238a) && !HandlerC4048b.m17768a().mo14427a(m17896b.f15245a.f15238a, file.length());
        }
        unused = C4035a.C4037b.f15156a;
        C4035a.m17740b(file);
        return true;
    }
}
