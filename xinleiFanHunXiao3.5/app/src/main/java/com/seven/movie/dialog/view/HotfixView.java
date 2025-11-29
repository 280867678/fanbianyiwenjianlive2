package com.seven.movie.dialog.view;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import com.flyco.roundview.RoundTextView;
import com.jess.arms.integration.AppManager;
import com.lxj.xpopup.core.CenterPopupView;
import com.seven.movie.common.data.ChannelInfoMgr;
import com.seven.movie.commonres.utils.DisplayUtil;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.common.BizCallback;
import com.seven.movie.commonservice.hotfix.service.HotfixBizService;
import com.seven.movie.commonservice.systemsetting.bean.ChannelInfop;
import com.seven.movie.commonservice.systemsetting.bean.HotfixPatch;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.dialog.C4417R;
import com.tencent.smtt.sdk.TbsListener;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u0017\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J\b\u0010\u000b\u001a\u00020\u0005H\u0014J\b\u0010\f\u001a\u00020\rH\u0014J\b\u0010\u000e\u001a\u00020\rH\u0002J\b\u0010\u000f\u001a\u00020\rH\u0002J\u0010\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\u0005H\u0002J\u0010\u0010\u0011\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u0005H\u0002R\u000e\u0010\b\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0013"}, m104d2 = {"Lcom/seven/movie/dialog/view/HotfixView;", "Lcom/lxj/xpopup/core/CenterPopupView;", "context", "Landroid/content/Context;", "hotfixViewType", "", "(Landroid/content/Context;I)V", "(Landroid/content/Context;)V", "hotfixStatus", "mHotfixBizService", "Lcom/seven/movie/commonservice/hotfix/service/HotfixBizService;", "getImplLayoutId", "init", "", "initWidget", "showHotfixContent", "showHotfixView", "showLoadHotfixStatus", "Companion", "module_dialog_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes11.dex */
public final class HotfixView extends CenterPopupView {
    public static final Companion Companion = new Companion(null);
    public static final int HOTFIX_STATUS_FINISH = 3;
    public static final int HOTFIX_STATUS_NORMAL = 1;
    public static final int HOTFIX_STATUS_UPDATE = 2;
    public static final int HOTFIX_VIEW_TYPE_DOWNLOAD = 11;
    public static final int HOTFIX_VIEW_TYPE_FINISH = 12;
    private HashMap _$_findViewCache;
    private int hotfixStatus;
    private int hotfixViewType;
    private HotfixBizService mHotfixBizService;

