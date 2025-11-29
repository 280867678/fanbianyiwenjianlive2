package com.bytedance.sdk.openadsdk.core.nativeexpress;

import a.b.a.g0;
import android.content.Context;
import android.view.View;
import com.bytedance.sdk.openadsdk.core.a.a;
import com.bytedance.sdk.openadsdk.core.e.e;
import com.bytedance.sdk.openadsdk.core.e.i;
import com.bytedance.sdk.openadsdk.core.e.k;
import com.bytedance.sdk.openadsdk.utils.ag;
import com.pgl.sys.ces.out.ISdkLite;

/* compiled from: ExpressClickCreativeListener.java */
/* loaded from: classes.dex */
public class b extends a {

    /* renamed from: a  reason: collision with root package name */
    private i f2349a;

    public b(@g0 Context context, @g0 k kVar, @g0 String str, int i2) {
        super(context, kVar, str, i2);
    }

    /* renamed from: ًًًٌٌٌٍٍٍَََُُُُِِْْٟٖٟٖٟٖٜٜٙٙٝٚٝٔٚٙٗٚٔٞ  reason: not valid java name and contains not printable characters */
    private static String m1483(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 12333));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 51493));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 34780));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًٌٌٌٍٍّْْٜٜٕٕٟٟٜٖٖٟٟٟٞٛٔٙٞٝٔٔٔٗٚٞٗٙٚٓٔٚ  reason: not valid java name and contains not printable characters */
    private static int m1484(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1105185111;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.sdk.openadsdk.core.a.b
    public e a(int i2, int i3, int i4, int i5, long j2, long j3, View view, View view2) {
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        long j4;
        long j5;
        this.v = 1;
        this.w = 0;
        this.x = 0;
        int[] a2 = ag.a(view);
        if (a2 == null || a2.length != 2) {
            i9 = i2;
            i8 = i3;
            i7 = i4;
            i6 = i5;
            i11 = 0;
            i10 = 0;
        } else {
            i11 = a2[0];
            i10 = a2[1];
            i9 = ((int) ag.a(this.f1916b, i2)) + i11;
            i8 = ((int) ag.a(this.f1916b, i3)) + i10;
            i7 = ((int) ag.a(this.f1916b, i4)) + i11;
            i6 = ((int) ag.a(this.f1916b, i5)) + i10;
        }
        int[] iArr = new int[2];
        int[] iArr2 = new int[2];
        i iVar = this.f2349a;
        if (iVar != null) {
            j4 = iVar.f2051e;
            j5 = iVar.f2052f;
            iArr[0] = ((int) ag.a(this.f1916b, iVar.f2053g)) + i11;
            iArr[1] = ((int) ag.a(this.f1916b, this.f2349a.f2054h)) + i10;
            iArr2[0] = (int) ag.a(this.f1916b, this.f2349a.f2055i);
            iArr2[1] = (int) ag.a(this.f1916b, this.f2349a.f2056j);
        } else {
            j4 = j2;
            j5 = j3;
        }
        return new e.a().d(i9).c(i8).b(i7).a(i6).b(j4).a(j5).b(a2).a(iArr).c(ag.b(view)).d(iArr2).e(this.v).f(this.w).g(this.x).a();
    }

    public void a(i iVar) {
        this.f2349a = iVar;
    }
}
