package com.niming.weipa.p298ui.profile.widget;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.niming.framework.base.BaseView;
import com.niming.weipa.C5205R;
import com.niming.weipa.model.VideoInfo2;
import com.wechat.gogogo_0423.R;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SearchModelChildItemView.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0014J\b\u0010\b\u001a\u00020\tH\u0014J\b\u0010\n\u001a\u00020\tH\u0014¨\u0006\u000b"}, m3940d2 = {"Lcom/niming/weipa/ui/profile/widget/SearchModelChildItemView;", "Lcom/niming/framework/base/BaseView;", "Lcom/niming/weipa/model/VideoInfo2$Keyword;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "getViewRes", "", "initView", "", "update", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.profile.widget.SearchModelChildItemView */
/* loaded from: classes2.dex */
public final class SearchModelChildItemView extends BaseView<VideoInfo2.Keyword> {

    /* renamed from: a */
    private HashMap f31577a;

    /* renamed from: a */
    public View m7936a(int i) {
        if (this.f31577a == null) {
            this.f31577a = new HashMap();
        }
        View view = (View) this.f31577a.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.f31577a.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* renamed from: a */
    public void m7937a() {
        HashMap hashMap = this.f31577a;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.niming.framework.base.BaseView
    protected int getViewRes() {
        return R.layout.item_view_search_model_child;
    }

    @Override // com.niming.framework.base.BaseView
    protected void initView() {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchModelChildItemView(@NotNull Context context) {
        super(context);
        Intrinsics.checkParameterIsNotNull(context, "context");
    }

    @Override // com.niming.framework.base.BaseView
    protected void update() {
        TextView tvTitle = (TextView) m7936a(C5205R.C5207id.tvTitle);
        Intrinsics.checkExpressionValueIsNotNull(tvTitle, "tvTitle");
        T data = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data, "data");
        tvTitle.setText(((VideoInfo2.Keyword) data).getKeyword());
    }
}
