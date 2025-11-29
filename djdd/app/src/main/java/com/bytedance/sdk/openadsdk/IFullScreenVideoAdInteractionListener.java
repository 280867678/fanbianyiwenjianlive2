package com.bytedance.sdk.openadsdk;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.pgl.sys.ces.out.ISdkLite;

/* loaded from: classes.dex */
public interface IFullScreenVideoAdInteractionListener extends IInterface {

    /* loaded from: classes.dex */
    public static abstract class Stub extends Binder implements IFullScreenVideoAdInteractionListener {

        /* loaded from: classes.dex */
        private static class a implements IFullScreenVideoAdInteractionListener {

            /* renamed from: a  reason: collision with root package name */
            private IBinder f1521a;

            a(IBinder iBinder) {
                this.f1521a = iBinder;
            }

            /* renamed from: ًٌٍُِِِّّّْْْٕٜٟٕٟٕٕٕٟٖٓٚٛٞٝٓٔٛٞٝٛ٘ٓٞٔٓٓ  reason: not valid java name and contains not printable characters */
            private static int m749(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ 908355245;
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            /* renamed from: ًًًٌٍٍَََِِِٖٕٜٖٖٜٟٕٛٚ٘٘ٔٓٞٙٔٙٙٞٔٙٔٗٔٛٔٛ  reason: not valid java name and contains not printable characters */
            private static String m750(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 31453));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 44250));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 37733));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f1521a;
            }

            @Override // com.bytedance.sdk.openadsdk.IFullScreenVideoAdInteractionListener
            public void onAdClose() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(m750("窾겵錈\uffd1窿겣錑ﾚ窹겻錋ﾜ窸곴錖ﾛ窶곴錊ﾏ窸겴錄ﾛ窮겾錎\uffd1窔겜錐ﾓ窱겉錆ﾍ窸겿錋ﾩ窴겾錀ﾐ窜겾錬ﾑ窩겿錗ﾞ窾겮錌ﾐ窳겖錌ﾌ窩겿錋ﾚ窯").intern());
                    this.f1521a.transact(4, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.IFullScreenVideoAdInteractionListener
            public void onAdShow() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(m750("窾겵錈\uffd1窿겣錑ﾚ窹겻錋ﾜ窸곴錖ﾛ窶곴錊ﾏ窸겴錄ﾛ窮겾錎\uffd1窔겜錐ﾓ窱겉錆ﾍ窸겿錋ﾩ窴겾錀ﾐ窜겾錬ﾑ窩겿錗ﾞ窾겮錌ﾐ窳겖錌ﾌ窩겿錋ﾚ窯").intern());
                    this.f1521a.transact(2, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.IFullScreenVideoAdInteractionListener
            public void onAdVideoBarClick() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(m750("窾겵錈\uffd1窿겣錑ﾚ窹겻錋ﾜ窸곴錖ﾛ窶곴錊ﾏ窸겴錄ﾛ窮겾錎\uffd1窔겜錐ﾓ窱겉錆ﾍ窸겿錋ﾩ窴겾錀ﾐ窜겾錬ﾑ窩겿錗ﾞ窾겮錌ﾐ窳겖錌ﾌ窩겿錋ﾚ窯").intern());
                    this.f1521a.transact(3, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.IFullScreenVideoAdInteractionListener
            public void onDestroy() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(m750("窾겵錈\uffd1窿겣錑ﾚ窹겻錋ﾜ窸곴錖ﾛ窶곴錊ﾏ窸겴錄ﾛ窮겾錎\uffd1窔겜錐ﾓ窱겉錆ﾍ窸겿錋ﾩ窴겾錀ﾐ窜겾錬ﾑ窩겿錗ﾞ窾겮錌ﾐ窳겖錌ﾌ窩겿錋ﾚ窯").intern());
                    this.f1521a.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.IFullScreenVideoAdInteractionListener
            public void onSkippedVideo() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(m750("窾겵錈\uffd1窿겣錑ﾚ窹겻錋ﾜ窸곴錖ﾛ窶곴錊ﾏ窸겴錄ﾛ窮겾錎\uffd1窔겜錐ﾓ窱겉錆ﾍ窸겿錋ﾩ窴겾錀ﾐ窜겾錬ﾑ窩겿錗ﾞ窾겮錌ﾐ窳겖錌ﾌ窩겿錋ﾚ窯").intern());
                    this.f1521a.transact(6, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.IFullScreenVideoAdInteractionListener
            public void onVideoComplete() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(m750("窾겵錈\uffd1窿겣錑ﾚ窹겻錋ﾜ窸곴錖ﾛ窶곴錊ﾏ窸겴錄ﾛ窮겾錎\uffd1窔겜錐ﾓ窱겉錆ﾍ窸겿錋ﾩ窴겾錀ﾐ窜겾錬ﾑ窩겿錗ﾞ窾겮錌ﾐ窳겖錌ﾌ窩겿錋ﾚ窯").intern());
                    this.f1521a.transact(5, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }

        public Stub() {
            attachInterface(this, m747("黭뵕ꙮ\uffd1黬뵃ꙷﾚ黪뵛ꙭﾜ黫봔꙰ﾛ黥봔Ꙭﾏ黫뵔Ꙣﾛ黽뵞Ꙩ\uffd1黇뵼ꙶﾓ黢뵩Ꙡﾍ黫뵟ꙭﾩ黧뵞Ꙧﾐ黏뵞Ꙋﾑ黺뵟꙱ﾞ黭뵎Ꙫﾐ黠뵶Ꙫﾌ黺뵟ꙭﾚ黼").intern());
        }

        public static IFullScreenVideoAdInteractionListener asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(m747("黭뵕ꙮ\uffd1黬뵃ꙷﾚ黪뵛ꙭﾜ黫봔꙰ﾛ黥봔Ꙭﾏ黫뵔Ꙣﾛ黽뵞Ꙩ\uffd1黇뵼ꙶﾓ黢뵩Ꙡﾍ黫뵟ꙭﾩ黧뵞Ꙧﾐ黏뵞Ꙋﾑ黺뵟꙱ﾞ黭뵎Ꙫﾐ黠뵶Ꙫﾌ黺뵟ꙭﾚ黼").intern());
            if (queryLocalInterface == null || !(queryLocalInterface instanceof IFullScreenVideoAdInteractionListener)) {
                return new a(iBinder);
            }
            return (IFullScreenVideoAdInteractionListener) queryLocalInterface;
        }

        /* renamed from: ًًٌٌٌََُِِْْٟٟٜٜٜٖٕٕٕٗ٘ٛٙٓٗٔٓ٘ٚٛٛٙٗٞ٘٘ٝٗ  reason: not valid java name and contains not printable characters */
        private static String m747(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 40590));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 48442));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 42499));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًًًٌٌٌٍُُِِِّْْْٖٕٜٟ٘ٛٛٝٙٛٗٓٚٗ٘ٗٓٔٞٙٚٓٗ  reason: not valid java name and contains not printable characters */
        private static int m748(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1013766903;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i2, Parcel parcel, Parcel parcel2, int i3) throws RemoteException {
            String intern = m747("黭뵕ꙮ\uffd1黬뵃ꙷﾚ黪뵛ꙭﾜ黫봔꙰ﾛ黥봔Ꙭﾏ黫뵔Ꙣﾛ黽뵞Ꙩ\uffd1黇뵼ꙶﾓ黢뵩Ꙡﾍ黫뵟ꙭﾩ黧뵞Ꙧﾐ黏뵞Ꙋﾑ黺뵟꙱ﾞ黭뵎Ꙫﾐ黠뵶Ꙫﾌ黺뵟ꙭﾚ黼").intern();
            if (i2 != 1598968902) {
                switch (i2) {
                    case 1:
                        parcel.enforceInterface(intern);
                        onDestroy();
                        parcel2.writeNoException();
                        return true;
                    case 2:
                        parcel.enforceInterface(intern);
                        onAdShow();
                        parcel2.writeNoException();
                        return true;
                    case 3:
                        parcel.enforceInterface(intern);
                        onAdVideoBarClick();
                        parcel2.writeNoException();
                        return true;
                    case 4:
                        parcel.enforceInterface(intern);
                        onAdClose();
                        parcel2.writeNoException();
                        return true;
                    case 5:
                        parcel.enforceInterface(intern);
                        onVideoComplete();
                        parcel2.writeNoException();
                        return true;
                    case 6:
                        parcel.enforceInterface(intern);
                        onSkippedVideo();
                        parcel2.writeNoException();
                        return true;
                    default:
                        return super.onTransact(i2, parcel, parcel2, i3);
                }
            } else {
                parcel2.writeString(intern);
                return true;
            }
        }
    }

    /* renamed from: ًًًًٌٍِِّْْْٖٜٕٕٖٕٟٜٕٖٞٓٝٛٛٝٛ٘ٓٞٚٝٛٚٞ٘٘ٛ  reason: not valid java name and contains not printable characters */
    private static int m745(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-28989362);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًًٌٌٍٍَََََُُِِّْٟٖٖٜٜٞٔٞٓٝ٘ٗٙٔٝٚٚٞٗٚٗٚ  reason: not valid java name and contains not printable characters */
    private static String m746(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 33813));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 32525));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 33120));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    void onAdClose() throws RemoteException;

    void onAdShow() throws RemoteException;

    void onAdVideoBarClick() throws RemoteException;

    void onDestroy() throws RemoteException;

    void onSkippedVideo() throws RemoteException;

    void onVideoComplete() throws RemoteException;
}
