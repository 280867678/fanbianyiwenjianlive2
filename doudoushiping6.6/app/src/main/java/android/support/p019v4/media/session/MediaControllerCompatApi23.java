package android.support.p019v4.media.session;

import android.media.session.MediaController;
import android.net.Uri;
import android.os.Bundle;
import android.support.annotation.AbstractC0213ak;
import android.support.p019v4.media.session.MediaControllerCompatApi21;

@AbstractC0213ak(m72229a = 23)
/* renamed from: android.support.v4.media.session.MediaControllerCompatApi23 */
/* loaded from: classes3.dex */
class MediaControllerCompatApi23 {
    MediaControllerCompatApi23() {
    }

    /* renamed from: android.support.v4.media.session.MediaControllerCompatApi23$TransportControls */
    /* loaded from: classes3.dex */
    public static class TransportControls extends MediaControllerCompatApi21.TransportControls {
        public static void playFromUri(Object obj, Uri uri, Bundle bundle) {
            ((MediaController.TransportControls) obj).playFromUri(uri, bundle);
        }
    }
}
