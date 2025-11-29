package com;

import android.app.Notification;
import android.os.Binder;
import android.os.IBinder;
import android.os.Parcel;
import androidx.core.app.NotificationCompatSideChannelService;

/* compiled from: ۢۢۢۖۖۢۖۖۢۖۖۖۢۢۖۖۢۖۢۢۢۢۢۖۢۖۢۖۢۢ */
/* renamed from: com.i */
/* loaded from: classes6.dex */
public abstract class AbstractBinderC7634i extends Binder implements AbstractC7548h {
    public AbstractBinderC7634i() {
        attachInterface(this, "android.support.v4.app.INotificationSideChannel");
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this;
    }

    @Override // android.os.Binder
    public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        long clearCallingIdentity;
        if (i == 1) {
            parcel.enforceInterface("android.support.v4.app.INotificationSideChannel");
            String readString = parcel.readString();
            int readInt = parcel.readInt();
            String readString2 = parcel.readString();
            Notification notification = parcel.readInt() != 0 ? (Notification) Notification.CREATOR.createFromParcel(parcel) : null;
            NotificationCompatSideChannelService.a aVar = (NotificationCompatSideChannelService.a) this;
            aVar.a.a(Binder.getCallingUid(), readString);
            clearCallingIdentity = Binder.clearCallingIdentity();
            try {
                aVar.a.a(readString, readInt, readString2, notification);
                return true;
            } finally {
            }
        } else if (i == 2) {
            parcel.enforceInterface("android.support.v4.app.INotificationSideChannel");
            String readString3 = parcel.readString();
            int readInt2 = parcel.readInt();
            String readString4 = parcel.readString();
            NotificationCompatSideChannelService.a aVar2 = (NotificationCompatSideChannelService.a) this;
            aVar2.a.a(Binder.getCallingUid(), readString3);
            clearCallingIdentity = Binder.clearCallingIdentity();
            try {
                aVar2.a.a(readString3, readInt2, readString4);
                return true;
            } finally {
            }
        } else if (i == 3) {
            parcel.enforceInterface("android.support.v4.app.INotificationSideChannel");
            String readString5 = parcel.readString();
            NotificationCompatSideChannelService.a aVar3 = (NotificationCompatSideChannelService.a) this;
            aVar3.a.a(Binder.getCallingUid(), readString5);
            clearCallingIdentity = Binder.clearCallingIdentity();
            try {
                aVar3.a.a(readString5);
                return true;
            } finally {
            }
        } else if (i != 1598968902) {
            return super.onTransact(i, parcel, parcel2, i2);
        } else {
            parcel2.writeString("android.support.v4.app.INotificationSideChannel");
            return true;
        }
    }
}
