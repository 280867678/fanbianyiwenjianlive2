package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IProviderGroup;
import com.seven.movie.commonsdk.core.RouterHub.LittleVideoComponent;
import com.seven.movie.lvideo.app.service.LVideoModelServiceImpl;
import com.seven.movie.lvideo.app.service.SharePostServiceImpl;
import com.seven.movie.lvideo.app.service.VideoDataServiceImpl;
import com.seven.movie.lvideo.app.service.VideoDownloadServiceImpl;
import java.util.Map;

public class ARouter$$Providers$$module_little_video implements IProviderGroup {
    public void loadInto(Map<String, RouteMeta> map) {
        map.put("com.seven.movie.commonservice.lvideo.service.LVideoModelService", RouteMeta.build(RouteType.PROVIDER, LVideoModelServiceImpl.class, LittleVideoComponent.LVIDEO_MODEL_SERVICE, "lvideo", null, -1, Integer.MIN_VALUE));
        map.put("com.seven.movie.commonservice.lvideo.service.SharePostService", RouteMeta.build(RouteType.PROVIDER, SharePostServiceImpl.class, LittleVideoComponent.LVIDEO_SHARE_POST, "lvideo", null, -1, Integer.MIN_VALUE));
        map.put("com.seven.movie.commonservice.lvideo.service.VideoDataService", RouteMeta.build(RouteType.PROVIDER, VideoDataServiceImpl.class, LittleVideoComponent.LVIDEO_DATA_SERVICE, "lvideo", null, -1, Integer.MIN_VALUE));
        map.put("com.seven.movie.commonservice.lvideo.service.VideoDownloadModelService", RouteMeta.build(RouteType.PROVIDER, VideoDownloadServiceImpl.class, LittleVideoComponent.LVIDEO_DOWNLOAD_MODEL_SERVICE, "lvideo", null, -1, Integer.MIN_VALUE));
    }
}
