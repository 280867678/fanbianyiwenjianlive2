package com.bytedance.embedapplog.c;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.embed_device_register.b;
import com.bytedance.embedapplog.AppLog;
import com.bytedance.embedapplog.util.h;
import com.pgl.sys.ces.out.ISdkLite;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class i {

    /* renamed from: h  reason: collision with root package name */
    private static final String[] f1391h = {m638("\ue534獊꒗ﾑ\ue539獇꒚").intern(), m638("\ue527獃꒕ﾔ\ue536獅꒓").intern(), m638("\ue536獒ꒆﾠ\ue521獇ꒄﾌ\ue53e獍꒘").intern()};

    /* renamed from: a  reason: collision with root package name */
    private boolean f1392a;

    /* renamed from: b  reason: collision with root package name */
    private final Context f1393b;

    /* renamed from: c  reason: collision with root package name */
    private final h f1394c;

    /* renamed from: f  reason: collision with root package name */
    private final SharedPreferences f1397f;

    /* renamed from: e  reason: collision with root package name */
    private final ArrayList<c> f1396e = new ArrayList<>(32);

    /* renamed from: g  reason: collision with root package name */
    private int f1398g = 0;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    private JSONObject f1395d = new JSONObject();

    public i(Context context, h hVar) {
        this.f1393b = context;
        this.f1394c = hVar;
        this.f1397f = hVar.x();
        b.a(this.f1393b, this.f1397f);
    }

    @NonNull
    private JSONObject r() {
        return this.f1395d;
    }

    /* renamed from: ًًٌٌٌٌٍٍَُِِّّْْٖٕٟٜٜٛٗٝٓٛٓٞٓٔٓٛٝٛٓٛ٘٘ٚٛ  reason: not valid java name and contains not printable characters */
    private static int m637(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1452277055);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ٌٌٍٍٍٍُُُِِِِّْٕٜٜٕٜٕٕٞٝٔٔٙٞٗٛٝ٘ٝٝٙٔٛٗٙٞ  reason: not valid java name and contains not printable characters */
    private static String m638(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 58711));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 29474));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 42230));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    @Nullable
    public JSONObject a() {
        if (this.f1392a) {
            return r();
        }
        return null;
    }

    @Nullable
    public JSONObject b() {
        String intern = m638("\ue538獃꒟ﾛ").intern();
        JSONObject a2 = a();
        if (a2 != null) {
            try {
                String a3 = b.a(a2.optJSONObject(intern));
                if (!TextUtils.isEmpty(a3)) {
                    JSONObject jSONObject = new JSONObject();
                    com.bytedance.embedapplog.util.i.b(jSONObject, a2);
                    jSONObject.put(intern, a3);
                    return jSONObject;
                }
            } catch (Exception e2) {
                h.a(e2);
            }
        }
        return a2;
    }

    public int c() {
        boolean z = this.f1392a;
        String intern = m638("\ue521獇ꒄﾌ\ue53e獍꒘ﾠ\ue534獍꒒ﾚ").intern();
        int optInt = z ? r().optInt(intern, -1) : -1;
        for (int i2 = 0; i2 < 3 && optInt == -1; i2++) {
            e();
            optInt = this.f1392a ? r().optInt(intern, -1) : -1;
        }
        return optInt;
    }

    public String d() {
        boolean z = this.f1392a;
        String intern = m638("\ue536獒ꒆﾠ\ue521獇ꒄﾌ\ue53e獍꒘").intern();
        String optString = z ? r().optString(intern, null) : null;
        for (int i2 = 0; i2 < 3 && optString == null; i2++) {
            e();
            optString = this.f1392a ? r().optString(intern, null) : null;
        }
        return optString;
    }

    public boolean e() {
        String[] strArr;
        synchronized (this.f1396e) {
            if (this.f1396e.size() == 0) {
                this.f1396e.add(new d());
                this.f1396e.add(new f(this.f1393b));
                this.f1396e.add(new g(this.f1393b, this.f1394c));
                this.f1396e.add(new j(this.f1393b));
                this.f1396e.add(new k(this.f1393b));
                this.f1396e.add(new l(this.f1393b, this.f1394c));
                this.f1396e.add(new m(this.f1393b));
                this.f1396e.add(new o(this.f1393b));
                this.f1396e.add(new p(this.f1393b, this.f1394c));
                this.f1396e.add(new q());
                this.f1396e.add(new r(this.f1394c));
                this.f1396e.add(new s(this.f1393b));
                this.f1396e.add(new t(this.f1393b));
                this.f1396e.add(new u(this.f1393b, this.f1394c));
                this.f1396e.add(new a(this.f1393b, this.f1394c));
                this.f1396e.add(new n(this.f1393b, this.f1394c));
                this.f1396e.add(new e(this.f1393b, this.f1394c));
            }
        }
        JSONObject r = r();
        JSONObject jSONObject = new JSONObject();
        com.bytedance.embedapplog.util.i.b(jSONObject, r);
        Iterator<c> it = this.f1396e.iterator();
        boolean z = true;
        int i2 = 0;
        int i3 = 0;
        while (it.hasNext()) {
            c next = it.next();
            if (!next.f1375a || next.f1377c || a(next)) {
                try {
                    next.f1375a = next.a(jSONObject);
                } catch (SecurityException e2) {
                    if (!next.f1376b) {
                        i2++;
                        h.b(m638("\ue53b獍꒗ﾛ\ue51f獇꒗ﾛ\ue532獐ꓚ\uffdf").intern() + this.f1398g, e2);
                        if (!next.f1375a && this.f1398g > 10) {
                            next.f1375a = true;
                        }
                    }
                } catch (JSONException e3) {
                    h.a(e3);
                }
                if (!next.f1375a && !next.f1376b) {
                    i3++;
                }
            }
            z &= next.f1375a || next.f1376b;
        }
        if (z) {
            int length = f1391h.length;
            for (int i4 = 0; i4 < length; i4++) {
                z &= !TextUtils.isEmpty(jSONObject.optString(strArr[i4]));
            }
            String optString = jSONObject.optString(m638("\ue522獑꒓ﾍ\ue508獗꒘ﾖ\ue526獗꒓ﾠ\ue53e獆").intern(), null);
            if (!TextUtils.isEmpty(optString)) {
                try {
                    jSONObject.put(m638("\ue522獑꒓ﾍ\ue508獗꒘ﾖ\ue526獗꒓ﾠ\ue53e獆").intern(), optString);
                } catch (JSONException unused) {
                }
            }
        }
        this.f1395d = jSONObject;
        this.f1392a = z;
        if (h.f1489b) {
            h.a(m638("\ue53b獍꒗ﾛ\ue51f獇꒗ﾛ\ue532獐ꓚ\uffdf").intern() + this.f1392a + m638("\ue57b猂").intern() + this.f1398g + m638("\ue57b猂").intern() + this.f1395d.toString(), null);
        } else {
            h.d(m638("\ue53b獍꒗ﾛ\ue51f獇꒗ﾛ\ue532獐ꓚ\uffdf").intern() + this.f1392a + m638("\ue57b猂").intern() + this.f1398g, null);
        }
        if (i2 > 0 && i2 == i3) {
            this.f1398g++;
            if (o() != 0) {
                this.f1398g += 10;
            }
        }
        if (this.f1392a) {
            AppLog.getDataObserver().onIdLoaded(g(), j(), k());
        }
        return this.f1392a;
    }

    public String f() {
        return r().optString(m638("\ue522獑꒓ﾍ\ue508獗꒘ﾖ\ue526獗꒓ﾠ\ue53e獆").intern(), "");
    }

    public String g() {
        return r().optString(m638("\ue533獇ꒀﾖ\ue534獇꒩ﾖ\ue533").intern(), "");
    }

    public String h() {
        return r().optString(m638("\ue536獋꒒").intern(), "");
    }

    public String i() {
        return r().optString(m638("\ue522獆꒟ﾛ").intern(), "");
    }

    public String j() {
        return r().optString(m638("\ue53e獌ꒅﾋ\ue536獎꒚ﾠ\ue53e獆").intern(), "");
    }

    public String k() {
        return r().optString(m638("\ue524獑꒟ﾛ").intern(), "");
    }

    public String l() {
        return r().optString(m638("\ue522獑꒓ﾍ\ue508獗꒘ﾖ\ue526獗꒓ﾠ\ue53e獆").intern(), "");
    }

    public String m() {
        return r().optString(m638("\ue534獎꒟ﾚ\ue539獖ꒃﾛ\ue53e獆").intern(), "");
    }

    public String n() {
        return r().optString(m638("\ue538獒꒓ﾑ\ue522獆꒟ﾛ").intern(), "");
    }

    public int o() {
        String optString = r().optString(m638("\ue533獇ꒀﾖ\ue534獇꒩ﾖ\ue533").intern(), "");
        r().optString(m638("\ue53e獌ꒅﾋ\ue536獎꒚ﾠ\ue53e獆").intern(), "");
        if (!f(optString)) {
            return 0;
        }
        SharedPreferences sharedPreferences = this.f1397f;
        String intern = m638("\ue521獇ꒄﾌ\ue53e獍꒘ﾠ\ue534獍꒒ﾚ").intern();
        return sharedPreferences.getInt(intern, 0) == r().optInt(intern, -1) ? 1 : 2;
    }

    public long p() {
        return r().optLong(m638("\ue525獇꒑ﾖ\ue524獖꒓ﾍ\ue508獖꒟ﾒ\ue532").intern(), 0L);
    }

    public String q() {
        return r().optString(m638("\ue536獀꒩ﾌ\ue533獉꒩ﾉ\ue532獐ꒅﾖ\ue538獌").intern(), "");
    }

    public static boolean f(String str) {
        boolean z = false;
        if (TextUtils.isEmpty(str) || m638("\ue522獌꒝ﾑ\ue538獕꒘").intern().equalsIgnoreCase(str) || m638("\ue519獗꒚ﾓ").intern().equalsIgnoreCase(str)) {
            return false;
        }
        int i2 = 0;
        while (true) {
            if (i2 >= str.length()) {
                z = true;
                break;
            } else if (str.charAt(i2) != '0') {
                break;
            } else {
                i2++;
            }
        }
        return !z;
    }

    @Nullable
    public <T> T a(String str, T t) {
        T t2;
        JSONObject r = r();
        if (r == null || (t2 = (T) r.opt(str)) == null) {
            t2 = null;
        }
        return t2 == null ? t : t2;
    }

    private boolean a(c cVar) {
        boolean z = !this.f1394c.O() && cVar.f1378d;
        if (h.f1489b) {
            h.a(m638("\ue539獇꒓ﾛ\ue504獛꒘ﾜ\ue511獐꒙ﾒ\ue504獗꒔\uffdf").intern() + cVar + m638("\ue577").intern() + z, null);
        }
        return z;
    }

    public void c(String str) {
        if (b(m638("\ue522獑꒓ﾍ\ue508獗꒘ﾖ\ue526獗꒓ﾠ\ue53e獆").intern(), str)) {
            this.f1394c.b(str);
        }
    }

    public synchronized void d(String str) {
        String[] split;
        String optString = r().optString(m638("\ue536獀꒩ﾉ\ue532獐ꒅﾖ\ue538獌").intern());
        if (!TextUtils.isEmpty(optString)) {
            for (String str2 : optString.split(m638("\ue57b").intern())) {
                if (!TextUtils.isEmpty(str2) && str2.equals(str)) {
                    if (h.f1489b) {
                        h.a(m638("\ue536獆꒒ﾺ\ue52f獒꒙ﾌ\ue532獆꒠ﾖ\ue533猂ꒄﾚ\ue536獆\ua48f\uffdf\ue536獆꒒ﾚ\ue533猂").intern() + optString, null);
                    }
                    return;
                }
            }
            str = optString + m638("\ue57b").intern() + str;
        }
        b(m638("\ue536獀꒩ﾉ\ue532獐ꒅﾖ\ue538獌").intern(), str);
        this.f1394c.e(str);
        if (h.f1489b) {
            h.a(m638("\ue536獆꒒ﾺ\ue52f獒꒙ﾌ\ue532獆꒠ﾖ\ue533猂").intern() + str, null);
        }
    }

    public void a(JSONObject jSONObject) {
        this.f1394c.b(jSONObject);
        b(jSONObject);
    }

    private String a(Set<String> set) {
        StringBuilder sb = new StringBuilder();
        Iterator<String> it = set.iterator();
        while (it.hasNext()) {
            sb.append(it.next());
            if (it.hasNext()) {
                sb.append(m638("\ue57b").intern());
            }
        }
        return sb.toString();
    }

    private synchronized void b(JSONObject jSONObject) {
        if (jSONObject == null) {
            h.b(m638("\ue539獗꒚ﾓ\ue577獃꒔ﾜ\ue538獌꒐ﾖ\ue530").intern(), null);
            return;
        }
        String optString = r().optString(m638("\ue536獀꒩ﾉ\ue532獐ꒅﾖ\ue538獌").intern());
        if (!TextUtils.isEmpty(optString)) {
            String[] split = optString.split(m638("\ue57b").intern());
            Set<String> hashSet = new HashSet<>();
            for (String str : split) {
                if (!TextUtils.isEmpty(str)) {
                    hashSet.add(str);
                }
            }
            Iterator<String> keys = jSONObject.keys();
            HashSet hashSet2 = new HashSet();
            while (keys.hasNext()) {
                String next = keys.next();
                if (next instanceof String) {
                    String str2 = next;
                    if (!TextUtils.isEmpty(str2)) {
                        try {
                            hashSet2.add(jSONObject.getJSONObject(str2).optString(m638("\ue521獋꒒").intern()));
                        } catch (JSONException e2) {
                            h.a(e2);
                        }
                    }
                }
            }
            hashSet.retainAll(hashSet2);
            b(m638("\ue536獀꒩ﾉ\ue532獐ꒅﾖ\ue538獌").intern(), a(hashSet));
        }
    }

    public void a(HashMap<String, Object> hashMap) {
        String intern = m638("\ue534獗ꒅﾋ\ue538獏").intern();
        JSONObject jSONObject = null;
        if (hashMap != null && !hashMap.isEmpty()) {
            try {
                jSONObject = r().optJSONObject(intern);
                if (jSONObject == null) {
                    jSONObject = new JSONObject();
                }
                for (Map.Entry<String, Object> entry : hashMap.entrySet()) {
                    if (!TextUtils.isEmpty(entry.getKey())) {
                        jSONObject.put(entry.getKey(), entry.getValue());
                    }
                }
            } catch (JSONException e2) {
                h.a(e2);
            }
        }
        if (b(intern, jSONObject)) {
            this.f1394c.a(jSONObject);
        }
    }

    public void a(String str) {
        if (b(m638("\ue536獀꒩ﾌ\ue533獉꒩ﾉ\ue532獐ꒅﾖ\ue538獌").intern(), str)) {
            this.f1394c.a(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(JSONObject jSONObject, String str, String str2) {
        if (!TextUtils.isEmpty(str2)) {
            jSONObject.put(str, str2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0136 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:45:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean a(org.json.JSONObject r17, java.lang.String r18, java.lang.String r19, java.lang.String r20) {
        /*
            Method dump skipped, instructions count: 314
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.embedapplog.c.i.a(org.json.JSONObject, java.lang.String, java.lang.String, java.lang.String):boolean");
    }

    public void b(String str) {
        if (b(m638("\ue522獑꒓ﾍ\ue508獃꒑ﾚ\ue539獖").intern(), str)) {
            this.f1394c.d(str);
        }
    }

    private boolean b(String str, Object obj) {
        boolean z;
        Object opt = r().opt(str);
        if ((obj == null || obj.equals(opt)) && (obj != null || opt == null)) {
            z = false;
        } else {
            synchronized (this) {
                try {
                    JSONObject jSONObject = this.f1395d;
                    JSONObject jSONObject2 = new JSONObject();
                    com.bytedance.embedapplog.util.i.b(jSONObject2, jSONObject);
                    jSONObject2.put(str, obj);
                    this.f1395d = jSONObject2;
                } catch (JSONException e2) {
                    h.a(e2);
                }
            }
            z = true;
        }
        h.a(m638("\ue522獒꒒ﾞ\ue523獇꒾ﾚ\ue536獆꒓ﾍ\ue57b猂").intern() + str + m638("\ue57b猂").intern() + opt + m638("\ue57b猂").intern() + obj, null);
        return z;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean e(String str) {
        int length = str != null ? str.length() : 0;
        if (length < 13 || length > 128) {
            return false;
        }
        for (int i2 = 0; i2 < length; i2++) {
            char charAt = str.charAt(i2);
            if ((charAt < '0' || charAt > '9') && ((charAt < 'a' || charAt > 'f') && ((charAt < 'A' || charAt > 'F') && charAt != '-'))) {
                return false;
            }
        }
        return true;
    }
}
