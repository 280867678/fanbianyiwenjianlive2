package android.support.p000v4.media;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.OooOOO;
import com.google.android.exoplayer2.util.OooOOOO;

/* renamed from: android.support.v4.media.MediaDescriptionCompat */
/* loaded from: classes7.dex */
public final class MediaDescriptionCompat implements Parcelable {
    public static final Parcelable.Creator<MediaDescriptionCompat> CREATOR = new OooO00o();
    public final Uri OooO;
    public final String OooO0Oo;
    public final CharSequence OooO0o;
    public final CharSequence OooO0o0;
    public final CharSequence OooO0oO;
    public final Bitmap OooO0oo;
    public final Bundle OooOO0;
    public final Uri OooOO0O;
    public Object OooOO0o;

    /* renamed from: android.support.v4.media.MediaDescriptionCompat$OooO00o */
    /* loaded from: classes7.dex */
    public static class OooO00o implements Parcelable.Creator<MediaDescriptionCompat> {
        /* renamed from: OooO00o */
        public MediaDescriptionCompat createFromParcel(Parcel parcel) {
            if (Build.VERSION.SDK_INT < 21) {
                return new MediaDescriptionCompat(parcel);
            }
            return MediaDescriptionCompat.OooO00o(OooOOO.OooO00o(parcel));
        }

        /* renamed from: OooO0O0 */
        public MediaDescriptionCompat[] newArray(int i) {
            return new MediaDescriptionCompat[i];
        }
    }

    /* renamed from: android.support.v4.media.MediaDescriptionCompat$OooO0O0 */
    /* loaded from: classes7.dex */
    public static final class OooO0O0 {
        public String OooO00o;
        public CharSequence OooO0O0;
        public CharSequence OooO0OO;
        public CharSequence OooO0Oo;
        public Uri OooO0o;
        public Bitmap OooO0o0;
        public Bundle OooO0oO;
        public Uri OooO0oo;

        public OooO0O0 OooO(@Nullable CharSequence charSequence) {
            this.OooO0O0 = charSequence;
            return this;
        }

        public MediaDescriptionCompat OooO00o() {
            return new MediaDescriptionCompat(this.OooO00o, this.OooO0O0, this.OooO0OO, this.OooO0Oo, this.OooO0o0, this.OooO0o, this.OooO0oO, this.OooO0oo);
        }

        public OooO0O0 OooO0O0(@Nullable CharSequence charSequence) {
            this.OooO0Oo = charSequence;
            return this;
        }

        public OooO0O0 OooO0OO(@Nullable Bundle bundle) {
            this.OooO0oO = bundle;
            return this;
        }

        public OooO0O0 OooO0Oo(@Nullable Bitmap bitmap) {
            this.OooO0o0 = bitmap;
            return this;
        }

        public OooO0O0 OooO0o(@Nullable String str) {
            this.OooO00o = str;
            return this;
        }

        public OooO0O0 OooO0o0(@Nullable Uri uri) {
            this.OooO0o = uri;
            return this;
        }

        public OooO0O0 OooO0oO(@Nullable Uri uri) {
            this.OooO0oo = uri;
            return this;
        }

        public OooO0O0 OooO0oo(@Nullable CharSequence charSequence) {
            this.OooO0OO = charSequence;
            return this;
        }
    }

