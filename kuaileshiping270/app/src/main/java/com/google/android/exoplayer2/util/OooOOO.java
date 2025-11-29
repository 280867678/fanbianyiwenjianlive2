package com.google.android.exoplayer2.util;

import android.graphics.Bitmap;
import android.media.MediaDescription;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import androidx.annotation.RequiresApi;

@RequiresApi(21)
/* loaded from: classes3.dex */
public class OooOOO {

    /* loaded from: classes3.dex */
    public static class OooO00o {
        public static void OooO(Object obj, CharSequence charSequence) {
            ((MediaDescription.Builder) obj).setTitle(charSequence);
        }

        public static Object OooO00o(Object obj) {
            return ((MediaDescription.Builder) obj).build();
        }

        public static Object OooO0O0() {
            return new MediaDescription.Builder();
        }

        public static void OooO0OO(Object obj, CharSequence charSequence) {
            ((MediaDescription.Builder) obj).setDescription(charSequence);
        }

        public static void OooO0Oo(Object obj, Bundle bundle) {
            ((MediaDescription.Builder) obj).setExtras(bundle);
        }

        public static void OooO0o(Object obj, Uri uri) {
            ((MediaDescription.Builder) obj).setIconUri(uri);
        }

        public static void OooO0o0(Object obj, Bitmap bitmap) {
            ((MediaDescription.Builder) obj).setIconBitmap(bitmap);
        }

        public static void OooO0oO(Object obj, String str) {
            ((MediaDescription.Builder) obj).setMediaId(str);
        }

        public static void OooO0oo(Object obj, CharSequence charSequence) {
            ((MediaDescription.Builder) obj).setSubtitle(charSequence);
        }
    }

    public static void OooO(Object obj, Parcel parcel, int i) {
        ((MediaDescription) obj).writeToParcel(parcel, i);
    }

    public static Object OooO00o(Parcel parcel) {
        return MediaDescription.CREATOR.createFromParcel(parcel);
    }

    public static CharSequence OooO0O0(Object obj) {
        return ((MediaDescription) obj).getDescription();
    }

    public static Bundle OooO0OO(Object obj) {
        return ((MediaDescription) obj).getExtras();
    }

    public static Bitmap OooO0Oo(Object obj) {
        return ((MediaDescription) obj).getIconBitmap();
    }

    public static String OooO0o(Object obj) {
        return ((MediaDescription) obj).getMediaId();
    }

    public static Uri OooO0o0(Object obj) {
        return ((MediaDescription) obj).getIconUri();
    }

    public static CharSequence OooO0oO(Object obj) {
        return ((MediaDescription) obj).getSubtitle();
    }

    public static CharSequence OooO0oo(Object obj) {
        return ((MediaDescription) obj).getTitle();
    }
}
