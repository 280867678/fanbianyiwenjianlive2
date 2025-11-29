package com.seven.movie.commonservice.lvideo.service;

import android.graphics.Bitmap;
import com.seven.movie.commonservice.common.BizService;
import com.seven.movie.commonservice.uploadfile.bean.PhoneMedia;
import com.seven.movie.commonservice.uploadfile.service.CallbackSelectMedia;
import java.util.List;

/* loaded from: classes10.dex */
public interface SelectPicService extends BizService {
    String changeVideoCover(Bitmap bitmap);

    void selectPic(SelectPicCallBack selectPicCallBack);

    void selectPic(Boolean bool, SelectPicCallBack selectPicCallBack);

    void selectPic(Boolean bool, boolean z, SelectPicCallBack selectPicCallBack);

    void selectPicture(int i, List<PhoneMedia> list, CallbackSelectMedia callbackSelectMedia);

    void selectPicture(int i, boolean z, List<PhoneMedia> list, CallbackSelectMedia callbackSelectMedia);

    void selectVideo(PhoneMedia phoneMedia, CallbackSelectMedia callbackSelectMedia);
}
