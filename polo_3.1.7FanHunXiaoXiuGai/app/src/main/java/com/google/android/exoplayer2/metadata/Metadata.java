package com.google.android.exoplayer2.metadata;

import android.os.Parcel;
import android.os.Parcelable;
import android.support.annotation.Nullable;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes.dex */
public final class Metadata implements Parcelable {
    public static final Parcelable.Creator<Metadata> CREATOR = new C1451a();

    /* renamed from: b */
    public final Entry[] f3421b;

    /* loaded from: classes.dex */
    public interface Entry extends Parcelable {
    }

    /* renamed from: com.google.android.exoplayer2.metadata.Metadata$a */
    /* loaded from: classes.dex */
    public static class C1451a implements Parcelable.Creator<Metadata> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public Metadata[] newArray(int i) {
            return new Metadata[0];
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public Metadata createFromParcel(Parcel parcel) {
            return new Metadata(parcel);
        }
    }

    public Metadata(Entry... entryArr) {
        this.f3421b = entryArr == null ? new Entry[0] : entryArr;
    }

    /* renamed from: a */
    public Entry m19122a(int i) {
        return this.f3421b[i];
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || Metadata.class != obj.getClass()) {
            return false;
        }
        return Arrays.equals(this.f3421b, ((Metadata) obj).f3421b);
    }

    public int hashCode() {
        return Arrays.hashCode(this.f3421b);
    }

    /* renamed from: n */
    public int m19121n() {
        return this.f3421b.length;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f3421b.length);
        for (Entry entry : this.f3421b) {
            parcel.writeParcelable(entry, 0);
        }
    }

    public Metadata(List<? extends Entry> list) {
        if (list != null) {
            this.f3421b = new Entry[list.size()];
            list.toArray(this.f3421b);
            return;
        }
        this.f3421b = new Entry[0];
    }

    public Metadata(Parcel parcel) {
        this.f3421b = new Entry[parcel.readInt()];
        int i = 0;
        while (true) {
            Entry[] entryArr = this.f3421b;
            if (i < entryArr.length) {
                entryArr[i] = (Entry) parcel.readParcelable(Entry.class.getClassLoader());
                i++;
            } else {
                return;
            }
        }
    }
}
