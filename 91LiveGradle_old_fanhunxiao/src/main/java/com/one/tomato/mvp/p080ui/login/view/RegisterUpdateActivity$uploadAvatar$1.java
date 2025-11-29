package com.one.tomato.mvp.p080ui.login.view;

import android.widget.ImageView;
import com.luck.picture.lib.entity.LocalMedia;
import com.one.tomato.R$id;
import com.one.tomato.utils.TTUtil;
import com.one.tomato.utils.ToastUtil;
import com.one.tomato.utils.image.ImageLoaderUtil;
import com.totfq.liverr.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.one.tomato.mvp.ui.login.view.RegisterUpdateActivity$uploadAvatar$1 */
/* compiled from: RegisterUpdateActivity.kt */
public final class RegisterUpdateActivity$uploadAvatar$1 implements TTUtil.UploadFileToTTListener {
    final /* synthetic */ RegisterUpdateActivity this$0;

    /* JADX WARN: Incorrect args count in method signature: ()V */
    RegisterUpdateActivity$uploadAvatar$1(RegisterUpdateActivity registerUpdateActivity) {
        this.this$0 = registerUpdateActivity;
    }

    @Override // com.one.tomato.utils.TTUtil.UploadFileToTTListener
    public void start() {
        this.this$0.showWaitingDialog();
        this.this$0.tempLocalImg = null;
    }

    @Override // com.one.tomato.utils.TTUtil.UploadFileToTTListener
    public void uploadSuccess(LocalMedia localMedia) {
        Intrinsics.checkParameterIsNotNull(localMedia, "media");
        if (!this.this$0.isDestroyed()) {
            this.this$0.hideWaitingDialog();
            StringBuilder sb = new StringBuilder();
            sb.append("/");
            TTUtil tTUtil = this.this$0.ttUtil;
            if (tTUtil != null) {
                sb.append(tTUtil.getBucketName());
                sb.append("/");
                TTUtil tTUtil2 = this.this$0.ttUtil;
                if (tTUtil2 != null) {
                    sb.append(tTUtil2.getCeph(localMedia));
                    this.this$0.getUserInfo().setAvatar(sb.toString());
                    RegisterUpdateActivity registerUpdateActivity = this.this$0;
                    registerUpdateActivity.tempLocalImg = ((LocalMedia) registerUpdateActivity.selectList.get(0)).getPath();
                    RegisterUpdateActivity registerUpdateActivity2 = this.this$0;
                    ImageLoaderUtil.loadNormalLocalImage(registerUpdateActivity2, (ImageView) registerUpdateActivity2._$_findCachedViewById(R$id.iv_head), this.this$0.tempLocalImg, ImageLoaderUtil.getHeadImageOption((ImageView) this.this$0._$_findCachedViewById(R$id.iv_head)));
                    return;
                }
                Intrinsics.throwNpe();
                throw null;
            }
            Intrinsics.throwNpe();
            throw null;
        }
    }

    @Override // com.one.tomato.utils.TTUtil.UploadFileToTTListener
    public void uploadFail() {
        if (!this.this$0.isDestroyed()) {
            this.this$0.hideWaitingDialog();
            this.this$0.tempLocalImg = null;
            ToastUtil.showCenterToast((int) R.string.common_upload_img_fail);
        }
    }
}
