package com.jg.bh.b.a;

import android.os.IBinder;
import com.jg.bh.QVMProtect;
import com.pgl.sys.ces.out.ISdkLite;
import com.stub.StubApp;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;

@QVMProtect
/* loaded from: classes.dex */
public final class c implements InvocationHandler {

    /* renamed from: a  reason: collision with root package name */
    private IBinder f5392a;

    /* renamed from: b  reason: collision with root package name */
    private Class<?> f5393b;

    /* renamed from: c  reason: collision with root package name */
    private InvocationHandler f5394c;

    static {
        StubApp.interface11(11121);
    }

    /* renamed from: ًًٌٌٍٍٍَُُِّْْْٜٜٕٕٕٟٜٙٗ٘٘ٛٞٛٚٓٛٞ٘ٔٛٗ٘ٝٛ  reason: not valid java name and contains not printable characters */
    private static String m4421(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 24133));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 49634));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 4052));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًٌٌٍَُُِِّّْٕٖٟٖٕٟٕٜٖٟٓٞٛٔٔٗ٘ٝٞٞٝٞٔٚ٘ٗٓٚ  reason: not valid java name and contains not printable characters */
    private static int m4422(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1707566210;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @Override // java.lang.reflect.InvocationHandler
    public final native Object invoke(Object obj, Method method, Object[] objArr);

    public c(IBinder iBinder, Class<?> cls, InvocationHandler invocationHandler) {
        this.f5392a = iBinder;
        this.f5393b = cls;
        this.f5394c = invocationHandler;
    }
}
