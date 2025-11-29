package com.niming.weipa.p274ui.discovered.widget;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.lili.dwalulu.R;
import com.niming.framework.base.BaseView;
import com.niming.weipa.p270b.ImageLoaderUtils;
import com.niming.weipa.p274ui.discovered.model.DiscoverRenQiHeaderModel;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: DiscoverdRenQiDetailAdapterHeaderView.kt */
@Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\b\u0010\u0012\u001a\u00020\u0013H\u0014J\b\u0010\u0014\u001a\u00020\u0015H\u0014J\b\u0010\u0016\u001a\u00020\u0015H\u0014R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\u00020\rX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u0017"}, m3936d2 = {"Lcom/niming/weipa/ui/discovered/widget/DiscoverdRenQiDetailAdapterHeaderView;", "Lcom/niming/framework/base/BaseView;", "Lcom/niming/weipa/ui/discovered/model/DiscoverRenQiHeaderModel;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "titleBackground", "Landroid/widget/ImageView;", "getTitleBackground", "()Landroid/widget/ImageView;", "setTitleBackground", "(Landroid/widget/ImageView;)V", "tvUpdateDate", "Landroid/widget/TextView;", "getTvUpdateDate", "()Landroid/widget/TextView;", "setTvUpdateDate", "(Landroid/widget/TextView;)V", "getViewRes", "", "initView", "", "update", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.discovered.widget.DiscoverdRenQiDetailAdapterHeaderView */
/* loaded from: classes2.dex */
public final class DiscoverdRenQiDetailAdapterHeaderView extends BaseView<DiscoverRenQiHeaderModel> {
    @NotNull

    /* renamed from: a */
    public ImageView f27203a;
    @NotNull

    /* renamed from: b */
    public TextView f27204b;

    /* renamed from: c */
    private HashMap f27205c;

    /* renamed from: a */
    public View m8663a(int i) {
        if (this.f27205c == null) {
            this.f27205c = new HashMap();
        }
        View view = (View) this.f27205c.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.f27205c.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* renamed from: a */
    public void m8664a() {
        HashMap hashMap = this.f27205c;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.niming.framework.base.BaseView
    protected int getViewRes() {
        return R.layout.layout_discover_renqi_detail_header;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiscoverdRenQiDetailAdapterHeaderView(@NotNull Context context) {
        super(context);
        Intrinsics.checkParameterIsNotNull(context, "context");
    }

    @NotNull
    public final ImageView getTitleBackground() {
        ImageView imageView = this.f27203a;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("titleBackground");
        }
        return imageView;
    }

    public final void setTitleBackground(@NotNull ImageView imageView) {
        Intrinsics.checkParameterIsNotNull(imageView, "<set-?>");
        this.f27203a = imageView;
    }

    @NotNull
    public final TextView getTvUpdateDate() {
        TextView textView = this.f27204b;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvUpdateDate");
        }
        return textView;
    }

    public final void setTvUpdateDate(@NotNull TextView textView) {
        Intrinsics.checkParameterIsNotNull(textView, "<set-?>");
        this.f27204b = textView;
    }

    @Override // com.niming.framework.base.BaseView
    protected void initView() {
        View findViewById = findViewById(R.id.titleBackground);
        Intrinsics.checkExpressionValueIsNotNull(findViewById, "findViewById(R.id.titleBackground)");
        this.f27203a = (ImageView) findViewById;
        View findViewById2 = findViewById(R.id.tvUpdateDate);
        Intrinsics.checkExpressionValueIsNotNull(findViewById2, "findViewById(R.id.tvUpdateDate)");
        this.f27204b = (TextView) findViewById2;
    }

    @Override // com.niming.framework.base.BaseView
    protected void update() {
        Context context = this.context;
        T data = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data, "data");
        String a = ((DiscoverRenQiHeaderModel) data).m8682a();
        ImageView imageView = this.f27203a;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("titleBackground");
        }
        ImageLoaderUtils.m9148c(context, a, imageView);
        TextView textView = this.f27204b;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvUpdateDate");
        }
        T data2 = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data2, "data");
        textView.setText(((DiscoverRenQiHeaderModel) data2).m8680b());
    }
}
