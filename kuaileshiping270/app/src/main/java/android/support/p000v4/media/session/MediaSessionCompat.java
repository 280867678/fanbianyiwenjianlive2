package android.support.p000v4.media.session;

import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.ResultReceiver;
import android.support.p000v4.media.MediaDescriptionCompat;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import com.google.android.exoplayer2.util.Oooo000;
import com.google.android.exoplayer2.util.o000oOoO;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: android.support.v4.media.session.MediaSessionCompat */
/* loaded from: classes7.dex */
public class MediaSessionCompat {
    public final MediaControllerCompat OooO00o;

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    /* renamed from: android.support.v4.media.session.MediaSessionCompat$ResultReceiverWrapper */
    /* loaded from: classes7.dex */
    public static final class ResultReceiverWrapper implements Parcelable {
        public static final Parcelable.Creator<ResultReceiverWrapper> CREATOR = new OooO00o();
        public ResultReceiver OooO0Oo;

        /* renamed from: android.support.v4.media.session.MediaSessionCompat$ResultReceiverWrapper$OooO00o */
        /* loaded from: classes7.dex */
        public static class OooO00o implements Parcelable.Creator<ResultReceiverWrapper> {
            /* renamed from: OooO00o */
            public ResultReceiverWrapper createFromParcel(Parcel parcel) {
                return new ResultReceiverWrapper(parcel);
            }

            /* renamed from: OooO0O0 */
            public ResultReceiverWrapper[] newArray(int i) {
                return new ResultReceiverWrapper[i];
            }
        }

        public ResultReceiverWrapper(Parcel parcel) {
            this.OooO0Oo = (ResultReceiver) ResultReceiver.CREATOR.createFromParcel(parcel);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            this.OooO0Oo.writeToParcel(parcel, i);
        }
    }

    /* renamed from: android.support.v4.media.session.MediaSessionCompat$Token */
    /* loaded from: classes7.dex */
    public static final class Token implements Parcelable {
        public static final Parcelable.Creator<Token> CREATOR = new OooO00o();
        public final Object OooO0Oo;
        public Bundle OooO0o;
        public Oooo000 OooO0o0;

        /* renamed from: android.support.v4.media.session.MediaSessionCompat$Token$OooO00o */
        /* loaded from: classes7.dex */
        public static class OooO00o implements Parcelable.Creator<Token> {
            /* renamed from: OooO00o */
            public Token createFromParcel(Parcel parcel) {
                Object obj;
                if (Build.VERSION.SDK_INT >= 21) {
                    obj = parcel.readParcelable(null);
                } else {
                    obj = parcel.readStrongBinder();
                }
                return new Token(obj);
            }

            /* renamed from: OooO0O0 */
            public Token[] newArray(int i) {
                return new Token[i];
            }
        }

        public Token(Object obj) {
            this(obj, null, null);
        }

        public static Token OooO00o(Object obj) {
            return OooO0O0(obj, null);
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        public static Token OooO0O0(Object obj, Oooo000 oooo000) {
            if (obj == null || Build.VERSION.SDK_INT < 21) {
                return null;
            }
            o000oOoO.OooO00o(obj);
            return new Token(obj, oooo000);
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        public Oooo000 OooO0OO() {
            return this.OooO0o0;
        }

        public Object OooO0Oo() {
            return this.OooO0Oo;
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        public void OooO0o(Bundle bundle) {
            this.OooO0o = bundle;
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        public void OooO0o0(Oooo000 oooo000) {
            this.OooO0o0 = oooo000;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Token)) {
                return false;
            }
            Token token = (Token) obj;
            Object obj2 = this.OooO0Oo;
            if (obj2 == null) {
                return token.OooO0Oo == null;
            }
            Object obj3 = token.OooO0Oo;
            if (obj3 == null) {
                return false;
            }
            return obj2.equals(obj3);
        }

        public int hashCode() {
            Object obj = this.OooO0Oo;
            if (obj == null) {
                return 0;
            }
            return obj.hashCode();
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            if (Build.VERSION.SDK_INT >= 21) {
                parcel.writeParcelable((Parcelable) this.OooO0Oo, i);
            } else {
                parcel.writeStrongBinder((IBinder) this.OooO0Oo);
            }
        }

        public Token(Object obj, Oooo000 oooo000) {
            this(obj, oooo000, null);
        }

        public Token(Object obj, Oooo000 oooo000, Bundle bundle) {
            this.OooO0Oo = obj;
            this.OooO0o0 = oooo000;
            this.OooO0o = bundle;
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public static void OooO00o(@Nullable Bundle bundle) {
        if (bundle != null) {
            bundle.setClassLoader(MediaSessionCompat.class.getClassLoader());
        }
    }

    public MediaControllerCompat OooO0O0() {
        return this.OooO00o;
    }

    /* renamed from: android.support.v4.media.session.MediaSessionCompat$QueueItem */
    /* loaded from: classes7.dex */
    public static final class QueueItem implements Parcelable {
        public static final Parcelable.Creator<QueueItem> CREATOR = new OooO00o();
        public final MediaDescriptionCompat OooO0Oo;
        public Object OooO0o;
        public final long OooO0o0;

        /* renamed from: android.support.v4.media.session.MediaSessionCompat$QueueItem$OooO00o */
        /* loaded from: classes7.dex */
        public static class OooO00o implements Parcelable.Creator<QueueItem> {
            /* renamed from: OooO00o */
            public QueueItem createFromParcel(Parcel parcel) {
                return new QueueItem(parcel);
            }

            /* renamed from: OooO0O0 */
            public QueueItem[] newArray(int i) {
                return new QueueItem[i];
            }
        }

        public QueueItem(Object obj, MediaDescriptionCompat mediaDescriptionCompat, long j) {
            if (mediaDescriptionCompat == null) {
                throw new IllegalArgumentException("Description cannot be null.");
            } else if (j != -1) {
                this.OooO0Oo = mediaDescriptionCompat;
                this.OooO0o0 = j;
                this.OooO0o = obj;
            } else {
                throw new IllegalArgumentException("Id cannot be QueueItem.UNKNOWN_ID");
            }
        }

        public static QueueItem OooO00o(Object obj) {
            if (obj == null || Build.VERSION.SDK_INT < 21) {
                return null;
            }
            return new QueueItem(obj, MediaDescriptionCompat.OooO00o(o000oOoO.OooO00o.OooO00o(obj)), o000oOoO.OooO00o.OooO0O0(obj));
        }

        public static List<QueueItem> OooO0O0(List<?> list) {
            if (list == null || Build.VERSION.SDK_INT < 21) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            Iterator<?> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(OooO00o(it.next()));
            }
            return arrayList;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public String toString() {
            return "MediaSession.QueueItem {Description=" + this.OooO0Oo + ", Id=" + this.OooO0o0 + " }";
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            this.OooO0Oo.writeToParcel(parcel, i);
            parcel.writeLong(this.OooO0o0);
        }

        public QueueItem(Parcel parcel) {
            this.OooO0Oo = MediaDescriptionCompat.CREATOR.createFromParcel(parcel);
            this.OooO0o0 = parcel.readLong();
        }
    }
}
