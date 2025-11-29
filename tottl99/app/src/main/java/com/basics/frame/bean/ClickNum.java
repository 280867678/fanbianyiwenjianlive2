package com.basics.frame.bean;

import android.os.Parcel;
import android.os.Parcelable;
import p423f.p437x.p439c.C7234l;

/* loaded from: classes.dex */
public final class ClickNum implements Parcelable {
    public static final Parcelable.Creator<ClickNum> CREATOR = new Creator();
    private int comment;
    private int like;
    private int play_num;

    /* loaded from: classes.dex */
    public static final class Creator implements Parcelable.Creator<ClickNum> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        /* renamed from: createFromParcel */
        public final ClickNum mo33077createFromParcel(Parcel parcel) {
            C7234l.m30617e(parcel, "parcel");
            return new ClickNum(parcel.readInt(), parcel.readInt(), parcel.readInt());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        /* renamed from: newArray */
        public final ClickNum[] mo33078newArray(int i) {
            return new ClickNum[i];
        }
    }

    public ClickNum(int i, int i2, int i3) {
        this.like = i;
        this.comment = i2;
        this.play_num = i3;
    }

    public static /* synthetic */ ClickNum copy$default(ClickNum clickNum, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i = clickNum.like;
        }
        if ((i4 & 2) != 0) {
            i2 = clickNum.comment;
        }
        if ((i4 & 4) != 0) {
            i3 = clickNum.play_num;
        }
        return clickNum.copy(i, i2, i3);
    }

    public final int component1() {
        return this.like;
    }

    public final int component2() {
        return this.comment;
    }

    public final int component3() {
        return this.play_num;
    }

    public final ClickNum copy(int i, int i2, int i3) {
        return new ClickNum(i, i2, i3);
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
        return this.like == clickNum.like && this.comment == clickNum.comment && this.play_num == clickNum.play_num;
    }

    public final int getComment() {
        return this.comment;
    }

    public final int getLike() {
        return this.like;
    }

    public final int getPlay_num() {
        return this.play_num;
    }

    public int hashCode() {
        return (((this.like * 31) + this.comment) * 31) + this.play_num;
    }

    public final void setComment(int i) {
        this.comment = i;
    }

    public final void setLike(int i) {
        this.like = i;
    }

    public final void setPlay_num(int i) {
        this.play_num = i;
    }

    public String toString() {
        return "ClickNum(like=" + this.like + ", comment=" + this.comment + ", play_num=" + this.play_num + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        C7234l.m30617e(parcel, "out");
        parcel.writeInt(this.like);
        parcel.writeInt(this.comment);
        parcel.writeInt(this.play_num);
    }
}
