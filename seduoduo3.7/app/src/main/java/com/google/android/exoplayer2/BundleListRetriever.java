package com.google.android.exoplayer2;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.Util;
import com.google.common.collect.ImmutableList;

/* loaded from: classes.dex */
public final class BundleListRetriever extends Binder {

    /* renamed from: a */
    public static final int f13726a;

    /* renamed from: b */
    public final ImmutableList<Bundle> f13727b;

    static {
        f13726a = Util.f19577a >= 30 ? IBinder.getSuggestedMaxIpcSizeBytes() : 65536;
    }

    @Override // android.os.Binder
    public boolean onTransact(int i, Parcel parcel, @Nullable Parcel parcel2, int i2) throws RemoteException {
        if (i != 1) {
            return super.onTransact(i, parcel, parcel2, i2);
        }
        int i3 = 0;
        if (parcel2 == null) {
            return false;
        }
        int size = this.f13727b.size();
        int readInt = parcel.readInt();
        while (readInt < size && parcel2.dataSize() < f13726a) {
            parcel2.writeInt(1);
            parcel2.writeBundle(this.f13727b.get(readInt));
            readInt++;
        }
        if (readInt < size) {
            i3 = 2;
        }
        parcel2.writeInt(i3);
        return true;
    }
}
