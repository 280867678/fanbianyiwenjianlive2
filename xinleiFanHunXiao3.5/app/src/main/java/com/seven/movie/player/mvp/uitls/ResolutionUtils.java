package com.seven.movie.player.mvp.uitls;

import com.common.use.util.StringUtils;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.content.bean.VideoSize;
import com.seven.movie.commonservice.p069ad.bean.IpfsMapBean;
import com.seven.movie.commonservice.p069ad.bean.PVideoAddr;
import com.seven.movie.commonservice.p069ad.bean.ResourceEntity;
import com.seven.movie.commonservice.p069ad.bean.VideoType;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes3.dex */
public class ResolutionUtils {
    public static List<ResourceEntity> createSupportResource(PVideoAddr pVideoAddr) {
        ArrayList arrayList = new ArrayList();
        if (pVideoAddr == null) {
            return arrayList;
        }
        VideoType m3u8FormatMap = pVideoAddr.getM3u8FormatMap();
        VideoSize sizeMap = pVideoAddr.getSizeMap();
        arrayList.add(new ResourceEntity("试看", getUrl(m3u8FormatMap.getFree()), sizeMap.getFree().intValue(), 5));
        arrayList.add(new ResourceEntity(VideoType.TAG_V360P, getUrl(m3u8FormatMap.getV360P()), sizeMap.getV360P().intValue(), 1));
        arrayList.add(new ResourceEntity(VideoType.TAG_V480P, getUrl(m3u8FormatMap.getV480P()), sizeMap.getV480P().intValue(), 2));
        arrayList.add(new ResourceEntity(VideoType.TAG_V720P, getUrl(m3u8FormatMap.getV720P()), sizeMap.getV720P().intValue(), 3));
        arrayList.add(new ResourceEntity(VideoType.TAG_V1080P, getUrl(m3u8FormatMap.getV1080P()), sizeMap.getV1080P().intValue(), 4));
        return arrayList;
    }

    public static String getUrl(String str) {
        if (str == null) {
            return null;
        }
        return SessionManager.getDefault().getVideoHost(str);
    }

    public static List<ResourceEntity> createResourceBySizeMap(VideoSize videoSize) {
        ArrayList arrayList = new ArrayList();
        if (videoSize == null) {
            return arrayList;
        }
        if (videoSize.getFree().intValue() > 0) {
            arrayList.add(new ResourceEntity("试看", "", videoSize.getFree().intValue(), 5));
        }
        if (videoSize.getV360P().intValue() > 0) {
            arrayList.add(new ResourceEntity(VideoType.TAG_V360P, "", videoSize.getV360P().intValue(), 1));
        }
        if (videoSize.getV480P().intValue() > 0) {
            arrayList.add(new ResourceEntity(VideoType.TAG_V480P, "", videoSize.getV480P().intValue(), 2));
        }
        if (videoSize.getV720P().intValue() > 0) {
            arrayList.add(new ResourceEntity(VideoType.TAG_V720P, "", videoSize.getV720P().intValue(), 3));
        }
        if (videoSize.getV1080P().intValue() > 0) {
            arrayList.add(new ResourceEntity(VideoType.TAG_V1080P, "", videoSize.getV1080P().intValue(), 4));
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x005c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static List<ResourceEntity> createSupportResource(String str, String str2, long j) {
        int i;
        String str3;
        if (StringUtils.isNotEmpty(str)) {
            if (VideoType.TAG_V480P.equals(str)) {
                i = 2;
            } else if (VideoType.TAG_V720P.equals(str)) {
                i = 3;
            } else if (VideoType.TAG_V1080P.equals(str)) {
                i = 4;
            } else if (!VideoType.TAG_V360P.equals(str)) {
                if ("试看".equals(str)) {
                    i = 5;
                } else {
                    try {
                        i = Integer.parseInt(str);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }
            if (!Integer.toString(1).equals(str)) {
                str3 = VideoType.TAG_V360P;
            } else if (Integer.toString(2).equals(str)) {
                str3 = VideoType.TAG_V480P;
            } else if (Integer.toString(3).equals(str)) {
                str3 = VideoType.TAG_V720P;
            } else if (Integer.toString(4).equals(str)) {
                str3 = VideoType.TAG_V1080P;
            } else {
                str3 = Integer.toString(5).equals(str) ? "试看" : str;
            }
            ResourceEntity resourceEntity = new ResourceEntity(str3, str2, j, i);
            ArrayList arrayList = new ArrayList();
            arrayList.add(resourceEntity);
            return arrayList;
        }
        i = 1;
        if (!Integer.toString(1).equals(str)) {
        }
        ResourceEntity resourceEntity2 = new ResourceEntity(str3, str2, j, i);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(resourceEntity2);
        return arrayList2;
    }

    public static int getVideoSizeByClarity(VideoSize videoSize, int i) {
        if (i == 1) {
            return videoSize.getV360P().intValue();
        }
        if (i == 2) {
            return videoSize.getV480P().intValue();
        }
        if (i == 3) {
            return videoSize.getV720P().intValue();
        }
        if (i == 4) {
            return videoSize.getV1080P().intValue();
        }
        if (i != 5) {
            return 0;
        }
        return videoSize.getFree().intValue();
    }

    public static String getM3u8FormatByClarity(VideoType videoType, int i) {
        if (i == 1) {
            return videoType.getV360P();
        }
        if (i == 2) {
            return videoType.getV480P();
        }
        if (i == 3) {
            return videoType.getV720P();
        }
        if (i != 4) {
            return i != 5 ? "" : videoType.getFree();
        }
        return videoType.getV1080P();
    }

    public static String getIpfsByClarity(IpfsMapBean ipfsMapBean, int i) {
        if (i == 1) {
            return ipfsMapBean.getV360P();
        }
        if (i == 2) {
            return ipfsMapBean.getV480P();
        }
        if (i == 3) {
            return ipfsMapBean.getV720P();
        }
        if (i != 4) {
            return i != 5 ? "" : ipfsMapBean.getFree();
        }
        return ipfsMapBean.getV1080P();
    }

    public static int autoGetClarity(VideoSize videoSize, int i) {
        for (int i2 = i; i2 > 0; i2--) {
            if (getVideoSizeByClarity(videoSize, i2) > 0) {
                return i2;
            }
        }
        return i;
    }
}
