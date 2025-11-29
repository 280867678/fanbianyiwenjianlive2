package com.google.android.material.datepicker;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import p006b.p028g.p037k.C1076c;

/* renamed from: com.google.android.material.datepicker.a */
/* loaded from: classes.dex */
public final class C4777a implements Parcelable {
    public static final Parcelable.Creator<C4777a> CREATOR = new C4778a();

    /* renamed from: a */
    private final C4789i f18556a;

    /* renamed from: b */
    private final C4789i f18557b;

    /* renamed from: c */
    private final AbstractC4780c f18558c;

    /* renamed from: d */
    private C4789i f18559d;

    /* renamed from: e */
    private final int f18560e;

    /* renamed from: f */
    private final int f18561f;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.material.datepicker.a$a */
    /* loaded from: classes.dex */
    public static class C4778a implements Parcelable.Creator<C4777a> {
        C4778a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public C4777a createFromParcel(Parcel parcel) {
            return new C4777a((C4789i) parcel.readParcelable(C4789i.class.getClassLoader()), (C4789i) parcel.readParcelable(C4789i.class.getClassLoader()), (AbstractC4780c) parcel.readParcelable(AbstractC4780c.class.getClassLoader()), (C4789i) parcel.readParcelable(C4789i.class.getClassLoader()), null);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public C4777a[] newArray(int i) {
            return new C4777a[i];
        }
    }

    /* renamed from: com.google.android.material.datepicker.a$b */
    /* loaded from: classes.dex */
    public static final class C4779b {

        /* renamed from: a */
        static final long f18562a = C4800p.m9680a(C4789i.m9720C(1900, 0).f18592f);

        /* renamed from: b */
        static final long f18563b = C4800p.m9680a(C4789i.m9720C(2100, 11).f18592f);

        /* renamed from: c */
        private long f18564c;

        /* renamed from: d */
        private long f18565d;

        /* renamed from: e */
        private Long f18566e;

        /* renamed from: f */
        private AbstractC4780c f18567f;

        public C4779b(C4777a c4777a) {
            this.f18564c = f18562a;
            this.f18565d = f18563b;
            this.f18567f = C4785f.m9727l(Long.MIN_VALUE);
            this.f18564c = c4777a.f18556a.f18592f;
            this.f18565d = c4777a.f18557b.f18592f;
            this.f18566e = Long.valueOf(c4777a.f18559d.f18592f);
            this.f18567f = c4777a.f18558c;
        }

        /* renamed from: a */
        public C4777a m9746a() {
            Bundle bundle = new Bundle();
            bundle.putParcelable("DEEP_COPY_VALIDATOR_KEY", this.f18567f);
            C4789i m9719D = C4789i.m9719D(this.f18564c);
            C4789i m9719D2 = C4789i.m9719D(this.f18565d);
            AbstractC4780c abstractC4780c = (AbstractC4780c) bundle.getParcelable("DEEP_COPY_VALIDATOR_KEY");
            Long l = this.f18566e;
            return new C4777a(m9719D, m9719D2, abstractC4780c, l == null ? null : C4789i.m9719D(l.longValue()), null);
        }

        /* renamed from: b */
        public C4779b m9745b(long j) {
            this.f18566e = Long.valueOf(j);
            return this;
        }
    }

    /* renamed from: com.google.android.material.datepicker.a$c */
    /* loaded from: classes.dex */
    public interface AbstractC4780c extends Parcelable {
        /* renamed from: q */
        boolean mo9726q(long j);
    }

    private C4777a(C4789i c4789i, C4789i c4789i2, AbstractC4780c abstractC4780c, C4789i c4789i3) {
        this.f18556a = c4789i;
        this.f18557b = c4789i2;
        this.f18559d = c4789i3;
        this.f18558c = abstractC4780c;
        if (c4789i3 == null || c4789i.compareTo(c4789i3) <= 0) {
            if (c4789i3 != null && c4789i3.compareTo(c4789i2) > 0) {
                throw new IllegalArgumentException("current Month cannot be after end Month");
            }
            this.f18561f = c4789i.m9711L(c4789i2) + 1;
            this.f18560e = (c4789i2.f18589c - c4789i.f18589c) + 1;
            return;
        }
        throw new IllegalArgumentException("start Month cannot be after current Month");
    }

    /* synthetic */ C4777a(C4789i c4789i, C4789i c4789i2, AbstractC4780c abstractC4780c, C4789i c4789i3, C4778a c4778a) {
        this(c4789i, c4789i2, abstractC4780c, c4789i3);
    }

    /* renamed from: F */
    public C4789i m9756F(C4789i c4789i) {
        return c4789i.compareTo(this.f18556a) < 0 ? this.f18556a : c4789i.compareTo(this.f18557b) > 0 ? this.f18557b : c4789i;
    }

    /* renamed from: G */
    public AbstractC4780c m9755G() {
        return this.f18558c;
    }

    /* renamed from: H */
    public C4789i m9754H() {
        return this.f18557b;
    }

    /* renamed from: I */
    public int m9753I() {
        return this.f18561f;
    }

    /* renamed from: J */
    public C4789i m9752J() {
        return this.f18559d;
    }

    /* renamed from: K */
    public C4789i m9751K() {
        return this.f18556a;
    }

    /* renamed from: L */
    public int m9750L() {
        return this.f18560e;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4777a)) {
            return false;
        }
        C4777a c4777a = (C4777a) obj;
        return this.f18556a.equals(c4777a.f18556a) && this.f18557b.equals(c4777a.f18557b) && C1076c.m21856a(this.f18559d, c4777a.f18559d) && this.f18558c.equals(c4777a.f18558c);
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.f18556a, this.f18557b, this.f18559d, this.f18558c});
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.f18556a, 0);
        parcel.writeParcelable(this.f18557b, 0);
        parcel.writeParcelable(this.f18559d, 0);
        parcel.writeParcelable(this.f18558c, 0);
    }
}
