package com.seven.movie.dialog.view;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import com.common.use.util.ToastUtils;
import com.flyco.roundview.RoundTextView;
import com.flyco.roundview.RoundViewDelegate;
import com.jess.arms.integration.AppManager;
import com.jess.arms.utils.ArmsUtils;
import com.lxj.xpopup.core.CenterPopupView;
import com.seven.movie.common.data.ChannelInfoMgr;
import com.seven.movie.commonres.utils.DisplayUtil;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.hotfix.service.HotfixBizService;
import com.seven.movie.commonservice.systemsetting.bean.ChannelInfop;
import com.seven.movie.commonservice.systemsetting.bean.HotfixPatch;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.dialog.C4417R;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\t\u001a\u00020\nH\u0014J\b\u0010\u000b\u001a\u00020\fH\u0014J\b\u0010\r\u001a\u00020\fH\u0002J\b\u0010\u000e\u001a\u00020\fH\u0002J\b\u0010\u000f\u001a\u00020\fH\u0002J\b\u0010\u0010\u001a\u00020\fH\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0011"}, m104d2 = {"Lcom/seven/movie/dialog/view/HotfixView2;", "Lcom/lxj/xpopup/core/CenterPopupView;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "isSelectStatus", "", "mHotfixBizService", "Lcom/seven/movie/commonservice/hotfix/service/HotfixBizService;", "getImplLayoutId", "", "init", "", "initWidget", "showCheckView", "showHotfixContent", "showUncheckView", "module_dialog_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes11.dex */
public final class HotfixView2 extends CenterPopupView {
    private HashMap _$_findViewCache;
    private boolean isSelectStatus;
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
    public HotfixView2(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return C4417R.C4424layout.m_hotfix2_view;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.BasePopupView
    public void init() {
        super.init();
        this.mHotfixBizService = (HotfixBizService) ARouterUtils.convertServiceForUri(RouterHub.HotfixComponent.BIZ_SERVICE);
        initWidget();
        showHotfixContent();
    }

    private final void initWidget() {
        ((RoundTextView) _$_findCachedViewById(C4417R.C4422id.rtvHotfixCtl)).setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.dialog.view.HotfixView2$initWidget$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                boolean z;
                z = HotfixView2.this.isSelectStatus;
                if (z) {
                    AppManager.getAppManager().appExit();
                } else {
                    ToastUtils.showShort("请先勾选已阅读修复说明");
                }
            }
        });
        ((LinearLayout) _$_findCachedViewById(C4417R.C4422id.llHotfixCheck)).setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.dialog.view.HotfixView2$initWidget$2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                boolean z;
                boolean z2;
                z = HotfixView2.this.isSelectStatus;
                if (z) {
                    HotfixView2.this.showUncheckView();
                } else {
                    HotfixView2.this.showCheckView();
                }
                HotfixView2 hotfixView2 = HotfixView2.this;
                z2 = hotfixView2.isSelectStatus;
                hotfixView2.isSelectStatus = !z2;
            }
        });
        showUncheckView();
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
        ((TextView) _$_findCachedViewById(C4417R.C4422id.tvHotfixContent)).post(new Runnable() { // from class: com.seven.movie.dialog.view.HotfixView2$showHotfixContent$1
            @Override // java.lang.Runnable
            public final void run() {
                TextView tvHotfixContent2 = (TextView) HotfixView2.this._$_findCachedViewById(C4417R.C4422id.tvHotfixContent);
                Intrinsics.checkNotNullExpressionValue(tvHotfixContent2, "tvHotfixContent");
                int height = tvHotfixContent2.getHeight();
                float dp2px = DisplayUtil.dp2px(66);
                DisplayUtil.dp2px(132);
                float dp2px2 = DisplayUtil.dp2px(256);
                NestedScrollView nsvHotfixContentContainer = (NestedScrollView) HotfixView2.this._$_findCachedViewById(C4417R.C4422id.nsvHotfixContentContainer);
                Intrinsics.checkNotNullExpressionValue(nsvHotfixContentContainer, "nsvHotfixContentContainer");
                ViewGroup.LayoutParams layoutParams = nsvHotfixContentContainer.getLayoutParams();
                float f = height;
                if (f <= dp2px) {
                    layoutParams.height = (int) dp2px;
                } else if (f >= dp2px2) {
                    layoutParams.height = (int) dp2px2;
                } else {
                    layoutParams.height = -2;
                }
                NestedScrollView nsvHotfixContentContainer2 = (NestedScrollView) HotfixView2.this._$_findCachedViewById(C4417R.C4422id.nsvHotfixContentContainer);
                Intrinsics.checkNotNullExpressionValue(nsvHotfixContentContainer2, "nsvHotfixContentContainer");
                nsvHotfixContentContainer2.setLayoutParams(layoutParams);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showCheckView() {
        ((RoundTextView) _$_findCachedViewById(C4417R.C4422id.rtvHotfixCtl)).setTextAppearance(getContext(), C4417R.C4425style.text_btn_16_bold);
        RoundTextView rtvHotfixCtl = (RoundTextView) _$_findCachedViewById(C4417R.C4422id.rtvHotfixCtl);
        Intrinsics.checkNotNullExpressionValue(rtvHotfixCtl, "rtvHotfixCtl");
        RoundViewDelegate delegate = rtvHotfixCtl.getDelegate();
        Intrinsics.checkNotNullExpressionValue(delegate, "rtvHotfixCtl.delegate");
        delegate.setBackgroundColor(ArmsUtils.getColor(getContext(), C4417R.C4420color.color_theme2));
        ((ImageView) _$_findCachedViewById(C4417R.C4422id.ivHotfixCheck)).setImageResource(C4417R.mipmap.common_ic_solid_check);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showUncheckView() {
        ((RoundTextView) _$_findCachedViewById(C4417R.C4422id.rtvHotfixCtl)).setTextAppearance(getContext(), C4417R.C4425style.text_white_16_regular);
        RoundTextView rtvHotfixCtl = (RoundTextView) _$_findCachedViewById(C4417R.C4422id.rtvHotfixCtl);
        Intrinsics.checkNotNullExpressionValue(rtvHotfixCtl, "rtvHotfixCtl");
        RoundViewDelegate delegate = rtvHotfixCtl.getDelegate();
        Intrinsics.checkNotNullExpressionValue(delegate, "rtvHotfixCtl.delegate");
        delegate.setBackgroundColor(ArmsUtils.getColor(getContext(), C4417R.C4420color.color_ddd));
        ((ImageView) _$_findCachedViewById(C4417R.C4422id.ivHotfixCheck)).setImageResource(C4417R.C4421drawable.check_uncheck);
    }
}
