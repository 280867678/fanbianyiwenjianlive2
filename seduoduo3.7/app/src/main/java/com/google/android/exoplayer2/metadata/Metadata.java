package com.google.android.exoplayer2.metadata;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.MediaMetadata;
import com.google.android.exoplayer2.util.Util;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes.dex */
public final class Metadata implements Parcelable {
    public static final Parcelable.Creator<Metadata> CREATOR = new Parcelable.Creator<Metadata>() { // from class: com.google.android.exoplayer2.metadata.Metadata.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public Metadata createFromParcel(Parcel parcel) {
            return new Metadata(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public Metadata[] newArray(int i) {
            return new Metadata[i];
        }
    };

    /* renamed from: a */
    public final Entry[] f16197a;

    /* loaded from: classes.dex */
    public interface Entry extends Parcelable {
        /* renamed from: a */
        void mo27481a(MediaMetadata.Builder builder);

        @Nullable
        /* renamed from: c */
        Format mo27480c();

        @Nullable
        /* renamed from: d */
        byte[] mo27479d();
    }

    public Metadata(Entry... entryArr) {
        this.f16197a = entryArr;
    }

    /* renamed from: a */
    public int m28504a() {
        return this.f16197a.length;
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
        return Arrays.equals(this.f16197a, ((Metadata) obj).f16197a);
    }

    public int hashCode() {
        return Arrays.hashCode(this.f16197a);
    }

    public String toString() {
        String valueOf = String.valueOf(Arrays.toString(this.f16197a));
        return valueOf.length() != 0 ? "entries=".concat(valueOf) : new String("entries=");
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f16197a.length);
        for (Entry entry : this.f16197a) {
            parcel.writeParcelable(entry, 0);
        }
    }

    /* renamed from: a */
    public Entry m28503a(int i) {
        return this.f16197a[i];
    }

    public Metadata(List<? extends Entry> list) {
        this.f16197a = (Entry[]) list.toArray(new Entry[0]);
    }

    /* renamed from: a */
    public Metadata m28502a(@Nullable Metadata metadata) {
        return metadata == null ? this : m28501a(metadata.f16197a);
    }

    /* renamed from: a */
    public Metadata m28501a(Entry... entryArr) {
        return entryArr.length == 0 ? this : new Metadata((Entry[]) Util.m25309a((Object[]) this.f16197a, (Object[]) entryArr));
    }

    public Metadata(Parcel parcel) {
        this.f16197a = new Entry[parcel.readInt()];
        int i = 0;
        while (true) {
            Entry[] entryArr = this.f16197a;
            if (i < entryArr.length) {
                entryArr[i] = (Entry) parcel.readParcelable(Entry.class.getClassLoader());
                i++;
            } else {
                return;
            }
        }
    }
}
