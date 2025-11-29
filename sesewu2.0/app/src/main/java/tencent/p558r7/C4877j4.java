package tencent.p558r7;

import android.content.SharedPreferences;
import android.os.Bundle;
import com.umeng.commonsdk.proguard.UMCommonContent;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import tencent.p681v6.C5817h0;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@20.1.2 */
/* renamed from: tencent.r7.j4 */
/* loaded from: classes.dex */
public final class C4877j4 {

    /* renamed from: a */
    public final String f18990a = "default_event_parameters";

    /* renamed from: b */
    public final Bundle f18991b = new Bundle();

    /* renamed from: c */
    public Bundle f18992c;

    /* renamed from: d */
    public final /* synthetic */ C4925n4 f18993d;

    public C4877j4(C4925n4 n4Var) {
        this.f18993d = n4Var;
        C5817h0.m2436n("default_event_parameters");
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0099 A[Catch: NumberFormatException | JSONException -> 0x00a1, TRY_LEAVE, TryCatch #1 {NumberFormatException | JSONException -> 0x00a1, blocks: (B:9:0x0027, B:30:0x0071, B:31:0x0081, B:32:0x008d, B:33:0x0099), top: B:45:0x0027, outer: #0 }] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.os.Bundle m4151a() {
        /*
            r11 = this;
            android.os.Bundle r0 = r11.f18992c
            if (r0 == 0) goto L6
            goto Lce
        L6:
            tencent.r7.n4 r0 = r11.f18993d
            android.content.SharedPreferences r0 = r0.m4051o()
            java.lang.String r1 = r11.f18990a
            r2 = 0
            java.lang.String r0 = r0.getString(r1, r2)
            if (r0 == 0) goto Lc6
            android.os.Bundle r1 = new android.os.Bundle     // Catch: org.json.JSONException -> Lb7
            r1.<init>()     // Catch: org.json.JSONException -> Lb7
            org.json.JSONArray r2 = new org.json.JSONArray     // Catch: org.json.JSONException -> Lb7
            r2.<init>(r0)     // Catch: org.json.JSONException -> Lb7
            r0 = 0
            r3 = r0
        L21:
            int r4 = r2.length()     // Catch: org.json.JSONException -> Lb7
            if (r3 >= r4) goto Lb4
            org.json.JSONObject r4 = r2.getJSONObject(r3)     // Catch: java.lang.Throwable -> La1
            java.lang.String r5 = "n"
            java.lang.String r5 = r4.getString(r5)     // Catch: java.lang.Throwable -> La1
            java.lang.String r6 = "t"
            java.lang.String r6 = r4.getString(r6)     // Catch: java.lang.Throwable -> La1
            int r7 = r6.hashCode()     // Catch: java.lang.Throwable -> La1
            r8 = 100
            r9 = 2
            r10 = 1
            if (r7 == r8) goto L5e
            r8 = 108(0x6c, float:1.51E-43)
            if (r7 == r8) goto L54
            r8 = 115(0x73, float:1.61E-43)
            if (r7 == r8) goto L4a
            goto L68
        L4a:
            java.lang.String r7 = "s"
            boolean r7 = r6.equals(r7)
            if (r7 == 0) goto L68
            r7 = r0
            goto L69
        L54:
            java.lang.String r7 = "l"
            boolean r7 = r6.equals(r7)
            if (r7 == 0) goto L68
            r7 = r9
            goto L69
        L5e:
            java.lang.String r7 = "d"
            boolean r7 = r6.equals(r7)
            if (r7 == 0) goto L68
            r7 = r10
            goto L69
        L68:
            r7 = -1
        L69:
            java.lang.String r8 = "v"
            if (r7 == 0) goto L99
            if (r7 == r10) goto L8d
            if (r7 == r9) goto L81
            tencent.r7.n4 r4 = r11.f18993d     // Catch: java.lang.Throwable -> La1
            tencent.r7.i5 r4 = r4.f18755a     // Catch: java.lang.Throwable -> La1
            tencent.r7.z3 r4 = r4.mo4174d()     // Catch: java.lang.Throwable -> La1
            tencent.r7.x3 r4 = r4.f19578f     // Catch: java.lang.Throwable -> La1
            java.lang.String r5 = "Unrecognized persisted bundle type. Type"
            r4.m3908b(r5, r6)     // Catch: java.lang.Throwable -> La1
            goto Lb0
        L81:
            java.lang.String r4 = r4.getString(r8)     // Catch: java.lang.Throwable -> La1
            long r6 = java.lang.Long.parseLong(r4)     // Catch: java.lang.Throwable -> La1
            r1.putLong(r5, r6)     // Catch: java.lang.Throwable -> La1
            goto Lb0
        L8d:
            java.lang.String r4 = r4.getString(r8)     // Catch: java.lang.Throwable -> La1
            double r6 = java.lang.Double.parseDouble(r4)     // Catch: java.lang.Throwable -> La1
            r1.putDouble(r5, r6)     // Catch: java.lang.Throwable -> La1
            goto Lb0
        L99:
            java.lang.String r4 = r4.getString(r8)     // Catch: java.lang.Throwable -> La1
            r1.putString(r5, r4)     // Catch: java.lang.Throwable -> La1
            goto Lb0
        La1:
            tencent.r7.n4 r4 = r11.f18993d     // Catch: org.json.JSONException -> Lb7
            tencent.r7.i5 r4 = r4.f18755a     // Catch: org.json.JSONException -> Lb7
            tencent.r7.z3 r4 = r4.mo4174d()     // Catch: org.json.JSONException -> Lb7
            tencent.r7.x3 r4 = r4.f19578f     // Catch: org.json.JSONException -> Lb7
            java.lang.String r5 = "Error reading value from SharedPreferences. Value dropped"
            r4.m3909a(r5)     // Catch: org.json.JSONException -> Lb7
        Lb0:
            int r3 = r3 + 1
            goto L21
        Lb4:
            r11.f18992c = r1     // Catch: org.json.JSONException -> Lb7
            goto Lc6
        Lb7:
            tencent.r7.n4 r0 = r11.f18993d
            tencent.r7.i5 r0 = r0.f18755a
            tencent.r7.z3 r0 = r0.mo4174d()
            tencent.r7.x3 r0 = r0.f19578f
            java.lang.String r1 = "Error loading bundle from SharedPreferences. Values will be lost"
            r0.m3909a(r1)
        Lc6:
            android.os.Bundle r0 = r11.f18992c
            if (r0 != 0) goto Lce
            android.os.Bundle r0 = r11.f18991b
            r11.f18992c = r0
        Lce:
            android.os.Bundle r0 = r11.f18992c
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p558r7.C4877j4.m4151a():android.os.Bundle");
    }

    /* renamed from: b */
    public final void m4150b(Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        SharedPreferences.Editor edit = this.f18993d.m4051o().edit();
        if (bundle.size() == 0) {
            edit.remove(this.f18990a);
        } else {
            String str = this.f18990a;
            JSONArray jSONArray = new JSONArray();
            for (String str2 : bundle.keySet()) {
                Object obj = bundle.get(str2);
                if (obj != null) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("n", str2);
                        jSONObject.put("v", obj.toString());
                        if (obj instanceof String) {
                            jSONObject.put(UMCommonContent.f4355ar, UMCommonContent.f4353ap);
                        } else if (obj instanceof Long) {
                            jSONObject.put(UMCommonContent.f4355ar, "l");
                        } else if (obj instanceof Double) {
                            jSONObject.put(UMCommonContent.f4355ar, UMCommonContent.f4350am);
                        } else {
                            this.f18993d.f18755a.mo4174d().f19578f.m3908b("Cannot serialize bundle value to SharedPreferences. Type", obj.getClass());
                        }
                        jSONArray.put(jSONObject);
                    } catch (JSONException e) {
                        this.f18993d.f18755a.mo4174d().f19578f.m3908b("Cannot serialize bundle value to SharedPreferences", e);
                    }
                }
            }
            edit.putString(str, jSONArray.toString());
        }
        edit.apply();
        this.f18992c = bundle;
    }
}
