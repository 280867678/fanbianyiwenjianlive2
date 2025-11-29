package com.seven.movie.uploadfilm.app.service;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.common.use.util.ArrayUtils;
import com.jess.arms.integration.AppManager;
import com.luck.picture.lib.config.PictureMimeType;
import com.luck.picture.lib.entity.LocalMedia;
import com.seven.movie.commonres.utils.FileUtil;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.common.HBizService;
import com.seven.movie.commonservice.lvideo.service.SelectPicCallBack;
import com.seven.movie.commonservice.lvideo.service.SelectPicService;
import com.seven.movie.commonservice.uploadfile.bean.PhoneMedia;
import com.seven.movie.commonservice.uploadfile.service.CallbackSelectMedia;
import com.seven.movie.uploadfilm.app.utils.VideoCtlManager;
import com.seven.movie.uploadfilm.mvp.model.data.PicManager;
import java.util.ArrayList;
import java.util.List;

@Route(name = "图片选择", path = RouterHub.UploadComponent.UPLOAD_SELECT_PIC_SERVICE)
/* loaded from: classes6.dex */
public class SelectPicServiceImpl extends HBizService implements SelectPicService {
    private ChoosePictureMedia mChoosePictureMedia;

    @Override // com.seven.movie.commonservice.common.HBizService, com.alibaba.android.arouter.facade.template.IProvider
    public void init(Context context) {
        super.init(context);
        this.mChoosePictureMedia = new ChoosePictureMedia();
    }

    @Override // com.seven.movie.commonservice.lvideo.service.SelectPicService
    public void selectPic(SelectPicCallBack selectPicCallBack) {
        selectPic(false, selectPicCallBack);
    }

    @Override // com.seven.movie.commonservice.lvideo.service.SelectPicService
    public void selectPic(Boolean bool, SelectPicCallBack selectPicCallBack) {
        selectPic(bool, bool.booleanValue(), selectPicCallBack);
    }

    @Override // com.seven.movie.commonservice.lvideo.service.SelectPicService
    public void selectPic(Boolean bool, boolean z, final SelectPicCallBack selectPicCallBack) {
        PicManager.getInstance().initPicSelectInfo(AppManager.getAppManager().getTopActivity(), bool.booleanValue(), z);
        PicManager.getInstance().setPicListener(new PicManager.SelectPicListener() { // from class: com.seven.movie.uploadfilm.app.service.SelectPicServiceImpl.1
            @Override // com.seven.movie.uploadfilm.mvp.model.data.PicManager.SelectPicListener
            public /* synthetic */ void getSelectData(List<LocalMedia> list) {
                PicManager.SelectPicListener.CC.$default$getSelectData(this, list);
            }

            @Override // com.seven.movie.uploadfilm.mvp.model.data.PicManager.SelectPicListener
            public void getSelectData(LocalMedia localMedia) {
                String str;
                if (localMedia.isCut() && !localMedia.isCompressed()) {
                    str = localMedia.getCutPath();
                } else if (localMedia.isCompressed() || (localMedia.isCut() && localMedia.isCompressed())) {
                    str = localMedia.getCompressPath();
                } else {
                    str = localMedia.getPath();
                }
                if (PictureMimeType.isContent(str) && !localMedia.isCut() && !localMedia.isCompressed()) {
                    str = FileUtil.getRealPathFromURI(AppManager.getAppManager().getTopActivity(), Uri.parse(str));
                }
                selectPicCallBack.getPicPath(str);
            }

            @Override // com.seven.movie.uploadfilm.mvp.model.data.PicManager.SelectPicListener
            public void cancel() {
                selectPicCallBack.cancel();
            }
        });
    }

    @Override // com.seven.movie.commonservice.lvideo.service.SelectPicService
    public void selectPicture(int i, List<PhoneMedia> list, CallbackSelectMedia callbackSelectMedia) {
        if (ArrayUtils.isEmpty(list)) {
            this.mChoosePictureMedia.setPhoneMedias(new ArrayList());
        } else {
            this.mChoosePictureMedia.setPhoneMedias(list);
        }
        this.mChoosePictureMedia.setSelectNum(i);
        this.mChoosePictureMedia.setCallbackSelectMedia(callbackSelectMedia);
        this.mChoosePictureMedia.openChooseMedia(1);
    }

    @Override // com.seven.movie.commonservice.lvideo.service.SelectPicService
    public void selectPicture(int i, boolean z, List<PhoneMedia> list, CallbackSelectMedia callbackSelectMedia) {
        if (ArrayUtils.isEmpty(list)) {
            this.mChoosePictureMedia.setPhoneMedias(new ArrayList());
        } else {
            this.mChoosePictureMedia.setPhoneMedias(list);
        }
        this.mChoosePictureMedia.setSelectNum(i);
        this.mChoosePictureMedia.setCallbackSelectMedia(callbackSelectMedia);
        this.mChoosePictureMedia.openChooseMedia(1, z);
    }

    @Override // com.seven.movie.commonservice.lvideo.service.SelectPicService
    public void selectVideo(PhoneMedia phoneMedia, CallbackSelectMedia callbackSelectMedia) {
        this.mChoosePictureMedia.setCallbackSelectMedia(callbackSelectMedia);
        this.mChoosePictureMedia.openVideoMedia(phoneMedia);
    }

    @Override // com.seven.movie.commonservice.lvideo.service.SelectPicService
    public String changeVideoCover(Bitmap bitmap) {
        VideoCtlManager.INSTANCE.changeCoverVideo(bitmap);
        return VideoCtlManager.INSTANCE.getCoverVideoPath();
    }
}
