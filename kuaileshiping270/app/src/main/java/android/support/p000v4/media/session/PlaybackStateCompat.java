package android.support.p000v4.media.session;

import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.exoplayer2.text.webvtt.CssParser;
import com.google.android.exoplayer2.util.o00O0O;
import com.google.android.exoplayer2.util.o0OoOo0;
import java.util.ArrayList;
import java.util.List;

/* renamed from: android.support.v4.media.session.PlaybackStateCompat */
/* loaded from: classes7.dex */
public final class PlaybackStateCompat implements Parcelable {
    public static final Parcelable.Creator<PlaybackStateCompat> CREATOR = new OooO00o();
    public final int OooO;
    public final int OooO0Oo;
    public final long OooO0o;
    public final long OooO0o0;
    public final float OooO0oO;
    public final long OooO0oo;
    public final CharSequence OooOO0;
    public final long OooOO0O;
    public List<CustomAction> OooOO0o;
    public final Bundle OooOOO;
    public final long OooOOO0;
    public Object OooOOOO;

    /* renamed from: android.support.v4.media.session.PlaybackStateCompat$OooO00o */
    /* loaded from: classes7.dex */
    public static class OooO00o implements Parcelable.Creator<PlaybackStateCompat> {
        /* renamed from: OooO00o */
        public PlaybackStateCompat createFromParcel(Parcel parcel) {
            return new PlaybackStateCompat(parcel);
        }

        /* renamed from: OooO0O0 */
        public PlaybackStateCompat[] newArray(int i) {
            return new PlaybackStateCompat[i];
        }
    }

    public PlaybackStateCompat(int i, long j, long j2, float f, long j3, int i2, CharSequence charSequence, long j4, List<CustomAction> list, long j5, Bundle bundle) {
        this.OooO0Oo = i;
        this.OooO0o0 = j;
        this.OooO0o = j2;
        this.OooO0oO = f;
        this.OooO0oo = j3;
        this.OooO = i2;
        this.OooOO0 = charSequence;
        this.OooOO0O = j4;
        this.OooOO0o = new ArrayList(list);
        this.OooOOO0 = j5;
        this.OooOOO = bundle;
    }

    public static PlaybackStateCompat OooO00o(Object obj) {
        ArrayList arrayList;
        Bundle bundle = null;
        if (obj == null || Build.VERSION.SDK_INT < 21) {
            return null;
        }
        List<Object> OooO0Oo = o0OoOo0.OooO0Oo(obj);
        if (OooO0Oo != null) {
            ArrayList arrayList2 = new ArrayList(OooO0Oo.size());
            for (Object obj2 : OooO0Oo) {
                arrayList2.add(CustomAction.OooO00o(obj2));
            }
            arrayList = arrayList2;
        } else {
            arrayList = null;
        }
        if (Build.VERSION.SDK_INT >= 22) {
            bundle = o00O0O.OooO00o(obj);
        }
        PlaybackStateCompat playbackStateCompat = new PlaybackStateCompat(o0OoOo0.OooO(obj), o0OoOo0.OooO0oo(obj), o0OoOo0.OooO0OO(obj), o0OoOo0.OooO0oO(obj), o0OoOo0.OooO00o(obj), 0, o0OoOo0.OooO0o0(obj), o0OoOo0.OooO0o(obj), arrayList, o0OoOo0.OooO0O0(obj), bundle);
        playbackStateCompat.OooOOOO = obj;
        return playbackStateCompat;
    }

