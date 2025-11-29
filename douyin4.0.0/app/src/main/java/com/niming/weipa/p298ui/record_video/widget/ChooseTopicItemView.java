package com.niming.weipa.p298ui.record_video.widget;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.niming.framework.base.BaseAdapterView;
import com.niming.weipa.C5205R;
import com.niming.weipa.model.LabelTagInfoModel;
import com.niming.weipa.utils.CommonExt;
import com.niming.weipa.utils.NumericFormatUtils;
import com.niming.weipa.widget.LabelHeaderLayout;
import com.wechat.gogogo_0423.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: ChooseTopicItemView.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0018B\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\b\u0010\u0011\u001a\u00020\u0012H\u0014J\b\u0010\u0013\u001a\u00020\u0014H\u0014J\u000e\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\tJ\b\u0010\u0017\u001a\u00020\u0014H\u0014R\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u0019"}, m3940d2 = {"Lcom/niming/weipa/ui/record_video/widget/ChooseTopicItemView;", "Lcom/niming/framework/base/BaseAdapterView;", "Lcom/niming/weipa/model/LabelTagInfoModel;", "context", "Landroid/content/Context;", "isShowSelected", "", "(Landroid/content/Context;Z)V", "clickListener", "Lcom/niming/weipa/ui/record_video/widget/ChooseTopicItemView$OnItemClickListener;", "getClickListener", "()Lcom/niming/weipa/ui/record_video/widget/ChooseTopicItemView$OnItemClickListener;", "setClickListener", "(Lcom/niming/weipa/ui/record_video/widget/ChooseTopicItemView$OnItemClickListener;)V", "()Z", "setShowSelected", "(Z)V", "getViewRes", "", "initView", "", "setOnItemClickListener", "onItemClickListener", "update", "OnItemClickListener", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.record_video.widget.ChooseTopicItemView */
/* loaded from: classes2.dex */
public final class ChooseTopicItemView extends BaseAdapterView<LabelTagInfoModel> {
    @Nullable

    /* renamed from: a */
    private AbstractC6273a f31872a;

    /* renamed from: b */
    private boolean f31873b;

    /* renamed from: c */
    private HashMap f31874c;

    /* compiled from: ChooseTopicItemView.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, m3940d2 = {"Lcom/niming/weipa/ui/record_video/widget/ChooseTopicItemView$OnItemClickListener;", "", "onItemClick", "", "selectedNum", "", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.record_video.widget.ChooseTopicItemView$a */
    /* loaded from: classes2.dex */
    public interface AbstractC6273a {
        /* renamed from: a */
        void m7502a(int i);
    }

    /* renamed from: a */
    public View m7504a(int i) {
        if (this.f31874c == null) {
            this.f31874c = new HashMap();
        }
        View view = (View) this.f31874c.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.f31874c.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* renamed from: b */
    public void m7503b() {
        HashMap hashMap = this.f31874c;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.niming.framework.base.BaseView
    protected int getViewRes() {
        return R.layout.item_topic_type;
    }

    @Override // com.niming.framework.base.BaseView
    protected void initView() {
    }

    public ChooseTopicItemView(@Nullable Context context, boolean z) {
        super(context);
        this.f31873b = z;
    }

    public /* synthetic */ ChooseTopicItemView(Context context, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? true : z);
    }

    /* renamed from: a */
    public final boolean m7505a() {
        return this.f31873b;
    }

    public final void setShowSelected(boolean z) {
        this.f31873b = z;
    }

    @Override // com.niming.framework.base.BaseView
    protected void update() {
        TextView tvTitle = (TextView) m7504a(C5205R.C5207id.tvTitle);
        Intrinsics.checkExpressionValueIsNotNull(tvTitle, "tvTitle");
        StringBuilder sb = new StringBuilder();
        sb.append("#");
        T data = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data, "data");
        sb.append(((LabelTagInfoModel) data).getTitle());
        tvTitle.setText(sb.toString());
        ArrayList a = CommonExt.m6539a(new String[0]);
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
                a.addAll(((LabelTagInfoModel) data4).getCover());
            }
        }
        ((LabelHeaderLayout) m7504a(C5205R.C5207id.ivImage)).setHeaderIcons(a);
        TextView tvDescribe = (TextView) m7504a(C5205R.C5207id.tvDescribe);
        Intrinsics.checkExpressionValueIsNotNull(tvDescribe, "tvDescribe");
        StringBuilder sb2 = new StringBuilder();
        T data5 = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data5, "data");
        sb2.append(NumericFormatUtils.m6673a(String.valueOf(((LabelTagInfoModel) data5).getJoin())));
        sb2.append("人参与 ");
        sb2.append("· ");
        T data6 = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data6, "data");
        sb2.append(NumericFormatUtils.m6673a(String.valueOf(((LabelTagInfoModel) data6).getPlay())));
        sb2.append("次播放");
        tvDescribe.setText(sb2.toString());
        if (this.f31873b) {
            T data7 = this.data;
            Intrinsics.checkExpressionValueIsNotNull(data7, "data");
            if (((LabelTagInfoModel) data7).isSelected()) {
                ImageView ivGou = (ImageView) m7504a(C5205R.C5207id.ivGou);
                Intrinsics.checkExpressionValueIsNotNull(ivGou, "ivGou");
                ivGou.setVisibility(0);
                ConstraintLayout topicRootView = (ConstraintLayout) m7504a(C5205R.C5207id.topicRootView);
                Intrinsics.checkExpressionValueIsNotNull(topicRootView, "topicRootView");
                topicRootView.setSelected(true);
                m7504a(C5205R.C5207id.viewGou).setBackgroundResource(R.drawable.shape_clear_blue_circel);
                return;
            }
            ImageView ivGou2 = (ImageView) m7504a(C5205R.C5207id.ivGou);
            Intrinsics.checkExpressionValueIsNotNull(ivGou2, "ivGou");
            ivGou2.setVisibility(8);
            ConstraintLayout topicRootView2 = (ConstraintLayout) m7504a(C5205R.C5207id.topicRootView);
            Intrinsics.checkExpressionValueIsNotNull(topicRootView2, "topicRootView");
            topicRootView2.setSelected(false);
            m7504a(C5205R.C5207id.viewGou).setBackgroundResource(R.drawable.shape_16_14_30_circel);
            return;
        }
        ImageView ivGou3 = (ImageView) m7504a(C5205R.C5207id.ivGou);
        Intrinsics.checkExpressionValueIsNotNull(ivGou3, "ivGou");
        ivGou3.setVisibility(8);
        View viewGou = m7504a(C5205R.C5207id.viewGou);
        Intrinsics.checkExpressionValueIsNotNull(viewGou, "viewGou");
        viewGou.setVisibility(8);
    }

    @Nullable
    public final AbstractC6273a getClickListener() {
        return this.f31872a;
    }

    public final void setClickListener(@Nullable AbstractC6273a aVar) {
        this.f31872a = aVar;
    }

    public final void setOnItemClickListener(@NotNull AbstractC6273a onItemClickListener) {
        Intrinsics.checkParameterIsNotNull(onItemClickListener, "onItemClickListener");
        this.f31872a = onItemClickListener;
    }
}
