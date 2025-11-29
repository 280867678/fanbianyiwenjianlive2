package com.seven.movie.player.mvp.uitls;

import com.common.use.util.StringUtils;
import com.seven.movie.commonservice.ad.bean.IpfsMapBean;
import com.seven.movie.commonservice.ad.bean.PVideoAddr;
import com.seven.movie.commonservice.ad.bean.ResourceEntity;
import com.seven.movie.commonservice.ad.bean.VideoType;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.content.bean.VideoSize;
import java.util.ArrayList;
import java.util.List;

public class ResolutionUtils {
    public static List<ResourceEntity> createSupportResource(PVideoAddr pVideoAddr) {
        List<ResourceEntity> arrayList = new ArrayList();
        if (pVideoAddr == null) {
            return arrayList;
        }
        VideoType m3u8FormatMap = pVideoAddr.getM3u8FormatMap();
        pVideoAddr = pVideoAddr.getSizeMap();
        arrayList.add(new ResourceEntity("试看", getUrl(m3u8FormatMap.getFree()), (long) pVideoAddr.getFree().intValue(), 5));
        arrayList.add(new ResourceEntity(VideoType.TAG_V360P, getUrl(m3u8FormatMap.getV360P()), (long) pVideoAddr.getV360P().intValue(), 1));
        arrayList.add(new ResourceEntity(VideoType.TAG_V480P, getUrl(m3u8FormatMap.getV480P()), (long) pVideoAddr.getV480P().intValue(), 2));
        arrayList.add(new ResourceEntity(VideoType.TAG_V720P, getUrl(m3u8FormatMap.getV720P()), (long) pVideoAddr.getV720P().intValue(), 3));
        arrayList.add(new ResourceEntity(VideoType.TAG_V1080P, getUrl(m3u8FormatMap.getV1080P()), (long) pVideoAddr.getV1080P().intValue(), 4));
        return arrayList;
    }

    public static String getUrl(String str) {
        return str == null ? null : SessionManager.getDefault().getVideoHost(str);
    }

    public static List<ResourceEntity> createResourceBySizeMap(VideoSize videoSize) {
        List<ResourceEntity> arrayList = new ArrayList();
        if (videoSize == null) {
            return arrayList;
        }
        if (videoSize.getFree().intValue() > 0) {
            arrayList.add(new ResourceEntity("试看", "", (long) videoSize.getFree().intValue(), 5));
        }
        if (videoSize.getV360P().intValue() > 0) {
            arrayList.add(new ResourceEntity(VideoType.TAG_V360P, "", (long) videoSize.getV360P().intValue(), 1));
        }
        if (videoSize.getV480P().intValue() > 0) {
            arrayList.add(new ResourceEntity(VideoType.TAG_V480P, "", (long) videoSize.getV480P().intValue(), 2));
        }
        if (videoSize.getV720P().intValue() > 0) {
            arrayList.add(new ResourceEntity(VideoType.TAG_V720P, "", (long) videoSize.getV720P().intValue(), 3));
        }
        if (videoSize.getV1080P().intValue() > 0) {
            arrayList.add(new ResourceEntity(VideoType.TAG_V1080P, "", (long) videoSize.getV1080P().intValue(), 4));
        }
        return arrayList;
    }

    public static List<ResourceEntity> createSupportResource(String str, String str2, long j) {
        int i;
        String str3;
        ResourceEntity resourceEntity;
        List<ResourceEntity> arrayList;
        String str4 = str;
        boolean isNotEmpty = StringUtils.isNotEmpty(str);
        String str5 = "试看";
        String str6 = VideoType.TAG_V1080P;
        String str7 = VideoType.TAG_V720P;
        String str8 = VideoType.TAG_V360P;
        String str9 = VideoType.TAG_V480P;
        if (isNotEmpty) {
            if (str9.equals(str4)) {
                i = 2;
            } else if (str7.equals(str4)) {
                i = 3;
            } else if (str6.equals(str4)) {
                i = 4;
            } else if (!str8.equals(str4)) {
                if (str5.equals(str4)) {
                    i = 5;
                } else {
                    try {
                        i = Integer.parseInt(str);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }
            str3 = Integer.toString(1).equals(str4) ? str8 : Integer.toString(2).equals(str4) ? str9 : Integer.toString(3).equals(str4) ? str7 : Integer.toString(4).equals(str4) ? str6 : Integer.toString(5).equals(str4) ? str5 : str4;
            resourceEntity = new ResourceEntity(str3, str2, j, i);
            arrayList = new ArrayList();
            arrayList.add(resourceEntity);
            return arrayList;
        }
        i = 1;
        if (Integer.toString(1).equals(str4)) {
        }
        resourceEntity = new ResourceEntity(str3, str2, j, i);
        arrayList = new ArrayList();
        arrayList.add(resourceEntity);
        return arrayList;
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
            return null;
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
        } else {
            return videoType.getV1080P();
        }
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
        } else {
            return ipfsMapBean.getV1080P();
        }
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
