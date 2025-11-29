package com.yanzhenjie.permission.bridge;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.pgl.sys.ces.out.ISdkLite;

/* compiled from: Messenger.java */
/* loaded from: classes.dex */
class b extends BroadcastReceiver {

    /* renamed from: c  reason: collision with root package name */
    private static final String f6121c = "com.yanzhenjie.permission.bridge";

    /* renamed from: a  reason: collision with root package name */
    private final Context f6122a;

    /* renamed from: b  reason: collision with root package name */
    private final a f6123b;

    /* compiled from: Messenger.java */
    /* loaded from: classes.dex */
    public interface a {
        /* renamed from: ًًٌٍٍٍََّّّّْْٕٜٕٕٕٖٜٜٖٜٚٛٞ٘ٓٙٗٔٞٞٙٞٝٞٙٔ  reason: not valid java name and contains not printable characters */
        private static String m5378(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 45895));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 40136));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 7264));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًٌٌٌٍٍٍٍَُُُِّْْٖٜٜٕٟٕٚٗٛٓٝٚٞٚٝٚ٘٘ٞٓٝٝٝ  reason: not valid java name and contains not printable characters */
        private static int m5379(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1886588012);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        void a();
    }

    public b(Context context, a aVar) {
        this.f6122a = context;
        this.f6123b = aVar;
    }

    public static void a(Context context) {
        context.sendBroadcast(new Intent(m5377("ꧏꆭ睘\uffd1꧕ꆣ睛ﾅ꧄ꆧ睛ﾕ꧅ꆧ眛ﾏ꧉ꆰ睘ﾖ꧟ꆱ睜ﾐ꧂ꇬ睗ﾍ꧅ꆦ睒ﾚ").intern()));
    }

    /* renamed from: ًًٍََََُُُِِِّّّْٕٕٕٜٕٖٖٟٕ٘٘ٙٓٞٛٗٝٙ٘ٛٝٞٛ  reason: not valid java name and contains not printable characters */
    private static int m5376(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1357964742);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًٌٍٍَُِّّْٕٕٖٜٕٕٖٟٖٕٛ٘ٚٞٛٝٗٛ٘ٗٛٗٞ٘ٚٔٝٔٔ  reason: not valid java name and contains not printable characters */
    private static String m5377(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 43436));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 41410));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 30517));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public void b() {
        this.f6122a.unregisterReceiver(this);
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        this.f6123b.a();
    }

    public void a() {
        this.f6122a.registerReceiver(this, new IntentFilter(m5377("ꧏꆭ睘\uffd1꧕ꆣ睛ﾅ꧄ꆧ睛ﾕ꧅ꆧ眛ﾏ꧉ꆰ睘ﾖ꧟ꆱ睜ﾐ꧂ꇬ睗ﾍ꧅ꆦ睒ﾚ").intern()));
    }
}
