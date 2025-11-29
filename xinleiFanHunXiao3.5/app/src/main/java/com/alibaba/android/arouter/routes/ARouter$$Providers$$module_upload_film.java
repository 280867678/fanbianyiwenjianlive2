package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IProviderGroup;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.uploadfilm.app.service.ConversionRenameServiceImpl;
import com.seven.movie.uploadfilm.app.service.SelectPicServiceImpl;
import com.seven.movie.uploadfilm.app.service.UploadCommunityImpl;
import com.seven.movie.uploadfilm.app.service.UploadInfoServiceImpl;
import com.seven.movie.uploadfilm.app.service.UploadManagerServiceImpl;
import com.seven.movie.uploadfilm.app.service.UploadServiceImpl;
import com.seven.movie.uploadfilm.app.service.UploadVideoServiceImpl;
import java.util.Map;

/* loaded from: classes.dex */
public class ARouter$$Providers$$module_upload_film implements IProviderGroup {
    @Override // com.alibaba.android.arouter.facade.template.IProviderGroup
    public void loadInto(Map<String, RouteMeta> map) {
        map.put("com.seven.movie.commonservice.lvideo.service.ConversionRenameService", RouteMeta.build(RouteType.PROVIDER, ConversionRenameServiceImpl.class, RouterHub.UploadComponent.UPLOAD_CONVERSION_RENAME_SERVICE, "upload", null, -1, Integer.MIN_VALUE));
        map.put("com.seven.movie.commonservice.lvideo.service.SelectPicService", RouteMeta.build(RouteType.PROVIDER, SelectPicServiceImpl.class, RouterHub.UploadComponent.UPLOAD_SELECT_PIC_SERVICE, "upload", null, -1, Integer.MIN_VALUE));
        map.put("com.seven.movie.commonservice.lvideo.service.UploadCommunityService", RouteMeta.build(RouteType.PROVIDER, UploadCommunityImpl.class, RouterHub.UploadComponent.UPLOAD_COMMUNITY_SERVICE, "upload", null, -1, Integer.MIN_VALUE));
        map.put("com.seven.movie.commonservice.uploadfile.service.UploadMinioService", RouteMeta.build(RouteType.PROVIDER, UploadInfoServiceImpl.class, RouterHub.UploadComponent.UPLOAD_INFO_SERVICE, "upload", null, -1, Integer.MIN_VALUE));
        map.put("com.seven.movie.commonservice.lvideo.service.UploadManagerService", RouteMeta.build(RouteType.PROVIDER, UploadManagerServiceImpl.class, RouterHub.UploadComponent.UPLOAD_MANAGER_SERVICE, "upload", null, -1, Integer.MIN_VALUE));
        map.put("com.seven.movie.commonservice.lvideo.service.UploadService", RouteMeta.build(RouteType.PROVIDER, UploadServiceImpl.class, RouterHub.UploadComponent.UPLOAD_SERVICE, "upload", null, -1, Integer.MIN_VALUE));
        map.put("com.seven.movie.commonservice.lvideo.service.UploadVideoNewService", RouteMeta.build(RouteType.PROVIDER, UploadVideoServiceImpl.class, RouterHub.UploadComponent.UPLOAD_VIDEO_SERVICE, "upload", null, -1, Integer.MIN_VALUE));
    }
}
