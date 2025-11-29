package com.bytedance.embedapplog.c;

import android.os.Build;
import android.text.TextUtils;
import com.bytedance.embedapplog.util.h;
import com.pgl.sys.ces.out.ISdkLite;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import org.json.JSONObject;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class q extends c {
    /* JADX INFO: Access modifiers changed from: package-private */
    public q() {
        super(true, false);
    }

    private boolean b() {
        if (TextUtils.isEmpty(Build.DISPLAY) || !Build.DISPLAY.contains(m654("꒗塞譳ﾒ꒴").intern())) {
            if (!m654("꒷塞譳ﾒ꒴").intern().equals(Build.USER)) {
                return false;
            }
        }
        return true;
    }

    private boolean c() {
        boolean isEmpty = TextUtils.isEmpty(Build.BRAND);
        String intern = m654("꒹掠譫ﾈ꒴數").intern();
        return (!isEmpty && Build.BRAND.toLowerCase().startsWith(intern)) || (!TextUtils.isEmpty(Build.MANUFACTURER) && Build.MANUFACTURER.toLowerCase().startsWith(intern));
    }

    private String d() {
        BufferedReader bufferedReader;
        Throwable th;
        String str = null;
        try {
            bufferedReader = new BufferedReader(new InputStreamReader(Runtime.getRuntime().exec(m654("꒶便譾ﾏ꒣說譺\uffdf꒣說謤ﾝ꒤數警ﾛ꓿略譯ﾍ꒢數譥ﾑ꓿便譧ﾊ꒸").intern()).getInputStream()), 1024);
        } catch (Throwable th2) {
            th = th2;
            bufferedReader = null;
        }
        try {
            str = bufferedReader.readLine();
            bufferedReader.close();
            try {
                bufferedReader.close();
            } catch (IOException unused) {
            }
            return str;
        } catch (Throwable th3) {
            th = th3;
            try {
                h.a(th);
                return str;
            } finally {
                if (bufferedReader != null) {
                    try {
                        bufferedReader.close();
                    } catch (IOException unused2) {
                    }
                }
            }
        }
    }

    /* renamed from: ًًٌٌٍٍَََّْْْْٕٕٖٖٕٜٖٕٜٔٙٙٛٝ٘ٗٓٗٚٗ٘ٗٗ٘ٗٔ  reason: not valid java name and contains not printable characters */
    private static int m653(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1332587695);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًًًًٌٍٍَُُُِّّْْٕٜٕٟٖٜٟٜٜٖٟٟٟٜٗٝٓٚٙٞٗٛ٘  reason: not valid java name and contains not printable characters */
    private static String m654(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 42193));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 63744));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 35594));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.embedapplog.c.c
    public boolean a(JSONObject jSONObject) {
        StringBuilder sb = new StringBuilder(16);
        if (a()) {
            sb.append(m654("꒜雷譟ﾶꓼ").intern());
        } else if (b()) {
            sb.append(m654("꒗樓譓ﾲ꒔來").intern());
        } else {
            String d2 = d();
            if (a(d2)) {
                sb.append(m654("꒔淚譟ﾶꓼ").intern());
            }
            if (!TextUtils.isEmpty(d2)) {
                sb.append(d2);
                sb.append(m654("ꓼ").intern());
            }
        }
        sb.append(Build.VERSION.INCREMENTAL);
        jSONObject.put(m654("꒣說譧").intern(), sb.toString());
        return true;
    }

    private boolean a() {
        try {
            return Class.forName(m654("꒼數譿ﾖ꓿說譹\uffd1꒓掠譣ﾓ꒵").intern()).getName().length() > 0;
        } catch (Exception unused) {
            return false;
        }
    }

    private boolean a(String str) {
        if (TextUtils.isEmpty(str)) {
            str = d();
        }
        if (TextUtils.isEmpty(str) || !str.toLowerCase().startsWith(m654("꒴省譥ﾋ꒸說譤ﾊ꒸").intern())) {
            return c();
        }
        return true;
    }
}
