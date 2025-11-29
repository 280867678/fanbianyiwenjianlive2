package com.google.android.exoplayer2.metadata.id3;

import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.util.Assertions;

public abstract class Id3Frame implements Metadata.Entry {

    /* renamed from: id */
    public final String f1379id;

    public int describeContents() {
        return 0;
    }

    public Id3Frame(String str) {
        Assertions.checkNotNull(str);
        this.f1379id = str;
    }

    public String toString() {
        return this.f1379id;
    }
}
