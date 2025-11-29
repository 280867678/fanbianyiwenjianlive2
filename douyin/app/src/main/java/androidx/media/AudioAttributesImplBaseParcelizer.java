package androidx.media;

import androidx.annotation.RestrictTo;
import androidx.versionedparcelable.VersionedParcel;

@RestrictTo({RestrictTo.Scope.LIBRARY})
/* loaded from: classes.dex */
public final class AudioAttributesImplBaseParcelizer {
    public static c read(VersionedParcel versionedParcel) {
        c cVar = new c();
        cVar.f1480a = versionedParcel.a(cVar.f1480a, 1);
        cVar.f1481b = versionedParcel.a(cVar.f1481b, 2);
        cVar.f1482c = versionedParcel.a(cVar.f1482c, 3);
        cVar.f1483d = versionedParcel.a(cVar.f1483d, 4);
        return cVar;
    }

    public static void write(c cVar, VersionedParcel versionedParcel) {
        versionedParcel.a(false, false);
        versionedParcel.b(cVar.f1480a, 1);
        versionedParcel.b(cVar.f1481b, 2);
        versionedParcel.b(cVar.f1482c, 3);
        versionedParcel.b(cVar.f1483d, 4);
    }
}
