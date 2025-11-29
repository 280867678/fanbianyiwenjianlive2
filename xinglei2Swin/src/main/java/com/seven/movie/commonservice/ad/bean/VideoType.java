package com.seven.movie.commonservice.ad.bean;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable.Creator;
import com.common.use.util.ArrayUtils;
import com.common.use.util.StringUtils;
import com.google.gson.annotations.SerializedName;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.content.bean.VideoSize;
import java.util.ArrayList;
import java.util.List;
import kotlin.text.Typography;

public class VideoType implements Parcelable {
    public static final String CACHE_RESOLUTION_TYPE = "cache_resolution_type";
    public static final Creator<VideoType> CREATOR = new Creator<VideoType>() {
        public VideoType createFromParcel(Parcel parcel) {
            return new VideoType(parcel);
        }

        public VideoType[] newArray(int i) {
            return new VideoType[i];
        }
    };
    public static final String TAG_V1080P = "蓝光";
    public static final String TAG_V360P = "标清";
    public static final String TAG_V480P = "高清";
    public static final String TAG_V720P = "超清";
    public static final int TYPE_FREE = 5;
    public static final String TYPE_FREE_RESOLUTIO = "free";
    public static final int TYPE_V1080P = 4;
    public static final String TYPE_V1080P_RESOLUTIO = "1080P";
    public static final int TYPE_V360P = 1;
    public static final String TYPE_V360P_RESOLUTION = "360P";
    public static final int TYPE_V480P = 2;
    public static final String TYPE_V480P_RESOLUTIO = "480P";
    public static final int TYPE_V720P = 3;
    public static final String TYPE_V720P_RESOLUTIO = "720P";
    public static final String VIDEO_URL_NONE = "NONE";
    private String free;
    private boolean isUseVideoHost = true;
    @SerializedName("1080P")
    private String v1080P;
    @SerializedName("360P")
    private String v360P;
    @SerializedName("480P")
    private String v480P;
    @SerializedName("720P")
    private String v720P;

    public int describeContents() {
        return 0;
    }

    public String getFree() {
        return this.free;
    }

    public void setFree(String str) {
        this.free = str;
    }

    public String getV360P() {
        return this.v360P;
    }

    public void setV360P(String str) {
        this.v360P = str;
    }

    public String getV480P() {
        return this.v480P;
    }

    public void setV480P(String str) {
        this.v480P = str;
    }

    public String getV720P() {
        return this.v720P;
    }

    public void setV720P(String str) {
        this.v720P = str;
    }

    public String getV1080P() {
        return this.v1080P;
    }

    public void setV1080P(String str) {
        this.v1080P = str;
    }

    public boolean isUseVideoHost() {
        return this.isUseVideoHost;
    }

    public void setUseVideoHost(boolean z) {
        this.isUseVideoHost = z;
    }

    public int getVideoType(String str) {
        if (StringUtils.isEmpty(str)) {
            return 0;
        }
        Object obj = -1;
        switch (str.hashCode()) {
            case 1572803:
                if (str.equals(TYPE_V360P_RESOLUTION) != null) {
                    obj = null;
                    break;
                }
                break;
            case 1604516:
                if (str.equals(TYPE_V480P_RESOLUTIO) != null) {
                    obj = 1;
                    break;
                }
                break;
            case 1688123:
                if (str.equals(TYPE_V720P_RESOLUTIO) != null) {
                    obj = 2;
                    break;
                }
                break;
            case 3151468:
                if (str.equals("free") != null) {
                    obj = 4;
                    break;
                }
                break;
            case 46737881:
                if (str.equals(TYPE_V1080P_RESOLUTIO) != null) {
                    obj = 3;
                    break;
                }
                break;
            default:
                break;
        }
        if (obj == null) {
            return 1;
        }
        if (obj == 1) {
            return 2;
        }
        if (obj == 2) {
            return 3;
        }
        if (obj != 3) {
            return obj != 4 ? 1 : 5;
        } else {
            return 4;
        }
    }

