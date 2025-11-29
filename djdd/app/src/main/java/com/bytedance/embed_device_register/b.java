package com.bytedance.embed_device_register;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.SystemClock;
import androidx.annotation.AnyThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.bytedance.embedapplog.IOaidObserver;
import com.pgl.sys.ces.out.ISdkLite;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    private static final String f1229a = b.class.getSimpleName() + m532("論").intern();

    @AnyThread
    public static void a(@NonNull Context context, @NonNull SharedPreferences sharedPreferences) {
        g.a(context, sharedPreferences);
    }

    @Nullable
    @WorkerThread
    public static Map<String, String> b(@NonNull Context context, @NonNull SharedPreferences sharedPreferences) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        Map<String, String> b2 = g.b(context, sharedPreferences);
        c.a(m532("誡睋\udea4ﾜ語睜\udeb7ﾻ誇").intern(), f1229a + m532("誒睜\udeb1ﾰ誔睐\udea1\uffdf誁睘\udeaeﾚ誆眙").intern() + (SystemClock.elapsedRealtime() - elapsedRealtime) + m532("諕睔\udeb6").intern());
        return b2;
    }

    /* renamed from: ًًٌٍٍَََِِّٖٟٟٖٜٟٟٕٜٖٖٔٚٙٙٛٙٙٞٞٗٝٛٚٔ٘ٝٛٔ  reason: not valid java name and contains not printable characters */
    private static int m531(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-422925290);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًًٌٌٌٌٌٍٍٍَِّّْْْْْٖٖٜٟٖٕٜٙٞٞٔ٘ٓٚٔٚٝ٘ٛٗ  reason: not valid java name and contains not printable characters */
    private static String m532(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 35573));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 30521));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 57029));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    @WorkerThread
    public static String a(SharedPreferences sharedPreferences) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        String a2 = a.a(sharedPreferences);
        c.a(m532("誡睋\udea4ﾜ語睜\udeb7ﾻ誇").intern(), f1229a + m532("誒睜\udeb1ﾼ誑睐\udea1\uffdf誁睘\udeaeﾚ誆眙").intern() + (SystemClock.elapsedRealtime() - elapsedRealtime) + m532("諕睔\udeb6").intern());
        return a2;
    }

    @Nullable
    @AnyThread
    public static String a(@Nullable JSONObject jSONObject) {
        if (jSONObject != null) {
            return jSONObject.optString(m532("誜睝").intern(), null);
        }
        return null;
    }

    @AnyThread
    public static void a(@Nullable IOaidObserver iOaidObserver) {
        g.a(iOaidObserver);
    }
}
