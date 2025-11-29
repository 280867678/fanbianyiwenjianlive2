package com.seven.movie.p060ad.app.service;

import android.content.Context;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.common.use.util.ArrayUtils;
import com.seven.movie.common.data.ChannelInfoMgr;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.cache.SystemConfigMrg;
import com.seven.movie.commonservice.cache.entity.SessionNotice;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.common.HBizService;
import com.seven.movie.commonservice.dialog.service.CloseListener;
import com.seven.movie.commonservice.dialog.service.NormalListener;
import com.seven.movie.commonservice.dialog.service.PopupWindowService;
import com.seven.movie.commonservice.hotfix.service.HotfixBizService;
import com.seven.movie.commonservice.p069ad.service.NoticeBizService;
import com.seven.movie.commonservice.p069ad.service.NoticePopManager;
import com.seven.movie.commonservice.p069ad.service.OnNoticeCallBack;
import com.seven.movie.commonservice.systemsetting.bean.ChannelInfop;
import com.seven.movie.commonservice.utils.ARouterUtils;
import java.util.ArrayList;
import java.util.List;

@Route(name = "公告服务", path = RouterHub.ADComponent.FETCH_NOTICE_SERVICE)
/* renamed from: com.seven.movie.ad.app.service.NoticeBizServiceImpl */
/* loaded from: classes8.dex */
public class NoticeBizServiceImpl extends HBizService implements NoticeBizService {
    private PopupWindowService mPopupWindowService;

    @Override // com.seven.movie.commonservice.p069ad.service.NoticeBizService
    public void popNotice(Context context) {
    }

    @Override // com.seven.movie.commonservice.common.HBizService, com.alibaba.android.arouter.facade.template.IProvider
    public void init(Context context) {
        super.init(context);
        this.mPopupWindowService = (PopupWindowService) ARouterUtils.convertServiceForUri(RouterHub.DialogComponent.POPUP_WINDOW_SERVICE);
    }

    @Override // com.seven.movie.commonservice.p069ad.service.NoticeBizService
    public void initPopData(Context context) {
        NoticePopManager.getInstance().push(NoticeLoader.getInstance().fetchAllPop());
        if (!SystemConfigMrg.INSTANCE.isOpenNewUpgrade()) {
            ChannelInfop channelInfo = ChannelInfoMgr.getChannelInfo();
            if (channelInfo.isUpgrade()) {
                NoticePopManager.getInstance().pushPop(channelInfo);
            }
        } else if (SystemConfigMrg.INSTANCE.getApkUpgrade().isApkUpgrade()) {
            NoticePopManager.getInstance().pushPop(NoticePopManager.NOTICE_POP_NEW_UPGRADE);
        }
        ((HotfixBizService) ARouterUtils.convertServiceForUri(RouterHub.HotfixComponent.BIZ_SERVICE)).loadHotfix();
        NoticePopManager.getInstance().nextPop(context);
    }

    @Override // com.seven.movie.commonservice.p069ad.service.NoticeBizService
    public List<SessionNotice> fetchTopNotice() {
        return NoticeLoader.getInstance().fetchTop();
    }

    @Override // com.seven.movie.commonservice.p069ad.service.NoticeBizService
    public void touristRegisterGuide(Context context) {
        showPopNotice(context, NoticeLoader.getInstance().fetchTouristNotice());
    }

    @Override // com.seven.movie.commonservice.p069ad.service.NoticeBizService
    public void registerGuide(Context context) {
        NoticePopManager.getInstance().pushLast(NoticeLoader.getInstance().fetchRegisterSuccess());
        NoticePopManager.getInstance().setHasNewGroupPop(true);
    }

    @Override // com.seven.movie.commonservice.p069ad.service.NoticeBizService
    public void watchCountFinish(Context context) {
        if (SessionManager.getDefault().getSessionUser().getViewElse() == 0 && !SessionManager.getDefault().getSessionUser().isViewNoLimit()) {
            NoticePopManager.getInstance().push(NoticeLoader.getInstance().fetchWatchCountFinish());
        }
    }

    @Override // com.seven.movie.commonservice.p069ad.service.NoticeBizService
    public void funcPagePop(int i) {
        NoticePopManager.getInstance().push(NoticeLoader.getInstance().fetchFuncPageById(i));
        NoticePopManager.getInstance().setHasNewGroupPop(true);
    }

    @Override // com.seven.movie.commonservice.p069ad.service.NoticeBizService
    public List<SessionNotice> noticeDataForPageId(int i) {
        return NoticeLoader.getInstance().fetchFuncPageById(i);
    }

    @Override // com.seven.movie.commonservice.p069ad.service.NoticeBizService
    public void popNotice(Context context, OnNoticeCallBack onNoticeCallBack) {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(NoticeLoader.getInstance().fetchPop());
        if (!SessionManager.getDefault().isLogin()) {
            arrayList.addAll(NoticeLoader.getInstance().fetchTouristNotice());
        }
    }

    @Override // com.seven.movie.commonservice.p069ad.service.NoticeBizService
    public List<SessionNotice> fetchCommunityNotice() {
        return NoticeLoader.getInstance().getCommunityNotices();
    }

    private void showPopNotice(final Context context, final List<SessionNotice> list) {
        if (!ArrayUtils.isEmpty(list)) {
            SessionNotice sessionNotice = list.get(0);
            if (sessionNotice.getNoticeType() == 2) {
                this.mPopupWindowService.homeNoticePop(context, sessionNotice.getFile(), sessionNotice.isParamsSwitch(), sessionNotice.getTargetWay() == 1, sessionNotice.getButtonConfig(), new NormalListener() { // from class: com.seven.movie.ad.app.service.NoticeBizServiceImpl.1
                    @Override // com.seven.movie.commonservice.dialog.service.NormalListener
                    public void onClick() {
                        NoticeBizServiceImpl.this.ctlRecursivePop(context, list);
                    }
                });
                return;
            }
            noticeForPic(context, sessionNotice, new CloseListener() { // from class: com.seven.movie.ad.app.service.NoticeBizServiceImpl.2
                @Override // com.seven.movie.commonservice.dialog.service.CloseListener
                public void onClose() {
                    NoticeBizServiceImpl.this.ctlRecursivePop(context, list);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ctlRecursivePop(Context context, List<SessionNotice> list) {
        if (list.size() > 0) {
            list.remove(0);
        }
        showPopNotice(context, list);
    }

    public void noticeForPic(final Context context, final SessionNotice sessionNotice, final CloseListener closeListener) {
        if (sessionNotice != null) {
            this.mPopupWindowService.showNoticePop(context, sessionNotice.getFile(), new NormalListener() { // from class: com.seven.movie.ad.app.service.NoticeBizServiceImpl.3
                @Override // com.seven.movie.commonservice.dialog.service.NormalListener
                public void onClick() {
                    new AdNavigation(context).adNavigation(sessionNotice.convertAD());
                    CloseListener closeListener2 = closeListener;
                    if (closeListener2 != null) {
                        closeListener2.onClose();
                    }
                }
            }, closeListener);
        }
    }
}
