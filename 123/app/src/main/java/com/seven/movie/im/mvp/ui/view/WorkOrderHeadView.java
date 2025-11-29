package com.seven.movie.im.mvp.ui.view;

import android.content.Context;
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
import com.seven.movie.commonservice.dialog.service.PopupWindowService;
import com.seven.movie.im.R;
import com.seven.movie.im.mvp.model.entity.rep.IMOrderInfo;
import com.seven.movie.im.mvp.ui.adapter.WorkOrderHeaderAdapter;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\b\u0010$\u001a\u00020%H\u0002J\b\u0010&\u001a\u00020%H\u0002J\b\u0010'\u001a\u00020%H\u0002J\u0010\u0010(\u001a\u00020%2\b\u0010\u0007\u001a\u0004\u0018\u00010\bJ\u000e\u0010)\u001a\u00020%2\u0006\u0010\u0018\u001a\u00020\u0019J\b\u0010*\u001a\u00020%H\u0002R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\r\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001b\u0010\u0012\u001a\u00020\u00138FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u001fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#¨\u0006+"}, d2 = {"Lcom/seven/movie/im/mvp/ui/view/WorkOrderHeadView;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attributeSet", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "iMOrderInfo", "Lcom/seven/movie/im/mvp/model/entity/rep/IMOrderInfo;", "getIMOrderInfo", "()Lcom/seven/movie/im/mvp/model/entity/rep/IMOrderInfo;", "setIMOrderInfo", "(Lcom/seven/movie/im/mvp/model/entity/rep/IMOrderInfo;)V", "isExpand", "", "()Z", "setExpand", "(Z)V", "mPopupWindowService", "Lcom/seven/movie/commonservice/dialog/service/PopupWindowService;", "getMPopupWindowService", "()Lcom/seven/movie/commonservice/dialog/service/PopupWindowService;", "mPopupWindowService$delegate", "Lkotlin/Lazy;", "mVideoOnClickListener", "Lcom/common/use/delayclick/HOnClickListener;", "getMVideoOnClickListener", "()Lcom/common/use/delayclick/HOnClickListener;", "setMVideoOnClickListener", "(Lcom/common/use/delayclick/HOnClickListener;)V", "workOrderHeaderAdapter", "Lcom/seven/movie/im/mvp/ui/adapter/WorkOrderHeaderAdapter;", "getWorkOrderHeaderAdapter", "()Lcom/seven/movie/im/mvp/ui/adapter/WorkOrderHeaderAdapter;", "setWorkOrderHeaderAdapter", "(Lcom/seven/movie/im/mvp/ui/adapter/WorkOrderHeaderAdapter;)V", "expandText", "", "initRecyclerView", "initView", "setData", "setVideoOnClickListener", "shrinkText", "module_im_hlwRelease"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes12.dex */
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
        View view = LayoutInflater.from(getContext()).inflate(R.layout.widget_work_order_view, (ViewGroup) null, false);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        Intrinsics.checkNotNullExpressionValue(view, "view");
        view.setLayoutParams(layoutParams);
        addView(view);
        initRecyclerView();
        ((LinearLayout) _$_findCachedViewById(R.id.ll_expand)).setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.im.mvp.ui.view.WorkOrderHeadView$initView$1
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
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void setData(@org.jetbrains.annotations.Nullable com.seven.movie.im.mvp.model.entity.rep.IMOrderInfo r11) {
        /*
            Method dump skipped, instructions count: 714
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.im.mvp.ui.view.WorkOrderHeadView.setData(com.seven.movie.im.mvp.model.entity.rep.IMOrderInfo):void");
    }

    public final void setVideoOnClickListener(@NotNull HOnClickListener mVideoOnClickListener) {
        Intrinsics.checkNotNullParameter(mVideoOnClickListener, "mVideoOnClickListener");
        this.mVideoOnClickListener = mVideoOnClickListener;
    }

    private final void initRecyclerView() {
        GridLayoutManager gridLayoutManager = new GridLayoutManager(getContext(), 3);
        RecyclerView rv_list = (RecyclerView) _$_findCachedViewById(R.id.rv_list);
        Intrinsics.checkNotNullExpressionValue(rv_list, "rv_list");
        rv_list.setLayoutManager(gridLayoutManager);
        this.workOrderHeaderAdapter = new WorkOrderHeaderAdapter();
        RecyclerView rv_list2 = (RecyclerView) _$_findCachedViewById(R.id.rv_list);
        Intrinsics.checkNotNullExpressionValue(rv_list2, "rv_list");
        rv_list2.setAdapter(this.workOrderHeaderAdapter);
        WorkOrderHeaderAdapter workOrderHeaderAdapter = this.workOrderHeaderAdapter;
        if (workOrderHeaderAdapter != null) {
            workOrderHeaderAdapter.bindToRecyclerView((RecyclerView) _$_findCachedViewById(R.id.rv_list));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void expandText() {
        TextView tv_expand = (TextView) _$_findCachedViewById(R.id.tv_expand);
        Intrinsics.checkNotNullExpressionValue(tv_expand, "tv_expand");
        tv_expand.setText("展开完整工单");
        ((ImageView) _$_findCachedViewById(R.id.iv_expand)).setImageResource(R.mipmap.common_triangle_12_system);
        TextView tv_desc = (TextView) _$_findCachedViewById(R.id.tv_desc);
        Intrinsics.checkNotNullExpressionValue(tv_desc, "tv_desc");
        StringBuilder sb = new StringBuilder();
        sb.append("反馈内容：");
        IMOrderInfo iMOrderInfo = this.iMOrderInfo;
        sb.append(iMOrderInfo != null ? iMOrderInfo.getQuestionDescData() : null);
        tv_desc.setText(sb.toString());
        RecyclerView rv_list = (RecyclerView) _$_findCachedViewById(R.id.rv_list);
        Intrinsics.checkNotNullExpressionValue(rv_list, "rv_list");
        rv_list.setVisibility(8);
        CardView cv_video = (CardView) _$_findCachedViewById(R.id.cv_video);
        Intrinsics.checkNotNullExpressionValue(cv_video, "cv_video");
        cv_video.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void shrinkText() {
        String str;
        List<String> imgs;
        TextView tv_expand = (TextView) _$_findCachedViewById(R.id.tv_expand);
        Intrinsics.checkNotNullExpressionValue(tv_expand, "tv_expand");
        tv_expand.setText("收起");
        ((ImageView) _$_findCachedViewById(R.id.iv_expand)).setImageResource(R.mipmap.common_triangle_12_system_up);
        TextView tv_desc = (TextView) _$_findCachedViewById(R.id.tv_desc);
        Intrinsics.checkNotNullExpressionValue(tv_desc, "tv_desc");
        StringBuilder sb = new StringBuilder();
        sb.append("反馈内容：");
        IMOrderInfo iMOrderInfo = this.iMOrderInfo;
        sb.append(iMOrderInfo != null ? iMOrderInfo.getQuestionDesc() : null);
        tv_desc.setText(sb.toString());
        IMOrderInfo iMOrderInfo2 = this.iMOrderInfo;
        boolean z = true;
        if (!(iMOrderInfo2 == null || (imgs = iMOrderInfo2.getImgs()) == null || !(!imgs.isEmpty()))) {
            RecyclerView rv_list = (RecyclerView) _$_findCachedViewById(R.id.rv_list);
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
            CardView cv_video = (CardView) _$_findCachedViewById(R.id.cv_video);
            Intrinsics.checkNotNullExpressionValue(cv_video, "cv_video");
            cv_video.setVisibility(0);
        }
    }
}
