package com.taobao.sophix.p371b;

import com.taobao.sophix.listener.PatchLoadStatusListener;
import com.taobao.sophix.p371b.p372a.AbstractC6353a;
import com.taobao.sophix.p371b.p372a.p373a.C6355b;
import com.taobao.sophix.p371b.p372a.p374b.C6359b;
import com.taobao.sophix.p375c.C6365c;
import com.taobao.sophix.p380e.C6380e;
import com.taobao.sophix.p380e.C6386j;
import java.io.File;

/* renamed from: com.taobao.sophix.b.a */
/* loaded from: classes.dex */
public class C6352a {
    /* renamed from: a */
    public boolean mo23312a(File file, boolean z, PatchLoadStatusListener patchLoadStatusListener, C6365c c6365c) {
        C6380e.m27488b("DexManager", "patch", "supportHotfix", Boolean.valueOf(z));
        AbstractC6353a c6359b = z ? new C6359b() : new C6355b(patchLoadStatusListener, c6365c);
        C6386j.m27514b(C6360b.f23514b, "happ_ishotfix", z);
        return c6359b.mo23313a(file);
    }
}
