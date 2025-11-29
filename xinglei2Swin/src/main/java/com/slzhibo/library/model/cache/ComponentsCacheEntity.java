package com.slzhibo.library.model.cache;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable.Creator;
import com.slzhibo.library.model.ComponentsEntity;
import java.util.List;

public class ComponentsCacheEntity implements Parcelable {
    public static final Creator<ComponentsCacheEntity> CREATOR = new Creator<ComponentsCacheEntity>() {
        public ComponentsCacheEntity createFromParcel(Parcel parcel) {
            return new ComponentsCacheEntity(parcel);
        }

        public ComponentsCacheEntity[] newArray(int i) {
            return new ComponentsCacheEntity[i];
        }
    };
    private List<ComponentsEntity> componentsList;

    public int describeContents() {
        return 0;
    }

    public List<ComponentsEntity> getComponentsList() {
        return this.componentsList;
    }

    public void setComponentsList(List<ComponentsEntity> list) {
        this.componentsList = list;
    }

    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeTypedList(this.componentsList);
    }

    protected ComponentsCacheEntity(Parcel parcel) {
        this.componentsList = parcel.createTypedArrayList(ComponentsEntity.CREATOR);
    }
}
