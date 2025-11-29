package com.ss.android.socialbase.appdownloader;

import android.content.Context;
import android.content.res.Resources;
import com.duoduo.util.t;
import com.pgl.sys.ces.out.ISdkLite;
import com.ss.android.socialbase.downloader.f.c;
import com.ss.android.socialbase.downloader.notification.a;
import com.stub.StubApp;

/* compiled from: AppNotificationItem.java */
/* loaded from: classes.dex */
public class f extends a {

    /* renamed from: g  reason: collision with root package name */
    private Context f5793g;

    /* renamed from: h  reason: collision with root package name */
    private Resources f5794h;

    /* renamed from: i  reason: collision with root package name */
    private String f5795i;

    /* renamed from: j  reason: collision with root package name */
    private String f5796j;

    /* renamed from: k  reason: collision with root package name */
    private String f5797k;
    private long l = 0;

    public f(Context context, int i2, String str, String str2, String str3, String str4) {
        super(i2, str);
        this.f5796j = str2;
        this.f5795i = str3;
        this.f5797k = str4;
        this.f5793g = StubApp.getOrigApplicationContext(context.getApplicationContext());
        this.f5794h = this.f5793g.getResources();
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x0303  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x060c  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x0617  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0625  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x063c  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0654  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x065f  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01db  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x0046 -> B:275:0x004d). Please submit an issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private android.app.Notification b(com.ss.android.socialbase.downloader.d.a r24, boolean r25) {
        /*
            Method dump skipped, instructions count: 1973
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.socialbase.appdownloader.f.b(com.ss.android.socialbase.downloader.d.a, boolean):android.app.Notification");
    }

    /* renamed from: ًًًٌٌٌٍٍُْْْٕٜٕٕٕٕٓٞٗ٘ٙٚٛ٘ٙٞٚٔٗٛ٘ٗٝٔٔٞٝٗ  reason: not valid java name and contains not printable characters */
    private static int m4940(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1726209641);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًًٍَُُّّْْْْٜٖٕٕٖٙٙٞٚٙٞٔٙٛٗٓٞٗ٘٘ٙ٘ٞٗٝٔٝ  reason: not valid java name and contains not printable characters */
    private static String m4941(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 53895));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 43225));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 13839));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    @Override // com.ss.android.socialbase.downloader.notification.a
    public void a(c cVar) {
        super.a(cVar);
        this.f5796j = cVar.u0();
        this.f5795i = cVar.r0();
        this.f5797k = cVar.I0();
    }

    @Override // com.ss.android.socialbase.downloader.notification.a
    protected void a(com.ss.android.socialbase.downloader.d.a aVar, boolean z) {
        if (this.f5793g != null) {
            try {
                if (!h.a()) {
                    a(b(aVar, z));
                } else if (e() != 4) {
                    a(b(aVar, z));
                } else if (System.currentTimeMillis() - this.l > 500) {
                    this.l = System.currentTimeMillis();
                    a(b(aVar, z));
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    private CharSequence a(Resources resources, long j2) {
        if (j2 >= t.T_MS_HOUR) {
            int i2 = (int) ((j2 + 1800000) / t.T_MS_HOUR);
            int b2 = k.b(this.f5793g, m4941("틦ꢩ㙿ﾛ틨ꢮ㙡ﾓ틨ꢸ㙫ﾚ틵ꢆ㙫ﾊ틵ꢸ㙻ﾖ틨ꢷ㙐ﾗ틨ꢬ㙽ﾌ").intern());
            return b2 != 0 ? resources.getString(b2, Integer.valueOf(i2)) : "";
        } else if (j2 >= t.T_MS_MINUTE) {
            int i3 = (int) ((j2 + 30000) / t.T_MS_MINUTE);
            int b3 = k.b(this.f5793g, m4941("틦ꢩ㙿ﾛ틨ꢮ㙡ﾓ틨ꢸ㙫ﾚ틵ꢆ㙫ﾊ틵ꢸ㙻ﾖ틨ꢷ㙐ﾒ틮ꢷ㙺ﾋ틢ꢪ").intern());
            return b3 != 0 ? resources.getString(b3, Integer.valueOf(i3)) : "";
        } else {
            int i4 = (int) ((j2 + 500) / 1000);
            int b4 = k.b(this.f5793g, m4941("틦ꢩ㙿ﾛ틨ꢮ㙡ﾓ틨ꢸ㙫ﾚ틵ꢆ㙫ﾊ틵ꢸ㙻ﾖ틨ꢷ㙐ﾌ틢ꢺ㙠ﾑ틣ꢪ").intern());
            return b4 != 0 ? resources.getString(b4, Integer.valueOf(i4)) : "";
        }
    }
}
