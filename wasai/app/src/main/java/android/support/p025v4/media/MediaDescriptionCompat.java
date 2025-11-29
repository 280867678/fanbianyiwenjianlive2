package android.support.p025v4.media;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.p025v4.media.MediaDescriptionCompatApi21;
import android.support.p025v4.media.MediaDescriptionCompatApi23;
import android.text.TextUtils;

/* renamed from: android.support.v4.media.MediaDescriptionCompat */
/* loaded from: classes.dex */
public final class MediaDescriptionCompat implements Parcelable {
    public static final Parcelable.Creator<MediaDescriptionCompat> CREATOR = new Parcelable.Creator<MediaDescriptionCompat>() { // from class: android.support.v4.media.MediaDescriptionCompat.1
        /* renamed from: a */
        public MediaDescriptionCompat createFromParcel(Parcel parcel) {
            if (Build.VERSION.SDK_INT < 21) {
                return new MediaDescriptionCompat(parcel);
            }
            return MediaDescriptionCompat.m24037a(MediaDescriptionCompatApi21.m23997a(parcel));
        }

        /* renamed from: a */
        public MediaDescriptionCompat[] newArray(int i) {
            return new MediaDescriptionCompat[i];
        }
    };

    /* renamed from: a */
    private final String f2293a;

    /* renamed from: b */
    private final CharSequence f2294b;

    /* renamed from: c */
    private final CharSequence f2295c;

    /* renamed from: d */
    private final CharSequence f2296d;

    /* renamed from: e */
    private final Bitmap f2297e;

    /* renamed from: f */
    private final Uri f2298f;

    /* renamed from: g */
    private final Bundle f2299g;

    /* renamed from: h */
    private final Uri f2300h;

    /* renamed from: i */
    private Object f2301i;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    MediaDescriptionCompat(String str, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, Bitmap bitmap, Uri uri, Bundle bundle, Uri uri2) {
        this.f2293a = str;
        this.f2294b = charSequence;
        this.f2295c = charSequence2;
        this.f2296d = charSequence3;
        this.f2297e = bitmap;
        this.f2298f = uri;
        this.f2299g = bundle;
        this.f2300h = uri2;
    }

    MediaDescriptionCompat(Parcel parcel) {
        this.f2293a = parcel.readString();
        this.f2294b = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.f2295c = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.f2296d = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        ClassLoader classLoader = getClass().getClassLoader();
        this.f2297e = (Bitmap) parcel.readParcelable(classLoader);
        this.f2298f = (Uri) parcel.readParcelable(classLoader);
        this.f2299g = parcel.readBundle(classLoader);
        this.f2300h = (Uri) parcel.readParcelable(classLoader);
    }

    /* renamed from: a */
    public String m24038a() {
        return this.f2293a;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        if (Build.VERSION.SDK_INT < 21) {
            parcel.writeString(this.f2293a);
            TextUtils.writeToParcel(this.f2294b, parcel, i);
            TextUtils.writeToParcel(this.f2295c, parcel, i);
            TextUtils.writeToParcel(this.f2296d, parcel, i);
            parcel.writeParcelable(this.f2297e, i);
            parcel.writeParcelable(this.f2298f, i);
            parcel.writeBundle(this.f2299g);
            parcel.writeParcelable(this.f2300h, i);
            return;
        }
        MediaDescriptionCompatApi21.m23995a(m24036b(), parcel, i);
    }

    public String toString() {
        return ((Object) this.f2294b) + ", " + ((Object) this.f2295c) + ", " + ((Object) this.f2296d);
    }

