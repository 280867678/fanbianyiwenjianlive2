package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IRouteGroup;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.lvideo.app.service.LVideoModelServiceImpl;
import com.seven.movie.lvideo.app.service.SharePostServiceImpl;
import com.seven.movie.lvideo.app.service.VideoDataServiceImpl;
import com.seven.movie.lvideo.app.service.VideoDownloadServiceImpl;
import java.util.Map;

/* loaded from: classes.dex */
public class ARouter$$Group$$lvideo implements IRouteGroup {
    @Override // com.alibaba.android.arouter.facade.template.IRouteGroup
    public void loadInto(Map<String, RouteMeta> map) {
        map.put(RouterHub.LittleVideoComponent.LVIDEO_MODEL_SERVICE, RouteMeta.build(RouteType.PROVIDER, LVideoModelServiceImpl.class, "/lvideo/service/lvideomodelserviceimpl", "lvideo", null, -1, Integer.MIN_VALUE));
        map.put(RouterHub.LittleVideoComponent.LVIDEO_SHARE_POST, RouteMeta.build(RouteType.PROVIDER, SharePostServiceImpl.class, "/lvideo/service/sharepostserviceimpl", "lvideo", null, -1, Integer.MIN_VALUE));
        map.put(RouterHub.LittleVideoComponent.LVIDEO_DATA_SERVICE, RouteMeta.build(RouteType.PROVIDER, VideoDataServiceImpl.class, "/lvideo/service/videodataserviceimpl", "lvideo", null, -1, Integer.MIN_VALUE));
        map.put(RouterHub.LittleVideoComponent.LVIDEO_DOWNLOAD_MODEL_SERVICE, RouteMeta.build(RouteType.PROVIDER, VideoDownloadServiceImpl.class, "/lvideo/service/videodownloadserviceimpl", "lvideo", null, -1, Integer.MIN_VALUE));
    }
}
