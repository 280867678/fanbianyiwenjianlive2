package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IRouteGroup;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.uploadfilm.app.service.ConversionRenameServiceImpl;
import com.seven.movie.uploadfilm.app.service.SelectPicServiceImpl;
import com.seven.movie.uploadfilm.app.service.UploadCommunityImpl;
import com.seven.movie.uploadfilm.app.service.UploadInfoServiceImpl;
import com.seven.movie.uploadfilm.app.service.UploadManagerServiceImpl;
import com.seven.movie.uploadfilm.app.service.UploadServiceImpl;
import com.seven.movie.uploadfilm.app.service.UploadVideoServiceImpl;
import com.seven.movie.uploadfilm.mvp.p111ui.activity.UploadTipsActivity;
import com.seven.movie.uploadfilm.mvp.p111ui.activity.UploadTipsPcActivity;
import java.util.Map;

/* loaded from: classes.dex */
public class ARouter$$Group$$upload implements IRouteGroup {
    @Override // com.alibaba.android.arouter.facade.template.IRouteGroup
    public void loadInto(Map<String, RouteMeta> map) {
        map.put(RouterHub.UploadComponent.UPLOAD_CONVERSION_RENAME_SERVICE, RouteMeta.build(RouteType.PROVIDER, ConversionRenameServiceImpl.class, "/upload/service/conversionrenameserviceimpl", "upload", null, -1, Integer.MIN_VALUE));
        map.put(RouterHub.UploadComponent.UPLOAD_SELECT_PIC_SERVICE, RouteMeta.build(RouteType.PROVIDER, SelectPicServiceImpl.class, "/upload/service/selectpicserviceimpl", "upload", null, -1, Integer.MIN_VALUE));
        map.put(RouterHub.UploadComponent.UPLOAD_COMMUNITY_SERVICE, RouteMeta.build(RouteType.PROVIDER, UploadCommunityImpl.class, "/upload/service/uploadcommunityimpl", "upload", null, -1, Integer.MIN_VALUE));
        map.put(RouterHub.UploadComponent.UPLOAD_INFO_SERVICE, RouteMeta.build(RouteType.PROVIDER, UploadInfoServiceImpl.class, "/upload/service/uploadinfoserviceimpl", "upload", null, -1, Integer.MIN_VALUE));
        map.put(RouterHub.UploadComponent.UPLOAD_MANAGER_SERVICE, RouteMeta.build(RouteType.PROVIDER, UploadManagerServiceImpl.class, "/upload/service/uploadmanagerserviceimpl", "upload", null, -1, Integer.MIN_VALUE));
        map.put(RouterHub.UploadComponent.UPLOAD_SERVICE, RouteMeta.build(RouteType.PROVIDER, UploadServiceImpl.class, "/upload/service/uploadserviceimpl", "upload", null, -1, Integer.MIN_VALUE));
        map.put(RouterHub.UploadComponent.UPLOAD_TIPS_SERVICE, RouteMeta.build(RouteType.ACTIVITY, UploadTipsActivity.class, "/upload/service/uploadtipsactivity", "upload", null, -1, Integer.MIN_VALUE));
        map.put(RouterHub.UploadComponent.UPLOAD_TIPS_PC_SERVICE, RouteMeta.build(RouteType.ACTIVITY, UploadTipsPcActivity.class, "/upload/service/uploadtipspcactivity", "upload", null, -1, Integer.MIN_VALUE));
        map.put(RouterHub.UploadComponent.UPLOAD_VIDEO_SERVICE, RouteMeta.build(RouteType.PROVIDER, UploadVideoServiceImpl.class, "/upload/service/uploadvideoserviceimpl", "upload", null, -1, Integer.MIN_VALUE));
    }
}