    /* renamed from: b */
    public Object m24036b() {
        if (this.f2301i != null || Build.VERSION.SDK_INT < 21) {
            return this.f2301i;
        }
        Object a = MediaDescriptionCompatApi21.C0426a.m23988a();
        MediaDescriptionCompatApi21.C0426a.m23982a(a, this.f2293a);
        MediaDescriptionCompatApi21.C0426a.m23983a(a, this.f2294b);
        MediaDescriptionCompatApi21.C0426a.m23981b(a, this.f2295c);
        MediaDescriptionCompatApi21.C0426a.m23980c(a, this.f2296d);
        MediaDescriptionCompatApi21.C0426a.m23986a(a, this.f2297e);
        MediaDescriptionCompatApi21.C0426a.m23985a(a, this.f2298f);
        Bundle bundle = this.f2299g;
        if (Build.VERSION.SDK_INT < 23 && this.f2300h != null) {
            if (bundle == null) {
                bundle = new Bundle();
                bundle.putBoolean("android.support.v4.media.description.NULL_BUNDLE_FLAG", true);
            }
            bundle.putParcelable("android.support.v4.media.description.MEDIA_URI", this.f2300h);
        }
        MediaDescriptionCompatApi21.C0426a.m23984a(a, bundle);
        if (Build.VERSION.SDK_INT >= 23) {
            MediaDescriptionCompatApi23.C0427a.m23978a(a, this.f2300h);
        }
        this.f2301i = MediaDescriptionCompatApi21.C0426a.m23987a(a);
        return this.f2301i;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0071  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static android.support.p025v4.media.MediaDescriptionCompat m24037a(java.lang.Object r6) {
        /*
            r0 = 0
            if (r6 == 0) goto L_0x0085
            int r1 = android.os.Build.VERSION.SDK_INT
            r2 = 21
            if (r1 < r2) goto L_0x0085
            android.support.v4.media.MediaDescriptionCompat$a r1 = new android.support.v4.media.MediaDescriptionCompat$a
            r1.<init>()
            java.lang.String r2 = android.support.p025v4.media.MediaDescriptionCompatApi21.m23996a(r6)
            r1.m24028a(r2)
            java.lang.CharSequence r2 = android.support.p025v4.media.MediaDescriptionCompatApi21.m23994b(r6)
            r1.m24029a(r2)
            java.lang.CharSequence r2 = android.support.p025v4.media.MediaDescriptionCompatApi21.m23993c(r6)
            r1.m24026b(r2)
            java.lang.CharSequence r2 = android.support.p025v4.media.MediaDescriptionCompatApi21.m23992d(r6)
            r1.m24025c(r2)
            android.graphics.Bitmap r2 = android.support.p025v4.media.MediaDescriptionCompatApi21.m23991e(r6)
            r1.m24032a(r2)
            android.net.Uri r2 = android.support.p025v4.media.MediaDescriptionCompatApi21.m23990f(r6)
            r1.m24031a(r2)
            android.os.Bundle r2 = android.support.p025v4.media.MediaDescriptionCompatApi21.m23989g(r6)
            if (r2 == 0) goto L_0x004a
            android.support.p025v4.media.session.MediaSessionCompat.m23951a(r2)
            java.lang.String r3 = "android.support.v4.media.description.MEDIA_URI"
            android.os.Parcelable r3 = r2.getParcelable(r3)
            android.net.Uri r3 = (android.net.Uri) r3
            goto L_0x004b
        L_0x004a:
            r3 = r0
        L_0x004b:
            if (r3 == 0) goto L_0x0067
            java.lang.String r4 = "android.support.v4.media.description.NULL_BUNDLE_FLAG"
            boolean r4 = r2.containsKey(r4)
            if (r4 == 0) goto L_0x005d
            int r4 = r2.size()
            r5 = 2
            if (r4 != r5) goto L_0x005d
            goto L_0x0068
        L_0x005d:
            java.lang.String r0 = "android.support.v4.media.description.MEDIA_URI"
            r2.remove(r0)
            java.lang.String r0 = "android.support.v4.media.description.NULL_BUNDLE_FLAG"
            r2.remove(r0)
        L_0x0067:
            r0 = r2
        L_0x0068:
            r1.m24030a(r0)
            if (r3 == 0) goto L_0x0071
            r1.m24027b(r3)
            goto L_0x007e
        L_0x0071:
            int r0 = android.os.Build.VERSION.SDK_INT
            r2 = 23
            if (r0 < r2) goto L_0x007e
            android.net.Uri r0 = android.support.p025v4.media.MediaDescriptionCompatApi23.m23979a(r6)
            r1.m24027b(r0)
        L_0x007e:
            android.support.v4.media.MediaDescriptionCompat r0 = r1.m24033a()
            r0.f2301i = r6
            return r0
        L_0x0085:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: android.support.p025v4.media.MediaDescriptionCompat.m24037a(java.lang.Object):android.support.v4.media.MediaDescriptionCompat");
    }

    /* renamed from: android.support.v4.media.MediaDescriptionCompat$a */
    /* loaded from: classes.dex */
    public static final class C0416a {

        /* renamed from: a */
        private String f2302a;

        /* renamed from: b */
        private CharSequence f2303b;

        /* renamed from: c */
        private CharSequence f2304c;

        /* renamed from: d */
        private CharSequence f2305d;

        /* renamed from: e */
        private Bitmap f2306e;

        /* renamed from: f */
        private Uri f2307f;

        /* renamed from: g */
        private Bundle f2308g;

        /* renamed from: h */
        private Uri f2309h;

        /* renamed from: a */
        public C0416a m24028a(String str) {
            this.f2302a = str;
            return this;
        }

        /* renamed from: a */
        public C0416a m24029a(CharSequence charSequence) {
            this.f2303b = charSequence;
            return this;
        }

        /* renamed from: b */
        public C0416a m24026b(CharSequence charSequence) {
            this.f2304c = charSequence;
            return this;
        }

        /* renamed from: c */
        public C0416a m24025c(CharSequence charSequence) {
            this.f2305d = charSequence;
            return this;
        }

        /* renamed from: a */
        public C0416a m24032a(Bitmap bitmap) {
            this.f2306e = bitmap;
            return this;
        }

        /* renamed from: a */
        public C0416a m24031a(Uri uri) {
            this.f2307f = uri;
            return this;
        }

        /* renamed from: a */
        public C0416a m24030a(Bundle bundle) {
            this.f2308g = bundle;
            return this;
        }

        /* renamed from: b */
        public C0416a m24027b(Uri uri) {
            this.f2309h = uri;
            return this;
        }

        /* renamed from: a */
        public MediaDescriptionCompat m24033a() {
            return new MediaDescriptionCompat(this.f2302a, this.f2303b, this.f2304c, this.f2305d, this.f2306e, this.f2307f, this.f2308g, this.f2309h);
        }
    }
}
