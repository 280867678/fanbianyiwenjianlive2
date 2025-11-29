package com.niming.weipa.p274ui.search.view;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.android.gms.common.internal.C2795ac;
import com.lili.dwalulu.R;
import com.niming.framework.base.BaseAdapterView;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.p270b.ImageLoaderUtils;
import com.niming.weipa.utils.NumericFormatUtils;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: FinallySearchItemView.kt */
@Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001cB\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\b\u0010\u0013\u001a\u00020\u0014H\u0014J\b\u0010\u0015\u001a\u00020\u0016H\u0014J\u0012\u0010\u0017\u001a\u00020\u00162\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0016J\u000e\u0010\u001a\u001a\u00020\u00162\u0006\u0010\t\u001a\u00020\nJ\b\u0010\u001b\u001a\u00020\u0016H\u0014R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u001a\u0010\t\u001a\u00020\nX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u000e\u0010\u000f\u001a\u00020\u0010X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0010X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0010X\u0082.¢\u0006\u0002\n\u0000¨\u0006\u001d"}, m3936d2 = {"Lcom/niming/weipa/ui/search/view/FinallySearchItemView;", "Lcom/niming/framework/base/BaseAdapterView;", "Lcom/niming/weipa/model/VideoInfo2;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "ivAvatar", "Landroid/widget/ImageView;", "ivSortBg", C2795ac.AbstractC2796a.f19429a, "Lcom/niming/weipa/ui/search/view/FinallySearchItemView$VideoItemViewListener;", "getListener", "()Lcom/niming/weipa/ui/search/view/FinallySearchItemView$VideoItemViewListener;", "setListener", "(Lcom/niming/weipa/ui/search/view/FinallySearchItemView$VideoItemViewListener;)V", "tvLikeNum", "Landroid/widget/TextView;", "tvUserName", "tvVideoDescription", "getViewRes", "", "initView", "", "onClick", "v", "Landroid/view/View;", "setVideoItemViewListener", "update", "VideoItemViewListener", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.search.view.FinallySearchItemView */
/* loaded from: classes2.dex */
public final class FinallySearchItemView extends BaseAdapterView<VideoInfo2> {
    @NotNull

    /* renamed from: a */
    public AbstractC5341a f28621a;

    /* renamed from: b */
    private ImageView f28622b;

    /* renamed from: c */
    private TextView f28623c;

    /* renamed from: d */
    private ImageView f28624d;

    /* renamed from: e */
    private TextView f28625e;

    /* renamed from: f */
    private TextView f28626f;

    /* renamed from: g */
    private HashMap f28627g;

    /* compiled from: FinallySearchItemView.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, m3936d2 = {"Lcom/niming/weipa/ui/search/view/FinallySearchItemView$VideoItemViewListener;", "", "clickCell", "", "data", "Lcom/niming/weipa/model/VideoInfo2;", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.search.view.FinallySearchItemView$a */
    /* loaded from: classes2.dex */
    public interface AbstractC5341a {
        /* renamed from: a */
        void mo6915a(@NotNull VideoInfo2 videoInfo2);
    }

    /* renamed from: a */
    public View m6916a(int i) {
        if (this.f28627g == null) {
            this.f28627g = new HashMap();
        }
        View view = (View) this.f28627g.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.f28627g.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* renamed from: a */
    public void m6917a() {
        HashMap hashMap = this.f28627g;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.niming.framework.base.BaseView
    protected int getViewRes() {
        return R.layout.layout_discover_sort_other_item_view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinallySearchItemView(@NotNull Context context) {
        super(context);
        Intrinsics.checkParameterIsNotNull(context, "context");
    }

    @NotNull
    public final AbstractC5341a getListener() {
        AbstractC5341a aVar = this.f28621a;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException(C2795ac.AbstractC2796a.f19429a);
        }
        return aVar;
    }

    public final void setListener(@NotNull AbstractC5341a aVar) {
        Intrinsics.checkParameterIsNotNull(aVar, "<set-?>");
        this.f28621a = aVar;
    }

    @Override // com.niming.framework.base.BaseView
    protected void initView() {
        View findViewById = findViewById(R.id.ivSortBg);
        Intrinsics.checkExpressionValueIsNotNull(findViewById, "findViewById(R.id.ivSortBg)");
        this.f28622b = (ImageView) findViewById;
        View findViewById2 = findViewById(R.id.tvVideoDescription);
        Intrinsics.checkExpressionValueIsNotNull(findViewById2, "findViewById(R.id.tvVideoDescription)");
        this.f28623c = (TextView) findViewById2;
        View findViewById3 = findViewById(R.id.ivAvatar);
        Intrinsics.checkExpressionValueIsNotNull(findViewById3, "findViewById(R.id.ivAvatar)");
        this.f28624d = (ImageView) findViewById3;
        View findViewById4 = findViewById(R.id.tvUserName);
        Intrinsics.checkExpressionValueIsNotNull(findViewById4, "findViewById(R.id.tvUserName)");
        this.f28625e = (TextView) findViewById4;
        View findViewById5 = findViewById(R.id.tvLikeNum);
        Intrinsics.checkExpressionValueIsNotNull(findViewById5, "findViewById(R.id.tvLikeNum)");
        this.f28626f = (TextView) findViewById5;
        setOnClickListener(this);
    }

    @Override // com.niming.framework.base.BaseView
    protected void update() {
        Context context = this.context;
        T data = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data, "data");
        String cover = ((VideoInfo2) data).getCover();
        ImageView imageView = this.f28622b;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivSortBg");
        }
        ImageLoaderUtils.m9148c(context, cover, imageView);
        Context context2 = this.context;
        T data2 = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data2, "data");
        VideoInfo2.UserBean user = ((VideoInfo2) data2).getUser();
        Intrinsics.checkExpressionValueIsNotNull(user, "data.user");
        String avatar = user.getAvatar();
        ImageView imageView2 = this.f28624d;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivAvatar");
        }
        ImageLoaderUtils.m9144e(context2, avatar, imageView2);
        TextView textView = this.f28623c;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvVideoDescription");
        }
        T data3 = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data3, "data");
        textView.setText(((VideoInfo2) data3).getTitle());
        TextView textView2 = this.f28625e;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvUserName");
        }
        T data4 = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data4, "data");
        VideoInfo2.UserBean user2 = ((VideoInfo2) data4).getUser();
        Intrinsics.checkExpressionValueIsNotNull(user2, "data.user");
        textView2.setText(user2.getNick());
        TextView textView3 = this.f28626f;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvLikeNum");
        }
        T data5 = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data5, "data");
        textView3.setText(NumericFormatUtils.m6498a(String.valueOf(((VideoInfo2) data5).getLike())));
    }

    @Override // com.niming.framework.base.BaseView, android.view.View.OnClickListener
    public void onClick(@Nullable View view) {
        super.onClick(view);
        AbstractC5341a aVar = this.f28621a;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException(C2795ac.AbstractC2796a.f19429a);
        }
        T data = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data, "data");
        aVar.mo6915a((VideoInfo2) data);
    }

    public final void setVideoItemViewListener(@NotNull AbstractC5341a listener) {
        Intrinsics.checkParameterIsNotNull(listener, "listener");
        this.f28621a = listener;
    }
}
