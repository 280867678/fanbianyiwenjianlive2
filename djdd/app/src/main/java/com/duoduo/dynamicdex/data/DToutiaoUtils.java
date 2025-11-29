package com.duoduo.dynamicdex.data;

import android.content.Context;
import com.duoduo.mobads.toutiao.ITTAdNative;
import com.duoduo.mobads.toutiao.a;
import com.pgl.sys.ces.out.ISdkLite;
import java.lang.reflect.Constructor;

/* loaded from: classes.dex */
public class DToutiaoUtils implements IAdUtils {
    private Class<?> mAdNativeClazz = null;
    private Class<?> mAdManagerClazz = null;

    /* renamed from: ًًٌٍََُُِِّّْٕٜٖٟٕٜٜٟٟ٘ٚٝٚٔٚٙٞٙٙ٘ٙٓ٘ٛٞٔٛ  reason: not valid java name and contains not printable characters */
    private static int m2879(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 343351722;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًًٍٍََُُِْٜٜٖٟٟٙٝٝٚٓ٘ٓٚ٘ٚٙ٘ٝٛٙٓٝٛٙٔٓ٘ٔٞ  reason: not valid java name and contains not printable characters */
    private static String m2880(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 14395));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 46378));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 4559));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public ITTAdNative getAdNative(Context context, Context context2) {
        Class<?> cls = this.mAdNativeClazz;
        if (cls == null) {
            return null;
        }
        try {
            Constructor<?> constructor = cls.getConstructor(Context.class, Context.class);
            if (constructor != null) {
                return (ITTAdNative) constructor.newInstance(context, context2);
            }
        } catch (Exception unused) {
        }
        return null;
    }

    public boolean init(Context context, a aVar) {
        Class<?> cls = this.mAdManagerClazz;
        if (cls == null) {
            return false;
        }
        try {
            Constructor<?> constructor = cls.getConstructor(Context.class, a.class);
            if (constructor != null) {
                constructor.newInstance(context, aVar);
                return true;
            }
        } catch (Exception unused) {
        }
        return false;
    }

    @Override // com.duoduo.dynamicdex.data.IAdUtils
    public boolean isEmpty() {
        return this.mAdNativeClazz == null || this.mAdManagerClazz == null;
    }

    @Override // com.duoduo.dynamicdex.data.IAdUtils
    public void load(String str, ClassLoader classLoader) {
        if (classLoader != null) {
            try {
                this.mAdNativeClazz = classLoader.loadClass(m2880("㡘땅ᆢ\uffd1㡟땟ᆠﾛ㡎땅ᇡﾒ㡔땈ᆮﾛ㡈딄ᆸﾍ㡚땚ᆿﾚ㡉딄ᆻﾐ㡎땞ᆦﾞ㡔딄ᆛﾫ㡺땎ᆁﾞ㡏땃ᆹﾚ㡬땘ᆮﾏ㡋땏ᆽ").intern());
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            try {
                this.mAdManagerClazz = classLoader.loadClass(m2880("㡘땅ᆢ\uffd1㡟땟ᆠﾛ㡎땅ᇡﾒ㡔땈ᆮﾛ㡈딄ᆸﾍ㡚땚ᆿﾚ㡉딄ᆻﾐ㡎땞ᆦﾞ㡔딄ᆛﾫ㡺땎ᆂﾞ㡕땋ᆨﾚ㡉땽ᆽﾞ㡋땚ᆪﾍ").intern());
            } catch (Exception e3) {
                e3.printStackTrace();
            }
        }
    }
}
