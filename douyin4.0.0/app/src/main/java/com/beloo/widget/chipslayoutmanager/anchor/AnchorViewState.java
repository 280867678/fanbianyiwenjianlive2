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
    private Integer f11761a;

    /* renamed from: b */
    private Rect f11762b;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    private AnchorViewState() {
        this.f11761a = 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static AnchorViewState m32241a() {
        return new AnchorViewState();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public AnchorViewState(int i, @NonNull Rect rect) {
        this.f11761a = 0;
        this.f11761a = Integer.valueOf(i);
        this.f11762b = rect;
    }

    /* renamed from: b */
    public boolean m32238b() {
        return this.f11762b == null;
    }

    /* renamed from: c */
    public Integer m32237c() {
        return this.f11761a;
    }

    /* renamed from: a */
    public void m32239a(Integer num) {
        this.f11761a = num;
    }

    /* renamed from: d */
    public Rect m32236d() {
        return this.f11762b;
    }

    /* renamed from: a */
    public void m32240a(Rect rect) {
        this.f11762b = rect;
    }

    /* renamed from: e */
    public boolean m32235e() {
        return m32237c().intValue() == -1;
    }

    private AnchorViewState(Parcel parcel) {
        this.f11761a = 0;
        int readInt = parcel.readInt();
        this.f11761a = readInt == -1 ? null : Integer.valueOf(readInt);
        this.f11762b = (Rect) parcel.readParcelable(AnchorViewState.class.getClassLoader());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        Integer num = this.f11761a;
        parcel.writeInt(num == null ? -1 : num.intValue());
        parcel.writeParcelable(this.f11762b, 0);
    }

    public String toString() {
        return String.format(Locale.getDefault(), "AnchorState. Position = %d, Rect = %s", this.f11761a, String.valueOf(this.f11762b));
    }
}
