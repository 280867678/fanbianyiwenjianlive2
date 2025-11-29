package com.seven.movie.community.mvp.ui.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.core.widget.TextViewCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.common.use.util.TimerHandler;
import com.flyco.roundview.RoundLinearLayout;
import com.flyco.roundview.RoundTextView;
import com.seven.movie.commonres.utils.TextStyleUtils;
import com.seven.movie.commonres.utils.TimesUtils;
import com.seven.movie.commonres.widget.VerticalRecyclerView;
import com.seven.movie.commonservice.community.bean.rep.AskVideoItemp;
import com.seven.movie.commonservice.dialog.service.PopupWindowService;
import com.seven.movie.community.R;
import com.seven.movie.community.mvp.ui.adapter.ApplyMoneyAdapter;
import com.seven.movie.community.mvp.ui.widget.StatusView.RefreshDataListener;
import com.seven.movie.community.mvp.ui.widget.listener.CommunityItemApplyClickListener;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0007\u0018\u0000 H2\u00020\u0001:\u0001HB\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u0016\u0010 \u001a\u00020!2\u000e\u0010\"\u001a\n\u0012\u0004\u0012\u00020$\u0018\u00010#J\u000e\u0010%\u001a\u00020!2\u0006\u0010&\u001a\u00020$J\u000e\u0010'\u001a\u00020!2\u0006\u0010(\u001a\u00020\u0010J\u0006\u0010)\u001a\u00020!J\u000e\u0010*\u001a\u00020!2\u0006\u0010+\u001a\u00020\u0012J\u0006\u0010,\u001a\u00020!J\u0006\u0010-\u001a\u00020!J\u0006\u0010.\u001a\u00020!J\u0006\u0010/\u001a\u00020!J\u000e\u0010\u0018\u001a\u00020!2\u0006\u00100\u001a\u00020\u0010J\u000e\u00101\u001a\u00020!2\u0006\u0010\r\u001a\u00020\u000eJ\u000e\u00102\u001a\u00020!2\u0006\u00103\u001a\u00020\u0010J\u000e\u00104\u001a\u00020!2\u0006\u00105\u001a\u000206J\u0016\u00107\u001a\u00020!2\u000e\u0010\"\u001a\n\u0012\u0004\u0012\u00020$\u0018\u00010#J\u000e\u00108\u001a\u00020!2\u0006\u00109\u001a\u00020\u0012J\u000e\u0010:\u001a\u00020!2\u0006\u00103\u001a\u00020\u0010J\u000e\u0010;\u001a\u00020!2\u0006\u0010(\u001a\u00020\u0010J\u000e\u0010<\u001a\u00020!2\u0006\u0010=\u001a\u00020>J\u000e\u0010?\u001a\u00020!2\u0006\u0010@\u001a\u00020\u0010J\u000e\u0010A\u001a\u00020!2\u0006\u00100\u001a\u00020BJ\u000e\u0010C\u001a\u00020!2\u0006\u0010D\u001a\u00020\u0012J\u0006\u0010E\u001a\u00020!J\u000e\u0010F\u001a\u00020!2\u0006\u0010D\u001a\u00020\u0012J\u000e\u0010F\u001a\u00020!2\u0006\u0010G\u001a\u00020\u0010R\u001b\u0010\u0007\u001a\u00020\b8BX\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\nR\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0011\u001a\u00020\u0012X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u001a\u001a\u00020\u001b8BX\u0002¢\u0006\f\n\u0004\b\u001e\u0010\f\u001a\u0004\b\u001c\u0010\u001dR\u000e\u0010\u001f\u001a\u00020\u0012X\u000e¢\u0006\u0002\n\u0000¨\u0006I"}, d2 = {"Lcom/seven/movie/community/mvp/ui/widget/ApplyMovieMoneyView;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attr", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "applyMoneyAdapter", "Lcom/seven/movie/community/mvp/ui/adapter/ApplyMoneyAdapter;", "getApplyMoneyAdapter", "()Lcom/seven/movie/community/mvp/ui/adapter/ApplyMoneyAdapter;", "applyMoneyAdapter$delegate", "Lkotlin/Lazy;", "communityItemApplyClickListener", "Lcom/seven/movie/community/mvp/ui/widget/listener/CommunityItemApplyClickListener;", "currentMoney", "", "isDetailActivity", "", "()Z", "setDetailActivity", "(Z)V", "linearLayoutManager", "Landroidx/recyclerview/widget/LinearLayoutManager;", "oneMinuteTimerHandler", "Lcom/common/use/util/TimerHandler;", "popupWindowService", "Lcom/seven/movie/commonservice/dialog/service/PopupWindowService;", "getPopupWindowService", "()Lcom/seven/movie/commonservice/dialog/service/PopupWindowService;", "popupWindowService$delegate", "showMoney", "addAskVideoItemData", "", "datas", "", "Lcom/seven/movie/commonservice/community/bean/rep/AskVideoItemp;", "addHeadAskVideoItemData", "data", "addMoney", "money", "destroyTimer", "enableApplyMoney", "enable", "initListener", "initMoney", "initView", "onClickTotalBounty", "timer", "setApplyMovieListener", "setApplyMovieNum", "num", "setAskStatus", "applyMoviePage", "Lcom/seven/movie/commonservice/community/bean/rep/ApplyMoviePage;", "setAskVideoItemData", "setLike", "like", "setLikeNum", "setMoney", "setMoneyListener", "listener", "Lcom/seven/movie/community/mvp/ui/widget/StatusView$RefreshDataListener;", "setMoneyStatus", "status", "setTime", "", "showBottomView", "show", "showEndTime", "showTime", "intervalTime", "Companion", "module_community_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class ApplyMovieMoneyView extends LinearLayout {
    public static final Companion Companion = new Companion();
    public static final int DELETE = 0;
    public static final int ONLINE = 3;
    public static final int REMOVE = 4;
    public static final int REVIEW = 1;
    public static final int REVIEW_FAILURE = 2;
    private HashMap _$_findViewCache;
    private final Lazy applyMoneyAdapter$delegate;
    private CommunityItemApplyClickListener communityItemApplyClickListener;
    private int currentMoney;
    private boolean isDetailActivity;
    private LinearLayoutManager linearLayoutManager;
    private TimerHandler oneMinuteTimerHandler;
    private final Lazy popupWindowService$delegate;
    private boolean showMoney;

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/seven/movie/community/mvp/ui/widget/ApplyMovieMoneyView$Companion;", "", "()V", "DELETE", "", "ONLINE", "REMOVE", "REVIEW", "REVIEW_FAILURE", "module_community_hlwRelease"}, k = 1, mv = {1, 4, 0})
    public static final class Companion {
        private Companion() {
        }
    }

    private final ApplyMoneyAdapter getApplyMoneyAdapter() {
        return (ApplyMoneyAdapter) this.applyMoneyAdapter$delegate.getValue();
    }

    private final PopupWindowService getPopupWindowService() {
        return (PopupWindowService) this.popupWindowService$delegate.getValue();
    }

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

    public ApplyMovieMoneyView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        Intrinsics.checkNotNullParameter(context, "context");
        super(context, attributeSet);
        this.applyMoneyAdapter$delegate = LazyKt.lazy(ApplyMovieMoneyView$applyMoneyAdapter$2.INSTANCE);
        this.showMoney = true;
        this.popupWindowService$delegate = LazyKt.lazy(ApplyMovieMoneyView$popupWindowService$2.INSTANCE);
        initView();
    }

    public /* synthetic */ ApplyMovieMoneyView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 2) != 0) {
            attributeSet = null;
        }
        this(context, attributeSet);
    }

    public final boolean isDetailActivity() {
        return this.isDetailActivity;
    }

    public final void setDetailActivity(boolean z) {
        this.isDetailActivity = z;
    }

    public final void initView() {
        LayoutInflater.from(getContext()).inflate(R.layout.widget_apply_m_money, this, true);
        initMoney();
        initListener();
    }

    public final void setMoney(int i) {
        this.currentMoney = i;
        TextView textView = (TextView) _$_findCachedViewById(R.id.tv_money);
        Intrinsics.checkNotNullExpressionValue(textView, "tv_money");
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(String.valueOf(this.currentMoney / 100));
        stringBuilder.append("元");
        textView.setText(stringBuilder.toString());
    }

    public final void addMoney(int i) {
        this.currentMoney += i;
        TextView textView = (TextView) _$_findCachedViewById(R.id.tv_money);
        Intrinsics.checkNotNullExpressionValue(textView, "tv_money");
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(String.valueOf(this.currentMoney / 100));
        stringBuilder.append("元");
        textView.setText(stringBuilder.toString());
    }

    public final void setTime(long j) {
        oneMinuteTimerHandler((int) (j - System.currentTimeMillis()));
        j = this.oneMinuteTimerHandler;
        if (j != null) {
            j.startTime();
        }
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void setAskStatus(@org.jetbrains.annotations.NotNull com.seven.movie.commonservice.community.bean.rep.ApplyMoviePage r13) {
        /*
        r12 = this;
        r0 = "applyMoviePage";
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0);
        r0 = com.seven.movie.community.R.color.text_66;
        r1 = new kotlin.jvm.internal.Ref$ObjectRef;
        r1.<init>();
        r2 = r13.getAskStatus();
        r1.element = r2;
        r2 = r13.getReplyId();
        r3 = r13.getEndTime();
        if (r3 == 0) goto L_0x0021;
    L_0x001c:
        r3 = r3.longValue();
        goto L_0x0023;
    L_0x0021:
        r3 = 0;
    L_0x0023:
        r5 = java.lang.System.currentTimeMillis();
        r5 = r3 - r5;
        r6 = (int) r5;
        r5 = r13.isLike();
        r7 = 1;
        r8 = 0;
        if (r5 != 0) goto L_0x0033;
    L_0x0032:
        goto L_0x003b;
    L_0x0033:
        r5 = r5.intValue();
        if (r5 != r7) goto L_0x003b;
    L_0x0039:
        r5 = 1;
        goto L_0x003c;
    L_0x003b:
        r5 = 0;
    L_0x003c:
        r12.setLike(r5);
        r5 = r1.element;
        r5 = (java.lang.Integer) r5;
        r9 = 3;
        r10 = "tv_finish";
        r11 = "iv_show_money";
        if (r5 != 0) goto L_0x004b;
    L_0x004a:
        goto L_0x0085;
    L_0x004b:
        r5 = r5.intValue();
        if (r5 != r9) goto L_0x0085;
    L_0x0051:
        if (r2 != 0) goto L_0x0054;
    L_0x0053:
        goto L_0x005a;
    L_0x0054:
        r2 = r2.intValue();
        if (r2 == 0) goto L_0x0085;
    L_0x005a:
        if (r6 <= 0) goto L_0x0085;
    L_0x005c:
        r12.showTime(r7);
        r12.setTime(r3);
        r12.enableApplyMoney(r7);
        r2 = com.seven.movie.community.R.id.iv_show_money;
        r2 = r12._$_findCachedViewById(r2);
        r2 = (android.widget.ImageView) r2;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r11);
        r2.setVisibility(r8);
        r2 = com.seven.movie.community.R.id.tv_finish;
        r2 = r12._$_findCachedViewById(r2);
        r2 = (android.widget.TextView) r2;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r10);
        r3 = "";
        r2.setText(r3);
        goto L_0x0163;
    L_0x0085:
        r2 = r1.element;
        r2 = (java.lang.Integer) r2;
        r3 = 8;
        if (r2 != 0) goto L_0x008e;
    L_0x008d:
        goto L_0x00bc;
    L_0x008e:
        r2 = r2.intValue();
        if (r2 != r7) goto L_0x00bc;
    L_0x0094:
        r0 = com.seven.movie.community.R.color.color_system1;
        r12.showTime(r8);
        r12.enableApplyMoney(r8);
        r2 = com.seven.movie.community.R.id.iv_show_money;
        r2 = r12._$_findCachedViewById(r2);
        r2 = (android.widget.ImageView) r2;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r11);
        r2.setVisibility(r3);
        r2 = com.seven.movie.community.R.id.tv_finish;
        r2 = r12._$_findCachedViewById(r2);
        r2 = (android.widget.TextView) r2;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r10);
        r3 = "审核中";
        r2.setText(r3);
        goto L_0x0163;
    L_0x00bc:
        r2 = r1.element;
        r2 = (java.lang.Integer) r2;
        if (r2 != 0) goto L_0x00c3;
    L_0x00c2:
        goto L_0x00f2;
    L_0x00c3:
        r2 = r2.intValue();
        if (r2 != r9) goto L_0x00f2;
    L_0x00c9:
        if (r6 > 0) goto L_0x00f2;
    L_0x00cb:
        r0 = com.seven.movie.community.R.color.text_66;
        r12.showTime(r8);
        r12.enableApplyMoney(r8);
        r2 = com.seven.movie.community.R.id.iv_show_money;
        r2 = r12._$_findCachedViewById(r2);
        r2 = (android.widget.ImageView) r2;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r11);
        r2.setVisibility(r8);
        r2 = com.seven.movie.community.R.id.tv_finish;
        r2 = r12._$_findCachedViewById(r2);
        r2 = (android.widget.TextView) r2;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r10);
        r3 = "已结束";
        r2.setText(r3);
        goto L_0x0163;
    L_0x00f2:
        r2 = r1.element;
        r2 = (java.lang.Integer) r2;
        r4 = 4;
        if (r2 != 0) goto L_0x00fa;
    L_0x00f9:
        goto L_0x012b;
    L_0x00fa:
        r2 = r2.intValue();
        if (r2 != r4) goto L_0x012b;
    L_0x0100:
        r0 = com.seven.movie.community.R.color.text_red;
        r12.showTime(r8);
        r12.enableApplyMoney(r8);
        r2 = com.seven.movie.community.R.id.iv_show_money;
        r2 = r12._$_findCachedViewById(r2);
        r2 = (android.widget.ImageView) r2;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r11);
        r2.setVisibility(r3);
        r2 = com.seven.movie.community.R.id.tv_finish;
        r2 = r12._$_findCachedViewById(r2);
        r2 = (android.widget.TextView) r2;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r10);
        r3 = "<u>已下架</u>";
        r3 = android.text.Html.fromHtml(r3);
        r2.setText(r3);
        goto L_0x0163;
    L_0x012b:
        r2 = r1.element;
        r2 = (java.lang.Integer) r2;
        r4 = 2;
        if (r2 != 0) goto L_0x0133;
    L_0x0132:
        goto L_0x0163;
    L_0x0133:
        r2 = r2.intValue();
        if (r2 != r4) goto L_0x0163;
    L_0x0139:
        r0 = com.seven.movie.community.R.color.text_red;
        r12.showTime(r8);
        r12.enableApplyMoney(r8);
        r2 = com.seven.movie.community.R.id.iv_show_money;
        r2 = r12._$_findCachedViewById(r2);
        r2 = (android.widget.ImageView) r2;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r11);
        r2.setVisibility(r3);
        r2 = com.seven.movie.community.R.id.tv_finish;
        r2 = r12._$_findCachedViewById(r2);
        r2 = (android.widget.TextView) r2;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r10);
        r3 = "<u>审核不通过</u>";
        r3 = android.text.Html.fromHtml(r3);
        r2.setText(r3);
    L_0x0163:
        r2 = com.seven.movie.community.R.id.tv_finish;
        r2 = r12._$_findCachedViewById(r2);
        r2 = (android.widget.TextView) r2;
        r3 = r12.getContext();
        r0 = androidx.core.content.ContextCompat.getColor(r3, r0);
        r2.setTextColor(r0);
        r0 = com.seven.movie.community.R.id.tv_finish;
        r0 = r12._$_findCachedViewById(r0);
        r0 = (android.widget.TextView) r0;
        r2 = new com.seven.movie.community.mvp.ui.widget.ApplyMovieMoneyView$setAskStatus$1;
        r2.<init>(r12, r1, r13);
        r0.setOnClickListener(r2);
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.community.mvp.ui.widget.ApplyMovieMoneyView.setAskStatus(com.seven.movie.commonservice.community.bean.rep.ApplyMoviePage):void");
    }

    public final void enableApplyMoney(boolean z) {
        RoundTextView roundTextView = (RoundTextView) _$_findCachedViewById(R.id.tv_append_money);
        String str = "tv_append_money";
        Intrinsics.checkNotNullExpressionValue(roundTextView, str);
        roundTextView.getDelegate().changeStyle(z ? R.style.button_commu_req_reward_hl : R.style.button_commu_req_reward_dis);
        roundTextView = (RoundTextView) _$_findCachedViewById(R.id.tv_append_money);
        Intrinsics.checkNotNullExpressionValue(roundTextView, str);
        roundTextView.setEnabled(z);
        TextViewCompat.setTextAppearance((RoundTextView) _$_findCachedViewById(R.id.tv_append_money), z ? R.style.text_theme1_14_bold : R.style.text_99_14_regular);
    }

    public final void showTime(boolean z) {
        LinearLayout linearLayout = (LinearLayout) _$_findCachedViewById(R.id.ll_time);
        Intrinsics.checkNotNullExpressionValue(linearLayout, "ll_time");
        int i = 0;
        linearLayout.setVisibility(z ? 0 : 8);
        TextView textView = (TextView) _$_findCachedViewById(R.id.tv_finish);
        Intrinsics.checkNotNullExpressionValue(textView, "tv_finish");
        if (z) {
            i = 8;
        }
        textView.setVisibility(i);
    }

    public final void setLikeNum(int i) {
        TextView textView = (TextView) _$_findCachedViewById(R.id.tv_collect);
        Intrinsics.checkNotNullExpressionValue(textView, "tv_collect");
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("想看 (");
        stringBuilder.append(i);
        stringBuilder.append(41);
        textView.setText(stringBuilder.toString());
    }

    public final void setApplyMovieNum(int i) {
        TextView textView = (TextView) _$_findCachedViewById(R.id.tv_apply_movie);
        Intrinsics.checkNotNullExpressionValue(textView, "tv_apply_movie");
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("推片 (");
        stringBuilder.append(i);
        stringBuilder.append(41);
        textView.setText(stringBuilder.toString());
    }

    public final void initMoney() {
        this.linearLayoutManager = new ApplyMovieMoneyView$initMoney$1(this, getContext());
        VerticalRecyclerView verticalRecyclerView = (VerticalRecyclerView) _$_findCachedViewById(R.id.rv_list);
        String str = "rv_list";
        Intrinsics.checkNotNullExpressionValue(verticalRecyclerView, str);
        verticalRecyclerView.setLayoutManager(this.linearLayoutManager);
        verticalRecyclerView = (VerticalRecyclerView) _$_findCachedViewById(R.id.rv_list);
        Intrinsics.checkNotNullExpressionValue(verticalRecyclerView, str);
        verticalRecyclerView.setAdapter(getApplyMoneyAdapter());
    }

    public final void setAskVideoItemData(@Nullable List<AskVideoItemp> list) {
        if (list != null) {
            getApplyMoneyAdapter().setNewData(list);
        }
    }

    public final void addAskVideoItemData(@Nullable List<AskVideoItemp> list) {
        if (list != null) {
            getApplyMoneyAdapter().addData(list);
        }
    }

    public final void addHeadAskVideoItemData(@NotNull AskVideoItemp askVideoItemp) {
        Intrinsics.checkNotNullParameter(askVideoItemp, "data");
        getApplyMoneyAdapter().addData(0, askVideoItemp);
    }

    public final void initListener() {
        ((LinearLayout) _$_findCachedViewById(R.id.ll_money)).setOnClickListener(new ApplyMovieMoneyView$initListener$1(this));
        ((TextView) _$_findCachedViewById(R.id.tv_collect)).setOnClickListener(new ApplyMovieMoneyView$initListener$2(this, 1000));
        ((TextView) _$_findCachedViewById(R.id.tv_apply_movie)).setOnClickListener(new ApplyMovieMoneyView$initListener$3(this));
        ((RoundTextView) _$_findCachedViewById(R.id.tv_append_money)).setOnClickListener(new ApplyMovieMoneyView$initListener$4(this));
    }

    public final void oneMinuteTimerHandler(int i) {
        destroyTimer();
        this.oneMinuteTimerHandler = new TimerHandler(i, 60000);
        TimerHandler timerHandler = this.oneMinuteTimerHandler;
        if (timerHandler != null) {
            timerHandler.setExecTimerListener(new ApplyMovieMoneyView$oneMinuteTimerHandler$1(this, i));
        }
    }

    public final void destroyTimer() {
        TimerHandler timerHandler = this.oneMinuteTimerHandler;
        if (timerHandler != null) {
            timerHandler.cancelTime();
        }
    }

    public final void showTime(int i) {
        i = TimesUtils.getMiniteToTimesInt((long) i);
        Integer num = (Integer) i.get(0);
        Integer num2 = (Integer) i.get(1);
        Integer num3 = (Integer) i.get(2);
        TextView textView = (TextView) _$_findCachedViewById(R.id.tv_time);
        Intrinsics.checkNotNullExpressionValue(textView, "tv_time");
        textView.setText("");
        String str = " 分";
        if (num != null) {
            if (num.intValue() == 0) {
                if (num2 != null) {
                    if (num2.intValue() == 0) {
                        ((TextView) _$_findCachedViewById(R.id.tv_time)).append(String.valueOf(num3.intValue()));
                        ((TextView) _$_findCachedViewById(R.id.tv_time)).append(TextStyleUtils.specifyColorAndSizeStyle(getContext(), str, R.color.color_666, 14));
                        return;
                    }
                }
            }
        }
        String str2 = " 时 ";
        if (num != null) {
            if (num.intValue() == 0) {
                ((TextView) _$_findCachedViewById(R.id.tv_time)).append(String.valueOf(num2.intValue()));
                ((TextView) _$_findCachedViewById(R.id.tv_time)).append(TextStyleUtils.specifyColorAndSizeStyle(getContext(), str2, R.color.color_666, 14));
                ((TextView) _$_findCachedViewById(R.id.tv_time)).append(String.valueOf(num3.intValue()));
                ((TextView) _$_findCachedViewById(R.id.tv_time)).append(TextStyleUtils.specifyColorAndSizeStyle(getContext(), str, R.color.color_666, 14));
                return;
            }
        }
        ((TextView) _$_findCachedViewById(R.id.tv_time)).append(String.valueOf(num.intValue()));
        ((TextView) _$_findCachedViewById(R.id.tv_time)).append(TextStyleUtils.specifyColorAndSizeStyle(getContext(), " 天 ", R.color.color_666, 14));
        ((TextView) _$_findCachedViewById(R.id.tv_time)).append(String.valueOf(num2.intValue()));
        ((TextView) _$_findCachedViewById(R.id.tv_time)).append(TextStyleUtils.specifyColorAndSizeStyle(getContext(), str2, R.color.color_666, 14));
        ((TextView) _$_findCachedViewById(R.id.tv_time)).append(String.valueOf(num3.intValue()));
        ((TextView) _$_findCachedViewById(R.id.tv_time)).append(TextStyleUtils.specifyColorAndSizeStyle(getContext(), str, R.color.color_666, 14));
    }

    public final void showEndTime() {
        showTime(false);
        enableApplyMoney(false);
        ImageView imageView = (ImageView) _$_findCachedViewById(R.id.iv_show_money);
        Intrinsics.checkNotNullExpressionValue(imageView, "iv_show_money");
        imageView.setVisibility(0);
        TextView textView = (TextView) _$_findCachedViewById(R.id.tv_finish);
        Intrinsics.checkNotNullExpressionValue(textView, "tv_finish");
        textView.setText("已结束");
        ((TextView) _$_findCachedViewById(R.id.tv_finish)).setTextColor(ContextCompat.getColor(getContext(), R.color.text_66));
    }

    public final void showBottomView(boolean z) {
        LinearLayout linearLayout = (LinearLayout) _$_findCachedViewById(R.id.ll_bottom);
        Intrinsics.checkNotNullExpressionValue(linearLayout, "ll_bottom");
        int i = 0;
        linearLayout.setVisibility(z ? 0 : 8);
        View _$_findCachedViewById = _$_findCachedViewById(R.id.v_community_divider);
        Intrinsics.checkNotNullExpressionValue(_$_findCachedViewById, "v_community_divider");
        if (!z) {
            i = 8;
        }
        _$_findCachedViewById.setVisibility(i);
    }

    public final void setApplyMovieListener(@NotNull CommunityItemApplyClickListener communityItemApplyClickListener) {
        Intrinsics.checkNotNullParameter(communityItemApplyClickListener, "communityItemApplyClickListener");
        this.communityItemApplyClickListener = communityItemApplyClickListener;
    }

    public final void setMoneyListener(@NotNull RefreshDataListener refreshDataListener) {
        Intrinsics.checkNotNullParameter(refreshDataListener, "listener");
        ((StatusView) _$_findCachedViewById(R.id.sv_status)).setListener(refreshDataListener);
    }

    public final void setLike(boolean z) {
        TextViewCompat.setTextAppearance((TextView) _$_findCachedViewById(R.id.tv_collect), z ? R.style.text_theme1_15_regular : R.style.text_main_15_regular);
    }

    public final void setMoneyStatus(int i) {
        ((StatusView) _$_findCachedViewById(R.id.sv_status)).status(i);
    }

    public final void onClickTotalBounty() {
        String str = "ll_list";
        RoundLinearLayout roundLinearLayout;
        if (this.showMoney) {
            roundLinearLayout = (RoundLinearLayout) _$_findCachedViewById(R.id.ll_list);
            Intrinsics.checkNotNullExpressionValue(roundLinearLayout, str);
            roundLinearLayout.setVisibility(0);
            ((ImageView) _$_findCachedViewById(R.id.iv_show_money)).setImageResource(R.mipmap.commu_req_up);
        } else {
            roundLinearLayout = (RoundLinearLayout) _$_findCachedViewById(R.id.ll_list);
            Intrinsics.checkNotNullExpressionValue(roundLinearLayout, str);
            roundLinearLayout.setVisibility(8);
            ((ImageView) _$_findCachedViewById(R.id.iv_show_money)).setImageResource(R.mipmap.commu_req_unfold);
        }
        this.showMoney ^= 1;
    }
}
