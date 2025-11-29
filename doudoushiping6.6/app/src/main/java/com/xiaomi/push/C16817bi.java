package com.xiaomi.push;

import com.xiaomi.push.C16821bm;

/* renamed from: com.xiaomi.push.bi */
/* loaded from: classes3.dex */
public class C16817bi extends C16821bm.C16825d {

    /* renamed from: a */
    protected String f52797a;

    public C16817bi(String str, String str2, String[] strArr, String str3) {
        super(str, str2, strArr);
        this.f52797a = "MessageDeleteJob";
        this.f52797a = str3;
    }

    /* renamed from: a */
    public static C16817bi m21301a(String str) {
        return new C16817bi(str, "status = ?", new String[]{String.valueOf(2)}, "a job build to delete uploaded job");
    }
}
