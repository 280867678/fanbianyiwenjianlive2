package net.sqlcipher;

import android.os.Binder;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import net.sqlcipher.IContentObserver.Stub;

public abstract class BulkCursorNative extends Binder implements IBulkCursor {
    public IBinder asBinder() {
        return this;
    }

    public BulkCursorNative() {
        attachInterface(this, IBulkCursor.descriptor);
    }

    public static IBulkCursor asInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IBulkCursor iBulkCursor = (IBulkCursor) iBinder.queryLocalInterface(IBulkCursor.descriptor);
        if (iBulkCursor != null) {
            return iBulkCursor;
        }
        return new BulkCursorProxy(iBinder);
    }

    public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        int i3 = 0;
        String str = IBulkCursor.descriptor;
        switch (i) {
            case 1:
                parcel.enforceInterface(str);
                i = getWindow(parcel.readInt());
                if (i == 0) {
                    parcel2.writeInt(0);
                    return true;
                }
                parcel2.writeNoException();
                parcel2.writeInt(1);
                i.writeToParcel(parcel2, 0);
                return true;
            case 2:
                parcel.enforceInterface(str);
                i = count();
                parcel2.writeNoException();
                parcel2.writeInt(i);
                return true;
            case 3:
                parcel.enforceInterface(str);
                i = getColumnNames();
                parcel2.writeNoException();
                parcel2.writeInt(i.length);
                parcel = i.length;
                while (i3 < parcel) {
                    parcel2.writeString(i[i3]);
                    i3++;
                }
                return true;
            case 4:
                parcel.enforceInterface(str);
                i = updateRows(parcel.readHashMap(0));
                parcel2.writeNoException();
                if (i == 1) {
                    i3 = 1;
                }
                parcel2.writeInt(i3);
                return true;
            case 5:
                parcel.enforceInterface(str);
                i = deleteRow(parcel.readInt());
                parcel2.writeNoException();
                if (i == 1) {
                    i3 = 1;
                }
                parcel2.writeInt(i3);
                return true;
            case 6:
                parcel.enforceInterface(str);
                deactivate();
                parcel2.writeNoException();
                return true;
            case 7:
                parcel.enforceInterface(str);
                i = requery(Stub.asInterface(parcel.readStrongBinder()), (CursorWindow) CursorWindow.CREATOR.createFromParcel(parcel));
                parcel2.writeNoException();
                parcel2.writeInt(i);
                parcel2.writeBundle(getExtras());
                return true;
            case 8:
                parcel.enforceInterface(str);
                onMove(parcel.readInt());
                parcel2.writeNoException();
                return true;
            case 9:
                parcel.enforceInterface(str);
                i = getWantsAllOnMoveCalls();
                parcel2.writeNoException();
                if (i != 0) {
                    i3 = 1;
                }
                parcel2.writeInt(i3);
                return true;
            case 10:
                parcel.enforceInterface(str);
                i = getExtras();
                parcel2.writeNoException();
                parcel2.writeBundle(i);
                return true;
            case 11:
                parcel.enforceInterface(str);
                i = respond(parcel.readBundle(getClass().getClassLoader()));
                parcel2.writeNoException();
                parcel2.writeBundle(i);
                return true;
            case 12:
                try {
                    parcel.enforceInterface(str);
                    close();
                    parcel2.writeNoException();
                    return true;
                } catch (int i4) {
                    DatabaseUtils.writeExceptionToParcel(parcel2, i4);
                    return true;
                }
            default:
                return super.onTransact(i4, parcel, parcel2, i2);
        }
    }
}
