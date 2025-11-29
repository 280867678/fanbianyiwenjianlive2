package com.ali.auth.third.core.registry.a;

import com.ali.auth.third.core.message.Message;
import com.ali.auth.third.core.registry.ServiceRegistration;
import com.ali.auth.third.core.registry.a;
import com.ali.auth.third.core.trace.SDKLogger;
import com.pgl.sys.ces.out.ISdkLite;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.Map;

/* loaded from: classes.dex */
public class b implements a {

    /* renamed from: a  reason: collision with root package name */
    private a f972a;

    public b(a aVar) {
        this.f972a = aVar;
    }

    /* renamed from: ٌٍٍَََُُُِِّّْْْْٜٟٟٟٟٕٕٖٜٙٙٗٓٗ٘ٔٓ٘ٗٝٓٝٝ  reason: not valid java name and contains not printable characters */
    private static int m118(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1319064653;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ٌٌٍٍٍَُُِّّْْْْٜٟٕٜٜٜٟٜٜٜٟٓ٘ٛٓٚ٘ٝٛٛٗٔٝٝٙ  reason: not valid java name and contains not printable characters */
    private static String m119(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 12539));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 21822));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 38050));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    @Override // com.ali.auth.third.core.registry.a
    public ServiceRegistration a(Class<?>[] clsArr, Object obj, Map<String, String> map) {
        return this.f972a.a(clsArr, obj, map);
    }

    @Override // com.ali.auth.third.core.registry.a
    public Object a(ServiceRegistration serviceRegistration) {
        return this.f972a.a(serviceRegistration);
    }

    @Override // com.ali.auth.third.core.registry.a
    public <T> T a(final Class<T> cls, final Map<String, String> map) {
        T t = (T) this.f972a.a(cls, map);
        if (t != null || map == null) {
            return t;
        }
        map.get(m119("ミ啗铑ﾉイ啍铁ﾐる啛钆").intern());
        return cls.isInterface() ? cls.cast(Proxy.newProxyInstance(b.class.getClassLoader(), new Class[]{cls}, new InvocationHandler() { // from class: com.ali.auth.third.core.registry.a.b.1
            /* renamed from: ٌٌٍٍٍَََُِّّْْٕٖٟٖٜٖٖٚٓٝٝٔٚٗ٘ٝٗٔٞٔٞٚٔٔٚٓ  reason: not valid java name and contains not printable characters */
            private static int m120(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ 1776561951;
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            /* renamed from: ًًًًٌََُِّْْْْٖٜٕٜٟ٘ٗٔٞٓٞٔٝٗٓٙ٘ٛٓٓٝٗٞٗ٘ٗ  reason: not valid java name and contains not printable characters */
            private static String m121(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 64663));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 19711));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 27318));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            @Override // java.lang.reflect.InvocationHandler
            public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
                Object a2 = b.this.f972a.a(cls, map);
                if (a2 != null) {
                    return method.invoke(a2, objArr);
                }
                Object[] objArr2 = new Object[2];
                objArr2[0] = cls.getName();
                Map map2 = map;
                objArr2[1] = map2 != null ? map2.toString() : "";
                SDKLogger.e(m121("ﳼ䲚櫄ﾑﳲ䲓").intern(), Message.create(17, objArr2).toString());
                return null;
            }
        })) : t;
    }

    @Override // com.ali.auth.third.core.registry.a
    public <T> T[] b(Class<T> cls, Map<String, String> map) {
        return (T[]) this.f972a.b(cls, map);
    }
}
