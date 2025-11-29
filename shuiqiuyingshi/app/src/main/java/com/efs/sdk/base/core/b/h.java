package com.efs.sdk.base.core.b;

import com.efs.sdk.base.core.b.a;
import java.io.File;

/* loaded from: classes7.dex */
public final class h implements f {
    @Override // com.efs.sdk.base.core.b.f
    public final boolean a(File file) {
        a unused;
        com.efs.sdk.base.core.d.b b2 = com.efs.sdk.base.core.util.b.b(file.getName());
        if (b2 != null) {
            return !"wa".equals(b2.f1209a.f1207a) && !com.efs.sdk.base.core.c.b.a().a(b2.f1209a.f1207a, file.length());
        }
        unused = a.b.f1167a;
        a.b(file);
        return true;
    }
}
