package com.niming.weipa.p274ui.focus_on.widget;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.lili.dwalulu.R;
import com.niming.framework.base.BaseView;
import com.niming.weipa.C4800R;
import com.niming.weipa.model.RelationListBean;
import com.niming.weipa.p270b.ImageLoaderUtils;
import com.niming.weipa.widget.CircleImageView;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FocusPlayerItemView.kt */
@Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\b\u0010\f\u001a\u00020\rH\u0014J\b\u0010\u000e\u001a\u00020\u000fH\u0014J\b\u0010\u0010\u001a\u00020\u000fH\u0014R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006\u0011"}, m3936d2 = {"Lcom/niming/weipa/ui/focus_on/widget/FocusPlayerItemView;", "Lcom/niming/framework/base/BaseView;", "Lcom/niming/weipa/model/RelationListBean;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "showAddIcon", "", "getShowAddIcon", "()Z", "setShowAddIcon", "(Z)V", "getViewRes", "", "initView", "", "update", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.focus_on.widget.FocusPlayerItemView */
/* loaded from: classes2.dex */
public final class FocusPlayerItemView extends BaseView<RelationListBean> {

    /* renamed from: a */
    private boolean f27643a = true;

    /* renamed from: b */
    private HashMap f27644b;

    /* renamed from: a */
    public View m8122a(int i) {
        if (this.f27644b == null) {
            this.f27644b = new HashMap();
        }
        View view = (View) this.f27644b.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.f27644b.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* renamed from: a */
    public void m8123a() {
        HashMap hashMap = this.f27644b;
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
        return this.f27643a;
    }

    public final void setShowAddIcon(boolean z) {
        this.f27643a = z;
    }

    @Override // com.niming.framework.base.BaseView
    protected void update() {
        Context context = this.context;
        T data = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data, "data");
        ImageLoaderUtils.m9144e(context, ((RelationListBean) data).getAvatar(), (CircleImageView) m8122a(C4800R.C4802id.ivAvatar));
        TextView tvUserName = (TextView) m8122a(C4800R.C4802id.tvUserName);
        Intrinsics.checkExpressionValueIsNotNull(tvUserName, "tvUserName");
        T data2 = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data2, "data");
        tvUserName.setText(((RelationListBean) data2).getNick());
        ImageView ivBlueAdd = (ImageView) m8122a(C4800R.C4802id.ivBlueAdd);
        Intrinsics.checkExpressionValueIsNotNull(ivBlueAdd, "ivBlueAdd");
        ivBlueAdd.setVisibility(this.f27643a ? 0 : 8);
    }
}