    public MediaDescriptionCompat(String str, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, Bitmap bitmap, Uri uri, Bundle bundle, Uri uri2) {
        this.OooO0Oo = str;
        this.OooO0o0 = charSequence;
        this.OooO0o = charSequence2;
        this.OooO0oO = charSequence3;
        this.OooO0oo = bitmap;
        this.OooO = uri;
        this.OooOO0 = bundle;
        this.OooOO0O = uri2;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x006d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static android.support.p000v4.media.MediaDescriptionCompat OooO00o(java.lang.Object r8) {
        /*
            r0 = 0
            if (r8 == 0) goto L80
            int r1 = android.os.Build.VERSION.SDK_INT
            r2 = 21
            if (r1 < r2) goto L80
            android.support.v4.media.MediaDescriptionCompat$OooO0O0 r1 = new android.support.v4.media.MediaDescriptionCompat$OooO0O0
            r1.<init>()
            java.lang.String r2 = com.google.android.exoplayer2.util.OooOOO.OooO0o(r8)
            r1.OooO0o(r2)
            java.lang.CharSequence r2 = com.google.android.exoplayer2.util.OooOOO.OooO0oo(r8)
            r1.OooO(r2)
            java.lang.CharSequence r2 = com.google.android.exoplayer2.util.OooOOO.OooO0oO(r8)
            r1.OooO0oo(r2)
            java.lang.CharSequence r2 = com.google.android.exoplayer2.util.OooOOO.OooO0O0(r8)
            r1.OooO0O0(r2)
            android.graphics.Bitmap r2 = com.google.android.exoplayer2.util.OooOOO.OooO0Oo(r8)
            r1.OooO0Oo(r2)
            android.net.Uri r2 = com.google.android.exoplayer2.util.OooOOO.OooO0o0(r8)
            r1.OooO0o0(r2)
            android.os.Bundle r2 = com.google.android.exoplayer2.util.OooOOO.OooO0OO(r8)
            java.lang.String r3 = "android.support.v4.media.description.MEDIA_URI"
            if (r2 == 0) goto L4a
            android.support.p000v4.media.session.MediaSessionCompat.OooO00o(r2)
            android.os.Parcelable r4 = r2.getParcelable(r3)
            android.net.Uri r4 = (android.net.Uri) r4
            goto L4b
        L4a:
            r4 = r0
        L4b:
            if (r4 == 0) goto L63
            java.lang.String r5 = "android.support.v4.media.description.NULL_BUNDLE_FLAG"
            boolean r6 = r2.containsKey(r5)
            if (r6 == 0) goto L5d
            int r6 = r2.size()
            r7 = 2
            if (r6 != r7) goto L5d
            goto L64
        L5d:
            r2.remove(r3)
            r2.remove(r5)
        L63:
            r0 = r2
        L64:
            r1.OooO0OO(r0)
            if (r4 == 0) goto L6d
            r1.OooO0oO(r4)
            goto L7a
        L6d:
            int r0 = android.os.Build.VERSION.SDK_INT
            r2 = 23
            if (r0 < r2) goto L7a
            android.net.Uri r0 = com.google.android.exoplayer2.util.OooOOOO.OooO00o(r8)
            r1.OooO0oO(r0)
        L7a:
            android.support.v4.media.MediaDescriptionCompat r0 = r1.OooO00o()
            r0.OooOO0o = r8
        L80:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: android.support.p000v4.media.MediaDescriptionCompat.OooO00o(java.lang.Object):android.support.v4.media.MediaDescriptionCompat");
    }

    public Object OooO0O0() {
        if (this.OooOO0o != null || Build.VERSION.SDK_INT < 21) {
            return this.OooOO0o;
        }
        Object OooO0O02 = OooOOO.OooO00o.OooO0O0();
        OooOOO.OooO00o.OooO0oO(OooO0O02, this.OooO0Oo);
        OooOOO.OooO00o.OooO(OooO0O02, this.OooO0o0);
        OooOOO.OooO00o.OooO0oo(OooO0O02, this.OooO0o);
        OooOOO.OooO00o.OooO0OO(OooO0O02, this.OooO0oO);
        OooOOO.OooO00o.OooO0o0(OooO0O02, this.OooO0oo);
        OooOOO.OooO00o.OooO0o(OooO0O02, this.OooO);
        Bundle bundle = this.OooOO0;
        if (Build.VERSION.SDK_INT < 23 && this.OooOO0O != null) {
            if (bundle == null) {
                bundle = new Bundle();
                bundle.putBoolean("android.support.v4.media.description.NULL_BUNDLE_FLAG", true);
            }
            bundle.putParcelable("android.support.v4.media.description.MEDIA_URI", this.OooOO0O);
        }
        OooOOO.OooO00o.OooO0Oo(OooO0O02, bundle);
        if (Build.VERSION.SDK_INT >= 23) {
            OooOOOO.OooO00o.OooO00o(OooO0O02, this.OooOO0O);
        }
        Object OooO00o2 = OooOOO.OooO00o.OooO00o(OooO0O02);
        this.OooOO0o = OooO00o2;
        return OooO00o2;
    }

    @Nullable
    public String OooO0OO() {
        return this.OooO0Oo;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return ((Object) this.OooO0o0) + ", " + ((Object) this.OooO0o) + ", " + ((Object) this.OooO0oO);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        if (Build.VERSION.SDK_INT < 21) {
            parcel.writeString(this.OooO0Oo);
            TextUtils.writeToParcel(this.OooO0o0, parcel, i);
            TextUtils.writeToParcel(this.OooO0o, parcel, i);
            TextUtils.writeToParcel(this.OooO0oO, parcel, i);
            parcel.writeParcelable(this.OooO0oo, i);
            parcel.writeParcelable(this.OooO, i);
            parcel.writeBundle(this.OooOO0);
            parcel.writeParcelable(this.OooOO0O, i);
            return;
        }
        OooOOO.OooO(OooO0O0(), parcel, i);
    }

    public MediaDescriptionCompat(Parcel parcel) {
        this.OooO0Oo = parcel.readString();
        this.OooO0o0 = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.OooO0o = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.OooO0oO = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        ClassLoader classLoader = MediaDescriptionCompat.class.getClassLoader();
        this.OooO0oo = (Bitmap) parcel.readParcelable(classLoader);
        this.OooO = (Uri) parcel.readParcelable(classLoader);
        this.OooOO0 = parcel.readBundle(classLoader);
        this.OooOO0O = (Uri) parcel.readParcelable(classLoader);
    }
}
