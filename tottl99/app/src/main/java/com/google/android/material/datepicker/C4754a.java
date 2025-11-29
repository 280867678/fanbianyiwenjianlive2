package com.google.android.material.datepicker;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import p006b.p028g.p037k.C1058c;

/* renamed from: com.google.android.material.datepicker.a */
/* loaded from: classes.dex */
public final class C4754a implements Parcelable {
    public static final Parcelable.Creator<C4754a> CREATOR = new C4755a();

    /* renamed from: a */
    private final C4766i f18543a;

    /* renamed from: b */
    private final C4766i f18544b;

    /* renamed from: c */
    private final AbstractC4757c f18545c;

    /* renamed from: d */
    private C4766i f18546d;

    /* renamed from: e */
    private final int f18547e;

    /* renamed from: f */
    private final int f18548f;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.datepicker.a$a */
    /* loaded from: classes.dex */
    public static class C4755a implements Parcelable.Creator<C4754a> {
        C4755a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public C4754a createFromParcel(Parcel parcel) {
            return new C4754a((C4766i) parcel.readParcelable(C4766i.class.getClassLoader()), (C4766i) parcel.readParcelable(C4766i.class.getClassLoader()), (AbstractC4757c) parcel.readParcelable(AbstractC4757c.class.getClassLoader()), (C4766i) parcel.readParcelable(C4766i.class.getClassLoader()), null);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public C4754a[] newArray(int i) {
            return new C4754a[i];
        }
    }

    /* renamed from: com.google.android.material.datepicker.a$b */
    /* loaded from: classes.dex */
    public static final class C4756b {

        /* renamed from: a */
        static final long f18549a = C4777p.m21281a(C4766i.m21240C(1900, 0).f18579f);

        /* renamed from: b */
        static final long f18550b = C4777p.m21281a(C4766i.m21240C(2100, 11).f18579f);

        /* renamed from: c */
        private long f18551c;

        /* renamed from: d */
        private long f18552d;

        /* renamed from: e */
        private Long f18553e;

        /* renamed from: f */
        private AbstractC4757c f18554f;

        public C4756b(C4754a c4754a) {
            this.f18551c = f18549a;
            this.f18552d = f18550b;
            this.f18554f = C4762f.m21233l(Long.MIN_VALUE);
            this.f18551c = c4754a.f18543a.f18579f;
            this.f18552d = c4754a.f18544b.f18579f;
            this.f18553e = Long.valueOf(c4754a.f18546d.f18579f);
            this.f18554f = c4754a.f18545c;
        }

        /* renamed from: a */
        public C4754a mo17089a() {
            Bundle bundle = new Bundle();
            bundle.putParcelable("DEEP_COPY_VALIDATOR_KEY", this.f18554f);
            C4766i m21241D = C4766i.m21241D(this.f18551c);
            C4766i m21241D2 = C4766i.m21241D(this.f18552d);
            AbstractC4757c abstractC4757c = (AbstractC4757c) bundle.getParcelable("DEEP_COPY_VALIDATOR_KEY");
            Long l = this.f18553e;
            return new C4754a(m21241D, m21241D2, abstractC4757c, l == null ? null : C4766i.m21241D(l.longValue()), null);
        }

        /* renamed from: b */
        public C4756b mo17090b(long j) {
            this.f18553e = Long.valueOf(j);
            return this;
        }
    }

    /* renamed from: com.google.android.material.datepicker.a$c */
    /* loaded from: classes.dex */
    public interface AbstractC4757c extends Parcelable {
        /* renamed from: q */
        boolean mo17091q(long j);
    }

    private C4754a(C4766i c4766i, C4766i c4766i2, AbstractC4757c abstractC4757c, C4766i c4766i3) {
        this.f18543a = c4766i;
        this.f18544b = c4766i2;
        this.f18546d = c4766i3;
        this.f18545c = abstractC4757c;
        if (c4766i3 == null || c4766i.compareTo(c4766i3) <= 0) {
            if (c4766i3 != null && c4766i3.compareTo(c4766i2) > 0) {
                throw new IllegalArgumentException("current Month cannot be after end Month");
            }
            this.f18548f = c4766i.mo17123L(c4766i2) + 1;
            this.f18547e = (c4766i2.f18576c - c4766i.f18576c) + 1;
            return;
        }
        throw new IllegalArgumentException("start Month cannot be after current Month");
    }

    /* synthetic */ C4754a(C4766i c4766i, C4766i c4766i2, AbstractC4757c abstractC4757c, C4766i c4766i3, C4755a c4755a) {
        this(c4766i, c4766i2, abstractC4757c, c4766i3);
    }

    /* renamed from: F */
    public C4766i mo17074F(C4766i c4766i) {
        return c4766i.compareTo(this.f18543a) < 0 ? this.f18543a : c4766i.compareTo(this.f18544b) > 0 ? this.f18544b : c4766i;
    }

    /* renamed from: G */
    public AbstractC4757c mo17075G() {
        return this.f18545c;
    }

    /* renamed from: H */
    public C4766i mo17076H() {
        return this.f18544b;
    }

    /* renamed from: I */
    public int mo17077I() {
        return this.f18548f;
    }

    /* renamed from: J */
    public C4766i mo17078J() {
        return this.f18546d;
    }

    /* renamed from: K */
    public C4766i mo17079K() {
        return this.f18543a;
    }

    /* renamed from: L */
    public int mo17080L() {
        return this.f18547e;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4754a)) {
            return false;
        }
        C4754a c4754a = (C4754a) obj;
        return this.f18543a.equals(c4754a.f18543a) && this.f18544b.equals(c4754a.f18544b) && C1058c.m5954a(this.f18546d, c4754a.f18546d) && this.f18545c.equals(c4754a.f18545c);
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.f18543a, this.f18544b, this.f18546d, this.f18545c});
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.f18543a, 0);
        parcel.writeParcelable(this.f18544b, 0);
        parcel.writeParcelable(this.f18546d, 0);
        parcel.writeParcelable(this.f18545c, 0);
    }
}
