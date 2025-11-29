package com.seven.movie.community.mvp.p073ui.widget;

import android.app.Activity;
import android.content.Context;
import android.text.Html;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.core.widget.TextViewCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.common.use.delayclick.HOnClickListener;
import com.common.use.util.TimerHandler;
import com.flyco.roundview.RoundLinearLayout;
import com.flyco.roundview.RoundTextView;
import com.jess.arms.integration.AppManager;
import com.seven.movie.commonres.utils.TextStyleUtils;
import com.seven.movie.commonres.utils.TimesUtils;
import com.seven.movie.commonres.widget.VerticalRecyclerView;
import com.seven.movie.commonservice.community.bean.rep.ApplyMoviePage;
import com.seven.movie.commonservice.community.bean.rep.AskVideoItemp;
import com.seven.movie.commonservice.dialog.service.PopupWindowService;
import com.seven.movie.community.C4334R;
import com.seven.movie.community.mvp.p073ui.adapter.ApplyMoneyAdapter;
import com.seven.movie.community.mvp.p073ui.widget.StatusView;
import com.seven.movie.community.mvp.p073ui.widget.listener.CommunityItemApplyClickListener;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import okhttp3.internal.cache.DiskLruCache;
import org.eclipse.jetty.http.HttpMethods;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0007\u0018\u0000 H2\u00020\u0001:\u0001HB\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u0016\u0010 \u001a\u00020!2\u000e\u0010\"\u001a\n\u0012\u0004\u0012\u00020$\u0018\u00010#J\u000e\u0010%\u001a\u00020!2\u0006\u0010&\u001a\u00020$J\u000e\u0010'\u001a\u00020!2\u0006\u0010(\u001a\u00020\u0010J\u0006\u0010)\u001a\u00020!J\u000e\u0010*\u001a\u00020!2\u0006\u0010+\u001a\u00020\u0012J\u0006\u0010,\u001a\u00020!J\u0006\u0010-\u001a\u00020!J\u0006\u0010.\u001a\u00020!J\u0006\u0010/\u001a\u00020!J\u000e\u0010\u0018\u001a\u00020!2\u0006\u00100\u001a\u00020\u0010J\u000e\u00101\u001a\u00020!2\u0006\u0010\r\u001a\u00020\u000eJ\u000e\u00102\u001a\u00020!2\u0006\u00103\u001a\u00020\u0010J\u000e\u00104\u001a\u00020!2\u0006\u00105\u001a\u000206J\u0016\u00107\u001a\u00020!2\u000e\u0010\"\u001a\n\u0012\u0004\u0012\u00020$\u0018\u00010#J\u000e\u00108\u001a\u00020!2\u0006\u00109\u001a\u00020\u0012J\u000e\u0010:\u001a\u00020!2\u0006\u00103\u001a\u00020\u0010J\u000e\u0010;\u001a\u00020!2\u0006\u0010(\u001a\u00020\u0010J\u000e\u0010<\u001a\u00020!2\u0006\u0010=\u001a\u00020>J\u000e\u0010?\u001a\u00020!2\u0006\u0010@\u001a\u00020\u0010J\u000e\u0010A\u001a\u00020!2\u0006\u00100\u001a\u00020BJ\u000e\u0010C\u001a\u00020!2\u0006\u0010D\u001a\u00020\u0012J\u0006\u0010E\u001a\u00020!J\u000e\u0010F\u001a\u00020!2\u0006\u0010D\u001a\u00020\u0012J\u000e\u0010F\u001a\u00020!2\u0006\u0010G\u001a\u00020\u0010R\u001b\u0010\u0007\u001a\u00020\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\nR\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0011\u001a\u00020\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u001a\u001a\u00020\u001b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\f\u001a\u0004\b\u001c\u0010\u001dR\u000e\u0010\u001f\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006I"}, m104d2 = {"Lcom/seven/movie/community/mvp/ui/widget/ApplyMovieMoneyView;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attr", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "applyMoneyAdapter", "Lcom/seven/movie/community/mvp/ui/adapter/ApplyMoneyAdapter;", "getApplyMoneyAdapter", "()Lcom/seven/movie/community/mvp/ui/adapter/ApplyMoneyAdapter;", "applyMoneyAdapter$delegate", "Lkotlin/Lazy;", "communityItemApplyClickListener", "Lcom/seven/movie/community/mvp/ui/widget/listener/CommunityItemApplyClickListener;", "currentMoney", "", "isDetailActivity", "", "()Z", "setDetailActivity", "(Z)V", "linearLayoutManager", "Landroidx/recyclerview/widget/LinearLayoutManager;", "oneMinuteTimerHandler", "Lcom/common/use/util/TimerHandler;", "popupWindowService", "Lcom/seven/movie/commonservice/dialog/service/PopupWindowService;", "getPopupWindowService", "()Lcom/seven/movie/commonservice/dialog/service/PopupWindowService;", "popupWindowService$delegate", "showMoney", "addAskVideoItemData", "", "datas", "", "Lcom/seven/movie/commonservice/community/bean/rep/AskVideoItemp;", "addHeadAskVideoItemData", "data", "addMoney", "money", "destroyTimer", "enableApplyMoney", "enable", "initListener", "initMoney", "initView", "onClickTotalBounty", "timer", "setApplyMovieListener", "setApplyMovieNum", "num", "setAskStatus", "applyMoviePage", "Lcom/seven/movie/commonservice/community/bean/rep/ApplyMoviePage;", "setAskVideoItemData", "setLike", "like", "setLikeNum", "setMoney", "setMoneyListener", "listener", "Lcom/seven/movie/community/mvp/ui/widget/StatusView$RefreshDataListener;", "setMoneyStatus", "status", "setTime", "", "showBottomView", "show", "showEndTime", "showTime", "intervalTime", "Companion", "module_community_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.community.mvp.ui.widget.ApplyMovieMoneyView */
/* loaded from: classes11.dex */
public final class ApplyMovieMoneyView extends LinearLayout {
    public static final Companion Companion = new Companion(null);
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

    private final ApplyMoneyAdapter getApplyMoneyAdapter() {
        return (ApplyMoneyAdapter) this.applyMoneyAdapter$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final PopupWindowService getPopupWindowService() {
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
        View findViewById = findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ApplyMovieMoneyView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Lazy lazy;
        Lazy lazy2;
        Intrinsics.checkNotNullParameter(context, "context");
        lazy = LazyKt__LazyJVMKt.lazy(ApplyMovieMoneyView$applyMoneyAdapter$2.INSTANCE);
        this.applyMoneyAdapter$delegate = lazy;
        this.showMoney = true;
        lazy2 = LazyKt__LazyJVMKt.lazy(ApplyMovieMoneyView$popupWindowService$2.INSTANCE);
        this.popupWindowService$delegate = lazy2;
        initView();
    }

    public /* synthetic */ ApplyMovieMoneyView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    public final boolean isDetailActivity() {
        return this.isDetailActivity;
    }

    public final void setDetailActivity(boolean z) {
        this.isDetailActivity = z;
    }

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, m104d2 = {"Lcom/seven/movie/community/mvp/ui/widget/ApplyMovieMoneyView$Companion;", "", "()V", HttpMethods.DELETE, "", "ONLINE", DiskLruCache.REMOVE, "REVIEW", "REVIEW_FAILURE", "module_community_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
    /* renamed from: com.seven.movie.community.mvp.ui.widget.ApplyMovieMoneyView$Companion */
    /* loaded from: classes11.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final void initView() {
        LayoutInflater.from(getContext()).inflate(C4334R.C4341layout.widget_apply_m_money, (ViewGroup) this, true);
        initMoney();
        initListener();
    }

    public final void setMoney(int i) {
        this.currentMoney = i;
        TextView tv_money = (TextView) _$_findCachedViewById(C4334R.C4339id.tv_money);
        Intrinsics.checkNotNullExpressionValue(tv_money, "tv_money");
        tv_money.setText(String.valueOf(this.currentMoney / 100) + "元");
    }

    public final void addMoney(int i) {
        this.currentMoney += i;
        TextView tv_money = (TextView) _$_findCachedViewById(C4334R.C4339id.tv_money);
        Intrinsics.checkNotNullExpressionValue(tv_money, "tv_money");
        tv_money.setText(String.valueOf(this.currentMoney / 100) + "元");
    }

    public final void setTime(long j) {
        oneMinuteTimerHandler((int) (j - System.currentTimeMillis()));
        TimerHandler timerHandler = this.oneMinuteTimerHandler;
        if (timerHandler != null) {
            timerHandler.startTime();
        }
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [T, java.lang.Integer] */
    public final void setAskStatus(@NotNull final ApplyMoviePage applyMoviePage) {
        Intrinsics.checkNotNullParameter(applyMoviePage, "applyMoviePage");
        int i = C4334R.C4337color.text_66;
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = applyMoviePage.getAskStatus();
        Integer replyId = applyMoviePage.getReplyId();
        Long endTime = applyMoviePage.getEndTime();
        long longValue = endTime != null ? endTime.longValue() : 0L;
        int currentTimeMillis = (int) (longValue - System.currentTimeMillis());
        Integer isLike = applyMoviePage.isLike();
        setLike(isLike != null && isLike.intValue() == 1);
        Integer num = (Integer) objectRef.element;
        if (num != null && num.intValue() == 3 && ((replyId == null || replyId.intValue() != 0) && currentTimeMillis > 0)) {
            showTime(true);
            setTime(longValue);
            enableApplyMoney(true);
            ImageView iv_show_money = (ImageView) _$_findCachedViewById(C4334R.C4339id.iv_show_money);
            Intrinsics.checkNotNullExpressionValue(iv_show_money, "iv_show_money");
            iv_show_money.setVisibility(0);
            TextView tv_finish = (TextView) _$_findCachedViewById(C4334R.C4339id.tv_finish);
            Intrinsics.checkNotNullExpressionValue(tv_finish, "tv_finish");
            tv_finish.setText("");
        } else {
            Integer num2 = (Integer) objectRef.element;
            if (num2 != null && num2.intValue() == 1) {
                i = C4334R.C4337color.color_system1;
                showTime(false);
                enableApplyMoney(false);
                ImageView iv_show_money2 = (ImageView) _$_findCachedViewById(C4334R.C4339id.iv_show_money);
                Intrinsics.checkNotNullExpressionValue(iv_show_money2, "iv_show_money");
                iv_show_money2.setVisibility(8);
                TextView tv_finish2 = (TextView) _$_findCachedViewById(C4334R.C4339id.tv_finish);
                Intrinsics.checkNotNullExpressionValue(tv_finish2, "tv_finish");
                tv_finish2.setText("审核中");
            } else {
                Integer num3 = (Integer) objectRef.element;
                if (num3 != null && num3.intValue() == 3 && currentTimeMillis <= 0) {
                    i = C4334R.C4337color.text_66;
                    showTime(false);
                    enableApplyMoney(false);
                    ImageView iv_show_money3 = (ImageView) _$_findCachedViewById(C4334R.C4339id.iv_show_money);
                    Intrinsics.checkNotNullExpressionValue(iv_show_money3, "iv_show_money");
                    iv_show_money3.setVisibility(0);
                    TextView tv_finish3 = (TextView) _$_findCachedViewById(C4334R.C4339id.tv_finish);
                    Intrinsics.checkNotNullExpressionValue(tv_finish3, "tv_finish");
                    tv_finish3.setText("已结束");
                } else {
                    Integer num4 = (Integer) objectRef.element;
                    if (num4 != null && num4.intValue() == 4) {
                        i = C4334R.C4337color.text_red;
                        showTime(false);
                        enableApplyMoney(false);
                        ImageView iv_show_money4 = (ImageView) _$_findCachedViewById(C4334R.C4339id.iv_show_money);
                        Intrinsics.checkNotNullExpressionValue(iv_show_money4, "iv_show_money");
                        iv_show_money4.setVisibility(8);
                        TextView tv_finish4 = (TextView) _$_findCachedViewById(C4334R.C4339id.tv_finish);
                        Intrinsics.checkNotNullExpressionValue(tv_finish4, "tv_finish");
                        tv_finish4.setText(Html.fromHtml("<u>已下架</u>"));
                    } else {
                        Integer num5 = (Integer) objectRef.element;
                        if (num5 != null && num5.intValue() == 2) {
                            i = C4334R.C4337color.text_red;
                            showTime(false);
                            enableApplyMoney(false);
                            ImageView iv_show_money5 = (ImageView) _$_findCachedViewById(C4334R.C4339id.iv_show_money);
                            Intrinsics.checkNotNullExpressionValue(iv_show_money5, "iv_show_money");
                            iv_show_money5.setVisibility(8);
                            TextView tv_finish5 = (TextView) _$_findCachedViewById(C4334R.C4339id.tv_finish);
                            Intrinsics.checkNotNullExpressionValue(tv_finish5, "tv_finish");
                            tv_finish5.setText(Html.fromHtml("<u>审核不通过</u>"));
                        }
                    }
                }
            }
        }
        ((TextView) _$_findCachedViewById(C4334R.C4339id.tv_finish)).setTextColor(ContextCompat.getColor(getContext(), i));
        ((TextView) _$_findCachedViewById(C4334R.C4339id.tv_finish)).setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.community.mvp.ui.widget.ApplyMovieMoneyView$setAskStatus$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PopupWindowService popupWindowService;
                Integer num6;
                Integer num7 = (Integer) objectRef.element;
                if ((num7 != null && num7.intValue() == 4) || ((num6 = (Integer) objectRef.element) != null && num6.intValue() == 2)) {
                    popupWindowService = ApplyMovieMoneyView.this.getPopupWindowService();
                    AppManager appManager = AppManager.getAppManager();
                    Intrinsics.checkNotNullExpressionValue(appManager, "AppManager.getAppManager()");
                    Activity topActivity = appManager.getTopActivity();
                    String auditRefushMsg = applyMoviePage.getAuditRefushMsg();
                    if (auditRefushMsg == null) {
                        auditRefushMsg = "";
                    }
                    popupWindowService.centerPopupOneConfirm(topActivity, auditRefushMsg, "确定", null);
                }
            }
        });
    }

    public final void enableApplyMoney(boolean z) {
        RoundTextView tv_append_money = (RoundTextView) _$_findCachedViewById(C4334R.C4339id.tv_append_money);
        Intrinsics.checkNotNullExpressionValue(tv_append_money, "tv_append_money");
        tv_append_money.getDelegate().changeStyle(z ? C4334R.C4342style.button_commu_req_reward_hl : C4334R.C4342style.button_commu_req_reward_dis);
        RoundTextView tv_append_money2 = (RoundTextView) _$_findCachedViewById(C4334R.C4339id.tv_append_money);
        Intrinsics.checkNotNullExpressionValue(tv_append_money2, "tv_append_money");
        tv_append_money2.setEnabled(z);
        TextViewCompat.setTextAppearance((RoundTextView) _$_findCachedViewById(C4334R.C4339id.tv_append_money), z ? C4334R.C4342style.text_theme1_14_bold : C4334R.C4342style.text_99_14_regular);
    }

    public final void showTime(boolean z) {
        LinearLayout ll_time = (LinearLayout) _$_findCachedViewById(C4334R.C4339id.ll_time);
        Intrinsics.checkNotNullExpressionValue(ll_time, "ll_time");
        int i = 0;
        ll_time.setVisibility(z ? 0 : 8);
        TextView tv_finish = (TextView) _$_findCachedViewById(C4334R.C4339id.tv_finish);
        Intrinsics.checkNotNullExpressionValue(tv_finish, "tv_finish");
        if (z) {
            i = 8;
        }
        tv_finish.setVisibility(i);
    }

    public final void setLikeNum(int i) {
        TextView tv_collect = (TextView) _$_findCachedViewById(C4334R.C4339id.tv_collect);
        Intrinsics.checkNotNullExpressionValue(tv_collect, "tv_collect");
        tv_collect.setText("想看 (" + i + ')');
    }

    public final void setApplyMovieNum(int i) {
        TextView tv_apply_movie = (TextView) _$_findCachedViewById(C4334R.C4339id.tv_apply_movie);
        Intrinsics.checkNotNullExpressionValue(tv_apply_movie, "tv_apply_movie");
        tv_apply_movie.setText("推片 (" + i + ')');
    }

    public final void initMoney() {
        final Context context = getContext();
        this.linearLayoutManager = new LinearLayoutManager(context) { // from class: com.seven.movie.community.mvp.ui.widget.ApplyMovieMoneyView$initMoney$1
            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public boolean canScrollVertically() {
                return true;
            }
        };
        VerticalRecyclerView rv_list = (VerticalRecyclerView) _$_findCachedViewById(C4334R.C4339id.rv_list);
        Intrinsics.checkNotNullExpressionValue(rv_list, "rv_list");
        rv_list.setLayoutManager(this.linearLayoutManager);
        VerticalRecyclerView rv_list2 = (VerticalRecyclerView) _$_findCachedViewById(C4334R.C4339id.rv_list);
        Intrinsics.checkNotNullExpressionValue(rv_list2, "rv_list");
        rv_list2.setAdapter(getApplyMoneyAdapter());
    }

    public final void setAskVideoItemData(@Nullable List<AskVideoItemp> list) {
        if (list != null) {
            getApplyMoneyAdapter().setNewData(list);
        }
    }

    public final void addAskVideoItemData(@Nullable List<AskVideoItemp> list) {
        if (list != null) {
            getApplyMoneyAdapter().addData((Collection) list);
        }
    }

    public final void addHeadAskVideoItemData(@NotNull AskVideoItemp data) {
        Intrinsics.checkNotNullParameter(data, "data");
        getApplyMoneyAdapter().addData(0, (int) data);
    }

    public final void initListener() {
        ((LinearLayout) _$_findCachedViewById(C4334R.C4339id.ll_money)).setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.community.mvp.ui.widget.ApplyMovieMoneyView$initListener$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CommunityItemApplyClickListener communityItemApplyClickListener;
                communityItemApplyClickListener = ApplyMovieMoneyView.this.communityItemApplyClickListener;
                if (communityItemApplyClickListener != null) {
                    communityItemApplyClickListener.onShowTotalBounty();
                }
            }
        });
        ((TextView) _$_findCachedViewById(C4334R.C4339id.tv_collect)).setOnClickListener(new HOnClickListener(1000) { // from class: com.seven.movie.community.mvp.ui.widget.ApplyMovieMoneyView$initListener$2
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(@Nullable View view) {
                CommunityItemApplyClickListener communityItemApplyClickListener;
                communityItemApplyClickListener = ApplyMovieMoneyView.this.communityItemApplyClickListener;
                if (communityItemApplyClickListener != null) {
                    communityItemApplyClickListener.onLikeClick();
                }
            }
        });
        ((TextView) _$_findCachedViewById(C4334R.C4339id.tv_apply_movie)).setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.community.mvp.ui.widget.ApplyMovieMoneyView$initListener$3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CommunityItemApplyClickListener communityItemApplyClickListener;
                communityItemApplyClickListener = ApplyMovieMoneyView.this.communityItemApplyClickListener;
                if (communityItemApplyClickListener != null) {
                    communityItemApplyClickListener.onDetailClick();
                }
            }
        });
        ((RoundTextView) _$_findCachedViewById(C4334R.C4339id.tv_append_money)).setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.community.mvp.ui.widget.ApplyMovieMoneyView$initListener$4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CommunityItemApplyClickListener communityItemApplyClickListener;
                communityItemApplyClickListener = ApplyMovieMoneyView.this.communityItemApplyClickListener;
                if (communityItemApplyClickListener != null) {
                    communityItemApplyClickListener.onAppendMoneyClick();
                }
            }
        });
    }

    public final void oneMinuteTimerHandler(final int i) {
        destroyTimer();
        this.oneMinuteTimerHandler = new TimerHandler(i, 60000L);
        TimerHandler timerHandler = this.oneMinuteTimerHandler;
        if (timerHandler != null) {
            timerHandler.setExecTimerListener(new TimerHandler.ExecTimerListener() { // from class: com.seven.movie.community.mvp.ui.widget.ApplyMovieMoneyView$oneMinuteTimerHandler$1
                @Override // com.common.use.util.TimerHandler.ExecTimerListener
                public void execInterval(int i2) {
                    ApplyMovieMoneyView.this.showTime(i - ((i2 * 1000) * 60));
                }

                @Override // com.common.use.util.TimerHandler.ExecTimerListener
                public void autoFinish() {
                    ApplyMovieMoneyView.this.showEndTime();
                }
            });
        }
    }

    public final void destroyTimer() {
        TimerHandler timerHandler = this.oneMinuteTimerHandler;
        if (timerHandler != null) {
            timerHandler.cancelTime();
        }
    }

    public final void showTime(int i) {
        List<Integer> miniteToTimesInt = TimesUtils.getMiniteToTimesInt(i);
        Integer num = miniteToTimesInt.get(0);
        Integer num2 = miniteToTimesInt.get(1);
        Integer num3 = miniteToTimesInt.get(2);
        TextView tv_time = (TextView) _$_findCachedViewById(C4334R.C4339id.tv_time);
        Intrinsics.checkNotNullExpressionValue(tv_time, "tv_time");
        tv_time.setText("");
        if (num != null && num.intValue() == 0 && num2 != null && num2.intValue() == 0) {
            ((TextView) _$_findCachedViewById(C4334R.C4339id.tv_time)).append(String.valueOf(num3.intValue()));
            ((TextView) _$_findCachedViewById(C4334R.C4339id.tv_time)).append(TextStyleUtils.specifyColorAndSizeStyle(getContext(), " 分", C4334R.C4337color.color_666, 14));
        } else if (num != null && num.intValue() == 0) {
            ((TextView) _$_findCachedViewById(C4334R.C4339id.tv_time)).append(String.valueOf(num2.intValue()));
            ((TextView) _$_findCachedViewById(C4334R.C4339id.tv_time)).append(TextStyleUtils.specifyColorAndSizeStyle(getContext(), " 时 ", C4334R.C4337color.color_666, 14));
            ((TextView) _$_findCachedViewById(C4334R.C4339id.tv_time)).append(String.valueOf(num3.intValue()));
            ((TextView) _$_findCachedViewById(C4334R.C4339id.tv_time)).append(TextStyleUtils.specifyColorAndSizeStyle(getContext(), " 分", C4334R.C4337color.color_666, 14));
        } else {
            ((TextView) _$_findCachedViewById(C4334R.C4339id.tv_time)).append(String.valueOf(num.intValue()));
            ((TextView) _$_findCachedViewById(C4334R.C4339id.tv_time)).append(TextStyleUtils.specifyColorAndSizeStyle(getContext(), " 天 ", C4334R.C4337color.color_666, 14));
            ((TextView) _$_findCachedViewById(C4334R.C4339id.tv_time)).append(String.valueOf(num2.intValue()));
            ((TextView) _$_findCachedViewById(C4334R.C4339id.tv_time)).append(TextStyleUtils.specifyColorAndSizeStyle(getContext(), " 时 ", C4334R.C4337color.color_666, 14));
            ((TextView) _$_findCachedViewById(C4334R.C4339id.tv_time)).append(String.valueOf(num3.intValue()));
            ((TextView) _$_findCachedViewById(C4334R.C4339id.tv_time)).append(TextStyleUtils.specifyColorAndSizeStyle(getContext(), " 分", C4334R.C4337color.color_666, 14));
        }
    }

    public final void showEndTime() {
        showTime(false);
        enableApplyMoney(false);
        ImageView iv_show_money = (ImageView) _$_findCachedViewById(C4334R.C4339id.iv_show_money);
        Intrinsics.checkNotNullExpressionValue(iv_show_money, "iv_show_money");
        iv_show_money.setVisibility(0);
        TextView tv_finish = (TextView) _$_findCachedViewById(C4334R.C4339id.tv_finish);
        Intrinsics.checkNotNullExpressionValue(tv_finish, "tv_finish");
        tv_finish.setText("已结束");
        ((TextView) _$_findCachedViewById(C4334R.C4339id.tv_finish)).setTextColor(ContextCompat.getColor(getContext(), C4334R.C4337color.text_66));
    }

    public final void showBottomView(boolean z) {
        LinearLayout ll_bottom = (LinearLayout) _$_findCachedViewById(C4334R.C4339id.ll_bottom);
        Intrinsics.checkNotNullExpressionValue(ll_bottom, "ll_bottom");
        int i = 0;
        ll_bottom.setVisibility(z ? 0 : 8);
        View v_community_divider = _$_findCachedViewById(C4334R.C4339id.v_community_divider);
        Intrinsics.checkNotNullExpressionValue(v_community_divider, "v_community_divider");
        if (!z) {
            i = 8;
        }
        v_community_divider.setVisibility(i);
    }

    public final void setApplyMovieListener(@NotNull CommunityItemApplyClickListener communityItemApplyClickListener) {
        Intrinsics.checkNotNullParameter(communityItemApplyClickListener, "communityItemApplyClickListener");
        this.communityItemApplyClickListener = communityItemApplyClickListener;
    }

    public final void setMoneyListener(@NotNull StatusView.RefreshDataListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((StatusView) _$_findCachedViewById(C4334R.C4339id.sv_status)).setListener(listener);
    }

    public final void setLike(boolean z) {
        TextViewCompat.setTextAppearance((TextView) _$_findCachedViewById(C4334R.C4339id.tv_collect), z ? C4334R.C4342style.text_theme1_15_regular : C4334R.C4342style.text_main_15_regular);
    }

    public final void setMoneyStatus(int i) {
        ((StatusView) _$_findCachedViewById(C4334R.C4339id.sv_status)).status(i);
    }

    public final void onClickTotalBounty() {
        if (this.showMoney) {
            RoundLinearLayout ll_list = (RoundLinearLayout) _$_findCachedViewById(C4334R.C4339id.ll_list);
            Intrinsics.checkNotNullExpressionValue(ll_list, "ll_list");
            ll_list.setVisibility(0);
            ((ImageView) _$_findCachedViewById(C4334R.C4339id.iv_show_money)).setImageResource(C4334R.mipmap.commu_req_up);
        } else {
            RoundLinearLayout ll_list2 = (RoundLinearLayout) _$_findCachedViewById(C4334R.C4339id.ll_list);
            Intrinsics.checkNotNullExpressionValue(ll_list2, "ll_list");
            ll_list2.setVisibility(8);
            ((ImageView) _$_findCachedViewById(C4334R.C4339id.iv_show_money)).setImageResource(C4334R.mipmap.commu_req_unfold);
        }
        this.showMoney = !this.showMoney;
    }
}
