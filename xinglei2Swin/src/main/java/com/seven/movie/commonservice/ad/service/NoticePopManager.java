package com.seven.movie.commonservice.ad.service;

import android.content.Context;
import com.common.use.util.ArrayUtils;
import com.common.use.util.StringUtils;
import com.seven.movie.commonsdk.core.RouterHub.ADComponent;
import com.seven.movie.commonsdk.core.RouterHub.DialogComponent;
import com.seven.movie.commonsdk.core.RouterHub.UpdateComponent;
import com.seven.movie.commonservice.cache.entity.SessionNotice;
import com.seven.movie.commonservice.dialog.service.CloseListener;
import com.seven.movie.commonservice.dialog.service.NormalListener;
import com.seven.movie.commonservice.dialog.service.PopupWindowService;
import com.seven.movie.commonservice.systemsetting.bean.ChannelErrorInfo;
import com.seven.movie.commonservice.systemsetting.bean.ChannelInfop;
import com.seven.movie.commonservice.update.service.UpdateService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import java.util.List;
import java.util.Stack;

public class NoticePopManager<T> {
    public static final String NOTICE_POP_HOTFIX = "notice_pop_hotfix";
    public static final String VERIFICATION_CODE = "verification_code";
    private static NoticePopManager instance;
    private boolean hasNewGroupPop;
    private ADBizService mADService;
    private PopupWindowService mPopupWindowService;
    private UpdateService mUpdateService;
    private Stack<T> sessionNoticeStack = new Stack();

    static /* synthetic */ void lambda$nextPop$0() {
    }

    public static NoticePopManager getInstance() {
        if (instance == null) {
            instance = new NoticePopManager();
        }
        return instance;
    }

    public void init() {
        this.mPopupWindowService = (PopupWindowService) ARouterUtils.convertServiceForUri(DialogComponent.POPUP_WINDOW_SERVICE);
        this.mADService = (ADBizService) ARouterUtils.convertServiceForUri(ADComponent.FETCH_AD_SERVICE);
        this.mUpdateService = (UpdateService) ARouterUtils.convertServiceForUri(UpdateComponent.UPDATE_SERVICE);
    }

    public void push(List<T> list) {
        if (!ArrayUtils.isEmpty(list)) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.sessionNoticeStack.push(list.get(size));
            }
        }
    }

    public void pushHeader(T t) {
        if (t != null) {
            if (t instanceof List) {
                List list = (List) t;
                for (int size = list.size() - 1; size >= 0; size--) {
                    this.sessionNoticeStack.add(0, list.get(size));
                }
            } else {
                this.sessionNoticeStack.add(0, t);
            }
        }
    }

    public void pushLast(T t) {
        if (t != null) {
            int size = this.sessionNoticeStack.size();
            int i = size - 1;
            if (size == 0) {
                i = 0;
            }
            if (t instanceof List) {
                List list = (List) t;
                for (size = list.size() - 1; size >= 0; size--) {
                    this.sessionNoticeStack.add(i, list.get(size));
                    i++;
                }
            } else {
                this.sessionNoticeStack.add(i, t);
            }
        }
    }

    public void pushPop(T t) {
        if (t != null) {
            this.sessionNoticeStack.push(t);
        }
    }

    public void nextPop(final Context context) {
        if (!this.sessionNoticeStack.isEmpty() && !this.hasNewGroupPop) {
            Object pop = this.sessionNoticeStack.pop();
            if (pop instanceof NormalListener) {
                ((NormalListener) pop).onClick();
            } else if (pop instanceof SessionNotice) {
                SessionNotice sessionNotice = (SessionNotice) pop;
                if (sessionNotice.getNoticeType() == 2) {
                    noticeForSelfWidget(context, sessionNotice);
                } else {
                    noticeForPic(context, sessionNotice);
                }
            } else if (pop instanceof ChannelInfop) {
                this.mUpdateService.upgradeView(context, (ChannelInfop) pop, new NormalListener() {
                    public void onClick() {
                        NoticePopManager.this.nextPop(context);
                    }
                });
            } else if (pop instanceof ChannelErrorInfo) {
                this.mUpdateService.upgradeView(context, (ChannelErrorInfo) pop, -$$Lambda$NoticePopManager$bXbnPrILrfxko6_u2X7NRimPuBk.INSTANCE);
            } else if (pop instanceof String) {
                showPopNoticeForKey((String) pop, context);
            }
        }
    }

    private void showPopNoticeForKey(String str, final Context context) {
        if (!StringUtils.isEmpty(str) && this.mPopupWindowService != null) {
            if (StringUtils.equalsIgnoreCase(str, VERIFICATION_CODE)) {
                this.mPopupWindowService.verificationView(context, new NormalListener() {
                    public void onClick() {
                        NoticePopManager.this.nextPop(context);
                    }
                });
            } else if (StringUtils.equalsIgnoreCase(str, NOTICE_POP_HOTFIX) != null) {
                this.mPopupWindowService.hotfixView(context, 12);
            }
        }
    }

    public void nextNewGroupPop(Context context) {
        if (this.hasNewGroupPop) {
            this.hasNewGroupPop = false;
            nextPop(context);
        }
    }

    private void noticeForPic(final Context context, final SessionNotice sessionNotice) {
        if (this.mPopupWindowService != null && sessionNotice != null) {
            this.mPopupWindowService.showNoticePop(context, sessionNotice.getFile(), new NormalListener() {
                public void onClick() {
                    NoticePopManager.this.mADService.doAdsNavigation(context, sessionNotice.convertAD());
                    NoticePopManager.this.nextNewGroupPop(context);
                }
            }, new CloseListener() {
                public void onClose() {
                    NoticePopManager.this.nextPop(context);
                }
            });
        }
    }

    private void noticeForSelfWidget(final Context context, SessionNotice sessionNotice) {
        if (this.mPopupWindowService != null) {
            this.mPopupWindowService.homeNoticePop(context, sessionNotice.getFile(), sessionNotice.isParamsSwitch(), sessionNotice.getTargetWay() == 1, sessionNotice.getButtonConfig(), new NormalListener() {
                public void onClick() {
                    NoticePopManager.this.nextPop(context);
                }
            });
        }
    }

    public void setHasNewGroupPop(boolean z) {
        this.hasNewGroupPop = z;
    }

    public Stack<T> getSessionNoticeStack() {
        if (this.sessionNoticeStack == null) {
            this.sessionNoticeStack = new Stack();
        }
        return this.sessionNoticeStack;
    }
}
