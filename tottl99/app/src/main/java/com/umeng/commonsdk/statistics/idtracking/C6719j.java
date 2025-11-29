package com.umeng.commonsdk.statistics.idtracking;

import android.content.Context;
import com.umeng.commonsdk.config.FieldManager;
import com.umeng.commonsdk.utils.C6774b;

/* renamed from: com.umeng.commonsdk.statistics.idtracking.j */
/* loaded from: classes.dex */
public class C6719j extends AbstractC6709a {

    /* renamed from: a */
    private static final String f25207a = "utdid";

    /* renamed from: b */
    private Context f25208b;

    public C6719j(Context context) {
        super(f25207a);
        this.f25208b = context;
    }

    @Override // com.umeng.commonsdk.statistics.idtracking.AbstractC6709a
    /* renamed from: f */
    public String mo24058f() {
        try {
            if (FieldManager.allow(C6774b.f25403u)) {
                return (String) Class.forName("c.q.a.a").getMethod("getUtdid", Context.class).invoke(null, this.f25208b);
            }
        } catch (Exception unused) {
        }
        return null;
    }
}
