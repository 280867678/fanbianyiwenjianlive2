package com.niming.weipa.p298ui.profile.widget;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.niming.framework.base.BaseView;
import com.niming.weipa.C5205R;
import com.niming.weipa.model.VideoHistoryListModel;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.p294b.ImageLoaderUtils;
import com.niming.weipa.widget.DiamondLabelView;
import com.wechat.gogogo_0423.R;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: HistoryItemView.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0014J\b\u0010\b\u001a\u00020\tH\u0014J\b\u0010\n\u001a\u00020\tH\u0014¨\u0006\u000b"}, m3940d2 = {"Lcom/niming/weipa/ui/profile/widget/HistoryItemView;", "Lcom/niming/framework/base/BaseView;", "Lcom/niming/weipa/model/VideoHistoryListModel;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "getViewRes", "", "initView", "", "update", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.profile.widget.HistoryItemView */
/* loaded from: classes2.dex */
public final class HistoryItemView extends BaseView<VideoHistoryListModel> {

    /* renamed from: a */
    private HashMap f31549a;

    /* renamed from: a */
    public View m7966a(int i) {
        if (this.f31549a == null) {
            this.f31549a = new HashMap();
        }
        View view = (View) this.f31549a.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.f31549a.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* renamed from: a */
    public void m7967a() {
        HashMap hashMap = this.f31549a;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.niming.framework.base.BaseView
    protected int getViewRes() {
        return R.layout.item_view_history;
    }

    @Override // com.niming.framework.base.BaseView
    protected void initView() {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HistoryItemView(@NotNull Context context) {
        super(context);
        Intrinsics.checkParameterIsNotNull(context, "context");
    }

    @Override // com.niming.framework.base.BaseView
    protected void update() {
        T data = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data, "data");
        boolean z = false;
        if (TextUtils.isEmpty(((VideoHistoryListModel) data).getTime_diff_key())) {
            TextView tvDate = (TextView) m7966a(C5205R.C5207id.tvDate);
            Intrinsics.checkExpressionValueIsNotNull(tvDate, "tvDate");
            tvDate.setVisibility(8);
        } else {
            TextView tvDate2 = (TextView) m7966a(C5205R.C5207id.tvDate);
            Intrinsics.checkExpressionValueIsNotNull(tvDate2, "tvDate");
            tvDate2.setVisibility(0);
            TextView tvDate3 = (TextView) m7966a(C5205R.C5207id.tvDate);
            Intrinsics.checkExpressionValueIsNotNull(tvDate3, "tvDate");
            T data2 = this.data;
            Intrinsics.checkExpressionValueIsNotNull(data2, "data");
            tvDate3.setText(((VideoHistoryListModel) data2).getTime_diff_key());
        }
        T data3 = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data3, "data");
        if (((VideoHistoryListModel) data3).isEditState()) {
            ImageView ivSelectedState = (ImageView) m7966a(C5205R.C5207id.ivSelectedState);
            Intrinsics.checkExpressionValueIsNotNull(ivSelectedState, "ivSelectedState");
            ivSelectedState.setVisibility(0);
        } else {
            ImageView ivSelectedState2 = (ImageView) m7966a(C5205R.C5207id.ivSelectedState);
            Intrinsics.checkExpressionValueIsNotNull(ivSelectedState2, "ivSelectedState");
            ivSelectedState2.setVisibility(8);
        }
        ImageView ivSelectedState3 = (ImageView) m7966a(C5205R.C5207id.ivSelectedState);
        Intrinsics.checkExpressionValueIsNotNull(ivSelectedState3, "ivSelectedState");
        T data4 = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data4, "data");
        ivSelectedState3.setSelected(((VideoHistoryListModel) data4).isSelected());
        Context context = this.context;
        T data5 = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data5, "data");
        VideoInfo2 video = ((VideoHistoryListModel) data5).getVideo();
        Intrinsics.checkExpressionValueIsNotNull(video, "data.video");
        ImageLoaderUtils.m11495i(context, video.getCover(), (ImageView) m7966a(C5205R.C5207id.ivCover));
        TextView tvTitle = (TextView) m7966a(C5205R.C5207id.tvTitle);
        Intrinsics.checkExpressionValueIsNotNull(tvTitle, "tvTitle");
        T data6 = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data6, "data");
        VideoInfo2 video2 = ((VideoHistoryListModel) data6).getVideo();
        Intrinsics.checkExpressionValueIsNotNull(video2, "data.video");
        tvTitle.setText(video2.getTitle());
        TextView tvBackUpTime = (TextView) m7966a(C5205R.C5207id.tvBackUpTime);
        Intrinsics.checkExpressionValueIsNotNull(tvBackUpTime, "tvBackUpTime");
        StringBuilder sb = new StringBuilder();
        sb.append("观看至");
        T data7 = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data7, "data");
        T data8 = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data8, "data");
        VideoInfo2 video3 = ((VideoHistoryListModel) data8).getVideo();
        Intrinsics.checkExpressionValueIsNotNull(video3, "data.video");
        sb.append((((VideoHistoryListModel) data7).getDuration() * 100) / video3.getDuration());
        sb.append('%');
        tvBackUpTime.setText(sb.toString());
        TextView tvHistoryDate = (TextView) m7966a(C5205R.C5207id.tvHistoryDate);
        Intrinsics.checkExpressionValueIsNotNull(tvHistoryDate, "tvHistoryDate");
        T data9 = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data9, "data");
        tvHistoryDate.setText(((VideoHistoryListModel) data9).getTime());
        DiamondLabelView diamondLabelView = (DiamondLabelView) m7966a(C5205R.C5207id.llDiamondContainer);
        T data10 = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data10, "data");
        VideoInfo2 video4 = ((VideoHistoryListModel) data10).getVideo();
        Intrinsics.checkExpressionValueIsNotNull(video4, "data.video");
        int coins = video4.getCoins();
        T data11 = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data11, "data");
        VideoInfo2 video5 = ((VideoHistoryListModel) data11).getVideo();
        Intrinsics.checkExpressionValueIsNotNull(video5, "data.video");
        if (video5.getIs_free() == 1) {
            z = true;
        }
        diamondLabelView.m6321a(coins, z);
    }
}
