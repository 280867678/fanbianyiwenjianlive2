package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IProviderGroup;
import com.seven.movie.commonsdk.core.RouterHub.UploadComponent;
import com.seven.movie.uploadfilm.app.service.ConversionRenameServiceImpl;
import com.seven.movie.uploadfilm.app.service.SelectPicServiceImpl;
import com.seven.movie.uploadfilm.app.service.UploadCommunityImpl;
import com.seven.movie.uploadfilm.app.service.UploadInfoServiceImpl;
import com.seven.movie.uploadfilm.app.service.UploadManagerServiceImpl;
import com.seven.movie.uploadfilm.app.service.UploadServiceImpl;
import com.seven.movie.uploadfilm.app.service.UploadVideoServiceImpl;
import java.util.Map;

public class ARouter$$Providers$$module_upload_film implements IProviderGroup {
    public void loadInto(Map<String, RouteMeta> map) {
        map.put("com.seven.movie.commonservice.lvideo.service.ConversionRenameService", RouteMeta.build(RouteType.PROVIDER, ConversionRenameServiceImpl.class, UploadComponent.UPLOAD_CONVERSION_RENAME_SERVICE, "upload", null, -1, Integer.MIN_VALUE));
        map.put("com.seven.movie.commonservice.lvideo.service.SelectPicService", RouteMeta.build(RouteType.PROVIDER, SelectPicServiceImpl.class, UploadComponent.UPLOAD_SELECT_PIC_SERVICE, "upload", null, -1, Integer.MIN_VALUE));
        map.put("com.seven.movie.commonservice.lvideo.service.UploadCommunityService", RouteMeta.build(RouteType.PROVIDER, UploadCommunityImpl.class, UploadComponent.UPLOAD_COMMUNITY_SERVICE, "upload", null, -1, Integer.MIN_VALUE));
        map.put("com.seven.movie.commonservice.uploadfile.service.UploadMinioService", RouteMeta.build(RouteType.PROVIDER, UploadInfoServiceImpl.class, UploadComponent.UPLOAD_INFO_SERVICE, "upload", null, -1, Integer.MIN_VALUE));
        map.put("com.seven.movie.commonservice.lvideo.service.UploadManagerService", RouteMeta.build(RouteType.PROVIDER, UploadManagerServiceImpl.class, UploadComponent.UPLOAD_MANAGER_SERVICE, "upload", null, -1, Integer.MIN_VALUE));
        map.put("com.seven.movie.commonservice.lvideo.service.UploadService", RouteMeta.build(RouteType.PROVIDER, UploadServiceImpl.class, UploadComponent.UPLOAD_SERVICE, "upload", null, -1, Integer.MIN_VALUE));
        map.put("com.seven.movie.commonservice.lvideo.service.UploadVideoNewService", RouteMeta.build(RouteType.PROVIDER, UploadVideoServiceImpl.class, UploadComponent.UPLOAD_VIDEO_SERVICE, "upload", null, -1, Integer.MIN_VALUE));
    }
}
