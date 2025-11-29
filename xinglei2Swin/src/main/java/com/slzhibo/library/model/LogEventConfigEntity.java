package com.slzhibo.library.model;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable.Creator;

public class LogEventConfigEntity implements Parcelable {
    public static final Creator<LogEventConfigEntity> CREATOR = new Creator<LogEventConfigEntity>() {
        public LogEventConfigEntity createFromParcel(Parcel parcel) {
            return new LogEventConfigEntity(parcel);
        }

        public LogEventConfigEntity[] newArray(int i) {
            return new LogEventConfigEntity[i];
        }
    };
    private String events;
    private String id;
    private int quantityLimit;
    private int timeLimit;

    public int describeContents() {
        return 0;
    }

    public String getId() {
        return this.id;
    }

    public void setId(String str) {
        this.id = str;
    }

    public int getTimeLimit() {
        return this.timeLimit;
    }

    public void setTimeLimit(int i) {
        this.timeLimit = i;
    }

    public int getQuantityLimit() {
        return this.quantityLimit;
    }

    public void setQuantityLimit(int i) {
        this.quantityLimit = i;
    }

    public String getEvents() {
        return this.events;
    }

    public void setEvents(String str) {
        this.events = str;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("LogEventConfigEntity{id='");
        stringBuilder.append(this.id);
        stringBuilder.append('\'');
        stringBuilder.append(", timeLimit=");
        stringBuilder.append(this.timeLimit);
        stringBuilder.append(", quantityLimit=");
        stringBuilder.append(this.quantityLimit);
        stringBuilder.append(", events='");
        stringBuilder.append(this.events);
        stringBuilder.append('\'');
        stringBuilder.append('}');
        return stringBuilder.toString();
    }

    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.id);
        parcel.writeInt(this.timeLimit);
        parcel.writeInt(this.quantityLimit);
        parcel.writeString(this.events);
    }

    protected LogEventConfigEntity(Parcel parcel) {
        this.id = parcel.readString();
        this.timeLimit = parcel.readInt();
        this.quantityLimit = parcel.readInt();
        this.events = parcel.readString();
    }
}
