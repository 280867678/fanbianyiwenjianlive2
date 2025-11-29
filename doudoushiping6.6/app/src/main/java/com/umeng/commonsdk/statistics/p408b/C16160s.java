package com.umeng.commonsdk.statistics.p408b;

import android.content.Context;
import android.content.SharedPreferences;
import com.umeng.commonsdk.statistics.p409c.C16165a;

/* renamed from: com.umeng.commonsdk.statistics.b.s */
/* loaded from: classes3.dex */
public class C16160s extends AbstractC16143c {

    /* renamed from: a */
    public static final String f50275a = "uopdta";

    /* renamed from: b */
    private static final String f50276b = "uop";

    /* renamed from: c */
    private Context f50277c;

    public C16160s(Context context) {
        super(f50276b);
        this.f50277c = context;
    }

    @Override // com.umeng.commonsdk.statistics.p408b.AbstractC16143c
    /* renamed from: f */
    public String mo23798f() {
        SharedPreferences a = C16165a.m23797a(this.f50277c);
        return a != null ? a.getString(f50275a, "") : "";
    }
}
