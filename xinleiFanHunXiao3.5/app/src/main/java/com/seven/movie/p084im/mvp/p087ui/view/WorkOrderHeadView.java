package com.seven.movie.p084im.mvp.p087ui.view;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.common.use.delayclick.HOnClickListener;
import com.common.use.util.StringUtils;
import com.flyco.roundview.RoundLinearLayout;
import com.google.gson.Gson;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.commonres.image.HImageConfig;
import com.seven.movie.commonservice.dialog.service.PopupWindowService;
import com.seven.movie.p084im.C4615R;
import com.seven.movie.p084im.mvp.model.entity.rep.IMOrderInfo;
import com.seven.movie.p084im.mvp.model.entity.req.WorkOrderGameInfoq;
import com.seven.movie.p084im.mvp.p087ui.adapter.WorkOrderHeaderAdapter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\b\u0010$\u001a\u00020%H\u0002J\b\u0010&\u001a\u00020%H\u0002J\b\u0010'\u001a\u00020%H\u0002J\u0010\u0010(\u001a\u00020%2\b\u0010\u0007\u001a\u0004\u0018\u00010\bJ\u000e\u0010)\u001a\u00020%2\u0006\u0010\u0018\u001a\u00020\u0019J\b\u0010*\u001a\u00020%H\u0002R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\r\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001b\u0010\u0012\u001a\u00020\u00138FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u001fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#¨\u0006+"}, m104d2 = {"Lcom/seven/movie/im/mvp/ui/view/WorkOrderHeadView;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attributeSet", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "iMOrderInfo", "Lcom/seven/movie/im/mvp/model/entity/rep/IMOrderInfo;", "getIMOrderInfo", "()Lcom/seven/movie/im/mvp/model/entity/rep/IMOrderInfo;", "setIMOrderInfo", "(Lcom/seven/movie/im/mvp/model/entity/rep/IMOrderInfo;)V", "isExpand", "", "()Z", "setExpand", "(Z)V", "mPopupWindowService", "Lcom/seven/movie/commonservice/dialog/service/PopupWindowService;", "getMPopupWindowService", "()Lcom/seven/movie/commonservice/dialog/service/PopupWindowService;", "mPopupWindowService$delegate", "Lkotlin/Lazy;", "mVideoOnClickListener", "Lcom/common/use/delayclick/HOnClickListener;", "getMVideoOnClickListener", "()Lcom/common/use/delayclick/HOnClickListener;", "setMVideoOnClickListener", "(Lcom/common/use/delayclick/HOnClickListener;)V", "workOrderHeaderAdapter", "Lcom/seven/movie/im/mvp/ui/adapter/WorkOrderHeaderAdapter;", "getWorkOrderHeaderAdapter", "()Lcom/seven/movie/im/mvp/ui/adapter/WorkOrderHeaderAdapter;", "setWorkOrderHeaderAdapter", "(Lcom/seven/movie/im/mvp/ui/adapter/WorkOrderHeaderAdapter;)V", "expandText", "", "initRecyclerView", "initView", "setData", "setVideoOnClickListener", "shrinkText", "module_im_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.im.mvp.ui.view.WorkOrderHeadView */
/* loaded from: classes13.dex */
public final class WorkOrderHeadView extends LinearLayout {
    private HashMap _$_findViewCache;
    @Nullable
    private IMOrderInfo iMOrderInfo;
    private boolean isExpand;
    @NotNull
    private final Lazy mPopupWindowService$delegate;
    @Nullable
    private HOnClickListener mVideoOnClickListener;
    @Nullable
    private WorkOrderHeaderAdapter workOrderHeaderAdapter;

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

    @NotNull
    public final PopupWindowService getMPopupWindowService() {
        return (PopupWindowService) this.mPopupWindowService$delegate.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WorkOrderHeadView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Lazy lazy;
        Intrinsics.checkNotNullParameter(context, "context");
        initView();
        lazy = LazyKt__LazyJVMKt.lazy(WorkOrderHeadView$mPopupWindowService$2.INSTANCE);
        this.mPopupWindowService$delegate = lazy;
    }

