package com.umeng.commonsdk.statistics.idtracking;

import android.content.Context;
import android.content.SharedPreferences;
import com.umeng.commonsdk.config.FieldManager;
import com.umeng.commonsdk.utils.C6774b;

/* renamed from: com.umeng.commonsdk.statistics.idtracking.h */
/* loaded from: classes.dex */
public class C6717h extends AbstractC6709a {

    /* renamed from: a */
    public static final String f25201a = "umeng_sp_oaid";

    /* renamed from: b */
    public static final String f25202b = "key_umeng_sp_oaid";

    /* renamed from: c */
    public static final String f25203c = "key_umeng_sp_oaid_required_time";

    /* renamed from: d */
    private static final String f25204d = "oaid";

    /* renamed from: e */
    private Context f25205e;

    public C6717h(Context context) {
        super(f25204d);
        this.f25205e = context;
    }

    @Override // com.umeng.commonsdk.statistics.idtracking.AbstractC6709a
    /* renamed from: f */
    public String mo24058f() {
        if (FieldManager.allow(C6774b.f25346G)) {
            try {
                SharedPreferences sharedPreferences = this.f25205e.getSharedPreferences(f25201a, 0);
                if (sharedPreferences == null) {
                    return null;
                }
                return sharedPreferences.getString(f25202b, "");
            } catch (Throwable unused) {
                return null;
            }
        }
        return null;
    }
}
