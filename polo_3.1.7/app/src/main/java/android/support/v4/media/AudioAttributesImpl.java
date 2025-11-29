package android.support.v4.media;

import android.os.Bundle;
import android.support.annotation.NonNull;
import b.a.b;

/* loaded from: classes.dex */
public interface AudioAttributesImpl extends b {
    Object getAudioAttributes();

    int getContentType();

    int getFlags();

    int getLegacyStreamType();

    int getRawLegacyStreamType();

    int getUsage();

    int getVolumeControlStream();

    @NonNull
    Bundle toBundle();
}
