package com.seven.movie.commonservice.p069ad.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.seven.movie.commonservice.content.bean.VideoSize;
import java.util.ArrayList;
import java.util.List;
import kotlin.text.Typography;

/* renamed from: com.seven.movie.commonservice.ad.bean.PVideoAddr */
/* loaded from: classes10.dex */
public class PVideoAddr implements Parcelable {
    public static final Parcelable.Creator<PVideoAddr> CREATOR = new Parcelable.Creator<PVideoAddr>() { // from class: com.seven.movie.commonservice.ad.bean.PVideoAddr.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PVideoAddr createFromParcel(Parcel parcel) {
            return new PVideoAddr(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PVideoAddr[] newArray(int i) {
            return new PVideoAddr[i];
        }
    };
    private IpfsMapBean ipfsMap;
    private VideoType m3u8FormatMap;
    private int rotate;
    private VideoSize sizeMap;
    private int vodId;
    private ThumbnailBean vodThumbnailRs;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getRotate() {
        return this.rotate;
    }

    public void setRotate(int i) {
        this.rotate = i;
    }

    public int getVodId() {
        return this.vodId;
    }

    public void setVodId(int i) {
        this.vodId = i;
    }

    public VideoType getM3u8FormatMap() {
        return this.m3u8FormatMap;
    }

    public void setM3u8FormatMap(VideoType videoType) {
        this.m3u8FormatMap = videoType;
    }

    public VideoSize getSizeMap() {
        return this.sizeMap;
    }

    public void setSizeMap(VideoSize videoSize) {
        this.sizeMap = videoSize;
    }

    public ThumbnailBean getVodThumbnailRs() {
        return this.vodThumbnailRs;
    }

    public void setVodThumbnailRs(ThumbnailBean thumbnailBean) {
        this.vodThumbnailRs = thumbnailBean;
    }

    public IpfsMapBean getIpfsMap() {
        return this.ipfsMap;
    }

    public void setIpfsMap(IpfsMapBean ipfsMapBean) {
        this.ipfsMap = ipfsMapBean;
    }

    public ThumbnailBean getThumbnail() {
        return this.vodThumbnailRs;
    }

    public void setThumbnail(ThumbnailBean thumbnailBean) {
        this.vodThumbnailRs = thumbnailBean;
    }

    /* renamed from: com.seven.movie.commonservice.ad.bean.PVideoAddr$ThumbnailBean */
    /* loaded from: classes10.dex */
    public static class ThumbnailBean implements Parcelable {
        public static final Parcelable.Creator<ThumbnailBean> CREATOR = new Parcelable.Creator<ThumbnailBean>() { // from class: com.seven.movie.commonservice.ad.bean.PVideoAddr.ThumbnailBean.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public ThumbnailBean createFromParcel(Parcel parcel) {
                return new ThumbnailBean(parcel);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public ThumbnailBean[] newArray(int i) {
                return new ThumbnailBean[i];
            }
        };
        private int duration;
        private String large;
        private String path;
        private String small;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public int getDuration() {
            return this.duration;
        }

        public void setDuration(int i) {
            this.duration = i;
        }

        public String getLarge() {
            return this.large;
        }

        public void setLarge(String str) {
            this.large = str;
        }

        public String getPath() {
            return this.path;
        }

        public void setPath(String str) {
            this.path = str;
        }

        public String getSmall() {
            return this.small;
        }

        public void setSmall(String str) {
            this.small = str;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.duration);
            parcel.writeString(this.large);
            parcel.writeString(this.path);
            parcel.writeString(this.small);
        }

        public ThumbnailBean() {
        }

        protected ThumbnailBean(Parcel parcel) {
            this.duration = parcel.readInt();
            this.large = parcel.readString();
            this.path = parcel.readString();
            this.small = parcel.readString();
        }

        public String toString() {
            return "{\"duration\":" + this.duration + ",\"large\":\"" + this.large + Typography.quote + ",\"path\":\"" + this.path + Typography.quote + ",\"small\":\"" + this.small + Typography.quote + '}';
        }
    }

    public List<ResourceEntity> getVideoRes() {
        ArrayList arrayList = new ArrayList();
        VideoType videoType = this.m3u8FormatMap;
        if (videoType == null) {
            return arrayList;
        }
        arrayList.addAll(videoType.createVideoList(this.sizeMap));
        return arrayList;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.vodId);
        parcel.writeParcelable(this.m3u8FormatMap, i);
        parcel.writeParcelable(this.sizeMap, i);
        parcel.writeParcelable(this.vodThumbnailRs, i);
        parcel.writeParcelable(this.ipfsMap, i);
        parcel.writeInt(this.rotate);
    }

    public PVideoAddr() {
    }

    protected PVideoAddr(Parcel parcel) {
        this.vodId = parcel.readInt();
        this.m3u8FormatMap = (VideoType) parcel.readParcelable(VideoType.class.getClassLoader());
        this.sizeMap = (VideoSize) parcel.readParcelable(VideoSize.class.getClassLoader());
        this.vodThumbnailRs = (ThumbnailBean) parcel.readParcelable(ThumbnailBean.class.getClassLoader());
        this.ipfsMap = (IpfsMapBean) parcel.readParcelable(IpfsMapBean.class.getClassLoader());
        this.rotate = parcel.readInt();
    }

    public String toString() {
        return "{\"vodId\":" + this.vodId + ",\"m3u8FormatMap\":" + this.m3u8FormatMap + ",\"sizeMap\":" + this.sizeMap + ",\"vodThumbnailRs\":" + this.vodThumbnailRs + ",\"ipfsMap\":" + this.ipfsMap + ",\"rotate\":" + this.rotate + '}';
    }
}