    public void _$_clearFindViewByIdCache() {
        HashMap hashMap = this._$_findViewCache;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new HashMap();
        }
        View view = (View) this._$_findViewCache.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HotfixView(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.hotfixStatus = 1;
        this.hotfixViewType = 11;
    }

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, m104d2 = {"Lcom/seven/movie/dialog/view/HotfixView$Companion;", "", "()V", "HOTFIX_STATUS_FINISH", "", "HOTFIX_STATUS_NORMAL", "HOTFIX_STATUS_UPDATE", "HOTFIX_VIEW_TYPE_DOWNLOAD", "HOTFIX_VIEW_TYPE_FINISH", "module_dialog_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
    /* loaded from: classes11.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HotfixView(@NotNull Context context, int i) {
        this(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.hotfixViewType = i;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return C4417R.C4424layout.m_hotfix_view;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.BasePopupView
    public void init() {
        super.init();
        this.mHotfixBizService = (HotfixBizService) ARouterUtils.convertServiceForUri(RouterHub.HotfixComponent.BIZ_SERVICE);
        initWidget();
        showHotfixContent();
        showHotfixView(this.hotfixViewType);
    }

    private final void initWidget() {
        ((RoundTextView) _$_findCachedViewById(C4417R.C4422id.rtvHotfixCtl)).setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.dialog.view.HotfixView$initWidget$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i;
                HotfixBizService hotfixBizService;
                i = HotfixView.this.hotfixStatus;
                if (i == 1) {
                    hotfixBizService = HotfixView.this.mHotfixBizService;
                    if (hotfixBizService != null) {
                        hotfixBizService.loadHotfix(new BizCallback<Object>() { // from class: com.seven.movie.dialog.view.HotfixView$initWidget$1.1
                            @Override // com.seven.movie.commonservice.common.BizCallback
                            public /* synthetic */ void onError(int i2) {
                                BizCallback.CC.$default$onError(this, i2);
                            }

                            @Override // com.seven.movie.commonservice.common.BizCallback
                            public /* synthetic */ void onError(String str) {
                                BizCallback.CC.$default$onError(this, str);
                            }

                            @Override // com.seven.movie.commonservice.common.BizCallback
                            public /* synthetic */ void onProgress() {
                                BizCallback.CC.$default$onProgress(this);
                            }

                            @Override // com.seven.movie.commonservice.common.BizCallback
                            public /* synthetic */ void onSuccess(T t) {
                                BizCallback.CC.$default$onSuccess(this, t);
                            }

                            @Override // com.seven.movie.commonservice.common.BizCallback
                            public void onError() {
                                BizCallback.CC.$default$onError(this);
                            }

                            @Override // com.seven.movie.commonservice.common.BizCallback
                            public void onSuccess() {
                                BizCallback.CC.$default$onSuccess(this);
                            }
                        });
                    }
                    HotfixView.this.dismiss();
                } else if (i == 2) {
                } else {
                    if (i == 3 || i == 12) {
                        AppManager.getAppManager().appExit();
                    }
                }
            }
        });
    }

    private final void showHotfixContent() {
        String str;
        HotfixPatch androidPatch;
        ChannelInfop channelInfo = ChannelInfoMgr.getChannelInfo();
        if (channelInfo == null || (androidPatch = channelInfo.getAndroidPatch()) == null || (str = androidPatch.getPatchContent()) == null) {
            str = "";
        }
        TextView tvHotfixContent = (TextView) _$_findCachedViewById(C4417R.C4422id.tvHotfixContent);
        Intrinsics.checkNotNullExpressionValue(tvHotfixContent, "tvHotfixContent");
        tvHotfixContent.setText(str);
        ((TextView) _$_findCachedViewById(C4417R.C4422id.tvHotfixContent)).post(new Runnable() { // from class: com.seven.movie.dialog.view.HotfixView$showHotfixContent$1
            @Override // java.lang.Runnable
            public final void run() {
                TextView tvHotfixContent2 = (TextView) HotfixView.this._$_findCachedViewById(C4417R.C4422id.tvHotfixContent);
                Intrinsics.checkNotNullExpressionValue(tvHotfixContent2, "tvHotfixContent");
                int height = tvHotfixContent2.getHeight();
                float dp2px = DisplayUtil.dp2px(120);
                float dp2px2 = DisplayUtil.dp2px(TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_6);
                NestedScrollView nsvHotfixContentContainer = (NestedScrollView) HotfixView.this._$_findCachedViewById(C4417R.C4422id.nsvHotfixContentContainer);
                Intrinsics.checkNotNullExpressionValue(nsvHotfixContentContainer, "nsvHotfixContentContainer");
                ViewGroup.LayoutParams layoutParams = nsvHotfixContentContainer.getLayoutParams();
                float f = height;
                if (f <= dp2px) {
                    layoutParams.height = (int) dp2px;
                } else if (f <= dp2px2) {
                    layoutParams.height = (int) dp2px2;
                } else {
                    layoutParams.height = (int) DisplayUtil.dp2px(288);
                }
                NestedScrollView nsvHotfixContentContainer2 = (NestedScrollView) HotfixView.this._$_findCachedViewById(C4417R.C4422id.nsvHotfixContentContainer);
                Intrinsics.checkNotNullExpressionValue(nsvHotfixContentContainer2, "nsvHotfixContentContainer");
                nsvHotfixContentContainer2.setLayoutParams(layoutParams);
            }
        });
    }

    private final void showLoadHotfixStatus(int i) {
        this.hotfixStatus = i;
        if (i == 1) {
            RoundTextView rtvHotfixCtl = (RoundTextView) _$_findCachedViewById(C4417R.C4422id.rtvHotfixCtl);
            Intrinsics.checkNotNullExpressionValue(rtvHotfixCtl, "rtvHotfixCtl");
            rtvHotfixCtl.setText("开始下载");
        } else if (i == 2) {
            RoundTextView rtvHotfixCtl2 = (RoundTextView) _$_findCachedViewById(C4417R.C4422id.rtvHotfixCtl);
            Intrinsics.checkNotNullExpressionValue(rtvHotfixCtl2, "rtvHotfixCtl");
            rtvHotfixCtl2.setText("最新资源包下载中...");
        } else if (i == 3) {
            RoundTextView rtvHotfixCtl3 = (RoundTextView) _$_findCachedViewById(C4417R.C4422id.rtvHotfixCtl);
            Intrinsics.checkNotNullExpressionValue(rtvHotfixCtl3, "rtvHotfixCtl");
            rtvHotfixCtl3.setText("点击重启APP");
        }
    }

    private final void showHotfixView(int i) {
        if (i == 11) {
            RoundTextView rtvHotfixCtl = (RoundTextView) _$_findCachedViewById(C4417R.C4422id.rtvHotfixCtl);
            Intrinsics.checkNotNullExpressionValue(rtvHotfixCtl, "rtvHotfixCtl");
            rtvHotfixCtl.setText("开始下载");
            this.hotfixStatus = 1;
        } else if (i == 12) {
            RoundTextView rtvHotfixCtl2 = (RoundTextView) _$_findCachedViewById(C4417R.C4422id.rtvHotfixCtl);
            Intrinsics.checkNotNullExpressionValue(rtvHotfixCtl2, "rtvHotfixCtl");
            rtvHotfixCtl2.setText("点击重启APP");
            this.hotfixStatus = 3;
        }
    }
}
