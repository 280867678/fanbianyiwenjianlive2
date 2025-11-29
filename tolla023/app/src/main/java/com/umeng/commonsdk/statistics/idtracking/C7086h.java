package com.umeng.commonsdk.statistics.idtracking;

import android.content.Context;
import android.content.SharedPreferences;
import com.umeng.commonsdk.config.FieldManager;
import com.umeng.commonsdk.utils.C7143b;

/* renamed from: com.umeng.commonsdk.statistics.idtracking.h */
/* loaded from: classes2.dex */
public class C7086h extends AbstractC7078a {

    /* renamed from: a */
    public static final String f28808a = "umeng_sp_oaid";

    /* renamed from: b */
    public static final String f28809b = "key_umeng_sp_oaid";

    /* renamed from: c */
    public static final String f28810c = "key_umeng_sp_oaid_required_time";

    /* renamed from: d */
    private static final String f28811d = "oaid";

    /* renamed from: e */
    private Context f28812e;

    public C7086h(Context context) {
        super(f28811d);
        this.f28812e = context;
    }

    @Override // com.umeng.commonsdk.statistics.idtracking.AbstractC7078a
    /* renamed from: f */
    public String mo3155f() {
        if (FieldManager.allow(C7143b.f28953G)) {
            try {
                SharedPreferences sharedPreferences = this.f28812e.getSharedPreferences(f28808a, 0);
                if (sharedPreferences == null) {
                    return null;
                }
                return sharedPreferences.getString(f28809b, "");
            } catch (Throwable unused) {
                return null;
            }
        }
        return null;
    }
}
