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
public class C3126g<T extends SafeParcelable> extends AbstractC3119a<T> {

    /* renamed from: b */
    private static final String[] f21336b = {"data"};

    /* renamed from: c */
    private final Parcelable.Creator<T> f21337c;

    @KeepForSdk
    public C3126g(DataHolder dataHolder, Parcelable.Creator<T> creator) {
        super(dataHolder);
        this.f21337c = creator;
    }

    @KeepForSdk
    /* renamed from: g */
    public static DataHolder.C3118a m21803g() {
        return DataHolder.m21850a(f21336b);
    }

    @KeepForSdk
    /* renamed from: a */
    public static <T extends SafeParcelable> void m21805a(DataHolder.C3118a aVar, T t) {
        Parcel obtain = Parcel.obtain();
        t.writeToParcel(obtain, 0);
        ContentValues contentValues = new ContentValues();
        contentValues.put("data", obtain.marshall());
        aVar.mo21786a(contentValues);
        obtain.recycle();
    }

    @KeepForSdk
    /* renamed from: b */
    public T mo21797a(int i) {
        byte[] g = this.f21329a.m21839g("data", i, this.f21329a.m21857a(i));
        Parcel obtain = Parcel.obtain();
        obtain.unmarshall(g, 0, g.length);
        obtain.setDataPosition(0);
        T createFromParcel = this.f21337c.createFromParcel(obtain);
        obtain.recycle();
        return createFromParcel;
    }
}
