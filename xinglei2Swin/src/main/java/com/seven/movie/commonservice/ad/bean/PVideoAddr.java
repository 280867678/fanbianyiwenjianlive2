package com.seven.movie.commonservice.ad.bean;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable.Creator;
import com.seven.movie.commonservice.content.bean.VideoSize;
import java.util.ArrayList;
import java.util.List;
import kotlin.text.Typography;

public class PVideoAddr implements Parcelable {
    public static final Creator<PVideoAddr> CREATOR = new Creator<PVideoAddr>() {
        public PVideoAddr createFromParcel(Parcel parcel) {
            return new PVideoAddr(parcel);
        }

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

    public static class ThumbnailBean implements Parcelable {
        public static final Creator<ThumbnailBean> CREATOR = new Creator<ThumbnailBean>() {
            public ThumbnailBean createFromParcel(Parcel parcel) {
                return new ThumbnailBean(parcel);
            }

            public ThumbnailBean[] newArray(int i) {
                return new ThumbnailBean[i];
            }
        };
        private int duration;
        private String large;
        private String path;
        private String small;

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

        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.duration);
            parcel.writeString(this.large);
            parcel.writeString(this.path);
            parcel.writeString(this.small);
        }

        protected ThumbnailBean(Parcel parcel) {
            this.duration = parcel.readInt();
            this.large = parcel.readString();
            this.path = parcel.readString();
            this.small = parcel.readString();
        }

        public String toString() {
            StringBuilder stringBuilder = new StringBuilder("{");
            stringBuilder.append("\"duration\":");
            stringBuilder.append(this.duration);
            stringBuilder.append(",\"large\":\"");
            stringBuilder.append(this.large);
            stringBuilder.append(Typography.quote);
            stringBuilder.append(",\"path\":\"");
            stringBuilder.append(this.path);
            stringBuilder.append(Typography.quote);
            stringBuilder.append(",\"small\":\"");
            stringBuilder.append(this.small);
            stringBuilder.append(Typography.quote);
            stringBuilder.append('}');
            return stringBuilder.toString();
        }
    }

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

    public List<ResourceEntity> getVideoRes() {
        List<ResourceEntity> arrayList = new ArrayList();
        VideoType videoType = this.m3u8FormatMap;
        if (videoType == null) {
            return arrayList;
        }
        arrayList.addAll(videoType.createVideoList(this.sizeMap));
        return arrayList;
    }

    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.vodId);
        parcel.writeParcelable(this.m3u8FormatMap, i);
        parcel.writeParcelable(this.sizeMap, i);
        parcel.writeParcelable(this.vodThumbnailRs, i);
        parcel.writeParcelable(this.ipfsMap, i);
        parcel.writeInt(this.rotate);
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
        StringBuilder stringBuilder = new StringBuilder("{");
        stringBuilder.append("\"vodId\":");
        stringBuilder.append(this.vodId);
        stringBuilder.append(",\"m3u8FormatMap\":");
        stringBuilder.append(this.m3u8FormatMap);
        stringBuilder.append(",\"sizeMap\":");
        stringBuilder.append(this.sizeMap);
        stringBuilder.append(",\"vodThumbnailRs\":");
        stringBuilder.append(this.vodThumbnailRs);
        stringBuilder.append(",\"ipfsMap\":");
        stringBuilder.append(this.ipfsMap);
        stringBuilder.append(",\"rotate\":");
        stringBuilder.append(this.rotate);
        stringBuilder.append('}');
        return stringBuilder.toString();
    }
}
