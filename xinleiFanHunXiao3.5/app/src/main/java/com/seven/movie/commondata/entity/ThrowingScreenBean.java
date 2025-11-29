package com.seven.movie.commondata.entity;

import android.os.Parcel;
import android.os.Parcelable;
import com.common.use.util.ArrayUtils;
import com.seven.movie.commonservice.p069ad.bean.ResourceEntity;
import java.util.List;

/* loaded from: classes10.dex */
public class ThrowingScreenBean implements Parcelable {
    public static final Parcelable.Creator<ThrowingScreenBean> CREATOR = new Parcelable.Creator<ThrowingScreenBean>() { // from class: com.seven.movie.commondata.entity.ThrowingScreenBean.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ThrowingScreenBean createFromParcel(Parcel parcel) {
            return new ThrowingScreenBean(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ThrowingScreenBean[] newArray(int i) {
            return new ThrowingScreenBean[i];
        }
    };
    private int clarity;
    private int duration;

    /* renamed from: id */
    private String f1818id;
    private List<ResourceEntity> resources;
    private String title;
    private int type;
    private String udn;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getId() {
        return this.f1818id;
    }

    public void setId(String str) {
        this.f1818id = str;
    }

    public String getTitle() {
        return this.title;
    }

    public int getClarity() {
        return this.clarity;
    }

    public void setClarity(int i) {
        this.clarity = i;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public int getDuration() {
        return this.duration;
    }

    public void setDuration(int i) {
        this.duration = i;
    }

    public int getType() {
        return this.type;
    }

    public void setType(int i) {
        this.type = i;
    }

    public List<ResourceEntity> getResources() {
        return this.resources;
    }

    public void setResources(List<ResourceEntity> list) {
        this.resources = list;
    }

    public String getUdn() {
        return this.udn;
    }

    public void setUdn(String str) {
        this.udn = str;
    }

    public String getUrlByResource(int i) {
        String str = "";
        if (ArrayUtils.isNotEmpty(this.resources)) {
            for (ResourceEntity resourceEntity : this.resources) {
                if (resourceEntity.getResolution() == i) {
                    str = resourceEntity.getUrl();
                }
            }
        }
        return str;
    }

    public ThrowingScreenBean() {
        this.udn = "";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f1818id);
        parcel.writeString(this.title);
        parcel.writeInt(this.clarity);
        parcel.writeInt(this.duration);
        parcel.writeInt(this.type);
        parcel.writeTypedList(this.resources);
        parcel.writeString(this.udn);
    }

    protected ThrowingScreenBean(Parcel parcel) {
        this.udn = "";
        this.f1818id = parcel.readString();
        this.title = parcel.readString();
        this.clarity = parcel.readInt();
        this.duration = parcel.readInt();
        this.type = parcel.readInt();
        this.resources = parcel.createTypedArrayList(ResourceEntity.CREATOR);
        this.udn = parcel.readString();
    }
}
