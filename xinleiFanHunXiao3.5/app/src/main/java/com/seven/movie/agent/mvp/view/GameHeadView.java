package com.seven.movie.agent.mvp.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.common.use.delayclick.HOnClickListener;
import com.flyco.roundview.RoundLinearLayout;
import com.seven.movie.agent.C3715R;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commonservice.cache.entity.SessionBrand;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.sunfusheng.marqueeview.MarqueeView;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\u000e\u001a\u00020\u000fH\u0002J\u0006\u0010\u0010\u001a\u00020\u000fJ\b\u0010\u0011\u001a\u00020\u000fH\u0002R\"\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006\u0012"}, m104d2 = {"Lcom/seven/movie/agent/mvp/view/GameHeadView;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attributes", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "marquee_view", "Lcom/sunfusheng/marqueeview/MarqueeView;", "", "getMarquee_view", "()Lcom/sunfusheng/marqueeview/MarqueeView;", "setMarquee_view", "(Lcom/sunfusheng/marqueeview/MarqueeView;)V", "initLisentener", "", "initView", "setMarqueeData", "module_agent_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes9.dex */
public final class GameHeadView extends LinearLayout {
    private HashMap _$_findViewCache;
    @Nullable
    private MarqueeView<String> marquee_view;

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
    public GameHeadView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        initView();
    }

    public /* synthetic */ GameHeadView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    @Nullable
    public final MarqueeView<String> getMarquee_view() {
        return this.marquee_view;
    }

    public final void setMarquee_view(@Nullable MarqueeView<String> marqueeView) {
        this.marquee_view = marqueeView;
    }

    public final void initView() {
        Boolean giveDepositVipSwitch;
        int i = 0;
        View view = LayoutInflater.from(getContext()).inflate(C3715R.C3722layout.widget_game_head, (ViewGroup) null, false);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        Intrinsics.checkNotNullExpressionValue(view, "view");
        view.setLayoutParams(layoutParams);
        addView(view);
        this.marquee_view = (MarqueeView) view.findViewById(C3715R.C3720id.marquee_view);
        setMarqueeData();
        initLisentener();
        SessionManager sessionManager = SessionManager.getDefault();
        Intrinsics.checkNotNullExpressionValue(sessionManager, "MMKVSessionManager.getDefault()");
        SessionBrand sessionBrand = sessionManager.getSessionBrand();
        boolean booleanValue = (sessionBrand == null || (giveDepositVipSwitch = sessionBrand.getGiveDepositVipSwitch()) == null) ? false : giveDepositVipSwitch.booleanValue();
        ImageView iv_vip = (ImageView) _$_findCachedViewById(C3715R.C3720id.iv_vip);
        Intrinsics.checkNotNullExpressionValue(iv_vip, "iv_vip");
        if (!booleanValue) {
            i = 8;
        }
        iv_vip.setVisibility(i);
    }

    private final void initLisentener() {
        ((RoundLinearLayout) _$_findCachedViewById(C3715R.C3720id.rl_recharge)).setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.agent.mvp.view.GameHeadView$initLisentener$1
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(@Nullable View view) {
                StartActivityUtils.promotionWalletBuy();
            }
        });
        ((RoundLinearLayout) _$_findCachedViewById(C3715R.C3720id.rl_withdraw)).setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.agent.mvp.view.GameHeadView$initLisentener$2
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(@Nullable View view) {
                StartActivityUtils.withDraw();
            }
        });
        ((RoundLinearLayout) _$_findCachedViewById(C3715R.C3720id.rl_quota)).setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.agent.mvp.view.GameHeadView$initLisentener$3
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(@Nullable View view) {
                StartActivityUtils.quotaConversion();
            }
        });
    }

    private final void setMarqueeData() {
        SessionManager sessionManager = SessionManager.getDefault();
        Intrinsics.checkNotNullExpressionValue(sessionManager, "MMKVSessionManager.getDefault()");
        SessionBrand sessionBrand = sessionManager.getSessionBrand();
        List<String> gameMarqueeMsg = sessionBrand != null ? sessionBrand.getGameMarqueeMsg() : null;
        if (gameMarqueeMsg == null || gameMarqueeMsg.isEmpty()) {
            LinearLayout linearLayout = (LinearLayout) _$_findCachedViewById(C3715R.C3720id.ll_marquee_view);
            if (linearLayout != null) {
                linearLayout.setVisibility(8);
                return;
            }
            return;
        }
        LinearLayout linearLayout2 = (LinearLayout) _$_findCachedViewById(C3715R.C3720id.ll_marquee_view);
        if (linearLayout2 != null) {
            linearLayout2.setVisibility(0);
        }
        MarqueeView<String> marqueeView = this.marquee_view;
        if (marqueeView != null) {
            marqueeView.startWithList(gameMarqueeMsg);
        }
    }
}
