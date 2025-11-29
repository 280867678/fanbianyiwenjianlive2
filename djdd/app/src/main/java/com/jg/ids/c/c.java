package com.jg.ids.c;

import android.os.IBinder;
import android.os.Parcel;
import com.pgl.sys.ces.out.ISdkLite;

/* loaded from: classes.dex */
final class c implements a {

    /* renamed from: a  reason: collision with root package name */
    private IBinder f5438a;

    /* renamed from: ًًٌٌٌٌٌٍٍٍٍٍَِِّْٕٕٖٕٖٕٟٖٕٕٖٔٙٙٔٓٞٗٝٛٗٞٔ  reason: not valid java name and contains not printable characters */
    private static int m4481(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-49948626);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًٍُُِّّْٟٟٟٕٟٖٜٜٜٖٕٕٞٙٚٗٙٔٓٝٙ٘ٝٔٔٝٚٔٞٓٚ  reason: not valid java name and contains not printable characters */
    private static String m4482(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 48069));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 10939));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 11454));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public c(IBinder iBinder) {
        this.f5438a = iBinder;
    }

    @Override // com.jg.ids.c.a
    public final String a() {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken(m4482("뮦⫔ⳓ\uffd1뮿⫎ⳗ\uffd1뮡⫞Ⳉﾖ뮦⫞ⳗﾛ뮶⫞Ⳍﾉ뮬⫘ⳛ\uffd1뮌⫿ⳛﾉ뮬⫘ⳛﾖ뮡⫲Ⳑﾋ뮠⫉Ⳙﾞ뮦⫞").intern());
            this.f5438a.transact(1, obtain, obtain2, 0);
            obtain2.readException();
            String readString = obtain2.readString();
            try {
                obtain2.recycle();
                obtain.recycle();
                return readString;
            } catch (Throwable th) {
                return readString;
            }
        } catch (Throwable th2) {
            try {
                obtain2.recycle();
                obtain.recycle();
            } catch (Throwable th3) {
            }
            return "";
        }
    }

    @Override // com.jg.ids.c.a
    public final String a(String str) {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken(m4482("뮦⫔ⳓ\uffd1뮿⫎ⳗ\uffd1뮡⫞Ⳉﾖ뮦⫞ⳗﾛ뮶⫞Ⳍﾉ뮬⫘ⳛ\uffd1뮌⫿ⳛﾉ뮬⫘ⳛﾖ뮡⫲Ⳑﾋ뮠⫉Ⳙﾞ뮦⫞").intern());
            obtain.writeString(str);
            this.f5438a.transact(4, obtain, obtain2, 0);
            obtain2.readException();
            String readString = obtain2.readString();
            try {
                obtain2.recycle();
                obtain.recycle();
                return readString;
            } catch (Throwable th) {
                return readString;
            }
        } catch (Throwable th2) {
            try {
                obtain2.recycle();
                obtain.recycle();
            } catch (Throwable th3) {
            }
            return "";
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f5438a;
    }

    @Override // com.jg.ids.c.a
    public final String b() {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken(m4482("뮦⫔ⳓ\uffd1뮿⫎ⳗ\uffd1뮡⫞Ⳉﾖ뮦⫞ⳗﾛ뮶⫞Ⳍﾉ뮬⫘ⳛ\uffd1뮌⫿ⳛﾉ뮬⫘ⳛﾖ뮡⫲Ⳑﾋ뮠⫉Ⳙﾞ뮦⫞").intern());
            this.f5438a.transact(2, obtain, obtain2, 0);
            obtain2.readException();
            String readString = obtain2.readString();
            try {
                obtain2.recycle();
                obtain.recycle();
                return readString;
            } catch (Throwable th) {
                return readString;
            }
        } catch (Throwable th2) {
            try {
                obtain2.recycle();
                obtain.recycle();
            } catch (Throwable th3) {
            }
            return "";
        }
    }

    @Override // com.jg.ids.c.a
    public final String b(String str) {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken(m4482("뮦⫔ⳓ\uffd1뮿⫎ⳗ\uffd1뮡⫞Ⳉﾖ뮦⫞ⳗﾛ뮶⫞Ⳍﾉ뮬⫘ⳛ\uffd1뮌⫿ⳛﾉ뮬⫘ⳛﾖ뮡⫲Ⳑﾋ뮠⫉Ⳙﾞ뮦⫞").intern());
            obtain.writeString(str);
            this.f5438a.transact(5, obtain, obtain2, 0);
            obtain2.readException();
            String readString = obtain2.readString();
            try {
                obtain2.recycle();
                obtain.recycle();
                return readString;
            } catch (Throwable th) {
                return readString;
            }
        } catch (Throwable th2) {
            try {
                obtain2.recycle();
                obtain.recycle();
            } catch (Throwable th3) {
            }
            return "";
        }
    }

    @Override // com.jg.ids.c.a
    public final boolean c() {
        boolean z = false;
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken(m4482("뮦⫔ⳓ\uffd1뮿⫎ⳗ\uffd1뮡⫞Ⳉﾖ뮦⫞ⳗﾛ뮶⫞Ⳍﾉ뮬⫘ⳛ\uffd1뮌⫿ⳛﾉ뮬⫘ⳛﾖ뮡⫲Ⳑﾋ뮠⫉Ⳙﾞ뮦⫞").intern());
            this.f5438a.transact(3, obtain, obtain2, 0);
            obtain2.readException();
            if (obtain2.readInt() != 0) {
                z = true;
            }
            obtain2.recycle();
            obtain.recycle();
        } catch (Throwable th) {
            obtain2.recycle();
            obtain.recycle();
        }
        return z;
    }
}
