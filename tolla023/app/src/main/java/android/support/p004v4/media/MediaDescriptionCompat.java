package android.support.p004v4.media;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.media.MediaDescription;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.p004v4.media.session.MediaSessionCompat;
import android.text.TextUtils;

@SuppressLint({"BanParcelableUsage"})
/* renamed from: android.support.v4.media.MediaDescriptionCompat */
/* loaded from: classes.dex */
public final class MediaDescriptionCompat implements Parcelable {
    public static final Parcelable.Creator<MediaDescriptionCompat> CREATOR = new C0015a();

    /* renamed from: a */
    private final String f12a;

    /* renamed from: b */
    private final CharSequence f13b;

    /* renamed from: c */
    private final CharSequence f14c;

    /* renamed from: d */
    private final CharSequence f15d;

    /* renamed from: e */
    private final Bitmap f16e;

    /* renamed from: f */
    private final Uri f17f;

    /* renamed from: g */
    private final Bundle f18g;

    /* renamed from: h */
    private final Uri f19h;

    /* renamed from: i */
    private MediaDescription f20i;

    /* renamed from: android.support.v4.media.MediaDescriptionCompat$a */
    /* loaded from: classes.dex */
    class C0015a implements Parcelable.Creator<MediaDescriptionCompat> {
        C0015a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public MediaDescriptionCompat createFromParcel(Parcel parcel) {
            return Build.VERSION.SDK_INT < 21 ? new MediaDescriptionCompat(parcel) : MediaDescriptionCompat.m27588n(MediaDescription.CREATOR.createFromParcel(parcel));
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public MediaDescriptionCompat[] newArray(int i) {
            return new MediaDescriptionCompat[i];
        }
    }

    /* renamed from: android.support.v4.media.MediaDescriptionCompat$b */
    /* loaded from: classes.dex */
    public static final class C0016b {

        /* renamed from: a */
        private String f21a;

        /* renamed from: b */
        private CharSequence f22b;

        /* renamed from: c */
        private CharSequence f23c;

        /* renamed from: d */
        private CharSequence f24d;

        /* renamed from: e */
        private Bitmap f25e;

        /* renamed from: f */
        private Uri f26f;

        /* renamed from: g */
        private Bundle f27g;

        /* renamed from: h */
        private Uri f28h;

        /* renamed from: a */
        public MediaDescriptionCompat m27585a() {
            return new MediaDescriptionCompat(this.f21a, this.f22b, this.f23c, this.f24d, this.f25e, this.f26f, this.f27g, this.f28h);
        }

        /* renamed from: b */
        public C0016b m27584b(CharSequence charSequence) {
            this.f24d = charSequence;
            return this;
        }

        /* renamed from: c */
        public C0016b m27583c(Bundle bundle) {
            this.f27g = bundle;
            return this;
        }

        /* renamed from: d */
        public C0016b m27582d(Bitmap bitmap) {
            this.f25e = bitmap;
            return this;
        }

        /* renamed from: e */
        public C0016b m27581e(Uri uri) {
            this.f26f = uri;
            return this;
        }

        /* renamed from: f */
        public C0016b m27580f(String str) {
            this.f21a = str;
            return this;
        }

        /* renamed from: g */
        public C0016b m27579g(Uri uri) {
            this.f28h = uri;
            return this;
        }

        /* renamed from: h */
        public C0016b m27578h(CharSequence charSequence) {
            this.f23c = charSequence;
            return this;
        }

        /* renamed from: i */
        public C0016b m27577i(CharSequence charSequence) {
            this.f22b = charSequence;
            return this;
        }
    }

    MediaDescriptionCompat(Parcel parcel) {
        this.f12a = parcel.readString();
        this.f13b = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.f14c = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.f15d = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        ClassLoader classLoader = MediaDescriptionCompat.class.getClassLoader();
        this.f16e = (Bitmap) parcel.readParcelable(classLoader);
        this.f17f = (Uri) parcel.readParcelable(classLoader);
        this.f18g = parcel.readBundle(classLoader);
        this.f19h = (Uri) parcel.readParcelable(classLoader);
    }

