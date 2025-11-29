package com.kwai.filedownloader.c;

import android.os.Parcel;
import android.os.Parcelable;
import com.kwad.sdk.utils.aj;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes6.dex */
public final class b implements Parcelable {
    public static final Parcelable.Creator<b> CREATOR = new Parcelable.Creator<b>() { // from class: com.kwai.filedownloader.c.b.1
        private static b a(Parcel parcel) {
            return new b(parcel);
        }

        private static b[] a(int i) {
            return new b[i];
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ b createFromParcel(Parcel parcel) {
            return a(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ b[] newArray(int i) {
            return a(i);
        }
    };

    /* renamed from: a  reason: collision with root package name */
    private HashMap<String, List<String>> f3849a;

    public b() {
    }

    protected b(Parcel parcel) {
        this.f3849a = parcel.readHashMap(String.class.getClassLoader());
    }

    public final HashMap<String, List<String>> a() {
        return this.f3849a;
    }

    public final void a(String str) {
        HashMap<String, List<String>> hashMap = this.f3849a;
        if (hashMap == null) {
            return;
        }
        hashMap.remove(str);
    }

    public final void a(String str, String str2) {
        aj.a(str);
        aj.a(str2);
        if (this.f3849a == null) {
            this.f3849a = new HashMap<>();
        }
        List<String> list = this.f3849a.get(str);
        if (list == null) {
            list = new ArrayList<>();
            this.f3849a.put(str, list);
        }
        if (!list.contains(str2)) {
            list.add(str2);
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        return this.f3849a.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeMap(this.f3849a);
    }
}
