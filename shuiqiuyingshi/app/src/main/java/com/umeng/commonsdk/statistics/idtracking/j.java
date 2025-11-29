package com.umeng.commonsdk.statistics.idtracking;

import android.content.Context;
import com.umeng.commonsdk.config.FieldManager;

/* compiled from: UTDIdTracker.java */
/* loaded from: classes6.dex */
public class j extends a {

    /* renamed from: a  reason: collision with root package name */
    private static final String f5249a = "utdid";

    /* renamed from: b  reason: collision with root package name */
    private Context f5250b;

    public j(Context context) {
        super(f5249a);
        this.f5250b = context;
    }

    @Override // com.umeng.commonsdk.statistics.idtracking.a
    public String f() {
        try {
            if (FieldManager.allow(com.umeng.commonsdk.utils.c.u)) {
                return (String) Class.forName("com.ut.device.UTDevice").getMethod("getUtdid", Context.class).invoke(null, this.f5250b);
            }
        } catch (Exception unused) {
        }
        return null;
    }
}
