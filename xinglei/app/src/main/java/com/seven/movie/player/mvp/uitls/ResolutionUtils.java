package com.seven.movie.player.mvp.uitls;

import com.seven.movie.commonservice.ad.bean.IpfsMapBean;
import com.seven.movie.commonservice.ad.bean.PVideoAddr;
import com.seven.movie.commonservice.ad.bean.ResourceEntity;
import com.seven.movie.commonservice.ad.bean.VideoType;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.content.bean.VideoSize;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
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
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.util.List<com.seven.movie.commonservice.ad.bean.ResourceEntity> createSupportResource(java.lang.String r19, java.lang.String r20, long r21) {
        /*
            r1 = r19
            boolean r0 = com.common.use.util.StringUtils.isNotEmpty(r19)
            java.lang.String r2 = "试看"
            r3 = 5
            r4 = 4
            java.lang.String r5 = "蓝光"
            r6 = 3
            java.lang.String r7 = "超清"
            java.lang.String r8 = "标清"
            r9 = 2
            java.lang.String r10 = "高清"
            r11 = 1
            if (r0 == 0) goto L_0x004e
            boolean r0 = r10.equals(r1)
            if (r0 == 0) goto L_0x0020
            r18 = 2
            goto L_0x0050
        L_0x0020:
            boolean r0 = r7.equals(r1)
            if (r0 == 0) goto L_0x0029
            r18 = 3
            goto L_0x0050
        L_0x0029:
            boolean r0 = r5.equals(r1)
            if (r0 == 0) goto L_0x0032
            r18 = 4
            goto L_0x0050
        L_0x0032:
            boolean r0 = r8.equals(r1)
            if (r0 == 0) goto L_0x0039
            goto L_0x004e
        L_0x0039:
            boolean r0 = r2.equals(r1)
            if (r0 == 0) goto L_0x0042
            r18 = 5
            goto L_0x0050
        L_0x0042:
            int r0 = java.lang.Integer.parseInt(r19)     // Catch: Exception -> 0x0049
            r18 = r0
            goto L_0x0050
        L_0x0049:
            r0 = move-exception
            r12 = r0
            r12.printStackTrace()
        L_0x004e:
            r18 = 1
        L_0x0050:
            java.lang.String r0 = java.lang.Integer.toString(r11)
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x005c
            r14 = r8
            goto L_0x008d
        L_0x005c:
            java.lang.String r0 = java.lang.Integer.toString(r9)
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0068
            r14 = r10
            goto L_0x008d
        L_0x0068:
            java.lang.String r0 = java.lang.Integer.toString(r6)
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0074
            r14 = r7
            goto L_0x008d
        L_0x0074:
            java.lang.String r0 = java.lang.Integer.toString(r4)
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x0080
            r14 = r5
            goto L_0x008d
        L_0x0080:
            java.lang.String r0 = java.lang.Integer.toString(r3)
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L_0x008c
            r14 = r2
            goto L_0x008d
        L_0x008c:
            r14 = r1
        L_0x008d:
            com.seven.movie.commonservice.ad.bean.ResourceEntity r0 = new com.seven.movie.commonservice.ad.bean.ResourceEntity
            r13 = r0
            r15 = r20
            r16 = r21
            r13.<init>(r14, r15, r16, r18)
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r1.add(r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.player.mvp.uitls.ResolutionUtils.createSupportResource(java.lang.String, java.lang.String, long):java.util.List");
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
