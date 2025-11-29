package com.umeng.commonsdk.statistics.idtracking;

import android.content.Context;
import com.umeng.commonsdk.config.FieldManager;
import com.umeng.commonsdk.utils.C6801b;

/* renamed from: com.umeng.commonsdk.statistics.idtracking.j */
/* loaded from: classes.dex */
public class C6746j extends AbstractC6736a {

    /* renamed from: a */
    private static final String f28056a = "utdid";

    /* renamed from: b */
    private Context f28057b;

    public C6746j(Context context) {
        super(f28056a);
        this.f28057b = context;
    }

    @Override // com.umeng.commonsdk.statistics.idtracking.AbstractC6736a
    /* renamed from: f */
    public String mo3026f() {
        try {
            if (FieldManager.allow(C6801b.f28252u)) {
                return (String) Class.forName("c.q.a.a").getMethod("getUtdid", Context.class).invoke(null, this.f28057b);
            }
        } catch (Exception unused) {
        }
        return null;
    }
}
