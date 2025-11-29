package com.bytedance.embedapplog.c;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.ali.auth.third.core.model.Constants;
import com.bytedance.embedapplog.InitConfig;
import com.bytedance.embedapplog.e.a;
import com.bytedance.embedapplog.util.g;
import com.bytedance.embedapplog.util.i;
import com.pgl.sys.ces.out.ISdkLite;
import java.util.ArrayList;
import java.util.HashSet;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class h {

    /* renamed from: a  reason: collision with root package name */
    private final Context f1383a;

    /* renamed from: b  reason: collision with root package name */
    private final InitConfig f1384b;

    /* renamed from: c  reason: collision with root package name */
    private final SharedPreferences f1385c;

    /* renamed from: d  reason: collision with root package name */
    private final SharedPreferences f1386d;

    /* renamed from: e  reason: collision with root package name */
    private final SharedPreferences f1387e;

    /* renamed from: f  reason: collision with root package name */
    private volatile JSONObject f1388f;

    /* renamed from: g  reason: collision with root package name */
    private volatile JSONObject f1389g;

    /* renamed from: h  reason: collision with root package name */
    private volatile HashSet<Integer> f1390h;

    public h(Context context, InitConfig initConfig) {
        this.f1383a = context;
        this.f1384b = initConfig;
        this.f1387e = this.f1383a.getSharedPreferences(m635("\u1c80ꥶ컟ﾚ\u1c81ꥄ컜ﾏ\u1c95ꥷ컒ﾘ\u1cbaꥨ컉ﾞ\u1c91ꥨ").intern(), 0);
        this.f1385c = this.f1383a.getSharedPreferences(m635("\u1c80ꥶ컟ﾚ\u1c81ꥄ컕ﾚ\u1c84\ua97f컘ﾍ\u1cbaꥸ컈ﾌ\u1c91ꥴ컐").intern(), 0);
        this.f1386d = this.f1383a.getSharedPreferences(m635("\u1c80ꥶ컟ﾚ\u1c81ꥄ컑ﾞ\u1c96ꥯ컢ﾌ\u1c95ꥄ컎ﾚ\u1c96ꥨ컔ﾐ\u1c8b").intern(), 0);
    }

    /* renamed from: ًًًًًًًَََِْْٖٕٜٟٕٜٜٟٜٟٓ٘ٝٚٝٗٗٗٗٓٛٓٞٔٞٙٛ  reason: not valid java name and contains not printable characters */
    private static String m635(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 7397));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 43291));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 52925));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًٌٌٍََََُُِّّّّْْْٕٜٟٟٖٖٖٟٝ٘ٙٙٔٗٙٔٔٛٝٙٛ  reason: not valid java name and contains not printable characters */
    private static int m636(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 227008184;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public long A() {
        return this.f1387e.getLong(m635("\u1c84ꥫ컍ﾠ\u1c89ꥴ컚ﾠ\u1c89ꥺ컎ﾋ\u1cbaꥸ컒ﾑ\u1c83ꥲ컚ﾠ\u1c91ꥲ컐ﾚ").intern(), 0L);
    }

    public HashSet<Integer> B() {
        HashSet<Integer> hashSet = this.f1390h;
        if (hashSet == null) {
            try {
                JSONArray jSONArray = new JSONArray(this.f1387e.getString(m635("\u1c83ꥲ컓ﾘ\u1c80ꥩ컍ﾍ\u1c8cꥵ컉ﾠ\u1c86ꥴ컙ﾚ\u1c96").intern(), m635("\u1cbeꥆ").intern()));
                int length = jSONArray.length();
                HashSet<Integer> hashSet2 = new HashSet<>(length);
                for (int i2 = 0; i2 < length; i2++) {
                    int i3 = jSONArray.getInt(i2);
                    if (i3 > 0) {
                        hashSet2.add(Integer.valueOf(i3));
                    }
                }
                hashSet = hashSet2;
            } catch (Throwable th) {
                com.bytedance.embedapplog.util.h.a(th);
                hashSet = new HashSet<>();
            }
            this.f1390h = hashSet;
        }
        return hashSet;
    }

    public Long C() {
        if (B().size() > 0) {
            return Long.valueOf(this.f1387e.getLong(m635("\u1c96\ua97e컓ﾛ\u1cba\ua97d컔ﾑ\u1c82\ua97e컏ﾏ\u1c97ꥲ컓ﾋ\u1cbaꥯ컔ﾒ\u1c80").intern(), 0L));
        }
        return null;
    }

    public String D() {
        return this.f1387e.getString(m635("\u1c89ꥺ컎ﾋ\u1cbaꥬ컔ﾙ\u1c8cꥄ컟ﾌ\u1c96ꥲ컙").intern(), null);
    }

    public Long E() {
        if (B().contains(6)) {
            return Long.valueOf(this.f1387e.getLong(m635("\u1c89ꥺ컎ﾋ\u1cbaꥸ컕ﾚ\u1c86ꥰ컢ﾝ\u1c96ꥨ컔ﾛ\u1cbaꥯ컔ﾒ\u1c80").intern(), 0L));
        }
        return null;
    }

    public int F() {
        return this.f1387e.getInt(m635("\u1c87ꥺ컋ﾠ\u1c88ꥴ컓ﾖ\u1c91ꥴ컏ﾠ\u1c97ꥺ컉ﾚ").intern(), 0);
    }

    public String G() {
        return this.f1384b.getAid();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String H() {
        return this.f1384b.getChannel();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String I() {
        return this.f1384b.getGoogleAid();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String J() {
        return this.f1384b.getLanguage();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String K() {
        return this.f1384b.getRegion();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String L() {
        return this.f1385c.getString(m635("\u1c8d\ua97e컜ﾛ\u1c80ꥩ컢ﾜ\u1c90ꥨ컉ﾐ\u1c88ꥄ컔ﾑ\u1c83ꥴ").intern(), null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String M() {
        return this.f1385c.getString(m635("\u1c84ꥹ컢ﾌ\u1c81ꥰ컢ﾉ\u1c80ꥩ컎ﾖ\u1c8aꥵ").intern(), "");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String N() {
        return this.f1385c.getString(m635("\u1c90ꥨ컘ﾍ\u1cbaꥮ컓ﾖ\u1c94ꥮ컘ﾠ\u1c8c\ua97f").intern(), null);
    }

    public boolean O() {
        if (this.f1384b.getProcess() == 0) {
            this.f1384b.setProcess(!i.a(this.f1383a).contains(m635("᳟").intern()));
        }
        return this.f1384b.getProcess() == 1;
    }

    public long P() {
        return this.f1387e.getLong(m635("\u1c84ꥹ컉ﾚ\u1c96ꥯ컢ﾙ\u1c80ꥯ컞ﾗ\u1cbaꥲ컓ﾋ\u1c80ꥩ컋ﾞ\u1c89").intern(), 0L);
    }

    public String Q() {
        if (!TextUtils.isEmpty(this.f1384b.getAbVersion())) {
            return this.f1384b.getAbVersion();
        }
        return this.f1385c.getString(m635("\u1c84ꥹ컢ﾉ\u1c80ꥩ컎ﾖ\u1c8aꥵ").intern(), null);
    }

    public JSONObject R() {
        JSONObject jSONObject = this.f1388f;
        if (jSONObject == null) {
            synchronized (this) {
                try {
                    if (S()) {
                        jSONObject = new JSONObject(this.f1385c.getString(m635("\u1c84ꥹ컢ﾜ\u1c8aꥵ컛ﾖ\u1c82ꥮ컏ﾚ").intern(), ""));
                    }
                } catch (JSONException unused) {
                }
                if (jSONObject == null) {
                    jSONObject = new JSONObject();
                }
                this.f1388f = jSONObject;
            }
        }
        return jSONObject;
    }

    public boolean S() {
        return this.f1387e.getBoolean(m635("\u1c87ꥺ컋ﾠ\u1c84ꥹ컢ﾜ\u1c8aꥵ컛ﾖ\u1c82").intern(), false);
    }

    public boolean T() {
        return this.f1387e.getBoolean(m635("\u1c87ꥺ컋ﾠ\u1c89ꥴ컚ﾠ\u1c86ꥴ컑ﾓ\u1c80ꥸ컉").intern(), false);
    }

    public void a(long j2) {
    }

    public void a(String str, int i2) {
        this.f1386d.edit().putString(m635("\u1c96\ua97e컎ﾌ\u1c8cꥴ컓ﾠ\u1c89ꥺ컎ﾋ\u1cba\ua97f컜ﾆ").intern(), str).putInt(m635("\u1c96\ua97e컎ﾌ\u1c8cꥴ컓ﾠ\u1c8aꥩ컙ﾚ\u1c97").intern(), i2).apply();
    }

    public void a(HashSet<String> hashSet, HashSet<String> hashSet2) {
    }

    public boolean a(ArrayList<a> arrayList) {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(String str) {
        this.f1385c.edit().putString(m635("\u1c90ꥨ컘ﾍ\u1cbaꥮ컓ﾖ\u1c94ꥮ컘ﾠ\u1c8c\ua97f").intern(), str).apply();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String c() {
        return null;
    }

    public JSONObject c(String str) {
        return R().optJSONObject(str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String d() {
        return this.f1384b.getReleaseBuild();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Nullable
    public String e() {
        return this.f1387e.getString(m635("\u1c90ꥨ컘ﾍ\u1cbaꥺ컚ﾚ\u1c8bꥯ").intern(), null);
    }

    public long f() {
        return Constants.mBusyControlThreshold;
    }

    public String g() {
        return this.f1384b.getAppName();
    }

    public int h() {
        return this.f1384b.getVersionCode();
    }

    public int i() {
        return this.f1384b.getUpdateVersionCode();
    }

    public int j() {
        return this.f1384b.getManifestVersionCode();
    }

    public String k() {
        return this.f1384b.getVersion();
    }

    public String l() {
        return this.f1384b.getTweakedChannel();
    }

    public String m() {
        return this.f1384b.getAbClient();
    }

    public String n() {
        return this.f1384b.getAbGroup();
    }

    public String o() {
        return this.f1384b.getAbFeature();
    }

    public String p() {
        return this.f1384b.getVersionMinor();
    }

    public String q() {
        return this.f1384b.getAppImei() == null ? "" : this.f1384b.getAppImei();
    }

    public boolean r() {
        return this.f1384b.isMacEnable();
    }

    public boolean s() {
        return this.f1384b.isImeiEnable();
    }

    public CharSequence t() {
        return this.f1384b.getZiJieCloudPkg();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String u() {
        return this.f1384b.getAliyunUdid();
    }

    public String v() {
        return this.f1386d.getString(m635("\u1c96\ua97e컎ﾌ\u1c8cꥴ컓ﾠ\u1c89ꥺ컎ﾋ\u1cba\ua97f컜ﾆ").intern(), "");
    }

    public int w() {
        return this.f1386d.getInt(m635("\u1c96\ua97e컎ﾌ\u1c8cꥴ컓ﾠ\u1c8aꥩ컙ﾚ\u1c97").intern(), 0);
    }

    public SharedPreferences x() {
        return this.f1387e;
    }

    public boolean y() {
        return this.f1384b.isPlayEnable();
    }

    public JSONObject z() {
        return this.f1389g;
    }

    public void a(JSONObject jSONObject, boolean z, String str) {
        if (com.bytedance.embedapplog.util.h.f1489b) {
            com.bytedance.embedapplog.util.h.a(m635("\u1c96\ua97e컉ﾼ\u1c8aꥵ컛ﾖ\u1c82ꤷ캝").intern() + jSONObject.toString(), null);
        }
        this.f1389g = jSONObject;
        long currentTimeMillis = System.currentTimeMillis();
        SharedPreferences.Editor edit = this.f1387e.edit();
        String intern = m635("\u1c96\ua97e컎ﾌ\u1c8cꥴ컓ﾠ\u1c8cꥵ컉ﾚ\u1c97ꥭ컜ﾓ").intern();
        long optInt = jSONObject.optInt(intern, 0);
        if (optInt <= 0 || optInt > 604800) {
            edit.remove(intern);
        } else {
            edit.putLong(intern, optInt * 1000);
        }
        String intern2 = m635("\u1c87ꥺ컉ﾜ\u1c8dꥄ컘ﾉ\u1c80ꥵ컉ﾠ\u1c8cꥵ컉ﾚ\u1c97ꥭ컜ﾓ").intern();
        long optInt2 = jSONObject.optInt(intern2, 0);
        if (optInt2 <= 0 || optInt2 > 604800) {
            edit.remove(intern2);
        } else {
            edit.putLong(intern2, optInt2 * 1000);
        }
        String intern3 = m635("\u1c96\ua97e컓ﾛ\u1cbaꥷ컜ﾊ\u1c8bꥸ컕ﾠ\u1c91ꥲ컐ﾚ\u1c89ꥢ").intern();
        int optInt3 = jSONObject.optInt(intern3, 0);
        if (optInt3 <= 0 || optInt3 > 604800) {
            edit.remove(intern3);
        } else {
            edit.putInt(intern3, optInt3);
        }
        String intern4 = m635("\u1c84ꥹ컉ﾚ\u1c96ꥯ컢ﾙ\u1c80ꥯ컞ﾗ\u1cbaꥲ컓ﾋ\u1c80ꥩ컋ﾞ\u1c89").intern();
        long optInt4 = jSONObject.optInt(intern4, 0);
        if (optInt4 <= 20 || optInt4 > 604800) {
            edit.remove(intern4);
        } else {
            edit.putLong(intern4, optInt4 * 1000);
        }
        String intern5 = m635("\u1c87ꥺ컋ﾠ\u1c89ꥴ컚ﾠ\u1c86ꥴ컑ﾓ\u1c80ꥸ컉").intern();
        boolean optBoolean = jSONObject.optBoolean(intern5, true);
        if (optBoolean) {
            edit.putBoolean(intern5, true);
        } else {
            edit.remove(intern5);
        }
        com.bytedance.embedapplog.util.h.f1488a = optBoolean;
        String intern6 = m635("\u1c87ꥺ컋ﾠ\u1c84ꥹ컢ﾜ\u1c8aꥵ컛ﾖ\u1c82").intern();
        if (jSONObject.optBoolean(intern6, false)) {
            edit.putBoolean(intern6, true);
        } else {
            edit.remove(intern6);
        }
        String intern7 = m635("\u1c83ꥲ컓ﾘ\u1c80ꥩ컍ﾍ\u1c8cꥵ컉ﾠ\u1c86ꥴ컙ﾚ\u1c96").intern();
        JSONArray optJSONArray = jSONObject.optJSONArray(intern7);
        if (optJSONArray == null || optJSONArray.length() <= 0) {
            edit.remove(intern7);
        } else {
            edit.putString(intern7, optJSONArray.toString());
        }
        this.f1390h = null;
        String intern8 = m635("\u1c87ꥺ컋ﾠ\u1c88ꥴ컓ﾖ\u1c91ꥴ컏ﾠ\u1c97ꥺ컉ﾚ").intern();
        int optInt5 = jSONObject.optInt(intern8, 0);
        if (optInt5 <= 0 || optInt5 > 100) {
            edit.remove(intern8);
            g.a(false);
        } else {
            edit.putInt(intern8, optInt5);
            g.a(true);
        }
        if (z) {
            edit.putLong(m635("\u1c96\ua97e컓ﾛ\u1cba\ua97d컔ﾑ\u1c82\ua97e컏ﾏ\u1c97ꥲ컓ﾋ\u1cbaꥯ컔ﾒ\u1c80").intern(), currentTimeMillis);
        }
        if (!TextUtils.isEmpty(str)) {
            edit.putString(m635("\u1c89ꥺ컎ﾋ\u1cbaꥬ컔ﾙ\u1c8cꥄ컟ﾌ\u1c96ꥲ컙").intern(), str);
            edit.putLong(m635("\u1c89ꥺ컎ﾋ\u1cbaꥸ컕ﾚ\u1c86ꥰ컢ﾝ\u1c96ꥨ컔ﾛ\u1cbaꥯ컔ﾒ\u1c80").intern(), currentTimeMillis);
        }
        edit.putLong(m635("\u1c84ꥫ컍ﾠ\u1c89ꥴ컚ﾠ\u1c89ꥺ컎ﾋ\u1cbaꥸ컒ﾑ\u1c83ꥲ컚ﾠ\u1c91ꥲ컐ﾚ").intern(), currentTimeMillis);
        edit.apply();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(JSONObject jSONObject) {
        com.bytedance.embedapplog.util.h.a(m635("\u1c96\ua97e컉ﾾ\u1c87\ua958컒ﾑ\u1c83ꥲ컚ￓ᳅").intern() + jSONObject.toString(), null);
        this.f1385c.edit().putString(m635("\u1c84ꥹ컢ﾜ\u1c8aꥵ컛ﾖ\u1c82ꥮ컏ﾚ").intern(), jSONObject.toString()).apply();
        this.f1388f = null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void d(String str) {
        this.f1387e.edit().putString(m635("\u1c90ꥨ컘ﾍ\u1cbaꥺ컚ﾚ\u1c8bꥯ").intern(), str).apply();
    }

    public void e(String str) {
        this.f1385c.edit().putString(m635("\u1c84ꥹ컢ﾉ\u1c80ꥩ컎ﾖ\u1c8aꥵ").intern(), str).apply();
    }

    public long b() {
        return this.f1387e.getLong(m635("\u1c87ꥺ컉ﾜ\u1c8dꥄ컘ﾉ\u1c80ꥵ컉ﾠ\u1c8cꥵ컉ﾚ\u1c97ꥭ컜ﾓ").intern(), 30000L);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(JSONObject jSONObject) {
        this.f1385c.edit().putString(m635("\u1c8d\ua97e컜ﾛ\u1c80ꥩ컢ﾜ\u1c90ꥨ컉ﾐ\u1c88ꥄ컔ﾑ\u1c83ꥴ").intern(), jSONObject != null ? jSONObject.toString() : "").apply();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(String str) {
        this.f1385c.edit().putString(m635("\u1c84ꥹ컢ﾌ\u1c81ꥰ컢ﾉ\u1c80ꥩ컎ﾖ\u1c8aꥵ").intern(), str).apply();
    }

    public long a() {
        return this.f1387e.getLong(m635("\u1c96\ua97e컎ﾌ\u1c8cꥴ컓ﾠ\u1c8cꥵ컉ﾚ\u1c97ꥭ컜ﾓ").intern(), 30000L);
    }
}
