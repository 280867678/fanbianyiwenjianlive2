package com.niming.weipa.ui.record_video.widget;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.niming.framework.base.BaseAdapterView;
import com.niming.weipa.model.LabelTagInfoModel;
import com.niming.weipa.utils.NumericFormatUtils;
import com.niming.weipa.utils.j;
import com.niming.weipa.widget.LabelHeaderLayout;
import com.wechat.zeroone_twenty_five_0125.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: ChooseTopicItemView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0018B\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\b\u0010\u0011\u001a\u00020\u0012H\u0014J\b\u0010\u0013\u001a\u00020\u0014H\u0014J\u000e\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\tJ\b\u0010\u0017\u001a\u00020\u0014H\u0014R\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u0019"}, d2 = {"Lcom/niming/weipa/ui/record_video/widget/ChooseTopicItemView;", "Lcom/niming/framework/base/BaseAdapterView;", "Lcom/niming/weipa/model/LabelTagInfoModel;", "context", "Landroid/content/Context;", "isShowSelected", "", "(Landroid/content/Context;Z)V", "clickListener", "Lcom/niming/weipa/ui/record_video/widget/ChooseTopicItemView$OnItemClickListener;", "getClickListener", "()Lcom/niming/weipa/ui/record_video/widget/ChooseTopicItemView$OnItemClickListener;", "setClickListener", "(Lcom/niming/weipa/ui/record_video/widget/ChooseTopicItemView$OnItemClickListener;)V", "()Z", "setShowSelected", "(Z)V", "getViewRes", "", "initView", "", "setOnItemClickListener", "onItemClickListener", "update", "OnItemClickListener", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public final class ChooseTopicItemView extends BaseAdapterView<LabelTagInfoModel> {
    @Nullable
    private a o0;
    private boolean p0;
    private HashMap q0;

    /* compiled from: ChooseTopicItemView.kt */
    /* loaded from: classes2.dex */
    public interface a {
        void a(int i);
    }

    public ChooseTopicItemView(@Nullable Context context, boolean z) {
        super(context);
        this.p0 = z;
    }

    public View a(int i) {
        if (this.q0 == null) {
            this.q0 = new HashMap();
        }
        View view = (View) this.q0.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.q0.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    public void a() {
        HashMap hashMap = this.q0;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    public final boolean b() {
        return this.p0;
    }

    @Nullable
    public final a getClickListener() {
        return this.o0;
    }

    @Override // com.niming.framework.base.BaseView
    protected int getViewRes() {
        return R.layout.item_topic_type;
    }

    @Override // com.niming.framework.base.BaseView
    protected void initView() {
    }

    public final void setClickListener(@Nullable a aVar) {
        this.o0 = aVar;
    }

    public final void setOnItemClickListener(@NotNull a onItemClickListener) {
        Intrinsics.checkParameterIsNotNull(onItemClickListener, "onItemClickListener");
        this.o0 = onItemClickListener;
    }

    public final void setShowSelected(boolean z) {
        this.p0 = z;
    }

    @Override // com.niming.framework.base.BaseView
    protected void update() {
        TextView tvTitle = (TextView) a(com.niming.weipa.R.id.tvTitle);
        Intrinsics.checkExpressionValueIsNotNull(tvTitle, "tvTitle");
        StringBuilder sb = new StringBuilder();
        sb.append("#");
        T data = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data, "data");
        sb.append(((LabelTagInfoModel) data).getTitle());
        tvTitle.setText(sb.toString());
        ArrayList a2 = j.a(new String[0]);
        T data2 = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data2, "data");
        if (((LabelTagInfoModel) data2).getCover() != null) {
            T data3 = this.data;
            Intrinsics.checkExpressionValueIsNotNull(data3, "data");
            List<String> cover = ((LabelTagInfoModel) data3).getCover();
            Intrinsics.checkExpressionValueIsNotNull(cover, "data.cover");
            if (!cover.isEmpty()) {
                T data4 = this.data;
                Intrinsics.checkExpressionValueIsNotNull(data4, "data");
                a2.addAll(((LabelTagInfoModel) data4).getCover());
            }
        }
        ((LabelHeaderLayout) a(com.niming.weipa.R.id.ivImage)).setHeaderIcons(a2);
        TextView tvDescribe = (TextView) a(com.niming.weipa.R.id.tvDescribe);
        Intrinsics.checkExpressionValueIsNotNull(tvDescribe, "tvDescribe");
        StringBuilder sb2 = new StringBuilder();
        T data5 = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data5, "data");
        sb2.append(NumericFormatUtils.a(String.valueOf(((LabelTagInfoModel) data5).getJoin())));
        sb2.append("人参与 ");
        sb2.append("· ");
        T data6 = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data6, "data");
        sb2.append(NumericFormatUtils.a(String.valueOf(((LabelTagInfoModel) data6).getPlay())));
        sb2.append("次播放");
        tvDescribe.setText(sb2.toString());
        if (this.p0) {
            T data7 = this.data;
            Intrinsics.checkExpressionValueIsNotNull(data7, "data");
            if (((LabelTagInfoModel) data7).isSelected()) {
                ImageView ivGou = (ImageView) a(com.niming.weipa.R.id.ivGou);
                Intrinsics.checkExpressionValueIsNotNull(ivGou, "ivGou");
                ivGou.setVisibility(0);
                ConstraintLayout topicRootView = (ConstraintLayout) a(com.niming.weipa.R.id.topicRootView);
                Intrinsics.checkExpressionValueIsNotNull(topicRootView, "topicRootView");
                topicRootView.setSelected(true);
                a(com.niming.weipa.R.id.viewGou).setBackgroundResource(R.drawable.shape_clear_blue_circel);
                return;
            }
            ImageView ivGou2 = (ImageView) a(com.niming.weipa.R.id.ivGou);
            Intrinsics.checkExpressionValueIsNotNull(ivGou2, "ivGou");
            ivGou2.setVisibility(8);
            ConstraintLayout topicRootView2 = (ConstraintLayout) a(com.niming.weipa.R.id.topicRootView);
            Intrinsics.checkExpressionValueIsNotNull(topicRootView2, "topicRootView");
            topicRootView2.setSelected(false);
            a(com.niming.weipa.R.id.viewGou).setBackgroundResource(R.drawable.shape_16_14_30_circel);
            return;
        }
        ImageView ivGou3 = (ImageView) a(com.niming.weipa.R.id.ivGou);
        Intrinsics.checkExpressionValueIsNotNull(ivGou3, "ivGou");
        ivGou3.setVisibility(8);
        View viewGou = a(com.niming.weipa.R.id.viewGou);
        Intrinsics.checkExpressionValueIsNotNull(viewGou, "viewGou");
        viewGou.setVisibility(8);
    }

    public /* synthetic */ ChooseTopicItemView(Context context, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? true : z);
    }
}
