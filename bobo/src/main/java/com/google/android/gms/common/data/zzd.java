package com.google.android.gms.common.data;

import android.content.ContentValues;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.data.DataHolder;
import com.google.android.gms.internal.zzbfq;

public class zzd<T extends zzbfq> extends AbstractDataBuffer<T> {
    private static final String[] zzfvz = {"data"};
    private final Parcelable.Creator<T> zzfwa;

    public zzd(DataHolder dataHolder, Parcelable.Creator<T> creator) {
        super(dataHolder);
        this.zzfwa = creator;
    }

    public static <T extends zzbfq> void zza(DataHolder.zza zza, T t) {
        Parcel obtain = Parcel.obtain();
        t.writeToParcel(obtain, 0);
        ContentValues contentValues = new ContentValues();
        contentValues.put("data", obtain.marshall());
        zza.zza(contentValues);
        obtain.recycle();
    }

    public static DataHolder.zza zzajy() {
        return DataHolder.zzb(zzfvz);
    }

    /* renamed from: zzby */
    public T get(int i) {
        byte[] zzg = this.zzfqt.zzg("data", i, this.zzfqt.zzbz(i));
        Parcel obtain = Parcel.obtain();
        obtain.unmarshall(zzg, 0, zzg.length);
        obtain.setDataPosition(0);
        T createFromParcel = this.zzfwa.createFromParcel(obtain);
        obtain.recycle();
        return createFromParcel;
    }
}
