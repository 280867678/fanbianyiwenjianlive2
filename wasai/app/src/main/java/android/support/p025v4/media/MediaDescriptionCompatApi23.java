package android.support.p025v4.media;

import android.media.MediaDescription;
import android.net.Uri;

/* renamed from: android.support.v4.media.h */
/* loaded from: classes.dex */
class MediaDescriptionCompatApi23 {
    /* renamed from: a */
    public static Uri m23979a(Object obj) {
        return ((MediaDescription) obj).getMediaUri();
    }

    /* compiled from: MediaDescriptionCompatApi23.java */
    /* renamed from: android.support.v4.media.h$a */
    /* loaded from: classes.dex */
    static class C0427a {
        /* renamed from: a */
        public static void m23978a(Object obj, Uri uri) {
            ((MediaDescription.Builder) obj).setMediaUri(uri);
        }
    }
}
