package tencent.p680v5;

import tencent.p525q5.Metadata;

/* renamed from: tencent.v5.i */
/* loaded from: classes.dex */
public abstract class Id3Frame implements Metadata.AbstractC4477b {

    /* renamed from: a */
    public final String f22319a;

    public Id3Frame(String str) {
        this.f22319a = str;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return this.f22319a;
    }
}
