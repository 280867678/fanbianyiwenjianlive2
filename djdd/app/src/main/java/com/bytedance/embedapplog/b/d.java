package com.bytedance.embedapplog.b;

import android.content.Context;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Pair;
import com.bytedance.embedapplog.c.h;
import com.bytedance.embedapplog.c.i;
import com.bytedance.embedapplog.util.e;
import com.bytedance.embedapplog.util.f;
import com.pgl.sys.ces.out.ISdkLite;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* loaded from: classes.dex */
class d extends c {

    /* renamed from: g  reason: collision with root package name */
    private static final Pattern f1328g = Pattern.compile(m602("\uf53d\udf25\uf2a9ￏ\uf54b\udf42\uf2df").intern());

    /* renamed from: d  reason: collision with root package name */
    private final h f1329d;

    /* renamed from: e  reason: collision with root package name */
    private final i f1330e;

    /* renamed from: f  reason: collision with root package name */
    private int f1331f = 1;

    /* JADX INFO: Access modifiers changed from: package-private */
    public d(Context context, i iVar, h hVar) {
        super(context);
        this.f1330e = iVar;
        this.f1329d = hVar;
    }

    private static String a(JSONObject jSONObject) {
        if (jSONObject == null || jSONObject.length() == 0) {
            return null;
        }
        return a(jSONObject.toString());
    }

