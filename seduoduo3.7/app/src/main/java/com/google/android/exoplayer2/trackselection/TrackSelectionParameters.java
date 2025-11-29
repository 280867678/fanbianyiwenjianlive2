package com.google.android.exoplayer2.trackselection;

import android.content.Context;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.accessibility.CaptioningManager;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.Util;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Locale;

/* loaded from: classes.dex */
public class TrackSelectionParameters implements Parcelable {

    /* renamed from: c */
    public final ImmutableList<String> f18567c;

    /* renamed from: d */
    public final int f18568d;

    /* renamed from: e */
    public final ImmutableList<String> f18569e;

    /* renamed from: f */
    public final int f18570f;

    /* renamed from: g */
    public final boolean f18571g;

    /* renamed from: h */
    public final int f18572h;

    /* renamed from: a */
    public static final TrackSelectionParameters f18565a = new Builder().mo26505a();
    @Deprecated

    /* renamed from: b */
    public static final TrackSelectionParameters f18566b = f18565a;
    public static final Parcelable.Creator<TrackSelectionParameters> CREATOR = new Parcelable.Creator<TrackSelectionParameters>() { // from class: com.google.android.exoplayer2.trackselection.TrackSelectionParameters.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public TrackSelectionParameters createFromParcel(Parcel parcel) {
            return new TrackSelectionParameters(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public TrackSelectionParameters[] newArray(int i) {
            return new TrackSelectionParameters[i];
        }
    };

    public TrackSelectionParameters(ImmutableList<String> immutableList, int i, ImmutableList<String> immutableList2, int i2, boolean z, int i3) {
        this.f18567c = immutableList;
        this.f18568d = i;
        this.f18569e = immutableList2;
        this.f18570f = i2;
        this.f18571g = z;
        this.f18572h = i3;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        TrackSelectionParameters trackSelectionParameters = (TrackSelectionParameters) obj;
        return this.f18567c.equals(trackSelectionParameters.f18567c) && this.f18568d == trackSelectionParameters.f18568d && this.f18569e.equals(trackSelectionParameters.f18569e) && this.f18570f == trackSelectionParameters.f18570f && this.f18571g == trackSelectionParameters.f18571g && this.f18572h == trackSelectionParameters.f18572h;
    }

    public int hashCode() {
        return ((((((((((this.f18567c.hashCode() + 31) * 31) + this.f18568d) * 31) + this.f18569e.hashCode()) * 31) + this.f18570f) * 31) + (this.f18571g ? 1 : 0)) * 31) + this.f18572h;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeList(this.f18567c);
        parcel.writeInt(this.f18568d);
        parcel.writeList(this.f18569e);
        parcel.writeInt(this.f18570f);
        Util.m25344a(parcel, this.f18571g);
        parcel.writeInt(this.f18572h);
    }

    /* loaded from: classes.dex */
    public static class Builder {

        /* renamed from: a */
        public ImmutableList<String> f18573a;

        /* renamed from: b */
        public int f18574b;

        /* renamed from: c */
        public ImmutableList<String> f18575c;

        /* renamed from: d */
        public int f18576d;

        /* renamed from: e */
        public boolean f18577e;

        /* renamed from: f */
        public int f18578f;

        public Builder(Context context) {
            this();
            mo26504a(context);
        }

        /* renamed from: a */
        public Builder mo26504a(Context context) {
            if (Util.f19577a >= 19) {
                m26503b(context);
            }
            return this;
        }

        /* renamed from: b */
        public final void m26503b(Context context) {
            CaptioningManager captioningManager;
            if ((Util.f19577a >= 23 || Looper.myLooper() != null) && (captioningManager = (CaptioningManager) context.getSystemService("captioning")) != null && captioningManager.isEnabled()) {
                this.f18576d = 1088;
                Locale locale = captioningManager.getLocale();
                if (locale != null) {
                    this.f18575c = ImmutableList.m18417b(Util.m25321a(locale));
                }
            }
        }

        @Deprecated
        public Builder() {
            this.f18573a = ImmutableList.m18412o();
            this.f18574b = 0;
            this.f18575c = ImmutableList.m18412o();
            this.f18576d = 0;
            this.f18577e = false;
            this.f18578f = 0;
        }

        /* renamed from: a */
        public TrackSelectionParameters mo26505a() {
            return new TrackSelectionParameters(this.f18573a, this.f18574b, this.f18575c, this.f18576d, this.f18577e, this.f18578f);
        }

        public Builder(TrackSelectionParameters trackSelectionParameters) {
            this.f18573a = trackSelectionParameters.f18567c;
            this.f18574b = trackSelectionParameters.f18568d;
            this.f18575c = trackSelectionParameters.f18569e;
            this.f18576d = trackSelectionParameters.f18570f;
            this.f18577e = trackSelectionParameters.f18571g;
            this.f18578f = trackSelectionParameters.f18572h;
        }
    }

    public TrackSelectionParameters(Parcel parcel) {
        ArrayList arrayList = new ArrayList();
        parcel.readList(arrayList, null);
        this.f18567c = ImmutableList.m18421a((Collection) arrayList);
        this.f18568d = parcel.readInt();
        ArrayList arrayList2 = new ArrayList();
        parcel.readList(arrayList2, null);
        this.f18569e = ImmutableList.m18421a((Collection) arrayList2);
        this.f18570f = parcel.readInt();
        this.f18571g = Util.m25345a(parcel);
        this.f18572h = parcel.readInt();
    }
}
