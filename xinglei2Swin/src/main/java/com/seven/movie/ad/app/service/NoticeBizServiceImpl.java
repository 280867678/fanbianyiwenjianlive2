package com.seven.movie.ad.app.service;

import android.content.Context;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.common.use.util.ArrayUtils;
import com.seven.movie.common.data.ChannelInfoMgr;
import com.seven.movie.commonsdk.core.RouterHub.DialogComponent;
import com.seven.movie.commonsdk.core.RouterHub.HotfixComponent;
import com.seven.movie.commonservice.ad.service.NoticeBizService;
import com.seven.movie.commonservice.ad.service.NoticePopManager;
import com.seven.movie.commonservice.ad.service.OnNoticeCallBack;
import com.seven.movie.commonservice.cache.entity.SessionNotice;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.common.HBizService;
import com.seven.movie.commonservice.dialog.service.CloseListener;
import com.seven.movie.commonservice.dialog.service.NormalListener;
import com.seven.movie.commonservice.dialog.service.PopupWindowService;
import com.seven.movie.commonservice.hotfix.service.HotfixBizService;
import com.seven.movie.commonservice.systemsetting.bean.ChannelInfop;
import com.seven.movie.commonservice.utils.ARouterUtils;
import java.util.ArrayList;
import java.util.List;

@Route(name = "公告服务", path = "/ad/service/NoticeBizService")
public class NoticeBizServiceImpl extends HBizService implements NoticeBizService {
    private PopupWindowService mPopupWindowService;

    public void popNotice(Context context) {
    }

    public void init(Context context) {
        super.init(context);
        this.mPopupWindowService = (PopupWindowService) ARouterUtils.convertServiceForUri(DialogComponent.POPUP_WINDOW_SERVICE);
    }

    public void initPopData(Context context) {
        NoticePopManager.getInstance().push(NoticeLoader.getInstance().fetchAllPop());
        ChannelInfop channelInfo = ChannelInfoMgr.getChannelInfo();
        if (channelInfo.isUpgrade()) {
            NoticePopManager.getInstance().pushPop(channelInfo);
        }
        ((HotfixBizService) ARouterUtils.convertServiceForUri(HotfixComponent.BIZ_SERVICE)).loadHotfix();
        NoticePopManager.getInstance().nextPop(context);
    }

    public List<SessionNotice> fetchTopNotice() {
        return NoticeLoader.getInstance().fetchTop();
    }

    public void touristRegisterGuide(Context context) {
        showPopNotice(context, NoticeLoader.getInstance().fetchTouristNotice());
    }

    public void registerGuide(Context context) {
        NoticePopManager.getInstance().pushLast(NoticeLoader.getInstance().fetchRegisterSuccess());
        NoticePopManager.getInstance().setHasNewGroupPop(true);
    }

    public void watchCountFinish(Context context) {
        if (SessionManager.getDefault().getSessionUser().getViewElse() == null && SessionManager.getDefault().getSessionUser().isViewNoLimit() == null) {
            NoticePopManager.getInstance().push(NoticeLoader.getInstance().fetchWatchCountFinish());
        }
    }

    public void funcPagePop(int i) {
        NoticePopManager.getInstance().push(NoticeLoader.getInstance().fetchFuncPageById(i));
        NoticePopManager.getInstance().setHasNewGroupPop(true);
    }

    public List<SessionNotice> noticeDataForPageId(int i) {
        return NoticeLoader.getInstance().fetchFuncPageById(i);
    }

    public void popNotice(Context context, OnNoticeCallBack onNoticeCallBack) {
        context = new ArrayList();
        context.addAll(NoticeLoader.getInstance().fetchPop());
        if (SessionManager.getDefault().isLogin() == null) {
            context.addAll(NoticeLoader.getInstance().fetchTouristNotice());
        }
    }

    public List<SessionNotice> fetchCommunityNotice() {
        return NoticeLoader.getInstance().getCommunityNotices();
    }

    private void showPopNotice(final Context context, final List<SessionNotice> list) {
        if (!ArrayUtils.isEmpty(list)) {
            SessionNotice sessionNotice = (SessionNotice) list.get(0);
            if (sessionNotice.getNoticeType() == 2) {
                this.mPopupWindowService.homeNoticePop(context, sessionNotice.getFile(), sessionNotice.isParamsSwitch(), sessionNotice.getTargetWay() == 1, sessionNotice.getButtonConfig(), new NormalListener() {
                    public void onClick() {
                        NoticeBizServiceImpl.this.ctlRecursivePop(context, list);
                    }
                });
            } else {
                noticeForPic(context, sessionNotice, new CloseListener() {
                    public void onClose() {
                        NoticeBizServiceImpl.this.ctlRecursivePop(context, list);
                    }
                });
            }
        }
    }

    private void ctlRecursivePop(Context context, List<SessionNotice> list) {
        if (list.size() > 0) {
            list.remove(0);
        }
        showPopNotice(context, list);
    }

    public void noticeForPic(final Context context, final SessionNotice sessionNotice, final CloseListener closeListener) {
        if (sessionNotice != null) {
            this.mPopupWindowService.showNoticePop(context, sessionNotice.getFile(), new NormalListener() {
                public void onClick() {
                    new AdNavigation(context).adNavigation(sessionNotice.convertAD());
                    CloseListener closeListener = closeListener;
                    if (closeListener != null) {
                        closeListener.onClose();
                    }
                }
            }, closeListener);
        }
    }
}
