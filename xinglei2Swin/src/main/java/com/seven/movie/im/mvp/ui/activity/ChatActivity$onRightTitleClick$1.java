package com.seven.movie.im.mvp.ui.activity;

import android.os.Bundle;
import com.jess.arms.integration.AppManager;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commonsdk.core.RouterHub.LVideo;
import com.seven.movie.commonsdk.utils.Utils;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.dialog.service.ChatMoreListener;
import com.seven.movie.commonservice.svideo.bean.ShortAuthorRep;
import com.seven.movie.im.mvp.model.db.mrg.ChatMgr;
import com.seven.movie.im.mvp.model.entity.EnterChatResult;
import com.seven.movie.im.mvp.presenter.ChatPresenter;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\b\u0010\u0007\u001a\u00020\u0003H\u0016¨\u0006\b"}, d2 = {"com/seven/movie/im/mvp/ui/activity/ChatActivity$onRightTitleClick$1", "Lcom/seven/movie/commonservice/dialog/service/ChatMoreListener;", "reportUser", "", "toBlackoutUser", "isBlackout", "", "viewUser", "module_im_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class ChatActivity$onRightTitleClick$1 implements ChatMoreListener {
    final /* synthetic */ ChatActivity this$0;

    ChatActivity$onRightTitleClick$1(ChatActivity chatActivity) {
        this.this$0 = chatActivity;
    }

    public void viewUser() {
        String avatarUrl;
        ChatPresenter access$getMPresenter$p;
        ChatMgr mChatMgr;
        EnterChatResult enterChatResult;
        int otherUid;
        ChatPresenter access$getMPresenter$p2;
        ChatMgr mChatMgr2;
        EnterChatResult enterChatResult2;
        Bundle bundle = new Bundle();
        ChatPresenter access$getMPresenter$p3 = ((ChatPresenter) this.this$0.mPresenter);
        String str = null;
        if (access$getMPresenter$p3 != null) {
            ChatMgr mChatMgr3 = access$getMPresenter$p3.getMChatMgr();
            if (mChatMgr3 != null) {
                EnterChatResult enterChatResult3 = mChatMgr3.getEnterChatResult();
                if (enterChatResult3 != null) {
                    avatarUrl = enterChatResult3.getAvatarUrl();
                    access$getMPresenter$p = ((ChatPresenter) this.this$0.mPresenter);
                    if (access$getMPresenter$p != null) {
                        mChatMgr = access$getMPresenter$p.getMChatMgr();
                        if (mChatMgr != null) {
                            enterChatResult = mChatMgr.getEnterChatResult();
                            if (enterChatResult != null) {
                                otherUid = enterChatResult.getOtherUid();
                                access$getMPresenter$p2 = ((ChatPresenter) this.this$0.mPresenter);
                                if (access$getMPresenter$p2 != null) {
                                    mChatMgr2 = access$getMPresenter$p2.getMChatMgr();
                                    if (mChatMgr2 != null) {
                                        enterChatResult2 = mChatMgr2.getEnterChatResult();
                                        if (enterChatResult2 != null) {
                                            str = enterChatResult2.getNickName();
                                        }
                                    }
                                }
                                bundle.putParcelable(ApiConstant.DATA, new ShortAuthorRep(avatarUrl, otherUid, str));
                                bundle.putInt("type", 1);
                                StartActivityUtils.upInfo(bundle);
                            }
                        }
                    }
                    otherUid = 0;
                    access$getMPresenter$p2 = ((ChatPresenter) this.this$0.mPresenter);
                    if (access$getMPresenter$p2 != null) {
                        mChatMgr2 = access$getMPresenter$p2.getMChatMgr();
                        if (mChatMgr2 != null) {
                            enterChatResult2 = mChatMgr2.getEnterChatResult();
                            if (enterChatResult2 != null) {
                                str = enterChatResult2.getNickName();
                            }
                        }
                    }
                    bundle.putParcelable(ApiConstant.DATA, new ShortAuthorRep(avatarUrl, otherUid, str));
                    bundle.putInt("type", 1);
                    StartActivityUtils.upInfo(bundle);
                }
            }
        }
        avatarUrl = null;
        access$getMPresenter$p = ((ChatPresenter) this.this$0.mPresenter);
        if (access$getMPresenter$p != null) {
            mChatMgr = access$getMPresenter$p.getMChatMgr();
            if (mChatMgr != null) {
                enterChatResult = mChatMgr.getEnterChatResult();
                if (enterChatResult != null) {
                    otherUid = enterChatResult.getOtherUid();
                    access$getMPresenter$p2 = ((ChatPresenter) this.this$0.mPresenter);
                    if (access$getMPresenter$p2 != null) {
                        mChatMgr2 = access$getMPresenter$p2.getMChatMgr();
                        if (mChatMgr2 != null) {
                            enterChatResult2 = mChatMgr2.getEnterChatResult();
                            if (enterChatResult2 != null) {
                                str = enterChatResult2.getNickName();
                            }
                        }
                    }
                    bundle.putParcelable(ApiConstant.DATA, new ShortAuthorRep(avatarUrl, otherUid, str));
                    bundle.putInt("type", 1);
                    StartActivityUtils.upInfo(bundle);
                }
            }
        }
        otherUid = 0;
        access$getMPresenter$p2 = ((ChatPresenter) this.this$0.mPresenter);
        if (access$getMPresenter$p2 != null) {
            mChatMgr2 = access$getMPresenter$p2.getMChatMgr();
            if (mChatMgr2 != null) {
                enterChatResult2 = mChatMgr2.getEnterChatResult();
                if (enterChatResult2 != null) {
                    str = enterChatResult2.getNickName();
                }
            }
        }
        bundle.putParcelable(ApiConstant.DATA, new ShortAuthorRep(avatarUrl, otherUid, str));
        bundle.putInt("type", 1);
        StartActivityUtils.upInfo(bundle);
    }

    public void toBlackoutUser(boolean z) {
        ChatPresenter access$getMPresenter$p = ((ChatPresenter) this.this$0.mPresenter);
        if (access$getMPresenter$p != null) {
            access$getMPresenter$p.blackout(z);
        }
    }

    public void reportUser() {
        int otherUid;
        ChatPresenter access$getMPresenter$p;
        ChatMgr mChatMgr;
        EnterChatResult enterChatResult;
        String nickName;
        AppManager appManager;
        Bundle bundle = new Bundle();
        ChatPresenter access$getMPresenter$p2 = ((ChatPresenter) this.this$0.mPresenter);
        if (access$getMPresenter$p2 != null) {
            ChatMgr mChatMgr2 = access$getMPresenter$p2.getMChatMgr();
            if (mChatMgr2 != null) {
                EnterChatResult enterChatResult2 = mChatMgr2.getEnterChatResult();
                if (enterChatResult2 != null) {
                    otherUid = enterChatResult2.getOtherUid();
                    access$getMPresenter$p = ((ChatPresenter) this.this$0.mPresenter);
                    if (access$getMPresenter$p != null) {
                        mChatMgr = access$getMPresenter$p.getMChatMgr();
                        if (mChatMgr != null) {
                            enterChatResult = mChatMgr.getEnterChatResult();
                            if (enterChatResult != null) {
                                nickName = enterChatResult.getNickName();
                                bundle.putInt(ApiConstant.DATA, otherUid);
                                bundle.putString("title", nickName);
                                appManager = AppManager.getAppManager();
                                Intrinsics.checkNotNullExpressionValue(appManager, "AppManager.getAppManager()");
                                Utils.navigation(appManager.getTopActivity(), LVideo.LVIDEO_REPORT_ACTIVITY, bundle);
                            }
                        }
                    }
                    nickName = null;
                    bundle.putInt(ApiConstant.DATA, otherUid);
                    bundle.putString("title", nickName);
                    appManager = AppManager.getAppManager();
                    Intrinsics.checkNotNullExpressionValue(appManager, "AppManager.getAppManager()");
                    Utils.navigation(appManager.getTopActivity(), LVideo.LVIDEO_REPORT_ACTIVITY, bundle);
                }
            }
        }
        otherUid = 0;
        access$getMPresenter$p = ((ChatPresenter) this.this$0.mPresenter);
        if (access$getMPresenter$p != null) {
            mChatMgr = access$getMPresenter$p.getMChatMgr();
            if (mChatMgr != null) {
                enterChatResult = mChatMgr.getEnterChatResult();
                if (enterChatResult != null) {
                    nickName = enterChatResult.getNickName();
                    bundle.putInt(ApiConstant.DATA, otherUid);
                    bundle.putString("title", nickName);
                    appManager = AppManager.getAppManager();
                    Intrinsics.checkNotNullExpressionValue(appManager, "AppManager.getAppManager()");
                    Utils.navigation(appManager.getTopActivity(), LVideo.LVIDEO_REPORT_ACTIVITY, bundle);
                }
            }
        }
        nickName = null;
        bundle.putInt(ApiConstant.DATA, otherUid);
        bundle.putString("title", nickName);
        appManager = AppManager.getAppManager();
        Intrinsics.checkNotNullExpressionValue(appManager, "AppManager.getAppManager()");
        Utils.navigation(appManager.getTopActivity(), LVideo.LVIDEO_REPORT_ACTIVITY, bundle);
    }
}