    MediaDescriptionCompat(String str, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, Bitmap bitmap, Uri uri, Bundle bundle, Uri uri2) {
        this.f12a = str;
        this.f13b = charSequence;
        this.f14c = charSequence2;
        this.f15d = charSequence3;
        this.f16e = bitmap;
        this.f17f = uri;
        this.f18g = bundle;
        this.f19h = uri2;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0072  */
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static MediaDescriptionCompat m27588n(Object obj) {
        int i;
        Bundle bundle = null;
        if (obj == null || (i = Build.VERSION.SDK_INT) < 21) {
            return null;
        }
        C0016b c0016b = new C0016b();
        MediaDescription mediaDescription = (MediaDescription) obj;
        c0016b.m27580f(mediaDescription.getMediaId());
        c0016b.m27577i(mediaDescription.getTitle());
        c0016b.m27578h(mediaDescription.getSubtitle());
        c0016b.m27584b(mediaDescription.getDescription());
        c0016b.m27582d(mediaDescription.getIconBitmap());
        c0016b.m27581e(mediaDescription.getIconUri());
        Bundle extras = mediaDescription.getExtras();
        if (extras != null) {
            extras = MediaSessionCompat.m27569b(extras);
        }
        Uri uri = extras != null ? (Uri) extras.getParcelable("android.support.v4.media.description.MEDIA_URI") : null;
        if (uri != null) {
            if (!extras.containsKey("android.support.v4.media.description.NULL_BUNDLE_FLAG") || extras.size() != 2) {
                extras.remove("android.support.v4.media.description.MEDIA_URI");
                extras.remove("android.support.v4.media.description.NULL_BUNDLE_FLAG");
            }
            c0016b.m27583c(bundle);
            if (uri == null) {
                c0016b.m27579g(uri);
            } else if (i >= 23) {
                c0016b.m27579g(mediaDescription.getMediaUri());
            }
            MediaDescriptionCompat m27585a = c0016b.m27585a();
            m27585a.f20i = mediaDescription;
            return m27585a;
        }
        bundle = extras;
        c0016b.m27583c(bundle);
        if (uri == null) {
        }
        MediaDescriptionCompat m27585a2 = c0016b.m27585a();
        m27585a2.f20i = mediaDescription;
        return m27585a2;
    }

    /* renamed from: C */
    public Object m27589C() {
        int i;
        MediaDescription mediaDescription = this.f20i;
        if (mediaDescription != null || (i = Build.VERSION.SDK_INT) < 21) {
            return mediaDescription;
        }
        MediaDescription.Builder builder = new MediaDescription.Builder();
        builder.setMediaId(this.f12a);
        builder.setTitle(this.f13b);
        builder.setSubtitle(this.f14c);
        builder.setDescription(this.f15d);
        builder.setIconBitmap(this.f16e);
        builder.setIconUri(this.f17f);
        Bundle bundle = this.f18g;
        if (i < 23 && this.f19h != null) {
            if (bundle == null) {
                bundle = new Bundle();
                bundle.putBoolean("android.support.v4.media.description.NULL_BUNDLE_FLAG", true);
            }
            bundle.putParcelable("android.support.v4.media.description.MEDIA_URI", this.f19h);
        }
        builder.setExtras(bundle);
        if (i >= 23) {
            builder.setMediaUri(this.f19h);
        }
        MediaDescription build = builder.build();
        this.f20i = build;
        return build;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return ((Object) this.f13b) + ", " + ((Object) this.f14c) + ", " + ((Object) this.f15d);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        if (Build.VERSION.SDK_INT >= 21) {
            ((MediaDescription) m27589C()).writeToParcel(parcel, i);
            return;
        }
        parcel.writeString(this.f12a);
        TextUtils.writeToParcel(this.f13b, parcel, i);
        TextUtils.writeToParcel(this.f14c, parcel, i);
        TextUtils.writeToParcel(this.f15d, parcel, i);
        parcel.writeParcelable(this.f16e, i);
        parcel.writeParcelable(this.f17f, i);
        parcel.writeBundle(this.f18g);
        parcel.writeParcelable(this.f19h, i);
    }
}
