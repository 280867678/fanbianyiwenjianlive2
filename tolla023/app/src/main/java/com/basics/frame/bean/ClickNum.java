package com.basics.frame.bean;

import android.os.Parcel;
import android.os.Parcelable;
import p426f.p440x.p442c.C7603l;

/* loaded from: classes.dex */
public final class ClickNum implements Parcelable {
    public static final Parcelable.Creator<ClickNum> CREATOR = new Creator();
    private int comment;
    private int like;

    /* loaded from: classes.dex */
    public static final class Creator implements Parcelable.Creator<ClickNum> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        /* renamed from: createFromParcel */
        public final ClickNum mo27647createFromParcel(Parcel parcel) {
            C7603l.m1980e(parcel, "parcel");
            return new ClickNum(parcel.readInt(), parcel.readInt());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        /* renamed from: newArray */
        public final ClickNum[] mo27648newArray(int i) {
            return new ClickNum[i];
        }
    }

    public ClickNum(int i, int i2) {
        this.like = i;
        this.comment = i2;
    }

    public static /* synthetic */ ClickNum copy$default(ClickNum clickNum, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = clickNum.like;
        }
        if ((i3 & 2) != 0) {
            i2 = clickNum.comment;
        }
        return clickNum.copy(i, i2);
    }

    public final int component1() {
        return this.like;
    }

    public final int component2() {
        return this.comment;
    }

    public final ClickNum copy(int i, int i2) {
        return new ClickNum(i, i2);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ClickNum)) {
            return false;
        }
        ClickNum clickNum = (ClickNum) obj;
        return this.like == clickNum.like && this.comment == clickNum.comment;
    }

    public final int getComment() {
        return this.comment;
    }

    public final int getLike() {
        return this.like;
    }

    public int hashCode() {
        return (this.like * 31) + this.comment;
    }

    public final void setComment(int i) {
        this.comment = i;
    }

    public final void setLike(int i) {
        this.like = i;
    }

    public String toString() {
        return "ClickNum(like=" + this.like + ", comment=" + this.comment + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C7603l.m1980e(parcel, "out");
        parcel.writeInt(this.like);
        parcel.writeInt(this.comment);
    }
}
