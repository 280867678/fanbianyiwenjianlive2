package com.seven.movie.im.mvp.ui.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.LayoutManager;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.common.use.delayclick.HOnClickListener;
import com.seven.movie.commonservice.dialog.service.PopupWindowService;
import com.seven.movie.im.R;
import com.seven.movie.im.mvp.model.entity.rep.IMOrderInfo;
import com.seven.movie.im.mvp.ui.adapter.WorkOrderHeaderAdapter;
import java.util.Collection;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\b\u0010$\u001a\u00020%H\u0002J\b\u0010&\u001a\u00020%H\u0002J\b\u0010'\u001a\u00020%H\u0002J\u0010\u0010(\u001a\u00020%2\b\u0010\u0007\u001a\u0004\u0018\u00010\bJ\u000e\u0010)\u001a\u00020%2\u0006\u0010\u0018\u001a\u00020\u0019J\b\u0010*\u001a\u00020%H\u0002R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\r\u001a\u00020\u000eX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001b\u0010\u0012\u001a\u00020\u00138FX\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u001fX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#¨\u0006+"}, d2 = {"Lcom/seven/movie/im/mvp/ui/view/WorkOrderHeadView;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attributeSet", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "iMOrderInfo", "Lcom/seven/movie/im/mvp/model/entity/rep/IMOrderInfo;", "getIMOrderInfo", "()Lcom/seven/movie/im/mvp/model/entity/rep/IMOrderInfo;", "setIMOrderInfo", "(Lcom/seven/movie/im/mvp/model/entity/rep/IMOrderInfo;)V", "isExpand", "", "()Z", "setExpand", "(Z)V", "mPopupWindowService", "Lcom/seven/movie/commonservice/dialog/service/PopupWindowService;", "getMPopupWindowService", "()Lcom/seven/movie/commonservice/dialog/service/PopupWindowService;", "mPopupWindowService$delegate", "Lkotlin/Lazy;", "mVideoOnClickListener", "Lcom/common/use/delayclick/HOnClickListener;", "getMVideoOnClickListener", "()Lcom/common/use/delayclick/HOnClickListener;", "setMVideoOnClickListener", "(Lcom/common/use/delayclick/HOnClickListener;)V", "workOrderHeaderAdapter", "Lcom/seven/movie/im/mvp/ui/adapter/WorkOrderHeaderAdapter;", "getWorkOrderHeaderAdapter", "()Lcom/seven/movie/im/mvp/ui/adapter/WorkOrderHeaderAdapter;", "setWorkOrderHeaderAdapter", "(Lcom/seven/movie/im/mvp/ui/adapter/WorkOrderHeaderAdapter;)V", "expandText", "", "initRecyclerView", "initView", "setData", "setVideoOnClickListener", "shrinkText", "module_im_hlwRelease"}, k = 1, mv = {1, 4, 0})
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
        view = findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), view);
        return view;
    }

    @NotNull
    public final PopupWindowService getMPopupWindowService() {
        return (PopupWindowService) this.mPopupWindowService$delegate.getValue();
    }

    public WorkOrderHeadView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        Intrinsics.checkNotNullParameter(context, "context");
        super(context, attributeSet);
        initView();
        this.mPopupWindowService$delegate = LazyKt.lazy(WorkOrderHeadView$mPopupWindowService$2.INSTANCE);
    }

    public /* synthetic */ WorkOrderHeadView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 2) != 0) {
            attributeSet = null;
        }
        this(context, attributeSet);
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
        View inflate = LayoutInflater.from(getContext()).inflate(R.layout.widget_work_order_view, null, false);
        LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        Intrinsics.checkNotNullExpressionValue(inflate, "view");
        inflate.setLayoutParams(layoutParams);
        addView(inflate);
        initRecyclerView();
        ((LinearLayout) _$_findCachedViewById(R.id.ll_expand)).setOnClickListener(new WorkOrderHeadView$initView$1(this));
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void setData(@org.jetbrains.annotations.Nullable com.seven.movie.im.mvp.model.entity.rep.IMOrderInfo r11) {
        /*
        r10 = this;
        r10.iMOrderInfo = r11;
        r0 = com.seven.movie.im.R.id.tv_status;
        r0 = r10._$_findCachedViewById(r0);
        r0 = (android.widget.TextView) r0;
        r1 = "tv_status";
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1);
        r1 = new java.lang.StringBuilder;
        r1.<init>();
        r2 = "问题类型：";
        r1.append(r2);
        r2 = 0;
        if (r11 == 0) goto L_0x0021;
    L_0x001c:
        r3 = r11.getQaName();
        goto L_0x0022;
    L_0x0021:
        r3 = r2;
    L_0x0022:
        r1.append(r3);
        r1 = r1.toString();
        r0.setText(r1);
        r0 = com.seven.movie.im.R.id.tv_type;
        r0 = r10._$_findCachedViewById(r0);
        r0 = (android.widget.TextView) r0;
        r1 = "tv_type";
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1);
        r1 = new java.lang.StringBuilder;
        r1.<init>();
        r3 = "问题分类：";
        r1.append(r3);
        if (r11 == 0) goto L_0x004a;
    L_0x0045:
        r3 = r11.getQaCfName();
        goto L_0x004b;
    L_0x004a:
        r3 = r2;
    L_0x004b:
        r1.append(r3);
        r1 = r1.toString();
        r0.setText(r1);
        if (r11 == 0) goto L_0x005c;
    L_0x0057:
        r0 = r11.getContent();
        goto L_0x005d;
    L_0x005c:
        r0 = r2;
    L_0x005d:
        r0 = android.text.TextUtils.isEmpty(r0);
        r1 = "ll_game";
        r3 = "tv_order";
        r4 = 0;
        r5 = 8;
        if (r0 != 0) goto L_0x010d;
    L_0x006a:
        r0 = com.seven.movie.im.R.id.ll_game;
        r0 = r10._$_findCachedViewById(r0);
        r0 = (android.widget.LinearLayout) r0;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1);
        r0.setVisibility(r4);
        r0 = com.seven.movie.im.R.id.tv_order;
        r0 = r10._$_findCachedViewById(r0);
        r0 = (android.widget.TextView) r0;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r3);
        r0.setVisibility(r5);
        r0 = new com.google.gson.Gson;
        r0.<init>();
        if (r11 == 0) goto L_0x0092;
    L_0x008d:
        r1 = r11.getContent();
        goto L_0x0093;
    L_0x0092:
        r1 = r2;
    L_0x0093:
        r3 = com.seven.movie.im.mvp.model.entity.req.WorkOrderGameInfoq.class;
        r0 = r0.fromJson(r1, r3);
        r0 = (com.seven.movie.im.mvp.model.entity.req.WorkOrderGameInfoq) r0;
        r1 = com.seven.movie.im.R.id.tv_game_name;
        r1 = r10._$_findCachedViewById(r1);
        r1 = (android.widget.TextView) r1;
        r3 = "tv_game_name";
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r3);
        r3 = new java.lang.StringBuilder;
        r3.<init>();
        r6 = "游戏平台：";
        r3.append(r6);
        r6 = r0.getPlatformName();
        r3.append(r6);
        r3 = r3.toString();
        r1.setText(r3);
        r1 = com.seven.movie.im.R.id.tv_game_money;
        r1 = r10._$_findCachedViewById(r1);
        r1 = (android.widget.TextView) r1;
        r3 = "tv_game_money";
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r3);
        r3 = new java.lang.StringBuilder;
        r3.<init>();
        r6 = "金额：";
        r3.append(r6);
        r6 = r0.getTradeAmount();
        r6 = r6 / 100;
        r3.append(r6);
        r3 = r3.toString();
        r1.setText(r3);
        r1 = com.seven.movie.im.R.id.tv_game_time;
        r1 = r10._$_findCachedViewById(r1);
        r1 = (android.widget.TextView) r1;
        r3 = "tv_game_time";
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r3);
        r3 = new java.lang.StringBuilder;
        r3.<init>();
        r6 = "时间：";
        r3.append(r6);
        r0 = r0.getCreateTime();
        r3.append(r0);
        r0 = r3.toString();
        r1.setText(r0);
        goto L_0x0176;
    L_0x010d:
        r0 = com.seven.movie.im.R.id.ll_game;
        r0 = r10._$_findCachedViewById(r0);
        r0 = (android.widget.LinearLayout) r0;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1);
        r0.setVisibility(r5);
        if (r11 == 0) goto L_0x0122;
    L_0x011d:
        r0 = r11.getObjId();
        goto L_0x0123;
    L_0x0122:
        r0 = r2;
    L_0x0123:
        r0 = android.text.TextUtils.isEmpty(r0);
        if (r0 != 0) goto L_0x0168;
    L_0x0129:
        if (r11 == 0) goto L_0x0132;
    L_0x012b:
        r0 = r11.getQaId();
        r1 = 7;
        if (r0 == r1) goto L_0x0168;
    L_0x0132:
        r0 = com.seven.movie.im.R.id.tv_order;
        r0 = r10._$_findCachedViewById(r0);
        r0 = (android.widget.TextView) r0;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r3);
        r0.setVisibility(r4);
        r0 = com.seven.movie.im.R.id.tv_order;
        r0 = r10._$_findCachedViewById(r0);
        r0 = (android.widget.TextView) r0;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r3);
        r1 = new java.lang.StringBuilder;
        r1.<init>();
        r3 = "订单号：";
        r1.append(r3);
        if (r11 == 0) goto L_0x015c;
    L_0x0157:
        r3 = r11.getObjId();
        goto L_0x015d;
    L_0x015c:
        r3 = r2;
    L_0x015d:
        r1.append(r3);
        r1 = r1.toString();
        r0.setText(r1);
        goto L_0x0176;
    L_0x0168:
        r0 = com.seven.movie.im.R.id.tv_order;
        r0 = r10._$_findCachedViewById(r0);
        r0 = (android.widget.TextView) r0;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r3);
        r0.setVisibility(r5);
    L_0x0176:
        r0 = "";
        r1 = 1;
        if (r11 == 0) goto L_0x018c;
    L_0x017b:
        r3 = r11.isExpiredOrder();
        if (r3 != r1) goto L_0x018c;
    L_0x0181:
        r3 = new java.util.ArrayList;
        r3.<init>();
        r11.setImgs(r3);
        r11.setVodPath(r0);
    L_0x018c:
        if (r11 == 0) goto L_0x0193;
    L_0x018e:
        r3 = r11.getQuestionDesc();
        goto L_0x0194;
    L_0x0193:
        r3 = r2;
    L_0x0194:
        r3 = com.common.use.util.StringUtils.emptyString(r3);
        r3 = r3.length();
        r6 = 50;
        r7 = "ll_expand";
        r8 = "cv_video";
        r9 = "rv_list";
        if (r3 > r6) goto L_0x023e;
    L_0x01a6:
        if (r11 == 0) goto L_0x01b5;
    L_0x01a8:
        r3 = r11.getImgs();
        if (r3 == 0) goto L_0x01b5;
    L_0x01ae:
        r3 = r3.isEmpty();
        r3 = r3 ^ r1;
        if (r3 == r1) goto L_0x023e;
    L_0x01b5:
        if (r11 == 0) goto L_0x01be;
    L_0x01b7:
        r3 = r11.getVodPath();
        if (r3 == 0) goto L_0x01be;
    L_0x01bd:
        goto L_0x01bf;
    L_0x01be:
        r3 = r0;
    L_0x01bf:
        r3 = r3.length();
        if (r3 <= 0) goto L_0x01c7;
    L_0x01c5:
        r3 = 1;
        goto L_0x01c8;
    L_0x01c7:
        r3 = 0;
    L_0x01c8:
        if (r3 == 0) goto L_0x01cb;
    L_0x01ca:
        goto L_0x023e;
    L_0x01cb:
        r3 = com.seven.movie.im.R.id.rv_list;
        r3 = r10._$_findCachedViewById(r3);
        r3 = (androidx.recyclerview.widget.RecyclerView) r3;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r9);
        r3.setVisibility(r5);
        r3 = com.seven.movie.im.R.id.cv_video;
        r3 = r10._$_findCachedViewById(r3);
        r3 = (androidx.cardview.widget.CardView) r3;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r8);
        r3.setVisibility(r5);
        r3 = com.seven.movie.im.R.id.ll_expand;
        r3 = r10._$_findCachedViewById(r3);
        r3 = (android.widget.LinearLayout) r3;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r7);
        r3.setVisibility(r5);
        r3 = r10.getContext();
        r5 = 1094713344; // 0x41400000 float:12.0 double:5.408602553E-315;
        r3 = com.jess.arms.utils.DeviceUtils.dpToPixel(r3, r5);
        r3 = (int) r3;
        r5 = r10.getContext();
        r6 = 1098907648; // 0x41800000 float:16.0 double:5.42932517E-315;
        r5 = com.jess.arms.utils.DeviceUtils.dpToPixel(r5, r6);
        r5 = (int) r5;
        r6 = com.seven.movie.im.R.id.ll_layout;
        r6 = r10._$_findCachedViewById(r6);
        r6 = (com.flyco.roundview.RoundLinearLayout) r6;
        r6.setPadding(r3, r4, r3, r5);
        r3 = com.seven.movie.im.R.id.tv_desc;
        r3 = r10._$_findCachedViewById(r3);
        r3 = (android.widget.TextView) r3;
        r5 = "tv_desc";
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r5);
        r5 = new java.lang.StringBuilder;
        r5.<init>();
        r6 = "反馈内容：";
        r5.append(r6);
        if (r11 == 0) goto L_0x0233;
    L_0x022f:
        r2 = r11.getQuestionDesc();
    L_0x0233:
        r5.append(r2);
        r2 = r5.toString();
        r3.setText(r2);
        goto L_0x026d;
    L_0x023e:
        r2 = com.seven.movie.im.R.id.rv_list;
        r2 = r10._$_findCachedViewById(r2);
        r2 = (androidx.recyclerview.widget.RecyclerView) r2;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r9);
        r2.setVisibility(r5);
        r2 = com.seven.movie.im.R.id.cv_video;
        r2 = r10._$_findCachedViewById(r2);
        r2 = (androidx.cardview.widget.CardView) r2;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r8);
        r2.setVisibility(r5);
        r2 = com.seven.movie.im.R.id.ll_expand;
        r2 = r10._$_findCachedViewById(r2);
        r2 = (android.widget.LinearLayout) r2;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r7);
        r2.setVisibility(r4);
        r10.isExpand = r4;
        r10.expandText();
    L_0x026d:
        if (r11 == 0) goto L_0x0287;
    L_0x026f:
        r2 = r11.getImgs();
        if (r2 == 0) goto L_0x0287;
    L_0x0275:
        r2 = r2.isEmpty();
        r2 = r2 ^ r1;
        if (r2 != r1) goto L_0x0287;
    L_0x027c:
        r2 = r10.workOrderHeaderAdapter;
        if (r2 == 0) goto L_0x0287;
    L_0x0280:
        r3 = r11.getImgs();
        r2.setNewData(r3);
    L_0x0287:
        if (r11 == 0) goto L_0x0290;
    L_0x0289:
        r2 = r11.getCoverPath();
        if (r2 == 0) goto L_0x0290;
    L_0x028f:
        goto L_0x0291;
    L_0x0290:
        r2 = r0;
    L_0x0291:
        r2 = r2.length();
        if (r2 <= 0) goto L_0x0298;
    L_0x0297:
        goto L_0x0299;
    L_0x0298:
        r1 = 0;
    L_0x0299:
        if (r1 == 0) goto L_0x02b9;
    L_0x029b:
        r1 = new com.seven.movie.commonres.image.HImageConfig;
        r2 = r10.getContext();
        r1.<init>(r2);
        r2 = com.seven.movie.im.R.id.iv_video;
        r2 = r10._$_findCachedViewById(r2);
        r2 = (android.widget.ImageView) r2;
        if (r11 == 0) goto L_0x02b5;
    L_0x02ae:
        r11 = r11.getCoverPath();
        if (r11 == 0) goto L_0x02b5;
    L_0x02b4:
        goto L_0x02b6;
    L_0x02b5:
        r11 = r0;
    L_0x02b6:
        r1.loadImg(r2, r11);
    L_0x02b9:
        r11 = com.seven.movie.im.R.id.cv_video;
        r11 = r10._$_findCachedViewById(r11);
        r11 = (androidx.cardview.widget.CardView) r11;
        r0 = new com.seven.movie.im.mvp.ui.view.WorkOrderHeadView$setData$1;
        r0.<init>(r10);
        r11.setOnClickListener(r0);
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.im.mvp.ui.view.WorkOrderHeadView.setData(com.seven.movie.im.mvp.model.entity.rep.IMOrderInfo):void");
    }

    public final void setVideoOnClickListener(@NotNull HOnClickListener hOnClickListener) {
        Intrinsics.checkNotNullParameter(hOnClickListener, "mVideoOnClickListener");
        this.mVideoOnClickListener = hOnClickListener;
    }

    private final void initRecyclerView() {
        LayoutManager gridLayoutManager = new GridLayoutManager(getContext(), 3);
        RecyclerView recyclerView = (RecyclerView) _$_findCachedViewById(R.id.rv_list);
        String str = "rv_list";
        Intrinsics.checkNotNullExpressionValue(recyclerView, str);
        recyclerView.setLayoutManager(gridLayoutManager);
        this.workOrderHeaderAdapter = new WorkOrderHeaderAdapter();
        RecyclerView recyclerView2 = (RecyclerView) _$_findCachedViewById(R.id.rv_list);
        Intrinsics.checkNotNullExpressionValue(recyclerView2, str);
        recyclerView2.setAdapter(this.workOrderHeaderAdapter);
        BaseQuickAdapter baseQuickAdapter = this.workOrderHeaderAdapter;
        if (baseQuickAdapter != null) {
            baseQuickAdapter.bindToRecyclerView((RecyclerView) _$_findCachedViewById(R.id.rv_list));
        }
    }

    private final void expandText() {
        TextView textView = (TextView) _$_findCachedViewById(R.id.tv_expand);
        Intrinsics.checkNotNullExpressionValue(textView, "tv_expand");
        textView.setText("展开完整工单");
        ((ImageView) _$_findCachedViewById(R.id.iv_expand)).setImageResource(R.mipmap.common_triangle_12_system);
        textView = (TextView) _$_findCachedViewById(R.id.tv_desc);
        Intrinsics.checkNotNullExpressionValue(textView, "tv_desc");
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("反馈内容：");
        IMOrderInfo iMOrderInfo = this.iMOrderInfo;
        stringBuilder.append(iMOrderInfo != null ? iMOrderInfo.getQuestionDescData() : null);
        textView.setText(stringBuilder.toString());
        RecyclerView recyclerView = (RecyclerView) _$_findCachedViewById(R.id.rv_list);
        Intrinsics.checkNotNullExpressionValue(recyclerView, "rv_list");
        recyclerView.setVisibility(8);
        CardView cardView = (CardView) _$_findCachedViewById(R.id.cv_video);
        Intrinsics.checkNotNullExpressionValue(cardView, "cv_video");
        cardView.setVisibility(8);
    }

    private final void shrinkText() {
        CharSequence coverPath;
        TextView textView = (TextView) _$_findCachedViewById(R.id.tv_expand);
        Intrinsics.checkNotNullExpressionValue(textView, "tv_expand");
        textView.setText("收起");
        ((ImageView) _$_findCachedViewById(R.id.iv_expand)).setImageResource(R.mipmap.common_triangle_12_system_up);
        textView = (TextView) _$_findCachedViewById(R.id.tv_desc);
        Intrinsics.checkNotNullExpressionValue(textView, "tv_desc");
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("反馈内容：");
        IMOrderInfo iMOrderInfo = this.iMOrderInfo;
        stringBuilder.append(iMOrderInfo != null ? iMOrderInfo.getQuestionDesc() : null);
        textView.setText(stringBuilder.toString());
        IMOrderInfo iMOrderInfo2 = this.iMOrderInfo;
        int i = 1;
        if (iMOrderInfo2 != null) {
            Collection imgs = iMOrderInfo2.getImgs();
            if (imgs != null && (imgs.isEmpty() ^ 1) == 1) {
                RecyclerView recyclerView = (RecyclerView) _$_findCachedViewById(R.id.rv_list);
                Intrinsics.checkNotNullExpressionValue(recyclerView, "rv_list");
                recyclerView.setVisibility(0);
            }
        }
        iMOrderInfo2 = this.iMOrderInfo;
        if (iMOrderInfo2 != null) {
            coverPath = iMOrderInfo2.getCoverPath();
            if (coverPath != null) {
                if (coverPath.length() > 0) {
                    i = 0;
                }
                if (i != 0) {
                    CardView cardView = (CardView) _$_findCachedViewById(R.id.cv_video);
                    Intrinsics.checkNotNullExpressionValue(cardView, "cv_video");
                    cardView.setVisibility(0);
                }
            }
        }
        coverPath = "";
        if (coverPath.length() > 0) {
            i = 0;
        }
        if (i != 0) {
            CardView cardView2 = (CardView) _$_findCachedViewById(R.id.cv_video);
            Intrinsics.checkNotNullExpressionValue(cardView2, "cv_video");
            cardView2.setVisibility(0);
        }
    }
}
