package com.google.android.material.datepicker;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import p006b.p028g.p037k.C1084c;

/* renamed from: com.google.android.material.datepicker.a */
/* loaded from: classes.dex */
public final class C4850a implements Parcelable {
    public static final Parcelable.Creator<C4850a> CREATOR = new C4851a();

    /* renamed from: a */
    private final C4862i f18729a;

    /* renamed from: b */
    private final C4862i f18730b;

    /* renamed from: c */
    private final AbstractC4853c f18731c;

    /* renamed from: d */
    private C4862i f18732d;

    /* renamed from: e */
    private final int f18733e;

    /* renamed from: f */
    private final int f18734f;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.datepicker.a$a */
    /* loaded from: classes.dex */
    public static class C4851a implements Parcelable.Creator<C4850a> {
        C4851a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public C4850a createFromParcel(Parcel parcel) {
            return new C4850a((C4862i) parcel.readParcelable(C4862i.class.getClassLoader()), (C4862i) parcel.readParcelable(C4862i.class.getClassLoader()), (AbstractC4853c) parcel.readParcelable(AbstractC4853c.class.getClassLoader()), (C4862i) parcel.readParcelable(C4862i.class.getClassLoader()), null);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public C4850a[] newArray(int i) {
            return new C4850a[i];
        }
    }

    /* renamed from: com.google.android.material.datepicker.a$b */
    /* loaded from: classes.dex */
    public static final class C4852b {

        /* renamed from: a */
        static final long f18735a = C4873p.m10590a(C4862i.m10630C(1900, 0).f18765f);

        /* renamed from: b */
        static final long f18736b = C4873p.m10590a(C4862i.m10630C(2100, 11).f18765f);

        /* renamed from: c */
        private long f18737c;

        /* renamed from: d */
        private long f18738d;

        /* renamed from: e */
        private Long f18739e;

        /* renamed from: f */
        private AbstractC4853c f18740f;

        public C4852b(C4850a c4850a) {
            this.f18737c = f18735a;
            this.f18738d = f18736b;
            this.f18740f = C4858f.m10637n(Long.MIN_VALUE);
            this.f18737c = c4850a.f18729a.f18765f;
            this.f18738d = c4850a.f18730b.f18765f;
            this.f18739e = Long.valueOf(c4850a.f18732d.f18765f);
            this.f18740f = c4850a.f18731c;
        }

        /* renamed from: a */
        public C4850a m10656a() {
            Bundle bundle = new Bundle();
            bundle.putParcelable("DEEP_COPY_VALIDATOR_KEY", this.f18740f);
            C4862i m10629D = C4862i.m10629D(this.f18737c);
            C4862i m10629D2 = C4862i.m10629D(this.f18738d);
            AbstractC4853c abstractC4853c = (AbstractC4853c) bundle.getParcelable("DEEP_COPY_VALIDATOR_KEY");
            Long l = this.f18739e;
            return new C4850a(m10629D, m10629D2, abstractC4853c, l == null ? null : C4862i.m10629D(l.longValue()), null);
        }

        /* renamed from: b */
        public C4852b m10655b(long j) {
            this.f18739e = Long.valueOf(j);
            return this;
        }
    }

    /* renamed from: com.google.android.material.datepicker.a$c */
    /* loaded from: classes.dex */
    public interface AbstractC4853c extends Parcelable {
        /* renamed from: q */
        boolean mo10636q(long j);
    }

    private C4850a(C4862i c4862i, C4862i c4862i2, AbstractC4853c abstractC4853c, C4862i c4862i3) {
        this.f18729a = c4862i;
        this.f18730b = c4862i2;
        this.f18732d = c4862i3;
        this.f18731c = abstractC4853c;
        if (c4862i3 == null || c4862i.compareTo(c4862i3) <= 0) {
            if (c4862i3 != null && c4862i3.compareTo(c4862i2) > 0) {
                throw new IllegalArgumentException("current Month cannot be after end Month");
            }
            this.f18734f = c4862i.m10621L(c4862i2) + 1;
            this.f18733e = (c4862i2.f18762c - c4862i.f18762c) + 1;
            return;
        }
        throw new IllegalArgumentException("start Month cannot be after current Month");
    }

    /* synthetic */ C4850a(C4862i c4862i, C4862i c4862i2, AbstractC4853c abstractC4853c, C4862i c4862i3, C4851a c4851a) {
        this(c4862i, c4862i2, abstractC4853c, c4862i3);
    }

    /* renamed from: F */
    public C4862i m10666F(C4862i c4862i) {
        return c4862i.compareTo(this.f18729a) < 0 ? this.f18729a : c4862i.compareTo(this.f18730b) > 0 ? this.f18730b : c4862i;
    }

    /* renamed from: G */
    public AbstractC4853c m10665G() {
        return this.f18731c;
    }

    /* renamed from: H */
    public C4862i m10664H() {
        return this.f18730b;
    }

    /* renamed from: I */
    public int m10663I() {
        return this.f18734f;
    }

    /* renamed from: J */
    public C4862i m10662J() {
        return this.f18732d;
    }

    /* renamed from: K */
    public C4862i m10661K() {
        return this.f18729a;
    }

    /* renamed from: L */
    public int m10660L() {
        return this.f18733e;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4850a)) {
            return false;
        }
        C4850a c4850a = (C4850a) obj;
        return this.f18729a.equals(c4850a.f18729a) && this.f18730b.equals(c4850a.f18730b) && C1084c.m22901a(this.f18732d, c4850a.f18732d) && this.f18731c.equals(c4850a.f18731c);
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.f18729a, this.f18730b, this.f18732d, this.f18731c});
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.f18729a, 0);
        parcel.writeParcelable(this.f18730b, 0);
        parcel.writeParcelable(this.f18732d, 0);
        parcel.writeParcelable(this.f18731c, 0);
    }
}
