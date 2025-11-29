package com.efs.sdk.base.core.p304b;

import com.efs.sdk.base.core.p304b.C4129a;
import com.efs.sdk.base.core.p305c.HandlerC4142b;
import com.efs.sdk.base.core.p308d.C4167b;
import com.efs.sdk.base.core.util.C4197b;
import java.io.File;

/* renamed from: com.efs.sdk.base.core.b.h */
/* loaded from: classes.dex */
public final class C4140h implements AbstractC4137f {
    @Override // com.efs.sdk.base.core.p304b.AbstractC4137f
    /* renamed from: a */
    public final boolean mo13571a(File file) {
        C4129a unused;
        C4167b m13450b = C4197b.m13450b(file.getName());
        if (m13450b != null) {
            return !"wa".equals(m13450b.f15429a.f15422a) && !HandlerC4142b.m13570a().m13568a(m13450b.f15429a.f15422a, file.length());
        }
        unused = C4129a.C4131b.f15340a;
        C4129a.m13585b(file);
        return true;
    }
}