    public /* synthetic */ WorkOrderHeadView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    public final boolean isExpand() {
        return this.isExpand;
    }

    public final void setExpand(boolean z) {
        this.isExpand = z;
    }

    @Nullable
    public final IMOrderInfo getIMOrderInfo() {
        return this.iMOrderInfo;
    }

    public final void setIMOrderInfo(@Nullable IMOrderInfo iMOrderInfo) {
        this.iMOrderInfo = iMOrderInfo;
    }

    @Nullable
    public final WorkOrderHeaderAdapter getWorkOrderHeaderAdapter() {
        return this.workOrderHeaderAdapter;
    }

    public final void setWorkOrderHeaderAdapter(@Nullable WorkOrderHeaderAdapter workOrderHeaderAdapter) {
        this.workOrderHeaderAdapter = workOrderHeaderAdapter;
    }

    @Nullable
    public final HOnClickListener getMVideoOnClickListener() {
        return this.mVideoOnClickListener;
    }

    public final void setMVideoOnClickListener(@Nullable HOnClickListener hOnClickListener) {
        this.mVideoOnClickListener = hOnClickListener;
    }

    private final void initView() {
        View view = LayoutInflater.from(getContext()).inflate(C4615R.C4622layout.widget_work_order_view, (ViewGroup) null, false);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        Intrinsics.checkNotNullExpressionValue(view, "view");
        view.setLayoutParams(layoutParams);
        addView(view);
        initRecyclerView();
        ((LinearLayout) _$_findCachedViewById(C4615R.C4620id.ll_expand)).setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.im.mvp.ui.view.WorkOrderHeadView$initView$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                if (WorkOrderHeadView.this.isExpand()) {
                    WorkOrderHeadView.this.setExpand(false);
                    WorkOrderHeadView.this.expandText();
                    return;
                }
                WorkOrderHeadView.this.setExpand(true);
                WorkOrderHeadView.this.shrinkText();
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:79:0x0298  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x029b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void setData(@Nullable IMOrderInfo iMOrderInfo) {
        String str;
        String str2;
        List<String> imgs;
        WorkOrderHeaderAdapter workOrderHeaderAdapter;
        String str3;
        List<String> imgs2;
        this.iMOrderInfo = iMOrderInfo;
        TextView tv_status = (TextView) _$_findCachedViewById(C4615R.C4620id.tv_status);
        Intrinsics.checkNotNullExpressionValue(tv_status, "tv_status");
        StringBuilder sb = new StringBuilder();
        sb.append("问题类型：");
        String str4 = null;
        sb.append(iMOrderInfo != null ? iMOrderInfo.getQaName() : null);
        tv_status.setText(sb.toString());
        TextView tv_type = (TextView) _$_findCachedViewById(C4615R.C4620id.tv_type);
        Intrinsics.checkNotNullExpressionValue(tv_type, "tv_type");
        StringBuilder sb2 = new StringBuilder();
        sb2.append("问题分类：");
        sb2.append(iMOrderInfo != null ? iMOrderInfo.getQaCfName() : null);
        tv_type.setText(sb2.toString());
        if (!TextUtils.isEmpty(iMOrderInfo != null ? iMOrderInfo.getContent() : null)) {
            LinearLayout ll_game = (LinearLayout) _$_findCachedViewById(C4615R.C4620id.ll_game);
            Intrinsics.checkNotNullExpressionValue(ll_game, "ll_game");
            ll_game.setVisibility(0);
            TextView tv_order = (TextView) _$_findCachedViewById(C4615R.C4620id.tv_order);
            Intrinsics.checkNotNullExpressionValue(tv_order, "tv_order");
            tv_order.setVisibility(8);
            WorkOrderGameInfoq workOrderGameInfoq = (WorkOrderGameInfoq) new Gson().fromJson(iMOrderInfo != null ? iMOrderInfo.getContent() : null, (Class<Object>) WorkOrderGameInfoq.class);
            TextView tv_game_name = (TextView) _$_findCachedViewById(C4615R.C4620id.tv_game_name);
            Intrinsics.checkNotNullExpressionValue(tv_game_name, "tv_game_name");
            tv_game_name.setText("游戏平台：" + workOrderGameInfoq.getPlatformName());
            TextView tv_game_money = (TextView) _$_findCachedViewById(C4615R.C4620id.tv_game_money);
            Intrinsics.checkNotNullExpressionValue(tv_game_money, "tv_game_money");
            tv_game_money.setText("金额：" + (workOrderGameInfoq.getTradeAmount() / 100));
            TextView tv_game_time = (TextView) _$_findCachedViewById(C4615R.C4620id.tv_game_time);
            Intrinsics.checkNotNullExpressionValue(tv_game_time, "tv_game_time");
            tv_game_time.setText("时间：" + workOrderGameInfoq.getCreateTime());
        } else {
            LinearLayout ll_game2 = (LinearLayout) _$_findCachedViewById(C4615R.C4620id.ll_game);
            Intrinsics.checkNotNullExpressionValue(ll_game2, "ll_game");
            ll_game2.setVisibility(8);
            if (TextUtils.isEmpty(iMOrderInfo != null ? iMOrderInfo.getObjId() : null) || (iMOrderInfo != null && iMOrderInfo.getQaId() == 7)) {
                TextView tv_order2 = (TextView) _$_findCachedViewById(C4615R.C4620id.tv_order);
                Intrinsics.checkNotNullExpressionValue(tv_order2, "tv_order");
                tv_order2.setVisibility(8);
            } else {
                TextView tv_order3 = (TextView) _$_findCachedViewById(C4615R.C4620id.tv_order);
                Intrinsics.checkNotNullExpressionValue(tv_order3, "tv_order");
                tv_order3.setVisibility(0);
                TextView tv_order4 = (TextView) _$_findCachedViewById(C4615R.C4620id.tv_order);
                Intrinsics.checkNotNullExpressionValue(tv_order4, "tv_order");
                StringBuilder sb3 = new StringBuilder();
                sb3.append("订单号：");
                sb3.append(iMOrderInfo != null ? iMOrderInfo.getObjId() : null);
                tv_order4.setText(sb3.toString());
            }
        }
        boolean z = true;
        if (iMOrderInfo != null && iMOrderInfo.isExpiredOrder()) {
            iMOrderInfo.setImgs(new ArrayList());
            iMOrderInfo.setVodPath("");
        }
        if (StringUtils.emptyString(iMOrderInfo != null ? iMOrderInfo.getQuestionDesc() : null).length() <= 50 && (iMOrderInfo == null || (imgs2 = iMOrderInfo.getImgs()) == null || !(!imgs2.isEmpty()))) {
            if (iMOrderInfo == null || (str3 = iMOrderInfo.getVodPath()) == null) {
                str3 = "";
            }
            if (!(str3.length() > 0)) {
                RecyclerView rv_list = (RecyclerView) _$_findCachedViewById(C4615R.C4620id.rv_list);
                Intrinsics.checkNotNullExpressionValue(rv_list, "rv_list");
                rv_list.setVisibility(8);
                CardView cv_video = (CardView) _$_findCachedViewById(C4615R.C4620id.cv_video);
                Intrinsics.checkNotNullExpressionValue(cv_video, "cv_video");
                cv_video.setVisibility(8);
                LinearLayout ll_expand = (LinearLayout) _$_findCachedViewById(C4615R.C4620id.ll_expand);
                Intrinsics.checkNotNullExpressionValue(ll_expand, "ll_expand");
                ll_expand.setVisibility(8);
                int dpToPixel = (int) DeviceUtils.dpToPixel(getContext(), 12.0f);
                ((RoundLinearLayout) _$_findCachedViewById(C4615R.C4620id.ll_layout)).setPadding(dpToPixel, 0, dpToPixel, (int) DeviceUtils.dpToPixel(getContext(), 16.0f));
                TextView tv_desc = (TextView) _$_findCachedViewById(C4615R.C4620id.tv_desc);
                Intrinsics.checkNotNullExpressionValue(tv_desc, "tv_desc");
                StringBuilder sb4 = new StringBuilder();
                sb4.append("反馈内容：");
                if (iMOrderInfo != null) {
                    str4 = iMOrderInfo.getQuestionDesc();
                }
                sb4.append(str4);
                tv_desc.setText(sb4.toString());
                if (!(iMOrderInfo == null || (imgs = iMOrderInfo.getImgs()) == null || !(!imgs.isEmpty()) || (workOrderHeaderAdapter = this.workOrderHeaderAdapter) == null)) {
                    workOrderHeaderAdapter.setNewData(iMOrderInfo.getImgs());
                }
                if (iMOrderInfo != null || (str = iMOrderInfo.getCoverPath()) == null) {
                    str = "";
                }
                if (str.length() <= 0) {
                    z = false;
                }
                if (z) {
                    HImageConfig hImageConfig = new HImageConfig(getContext());
                    ImageView imageView = (ImageView) _$_findCachedViewById(C4615R.C4620id.iv_video);
                    if (iMOrderInfo == null || (str2 = iMOrderInfo.getCoverPath()) == null) {
                        str2 = "";
                    }
                    hImageConfig.loadImg(imageView, str2);
                }
                ((CardView) _$_findCachedViewById(C4615R.C4620id.cv_video)).setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.im.mvp.ui.view.WorkOrderHeadView$setData$1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        HOnClickListener mVideoOnClickListener = WorkOrderHeadView.this.getMVideoOnClickListener();
                        if (mVideoOnClickListener != null) {
                            mVideoOnClickListener.onClick((ImageView) WorkOrderHeadView.this._$_findCachedViewById(C4615R.C4620id.iv_video));
                        }
                    }
                });
            }
        }
        RecyclerView rv_list2 = (RecyclerView) _$_findCachedViewById(C4615R.C4620id.rv_list);
        Intrinsics.checkNotNullExpressionValue(rv_list2, "rv_list");
        rv_list2.setVisibility(8);
        CardView cv_video2 = (CardView) _$_findCachedViewById(C4615R.C4620id.cv_video);
        Intrinsics.checkNotNullExpressionValue(cv_video2, "cv_video");
        cv_video2.setVisibility(8);
        LinearLayout ll_expand2 = (LinearLayout) _$_findCachedViewById(C4615R.C4620id.ll_expand);
        Intrinsics.checkNotNullExpressionValue(ll_expand2, "ll_expand");
        ll_expand2.setVisibility(0);
        this.isExpand = false;
        expandText();
        if (iMOrderInfo == null) {
            workOrderHeaderAdapter.setNewData(iMOrderInfo.getImgs());
        }
        if (iMOrderInfo != null) {
        }
        str = "";
        if (str.length() <= 0) {
        }
        if (z) {
        }
        ((CardView) _$_findCachedViewById(C4615R.C4620id.cv_video)).setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.im.mvp.ui.view.WorkOrderHeadView$setData$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HOnClickListener mVideoOnClickListener = WorkOrderHeadView.this.getMVideoOnClickListener();
                if (mVideoOnClickListener != null) {
                    mVideoOnClickListener.onClick((ImageView) WorkOrderHeadView.this._$_findCachedViewById(C4615R.C4620id.iv_video));
                }
            }
        });
    }

    public final void setVideoOnClickListener(@NotNull HOnClickListener mVideoOnClickListener) {
        Intrinsics.checkNotNullParameter(mVideoOnClickListener, "mVideoOnClickListener");
        this.mVideoOnClickListener = mVideoOnClickListener;
    }

    private final void initRecyclerView() {
        GridLayoutManager gridLayoutManager = new GridLayoutManager(getContext(), 3);
        RecyclerView rv_list = (RecyclerView) _$_findCachedViewById(C4615R.C4620id.rv_list);
        Intrinsics.checkNotNullExpressionValue(rv_list, "rv_list");
        rv_list.setLayoutManager(gridLayoutManager);
        this.workOrderHeaderAdapter = new WorkOrderHeaderAdapter();
        RecyclerView rv_list2 = (RecyclerView) _$_findCachedViewById(C4615R.C4620id.rv_list);
        Intrinsics.checkNotNullExpressionValue(rv_list2, "rv_list");
        rv_list2.setAdapter(this.workOrderHeaderAdapter);
        WorkOrderHeaderAdapter workOrderHeaderAdapter = this.workOrderHeaderAdapter;
        if (workOrderHeaderAdapter != null) {
            workOrderHeaderAdapter.bindToRecyclerView((RecyclerView) _$_findCachedViewById(C4615R.C4620id.rv_list));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void expandText() {
        TextView tv_expand = (TextView) _$_findCachedViewById(C4615R.C4620id.tv_expand);
        Intrinsics.checkNotNullExpressionValue(tv_expand, "tv_expand");
        tv_expand.setText("展开完整工单");
        ((ImageView) _$_findCachedViewById(C4615R.C4620id.iv_expand)).setImageResource(C4615R.mipmap.common_triangle_12_system);
        TextView tv_desc = (TextView) _$_findCachedViewById(C4615R.C4620id.tv_desc);
        Intrinsics.checkNotNullExpressionValue(tv_desc, "tv_desc");
        StringBuilder sb = new StringBuilder();
        sb.append("反馈内容：");
        IMOrderInfo iMOrderInfo = this.iMOrderInfo;
        sb.append(iMOrderInfo != null ? iMOrderInfo.getQuestionDescData() : null);
        tv_desc.setText(sb.toString());
        RecyclerView rv_list = (RecyclerView) _$_findCachedViewById(C4615R.C4620id.rv_list);
        Intrinsics.checkNotNullExpressionValue(rv_list, "rv_list");
        rv_list.setVisibility(8);
        CardView cv_video = (CardView) _$_findCachedViewById(C4615R.C4620id.cv_video);
        Intrinsics.checkNotNullExpressionValue(cv_video, "cv_video");
        cv_video.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void shrinkText() {
        String str;
        List<String> imgs;
        TextView tv_expand = (TextView) _$_findCachedViewById(C4615R.C4620id.tv_expand);
        Intrinsics.checkNotNullExpressionValue(tv_expand, "tv_expand");
        tv_expand.setText("收起");
        ((ImageView) _$_findCachedViewById(C4615R.C4620id.iv_expand)).setImageResource(C4615R.mipmap.common_triangle_12_system_up);
        TextView tv_desc = (TextView) _$_findCachedViewById(C4615R.C4620id.tv_desc);
        Intrinsics.checkNotNullExpressionValue(tv_desc, "tv_desc");
        StringBuilder sb = new StringBuilder();
        sb.append("反馈内容：");
        IMOrderInfo iMOrderInfo = this.iMOrderInfo;
        sb.append(iMOrderInfo != null ? iMOrderInfo.getQuestionDesc() : null);
        tv_desc.setText(sb.toString());
        IMOrderInfo iMOrderInfo2 = this.iMOrderInfo;
        boolean z = true;
        if (!(iMOrderInfo2 == null || (imgs = iMOrderInfo2.getImgs()) == null || !(!imgs.isEmpty()))) {
            RecyclerView rv_list = (RecyclerView) _$_findCachedViewById(C4615R.C4620id.rv_list);
            Intrinsics.checkNotNullExpressionValue(rv_list, "rv_list");
            rv_list.setVisibility(0);
        }
        IMOrderInfo iMOrderInfo3 = this.iMOrderInfo;
        if (iMOrderInfo3 == null || (str = iMOrderInfo3.getCoverPath()) == null) {
            str = "";
        }
        if (str.length() <= 0) {
            z = false;
        }
        if (z) {
            CardView cv_video = (CardView) _$_findCachedViewById(C4615R.C4620id.cv_video);
            Intrinsics.checkNotNullExpressionValue(cv_video, "cv_video");
            cv_video.setVisibility(0);
        }
    }
}
