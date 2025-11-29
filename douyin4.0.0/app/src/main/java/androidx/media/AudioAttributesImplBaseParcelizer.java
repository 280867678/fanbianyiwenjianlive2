package androidx.media;

import androidx.annotation.RestrictTo;
import androidx.versionedparcelable.VersionedParcel;

@RestrictTo({RestrictTo.Scope.LIBRARY})
/* loaded from: classes.dex */
public final class AudioAttributesImplBaseParcelizer {
    public static AudioAttributesImplBase read(VersionedParcel versionedParcel) {
        AudioAttributesImplBase cVar = new AudioAttributesImplBase();
        cVar.f7297a = versionedParcel.m35232b(cVar.f7297a, 1);
        cVar.f7298b = versionedParcel.m35232b(cVar.f7298b, 2);
        cVar.f7299c = versionedParcel.m35232b(cVar.f7299c, 3);
        cVar.f7300d = versionedParcel.m35232b(cVar.f7300d, 4);
        return cVar;
    }

    public static void write(AudioAttributesImplBase cVar, VersionedParcel versionedParcel) {
        versionedParcel.mo35171a(false, false);
        versionedParcel.m35278a(cVar.f7297a, 1);
        versionedParcel.m35278a(cVar.f7298b, 2);
        versionedParcel.m35278a(cVar.f7299c, 3);
        versionedParcel.m35278a(cVar.f7300d, 4);
    }
}
