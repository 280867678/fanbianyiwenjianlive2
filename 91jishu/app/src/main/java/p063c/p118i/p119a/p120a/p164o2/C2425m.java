package p063c.p118i.p119a.p120a.p164o2;

import android.content.Context;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.accessibility.CaptioningManager;
import java.util.ArrayList;
import java.util.Locale;
import p063c.p118i.p119a.p120a.p165p2.C2476p0;
import p063c.p118i.p182b.p184b.AbstractC2734q;

/* renamed from: c.i.a.a.o2.m */
/* loaded from: classes.dex */
public class C2425m implements Parcelable {
    public static final Parcelable.Creator<C2425m> CREATOR = new C2426a();

    /* renamed from: a */
    public static final C2425m f10364a;
    @Deprecated

    /* renamed from: b */
    public static final C2425m f10365b;

    /* renamed from: c */
    public final AbstractC2734q<String> f10366c;

    /* renamed from: d */
    public final int f10367d;

    /* renamed from: e */
    public final AbstractC2734q<String> f10368e;

    /* renamed from: f */
    public final int f10369f;

    /* renamed from: g */
    public final boolean f10370g;

    /* renamed from: h */
    public final int f10371h;

    /* renamed from: c.i.a.a.o2.m$a */
    /* loaded from: classes.dex */
    class C2426a implements Parcelable.Creator<C2425m> {
        C2426a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public C2425m createFromParcel(Parcel parcel) {
            return new C2425m(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public C2425m[] newArray(int i) {
            return new C2425m[i];
        }
    }

    /* renamed from: c.i.a.a.o2.m$b */
    /* loaded from: classes.dex */
    public static class C2427b {

        /* renamed from: a */
        AbstractC2734q<String> f10372a;

        /* renamed from: b */
        int f10373b;

        /* renamed from: c */
        AbstractC2734q<String> f10374c;

        /* renamed from: d */
        int f10375d;

        /* renamed from: e */
        boolean f10376e;

        /* renamed from: f */
        int f10377f;

        @Deprecated
        public C2427b() {
            this.f10372a = AbstractC2734q.m16199p();
            this.f10373b = 0;
            this.f10374c = AbstractC2734q.m16199p();
            this.f10375d = 0;
            this.f10376e = false;
            this.f10377f = 0;
        }

        public C2427b(Context context) {
            this();
            mo17660b(context);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public C2427b(C2425m c2425m) {
            this.f10372a = c2425m.f10366c;
            this.f10373b = c2425m.f10367d;
            this.f10374c = c2425m.f10368e;
            this.f10375d = c2425m.f10369f;
            this.f10376e = c2425m.f10370g;
            this.f10377f = c2425m.f10371h;
        }

        /* renamed from: c */
        private void m17659c(Context context) {
            CaptioningManager captioningManager;
            if ((C2476p0.f10472a >= 23 || Looper.myLooper() != null) && (captioningManager = (CaptioningManager) context.getSystemService("captioning")) != null && captioningManager.isEnabled()) {
                this.f10375d = 1088;
                Locale locale = captioningManager.getLocale();
                if (locale == null) {
                    return;
                }
                this.f10374c = AbstractC2734q.m16198q(C2476p0.m17419S(locale));
            }
        }

        /* renamed from: a */
        public C2425m mo17661a() {
            return new C2425m(this.f10372a, this.f10373b, this.f10374c, this.f10375d, this.f10376e, this.f10377f);
        }

        /* renamed from: b */
        public C2427b mo17660b(Context context) {
            if (C2476p0.f10472a >= 19) {
                m17659c(context);
            }
            return this;
        }
    }

    static {
        C2425m mo17661a = new C2427b().mo17661a();
        f10364a = mo17661a;
        f10365b = mo17661a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C2425m(Parcel parcel) {
        ArrayList arrayList = new ArrayList();
        parcel.readList(arrayList, null);
        this.f10366c = AbstractC2734q.m16202m(arrayList);
        this.f10367d = parcel.readInt();
        ArrayList arrayList2 = new ArrayList();
        parcel.readList(arrayList2, null);
        this.f10368e = AbstractC2734q.m16202m(arrayList2);
        this.f10369f = parcel.readInt();
        this.f10370g = C2476p0.m17442G0(parcel);
        this.f10371h = parcel.readInt();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C2425m(AbstractC2734q<String> abstractC2734q, int i, AbstractC2734q<String> abstractC2734q2, int i2, boolean z, int i3) {
        this.f10366c = abstractC2734q;
        this.f10367d = i;
        this.f10368e = abstractC2734q2;
        this.f10369f = i2;
        this.f10370g = z;
        this.f10371h = i3;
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
        C2425m c2425m = (C2425m) obj;
        return this.f10366c.equals(c2425m.f10366c) && this.f10367d == c2425m.f10367d && this.f10368e.equals(c2425m.f10368e) && this.f10369f == c2425m.f10369f && this.f10370g == c2425m.f10370g && this.f10371h == c2425m.f10371h;
    }

    public int hashCode() {
        return ((((((((((this.f10366c.hashCode() + 31) * 31) + this.f10367d) * 31) + this.f10368e.hashCode()) * 31) + this.f10369f) * 31) + (this.f10370g ? 1 : 0)) * 31) + this.f10371h;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeList(this.f10366c);
        parcel.writeInt(this.f10367d);
        parcel.writeList(this.f10368e);
        parcel.writeInt(this.f10369f);
        C2476p0.m17404Z0(parcel, this.f10370g);
        parcel.writeInt(this.f10371h);
    }
}
