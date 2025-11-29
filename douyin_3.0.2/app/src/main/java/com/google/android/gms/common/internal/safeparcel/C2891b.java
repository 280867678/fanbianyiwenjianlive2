package com.google.android.gms.common.internal.safeparcel;

import android.content.Intent;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.C2793aa;
import com.google.android.gms.common.util.C2953c;
import com.google.android.gms.common.util.VisibleForTesting;
import java.util.ArrayList;

@VisibleForTesting
@KeepForSdk
/* renamed from: com.google.android.gms.common.internal.safeparcel.b */
/* loaded from: classes.dex */
public final class C2891b {
    @KeepForSdk
    /* renamed from: a */
    public static <T extends SafeParcelable> byte[] m18702a(T t) {
        Parcel obtain = Parcel.obtain();
        t.writeToParcel(obtain, 0);
        byte[] marshall = obtain.marshall();
        obtain.recycle();
        return marshall;
    }

    @KeepForSdk
    /* renamed from: a */
    public static <T extends SafeParcelable> T m18697a(byte[] bArr, Parcelable.Creator<T> creator) {
        C2793aa.m19050a(creator);
        Parcel obtain = Parcel.obtain();
        obtain.unmarshall(bArr, 0, bArr.length);
        obtain.setDataPosition(0);
        T createFromParcel = creator.createFromParcel(obtain);
        obtain.recycle();
        return createFromParcel;
    }

    /* renamed from: a */
    public static <T extends SafeParcelable> void m18699a(Iterable<T> iterable, Bundle bundle, String str) {
        ArrayList arrayList = new ArrayList();
        for (T t : iterable) {
            arrayList.add(m18702a(t));
        }
        bundle.putSerializable(str, arrayList);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static <T extends SafeParcelable> ArrayList<T> m18703a(Bundle bundle, String str, Parcelable.Creator<T> creator) {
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
            arrayList2.add(m18697a((byte[]) obj, creator));
        }
        return arrayList2;
    }

    @KeepForSdk
    /* renamed from: b */
    public static <T extends SafeParcelable> String m18695b(T t) {
        return C2953c.m18471b(m18702a(t));
    }

    @KeepForSdk
    /* renamed from: a */
    public static <T extends SafeParcelable> T m18698a(String str, Parcelable.Creator<T> creator) {
        return (T) m18697a(C2953c.m18472b(str), creator);
    }

    @KeepForSdk
    /* renamed from: a */
    public static <T extends SafeParcelable> void m18701a(T t, Intent intent, String str) {
        intent.putExtra(str, m18702a(t));
    }

    @KeepForSdk
    /* renamed from: a */
    public static <T extends SafeParcelable> T m18704a(Intent intent, String str, Parcelable.Creator<T> creator) {
        byte[] byteArrayExtra = intent.getByteArrayExtra(str);
        if (byteArrayExtra == null) {
            return null;
        }
        return (T) m18697a(byteArrayExtra, creator);
    }

    @KeepForSdk
    /* renamed from: a */
    public static <T extends SafeParcelable> void m18700a(Iterable<T> iterable, Intent intent, String str) {
        ArrayList arrayList = new ArrayList();
        for (T t : iterable) {
            arrayList.add(m18702a(t));
        }
        intent.putExtra(str, arrayList);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @KeepForSdk
    /* renamed from: b */
    public static <T extends SafeParcelable> ArrayList<T> m18696b(Intent intent, String str, Parcelable.Creator<T> creator) {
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
            arrayList2.add(m18697a((byte[]) obj, creator));
        }
        return arrayList2;
    }
}
