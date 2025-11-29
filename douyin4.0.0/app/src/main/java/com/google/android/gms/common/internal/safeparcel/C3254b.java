package com.google.android.gms.common.internal.safeparcel;

import android.content.Intent;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.C3156aa;
import com.google.android.gms.common.util.C3316c;
import com.google.android.gms.common.util.VisibleForTesting;
import java.util.ArrayList;

@VisibleForTesting
@KeepForSdk
/* renamed from: com.google.android.gms.common.internal.safeparcel.b */
/* loaded from: classes.dex */
public final class C3254b {
    @KeepForSdk
    /* renamed from: a */
    public static <T extends SafeParcelable> byte[] m21287a(T t) {
        Parcel obtain = Parcel.obtain();
        t.writeToParcel(obtain, 0);
        byte[] marshall = obtain.marshall();
        obtain.recycle();
        return marshall;
    }

    @KeepForSdk
    /* renamed from: a */
    public static <T extends SafeParcelable> T m21282a(byte[] bArr, Parcelable.Creator<T> creator) {
        C3156aa.m21635a(creator);
        Parcel obtain = Parcel.obtain();
        obtain.unmarshall(bArr, 0, bArr.length);
        obtain.setDataPosition(0);
        T createFromParcel = creator.createFromParcel(obtain);
        obtain.recycle();
        return createFromParcel;
    }

    /* renamed from: a */
    public static <T extends SafeParcelable> void m21284a(Iterable<T> iterable, Bundle bundle, String str) {
        ArrayList arrayList = new ArrayList();
        for (T t : iterable) {
            arrayList.add(m21287a(t));
        }
        bundle.putSerializable(str, arrayList);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static <T extends SafeParcelable> ArrayList<T> m21288a(Bundle bundle, String str, Parcelable.Creator<T> creator) {
        ArrayList arrayList = (ArrayList) bundle.getSerializable(str);
        if (arrayList == null) {
            return null;
        }
        ArrayList<T> arrayList2 = (ArrayList<T>) new ArrayList(arrayList.size());
        ArrayList arrayList3 = arrayList;
        int size = arrayList3.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList3.get(i);
            i++;
            arrayList2.add(m21282a((byte[]) obj, creator));
        }
        return arrayList2;
    }

    @KeepForSdk
    /* renamed from: b */
    public static <T extends SafeParcelable> String m21280b(T t) {
        return C3316c.m21056b(m21287a(t));
    }

    @KeepForSdk
    /* renamed from: a */
    public static <T extends SafeParcelable> T m21283a(String str, Parcelable.Creator<T> creator) {
        return (T) m21282a(C3316c.m21057b(str), creator);
    }

    @KeepForSdk
    /* renamed from: a */
    public static <T extends SafeParcelable> void m21286a(T t, Intent intent, String str) {
        intent.putExtra(str, m21287a(t));
    }

    @KeepForSdk
    /* renamed from: a */
    public static <T extends SafeParcelable> T m21289a(Intent intent, String str, Parcelable.Creator<T> creator) {
        byte[] byteArrayExtra = intent.getByteArrayExtra(str);
        if (byteArrayExtra == null) {
            return null;
        }
        return (T) m21282a(byteArrayExtra, creator);
    }

    @KeepForSdk
    /* renamed from: a */
    public static <T extends SafeParcelable> void m21285a(Iterable<T> iterable, Intent intent, String str) {
        ArrayList arrayList = new ArrayList();
        for (T t : iterable) {
            arrayList.add(m21287a(t));
        }
        intent.putExtra(str, arrayList);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @KeepForSdk
    /* renamed from: b */
    public static <T extends SafeParcelable> ArrayList<T> m21281b(Intent intent, String str, Parcelable.Creator<T> creator) {
        ArrayList arrayList = (ArrayList) intent.getSerializableExtra(str);
        if (arrayList == null) {
            return null;
        }
        ArrayList<T> arrayList2 = (ArrayList<T>) new ArrayList(arrayList.size());
        ArrayList arrayList3 = arrayList;
        int size = arrayList3.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList3.get(i);
            i++;
            arrayList2.add(m21282a((byte[]) obj, creator));
        }
        return arrayList2;
    }
}
