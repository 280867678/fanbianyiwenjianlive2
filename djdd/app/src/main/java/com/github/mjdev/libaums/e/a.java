package com.github.mjdev.libaums.e;

import android.util.Log;
import com.pgl.sys.ces.out.ISdkLite;
import java.io.IOException;

/* compiled from: AbstractUsbFile.java */
/* loaded from: classes.dex */
public abstract class a implements e {

    /* renamed from: a  reason: collision with root package name */
    private static final String f5202a = a.class.getSimpleName();

    private e a(String str) throws IOException {
        e[] w;
        for (e eVar : w()) {
            if (eVar.getName().equals(str)) {
                return eVar;
            }
        }
        return null;
    }

    /* renamed from: ًٌٌٍٍٍَََُُِِِّّْْْٕٕٜٟٟٛ٘ٝٙٔٝٚٝٝٞٛٓٗٔٞٛ  reason: not valid java name and contains not printable characters */
    private static String m4247(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 4169));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 62796));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 1998));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ٌٌٌٌٍٍٍََُِِّّّّْْْْٜٖٖٕٕٟٜٔٞ٘ٗٛٞٙٛٓٞٝٝٗ  reason: not valid java name and contains not printable characters */
    private static int m4248(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-866350801);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @Override // com.github.mjdev.libaums.e.e
    public e d(String str) throws IOException {
        if (t()) {
            String str2 = f5202a;
            Log.d(str2, m4247("်\uf529ޯﾍဪ\uf524߮ﾙဠ\uf520ޫￅၩ").intern() + str);
            boolean v = v();
            String intern = m4247("ၦ").intern();
            if (v && str.equals(intern)) {
                return this;
            }
            if (v() && str.startsWith(intern)) {
                str = str.substring(1);
            }
            if (str.endsWith(intern)) {
                str = str.substring(0, str.length() - 1);
            }
            int indexOf = str.indexOf(intern);
            if (indexOf < 0) {
                String str3 = f5202a;
                Log.d(str3, m4247("်\uf529ޯﾍဪ\uf524߮ﾚဧ\uf538\u07bcﾆၳ\uf56c").intern() + str);
                return a(str);
            }
            String substring = str.substring(indexOf + 1);
            String substring2 = str.substring(0, indexOf);
            String str4 = f5202a;
            Log.d(str4, m4247("်\uf529ޯﾍဪ\uf524߮ﾍာ\uf52f\u07bbﾍ်\uf525\u07b8ﾚဥ\uf535߮").intern() + substring + m4247("ၩ\uf525ޠ\uffdf").intern() + substring2);
            e a2 = a(substring2);
            if (a2 == null || !a2.t()) {
                String str5 = f5202a;
                Log.d(str5, m4247("ဧ\uf523\u07ba\uffdfု\uf523\u07bbﾑိ\uf56c").intern() + str);
                return null;
            }
            String str6 = f5202a;
            Log.d(str6, m4247("ု\uf523\u07bbﾑိ\uf56cުﾖျ\uf529ޭﾋဦ\uf53e\u07b7\uffdf").intern() + substring2);
            return a2.d(substring);
        }
        throw new UnsupportedOperationException(m4247("ဝ\uf524ާﾌၩ\uf525\u07bd\uffdfဨ\uf56cިﾖဥ\uf529߯").intern());
    }

    public boolean equals(Object obj) {
        return (obj instanceof e) && s().equals(((e) obj).s());
    }

    public int hashCode() {
        return s().hashCode();
    }

    @Override // com.github.mjdev.libaums.e.e
    public String s() {
        boolean v = getParent().v();
        String intern = m4247("ၦ").intern();
        if (v) {
            return intern + getName();
        }
        return getParent().s() + intern + getName();
    }

    public String toString() {
        return getName();
    }
}
