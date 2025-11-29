package android.support.p025v4.media.session;

import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.p025v4.media.session.PlaybackStateCompatApi21;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;

/* renamed from: android.support.v4.media.session.PlaybackStateCompat */
/* loaded from: classes.dex */
public final class PlaybackStateCompat implements Parcelable {
    public static final Parcelable.Creator<PlaybackStateCompat> CREATOR = new Parcelable.Creator<PlaybackStateCompat>() { // from class: android.support.v4.media.session.PlaybackStateCompat.1
        /* renamed from: a */
        public PlaybackStateCompat createFromParcel(Parcel parcel) {
            return new PlaybackStateCompat(parcel);
        }

        /* renamed from: a */
        public PlaybackStateCompat[] newArray(int i) {
            return new PlaybackStateCompat[i];
        }
    };

    /* renamed from: a */
    final int f2372a;

    /* renamed from: b */
    final long f2373b;

    /* renamed from: c */
    final long f2374c;

    /* renamed from: d */
    final float f2375d;

    /* renamed from: e */
    final long f2376e;

    /* renamed from: f */
    final int f2377f;

    /* renamed from: g */
    final CharSequence f2378g;

    /* renamed from: h */
    final long f2379h;

    /* renamed from: i */
    List<CustomAction> f2380i;

    /* renamed from: j */
    final long f2381j;

    /* renamed from: k */
    final Bundle f2382k;

    /* renamed from: l */
    private Object f2383l;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    PlaybackStateCompat(int i, long j, long j2, float f, long j3, int i2, CharSequence charSequence, long j4, List<CustomAction> list, long j5, Bundle bundle) {
        this.f2372a = i;
        this.f2373b = j;
        this.f2374c = j2;
        this.f2375d = f;
        this.f2376e = j3;
        this.f2377f = i2;
        this.f2378g = charSequence;
        this.f2379h = j4;
        this.f2380i = new ArrayList(list);
        this.f2381j = j5;
        this.f2382k = bundle;
    }

    PlaybackStateCompat(Parcel parcel) {
        this.f2372a = parcel.readInt();
        this.f2373b = parcel.readLong();
        this.f2375d = parcel.readFloat();
        this.f2379h = parcel.readLong();
        this.f2374c = parcel.readLong();
        this.f2376e = parcel.readLong();
        this.f2378g = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.f2380i = parcel.createTypedArrayList(CustomAction.CREATOR);
        this.f2381j = parcel.readLong();
        this.f2382k = parcel.readBundle(MediaSessionCompat.class.getClassLoader());
        this.f2377f = parcel.readInt();
    }

    public String toString() {
        return "PlaybackState {state=" + this.f2372a + ", position=" + this.f2373b + ", buffered position=" + this.f2374c + ", speed=" + this.f2375d + ", updated=" + this.f2379h + ", actions=" + this.f2376e + ", error code=" + this.f2377f + ", error message=" + this.f2378g + ", custom actions=" + this.f2380i + ", active item id=" + this.f2381j + "}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f2372a);
        parcel.writeLong(this.f2373b);
        parcel.writeFloat(this.f2375d);
        parcel.writeLong(this.f2379h);
        parcel.writeLong(this.f2374c);
        parcel.writeLong(this.f2376e);
        TextUtils.writeToParcel(this.f2378g, parcel, i);
        parcel.writeTypedList(this.f2380i);
        parcel.writeLong(this.f2381j);
        parcel.writeBundle(this.f2382k);
        parcel.writeInt(this.f2377f);
    }

    /* renamed from: a */
    public static PlaybackStateCompat m23934a(Object obj) {
        ArrayList arrayList;
        if (obj == null || Build.VERSION.SDK_INT < 21) {
            return null;
        }
        List<Object> h = PlaybackStateCompatApi21.m23839h(obj);
        if (h != null) {
            ArrayList arrayList2 = new ArrayList(h.size());
            for (Object obj2 : h) {
                arrayList2.add(CustomAction.m23931a(obj2));
            }
            arrayList = arrayList2;
        } else {
            arrayList = null;
        }
        PlaybackStateCompat playbackStateCompat = new PlaybackStateCompat(PlaybackStateCompatApi21.m23846a(obj), PlaybackStateCompatApi21.m23845b(obj), PlaybackStateCompatApi21.m23844c(obj), PlaybackStateCompatApi21.m23843d(obj), PlaybackStateCompatApi21.m23842e(obj), 0, PlaybackStateCompatApi21.m23841f(obj), PlaybackStateCompatApi21.m23840g(obj), arrayList, PlaybackStateCompatApi21.m23838i(obj), Build.VERSION.SDK_INT >= 22 ? PlaybackStateCompatApi22.m23833a(obj) : null);
        playbackStateCompat.f2383l = obj;
        return playbackStateCompat;
    }

    /* renamed from: android.support.v4.media.session.PlaybackStateCompat$CustomAction */
    /* loaded from: classes.dex */
    public static final class CustomAction implements Parcelable {
        public static final Parcelable.Creator<CustomAction> CREATOR = new Parcelable.Creator<CustomAction>() { // from class: android.support.v4.media.session.PlaybackStateCompat.CustomAction.1
            /* renamed from: a */
            public CustomAction createFromParcel(Parcel parcel) {
                return new CustomAction(parcel);
            }

            /* renamed from: a */
            public CustomAction[] newArray(int i) {
                return new CustomAction[i];
            }
        };

        /* renamed from: a */
        private final String f2384a;

        /* renamed from: b */
        private final CharSequence f2385b;

        /* renamed from: c */
        private final int f2386c;

        /* renamed from: d */
        private final Bundle f2387d;

        /* renamed from: e */
        private Object f2388e;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        CustomAction(String str, CharSequence charSequence, int i, Bundle bundle) {
            this.f2384a = str;
            this.f2385b = charSequence;
            this.f2386c = i;
            this.f2387d = bundle;
        }

        CustomAction(Parcel parcel) {
            this.f2384a = parcel.readString();
            this.f2385b = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
            this.f2386c = parcel.readInt();
            this.f2387d = parcel.readBundle(MediaSessionCompat.class.getClassLoader());
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeString(this.f2384a);
            TextUtils.writeToParcel(this.f2385b, parcel, i);
            parcel.writeInt(this.f2386c);
            parcel.writeBundle(this.f2387d);
        }

        /* renamed from: a */
        public static CustomAction m23931a(Object obj) {
            if (obj == null || Build.VERSION.SDK_INT < 21) {
                return null;
            }
            CustomAction customAction = new CustomAction(PlaybackStateCompatApi21.C0457a.m23837a(obj), PlaybackStateCompatApi21.C0457a.m23836b(obj), PlaybackStateCompatApi21.C0457a.m23835c(obj), PlaybackStateCompatApi21.C0457a.m23834d(obj));
            customAction.f2388e = obj;
            return customAction;
        }

        public String toString() {
            return "Action:mName='" + ((Object) this.f2385b) + ", mIcon=" + this.f2386c + ", mExtras=" + this.f2387d;
        }
    }
}
