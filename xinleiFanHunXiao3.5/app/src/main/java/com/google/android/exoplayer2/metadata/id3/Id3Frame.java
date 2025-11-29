package com.google.android.exoplayer2.metadata.id3;

import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.util.Assertions;

/* loaded from: classes7.dex */
public abstract class Id3Frame implements Metadata.Entry {

    /* renamed from: id */
    public final String f1137id;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public Id3Frame(String str) {
        this.f1137id = (String) Assertions.checkNotNull(str);
    }

    public String toString() {
        return this.f1137id;
    }
}
