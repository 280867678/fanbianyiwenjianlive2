package com.efs.sdk.base.core.p304e.p305a;

import com.efs.sdk.base.core.config.p301a.C4084c;
import com.efs.sdk.base.core.controller.ControllerCenter;
import com.efs.sdk.base.core.p299b.AbstractC4063e;
import com.efs.sdk.base.core.p299b.C4056a;
import com.efs.sdk.base.core.p299b.HandlerC4060c;
import com.efs.sdk.base.core.p303d.C4093a;
import com.efs.sdk.base.core.p303d.C4094b;
import com.efs.sdk.base.core.p306f.C4114f;

/* renamed from: com.efs.sdk.base.core.e.a.b */
/* loaded from: classes.dex */
public final class C4099b extends AbstractC4098a {
    @Override // com.efs.sdk.base.core.p304e.p305a.AbstractC4098a
    /* renamed from: a */
    public final void mo12596a(C4094b c4094b) {
        C4056a c4056a;
        AbstractC4063e m12671a;
        byte[] bArr;
        C4114f c4114f;
        if (c4094b.f15257b.f15260a) {
            m12598b(c4094b);
            return;
        }
        c4056a = C4056a.C4058b.f15167a;
        if ("wa".equals(c4094b.f15256a.f15249a) || HandlerC4060c.m12670a().f15169a) {
            C4093a c4093a = c4094b.f15256a;
            if ((c4093a.f15251c == 0 && ((bArr = c4094b.f15258c) == null || bArr.length == 0)) || (m12671a = c4056a.f15165c.m12671a(c4093a.f15250b)) == null) {
                return;
            }
            m12671a.mo12668a(c4094b);
            return;
        }
        if (!c4056a.f15163a) {
            c4114f = C4114f.C4115a.f15287a;
            int i = C4084c.m12636a().f15226d.f15216a;
            if (c4114f.f15284b != null || ControllerCenter.getGlobalEnvStruct().isEnableWaStat()) {
                c4114f.f15284b.send(c4114f.m12585a("disk_limit", i));
            }
        }
        c4056a.f15163a = true;
    }
}
