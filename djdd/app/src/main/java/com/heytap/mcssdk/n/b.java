package com.heytap.mcssdk.n;

import android.text.TextUtils;
import com.heytap.mcssdk.o.e;
import com.pgl.sys.ces.out.ISdkLite;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class b extends d {
    public static final String APP_KEY = "appKey";
    public static final String APP_SECRET = "appSecret";
    public static final String CODE = "code";
    public static final int COMMANAD_NOTIFICATION_ALLOWANCE = 12313;
    public static final String COMMAND = "command";
    public static final int COMMAND_BASE = 12288;
    public static final int COMMAND_CLEAR_ALL_NOTIFICATION = 12305;
    public static final int COMMAND_CLEAR_NOTIFICATION = 12304;
    public static final int COMMAND_CLEAR_NOTIFICATION_TYPE = 12308;
    public static final int COMMAND_CLEAR_PKG_NOTIFICATION = 12311;
    public static final int COMMAND_GET_ACCOUNTS = 12302;
    public static final int COMMAND_GET_ALIAS = 12293;
    public static final int COMMAND_GET_NOTIFICATION_STATUS = 12309;
    public static final int COMMAND_GET_PUSH_STATUS = 12306;
    public static final int COMMAND_GET_TAGS = 12296;
    public static final int COMMAND_PAUSE_PUSH = 12299;
    public static final int COMMAND_REGISTER = 12289;
    public static final int COMMAND_RESUME_PUSH = 12300;
    public static final int COMMAND_SEND_INSTANT_ACK = 12312;
    public static final int COMMAND_SET_ACCOUNTS = 12301;
    public static final int COMMAND_SET_ALIAS = 12292;
    public static final int COMMAND_SET_NOTIFICATION_SETTINGS = 12310;
    public static final int COMMAND_SET_NOTIFICATION_TYPE = 12307;
    public static final int COMMAND_SET_PUSH_TIME = 12298;
    public static final int COMMAND_SET_TAGS = 12295;
    public static final int COMMAND_STATISTIC = 12291;
    public static final int COMMAND_UNREGISTER = 12290;
    public static final int COMMAND_UNSET_ACCOUNTS = 12303;
    public static final int COMMAND_UNSET_ALIAS = 12294;
    public static final int COMMAND_UNSET_TAGS = 12297;
    public static final String PARAMS = "params";
    public static final String REGISTER_ID = "registerID";
    public static final String SDK_VERSION = "sdkVersion";
    public static final String TYPE_ALIAS = "alias";
    public static final String TYPE_NULL = null;
    public static final String TYPE_TAGS = "tags";
    private static final String l = "&";

    /* renamed from: d  reason: collision with root package name */
    private String f5334d;

    /* renamed from: e  reason: collision with root package name */
    private String f5335e;

    /* renamed from: f  reason: collision with root package name */
    private String f5336f;

    /* renamed from: g  reason: collision with root package name */
    private String f5337g;

    /* renamed from: h  reason: collision with root package name */
    private int f5338h;

    /* renamed from: i  reason: collision with root package name */
    private String f5339i;

    /* renamed from: j  reason: collision with root package name */
    private int f5340j = -2;

    /* renamed from: k  reason: collision with root package name */
    private String f5341k;

    public static <T> String a(List<T> list) {
        StringBuilder sb = new StringBuilder();
        for (T t : list) {
            sb.append(t);
            sb.append(m4375("\uab96").intern());
        }
        return sb.toString();
    }

    public static List<i> a(String str, String str2, String str3, String str4) {
        ArrayList arrayList;
        JSONException e2;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            JSONArray jSONArray = new JSONObject(str).getJSONArray(str2);
            arrayList = new ArrayList();
            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                try {
                    JSONObject jSONObject = jSONArray.getJSONObject(i2);
                    i iVar = new i();
                    iVar.a(jSONObject.getString(str4));
                    iVar.b(jSONObject.getString(str3));
                    arrayList.add(iVar);
                } catch (JSONException e3) {
                    e2 = e3;
                    e2.printStackTrace();
                    e.a(m4375("ꯀ뒠䉤ﾌꯕ뒕䉹ﾬꯅ뒣䉥ﾜꯂ뒨䉴ﾚꯢ뒤䉥ﾊꯜ뒵䉚ﾖꯃ뒵䈻ￒ").intern() + arrayList);
                    return arrayList;
                }
            }
        } catch (JSONException e4) {
            e2 = e4;
            arrayList = null;
        }
        e.a(m4375("ꯀ뒠䉤ﾌꯕ뒕䉹ﾬꯅ뒣䉥ﾜꯂ뒨䉴ﾚꯢ뒤䉥ﾊꯜ뒵䉚ﾖꯃ뒵䈻ￒ").intern() + arrayList);
        return arrayList;
    }

    public static List<String> i(String str) {
        ArrayList arrayList = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String[] split = str.split(m4375("\uab96").intern());
        if (split.length > 0) {
            arrayList = new ArrayList();
            for (String str2 : split) {
                if (!TextUtils.isEmpty(str2)) {
                    arrayList.add(str2);
                }
            }
        }
        return arrayList;
    }

    /* renamed from: ٌٌٌٍٍٍََََُُُِّّْْٕٖٟٖٜٖٟٓٙٓ٘ٓٞٛٗٓٚٓٚٝٚ٘  reason: not valid java name and contains not printable characters */
    private static String m4375(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 43952));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 46273));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 16918));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًٌٍٍٍََِِْْْْٜٕٕٕٕٕٔٞٔٔٙٚٗٙٚٛ٘ٗٛٗٞٗٓٚٚ٘ٚ  reason: not valid java name and contains not printable characters */
    private static int m4376(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1602702273;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public void c(int i2) {
        this.f5338h = i2;
    }

    public void c(String str) {
        this.f5334d = str;
    }

    @Override // com.heytap.mcssdk.n.d
    public int d() {
        return d.MESSAGE_CMD_DATA;
    }

    public void d(int i2) {
        this.f5340j = i2;
    }

    public void d(String str) {
        this.f5335e = str;
    }

    public String e() {
        return this.f5334d;
    }

    public void e(String str) {
        this.f5339i = str;
    }

    public String f() {
        return this.f5335e;
    }

    public void f(String str) {
        this.f5341k = str;
    }

    public int g() {
        return this.f5338h;
    }

    public void g(String str) {
        this.f5336f = str;
    }

    public String h() {
        return this.f5339i;
    }

    public void h(String str) {
        this.f5337g = str;
    }

    public String i() {
        return this.f5341k;
    }

    public String j() {
        return this.f5336f;
    }

    public int k() {
        return this.f5340j;
    }

    public String l() {
        return this.f5337g;
    }

    public String toString() {
        return m4375("꯳뒮䉻ﾒꯑ뒯䉲ﾲꯕ뒲䉥ﾞꯗ뒤䉭ￓ\uab90뒬䉄ﾚꯗ뒨䉥ﾋꯕ뒳䉟ﾻ\uab8d듦").intern() + this.f5336f + '\'' + m4375("\uab9c듡䉻ﾬꯔ뒪䉀ﾚꯂ뒲䉿ﾐꯞ듼䈱").intern() + this.f5337g + '\'' + m4375("\uab9c듡䉻ﾼꯟ뒬䉻ﾞꯞ뒥䈫").intern() + this.f5338h + m4375("\uab9c듡䉻ﾼꯟ뒯䉢ﾚꯞ뒵䈫\uffd8").intern() + this.f5339i + '\'' + m4375("\uab9c듡䉻ﾭꯕ뒲䉦ﾐꯞ뒲䉳ﾼꯟ뒥䉳ￂ").intern() + this.f5340j + '}';
    }
}
