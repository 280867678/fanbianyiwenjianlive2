package com.jg.ids.f;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.pgl.sys.ces.out.ISdkLite;

/* loaded from: classes.dex */
public abstract class b extends Binder implements a {
    /* renamed from: ٌٌٌٌٌٍََُُِْْْْٜٖٟٕٕٖٕٕٕٟٞٔٙٚٛٝٝٛٚٞٗٞ٘ٚٓ  reason: not valid java name and contains not printable characters */
    private static String m4503(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 15540));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 11744));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 51442));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًٌٌٍََُُُِّْْٜٜٜٟٜٕٟٕٛٛٝٛٝٓٙ٘ٚٛٔٚٗٓٛٛٚٚ  reason: not valid java name and contains not printable characters */
    private static int m4504(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-809676559);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public static a a(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        try {
            IInterface queryLocalInterface = iBinder.queryLocalInterface(m4503("㳗ⶏ좟\uffd1㳇ⶁ좟ﾌ㳁ⶎ좕\uffd1㳕ⶎ좖ﾍ㳛ⶉ좖\uffd1㳐ⶅ좄ﾖ㳗ⶅ좛ﾛ㳇ⶅ좀ﾉ㳝ⶃ좗\uffd1㳽ⶤ좗ﾉ㳝ⶃ좗ﾶ㳐ⶳ좗ﾍ㳂ⶉ좑ﾚ").intern());
            return (queryLocalInterface == null || !(queryLocalInterface instanceof a)) ? new c(iBinder) : (a) queryLocalInterface;
        } catch (Throwable th) {
            return null;
        }
    }

    @Override // android.os.Binder
    public boolean onTransact(int i2, Parcel parcel, Parcel parcel2, int i3) {
        boolean z = true;
        try {
            switch (i2) {
                case 1:
                    parcel.enforceInterface(m4503("㳗ⶏ좟\uffd1㳇ⶁ좟ﾌ㳁ⶎ좕\uffd1㳕ⶎ좖ﾍ㳛ⶉ좖\uffd1㳐ⶅ좄ﾖ㳗ⶅ좛ﾛ㳇ⶅ좀ﾉ㳝ⶃ좗\uffd1㳽ⶤ좗ﾉ㳝ⶃ좗ﾶ㳐ⶳ좗ﾍ㳂ⶉ좑ﾚ").intern());
                    String a2 = a();
                    parcel2.writeNoException();
                    parcel2.writeString(a2);
                    break;
                case 2:
                    parcel.enforceInterface(m4503("㳗ⶏ좟\uffd1㳇ⶁ좟ﾌ㳁ⶎ좕\uffd1㳕ⶎ좖ﾍ㳛ⶉ좖\uffd1㳐ⶅ좄ﾖ㳗ⶅ좛ﾛ㳇ⶅ좀ﾉ㳝ⶃ좗\uffd1㳽ⶤ좗ﾉ㳝ⶃ좗ﾶ㳐ⶳ좗ﾍ㳂ⶉ좑ﾚ").intern());
                    String a3 = a(parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeString(a3);
                    break;
                case 3:
                    parcel.enforceInterface(m4503("㳗ⶏ좟\uffd1㳇ⶁ좟ﾌ㳁ⶎ좕\uffd1㳕ⶎ좖ﾍ㳛ⶉ좖\uffd1㳐ⶅ좄ﾖ㳗ⶅ좛ﾛ㳇ⶅ좀ﾉ㳝ⶃ좗\uffd1㳽ⶤ좗ﾉ㳝ⶃ좗ﾶ㳐ⶳ좗ﾍ㳂ⶉ좑ﾚ").intern());
                    String b2 = b(parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeString(b2);
                    break;
                case 1598968902:
                    parcel2.writeString(m4503("㳗ⶏ좟\uffd1㳇ⶁ좟ﾌ㳁ⶎ좕\uffd1㳕ⶎ좖ﾍ㳛ⶉ좖\uffd1㳐ⶅ좄ﾖ㳗ⶅ좛ﾛ㳇ⶅ좀ﾉ㳝ⶃ좗\uffd1㳽ⶤ좗ﾉ㳝ⶃ좗ﾶ㳐ⶳ좗ﾍ㳂ⶉ좑ﾚ").intern());
                    break;
                default:
                    z = super.onTransact(i2, parcel, parcel2, i3);
                    break;
            }
        } catch (Throwable th) {
        }
        return z;
    }
}
