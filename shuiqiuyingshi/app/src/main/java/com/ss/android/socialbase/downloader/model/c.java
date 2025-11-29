package com.ss.android.socialbase.downloader.model;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;

/* compiled from: HttpHeader.java */
/* loaded from: classes6.dex */
public class c implements Parcelable, Comparable {
    public static final Parcelable.Creator<c> CREATOR = new Parcelable.Creator<c>() { // from class: com.ss.android.socialbase.downloader.model.c.1
        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public c createFromParcel(Parcel parcel) {
            return new c(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public c[] newArray(int i) {
            return new c[i];
        }
    };

    /* renamed from: a  reason: collision with root package name */
    private final String f4837a;

    /* renamed from: b  reason: collision with root package name */
    private final String f4838b;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public c(String str, String str2) {
        this.f4837a = str;
        this.f4838b = str2;
    }

    protected c(Parcel parcel) {
        this.f4837a = parcel.readString();
        this.f4838b = parcel.readString();
    }

    public String a() {
        return this.f4837a;
    }

    public String b() {
        return this.f4838b;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f4837a);
        parcel.writeString(this.f4838b);
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        if (obj instanceof c) {
            c cVar = (c) obj;
            if (TextUtils.equals(this.f4837a, cVar.a())) {
                return 0;
            }
            String str = this.f4837a;
            if (str == null) {
                return -1;
            }
            int compareTo = str.compareTo(cVar.a());
            if (compareTo > 0) {
                return 1;
            }
            return compareTo < 0 ? -1 : 0;
        }
        return 1;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        c cVar = (c) obj;
        return TextUtils.equals(this.f4837a, cVar.f4837a) && TextUtils.equals(this.f4838b, cVar.f4838b);
    }

    public int hashCode() {
        String str = this.f4837a;
        int i = 0;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f4838b;
        if (str2 != null) {
            i = str2.hashCode();
        }
        return hashCode + i;
    }

    public String toString() {
        return "HttpHeader{name='" + this.f4837a + "', value='" + this.f4838b + "'}";
    }
}