    /* renamed from: ٌٌٌََُُُُُِّّْْٕٕٖٕٖٜٜٜٕٛ٘٘ٞٞٝٓٝٝٛ٘ٙ٘ٙٚٚ  reason: not valid java name and contains not printable characters */
    private static int m601(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 442389874;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًٌٍٍٍٍََّٖٖٟٕٟٟٜٟٜٖٞٓٝٙٓٓٚٙٓٛٗٛٙٔٝٙٓٚٝٝ  reason: not valid java name and contains not printable characters */
    private static String m602(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 62822));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 57211));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 62082));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    @Override // com.bytedance.embedapplog.b.c
    boolean a() {
        return true;
    }

    @Override // com.bytedance.embedapplog.b.c
    long b() {
        long A = this.f1329d.A() + 21600000;
        Long C = this.f1329d.C();
        if (C == null) {
            return A;
        }
        if (C.longValue() == 0) {
            return 0L;
        }
        Long E = this.f1329d.E();
        if (E == null) {
            return A;
        }
        long longValue = E.longValue() + 1800000;
        return longValue < A ? longValue : A;
    }

    @Override // com.bytedance.embedapplog.b.c
    long[] c() {
        return i.f1350g;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0111  */
    @Override // com.bytedance.embedapplog.b.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean d() {
        /*
            Method dump skipped, instructions count: 318
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.embedapplog.b.d.d():boolean");
    }

    @Override // com.bytedance.embedapplog.b.c
    String e() {
        return m602("\uf505").intern();
    }

    private static String a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            byte[] bytes = str.getBytes(m602("\uf533\udf2f\uf2c4ￒ\uf55e").intern());
            int length = bytes.length;
            for (int i2 = 0; i2 < length; i2++) {
                bytes[i2] = (byte) (bytes[i2] ^ (-99));
            }
            return Base64.encodeToString(bytes, 10);
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x00a4 -> B:124:0x00b1). Please submit an issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x00b0 -> B:124:0x00b1). Please submit an issue!!! */
    private JSONObject b(String str) {
        TelephonyManager telephonyManager;
        String intern = m602("\uf508\udf14\uf2ddﾍ\uf507\udf0c\uf2ddﾏ\uf50e\udf14\uf2ecﾚ").intern();
        JSONObject jSONObject = new JSONObject();
        HashSet<Integer> B = this.f1329d.B();
        if (B.isEmpty()) {
            return null;
        }
        try {
            telephonyManager = (TelephonyManager) this.f1325a.getSystemService(m602("\uf516\udf13\uf2edﾑ\uf503").intern());
        } catch (Throwable unused) {
            telephonyManager = null;
        }
        if (telephonyManager == null) {
            return null;
        }
        String intern2 = m602("\uf50b\udf24\uf2f2ﾗ\uf509\udf15\uf2e7ﾠ\uf508\udf0e\uf2efﾝ\uf503\udf09").intern();
        if (B.contains(1) && jSONObject.isNull(intern2) && e.a(intern2)) {
            try {
                String a2 = a(telephonyManager);
                if (a2 != null && a2.length() > 0) {
                    jSONObject.put(intern2, a2);
                }
            } catch (Throwable th) {
                try {
                    jSONObject.put(m602("\uf508\udf14\uf2ddﾒ\uf539\udf0b\uf2eaﾐ\uf508\udf1e").intern(), th.getClass().getName());
                } catch (Exception unused2) {
                }
            }
            try {
                String d2 = e.d(telephonyManager);
                if (d2 == null || d2.length() <= 0) {
                    jSONObject.put(intern, m602("\uf503\udf16\uf2f2ﾋ\uf51f").intern());
                } else {
                    jSONObject.put(m602("\uf514\udf1a\uf2f5ﾠ\uf516\udf13\uf2edﾑ\uf503\udf24\uf2ecﾊ\uf50b\udf19\uf2e7ﾍ").intern(), d2);
                }
            } catch (Throwable th2) {
                try {
                    jSONObject.put(intern, th2.getClass().getName());
                } catch (Exception unused3) {
                }
            }
        }
        String intern3 = m602("\uf515\udf12\uf2efﾠ\uf515\udf1e\uf2f0ﾖ\uf507\udf17").intern();
        if (B.contains(2) && jSONObject.isNull(intern3) && e.a(intern3)) {
            try {
                String b2 = e.b(telephonyManager);
                if (b2 != null && b2.length() > 0 && b2.length() < 30) {
                    jSONObject.put(intern3, b2);
                }
            } catch (Throwable unused4) {
            }
        }
        String intern4 = m602("\uf515\udf0e\uf2e0ﾌ\uf505\udf09\uf2ebﾝ\uf503\udf24\uf2ebﾛ").intern();
        if (B.contains(3) && jSONObject.isNull(intern4) && e.a(intern4)) {
            try {
                String c2 = e.c(telephonyManager);
                if (c2 != null && c2.length() > 0 && c2.length() < 30) {
                    jSONObject.put(intern4, c2);
                }
            } catch (Throwable unused5) {
            }
        }
        String intern5 = m602("\uf515\udf12\uf2efﾠ\uf509\udf0b").intern();
        if (B.contains(4) && jSONObject.isNull(intern5) && e.a(intern5)) {
            try {
                String simOperator = telephonyManager.getSimOperator();
                if (simOperator != null && simOperator.length() > 0 && simOperator.length() < 30) {
                    jSONObject.put(intern5, simOperator);
                }
            } catch (Throwable unused6) {
            }
        }
        String intern6 = m602("\uf508\udf1e\uf2f6ﾠ\uf509\udf0b").intern();
        if (B.contains(4) && jSONObject.isNull(intern6) && e.a(intern6)) {
            try {
                String networkOperator = telephonyManager.getNetworkOperator();
                if (networkOperator != null && networkOperator.length() > 0 && networkOperator.length() < 30) {
                    jSONObject.put(intern6, networkOperator);
                }
            } catch (Throwable unused7) {
            }
        }
        String intern7 = m602("\uf516\udf13\uf2edﾑ\uf503\udf24\uf2f6ﾆ\uf516\udf1e").intern();
        if (B.contains(4) && jSONObject.isNull(intern7) && e.a(intern7)) {
            try {
                jSONObject.put(intern7, telephonyManager.getPhoneType());
            } catch (Exception unused8) {
            }
        }
        String intern8 = m602("\uf508\udf1e\uf2f6ﾠ\uf512\udf02\uf2f2ﾚ").intern();
        if (B.contains(4) && jSONObject.isNull(intern8) && e.a(intern8)) {
            try {
                jSONObject.put(intern8, telephonyManager.getNetworkType());
            } catch (Exception unused9) {
            }
        }
        String intern9 = m602("\uf511\udf12\uf2e4ﾖ\uf539\udf19\uf2f1ﾌ\uf50f\udf1f").intern();
        if (B.contains(6) && e.a(intern9)) {
            try {
                if (TextUtils.isEmpty(str)) {
                    str = com.bytedance.embedapplog.util.d.b(this.f1325a);
                }
                if (!TextUtils.isEmpty(str)) {
                    jSONObject.put(intern9, str);
                }
            } catch (Exception unused10) {
            }
        }
        return jSONObject;
    }

    private static String a(TelephonyManager telephonyManager) {
        String d2 = e.d(telephonyManager);
        if (TextUtils.isEmpty(d2)) {
            return "";
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(Pair.create(Pattern.compile(m602("\uf538\udf53\uf2deￔ\uf55e\udf4d\uf2ab\uffc0\uf54e\udf4a\uf2deﾛ\uf51d\udf4a\uf2b2ﾂ\uf54f\udf5f").intern()), m602("\uf542\udf49").intern()));
        return !TextUtils.isEmpty(a(d2, arrayList)) ? f.a(d2) : "";
    }

    private static String a(String str, List<Pair<Pattern, String>> list) {
        if (!(list == null || list.size() == 0 || TextUtils.isEmpty(str))) {
            String replaceAll = f1328g.matcher(str).replaceAll("");
            for (Pair<Pattern, String> pair : list) {
                Matcher matcher = ((Pattern) pair.first).matcher(replaceAll);
                if (matcher.matches()) {
                    return matcher.replaceAll((String) pair.second);
                }
            }
        }
        return null;
    }
}
