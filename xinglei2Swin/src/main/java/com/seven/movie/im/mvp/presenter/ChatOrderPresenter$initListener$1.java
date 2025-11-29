package com.seven.movie.im.mvp.presenter;

import com.seven.movie.commonservice.im.service.WorkCodeInfoCallBack;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005H\u0016J\u001c\u0010\b\u001a\u00020\u00032\b\u0010\t\u001a\u0004\u0018\u00010\u00052\b\u0010\n\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\u000b"}, d2 = {"com/seven/movie/im/mvp/presenter/ChatOrderPresenter$initListener$1", "Lcom/seven/movie/commonservice/im/service/WorkCodeInfoCallBack;", "getImgInfo", "", "img", "", "getUploadLogName", "name", "getVideoInfo", "videoPath", "coverImg", "module_im_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class ChatOrderPresenter$initListener$1 implements WorkCodeInfoCallBack {
    final /* synthetic */ ChatOrderPresenter this$0;

    ChatOrderPresenter$initListener$1(ChatOrderPresenter chatOrderPresenter) {
        this.this$0 = chatOrderPresenter;
    }

    public void getImgInfo(@Nullable String str) {
        ChatOrderPresenter chatOrderPresenter = this.this$0;
        if (str == null) {
            str = "";
        }
        ChatOrderPresenter.replyMsg$default(chatOrderPresenter, str, 1, null, 4, null);
    }

    public void getVideoInfo(@Nullable String str, @Nullable String str2) {
        ChatOrderPresenter chatOrderPresenter = this.this$0;
        String str3 = "";
        if (str == null) {
            str = str3;
        }
        if (str2 == null) {
            str2 = str3;
        }
        chatOrderPresenter.replyMsg(str, 2, str2);
    }

    public void getUploadLogName(@Nullable String str) {
        ChatOrderPresenter chatOrderPresenter = this.this$0;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("我已经上传日志:");
        stringBuilder.append(str);
        ChatOrderPresenter.replyMsg$default(chatOrderPresenter, stringBuilder.toString(), 0, null, 4, null);
    }
}
