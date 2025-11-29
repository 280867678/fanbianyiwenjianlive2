package com.bytedance.embedapplog.c;

import android.content.Context;
import android.content.SharedPreferences;
import com.pgl.sys.ces.out.ISdkLite;
import java.util.UUID;
import org.json.JSONObject;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class f extends c {

    /* renamed from: e  reason: collision with root package name */
    private final Context f1380e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public f(Context context) {
        super(false, false);
        this.f1380e = context;
    }

    /* renamed from: ًًًٌٌٌٍٍَُِِِِّْْٖٖٟٖٟٖٕٕٛٔٝٗٗٓٚٝٙٚٗٞٝٙٙ  reason: not valid java name and contains not printable characters */
    private static int m631(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-593720513);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًًٌٌٌٌٌٍٍِّّّْْٕٖٟٟٟٖٕٟٗ٘ٗٛٝ٘ٗٙٛٗٞٞ٘ٔٙٛ  reason: not valid java name and contains not printable characters */
    private static String m632(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 24755));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 55464));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 49897));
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
        SharedPreferences sharedPreferences = this.f1380e.getSharedPreferences(m632("惀\ud8c6슚ﾌ惗\ud8c3슶ﾐ惃\ud8cd슇ﾊ惗\ud8c1슍").intern(), 0);
        String intern = m632("惐\ud8c4슀ﾚ惝\ud8dc슜ﾛ惚\ud8cc").intern();
        String string = sharedPreferences.getString(intern, null);
        if (!i.e(string)) {
            try {
                string = a(m632("惐\ud8c4슀ﾚ惝\ud8dc슜ﾛ惚\ud8cc싇ﾛ惒\ud8dc").intern(), UUID.randomUUID().toString());
            } catch (Exception unused) {
            }
            SharedPreferences.Editor edit = sharedPreferences.edit();
            edit.putString(intern, string);
            edit.apply();
        }
        jSONObject.put(intern, string);
        return true;
    }
}
