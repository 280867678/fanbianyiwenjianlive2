package com.niming.weipa.p298ui.focus_on.widget;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.niming.framework.base.BaseView;
import com.niming.weipa.C5205R;
import com.niming.weipa.model.RelationListBean;
import com.niming.weipa.p294b.ImageLoaderUtils;
import com.niming.weipa.widget.CircleImageView;
import com.wechat.gogogo_0423.R;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FocusPlayerItemView.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\b\u0010\f\u001a\u00020\rH\u0014J\b\u0010\u000e\u001a\u00020\u000fH\u0014J\b\u0010\u0010\u001a\u00020\u000fH\u0014R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006\u0011"}, m3940d2 = {"Lcom/niming/weipa/ui/focus_on/widget/FocusPlayerItemView;", "Lcom/niming/framework/base/BaseView;", "Lcom/niming/weipa/model/RelationListBean;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "showAddIcon", "", "getShowAddIcon", "()Z", "setShowAddIcon", "(Z)V", "getViewRes", "", "initView", "", "update", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.focus_on.widget.FocusPlayerItemView */
/* loaded from: classes2.dex */
public final class FocusPlayerItemView extends BaseView<RelationListBean> {

    /* renamed from: a */
    private boolean f30336a = true;

    /* renamed from: b */
    private HashMap f30337b;

    /* renamed from: a */
    public View m9652a(int i) {
        if (this.f30337b == null) {
            this.f30337b = new HashMap();
        }
        View view = (View) this.f30337b.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.f30337b.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* renamed from: a */
    public void m9653a() {
        HashMap hashMap = this.f30337b;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.niming.framework.base.BaseView
    protected int getViewRes() {
        return R.layout.item_view_focus_player;
    }

    @Override // com.niming.framework.base.BaseView
    protected void initView() {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FocusPlayerItemView(@NotNull Context context) {
        super(context);
        Intrinsics.checkParameterIsNotNull(context, "context");
    }

    public final boolean getShowAddIcon() {
        return this.f30336a;
    }

    public final void setShowAddIcon(boolean z) {
        this.f30336a = z;
    }

    @Override // com.niming.framework.base.BaseView
    protected void update() {
        T data = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data, "data");
        int i = 8;
        if (((RelationListBean) data).isMore()) {
            ImageLoaderUtils.m11505c(this.context, (int) R.drawable.icon_home_add_blue, (CircleImageView) m9652a(C5205R.C5207id.ivAvatar));
            TextView tvUserName = (TextView) m9652a(C5205R.C5207id.tvUserName);
            Intrinsics.checkExpressionValueIsNotNull(tvUserName, "tvUserName");
            T data2 = this.data;
            Intrinsics.checkExpressionValueIsNotNull(data2, "data");
            tvUserName.setText(((RelationListBean) data2).getNick());
            ImageView ivBlueAdd = (ImageView) m9652a(C5205R.C5207id.ivBlueAdd);
            Intrinsics.checkExpressionValueIsNotNull(ivBlueAdd, "ivBlueAdd");
            ivBlueAdd.setVisibility(8);
            return;
        }
        Context context = this.context;
        T data3 = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data3, "data");
        ImageLoaderUtils.m11498f(context, ((RelationListBean) data3).getAvatar(), (CircleImageView) m9652a(C5205R.C5207id.ivAvatar));
        TextView tvUserName2 = (TextView) m9652a(C5205R.C5207id.tvUserName);
        Intrinsics.checkExpressionValueIsNotNull(tvUserName2, "tvUserName");
        T data4 = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data4, "data");
        tvUserName2.setText(((RelationListBean) data4).getNick());
        ImageView ivBlueAdd2 = (ImageView) m9652a(C5205R.C5207id.ivBlueAdd);
        Intrinsics.checkExpressionValueIsNotNull(ivBlueAdd2, "ivBlueAdd");
        if (this.f30336a) {
            i = 0;
        }
        ivBlueAdd2.setVisibility(i);
    }
}
