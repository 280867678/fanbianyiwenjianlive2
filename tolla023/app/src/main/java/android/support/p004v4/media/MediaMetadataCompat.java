package android.support.p004v4.media;

import android.annotation.SuppressLint;
import android.media.MediaMetadata;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.p004v4.media.session.MediaSessionCompat;
import p006b.p020d.C0934a;

@SuppressLint({"BanParcelableUsage"})
/* renamed from: android.support.v4.media.MediaMetadataCompat */
/* loaded from: classes.dex */
public final class MediaMetadataCompat implements Parcelable {

    /* renamed from: a */
    static final C0934a<String, Integer> f29a;

    /* renamed from: e */
    final Bundle f33e;

    /* renamed from: f */
    private MediaMetadata f34f;

    /* renamed from: b */
    private static final String[] f30b = {"android.media.metadata.TITLE", "android.media.metadata.ARTIST", "android.media.metadata.ALBUM", "android.media.metadata.ALBUM_ARTIST", "android.media.metadata.WRITER", "android.media.metadata.AUTHOR", "android.media.metadata.COMPOSER"};

    /* renamed from: c */
    private static final String[] f31c = {"android.media.metadata.DISPLAY_ICON", "android.media.metadata.ART", "android.media.metadata.ALBUM_ART"};

    /* renamed from: d */
    private static final String[] f32d = {"android.media.metadata.DISPLAY_ICON_URI", "android.media.metadata.ART_URI", "android.media.metadata.ALBUM_ART_URI"};
    public static final Parcelable.Creator<MediaMetadataCompat> CREATOR = new C0017a();

    /* renamed from: android.support.v4.media.MediaMetadataCompat$a */
    /* loaded from: classes.dex */
    class C0017a implements Parcelable.Creator<MediaMetadataCompat> {
        C0017a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public MediaMetadataCompat createFromParcel(Parcel parcel) {
            return new MediaMetadataCompat(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public MediaMetadataCompat[] newArray(int i) {
            return new MediaMetadataCompat[i];
        }
    }

    static {
        C0934a<String, Integer> c0934a = new C0934a<>();
        f29a = c0934a;
        c0934a.put("android.media.metadata.TITLE", 1);
        c0934a.put("android.media.metadata.ARTIST", 1);
        c0934a.put("android.media.metadata.DURATION", 0);
        c0934a.put("android.media.metadata.ALBUM", 1);
        c0934a.put("android.media.metadata.AUTHOR", 1);
        c0934a.put("android.media.metadata.WRITER", 1);
        c0934a.put("android.media.metadata.COMPOSER", 1);
        c0934a.put("android.media.metadata.COMPILATION", 1);
        c0934a.put("android.media.metadata.DATE", 1);
        c0934a.put("android.media.metadata.YEAR", 0);
        c0934a.put("android.media.metadata.GENRE", 1);
        c0934a.put("android.media.metadata.TRACK_NUMBER", 0);
        c0934a.put("android.media.metadata.NUM_TRACKS", 0);
        c0934a.put("android.media.metadata.DISC_NUMBER", 0);
        c0934a.put("android.media.metadata.ALBUM_ARTIST", 1);
        c0934a.put("android.media.metadata.ART", 2);
        c0934a.put("android.media.metadata.ART_URI", 1);
        c0934a.put("android.media.metadata.ALBUM_ART", 2);
        c0934a.put("android.media.metadata.ALBUM_ART_URI", 1);
        c0934a.put("android.media.metadata.USER_RATING", 3);
        c0934a.put("android.media.metadata.RATING", 3);
        c0934a.put("android.media.metadata.DISPLAY_TITLE", 1);
        c0934a.put("android.media.metadata.DISPLAY_SUBTITLE", 1);
        c0934a.put("android.media.metadata.DISPLAY_DESCRIPTION", 1);
        c0934a.put("android.media.metadata.DISPLAY_ICON", 2);
        c0934a.put("android.media.metadata.DISPLAY_ICON_URI", 1);
        c0934a.put("android.media.metadata.MEDIA_ID", 1);
        c0934a.put("android.media.metadata.BT_FOLDER_TYPE", 0);
        c0934a.put("android.media.metadata.MEDIA_URI", 1);
        c0934a.put("android.media.metadata.ADVERTISEMENT", 0);
        c0934a.put("android.media.metadata.DOWNLOAD_STATUS", 0);
    }

    MediaMetadataCompat(Parcel parcel) {
        this.f33e = parcel.readBundle(MediaSessionCompat.class.getClassLoader());
    }

    /* renamed from: n */
    public static MediaMetadataCompat m27576n(Object obj) {
        if (obj == null || Build.VERSION.SDK_INT < 21) {
            return null;
        }
        Parcel obtain = Parcel.obtain();
        MediaMetadata mediaMetadata = (MediaMetadata) obj;
        mediaMetadata.writeToParcel(obtain, 0);
        obtain.setDataPosition(0);
        MediaMetadataCompat createFromParcel = CREATOR.createFromParcel(obtain);
        obtain.recycle();
        createFromParcel.f34f = mediaMetadata;
        return createFromParcel;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeBundle(this.f33e);
    }
}
