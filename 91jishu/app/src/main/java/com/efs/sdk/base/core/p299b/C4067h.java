package com.efs.sdk.base.core.p299b;

import com.efs.sdk.base.core.p299b.C4056a;
import com.efs.sdk.base.core.p300c.HandlerC4069b;
import com.efs.sdk.base.core.p303d.C4094b;
import com.efs.sdk.base.core.util.C4124b;
import java.io.File;

/* renamed from: com.efs.sdk.base.core.b.h */
/* loaded from: classes.dex */
public final class C4067h implements AbstractC4064f {
    @Override // com.efs.sdk.base.core.p299b.AbstractC4064f
    /* renamed from: a */
    public final boolean mo12660a(File file) {
        C4056a unused;
        C4094b m12539b = C4124b.m12539b(file.getName());
        if (m12539b != null) {
            return !"wa".equals(m12539b.f15256a.f15249a) && !HandlerC4069b.m12659a().m12657a(m12539b.f15256a.f15249a, file.length());
        }
        unused = C4056a.C4058b.f15167a;
        C4056a.m12674b(file);
        return true;
    }
}
