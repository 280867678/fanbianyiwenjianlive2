package com.jg.ids.g;

import android.database.ContentObserver;
import android.os.Handler;
import com.pgl.sys.ces.out.ISdkLite;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class b extends ContentObserver {

    /* renamed from: a  reason: collision with root package name */
    private String f5463a;

    /* renamed from: b  reason: collision with root package name */
    private int f5464b;

    /* renamed from: c  reason: collision with root package name */
    private /* synthetic */ a f5465c;

    /* renamed from: ًًًًٌٌََُُِْْْٜٟٕٖٜٕٕٜٓٙٓٝٗٛ٘ٞٔٙٞٚ٘٘ٝٞٙٝ  reason: not valid java name and contains not printable characters */
    private static String m4511(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 26856));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 12492));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 1507));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًٌٍٍَََََُُِِّْْٜٕٟٕٖٖٟٜٕٓ٘ٗٛٔٙٙٔٔٔٝٙٓٞ  reason: not valid java name and contains not printable characters */
    private static int m4512(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 716136213;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(a aVar, Handler handler, String str, int i2) {
        super(null);
        this.f5465c = aVar;
        this.f5463a = str;
        this.f5464b = i2;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z) {
        super.onChange(z);
        this.f5465c.b(this.f5464b, this.f5463a);
    }
}
