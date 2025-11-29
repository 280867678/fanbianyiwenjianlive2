package com.slzhibo.library.model;

import android.os.Parcel;
import android.os.Parcelable;

public class LogEventConfigEntity implements Parcelable {
    public static final Parcelable.Creator<LogEventConfigEntity> CREATOR = new Parcelable.Creator<LogEventConfigEntity>() {
        /* class com.slzhibo.library.model.LogEventConfigEntity.C28661 */

        @Override // android.os.Parcelable.Creator
        public LogEventConfigEntity createFromParcel(Parcel parcel) {
            return new LogEventConfigEntity(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public LogEventConfigEntity[] newArray(int i) {
            return new LogEventConfigEntity[i];
        }
    };
    private String events;

    /* renamed from: id */
    private String f1888id;
    private int quantityLimit;
    private int timeLimit;

    public int describeContents() {
        return 0;
    }

    public String getId() {
        return this.f1888id;
    }

    public void setId(String str) {
        this.f1888id = str;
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
        return "LogEventConfigEntity{id='" + this.f1888id + '\'' + ", timeLimit=" + this.timeLimit + ", quantityLimit=" + this.quantityLimit + ", events='" + this.events + '\'' + '}';
    }

    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f1888id);
        parcel.writeInt(this.timeLimit);
        parcel.writeInt(this.quantityLimit);
        parcel.writeString(this.events);
    }

    public LogEventConfigEntity() {
    }

    protected LogEventConfigEntity(Parcel parcel) {
        this.f1888id = parcel.readString();
        this.timeLimit = parcel.readInt();
        this.quantityLimit = parcel.readInt();
        this.events = parcel.readString();
    }
}
