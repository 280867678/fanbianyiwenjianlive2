package com.google.android.exoplayer2.source;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.lody.virtual.helper.memory.SKWinNTUtils;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class TrackGroup implements Parcelable {
    public static final Parcelable.Creator<TrackGroup> CREATOR = new Parcelable.Creator<TrackGroup>() { // from class: com.google.android.exoplayer2.source.TrackGroup.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public TrackGroup createFromParcel(Parcel parcel) {
            return new TrackGroup(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public TrackGroup[] newArray(int i) {
            return new TrackGroup[i];
        }
    };

    /* renamed from: a */
    public final int f16877a;

    /* renamed from: b */
    public final Format[] f16878b;

    /* renamed from: c */
    public int f16879c;

    public TrackGroup(Format... formatArr) {
        Assertions.m25710b(formatArr.length > 0);
        this.f16878b = formatArr;
        this.f16877a = formatArr.length;
        m27967a();
    }

    /* renamed from: b */
    public static int m27962b(int i) {
        return i | SKWinNTUtils.MEM_DECOMMIT;
    }

    /* renamed from: a */
    public Format m27966a(int i) {
        return this.f16878b[i];
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || TrackGroup.class != obj.getClass()) {
            return false;
        }
        TrackGroup trackGroup = (TrackGroup) obj;
        return this.f16877a == trackGroup.f16877a && Arrays.equals(this.f16878b, trackGroup.f16878b);
    }

    public int hashCode() {
        if (this.f16879c == 0) {
            this.f16879c = 527 + Arrays.hashCode(this.f16878b);
        }
        return this.f16879c;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f16877a);
        for (int i2 = 0; i2 < this.f16877a; i2++) {
            parcel.writeParcelable(this.f16878b[i2], 0);
        }
    }

    /* renamed from: a */
    public int m27965a(Format format) {
        int i = 0;
        while (true) {
            Format[] formatArr = this.f16878b;
            if (i >= formatArr.length) {
                return -1;
            }
            if (format == formatArr[i]) {
                return i;
            }
            i++;
        }
    }

    /* renamed from: a */
    public final void m27967a() {
        String a = m27964a(this.f16878b[0].f13923c);
        int b = m27962b(this.f16878b[0].f13925e);
        int i = 1;
        while (true) {
            Format[] formatArr = this.f16878b;
            if (i >= formatArr.length) {
                return;
            }
            if (!a.equals(m27964a(formatArr[i].f13923c))) {
                Format[] formatArr2 = this.f16878b;
                m27963a("languages", formatArr2[0].f13923c, formatArr2[i].f13923c, i);
                return;
            } else if (b != m27962b(this.f16878b[i].f13925e)) {
                m27963a("role flags", Integer.toBinaryString(this.f16878b[0].f13925e), Integer.toBinaryString(this.f16878b[i].f13925e), i);
                return;
            } else {
                i++;
            }
        }
    }

    public TrackGroup(Parcel parcel) {
        this.f16877a = parcel.readInt();
        this.f16878b = new Format[this.f16877a];
        for (int i = 0; i < this.f16877a; i++) {
            this.f16878b[i] = (Format) parcel.readParcelable(Format.class.getClassLoader());
        }
    }

    /* renamed from: a */
    public static String m27964a(@Nullable String str) {
        return (str == null || str.equals("und")) ? "" : str;
    }

    /* renamed from: a */
    public static void m27963a(String str, @Nullable String str2, @Nullable String str3, int i) {
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 78 + String.valueOf(str2).length() + String.valueOf(str3).length());
        sb.append("Different ");
        sb.append(str);
        sb.append(" combined in one TrackGroup: '");
        sb.append(str2);
        sb.append("' (track 0) and '");
        sb.append(str3);
        sb.append("' (track ");
        sb.append(i);
        sb.append(")");
        Log.m25599a("TrackGroup", "", new IllegalStateException(sb.toString()));
    }
}
