package p063c.p118i.p119a.p120a.p164o2;

import android.content.Context;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.accessibility.CaptioningManager;
import java.util.ArrayList;
import java.util.Locale;
import p063c.p118i.p119a.p120a.p165p2.C2458p0;
import p063c.p118i.p182b.p184b.AbstractC2716q;

/* renamed from: c.i.a.a.o2.m */
/* loaded from: classes.dex */
public class C2407m implements Parcelable {
    public static final Parcelable.Creator<C2407m> CREATOR = new C2408a();

    /* renamed from: a */
    public static final C2407m f10358a;
    @Deprecated

    /* renamed from: b */
    public static final C2407m f10359b;

    /* renamed from: c */
    public final AbstractC2716q<String> f10360c;

    /* renamed from: d */
    public final int f10361d;

    /* renamed from: e */
    public final AbstractC2716q<String> f10362e;

    /* renamed from: f */
    public final int f10363f;

    /* renamed from: g */
    public final boolean f10364g;

    /* renamed from: h */
    public final int f10365h;

    /* renamed from: c.i.a.a.o2.m$a */
    /* loaded from: classes.dex */
    class C2408a implements Parcelable.Creator<C2407m> {
        C2408a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public C2407m createFromParcel(Parcel parcel) {
            return new C2407m(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public C2407m[] newArray(int i) {
            return new C2407m[i];
        }
    }

    /* renamed from: c.i.a.a.o2.m$b */
    /* loaded from: classes.dex */
    public static class C2409b {

        /* renamed from: a */
        AbstractC2716q<String> f10366a;

        /* renamed from: b */
        int f10367b;

        /* renamed from: c */
        AbstractC2716q<String> f10368c;

        /* renamed from: d */
        int f10369d;

        /* renamed from: e */
        boolean f10370e;

        /* renamed from: f */
        int f10371f;

        @Deprecated
        public C2409b() {
            this.f10366a = AbstractC2716q.m13328p();
            this.f10367b = 0;
            this.f10368c = AbstractC2716q.m13328p();
            this.f10369d = 0;
            this.f10370e = false;
            this.f10371f = 0;
        }

        public C2409b(Context context) {
            this();
            mo8784b(context);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public C2409b(C2407m c2407m) {
            this.f10366a = c2407m.f10360c;
            this.f10367b = c2407m.f10361d;
            this.f10368c = c2407m.f10362e;
            this.f10369d = c2407m.f10363f;
            this.f10370e = c2407m.f10364g;
            this.f10371f = c2407m.f10365h;
        }

        /* renamed from: c */
        private void m11663c(Context context) {
            CaptioningManager captioningManager;
            if ((C2458p0.f10466a >= 23 || Looper.myLooper() != null) && (captioningManager = (CaptioningManager) context.getSystemService("captioning")) != null && captioningManager.isEnabled()) {
                this.f10369d = 1088;
                Locale locale = captioningManager.getLocale();
                if (locale == null) {
                    return;
                }
                this.f10368c = AbstractC2716q.m13329q(C2458p0.m11930S(locale));
            }
        }

        /* renamed from: a */
        public C2407m mo8783a() {
            return new C2407m(this.f10366a, this.f10367b, this.f10368c, this.f10369d, this.f10370e, this.f10371f);
        }

        /* renamed from: b */
        public C2409b mo8784b(Context context) {
            if (C2458p0.f10466a >= 19) {
                m11663c(context);
            }
            return this;
        }
    }

    static {
        C2407m mo8783a = new C2409b().mo8783a();
        f10358a = mo8783a;
        f10359b = mo8783a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C2407m(Parcel parcel) {
        ArrayList arrayList = new ArrayList();
        parcel.readList(arrayList, null);
        this.f10360c = AbstractC2716q.m13327m(arrayList);
        this.f10361d = parcel.readInt();
        ArrayList arrayList2 = new ArrayList();
        parcel.readList(arrayList2, null);
        this.f10362e = AbstractC2716q.m13327m(arrayList2);
        this.f10363f = parcel.readInt();
        this.f10364g = C2458p0.m11907G0(parcel);
        this.f10365h = parcel.readInt();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C2407m(AbstractC2716q<String> abstractC2716q, int i, AbstractC2716q<String> abstractC2716q2, int i2, boolean z, int i3) {
        this.f10360c = abstractC2716q;
        this.f10361d = i;
        this.f10362e = abstractC2716q2;
        this.f10363f = i2;
        this.f10364g = z;
        this.f10365h = i3;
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
        C2407m c2407m = (C2407m) obj;
        return this.f10360c.equals(c2407m.f10360c) && this.f10361d == c2407m.f10361d && this.f10362e.equals(c2407m.f10362e) && this.f10363f == c2407m.f10363f && this.f10364g == c2407m.f10364g && this.f10365h == c2407m.f10365h;
    }

    public int hashCode() {
        return ((((((((((this.f10360c.hashCode() + 31) * 31) + this.f10361d) * 31) + this.f10362e.hashCode()) * 31) + this.f10363f) * 31) + (this.f10364g ? 1 : 0)) * 31) + this.f10365h;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeList(this.f10360c);
        parcel.writeInt(this.f10361d);
        parcel.writeList(this.f10362e);
        parcel.writeInt(this.f10363f);
        C2458p0.m11945Z0(parcel, this.f10364g);
        parcel.writeInt(this.f10365h);
    }
}
