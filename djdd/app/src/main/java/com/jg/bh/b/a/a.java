package com.jg.bh.b.a;

import android.content.Context;
import com.jg.bh.QVMProtect;
import com.pgl.sys.ces.out.ISdkLite;
import com.stub.StubApp;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;

@QVMProtect
/* loaded from: classes.dex */
public abstract class a implements InvocationHandler {

    /* renamed from: a  reason: collision with root package name */
    private d f5390a;

    static {
        StubApp.interface11(11119);
    }

    /* renamed from: ٌٌٌٍٍََُِِّّّّْٖٕٜٜٕٜٖٖٟٕٓ٘ٙٞٔٚٞٞٔ٘ٞٗٛٛٛ  reason: not valid java name and contains not printable characters */
    private static String m4417(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 1635));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 59681));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 37195));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًٍٍَُُِِِّّّّٜٟٕٜٜٖٟٓٗ٘ٞٚٝٞٚٝ٘ٛٛٔٙٗٚٝٚ٘ٞ  reason: not valid java name and contains not printable characters */
    private static int m4418(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1939569701;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    protected abstract Object a();

    public abstract boolean a(Context context, String str, String str2, String str3);

    @Override // java.lang.reflect.InvocationHandler
    public final native Object invoke(Object obj, Method method, Object[] objArr);

    public a(d dVar) {
        this.f5390a = null;
        this.f5390a = dVar;
    }
}
