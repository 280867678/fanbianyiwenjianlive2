package com.niming.weipa.ui.search.view;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.blankj.utilcode.util.ToastUtils;
import com.niming.framework.base.BaseAdapterView;
import com.niming.framework.net.Result;
import com.niming.weipa.R;
import com.niming.weipa.e.c;
import com.niming.weipa.model.RelationListBean;
import com.niming.weipa.utils.NumericFormatUtils;
import com.niming.weipa.utils.i;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* compiled from: FindAnchorResultItemView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0012\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0002J\b\u0010\t\u001a\u00020\nH\u0014J\b\u0010\u000b\u001a\u00020\u0007H\u0014J\b\u0010\f\u001a\u00020\u0007H\u0014¨\u0006\r"}, d2 = {"Lcom/niming/weipa/ui/search/view/FindAnchorResultItemView;", "Lcom/niming/framework/base/BaseAdapterView;", "Lcom/niming/weipa/model/RelationListBean;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "getUserFollow", "", "relationListBean", "getViewRes", "", "initView", "update", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public final class FindAnchorResultItemView extends BaseAdapterView<RelationListBean> {
    private HashMap o0;

    /* compiled from: FindAnchorResultItemView.kt */
    /* loaded from: classes2.dex */
    public static final class a extends com.niming.weipa.e.a {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ RelationListBean f9139b;

        a(RelationListBean relationListBean) {
            this.f9139b = relationListBean;
        }

        @Override // com.niming.weipa.e.a, c.f.a.e.a, c.f.a.e.c
        public void onFinish() {
            super.onFinish();
            TextView tvState = (TextView) FindAnchorResultItemView.this.a(R.id.tvState);
            Intrinsics.checkExpressionValueIsNotNull(tvState, "tvState");
            tvState.setEnabled(true);
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                RelationListBean relationListBean = this.f9139b;
                if (relationListBean == null || relationListBean.getIs_attention() != 1) {
                    RelationListBean relationListBean2 = this.f9139b;
                    if (relationListBean2 != null && relationListBean2.getIs_attention() == 0) {
                        this.f9139b.setIs_attention(1);
                    }
                } else {
                    this.f9139b.setIs_attention(0);
                }
                com.niming.baseadapter.a aVar = ((BaseAdapterView) FindAnchorResultItemView.this).adapter;
                if (aVar != null) {
                    aVar.notifyItemChanged(((BaseAdapterView) FindAnchorResultItemView.this).index);
                    return;
                }
                return;
            }
            ToastUtils.c(result.getMessage(), new Object[0]);
        }
    }

    /* compiled from: FindAnchorResultItemView.kt */
    /* loaded from: classes2.dex */
    static final class b extends Lambda implements Function1<TextView, Unit> {
        b() {
            super(1);
        }

        public final void a(TextView textView) {
            FindAnchorResultItemView findAnchorResultItemView = FindAnchorResultItemView.this;
            findAnchorResultItemView.a(FindAnchorResultItemView.b(findAnchorResultItemView));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(TextView textView) {
            a(textView);
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FindAnchorResultItemView(@NotNull Context context) {
        super(context);
        Intrinsics.checkParameterIsNotNull(context, "context");
    }

    public static final /* synthetic */ RelationListBean b(FindAnchorResultItemView findAnchorResultItemView) {
        return (RelationListBean) findAnchorResultItemView.data;
    }

    public View a(int i) {
        if (this.o0 == null) {
            this.o0 = new HashMap();
        }
        View view = (View) this.o0.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.o0.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    public void a() {
        HashMap hashMap = this.o0;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.niming.framework.base.BaseView
    protected int getViewRes() {
        return com.wechat.zeroone_twenty_five_0125.R.layout.item_view_find_anchor_result;
    }

    @Override // com.niming.framework.base.BaseView
    protected void initView() {
        i.a((TextView) a(R.id.tvState), 0L, new b(), 1, null);
    }

    @Override // com.niming.framework.base.BaseView
    protected void update() {
        Context context = this.context;
        T data = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data, "data");
        com.niming.weipa.c.a.a(context, ((RelationListBean) data).getAvatar(), (ImageView) a(R.id.ivAvatar));
        TextView tvNickname = (TextView) a(R.id.tvNickname);
        Intrinsics.checkExpressionValueIsNotNull(tvNickname, "tvNickname");
        T data2 = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data2, "data");
        tvNickname.setText(((RelationListBean) data2).getNick());
        TextView tvIntro = (TextView) a(R.id.tvIntro);
        Intrinsics.checkExpressionValueIsNotNull(tvIntro, "tvIntro");
        T data3 = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data3, "data");
        tvIntro.setText(((RelationListBean) data3).getIntro());
        TextView tvPlayTotal = (TextView) a(R.id.tvPlayTotal);
        Intrinsics.checkExpressionValueIsNotNull(tvPlayTotal, "tvPlayTotal");
        StringBuilder sb = new StringBuilder();
        T data4 = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data4, "data");
        sb.append(NumericFormatUtils.a(String.valueOf(((RelationListBean) data4).getFans())));
        sb.append(" 粉丝");
        tvPlayTotal.setText(sb.toString());
        T data5 = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data5, "data");
        if (((RelationListBean) data5).getIs_attention() == 0) {
            TextView tvState = (TextView) a(R.id.tvState);
            Intrinsics.checkExpressionValueIsNotNull(tvState, "tvState");
            tvState.setText("关注");
            ((TextView) a(R.id.tvState)).setBackgroundResource(com.wechat.zeroone_twenty_five_0125.R.drawable.selector_blue_btn_r17);
            return;
        }
        TextView tvState2 = (TextView) a(R.id.tvState);
        Intrinsics.checkExpressionValueIsNotNull(tvState2, "tvState");
        tvState2.setText("已关注");
        ((TextView) a(R.id.tvState)).setBackgroundResource(com.wechat.zeroone_twenty_five_0125.R.drawable.selector_30_31_49_btn_r17);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(RelationListBean relationListBean) {
        TextView tvState = (TextView) a(R.id.tvState);
        Intrinsics.checkExpressionValueIsNotNull(tvState, "tvState");
        tvState.setEnabled(false);
        c.b().k(relationListBean != null ? relationListBean.getCode() : null, new a(relationListBean));
    }
}
