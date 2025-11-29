package com.umeng.commonsdk.statistics.idtracking;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.umeng.commonsdk.config.FieldManager;
import com.umeng.commonsdk.statistics.internal.PreferenceWrapper;

/* renamed from: com.umeng.commonsdk.statistics.idtracking.s */
/* loaded from: classes2.dex */
public class UUIDTracker extends AbstractIdTracker {

    /* renamed from: f */
    public Context f34851f;

    /* renamed from: g */
    public String f34852g;

    /* renamed from: h */
    public String f34853h;

    public UUIDTracker(Context context) {
        super("uuid");
        this.f34851f = null;
        this.f34852g = null;
        this.f34853h = null;
        this.f34851f = context;
        this.f34852g = null;
        this.f34853h = null;
    }

    /* renamed from: a */
    public static String m6522a(String str, String str2) {
        try {
            return (String) Class.forName("android.os.SystemProperties").getMethod("get", String.class, String.class).invoke(null, str, str2);
        } catch (Exception unused) {
            return str2;
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:79|15|16|(13:84|18|93|19|91|20|(2:21|(1:23)(1:99))|24|31|81|33|(2:87|35)|(2:75|38))|32|81|33|(0)|(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00ee, code lost:
        if (r1 != null) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0123, code lost:
        if (r1 == null) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0125, code lost:
        r1.disconnect();
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x010b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00e9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0112 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0104 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00e2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r3v22 */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String m6521b(java.lang.String r7) {
        /*
            Method dump skipped, instructions count: 299
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.umeng.commonsdk.statistics.idtracking.UUIDTracker.m6521b(java.lang.String):java.lang.String");
    }

    @Override // com.umeng.commonsdk.statistics.idtracking.AbstractIdTracker
    /* renamed from: f */
    public String mo6520f() {
        SharedPreferences a;
        SharedPreferences.Editor edit;
        try {
            if (!FieldManager.m7128b("header_tracking_uuid") || TextUtils.isEmpty(m6522a("ro.yunos.version", "")) || this.f34851f == null || (a = PreferenceWrapper.m6519a(this.f34851f)) == null) {
                return null;
            }
            String string = a.getString("yosuid", "");
            if (!TextUtils.isEmpty(string)) {
                return string;
            }
            this.f34853h = m6521b("23346339");
            if (!(TextUtils.isEmpty(this.f34853h) || this.f34851f == null || a == null || (edit = a.edit()) == null)) {
                edit.putString("yosuid", this.f34853h).commit();
            }
            return this.f34853h;
        } catch (Exception unused) {
            return null;
        }
    }
}
