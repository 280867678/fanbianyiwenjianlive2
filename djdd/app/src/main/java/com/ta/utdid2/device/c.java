package com.ta.utdid2.device;

import android.content.Context;
import android.os.Binder;
import android.provider.Settings;
import android.text.TextUtils;
import com.pgl.sys.ces.out.ISdkLite;
import com.ta.utdid2.a.a.b;
import com.ta.utdid2.a.a.d;
import com.ta.utdid2.a.a.e;
import com.ta.utdid2.a.a.f;
import com.ta.utdid2.a.a.g;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.util.Random;
import java.util.regex.Pattern;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* loaded from: classes.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    private static c f6094a;

    /* renamed from: e  reason: collision with root package name */
    private static final Object f6095e = new Object();

    /* renamed from: k  reason: collision with root package name */
    private static final String f6096k = m5211("\u09d4樖鲅ﾬঃ樰鲥ﾚগ樀鲾ﾑজ横鲶").intern() + File.separator + m5211("ঽ樯鲾ﾝছ樯").intern();

    /* renamed from: a  reason: collision with other field name */
    private com.ta.utdid2.b.a.c f39a;

    /* renamed from: a  reason: collision with other field name */
    private d f40a;

    /* renamed from: b  reason: collision with root package name */
    private com.ta.utdid2.b.a.c f6097b;

    /* renamed from: i  reason: collision with root package name */
    private String f6099i;

    /* renamed from: j  reason: collision with root package name */
    private String f6100j;
    private Context mContext;

    /* renamed from: h  reason: collision with root package name */
    private String f6098h = null;

    /* renamed from: b  reason: collision with other field name */
    private Pattern f41b = Pattern.compile(m5211("ড樝鳡ￒৃ樢鳼ﾅ\u09bb橮鲋ￂ\u09d5橨鲌ￔ").intern());

    private c(Context context) {
        this.mContext = null;
        this.f40a = null;
        this.f6099i = m5211("ং樻鲎ﾊ\u098e樧鲸ﾛথ樨鲴ﾆ").intern();
        this.f6100j = m5211("ং樻鲎ﾊ\u098e樧鲸ﾛথ樧鲾ﾒছ横鲿").intern();
        this.f39a = null;
        this.f6097b = null;
        this.mContext = context;
        this.f6097b = new com.ta.utdid2.b.a.c(context, f6096k, m5211("\u09bb樯鲧ﾖঔ橱").intern(), false, true);
        this.f39a = new com.ta.utdid2.b.a.c(context, m5211("\u09d4樇鲰ﾋছ樐鲥ﾐঈ樢鲶ﾚ").intern(), m5211("হ樬鲿ﾋট樻鲥ﾻছ樷鲰").intern(), false, true);
        this.f40a = new d();
        this.f6099i = String.format(m5211("\u09b1樜鳴ﾛ").intern(), Integer.valueOf(g.a(this.f6099i)));
        this.f6100j = String.format(m5211("া樜鳴ﾛ").intern(), Integer.valueOf(g.a(this.f6100j)));
    }

    public static c a(Context context) {
        if (context != null && f6094a == null) {
            synchronized (f6095e) {
                if (f6094a == null) {
                    f6094a = new c(context);
                    f6094a.c();
                }
            }
        }
        return f6094a;
    }

    private boolean b(String str) {
        if (str != null) {
            if (str.endsWith(m5211("ৰ").intern())) {
                str = str.substring(0, str.length() - 1);
            }
            if (24 == str.length() && !this.f41b.matcher(str).find()) {
                return true;
            }
        }
        return false;
    }

    private void c() {
        com.ta.utdid2.b.a.c cVar = this.f6097b;
        if (cVar != null) {
            if (g.m5181a(cVar.getString(m5211("য樗鲕ﾶা橱").intern()))) {
                String string = this.f6097b.getString(m5211("য樗鲕ﾶা").intern());
                if (!g.m5181a(string)) {
                    f(string);
                }
            }
            boolean z = false;
            com.ta.utdid2.b.a.c cVar2 = this.f6097b;
            String intern = m5211("া樊鲕").intern();
            if (!g.m5181a(cVar2.getString(intern))) {
                this.f6097b.remove(intern);
                z = true;
            }
            com.ta.utdid2.b.a.c cVar3 = this.f6097b;
            String intern2 = m5211("ি樊").intern();
            if (!g.m5181a(cVar3.getString(intern2))) {
                this.f6097b.remove(intern2);
                z = true;
            }
            com.ta.utdid2.b.a.c cVar4 = this.f6097b;
            String intern3 = m5211("\u09a9樊").intern();
            if (!g.m5181a(cVar4.getString(intern3))) {
                this.f6097b.remove(intern3);
                z = true;
            }
            if (z) {
                this.f6097b.commit();
            }
        }
    }

    private void f(String str) {
        com.ta.utdid2.b.a.c cVar;
        if (b(str)) {
            if (str.endsWith(m5211("ৰ").intern())) {
                str = str.substring(0, str.length() - 1);
            }
            if (str.length() == 24 && (cVar = this.f6097b) != null) {
                cVar.putString(m5211("য樗鲕ﾶা橱").intern(), str);
                this.f6097b.commit();
            }
        }
    }

    private void g(String str) {
        com.ta.utdid2.b.a.c cVar;
        if (str != null && (cVar = this.f39a) != null && !str.equals(cVar.getString(this.f6099i))) {
            this.f39a.putString(this.f6099i, str);
            this.f39a.commit();
        }
    }

    private void h(String str) {
        String intern = m5211("গ樲鲓ﾭঘ樬鲖ﾥ\u0991樒鲁ﾜ\u09bb樨鲨ﾔ").intern();
        if (f() && b(str)) {
            if (str.endsWith(m5211("ৰ").intern())) {
                str = str.substring(0, str.length() - 1);
            }
            if (24 == str.length()) {
                String str2 = null;
                try {
                    str2 = Settings.System.getString(this.mContext.getContentResolver(), intern);
                } catch (Exception unused) {
                }
                if (!b(str2)) {
                    try {
                        Settings.System.putString(this.mContext.getContentResolver(), intern, str);
                    } catch (Exception unused2) {
                    }
                }
            }
        }
    }

    private void i(String str) {
        String str2;
        String intern = m5211("ঞ樻鲒ﾭষ樻鲹ﾮ\u0991樧鲖ﾚপ樄鲿ﾏ").intern();
        try {
            str2 = Settings.System.getString(this.mContext.getContentResolver(), intern);
        } catch (Exception unused) {
            str2 = null;
        }
        if (!str.equals(str2)) {
            try {
                Settings.System.putString(this.mContext.getContentResolver(), intern, str);
            } catch (Exception unused2) {
            }
        }
    }

    private void j(String str) {
        if (f() && str != null) {
            i(str);
        }
    }

    /* renamed from: ًًٌٍٍٍٍٍُُُُِِْٜٜٕٟٜٜ٘ٞٓٔٝٔٛٞٝٙ٘ٙٙ٘ٓٗ٘ٞٗ  reason: not valid java name and contains not printable characters */
    private static String m5211(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 2554));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 27203));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 40145));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًٍٍَُِّْْْْْٕٜٕٟٕٜٞٚ٘ٙٝ٘ٝٝٚٔٛٓٞٞ٘ٞٚٛٔٙٛٔ  reason: not valid java name and contains not printable characters */
    private static int m5212(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1911753915;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public synchronized String getValue() {
        if (this.f6098h != null) {
            return this.f6098h;
        }
        return h();
    }

    public synchronized String i() {
        String str;
        String string;
        try {
            string = Settings.System.getString(this.mContext.getContentResolver(), m5211("গ樲鲓ﾭঘ樬鲖ﾥ\u0991樒鲁ﾜ\u09bb樨鲨ﾔ").intern());
        } catch (Exception unused) {
        }
        if (b(string)) {
            return string;
        }
        e eVar = new e();
        boolean z = false;
        try {
            str = Settings.System.getString(this.mContext.getContentResolver(), m5211("ঞ樻鲒ﾭষ樻鲹ﾮ\u0991樧鲖ﾚপ樄鲿ﾏ").intern());
        } catch (Exception unused2) {
            str = null;
        }
        if (!g.m5181a(str)) {
            String e2 = eVar.e(str);
            if (b(e2)) {
                h(e2);
                return e2;
            }
            String d2 = eVar.d(str);
            if (b(d2)) {
                String c2 = this.f40a.c(d2);
                if (!g.m5181a(c2)) {
                    j(c2);
                    try {
                        str = Settings.System.getString(this.mContext.getContentResolver(), m5211("ঞ樻鲒ﾭষ樻鲹ﾮ\u0991樧鲖ﾚপ樄鲿ﾏ").intern());
                    } catch (Exception unused3) {
                    }
                }
            }
            String d3 = this.f40a.d(str);
            if (b(d3)) {
                this.f6098h = d3;
                f(d3);
                g(str);
                h(this.f6098h);
                return this.f6098h;
            }
        } else {
            z = true;
        }
        String g2 = g();
        if (b(g2)) {
            String c3 = this.f40a.c(g2);
            if (z) {
                j(c3);
            }
            h(g2);
            g(c3);
            this.f6098h = g2;
            return g2;
        }
        String string2 = this.f39a.getString(this.f6099i);
        if (!g.m5181a(string2)) {
            String d4 = eVar.d(string2);
            if (!b(d4)) {
                d4 = this.f40a.d(string2);
            }
            if (b(d4)) {
                String c4 = this.f40a.c(d4);
                if (!g.m5181a(d4)) {
                    this.f6098h = d4;
                    if (z) {
                        j(c4);
                    }
                    f(this.f6098h);
                    return this.f6098h;
                }
            }
        }
        return null;
    }

    public static String b(byte[] bArr) throws Exception {
        Mac instance = Mac.getInstance(m5211("ল樮鲰ﾜ\u09a9樋鲐ￎ").intern());
        instance.init(new SecretKeySpec(f.a(new byte[]{69, 114, 116, -33, 125, -54, -31, 86, -11, 11, -78, -96, -17, -99, 64, 23, -95, -126, -82, -64, 113, 116, -16, -103, 49, -30, 9, -39, 33, -80, -68, -78, -117, 53, 30, -122, 64, -104, 74, -49, 106, 85, -38, -93}), instance.getAlgorithm()));
        return b.encodeToString(instance.doFinal(bArr), 2);
    }

    private String g() {
        com.ta.utdid2.b.a.c cVar = this.f6097b;
        if (cVar == null) {
            return null;
        }
        String string = cVar.getString(m5211("য樗鲕ﾶা橱").intern());
        if (g.m5181a(string) || this.f40a.c(string) == null) {
            return null;
        }
        return string;
    }

    private boolean f() {
        return this.mContext.checkPermission(m5211("ছ樭鲵ﾍক横鲵\uffd1ঊ樦鲣ﾒও樰鲢ﾖক樭鳿ﾨন樊鲅ﾺথ樐鲔ﾫম樊鲟ﾸ\u09a9").intern(), Binder.getCallingPid(), Binder.getCallingUid()) == 0;
    }

    public synchronized String h() {
        this.f6098h = i();
        if (!TextUtils.isEmpty(this.f6098h)) {
            return this.f6098h;
        }
        try {
            byte[] c2 = m5213c();
            if (c2 != null) {
                this.f6098h = b.encodeToString(c2, 2);
                f(this.f6098h);
                String c3 = this.f40a.c(c2);
                if (c3 != null) {
                    j(c3);
                    g(c3);
                }
                return this.f6098h;
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return null;
    }

    /* renamed from: c  reason: collision with other method in class */
    private byte[] m5213c() throws Exception {
        String str;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
        int nextInt = new Random().nextInt();
        byte[] bytes = d.getBytes(currentTimeMillis);
        byte[] bytes2 = d.getBytes(nextInt);
        byteArrayOutputStream.write(bytes, 0, 4);
        byteArrayOutputStream.write(bytes2, 0, 4);
        byteArrayOutputStream.write(3);
        byteArrayOutputStream.write(0);
        try {
            str = e.a(this.mContext);
        } catch (Exception unused) {
            str = "" + new Random().nextInt();
        }
        byteArrayOutputStream.write(d.getBytes(g.a(str)), 0, 4);
        byteArrayOutputStream.write(d.getBytes(g.a(b(byteArrayOutputStream.toByteArray()))));
        return byteArrayOutputStream.toByteArray();
    }
}
