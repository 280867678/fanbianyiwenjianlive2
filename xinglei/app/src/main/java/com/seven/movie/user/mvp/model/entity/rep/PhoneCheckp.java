package com.seven.movie.user.mvp.model.entity.rep;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes5.dex */
public class PhoneCheckp implements Parcelable {
    public static final Parcelable.Creator<PhoneCheckp> CREATOR = new Parcelable.Creator<PhoneCheckp>() { // from class: com.seven.movie.user.mvp.model.entity.rep.PhoneCheckp.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PhoneCheckp createFromParcel(Parcel parcel) {
            return new PhoneCheckp(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PhoneCheckp[] newArray(int i) {
            return new PhoneCheckp[i];
        }
    };
    private int days;
    private String exInvitationCode;
    private boolean invitationSwitch;
    private boolean result;
    private String unBindMsg;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getUnBindMsg() {
        return this.unBindMsg;
    }

    public void setUnBindMsg(String str) {
        this.unBindMsg = str;
    }

    public int getDays() {
        return this.days;
    }

    public void setDays(int i) {
        this.days = i;
    }

    public String getExInvitationCode() {
        return this.exInvitationCode;
    }

    public void setExInvitationCode(String str) {
        this.exInvitationCode = str;
    }

    public boolean isInvitationSwitch() {
        return this.invitationSwitch;
    }

    public void setInvitationSwitch(boolean z) {
        this.invitationSwitch = z;
    }

    public boolean isResult() {
        return this.result;
    }

    public void setResult(boolean z) {
        this.result = z;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.days);
        parcel.writeString(this.exInvitationCode);
        parcel.writeByte(this.invitationSwitch ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.result ? (byte) 1 : (byte) 0);
    }

    public PhoneCheckp() {
    }

    protected PhoneCheckp(Parcel parcel) {
        this.days = parcel.readInt();
        this.exInvitationCode = parcel.readString();
        boolean z = true;
        this.invitationSwitch = parcel.readByte() != 0;
        this.result = parcel.readByte() == 0 ? false : z;
    }
}
