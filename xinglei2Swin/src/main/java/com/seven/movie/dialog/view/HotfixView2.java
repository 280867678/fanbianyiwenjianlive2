package com.seven.movie.dialog.view;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.flyco.roundview.RoundTextView;
import com.flyco.roundview.RoundViewDelegate;
import com.jess.arms.utils.ArmsUtils;
import com.lxj.xpopup.core.CenterPopupView;
import com.seven.movie.common.data.ChannelInfoMgr;
import com.seven.movie.commonsdk.core.RouterHub.HotfixComponent;
import com.seven.movie.commonservice.hotfix.service.HotfixBizService;
import com.seven.movie.commonservice.systemsetting.bean.ChannelInfop;
import com.seven.movie.commonservice.systemsetting.bean.HotfixPatch;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.dialog.R;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\t\u001a\u00020\nH\u0014J\b\u0010\u000b\u001a\u00020\fH\u0014J\b\u0010\r\u001a\u00020\fH\u0002J\b\u0010\u000e\u001a\u00020\fH\u0002J\b\u0010\u000f\u001a\u00020\fH\u0002J\b\u0010\u0010\u001a\u00020\fH\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u000e¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/seven/movie/dialog/view/HotfixView2;", "Lcom/lxj/xpopup/core/CenterPopupView;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "isSelectStatus", "", "mHotfixBizService", "Lcom/seven/movie/commonservice/hotfix/service/HotfixBizService;", "getImplLayoutId", "", "init", "", "initWidget", "showCheckView", "showHotfixContent", "showUncheckView", "module_dialog_hlwRelease"}, k = 1, mv = {1, 4, 0})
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
        view = findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), view);
        return view;
    }

    public HotfixView2(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super(context);
    }

    protected int getImplLayoutId() {
        return R.layout.m_hotfix2_view;
    }

    protected void init() {
        super.init();
        this.mHotfixBizService = (HotfixBizService) ARouterUtils.convertServiceForUri(HotfixComponent.BIZ_SERVICE);
        initWidget();
        showHotfixContent();
    }

    private final void initWidget() {
        ((RoundTextView) _$_findCachedViewById(R.id.rtvHotfixCtl)).setOnClickListener(new HotfixView2$initWidget$1(this));
        ((LinearLayout) _$_findCachedViewById(R.id.llHotfixCheck)).setOnClickListener(new HotfixView2$initWidget$2(this));
        showUncheckView();
    }

    private final void showHotfixContent() {
        CharSequence patchContent;
        TextView textView;
        ChannelInfop channelInfo = ChannelInfoMgr.getChannelInfo();
        if (channelInfo != null) {
            HotfixPatch androidPatch = channelInfo.getAndroidPatch();
            if (androidPatch != null) {
                patchContent = androidPatch.getPatchContent();
                if (patchContent != null) {
                    textView = (TextView) _$_findCachedViewById(R.id.tvHotfixContent);
                    Intrinsics.checkNotNullExpressionValue(textView, "tvHotfixContent");
                    textView.setText(patchContent);
                    ((TextView) _$_findCachedViewById(R.id.tvHotfixContent)).post(new HotfixView2$showHotfixContent$1(this));
                }
            }
        }
        patchContent = "";
        textView = (TextView) _$_findCachedViewById(R.id.tvHotfixContent);
        Intrinsics.checkNotNullExpressionValue(textView, "tvHotfixContent");
        textView.setText(patchContent);
        ((TextView) _$_findCachedViewById(R.id.tvHotfixContent)).post(new HotfixView2$showHotfixContent$1(this));
    }

    private final void showCheckView() {
        ((RoundTextView) _$_findCachedViewById(R.id.rtvHotfixCtl)).setTextAppearance(getContext(), R.style.text_btn_16_bold);
        RoundTextView roundTextView = (RoundTextView) _$_findCachedViewById(R.id.rtvHotfixCtl);
        Intrinsics.checkNotNullExpressionValue(roundTextView, "rtvHotfixCtl");
        RoundViewDelegate delegate = roundTextView.getDelegate();
        Intrinsics.checkNotNullExpressionValue(delegate, "rtvHotfixCtl.delegate");
        delegate.setBackgroundColor(ArmsUtils.getColor(getContext(), R.color.color_theme2));
        ((ImageView) _$_findCachedViewById(R.id.ivHotfixCheck)).setImageResource(R.mipmap.common_ic_solid_check);
    }

    private final void showUncheckView() {
        ((RoundTextView) _$_findCachedViewById(R.id.rtvHotfixCtl)).setTextAppearance(getContext(), R.style.text_white_16_regular);
        RoundTextView roundTextView = (RoundTextView) _$_findCachedViewById(R.id.rtvHotfixCtl);
        Intrinsics.checkNotNullExpressionValue(roundTextView, "rtvHotfixCtl");
        RoundViewDelegate delegate = roundTextView.getDelegate();
        Intrinsics.checkNotNullExpressionValue(delegate, "rtvHotfixCtl.delegate");
        delegate.setBackgroundColor(ArmsUtils.getColor(getContext(), R.color.color_ddd));
        ((ImageView) _$_findCachedViewById(R.id.ivHotfixCheck)).setImageResource(R.drawable.check_uncheck);
    }
}
