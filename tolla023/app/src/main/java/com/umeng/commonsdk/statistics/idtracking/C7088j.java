package com.umeng.commonsdk.statistics.idtracking;

import android.content.Context;
import com.umeng.commonsdk.config.FieldManager;
import com.umeng.commonsdk.utils.C7143b;

/* renamed from: com.umeng.commonsdk.statistics.idtracking.j */
/* loaded from: classes2.dex */
public class C7088j extends AbstractC7078a {

    /* renamed from: a */
    private static final String f28814a = "utdid";

    /* renamed from: b */
    private Context f28815b;

    public C7088j(Context context) {
        super(f28814a);
        this.f28815b = context;
    }

    @Override // com.umeng.commonsdk.statistics.idtracking.AbstractC7078a
    /* renamed from: f */
    public String mo3155f() {
        try {
            if (FieldManager.allow(C7143b.f29010u)) {
                return (String) Class.forName("c.r.a.a").getMethod("getUtdid", Context.class).invoke(null, this.f28815b);
            }
        } catch (Exception unused) {
        }
        return null;
    }
}
