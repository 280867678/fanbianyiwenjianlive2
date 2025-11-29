package android.support.p000v4.media.session;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.List;
import tencent.p583s1.outline;

@SuppressLint({"BanParcelableUsage"})
/* renamed from: android.support.v4.media.session.PlaybackStateCompat */
/* loaded from: classes.dex */
public final class PlaybackStateCompat implements Parcelable {
    public static final Parcelable.Creator<PlaybackStateCompat> CREATOR = new C0010a();

    /* renamed from: a */
    public final int f26a;

    /* renamed from: b */
    public final long f27b;

    /* renamed from: c */
    public final long f28c;

    /* renamed from: d */
    public final float f29d;

    /* renamed from: e */
    public final long f30e;

    /* renamed from: f */
    public final int f31f;

    /* renamed from: g */
    public final CharSequence f32g;

    /* renamed from: h */
    public final long f33h;

    /* renamed from: i */
    public List<CustomAction> f34i;

    /* renamed from: j */
    public final long f35j;

    /* renamed from: k */
    public final Bundle f36k;

    /* renamed from: android.support.v4.media.session.PlaybackStateCompat$CustomAction */
    /* loaded from: classes.dex */
    public static final class CustomAction implements Parcelable {
        public static final Parcelable.Creator<CustomAction> CREATOR = new C0009a();

        /* renamed from: a */
        public final String f37a;

        /* renamed from: b */
        public final CharSequence f38b;

        /* renamed from: c */
        public final int f39c;

        /* renamed from: d */
        public final Bundle f40d;

        /* renamed from: android.support.v4.media.session.PlaybackStateCompat$CustomAction$a */
        /* loaded from: classes.dex */
        public class C0009a implements Parcelable.Creator<CustomAction> {
            @Override // android.os.Parcelable.Creator
            public CustomAction createFromParcel(Parcel parcel) {
                return new CustomAction(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public CustomAction[] newArray(int i) {
                return new CustomAction[i];
            }
        }

        public CustomAction(Parcel parcel) {
            this.f37a = parcel.readString();
            this.f38b = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
            this.f39c = parcel.readInt();
            this.f40d = parcel.readBundle(MediaSessionCompat.class.getClassLoader());
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public String toString() {
            StringBuilder T = outline.m3646T("Action:mName='");
            T.append((Object) this.f38b);
            T.append(", mIcon=");
            T.append(this.f39c);
            T.append(", mExtras=");
            T.append(this.f40d);
            return T.toString();
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeString(this.f37a);
            TextUtils.writeToParcel(this.f38b, parcel, i);
            parcel.writeInt(this.f39c);
            parcel.writeBundle(this.f40d);
        }
    }

    /* renamed from: android.support.v4.media.session.PlaybackStateCompat$a */
    /* loaded from: classes.dex */
    public class C0010a implements Parcelable.Creator<PlaybackStateCompat> {
        @Override // android.os.Parcelable.Creator
        public PlaybackStateCompat createFromParcel(Parcel parcel) {
            return new PlaybackStateCompat(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public PlaybackStateCompat[] newArray(int i) {
            return new PlaybackStateCompat[i];
        }
    }

    public PlaybackStateCompat(Parcel parcel) {
        this.f26a = parcel.readInt();
        this.f27b = parcel.readLong();
        this.f29d = parcel.readFloat();
        this.f33h = parcel.readLong();
        this.f28c = parcel.readLong();
        this.f30e = parcel.readLong();
        this.f32g = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.f34i = parcel.createTypedArrayList(CustomAction.CREATOR);
        this.f35j = parcel.readLong();
        this.f36k = parcel.readBundle(MediaSessionCompat.class.getClassLoader());
        this.f31f = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return "PlaybackState {state=" + this.f26a + ", position=" + this.f27b + ", buffered position=" + this.f28c + ", speed=" + this.f29d + ", updated=" + this.f33h + ", actions=" + this.f30e + ", error code=" + this.f31f + ", error message=" + this.f32g + ", custom actions=" + this.f34i + ", active item id=" + this.f35j + "}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f26a);
        parcel.writeLong(this.f27b);
        parcel.writeFloat(this.f29d);
        parcel.writeLong(this.f33h);
        parcel.writeLong(this.f28c);
        parcel.writeLong(this.f30e);
        TextUtils.writeToParcel(this.f32g, parcel, i);
        parcel.writeTypedList(this.f34i);
        parcel.writeLong(this.f35j);
        parcel.writeBundle(this.f36k);
        parcel.writeInt(this.f31f);
    }
}
