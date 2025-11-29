package com.taobao.sophix.p375b;

import com.taobao.sophix.listener.PatchLoadStatusListener;
import com.taobao.sophix.p375b.p376a.AbstractC6722a;
import com.taobao.sophix.p375b.p376a.p377a.C6724b;
import com.taobao.sophix.p375b.p376a.p378b.C6728b;
import com.taobao.sophix.p379c.C6734c;
import com.taobao.sophix.p384e.C6749e;
import com.taobao.sophix.p384e.C6755j;
import java.io.File;

/* renamed from: com.taobao.sophix.b.a */
/* loaded from: classes.dex */
public class C6721a {
    /* renamed from: a */
    public boolean m4878a(File file, boolean z, PatchLoadStatusListener patchLoadStatusListener, C6734c c6734c) {
        C6749e.m4744b("DexManager", "patch", "supportHotfix", Boolean.valueOf(z));
        AbstractC6722a c6728b = z ? new C6728b() : new C6724b(patchLoadStatusListener, c6734c);
        C6755j.m4719b(C6729b.f26429b, "happ_ishotfix", z);
        return c6728b.mo4837a(file);
    }
}