    public static int OooO0O0(long j) {
        if (j == 4) {
            return 126;
        }
        if (j == 2) {
            return 127;
        }
        if (j == 32) {
            return 87;
        }
        if (j == 16) {
            return 88;
        }
        if (j == 1) {
            return 86;
        }
        if (j == 64) {
            return 90;
        }
        if (j == 8) {
            return 89;
        }
        return j == 512 ? 85 : 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return "PlaybackState {state=" + this.OooO0Oo + ", position=" + this.OooO0o0 + ", buffered position=" + this.OooO0o + ", speed=" + this.OooO0oO + ", updated=" + this.OooOO0O + ", actions=" + this.OooO0oo + ", error code=" + this.OooO + ", error message=" + this.OooOO0 + ", custom actions=" + this.OooOO0o + ", active item id=" + this.OooOOO0 + CssParser.RULE_END;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.OooO0Oo);
        parcel.writeLong(this.OooO0o0);
        parcel.writeFloat(this.OooO0oO);
        parcel.writeLong(this.OooOO0O);
        parcel.writeLong(this.OooO0o);
        parcel.writeLong(this.OooO0oo);
        TextUtils.writeToParcel(this.OooOO0, parcel, i);
        parcel.writeTypedList(this.OooOO0o);
        parcel.writeLong(this.OooOOO0);
        parcel.writeBundle(this.OooOOO);
        parcel.writeInt(this.OooO);
    }

    /* renamed from: android.support.v4.media.session.PlaybackStateCompat$CustomAction */
    /* loaded from: classes7.dex */
    public static final class CustomAction implements Parcelable {
        public static final Parcelable.Creator<CustomAction> CREATOR = new OooO00o();
        public final String OooO0Oo;
        public final int OooO0o;
        public final CharSequence OooO0o0;
        public final Bundle OooO0oO;
        public Object OooO0oo;

        /* renamed from: android.support.v4.media.session.PlaybackStateCompat$CustomAction$OooO00o */
        /* loaded from: classes7.dex */
        public static class OooO00o implements Parcelable.Creator<CustomAction> {
            /* renamed from: OooO00o */
            public CustomAction createFromParcel(Parcel parcel) {
                return new CustomAction(parcel);
            }

            /* renamed from: OooO0O0 */
            public CustomAction[] newArray(int i) {
                return new CustomAction[i];
            }
        }

        public CustomAction(String str, CharSequence charSequence, int i, Bundle bundle) {
            this.OooO0Oo = str;
            this.OooO0o0 = charSequence;
            this.OooO0o = i;
            this.OooO0oO = bundle;
        }

        public static CustomAction OooO00o(Object obj) {
            if (obj == null || Build.VERSION.SDK_INT < 21) {
                return null;
            }
            CustomAction customAction = new CustomAction(o0OoOo0.OooO00o.OooO00o(obj), o0OoOo0.OooO00o.OooO0Oo(obj), o0OoOo0.OooO00o.OooO0OO(obj), o0OoOo0.OooO00o.OooO0O0(obj));
            customAction.OooO0oo = obj;
            return customAction;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public String toString() {
            return "Action:mName='" + ((Object) this.OooO0o0) + ", mIcon=" + this.OooO0o + ", mExtras=" + this.OooO0oO;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeString(this.OooO0Oo);
            TextUtils.writeToParcel(this.OooO0o0, parcel, i);
            parcel.writeInt(this.OooO0o);
            parcel.writeBundle(this.OooO0oO);
        }

        public CustomAction(Parcel parcel) {
            this.OooO0Oo = parcel.readString();
            this.OooO0o0 = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
            this.OooO0o = parcel.readInt();
            this.OooO0oO = parcel.readBundle(MediaSessionCompat.class.getClassLoader());
        }
    }

    public PlaybackStateCompat(Parcel parcel) {
        this.OooO0Oo = parcel.readInt();
        this.OooO0o0 = parcel.readLong();
        this.OooO0oO = parcel.readFloat();
        this.OooOO0O = parcel.readLong();
        this.OooO0o = parcel.readLong();
        this.OooO0oo = parcel.readLong();
        this.OooOO0 = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.OooOO0o = parcel.createTypedArrayList(CustomAction.CREATOR);
        this.OooOOO0 = parcel.readLong();
        this.OooOOO = parcel.readBundle(MediaSessionCompat.class.getClassLoader());
        this.OooO = parcel.readInt();
    }
}
