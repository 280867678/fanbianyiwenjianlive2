package com.one.tomato.mvp.p080ui.feedback.view;

import com.luck.picture.lib.entity.LocalMedia;
import com.one.tomato.utils.TTUtil;
import com.one.tomato.utils.ToastUtil;
import com.totfq.liverr.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.one.tomato.mvp.ui.feedback.view.FeedbackRechargeActivity$uploadImg$1 */
/* compiled from: FeedbackRechargeActivity.kt */
public final class FeedbackRechargeActivity$uploadImg$1 implements TTUtil.UploadFileToTTListener {
    final /* synthetic */ FeedbackRechargeActivity this$0;

    /* JADX WARN: Incorrect args count in method signature: ()V */
    FeedbackRechargeActivity$uploadImg$1(FeedbackRechargeActivity feedbackRechargeActivity) {
        this.this$0 = feedbackRechargeActivity;
    }

    @Override // com.one.tomato.utils.TTUtil.UploadFileToTTListener
    public void start() {
        this.this$0.showWaitingDialog();
    }

    @Override // com.one.tomato.utils.TTUtil.UploadFileToTTListener
    public void uploadSuccess(LocalMedia localMedia) {
        Intrinsics.checkParameterIsNotNull(localMedia, "media");
        FeedbackRechargeActivity.access$getUploadSuccessList$p(this.this$0).add(localMedia);
        if (FeedbackRechargeActivity.access$getUploadSuccessList$p(this.this$0).size() == FeedbackRechargeActivity.access$getSelectList$p(this.this$0).size() - 1) {
            StringBuilder sb = new StringBuilder();
            int size = FeedbackRechargeActivity.access$getUploadSuccessList$p(this.this$0).size();
            for (int i = 0; i < size; i++) {
                Object obj = FeedbackRechargeActivity.access$getUploadSuccessList$p(this.this$0).get(i);
                Intrinsics.checkExpressionValueIsNotNull(obj, "uploadSuccessList[i]");
                LocalMedia localMedia2 = (LocalMedia) obj;
                TTUtil access$getTtUtil$p = FeedbackRechargeActivity.access$getTtUtil$p(this.this$0);
                if (access$getTtUtil$p != null) {
                    String ceph = access$getTtUtil$p.getCeph(localMedia2);
                    sb.append("/");
                    TTUtil access$getTtUtil$p2 = FeedbackRechargeActivity.access$getTtUtil$p(this.this$0);
                    if (access$getTtUtil$p2 != null) {
                        sb.append(access$getTtUtil$p2.getBucketName());
                        sb.append("/");
                        sb.append(ceph);
                        if (i < FeedbackRechargeActivity.access$getUploadSuccessList$p(this.this$0).size() - 1) {
                            sb.append(";");
                        }
                    } else {
                        Intrinsics.throwNpe();
                        throw null;
                    }
                } else {
                    Intrinsics.throwNpe();
                    throw null;
                }
            }
            FeedbackRechargeActivity feedbackRechargeActivity = this.this$0;
            String sb2 = sb.toString();
            Intrinsics.checkExpressionValueIsNotNull(sb2, "urlBuilder.toString()");
            FeedbackRechargeActivity.access$setImgUrl$p(feedbackRechargeActivity, sb2);
            FeedbackRechargeActivity.access$submit(this.this$0);
        }
    }

    @Override // com.one.tomato.utils.TTUtil.UploadFileToTTListener
    public void uploadFail() {
        this.this$0.hideWaitingDialog();
        ToastUtil.showCenterToast((int) R.string.common_upload_img_fail);
    }
}
