package androidx.media;

import android.util.SparseIntArray;
import tencent.p521q1.VersionedParcelable;

/* loaded from: classes.dex */
public class AudioAttributesCompat implements VersionedParcelable {

    /* renamed from: b */
    public static final SparseIntArray f966b;

    /* renamed from: a */
    public AudioAttributesImpl f967a;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f966b = sparseIntArray;
        sparseIntArray.put(5, 1);
        sparseIntArray.put(6, 2);
        sparseIntArray.put(7, 2);
        sparseIntArray.put(8, 1);
        sparseIntArray.put(9, 1);
        sparseIntArray.put(10, 1);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof AudioAttributesCompat)) {
            return false;
        }
        AudioAttributesCompat audioAttributesCompat = (AudioAttributesCompat) obj;
        AudioAttributesImpl audioAttributesImpl = this.f967a;
        if (audioAttributesImpl == null) {
            return audioAttributesCompat.f967a == null;
        }
        return audioAttributesImpl.equals(audioAttributesCompat.f967a);
    }

    public int hashCode() {
        return this.f967a.hashCode();
    }

    public String toString() {
        return this.f967a.toString();
    }
}
