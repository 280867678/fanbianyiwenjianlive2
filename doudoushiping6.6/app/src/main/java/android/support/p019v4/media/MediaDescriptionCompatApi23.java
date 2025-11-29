package android.support.p019v4.media;

import android.media.MediaDescription;
import android.net.Uri;
import android.support.annotation.AbstractC0213ak;
import android.support.p019v4.media.MediaDescriptionCompatApi21;

@AbstractC0213ak(m72229a = 23)
/* renamed from: android.support.v4.media.MediaDescriptionCompatApi23 */
/* loaded from: classes3.dex */
class MediaDescriptionCompatApi23 extends MediaDescriptionCompatApi21 {
    MediaDescriptionCompatApi23() {
    }

    public static Uri getMediaUri(Object obj) {
        return ((MediaDescription) obj).getMediaUri();
    }

    /* renamed from: android.support.v4.media.MediaDescriptionCompatApi23$Builder */
    /* loaded from: classes3.dex */
    static class Builder extends MediaDescriptionCompatApi21.Builder {
        Builder() {
        }

        public static void setMediaUri(Object obj, Uri uri) {
            ((MediaDescription.Builder) obj).setMediaUri(uri);
        }
    }
}
