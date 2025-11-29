package com.beloo.widget.chipslayoutmanager.anchor;

import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import java.util.Locale;

/* loaded from: classes.dex */
public class AnchorViewState implements Parcelable {
    public static final Parcelable.Creator<AnchorViewState> CREATOR = new Parcelable.Creator<AnchorViewState>() { // from class: com.beloo.widget.chipslayoutmanager.anchor.AnchorViewState.1
        /* renamed from: a */
        public AnchorViewState createFromParcel(Parcel parcel) {
            return new AnchorViewState(parcel);
        }

        /* renamed from: a */
        public AnchorViewState[] newArray(int i) {
            return new AnchorViewState[i];
        }
    };

    /* renamed from: a */
    private Integer f10231a;

    /* renamed from: b */
    private Rect f10232b;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    private AnchorViewState() {
        this.f10231a = 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static AnchorViewState m28393a() {
        return new AnchorViewState();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public AnchorViewState(int i, @NonNull Rect rect) {
        this.f10231a = 0;
        this.f10231a = Integer.valueOf(i);
        this.f10232b = rect;
    }

    /* renamed from: b */
    public boolean m28390b() {
        return this.f10232b == null;
    }

    /* renamed from: c */
    public Integer m28389c() {
        return this.f10231a;
    }

    /* renamed from: a */
    public void m28391a(Integer num) {
        this.f10231a = num;
    }

    /* renamed from: d */
    public Rect m28388d() {
        return this.f10232b;
    }

    /* renamed from: a */
    public void m28392a(Rect rect) {
        this.f10232b = rect;
    }

    /* renamed from: e */
    public boolean m28387e() {
        return m28389c().intValue() == -1;
    }

    private AnchorViewState(Parcel parcel) {
        this.f10231a = 0;
        int readInt = parcel.readInt();
        this.f10231a = readInt == -1 ? null : Integer.valueOf(readInt);
        this.f10232b = (Rect) parcel.readParcelable(AnchorViewState.class.getClassLoader());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        Integer num = this.f10231a;
        parcel.writeInt(num == null ? -1 : num.intValue());
        parcel.writeParcelable(this.f10232b, 0);
    }

    public String toString() {
        return String.format(Locale.getDefault(), "AnchorState. Position = %d, Rect = %s", this.f10231a, String.valueOf(this.f10232b));
    }
}
