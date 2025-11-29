package com.umeng.commonsdk.statistics.idtracking;

import android.content.Context;
import android.content.SharedPreferences;
import com.umeng.commonsdk.config.FieldManager;
import com.umeng.commonsdk.utils.C6801b;

/* renamed from: com.umeng.commonsdk.statistics.idtracking.h */
/* loaded from: classes.dex */
public class C6744h extends AbstractC6736a {

    /* renamed from: a */
    public static final String f28050a = "umeng_sp_oaid";

    /* renamed from: b */
    public static final String f28051b = "key_umeng_sp_oaid";

    /* renamed from: c */
    public static final String f28052c = "key_umeng_sp_oaid_required_time";

    /* renamed from: d */
    private static final String f28053d = "oaid";

    /* renamed from: e */
    private Context f28054e;

    public C6744h(Context context) {
        super(f28053d);
        this.f28054e = context;
    }

    @Override // com.umeng.commonsdk.statistics.idtracking.AbstractC6736a
    /* renamed from: f */
    public String mo3026f() {
        if (FieldManager.allow(C6801b.f28195G)) {
            try {
                SharedPreferences sharedPreferences = this.f28054e.getSharedPreferences(f28050a, 0);
                if (sharedPreferences == null) {
                    return null;
                }
                return sharedPreferences.getString(f28051b, "");
            } catch (Throwable unused) {
                return null;
            }
        }
        return null;
    }
}
