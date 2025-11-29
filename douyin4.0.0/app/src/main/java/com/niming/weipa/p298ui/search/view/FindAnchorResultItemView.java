package com.niming.weipa.p298ui.search.view;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.alipay.sdk.util.C1708j;
import com.blankj.utilcode.util.ToastUtils;
import com.niming.baseadapter.BaseAdapter;
import com.niming.framework.base.BaseAdapterView;
import com.niming.framework.net.Result;
import com.niming.weipa.C5205R;
import com.niming.weipa.model.RelationListBean;
import com.niming.weipa.p294b.ImageLoaderUtils;
import com.niming.weipa.p296d.AbsHttpCallback;
import com.niming.weipa.p296d.HttpHelper2;
import com.niming.weipa.utils.C6545i;
import com.niming.weipa.utils.NumericFormatUtils;
import com.wechat.gogogo_0423.R;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* compiled from: FindAnchorResultItemView.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0012\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0002J\b\u0010\t\u001a\u00020\nH\u0014J\b\u0010\u000b\u001a\u00020\u0007H\u0014J\b\u0010\f\u001a\u00020\u0007H\u0014¨\u0006\r"}, m3940d2 = {"Lcom/niming/weipa/ui/search/view/FindAnchorResultItemView;", "Lcom/niming/framework/base/BaseAdapterView;", "Lcom/niming/weipa/model/RelationListBean;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "getUserFollow", "", "relationListBean", "getViewRes", "", "initView", "update", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.search.view.FindAnchorResultItemView */
/* loaded from: classes2.dex */
public final class FindAnchorResultItemView extends BaseAdapterView<RelationListBean> {

    /* renamed from: a */
    private HashMap f32065a;

    /* renamed from: a */
    public View m7201a(int i) {
        if (this.f32065a == null) {
            this.f32065a = new HashMap();
        }
        View view = (View) this.f32065a.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.f32065a.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* renamed from: a */
    public void m7202a() {
        HashMap hashMap = this.f32065a;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.niming.framework.base.BaseView
    protected int getViewRes() {
        return R.layout.item_view_find_anchor_result;
    }

    /* compiled from: FindAnchorResultItemView.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/widget/TextView;", "kotlin.jvm.PlatformType", "invoke"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.search.view.FindAnchorResultItemView$b */
    /* loaded from: classes2.dex */
    static final class C6349b extends Lambda implements Function1<TextView, Unit> {
        C6349b() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Unit invoke(TextView textView) {
            m7192a(textView);
            return Unit.INSTANCE;
        }

        /* renamed from: a */
        public final void m7192a(TextView textView) {
            FindAnchorResultItemView findAnchorResultItemView = FindAnchorResultItemView.this;
            findAnchorResultItemView.m7200a(FindAnchorResultItemView.m7199a(findAnchorResultItemView));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FindAnchorResultItemView(@NotNull Context context) {
        super(context);
        Intrinsics.checkParameterIsNotNull(context, "context");
    }

    /* renamed from: a */
    public static final /* synthetic */ RelationListBean m7199a(FindAnchorResultItemView findAnchorResultItemView) {
        return (RelationListBean) findAnchorResultItemView.data;
    }

    @Override // com.niming.framework.base.BaseView
    protected void initView() {
        C6545i.m6557a((TextView) m7201a(C5205R.C5207id.tvState), 0L, new C6349b(), 1, null);
    }

    @Override // com.niming.framework.base.BaseView
    protected void update() {
        Context context = this.context;
        T data = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data, "data");
        ImageLoaderUtils.m11498f(context, ((RelationListBean) data).getAvatar(), (ImageView) m7201a(C5205R.C5207id.ivAvatar));
        TextView tvNickname = (TextView) m7201a(C5205R.C5207id.tvNickname);
        Intrinsics.checkExpressionValueIsNotNull(tvNickname, "tvNickname");
        T data2 = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data2, "data");
        tvNickname.setText(((RelationListBean) data2).getNick());
        TextView tvIntro = (TextView) m7201a(C5205R.C5207id.tvIntro);
        Intrinsics.checkExpressionValueIsNotNull(tvIntro, "tvIntro");
        T data3 = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data3, "data");
        tvIntro.setText(((RelationListBean) data3).getIntro());
        TextView tvPlayTotal = (TextView) m7201a(C5205R.C5207id.tvPlayTotal);
        Intrinsics.checkExpressionValueIsNotNull(tvPlayTotal, "tvPlayTotal");
        StringBuilder sb = new StringBuilder();
        T data4 = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data4, "data");
        sb.append(NumericFormatUtils.m6673a(String.valueOf(((RelationListBean) data4).getFans())));
        sb.append(" 粉丝");
        tvPlayTotal.setText(sb.toString());
        T data5 = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data5, "data");
        if (((RelationListBean) data5).getIs_attention() == 0) {
            TextView tvState = (TextView) m7201a(C5205R.C5207id.tvState);
            Intrinsics.checkExpressionValueIsNotNull(tvState, "tvState");
            tvState.setText("关注");
            ((TextView) m7201a(C5205R.C5207id.tvState)).setBackgroundResource(R.drawable.selector_blue_btn_r17);
            return;
        }
        TextView tvState2 = (TextView) m7201a(C5205R.C5207id.tvState);
        Intrinsics.checkExpressionValueIsNotNull(tvState2, "tvState");
        tvState2.setText("已关注");
        ((TextView) m7201a(C5205R.C5207id.tvState)).setBackgroundResource(R.drawable.selector_30_31_49_btn_r17);
    }

    /* compiled from: FindAnchorResultItemView.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0014¨\u0006\u0007"}, m3940d2 = {"com/niming/weipa/ui/search/view/FindAnchorResultItemView$getUserFollow$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onFinish", "", "onSuccess", C1708j.f11548c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.search.view.FindAnchorResultItemView$a */
    /* loaded from: classes2.dex */
    public static final class C6348a extends AbsHttpCallback {

        /* renamed from: b */
        final /* synthetic */ RelationListBean f32067b;

        C6348a(RelationListBean relationListBean) {
            this.f32067b = relationListBean;
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback, com.lzy.okgo.p280b.AbsCallback, com.lzy.okgo.p280b.Callback
        public void onFinish() {
            super.onFinish();
            TextView tvState = (TextView) FindAnchorResultItemView.this.m7201a(C5205R.C5207id.tvState);
            Intrinsics.checkExpressionValueIsNotNull(tvState, "tvState");
            tvState.setEnabled(true);
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                RelationListBean relationListBean = this.f32067b;
                if (relationListBean == null || relationListBean.getIs_attention() != 1) {
                    RelationListBean relationListBean2 = this.f32067b;
                    if (relationListBean2 != null && relationListBean2.getIs_attention() == 0) {
                        this.f32067b.setIs_attention(1);
                    }
                } else {
                    this.f32067b.setIs_attention(0);
                }
                BaseAdapter aVar = FindAnchorResultItemView.this.adapter;
                if (aVar != null) {
                    aVar.notifyItemChanged(FindAnchorResultItemView.this.index);
                    return;
                }
                return;
            }
            ToastUtils.m30052a(result.getMessage(), new Object[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public final void m7200a(RelationListBean relationListBean) {
        TextView tvState = (TextView) m7201a(C5205R.C5207id.tvState);
        Intrinsics.checkExpressionValueIsNotNull(tvState, "tvState");
        tvState.setEnabled(false);
        HttpHelper2.m11293a().m11179m(relationListBean != null ? relationListBean.getCode() : null, new C6348a(relationListBean));
    }
}
