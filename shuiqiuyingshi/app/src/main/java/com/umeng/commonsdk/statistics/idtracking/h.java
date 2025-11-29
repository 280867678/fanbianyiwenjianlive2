package com.umeng.commonsdk.statistics.idtracking;

import android.content.Context;
import android.content.SharedPreferences;
import com.umeng.commonsdk.config.FieldManager;

/* compiled from: OaidTracking.java */
/* loaded from: classes6.dex */
public class h extends a {

    /* renamed from: a  reason: collision with root package name */
    public static final String f5246a = "umeng_sp_oaid";

    /* renamed from: b  reason: collision with root package name */
    public static final String f5247b = "key_umeng_sp_oaid";
    public static final String c = "key_umeng_sp_oaid_required_time";
    private static final String d = "oaid";
    private Context e;

    public h(Context context) {
        super(d);
        this.e = context;
    }

    @Override // com.umeng.commonsdk.statistics.idtracking.a
    public String f() {
        if (FieldManager.allow(com.umeng.commonsdk.utils.c.G)) {
            try {
                SharedPreferences sharedPreferences = this.e.getSharedPreferences(f5246a, 0);
                if (sharedPreferences == null) {
                    return null;
                }
                return sharedPreferences.getString(f5247b, "");
            } catch (Throwable unused) {
                return null;
            }
        }
        return null;
    }
}
