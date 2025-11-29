package com.umeng.commonsdk.statistics.idtracking;

import android.content.Context;
import android.content.SharedPreferences;
import com.umeng.commonsdk.config.FieldManager;
import com.umeng.commonsdk.statistics.internal.PreferenceWrapper;
import com.umeng.commonsdk.utils.UMConstant;

/* renamed from: com.umeng.commonsdk.statistics.idtracking.q */
/* loaded from: classes.dex */
public class UOPTracker extends AbstractIdTracker {

    /* renamed from: a */
    public static final String f4680a = "uopdta";

    /* renamed from: b */
    private static final String f4681b = "uop";

    /* renamed from: c */
    private Context f4682c;

    public UOPTracker(Context context) {
        super(f4681b);
        this.f4682c = context;
    }

    @Override // com.umeng.commonsdk.statistics.idtracking.AbstractIdTracker
    /* renamed from: f */
    public String mo10218f() {
        SharedPreferences sharedPreferences;
        return (!FieldManager.allow(UMConstant.f4811A) || (sharedPreferences = PreferenceWrapper.getDefault(this.f4682c)) == null) ? "" : sharedPreferences.getString(f4680a, "");
    }
}
