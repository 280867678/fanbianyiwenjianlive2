package com.xiaomi.push.service;

import com.xiaomi.p442a.p443a.p444a.AbstractC16662c;
import com.xiaomi.push.C17048ie;
import com.xiaomi.push.C17063it;
import com.xiaomi.push.C17076je;

/* renamed from: com.xiaomi.push.service.bh */
/* loaded from: classes3.dex */
public class C17164bh {

    /* renamed from: a */
    private static AbstractC17166b f54676a;

    /* renamed from: b */
    private static AbstractC17165a f54677b;

    /* renamed from: com.xiaomi.push.service.bh$a */
    /* loaded from: classes3.dex */
    public interface AbstractC17165a {
        /* renamed from: a */
        boolean m19366a(C17048ie ieVar);
    }

    /* renamed from: com.xiaomi.push.service.bh$b */
    /* loaded from: classes3.dex */
    public interface AbstractC17166b {
    }

    /* renamed from: a */
    public static void m19367a(AbstractC17166b bVar) {
        f54676a = bVar;
    }

    /* renamed from: a */
    public static boolean m19368a(C17048ie ieVar) {
        String str;
        if (f54677b == null || ieVar == null) {
            str = "rc params is null, not cpra";
        } else if (C17063it.m19710a(C17076je.m19649a())) {
            return f54677b.m19366a(ieVar);
        } else {
            str = "rc app not permission to cpra";
        }
        AbstractC16662c.m22023a(str);
        return false;
    }
}
