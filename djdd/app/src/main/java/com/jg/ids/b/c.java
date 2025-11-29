package com.jg.ids.b;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.pgl.sys.ces.out.ISdkLite;

/* loaded from: classes.dex */
public class c implements IInterface {

    /* renamed from: a  reason: collision with root package name */
    private IBinder f5435a;

    /* renamed from: ًٍٍََََُِِِِّْْٟٜٟ٘٘ٙٚٛٝٚٗٞٛٓٔٙٔٛٓٔٝٚٞٚٛ  reason: not valid java name and contains not printable characters */
    private static String m4475(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 56375));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 25799));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 59151));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًٌٍَََُُِِِّّْٕٜٟٜٖٕٜٜٙٙ٘ٝٔٞ٘ٝٔٓٓٙٞٙٓٚٚ  reason: not valid java name and contains not printable characters */
    private static int m4476(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1669588150;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public c(IBinder iBinder) {
        this.f5435a = iBinder;
    }

    public String a() {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken(m4475("\udc54撨\ue762\uffd1\udc42撨\ue76bﾖ\udc44擩\ue760ﾏ\udc52撩\ue76bﾚ\udc41撮\ue76cﾚ\udc19撦\ue766ﾛ\udc5b擩\ue740ﾏ\udc52撩\ue74bﾚ\udc41撮\ue76cﾚ\udc7e撣\ue76aﾑ\udc43撮\ue769ﾖ\udc52撵\ue75cﾚ\udc45撱\ue766ﾜ\udc52").intern());
            this.f5435a.transact(1, obtain, obtain2, 0);
            obtain2.readException();
            String readString = obtain2.readString();
            try {
                return readString;
            } catch (Throwable th) {
                return readString;
            }
        } catch (Throwable th2) {
            try {
                th2.printStackTrace();
                try {
                    obtain2.recycle();
                    obtain.recycle();
                } catch (Throwable th3) {
                }
                return "";
            } finally {
                try {
                    obtain2.recycle();
                    obtain.recycle();
                } catch (Throwable th4) {
                }
            }
        }
    }

    public boolean b() {
        boolean z = false;
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken(m4475("\udc54撨\ue762\uffd1\udc42撨\ue76bﾖ\udc44擩\ue760ﾏ\udc52撩\ue76bﾚ\udc41撮\ue76cﾚ\udc19撦\ue766ﾛ\udc5b擩\ue740ﾏ\udc52撩\ue74bﾚ\udc41撮\ue76cﾚ\udc7e撣\ue76aﾑ\udc43撮\ue769ﾖ\udc52撵\ue75cﾚ\udc45撱\ue766ﾜ\udc52").intern());
            this.f5435a.transact(2, obtain, obtain2, 0);
            obtain2.readException();
            if (obtain2.readInt() != 0) {
                z = true;
            }
        } catch (Throwable th) {
            try {
                th.printStackTrace();
                try {
                    obtain2.recycle();
                    obtain.recycle();
                } catch (Throwable th2) {
                }
            } finally {
                try {
                    obtain2.recycle();
                    obtain.recycle();
                } catch (Throwable th3) {
                }
            }
        }
        return z;
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this.f5435a;
    }
}
