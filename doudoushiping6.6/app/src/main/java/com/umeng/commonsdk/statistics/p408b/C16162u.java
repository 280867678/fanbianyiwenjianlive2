package com.umeng.commonsdk.statistics.p408b;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.umeng.commonsdk.statistics.p409c.C16165a;

/* renamed from: com.umeng.commonsdk.statistics.b.u */
/* loaded from: classes3.dex */
public class C16162u extends AbstractC16143c {

    /* renamed from: a */
    private static final String f50282a = "uuid";

    /* renamed from: e */
    private static final String f50283e = "yosuid";

    /* renamed from: f */
    private static final String f50284f = "23346339";

    /* renamed from: b */
    private Context f50285b;

    /* renamed from: c */
    private String f50286c;

    /* renamed from: d */
    private String f50287d;

    public C16162u(Context context) {
        super("uuid");
        this.f50285b = null;
        this.f50286c = null;
        this.f50287d = null;
        this.f50285b = context;
        this.f50286c = null;
        this.f50287d = null;
    }

    @Override // com.umeng.commonsdk.statistics.p408b.AbstractC16143c
    /* renamed from: f */
    public String mo23798f() {
        SharedPreferences a;
        SharedPreferences.Editor edit;
        try {
            if (TextUtils.isEmpty(m23800a("ro.yunos.version", "")) || this.f50285b == null || (a = C16165a.m23797a(this.f50285b)) == null) {
                return null;
            }
            String string = a.getString(f50283e, "");
            if (!TextUtils.isEmpty(string)) {
                return string;
            }
            this.f50287d = m23799b(f50284f);
            if (!(TextUtils.isEmpty(this.f50287d) || this.f50285b == null || a == null || (edit = a.edit()) == null)) {
                edit.putString(f50283e, this.f50287d).commit();
            }
            return this.f50287d;
        } catch (Exception unused) {
            return null;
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
    private java.lang.String m23799b(java.lang.String r7) {
        /*
            Method dump skipped, instructions count: 299
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.umeng.commonsdk.statistics.p408b.C16162u.m23799b(java.lang.String):java.lang.String");
    }

    /* renamed from: a */
    public static String m23800a(String str, String str2) {
        try {
            return (String) Class.forName("android.os.SystemProperties").getMethod("get", String.class, String.class).invoke(null, str, str2);
        } catch (Exception unused) {
            return str2;
        }
    }
}
