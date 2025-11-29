package android.support.p004v4.media.session;

import android.annotation.SuppressLint;
import android.media.session.MediaSession;
import android.os.BadParcelableException;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.ResultReceiver;
import android.support.p004v4.media.MediaDescriptionCompat;
import android.util.Log;
import androidx.versionedparcelable.AbstractC0814d;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: android.support.v4.media.session.MediaSessionCompat */
/* loaded from: classes.dex */
public class MediaSessionCompat {

    @SuppressLint({"BanParcelableUsage"})
    /* renamed from: android.support.v4.media.session.MediaSessionCompat$QueueItem */
    /* loaded from: classes.dex */
    public static final class QueueItem implements Parcelable {
        public static final Parcelable.Creator<QueueItem> CREATOR = new C0023a();

        /* renamed from: a */
        private final MediaDescriptionCompat f42a;

        /* renamed from: b */
        private final long f43b;

        /* renamed from: c */
        private MediaSession.QueueItem f44c;

        /* renamed from: android.support.v4.media.session.MediaSessionCompat$QueueItem$a */
        /* loaded from: classes.dex */
        class C0023a implements Parcelable.Creator<QueueItem> {
            C0023a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a */
            public QueueItem createFromParcel(Parcel parcel) {
                return new QueueItem(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b */
            public QueueItem[] newArray(int i) {
                return new QueueItem[i];
            }
        }

        private QueueItem(MediaSession.QueueItem queueItem, MediaDescriptionCompat mediaDescriptionCompat, long j) {
            if (mediaDescriptionCompat != null) {
                if (j == -1) {
                    throw new IllegalArgumentException("Id cannot be QueueItem.UNKNOWN_ID");
                }
                this.f42a = mediaDescriptionCompat;
                this.f43b = j;
                this.f44c = queueItem;
                return;
            }
            throw new IllegalArgumentException("Description cannot be null");
        }

        QueueItem(Parcel parcel) {
            this.f42a = MediaDescriptionCompat.CREATOR.createFromParcel(parcel);
            this.f43b = parcel.readLong();
        }

        /* renamed from: C */
        public static List<QueueItem> m26533C(List<?> list) {
            if (list == null || Build.VERSION.SDK_INT < 21) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            Iterator<?> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(m26532l(it.next()));
            }
            return arrayList;
        }

        /* renamed from: l */
        public static QueueItem m26532l(Object obj) {
            if (obj == null || Build.VERSION.SDK_INT < 21) {
                return null;
            }
            MediaSession.QueueItem queueItem = (MediaSession.QueueItem) obj;
            return new QueueItem(queueItem, MediaDescriptionCompat.m26553l(queueItem.getDescription()), queueItem.getQueueId());
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public String toString() {
            return "MediaSession.QueueItem {Description=" + this.f42a + ", Id=" + this.f43b + " }";
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            this.f42a.writeToParcel(parcel, i);
            parcel.writeLong(this.f43b);
        }
    }

    @SuppressLint({"BanParcelableUsage"})
    /* renamed from: android.support.v4.media.session.MediaSessionCompat$ResultReceiverWrapper */
    /* loaded from: classes.dex */
    public static final class ResultReceiverWrapper implements Parcelable {
        public static final Parcelable.Creator<ResultReceiverWrapper> CREATOR = new C0024a();

        /* renamed from: a */
        ResultReceiver f45a;

        /* renamed from: android.support.v4.media.session.MediaSessionCompat$ResultReceiverWrapper$a */
        /* loaded from: classes.dex */
        class C0024a implements Parcelable.Creator<ResultReceiverWrapper> {
            C0024a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a */
            public ResultReceiverWrapper createFromParcel(Parcel parcel) {
                return new ResultReceiverWrapper(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b */
            public ResultReceiverWrapper[] newArray(int i) {
                return new ResultReceiverWrapper[i];
            }
        }

        ResultReceiverWrapper(Parcel parcel) {
            this.f45a = (ResultReceiver) ResultReceiver.CREATOR.createFromParcel(parcel);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            this.f45a.writeToParcel(parcel, i);
        }
    }

    @SuppressLint({"BanParcelableUsage"})
    /* renamed from: android.support.v4.media.session.MediaSessionCompat$Token */
    /* loaded from: classes.dex */
    public static final class Token implements Parcelable {
        public static final Parcelable.Creator<Token> CREATOR = new C0025a();

        /* renamed from: a */
        private final Object f46a;

        /* renamed from: b */
        private final Object f47b;

        /* renamed from: c */
        private AbstractC0031b f48c;

        /* renamed from: d */
        private AbstractC0814d f49d;

        /* renamed from: android.support.v4.media.session.MediaSessionCompat$Token$a */
        /* loaded from: classes.dex */
        class C0025a implements Parcelable.Creator<Token> {
            C0025a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a */
            public Token createFromParcel(Parcel parcel) {
                return new Token(Build.VERSION.SDK_INT >= 21 ? parcel.readParcelable(null) : parcel.readStrongBinder());
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b */
            public Token[] newArray(int i) {
                return new Token[i];
            }
        }

        Token(Object obj) {
            this(obj, null, null);
        }

        Token(Object obj, AbstractC0031b abstractC0031b, AbstractC0814d abstractC0814d) {
            this.f46a = new Object();
            this.f47b = obj;
            this.f48c = abstractC0031b;
            this.f49d = abstractC0814d;
        }

        /* renamed from: C */
        public void m26527C(AbstractC0031b abstractC0031b) {
            synchronized (this.f46a) {
                this.f48c = abstractC0031b;
            }
        }

        /* renamed from: D */
        public void m26526D(AbstractC0814d abstractC0814d) {
            synchronized (this.f46a) {
                this.f49d = abstractC0814d;
            }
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
            Object obj2 = this.f47b;
            Object obj3 = ((Token) obj).f47b;
            if (obj2 == null) {
                return obj3 == null;
            } else if (obj3 != null) {
                return obj2.equals(obj3);
            } else {
                return false;
            }
        }

        public int hashCode() {
            Object obj = this.f47b;
            if (obj == null) {
                return 0;
            }
            return obj.hashCode();
        }

        /* renamed from: l */
        public AbstractC0031b m26525l() {
            AbstractC0031b abstractC0031b;
            synchronized (this.f46a) {
                abstractC0031b = this.f48c;
            }
            return abstractC0031b;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            if (Build.VERSION.SDK_INT >= 21) {
                parcel.writeParcelable((Parcelable) this.f47b, i);
            } else {
                parcel.writeStrongBinder((IBinder) this.f47b);
            }
        }
    }

    /* renamed from: a */
    public static void m26535a(Bundle bundle) {
        if (bundle != null) {
            bundle.setClassLoader(MediaSessionCompat.class.getClassLoader());
        }
    }

    /* renamed from: b */
    public static Bundle m26534b(Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        m26535a(bundle);
        try {
            bundle.isEmpty();
            return bundle;
        } catch (BadParcelableException unused) {
            Log.e("MediaSessionCompat", "Could not unparcel the data.");
            return null;
        }
    }
}
