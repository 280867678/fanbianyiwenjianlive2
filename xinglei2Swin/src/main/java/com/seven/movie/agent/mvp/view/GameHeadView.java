package com.seven.movie.agent.mvp.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.flyco.roundview.RoundLinearLayout;
import com.seven.movie.agent.R;
import com.seven.movie.commonservice.cache.entity.ISessionBrand;
import com.seven.movie.commonservice.cache.entity.SessionBrand;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.sunfusheng.marqueeview.MarqueeView;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\u000e\u001a\u00020\u000fH\u0002J\u0006\u0010\u0010\u001a\u00020\u000fJ\b\u0010\u0011\u001a\u00020\u000fH\u0002R\"\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006\u0012"}, d2 = {"Lcom/seven/movie/agent/mvp/view/GameHeadView;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attributes", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "marquee_view", "Lcom/sunfusheng/marqueeview/MarqueeView;", "", "getMarquee_view", "()Lcom/sunfusheng/marqueeview/MarqueeView;", "setMarquee_view", "(Lcom/sunfusheng/marqueeview/MarqueeView;)V", "initLisentener", "", "initView", "setMarqueeData", "module_agent_hlwRelease"}, k = 1, mv = {1, 4, 0})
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
        view = findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), view);
        return view;
    }

    public GameHeadView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        Intrinsics.checkNotNullParameter(context, "context");
        super(context, attributeSet);
        initView();
    }

    public /* synthetic */ GameHeadView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 2) != 0) {
            attributeSet = null;
        }
        this(context, attributeSet);
    }

    @Nullable
    public final MarqueeView<String> getMarquee_view() {
        return this.marquee_view;
    }

    public final void setMarquee_view(@Nullable MarqueeView<String> marqueeView) {
        this.marquee_view = marqueeView;
    }

    public final void initView() {
        boolean booleanValue;
        ImageView imageView;
        int i = 0;
        View inflate = LayoutInflater.from(getContext()).inflate(R.layout.widget_game_head, null, false);
        LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        Intrinsics.checkNotNullExpressionValue(inflate, "view");
        inflate.setLayoutParams(layoutParams);
        addView(inflate);
        this.marquee_view = (MarqueeView) inflate.findViewById(R.id.marquee_view);
        setMarqueeData();
        initLisentener();
        ISessionBrand iSessionBrand = SessionManager.getDefault();
        Intrinsics.checkNotNullExpressionValue(iSessionBrand, "MMKVSessionManager.getDefault()");
        SessionBrand sessionBrand = iSessionBrand.getSessionBrand();
        if (sessionBrand != null) {
            Boolean giveDepositVipSwitch = sessionBrand.getGiveDepositVipSwitch();
            if (giveDepositVipSwitch != null) {
                booleanValue = giveDepositVipSwitch.booleanValue();
                imageView = (ImageView) _$_findCachedViewById(R.id.iv_vip);
                Intrinsics.checkNotNullExpressionValue(imageView, "iv_vip");
                if (booleanValue) {
                    i = 8;
                }
                imageView.setVisibility(i);
            }
        }
        booleanValue = false;
        imageView = (ImageView) _$_findCachedViewById(R.id.iv_vip);
        Intrinsics.checkNotNullExpressionValue(imageView, "iv_vip");
        if (booleanValue) {
            i = 8;
        }
        imageView.setVisibility(i);
    }

    private final void initLisentener() {
        ((RoundLinearLayout) _$_findCachedViewById(R.id.rl_recharge)).setOnClickListener(new GameHeadView$initLisentener$1());
        ((RoundLinearLayout) _$_findCachedViewById(R.id.rl_withdraw)).setOnClickListener(new GameHeadView$initLisentener$2());
        ((RoundLinearLayout) _$_findCachedViewById(R.id.rl_quota)).setOnClickListener(new GameHeadView$initLisentener$3());
    }

    private final void setMarqueeData() {
        Object obj;
        LinearLayout linearLayout;
        LinearLayout linearLayout2;
        MarqueeView marqueeView;
        ISessionBrand iSessionBrand = SessionManager.getDefault();
        Intrinsics.checkNotNullExpressionValue(iSessionBrand, "MMKVSessionManager.getDefault()");
        SessionBrand sessionBrand = iSessionBrand.getSessionBrand();
        Object gameMarqueeMsg = sessionBrand != null ? sessionBrand.getGameMarqueeMsg() : null;
        if (gameMarqueeMsg != null) {
            if (!gameMarqueeMsg.isEmpty()) {
                obj = null;
                if (obj == null) {
                    linearLayout = (LinearLayout) _$_findCachedViewById(R.id.ll_marquee_view);
                    if (linearLayout != null) {
                        linearLayout.setVisibility(8);
                    }
                }
                linearLayout2 = (LinearLayout) _$_findCachedViewById(R.id.ll_marquee_view);
                if (linearLayout2 != null) {
                    linearLayout2.setVisibility(0);
                }
                marqueeView = this.marquee_view;
                if (marqueeView != null) {
                    marqueeView.startWithList(gameMarqueeMsg);
                    return;
                }
                return;
            }
        }
        obj = 1;
        if (obj == null) {
            linearLayout2 = (LinearLayout) _$_findCachedViewById(R.id.ll_marquee_view);
            if (linearLayout2 != null) {
                linearLayout2.setVisibility(0);
            }
            marqueeView = this.marquee_view;
            if (marqueeView != null) {
                marqueeView.startWithList(gameMarqueeMsg);
                return;
            }
            return;
        }
        linearLayout = (LinearLayout) _$_findCachedViewById(R.id.ll_marquee_view);
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
    }
}
