package com.seven.movie.dialog.view;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.flyco.roundview.RoundTextView;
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

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u0017\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J\b\u0010\u000b\u001a\u00020\u0005H\u0014J\b\u0010\f\u001a\u00020\rH\u0014J\b\u0010\u000e\u001a\u00020\rH\u0002J\b\u0010\u000f\u001a\u00020\rH\u0002J\u0010\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\u0005H\u0002J\u0010\u0010\u0011\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u0005H\u0002R\u000e\u0010\b\u001a\u00020\u0005X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u000e¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/seven/movie/dialog/view/HotfixView;", "Lcom/lxj/xpopup/core/CenterPopupView;", "context", "Landroid/content/Context;", "hotfixViewType", "", "(Landroid/content/Context;I)V", "(Landroid/content/Context;)V", "hotfixStatus", "mHotfixBizService", "Lcom/seven/movie/commonservice/hotfix/service/HotfixBizService;", "getImplLayoutId", "init", "", "initWidget", "showHotfixContent", "showHotfixView", "showLoadHotfixStatus", "Companion", "module_dialog_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class HotfixView extends CenterPopupView {
    public static final HotfixView$Companion Companion = new HotfixView$Companion(null);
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
        view = findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), view);
        return view;
    }

    public HotfixView(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super(context);
        this.hotfixStatus = 1;
        this.hotfixViewType = 11;
    }

    public HotfixView(@NotNull Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        this(context);
        this.hotfixViewType = i;
    }

    protected int getImplLayoutId() {
        return R.layout.m_hotfix_view;
    }

    protected void init() {
        super.init();
        this.mHotfixBizService = (HotfixBizService) ARouterUtils.convertServiceForUri(HotfixComponent.BIZ_SERVICE);
        initWidget();
        showHotfixContent();
        showHotfixView(this.hotfixViewType);
    }

    private final void initWidget() {
        ((RoundTextView) _$_findCachedViewById(R.id.rtvHotfixCtl)).setOnClickListener(new HotfixView$initWidget$1(this));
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
                    ((TextView) _$_findCachedViewById(R.id.tvHotfixContent)).post(new HotfixView$showHotfixContent$1(this));
                }
            }
        }
        patchContent = "";
        textView = (TextView) _$_findCachedViewById(R.id.tvHotfixContent);
        Intrinsics.checkNotNullExpressionValue(textView, "tvHotfixContent");
        textView.setText(patchContent);
        ((TextView) _$_findCachedViewById(R.id.tvHotfixContent)).post(new HotfixView$showHotfixContent$1(this));
    }

    private final void showLoadHotfixStatus(int i) {
        this.hotfixStatus = i;
        String str = "rtvHotfixCtl";
        RoundTextView roundTextView;
        if (i == 1) {
            roundTextView = (RoundTextView) _$_findCachedViewById(R.id.rtvHotfixCtl);
            Intrinsics.checkNotNullExpressionValue(roundTextView, str);
            roundTextView.setText("开始下载");
        } else if (i == 2) {
            roundTextView = (RoundTextView) _$_findCachedViewById(R.id.rtvHotfixCtl);
            Intrinsics.checkNotNullExpressionValue(roundTextView, str);
            roundTextView.setText("最新资源包下载中...");
        } else if (i == 3) {
            roundTextView = (RoundTextView) _$_findCachedViewById(R.id.rtvHotfixCtl);
            Intrinsics.checkNotNullExpressionValue(roundTextView, str);
            roundTextView.setText("点击重启APP");
        }
    }

    private final void showHotfixView(int i) {
        String str = "rtvHotfixCtl";
        RoundTextView roundTextView;
        if (i == 11) {
            roundTextView = (RoundTextView) _$_findCachedViewById(R.id.rtvHotfixCtl);
            Intrinsics.checkNotNullExpressionValue(roundTextView, str);
            roundTextView.setText("开始下载");
            this.hotfixStatus = 1;
        } else if (i == 12) {
            roundTextView = (RoundTextView) _$_findCachedViewById(R.id.rtvHotfixCtl);
            Intrinsics.checkNotNullExpressionValue(roundTextView, str);
            roundTextView.setText("点击重启APP");
            this.hotfixStatus = 3;
        }
    }
}
