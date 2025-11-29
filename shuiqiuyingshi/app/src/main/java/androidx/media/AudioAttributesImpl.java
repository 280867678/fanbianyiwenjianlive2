package androidx.media;

import androidx.versionedparcelable.VersionedParcelable;

/* loaded from: classes7.dex */
public interface AudioAttributesImpl extends VersionedParcelable {

    /* loaded from: classes7.dex */
    public interface Builder {
        AudioAttributesImpl build();

        /* renamed from: setContentType */
        Builder mo152setContentType(int i);

        /* renamed from: setFlags */
        Builder mo153setFlags(int i);

        /* renamed from: setLegacyStreamType */
        Builder mo154setLegacyStreamType(int i);

        /* renamed from: setUsage */
        Builder mo155setUsage(int i);
    }

    Object getAudioAttributes();

    int getContentType();

    int getFlags();

    int getLegacyStreamType();

    int getRawLegacyStreamType();

    int getUsage();

    int getVolumeControlStream();
}
