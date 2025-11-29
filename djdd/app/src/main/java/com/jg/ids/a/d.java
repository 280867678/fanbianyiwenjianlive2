package com.jg.ids.a;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.pgl.sys.ces.out.ISdkLite;

/* loaded from: classes.dex */
public final class d implements b {

    /* renamed from: a  reason: collision with root package name */
    private IBinder f5432a;

    /* renamed from: ًًًٌٌٍٍٍَََْْْٜٜٖٕٕٖٟٖٜٕٚٗٚٗٛٚٔٝٙ٘ٗٛٔٝٓٗ  reason: not valid java name and contains not printable characters */
    private static int m4469(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1725770993;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًٌٍٍٍَََِِِّّٖٖٜٕٟٟٖٖٚٛٓٔٙٔٔٙٝٔٞٓٔٛٙٚٓٓ  reason: not valid java name and contains not printable characters */
    private static String m4470(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 24534));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 15499));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 31347));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public d(IBinder iBinder) {
        this.f5432a = iBinder;
    }

    @Override // com.jg.ids.a.b
    public final boolean a() {
        boolean z = false;
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken(m4470("徵㳤稞\uffd1德㳸稆ﾌ忸㳦稀ﾞ忸㳘稆ﾏ徦㳧稖ﾒ徳㳥稇ﾞ徤㳲稷ﾶ徒㲥稺ﾻ徿㳯稲ﾖ徲㳧稺ﾑ徢㳮稁ﾙ德㳨稖").intern());
            this.f5432a.transact(1, obtain, obtain2, 0);
            obtain2.readException();
            if (obtain2.readInt() != 0) {
                z = true;
            }
            try {
                obtain2.recycle();
                obtain.recycle();
            } catch (Throwable th) {
            }
        } catch (Throwable th2) {
            try {
                obtain2.recycle();
                obtain.recycle();
            } catch (Throwable th3) {
            }
        }
        return z;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f5432a;
    }

    @Override // com.jg.ids.a.b
    public final String b() {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken(m4470("徵㳤稞\uffd1德㳸稆ﾌ忸㳦稀ﾞ忸㳘稆ﾏ徦㳧稖ﾒ徳㳥稇ﾞ徤㳲稷ﾶ徒㲥稺ﾻ徿㳯稲ﾖ徲㳧稺ﾑ徢㳮稁ﾙ德㳨稖").intern());
            this.f5432a.transact(2, obtain, obtain2, 0);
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

    @Override // com.jg.ids.a.b
    public final String c() {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken(m4470("徵㳤稞\uffd1德㳸稆ﾌ忸㳦稀ﾞ忸㳘稆ﾏ徦㳧稖ﾒ徳㳥稇ﾞ徤㳲稷ﾶ徒㲥稺ﾻ徿㳯稲ﾖ徲㳧稺ﾑ徢㳮稁ﾙ德㳨稖").intern());
            this.f5432a.transact(3, obtain, obtain2, 0);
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

    @Override // com.jg.ids.a.b
    public final String d() {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken(m4470("徵㳤稞\uffd1德㳸稆ﾌ忸㳦稀ﾞ忸㳘稆ﾏ徦㳧稖ﾒ徳㳥稇ﾞ徤㳲稷ﾶ徒㲥稺ﾻ徿㳯稲ﾖ徲㳧稺ﾑ徢㳮稁ﾙ德㳨稖").intern());
            this.f5432a.transact(4, obtain, obtain2, 0);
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

    /* JADX WARN: Finally extract failed */
    @Override // com.jg.ids.a.b
    public final String e() {
        Parcel obtain = Parcel.obtain();
        Parcel obtain2 = Parcel.obtain();
        try {
            obtain.writeInterfaceToken(m4470("徵㳤稞\uffd1德㳸稆ﾌ忸㳦稀ﾞ忸㳘稆ﾏ徦㳧稖ﾒ徳㳥稇ﾞ徤㳲稷ﾶ徒㲥稺ﾻ徿㳯稲ﾖ徲㳧稺ﾑ徢㳮稁ﾙ德㳨稖").intern());
            this.f5432a.transact(5, obtain, obtain2, 0);
            obtain2.readException();
            String readString = obtain2.readString();
            obtain2.recycle();
            obtain.recycle();
            return readString;
        } catch (RemoteException e2) {
            obtain2.recycle();
            obtain.recycle();
            return "";
        } catch (Throwable th) {
            obtain2.recycle();
            obtain.recycle();
            throw th;
        }
    }
}
