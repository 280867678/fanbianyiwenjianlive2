package com.google.android.gms.common.data;

import android.content.ContentValues;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.data.DataHolder;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

@KeepForSdk
/* renamed from: com.google.android.gms.common.data.g */
/* loaded from: classes.dex */
public class C2763g<T extends SafeParcelable> extends AbstractC2756a<T> {

    /* renamed from: b */
    private static final String[] f19310b = {"data"};

    /* renamed from: c */
    private final Parcelable.Creator<T> f19311c;

    @KeepForSdk
    public C2763g(DataHolder dataHolder, Parcelable.Creator<T> creator) {
        super(dataHolder);
        this.f19311c = creator;
    }

    @KeepForSdk
    /* renamed from: g */
    public static DataHolder.C2755a m19218g() {
        return DataHolder.m19265a(f19310b);
    }

    @KeepForSdk
    /* renamed from: a */
    public static <T extends SafeParcelable> void m19220a(DataHolder.C2755a aVar, T t) {
        Parcel obtain = Parcel.obtain();
        t.writeToParcel(obtain, 0);
        ContentValues contentValues = new ContentValues();
        contentValues.put("data", obtain.marshall());
        aVar.mo19201a(contentValues);
        obtain.recycle();
    }

    @KeepForSdk
    /* renamed from: b */
    public T mo19212a(int i) {
        byte[] g = this.f19303a.m19254g("data", i, this.f19303a.m19272a(i));
        Parcel obtain = Parcel.obtain();
        obtain.unmarshall(g, 0, g.length);
        obtain.setDataPosition(0);
        T createFromParcel = this.f19311c.createFromParcel(obtain);
        obtain.recycle();
        return createFromParcel;
    }
}
