package com.bytedance.embedapplog.c;

import android.content.Context;
import android.util.DisplayMetrics;
import com.ali.auth.third.core.rpc.protocol.RpcException;
import com.pgl.sys.ces.out.ISdkLite;
import org.json.JSONObject;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class j extends c {

    /* renamed from: e  reason: collision with root package name */
    private final Context f1399e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public j(Context context) {
        super(true, false);
        this.f1399e = context;
    }

    /* renamed from: ًٌٌٌٍٍُُُُِِّْٕٖٖٕٕٜٛٗٓٛٚٚ٘ٚٛٙٔٞٚٗٓٔٚٞٗٓ  reason: not valid java name and contains not printable characters */
    private static String m639(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 27714));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 13640));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 6713));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًًًٍٍٍٍََََُُُُّّٖٕٜٖٕٕٖٖٛٔٔٝٔ٘ٗٛٗٔٛٚٓٞ  reason: not valid java name and contains not printable characters */
    private static int m640(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-475179179);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.embedapplog.c.c
    public boolean a(JSONObject jSONObject) {
        String str;
        DisplayMetrics displayMetrics = this.f1399e.getResources().getDisplayMetrics();
        int i2 = displayMetrics.densityDpi;
        switch (i2) {
            case 120:
                str = m639("氮㔬ᩉﾖ").intern();
                break;
            case 240:
                str = m639("氪㔬ᩉﾖ").intern();
                break;
            case 260:
            case 280:
            case 300:
            case 320:
                str = m639("氺㔠ᩝﾏ氫").intern();
                break;
            case 340:
            case 360:
            case RpcException.ErrorCode.LIMIT_ERROR /* 400 */:
            case 420:
            case 440:
            case 480:
                str = m639("氺㔰ᩑﾛ氲㔡").intern();
                break;
            case 560:
            case 640:
                str = m639("氺㔰ᩁﾗ氦㔸ᩐ").intern();
                break;
            default:
                str = m639("氯㔬ᩉﾖ").intern();
                break;
        }
        jSONObject.put(m639("氦㔭ᩗﾌ氫㔼ᩀﾠ氦㔸ᩐ").intern(), i2);
        jSONObject.put(m639("氦㔡ᩊﾏ氮㔩ᩀﾠ氦㔭ᩗﾌ氫㔼ᩀ").intern(), str);
        jSONObject.put(m639("氰㔭ᩊﾐ氮㔽ᩍﾖ氭㔦").intern(), displayMetrics.heightPixels + m639("氺").intern() + displayMetrics.widthPixels);
        return true;
    }
}
