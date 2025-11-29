package com.bytedance.embedapplog.c;

import android.content.Context;
import com.pgl.sys.ces.out.ISdkLite;
import java.util.Calendar;
import java.util.Locale;
import java.util.TimeZone;
import org.json.JSONObject;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class k extends c {

    /* renamed from: e  reason: collision with root package name */
    private final Context f1400e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public k(Context context) {
        super(true, true);
        this.f1400e = context;
    }

    /* renamed from: ًًًٍَُُُُِِِِِّْْٜٜٜٕٕٟٟٝٙٗ٘ٔٔ٘ٞٓٗٝٝٔٚٗٓ  reason: not valid java name and contains not printable characters */
    private static String m641(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 55093));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 27101));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 50633));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًًًٌٍٍَُُُِِِّْٜٜٕٖٟٕٚٗٚٙ٘ٞٛٛٝٞٚٓٚ٘ٝٞٔٔ  reason: not valid java name and contains not printable characters */
    private static int m642(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-2036697258);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.embedapplog.c.c
    public boolean a(JSONObject jSONObject) {
        i.a(jSONObject, m641("흙榼얧ﾘ흀榼얮ﾚ").intern(), this.f1400e.getResources().getConfiguration().locale.getLanguage());
        int rawOffset = TimeZone.getDefault().getRawOffset() / 3600000;
        if (rawOffset < -12) {
            rawOffset = -12;
        }
        if (rawOffset > 12) {
            rawOffset = 12;
        }
        jSONObject.put(m641("흁榴얤ﾚ흏榲얧ﾚ").intern(), rawOffset);
        i.a(jSONObject, m641("흇榸얮ﾖ흚榳").intern(), Locale.getDefault().getCountry());
        TimeZone timeZone = Calendar.getInstance().getTimeZone();
        i.a(jSONObject, m641("흁榧얖ﾑ흔榰얬").intern(), timeZone.getID());
        jSONObject.put(m641("흁榧얖ﾐ흓榻얺ﾚ흁").intern(), timeZone.getOffset(System.currentTimeMillis() / 1000));
        return true;
    }
}