    public void convertEmptyValue() {
        String str = "NONE";
        this.v360P = str;
        this.v480P = str;
        this.v720P = str;
        this.v1080P = str;
        this.free = str;
    }

    public List<ResourceEntity> createVideoList(VideoSize videoSize) {
        if (videoSize == null) {
            videoSize = new VideoSize();
        }
        List<ResourceEntity> arrayList = new ArrayList();
        ResourceEntity createVideoResource = createVideoResource(this.v360P, TAG_V360P, videoSize.getV360P(), 1);
        if (createVideoResource != null) {
            arrayList.add(createVideoResource);
        }
        createVideoResource = createVideoResource(this.v480P, TAG_V480P, videoSize.getV480P(), 2);
        if (createVideoResource != null) {
            arrayList.add(createVideoResource);
        }
        createVideoResource = createVideoResource(this.v720P, TAG_V720P, videoSize.getV720P(), 3);
        if (createVideoResource != null) {
            arrayList.add(createVideoResource);
        }
        videoSize = createVideoResource(this.v1080P, TAG_V1080P, videoSize.getV1080P(), 4);
        if (videoSize != null) {
            arrayList.add(videoSize);
        }
        return arrayList;
    }

    public ResourceEntity createVideoResource(String str, String str2, Integer num, int i) {
        if (str == null) {
            return null;
        }
        if (num == null && str.equals("NONE")) {
            return null;
        }
        if (num == null) {
            num = null;
        } else {
            num = num.intValue();
        }
        if (this.isUseVideoHost) {
            str = SessionManager.getDefault().getVideoHost(str);
        }
        return new ResourceEntity(str2, str, (long) num, i);
    }

    public int choiceResolution(List<ResourceEntity> list, String str) {
        if (ArrayUtils.isEmpty(list)) {
            return 0;
        }
        list = findResolution(list, SessionManager.getDefault().getCommonIntegerCache(CACHE_RESOLUTION_TYPE), str);
        if (list == null) {
            list = null;
        }
        return list;
    }

    public int findResolution(List<ResourceEntity> list, int i, String str) {
        str = getVideoType(str);
        for (int i2 = 0; i2 < list.size(); i2++) {
            int resolution = ((ResourceEntity) list.get(i2)).getResolution();
            if (resolution == i || resolution == str) {
                return resolution;
            }
        }
        return ((ResourceEntity) list.get(0)).getResolution();
    }

    public ResourceEntity findResolution(List<ResourceEntity> list) {
        return (ResourceEntity) list.get(0);
    }

    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.v360P);
        parcel.writeString(this.v480P);
        parcel.writeString(this.v720P);
        parcel.writeString(this.v1080P);
        parcel.writeString(this.free);
    }

    protected VideoType(Parcel parcel) {
        this.v360P = parcel.readString();
        this.v480P = parcel.readString();
        this.v720P = parcel.readString();
        this.v1080P = parcel.readString();
        this.free = parcel.readString();
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder("{");
        stringBuilder.append("\"v360P\":\"");
        stringBuilder.append(this.v360P);
        stringBuilder.append(Typography.quote);
        stringBuilder.append(",\"v480P\":\"");
        stringBuilder.append(this.v480P);
        stringBuilder.append(Typography.quote);
        stringBuilder.append(",\"v720P\":\"");
        stringBuilder.append(this.v720P);
        stringBuilder.append(Typography.quote);
        stringBuilder.append(",\"v1080P\":\"");
        stringBuilder.append(this.v1080P);
        stringBuilder.append(Typography.quote);
        stringBuilder.append(",\"free\":\"");
        stringBuilder.append(this.free);
        stringBuilder.append(Typography.quote);
        stringBuilder.append(",\"isUseVideoHost\":");
        stringBuilder.append(this.isUseVideoHost);
        stringBuilder.append('}');
        return stringBuilder.toString();
    }
}
