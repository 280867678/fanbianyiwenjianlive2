package com.umeng.commonsdk.statistics.idtracking;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.umeng.commonsdk.config.FieldManager;
import com.umeng.commonsdk.statistics.internal.PreferenceWrapper;
import com.umeng.commonsdk.utils.UMConstant;

/* renamed from: com.umeng.commonsdk.statistics.idtracking.s */
/* loaded from: classes.dex */
public class UUIDTracker extends AbstractIdTracker {

    /* renamed from: a */
    private static final String f4687a = "uuid";

    /* renamed from: e */
    private static final String f4688e = "yosuid";

    /* renamed from: f */
    private static final String f4689f = "23346339";

    /* renamed from: b */
    private Context f4690b;

    /* renamed from: c */
    private String f4691c;

    /* renamed from: d */
    private String f4692d;

    public UUIDTracker(Context context) {
        super(f4687a);
        this.f4690b = null;
        this.f4691c = null;
        this.f4692d = null;
        this.f4690b = context;
        this.f4691c = null;
        this.f4692d = null;
    }

    /* renamed from: a */
    public static String m10220a(String str, String str2) {
        try {
            return (String) Class.forName("android.os.SystemProperties").getMethod("get", String.class, String.class).invoke(null, str, str2);
        } catch (Exception unused) {
            return str2;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:60:0x010e, code lost:
        if (r1 == null) goto L62;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00e1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00f5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00dc A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00fa A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00ff A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private java.lang.String m10219b(java.lang.String r7) {
        /*
            Method dump skipped, instructions count: 278
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.umeng.commonsdk.statistics.idtracking.UUIDTracker.m10219b(java.lang.String):java.lang.String");
    }

    @Override // com.umeng.commonsdk.statistics.idtracking.AbstractIdTracker
    /* renamed from: f */
    public String mo10218f() {
        Context context;
        SharedPreferences sharedPreferences;
        SharedPreferences.Editor edit;
        try {
            if (!FieldManager.allow(UMConstant.f4869z) || TextUtils.isEmpty(m10220a("ro.yunos.version", "")) || (context = this.f4690b) == null || (sharedPreferences = PreferenceWrapper.getDefault(context)) == null) {
                return null;
            }
            String string = sharedPreferences.getString(f4688e, "");
            if (!TextUtils.isEmpty(string)) {
                return string;
            }
            String b = m10219b(f4689f);
            this.f4692d = b;
            if (!(TextUtils.isEmpty(b) || this.f4690b == null || (edit = sharedPreferences.edit()) == null)) {
                edit.putString(f4688e, this.f4692d).commit();
            }
            return this.f4692d;
        } catch (Exception unused) {
            return null;
        }
    }
}
