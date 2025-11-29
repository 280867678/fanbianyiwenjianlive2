package tencent.p650u6;

import android.content.Context;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.accessibility.CaptioningManager;
import java.util.ArrayList;
import java.util.Locale;
import tencent.p092c9.AbstractIndexedListIterator;
import tencent.p092c9.ImmutableList;
import tencent.p092c9.RegularImmutableList;
import tencent.p774y6.C6958m0;

/* renamed from: tencent.u6.l */
/* loaded from: classes.dex */
public class TrackSelectionParameters implements Parcelable {
    public static final Parcelable.Creator<TrackSelectionParameters> CREATOR = new C5579a();

    /* renamed from: g */
    public static final TrackSelectionParameters f21192g;

    /* renamed from: a */
    public final ImmutableList<String> f21193a;

    /* renamed from: b */
    public final int f21194b;

    /* renamed from: c */
    public final ImmutableList<String> f21195c;

    /* renamed from: d */
    public final int f21196d;

    /* renamed from: e */
    public final boolean f21197e;

    /* renamed from: f */
    public final int f21198f;

    /* compiled from: TrackSelectionParameters.java */
    /* renamed from: tencent.u6.l$a */
    /* loaded from: classes.dex */
    public class C5579a implements Parcelable.Creator<TrackSelectionParameters> {
        @Override // android.os.Parcelable.Creator
        public TrackSelectionParameters createFromParcel(Parcel parcel) {
            return new TrackSelectionParameters(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public TrackSelectionParameters[] newArray(int i) {
            return new TrackSelectionParameters[i];
        }
    }

    static {
        AbstractIndexedListIterator<Object> aVar = ImmutableList.f6743b;
        ImmutableList<Object> rVar = RegularImmutableList.f6711e;
        f21192g = new TrackSelectionParameters(rVar, 0, rVar, 0, false, 0);
    }

    public TrackSelectionParameters(ImmutableList<String> rVar, int i, ImmutableList<String> rVar2, int i2, boolean z, int i3) {
        this.f21193a = rVar;
        this.f21194b = i;
        this.f21195c = rVar2;
        this.f21196d = i2;
        this.f21197e = z;
        this.f21198f = i3;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        TrackSelectionParameters lVar = (TrackSelectionParameters) obj;
        return this.f21193a.equals(lVar.f21193a) && this.f21194b == lVar.f21194b && this.f21195c.equals(lVar.f21195c) && this.f21196d == lVar.f21196d && this.f21197e == lVar.f21197e && this.f21198f == lVar.f21198f;
    }

    public int hashCode() {
        return ((((((this.f21195c.hashCode() + ((((this.f21193a.hashCode() + 31) * 31) + this.f21194b) * 31)) * 31) + this.f21196d) * 31) + (this.f21197e ? 1 : 0)) * 31) + this.f21198f;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeList(this.f21193a);
        parcel.writeInt(this.f21194b);
        parcel.writeList(this.f21195c);
        parcel.writeInt(this.f21196d);
        boolean z = this.f21197e;
        int i2 = C6958m0.f26345a;
        parcel.writeInt(z ? 1 : 0);
        parcel.writeInt(this.f21198f);
    }

    /* compiled from: TrackSelectionParameters.java */
    /* renamed from: tencent.u6.l$b */
    /* loaded from: classes.dex */
    public static class C5580b {

        /* renamed from: a */
        public ImmutableList<String> f21199a;

        /* renamed from: b */
        public int f21200b;

        /* renamed from: c */
        public ImmutableList<String> f21201c;

        /* renamed from: d */
        public int f21202d;

        /* renamed from: e */
        public boolean f21203e;

        /* renamed from: f */
        public int f21204f;

        @Deprecated
        public C5580b() {
            AbstractIndexedListIterator<Object> aVar = ImmutableList.f6743b;
            ImmutableList rVar = RegularImmutableList.f6711e;
            this.f21199a = rVar;
            this.f21200b = 0;
            this.f21201c = rVar;
            this.f21202d = 0;
            this.f21203e = false;
            this.f21204f = 0;
        }

        /* renamed from: a */
        public C5580b mo3082a(Context context) {
            CaptioningManager captioningManager;
            String str;
            int i = C6958m0.f26345a;
            if (i >= 19 && ((i >= 23 || Looper.myLooper() != null) && (captioningManager = (CaptioningManager) context.getSystemService("captioning")) != null && captioningManager.isEnabled())) {
                this.f21202d = 1088;
                Locale locale = captioningManager.getLocale();
                if (locale != null) {
                    if (i >= 21) {
                        str = locale.toLanguageTag();
                    } else {
                        str = locale.toString();
                    }
                    this.f21201c = ImmutableList.m9424v(str);
                }
            }
            return this;
        }

        public C5580b(TrackSelectionParameters lVar) {
            this.f21199a = lVar.f21193a;
            this.f21200b = lVar.f21194b;
            this.f21201c = lVar.f21195c;
            this.f21202d = lVar.f21196d;
            this.f21203e = lVar.f21197e;
            this.f21204f = lVar.f21198f;
        }
    }

    public TrackSelectionParameters(Parcel parcel) {
        ArrayList arrayList = new ArrayList();
        parcel.readList(arrayList, null);
        this.f21193a = ImmutableList.m9427r(arrayList);
        this.f21194b = parcel.readInt();
        ArrayList arrayList2 = new ArrayList();
        parcel.readList(arrayList2, null);
        this.f21195c = ImmutableList.m9427r(arrayList2);
        this.f21196d = parcel.readInt();
        int i = C6958m0.f26345a;
        this.f21197e = parcel.readInt() != 0;
        this.f21198f = parcel.readInt();
    }
}
