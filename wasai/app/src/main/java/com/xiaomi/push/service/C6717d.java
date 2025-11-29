package com.xiaomi.push.service;

import com.xiaomi.p446a.p447a.p448a.AbstractC6188c;
import com.xiaomi.push.C6570ie;
import com.xiaomi.push.C6613l;
import com.xiaomi.push.C6749t;

/* renamed from: com.xiaomi.push.service.d */
/* loaded from: classes2.dex */
public class C6717d {

    /* renamed from: a */
    private static AbstractC6718a f26030a;

    /* renamed from: a */
    private static AbstractC6719b f26031a;

    /* renamed from: com.xiaomi.push.service.d$a */
    /* loaded from: classes2.dex */
    public interface AbstractC6718a {
        /* renamed from: a */
        boolean m550a(C6570ie ieVar);
    }

    /* renamed from: com.xiaomi.push.service.d$b */
    /* loaded from: classes2.dex */
    public interface AbstractC6719b {
    }

    /* renamed from: a */
    public static void m551a(AbstractC6719b bVar) {
        f26031a = bVar;
    }

    /* renamed from: a */
    public static boolean m552a(C6570ie ieVar) {
        String str;
        if (f26030a == null || ieVar == null) {
            str = "rc params is null, not cpra";
        } else if (C6613l.m933a(C6749t.m423a())) {
            return f26030a.m550a(ieVar);
        } else {
            str = "rc app not permission to cpra";
        }
        AbstractC6188c.m3173a(str);
        return false;
    }
}
