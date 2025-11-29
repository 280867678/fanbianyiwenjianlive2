package com.ali.auth.third.core;

import android.content.Context;
import android.content.res.Resources;
import android.util.Log;
import com.ali.auth.third.core.callback.InitResultCallback;
import com.ali.auth.third.core.config.AuthOption;
import com.ali.auth.third.core.config.ConfigManager;
import com.ali.auth.third.core.config.Environment;
import com.ali.auth.third.core.context.KernelContext;
import com.ali.auth.third.core.task.a;
import com.pgl.sys.ces.out.ISdkLite;
import com.stub.StubApp;
import java.util.Collections;
import java.util.Map;

/* loaded from: classes.dex */
public class MemberSDK {

    /* renamed from: a  reason: collision with root package name */
    private static final Map<String, String> f916a = Collections.singletonMap(m2("輢퓀䎤ﾉ轙퓚䎴ﾐ轶퓌䏳").intern(), m2("轲퓛䎢ﾚ").intern());

    /* renamed from: b  reason: collision with root package name */
    private static Environment f917b;
    public static String ttid;

    private static a a(Context context, InitResultCallback initResultCallback) {
        KernelContext.context = StubApp.getOrigApplicationContext(context.getApplicationContext());
        if (f917b == null) {
            f917b = Environment.ONLINE;
        }
        a aVar = new a(initResultCallback, Integer.valueOf(f917b.ordinal()));
        KernelContext.executorService.postHandlerTask(aVar);
        return aVar;
    }

    public static <T> T getService(Class<T> cls) {
        if (cls == null) {
            return null;
        }
        return (T) KernelContext.serviceRegistry.a(cls, f916a);
    }

    public static void init(Context context, InitResultCallback initResultCallback) {
        a(context, initResultCallback);
    }

    public static void setAuthOption(AuthOption authOption) {
        KernelContext.authOption = authOption;
    }

    public static void setEnvironment(Environment environment) {
        f917b = environment;
    }

    public static void setPackageName(String str) {
        KernelContext.packageName = str;
    }

    public static void setResources(Resources resources) {
        KernelContext.resources = resources;
    }

    public static void setTtid(String str) {
        ttid = str;
    }

    public static void setUUID(String str) {
        KernelContext.UUID = str;
    }

    @Deprecated
    public static void turnOffDebug() {
    }

    public static void turnOnDebug() {
        Log.w(m2("轇퓜䎣ﾗ轕퓭䎜").intern(), m2("輬풃䏽ￕ輬풃䏽ￕ輬풃䏽ￕ輬풃䏽ￕ輬풃䏽ￕ輬풃䏽ￕ輬풃䏽ￕ輬풃䏽ￕ輬풃䏽ￕ輌퓭䎲ﾝ轳퓎䏷ﾖ轵풉䎲ﾑ轧퓋䎻ﾚ轢풅䏷ﾒ轧퓂䎲\uffdf轵퓜䎥ﾚ輦퓝䎸\uffdf轲퓜䎥ﾑ輦퓀䎣\uffdf轩퓏䎱\uffdf软퓇䏷ﾋ轮퓌䏷ﾏ轴퓆䎳ﾊ轥퓝䎾ﾐ轨풉䎲ﾑ轰퓀䎥ﾐ轨퓄䎲ﾑ轲풣䏽ￕ輬풃䏽ￕ輬풃䏽ￕ輬풃䏽ￕ輬풃䏽ￕ輬풃䏽ￕ輬풃䏽ￕ輬풃䏽ￕ輬풃䏽ￕ輬풃").intern());
        ConfigManager.DEBUG = true;
    }

    /* renamed from: ًًٌٍٍُُِِِّّْْْْْٖٜٕٕٟٖٜٕٖٔ٘ٚٚٛ٘ٞٙٛ٘ٝٔٔٗ  reason: not valid java name and contains not printable characters */
    private static String m2(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 36614));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 54441));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 17367));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًٌٍٍٍَُّّّّْْْٜٕٜٖٟٕٜٜٟٟٟٛٛ٘ٚٛٞٙٚٗ٘ٔ٘ٞٛ  reason: not valid java name and contains not printable characters */
    private static int m3(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1099169142;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }
}
