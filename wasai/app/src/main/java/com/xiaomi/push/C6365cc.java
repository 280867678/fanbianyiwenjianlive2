package com.xiaomi.push;

import com.xiaomi.push.C6369cg;

/* renamed from: com.xiaomi.push.cc */
/* loaded from: classes2.dex */
public class C6365cc extends C6369cg.C6373d {

    /* renamed from: a */
    protected String f24140a;

    public C6365cc(String str, String str2, String[] strArr, String str3) {
        super(str, str2, strArr);
        this.f24140a = "MessageDeleteJob";
        this.f24140a = str3;
    }

    /* renamed from: a */
    public static C6365cc m2425a(String str) {
        return new C6365cc(str, "status = ?", new String[]{String.valueOf(2)}, "a job build to delete uploaded job");
    }
}
