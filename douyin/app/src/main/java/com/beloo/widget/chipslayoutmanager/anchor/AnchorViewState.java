package com.beloo.widget.chipslayoutmanager.anchor;

import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import java.util.Locale;

/* loaded from: classes.dex */
public class AnchorViewState implements Parcelable {
    public static final Parcelable.Creator<AnchorViewState> CREATOR = new a();
    private Integer o0;
    private Rect p0;

    /* loaded from: classes.dex */
    static class a implements Parcelable.Creator<AnchorViewState> {
        a() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AnchorViewState createFromParcel(Parcel parcel) {
            return new AnchorViewState(parcel, (a) null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AnchorViewState[] newArray(int i) {
            return new AnchorViewState[i];
        }
    }

    /* synthetic */ AnchorViewState(Parcel parcel, a aVar) {
        this(parcel);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static AnchorViewState e() {
        return new AnchorViewState();
    }

    public void a(Integer num) {
        this.o0 = num;
    }

    public Integer b() {
        return this.o0;
    }

    public boolean c() {
        return this.p0 == null;
    }

    public boolean d() {
        return b().intValue() == -1;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return String.format(Locale.getDefault(), "AnchorState. Position = %d, Rect = %s", this.o0, String.valueOf(this.p0));
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        Integer num = this.o0;
        parcel.writeInt(num == null ? -1 : num.intValue());
        parcel.writeParcelable(this.p0, 0);
    }

    private AnchorViewState() {
        this.o0 = 0;
    }

    public Rect a() {
        return this.p0;
    }

    public void a(Rect rect) {
        this.p0 = rect;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public AnchorViewState(int i, @NonNull Rect rect) {
        this.o0 = 0;
        this.o0 = Integer.valueOf(i);
        this.p0 = rect;
    }

    private AnchorViewState(Parcel parcel) {
        this.o0 = 0;
        int readInt = parcel.readInt();
        this.o0 = readInt == -1 ? null : Integer.valueOf(readInt);
        this.p0 = (Rect) parcel.readParcelable(AnchorViewState.class.getClassLoader());
    }
}
