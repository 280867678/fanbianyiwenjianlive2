package p063c.p120j.p121a.p122a.p166o2;

import android.content.Context;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.accessibility.CaptioningManager;
import java.util.ArrayList;
import java.util.Locale;
import p063c.p120j.p121a.p122a.p167p2.C2500p0;
import p063c.p120j.p184b.p186b.AbstractC2758q;

/* renamed from: c.j.a.a.o2.m */
/* loaded from: classes.dex */
public class C2449m implements Parcelable {
    public static final Parcelable.Creator<C2449m> CREATOR = new C2450a();

    /* renamed from: a */
    public static final C2449m f10392a;
    @Deprecated

    /* renamed from: b */
    public static final C2449m f10393b;

    /* renamed from: c */
    public final AbstractC2758q<String> f10394c;

    /* renamed from: d */
    public final int f10395d;

    /* renamed from: e */
    public final AbstractC2758q<String> f10396e;

    /* renamed from: f */
    public final int f10397f;

    /* renamed from: g */
    public final boolean f10398g;

    /* renamed from: h */
    public final int f10399h;

    /* renamed from: c.j.a.a.o2.m$a */
    /* loaded from: classes.dex */
    class C2450a implements Parcelable.Creator<C2449m> {
        C2450a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public C2449m createFromParcel(Parcel parcel) {
            return new C2449m(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public C2449m[] newArray(int i) {
            return new C2449m[i];
        }
    }

    /* renamed from: c.j.a.a.o2.m$b */
    /* loaded from: classes.dex */
    public static class C2451b {

        /* renamed from: a */
        AbstractC2758q<String> f10400a;

        /* renamed from: b */
        int f10401b;

        /* renamed from: c */
        AbstractC2758q<String> f10402c;

        /* renamed from: d */
        int f10403d;

        /* renamed from: e */
        boolean f10404e;

        /* renamed from: f */
        int f10405f;

        @Deprecated
        public C2451b() {
            this.f10400a = AbstractC2758q.m17206p();
            this.f10401b = 0;
            this.f10402c = AbstractC2758q.m17206p();
            this.f10403d = 0;
            this.f10404e = false;
            this.f10405f = 0;
        }

        public C2451b(Context context) {
            this();
            mo18667b(context);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public C2451b(C2449m c2449m) {
            this.f10400a = c2449m.f10394c;
            this.f10401b = c2449m.f10395d;
            this.f10402c = c2449m.f10396e;
            this.f10403d = c2449m.f10397f;
            this.f10404e = c2449m.f10398g;
            this.f10405f = c2449m.f10399h;
        }

        /* renamed from: c */
        private void m18666c(Context context) {
            CaptioningManager captioningManager;
            if ((C2500p0.f10500a >= 23 || Looper.myLooper() != null) && (captioningManager = (CaptioningManager) context.getSystemService("captioning")) != null && captioningManager.isEnabled()) {
                this.f10403d = 1088;
                Locale locale = captioningManager.getLocale();
                if (locale == null) {
                    return;
                }
                this.f10402c = AbstractC2758q.m17205q(C2500p0.m18426S(locale));
            }
        }

        /* renamed from: a */
        public C2449m mo18668a() {
            return new C2449m(this.f10400a, this.f10401b, this.f10402c, this.f10403d, this.f10404e, this.f10405f);
        }

        /* renamed from: b */
        public C2451b mo18667b(Context context) {
            if (C2500p0.f10500a >= 19) {
                m18666c(context);
            }
            return this;
        }
    }

    static {
        C2449m mo18668a = new C2451b().mo18668a();
        f10392a = mo18668a;
        f10393b = mo18668a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C2449m(Parcel parcel) {
        ArrayList arrayList = new ArrayList();
        parcel.readList(arrayList, null);
        this.f10394c = AbstractC2758q.m17209m(arrayList);
        this.f10395d = parcel.readInt();
        ArrayList arrayList2 = new ArrayList();
        parcel.readList(arrayList2, null);
        this.f10396e = AbstractC2758q.m17209m(arrayList2);
        this.f10397f = parcel.readInt();
        this.f10398g = C2500p0.m18449G0(parcel);
        this.f10399h = parcel.readInt();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C2449m(AbstractC2758q<String> abstractC2758q, int i, AbstractC2758q<String> abstractC2758q2, int i2, boolean z, int i3) {
        this.f10394c = abstractC2758q;
        this.f10395d = i;
        this.f10396e = abstractC2758q2;
        this.f10397f = i2;
        this.f10398g = z;
        this.f10399h = i3;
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
        C2449m c2449m = (C2449m) obj;
        return this.f10394c.equals(c2449m.f10394c) && this.f10395d == c2449m.f10395d && this.f10396e.equals(c2449m.f10396e) && this.f10397f == c2449m.f10397f && this.f10398g == c2449m.f10398g && this.f10399h == c2449m.f10399h;
    }

    public int hashCode() {
        return ((((((((((this.f10394c.hashCode() + 31) * 31) + this.f10395d) * 31) + this.f10396e.hashCode()) * 31) + this.f10397f) * 31) + (this.f10398g ? 1 : 0)) * 31) + this.f10399h;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeList(this.f10394c);
        parcel.writeInt(this.f10395d);
        parcel.writeList(this.f10396e);
        parcel.writeInt(this.f10397f);
        C2500p0.m18411Z0(parcel, this.f10398g);
        parcel.writeInt(this.f10399h);
    }
}
