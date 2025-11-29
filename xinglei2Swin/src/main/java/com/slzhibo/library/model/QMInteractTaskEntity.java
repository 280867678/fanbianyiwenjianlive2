package com.slzhibo.library.model;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable.Creator;
import android.text.TextUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.NumberUtils;

public class QMInteractTaskEntity implements Parcelable {
    public static final Creator<QMInteractTaskEntity> CREATOR = new Creator<QMInteractTaskEntity>() {
        public QMInteractTaskEntity createFromParcel(Parcel parcel) {
            return new QMInteractTaskEntity(parcel);
        }

        public QMInteractTaskEntity[] newArray(int i) {
            return new QMInteractTaskEntity[i];
        }
    };
    public String anchorName;
    public String chargeGiftNum;
    public String createTime;
    public String giftMarkId;
    public String giftNum;
    public String giftUrl;
    public String id;
    public boolean isEdit = false;
    public boolean isSelected = false;
    public boolean isStartTask = false;
    public String putName;
    public String putUserId;
    public String status;
    public String taskId;
    public String taskName;
    public String taskType;
    public String type;

    public int describeContents() {
        return 0;
    }

    public boolean isChargeTask() {
        CharSequence charSequence = "1";
        if (!TextUtils.equals(this.type, charSequence)) {
            if (!TextUtils.equals(this.taskType, charSequence)) {
                return false;
            }
        }
        return true;
    }

    public String getChargeGiftNum() {
        if (!isChargeTask() || (NumberUtils.string2int(this.chargeGiftNum, 0) < NumberUtils.string2int(this.giftNum, 0) && !TextUtils.equals(this.status, ConstantUtils.QM_TASK_STATUS_103))) {
            return this.chargeGiftNum;
        }
        return this.giftNum;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("QMInteractTaskEntity{taskId='");
        stringBuilder.append(this.taskId);
        stringBuilder.append('\'');
        stringBuilder.append("taskType='");
        stringBuilder.append(this.taskType);
        stringBuilder.append('\'');
        stringBuilder.append(", giftNum='");
        stringBuilder.append(this.giftNum);
        stringBuilder.append('\'');
        stringBuilder.append(", taskName='");
        stringBuilder.append(this.taskName);
        stringBuilder.append('\'');
        stringBuilder.append(", chargeGiftNum='");
        stringBuilder.append(this.chargeGiftNum);
        stringBuilder.append('\'');
        stringBuilder.append(", putName='");
        stringBuilder.append(this.putName);
        stringBuilder.append('\'');
        stringBuilder.append('}');
        return stringBuilder.toString();
    }

    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.id);
        parcel.writeString(this.taskId);
        parcel.writeString(this.giftMarkId);
        parcel.writeString(this.giftNum);
        parcel.writeString(this.giftUrl);
        parcel.writeString(this.taskName);
        parcel.writeString(this.chargeGiftNum);
        parcel.writeString(this.putName);
        parcel.writeString(this.anchorName);
        parcel.writeString(this.putUserId);
        parcel.writeString(this.status);
        parcel.writeString(this.createTime);
        parcel.writeString(this.taskType);
        parcel.writeString(this.type);
        parcel.writeByte(this.isSelected);
        parcel.writeByte(this.isEdit);
        parcel.writeByte(this.isStartTask);
    }

    public QMInteractTaskEntity() {
        String str = "0";
        this.giftNum = str;
        this.chargeGiftNum = str;
        str = "";
        this.status = str;
        this.createTime = str;
        this.taskType = str;
        this.type = str;
    }

    protected QMInteractTaskEntity(Parcel parcel) {
        String str = "0";
        this.giftNum = str;
        this.chargeGiftNum = str;
        str = "";
        this.status = str;
        this.createTime = str;
        this.taskType = str;
        this.type = str;
        boolean z = false;
        this.id = parcel.readString();
        this.taskId = parcel.readString();
        this.giftMarkId = parcel.readString();
        this.giftNum = parcel.readString();
        this.giftUrl = parcel.readString();
        this.taskName = parcel.readString();
        this.chargeGiftNum = parcel.readString();
        this.putName = parcel.readString();
        this.anchorName = parcel.readString();
        this.putUserId = parcel.readString();
        this.status = parcel.readString();
        this.createTime = parcel.readString();
        this.taskType = parcel.readString();
        this.type = parcel.readString();
        this.isSelected = parcel.readByte() != (byte) 0;
        this.isEdit = parcel.readByte() != (byte) 0;
        if (parcel.readByte() != null) {
            z = true;
        }
        this.isStartTask = z;
    }
}
