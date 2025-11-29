package androidx.media;

import android.support.p025v4.media.AudioAttributesImplBase;
import androidx.versionedparcelable.VersionedParcel;

/* loaded from: classes.dex */
public final class AudioAttributesImplBaseParcelizer {
    public static AudioAttributesImplBase read(VersionedParcel aVar) {
        AudioAttributesImplBase cVar = new AudioAttributesImplBase();
        cVar.mUsage = aVar.m21675b(cVar.mUsage, 1);
        cVar.mContentType = aVar.m21675b(cVar.mContentType, 2);
        cVar.mFlags = aVar.m21675b(cVar.mFlags, 3);
        cVar.mLegacyStream = aVar.m21675b(cVar.mLegacyStream, 4);
        return cVar;
    }

    public static void write(AudioAttributesImplBase cVar, VersionedParcel aVar) {
        aVar.m21677a(false, false);
        aVar.m21685a(cVar.mUsage, 1);
        aVar.m21685a(cVar.mContentType, 2);
        aVar.m21685a(cVar.mFlags, 3);
        aVar.m21685a(cVar.mLegacyStream, 4);
    }
}
