package com.taobao.sophix.p370b;

import com.taobao.sophix.listener.PatchLoadStatusListener;
import com.taobao.sophix.p370b.p371a.AbstractC6380a;
import com.taobao.sophix.p370b.p371a.p372a.C6382b;
import com.taobao.sophix.p370b.p371a.p373b.C6386b;
import com.taobao.sophix.p374c.C6392c;
import com.taobao.sophix.p379e.C6407e;
import com.taobao.sophix.p379e.C6413j;
import java.io.File;

/* renamed from: com.taobao.sophix.b.a */
/* loaded from: classes.dex */
public class C6379a {
    /* renamed from: a */
    public boolean m4749a(File file, boolean z, PatchLoadStatusListener patchLoadStatusListener, C6392c c6392c) {
        C6407e.m4615b("DexManager", "patch", "supportHotfix", Boolean.valueOf(z));
        AbstractC6380a c6386b = z ? new C6386b() : new C6382b(patchLoadStatusListener, c6392c);
        C6413j.m4590b(C6387b.f25671b, "happ_ishotfix", z);
        return c6386b.mo4708a(file);
    }
}
