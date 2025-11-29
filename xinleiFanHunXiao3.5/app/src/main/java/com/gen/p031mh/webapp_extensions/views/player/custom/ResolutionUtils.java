package com.gen.p031mh.webapp_extensions.views.player.custom;

import com.seven.movie.commonservice.p069ad.bean.VideoType;
import java.util.List;

/* renamed from: com.gen.mh.webapp_extensions.views.player.custom.ResolutionUtils */
/* loaded from: classes7.dex */
public class ResolutionUtils {
    public static String getKeyByResource(int i) {
        return i != 1 ? i != 2 ? i != 3 ? i != 4 ? "" : VideoType.TYPE_V1080P_RESOLUTIO : VideoType.TYPE_V720P_RESOLUTIO : VideoType.TYPE_V480P_RESOLUTIO : VideoType.TYPE_V360P_RESOLUTION;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static int getResolutionByKey(String str) {
        char c;
        switch (str.hashCode()) {
            case 1572803:
                if (str.equals(VideoType.TYPE_V360P_RESOLUTION)) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case 1604516:
                if (str.equals(VideoType.TYPE_V480P_RESOLUTIO)) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case 1688123:
                if (str.equals(VideoType.TYPE_V720P_RESOLUTIO)) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case 46737881:
                if (str.equals(VideoType.TYPE_V1080P_RESOLUTIO)) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        if (c != 0) {
            if (c == 1) {
                return 2;
            }
            if (c == 2) {
                return 3;
            }
            if (c == 3) {
                return 4;
            }
        }
        return 1;
    }

    public static ResourceEntity getResourceByResolution(List<ResourceEntity> list, int i) {
        if (list == null || list.size() == 0) {
            return null;
        }
        ResourceEntity resourceEntity = list.get(0);
        for (ResourceEntity resourceEntity2 : list) {
            if (resourceEntity2.getResolution() == i) {
                resourceEntity = resourceEntity2;
            }
        }
        return resourceEntity;
    }
}
