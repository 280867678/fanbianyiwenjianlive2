package com.niming.weipa.ui.search.view;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.android.gms.common.internal.c0;
import com.niming.framework.base.BaseAdapterView;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.utils.NumericFormatUtils;
import com.wechat.zeroone_twenty_five_0125.R;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: FinallySearchItemView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001cB\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\b\u0010\u0013\u001a\u00020\u0014H\u0014J\b\u0010\u0015\u001a\u00020\u0016H\u0014J\u0012\u0010\u0017\u001a\u00020\u00162\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0016J\u000e\u0010\u001a\u001a\u00020\u00162\u0006\u0010\t\u001a\u00020\nJ\b\u0010\u001b\u001a\u00020\u0016H\u0014R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u001a\u0010\t\u001a\u00020\nX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u000e\u0010\u000f\u001a\u00020\u0010X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0010X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0010X\u0082.¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/niming/weipa/ui/search/view/FinallySearchItemView;", "Lcom/niming/framework/base/BaseAdapterView;", "Lcom/niming/weipa/model/VideoInfo2;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "ivAvatar", "Landroid/widget/ImageView;", "ivSortBg", c0.a.f5970a, "Lcom/niming/weipa/ui/search/view/FinallySearchItemView$VideoItemViewListener;", "getListener", "()Lcom/niming/weipa/ui/search/view/FinallySearchItemView$VideoItemViewListener;", "setListener", "(Lcom/niming/weipa/ui/search/view/FinallySearchItemView$VideoItemViewListener;)V", "tvLikeNum", "Landroid/widget/TextView;", "tvUserName", "tvVideoDescription", "getViewRes", "", "initView", "", "onClick", "v", "Landroid/view/View;", "setVideoItemViewListener", "update", "VideoItemViewListener", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public final class FinallySearchItemView extends BaseAdapterView<VideoInfo2> {
    @NotNull
    public a o0;
    private ImageView p0;
    private TextView q0;
    private ImageView r0;
    private TextView s0;
    private TextView t0;
    private HashMap u0;

    /* compiled from: FinallySearchItemView.kt */
    /* loaded from: classes2.dex */
    public interface a {
        void a(@NotNull VideoInfo2 videoInfo2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinallySearchItemView(@NotNull Context context) {
        super(context);
        Intrinsics.checkParameterIsNotNull(context, "context");
    }

    public View a(int i) {
        if (this.u0 == null) {
            this.u0 = new HashMap();
        }
        View view = (View) this.u0.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.u0.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    public void a() {
        HashMap hashMap = this.u0;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @NotNull
    public final a getListener() {
        a aVar = this.o0;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException(c0.a.f5970a);
        }
        return aVar;
    }

    @Override // com.niming.framework.base.BaseView
    protected int getViewRes() {
        return R.layout.layout_discover_sort_other_item_view;
    }

    @Override // com.niming.framework.base.BaseView
    protected void initView() {
        View findViewById = findViewById(R.id.ivSortBg);
        Intrinsics.checkExpressionValueIsNotNull(findViewById, "findViewById(R.id.ivSortBg)");
        this.p0 = (ImageView) findViewById;
        View findViewById2 = findViewById(R.id.tvVideoDescription);
        Intrinsics.checkExpressionValueIsNotNull(findViewById2, "findViewById(R.id.tvVideoDescription)");
        this.q0 = (TextView) findViewById2;
        View findViewById3 = findViewById(R.id.ivAvatar);
        Intrinsics.checkExpressionValueIsNotNull(findViewById3, "findViewById(R.id.ivAvatar)");
        this.r0 = (ImageView) findViewById3;
        View findViewById4 = findViewById(R.id.tvUserName);
        Intrinsics.checkExpressionValueIsNotNull(findViewById4, "findViewById(R.id.tvUserName)");
        this.s0 = (TextView) findViewById4;
        View findViewById5 = findViewById(R.id.tvLikeNum);
        Intrinsics.checkExpressionValueIsNotNull(findViewById5, "findViewById(R.id.tvLikeNum)");
        this.t0 = (TextView) findViewById5;
        setOnClickListener(this);
    }

    @Override // com.niming.framework.base.BaseView, android.view.View.OnClickListener
    public void onClick(@Nullable View view) {
        super.onClick(view);
        a aVar = this.o0;
        if (aVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException(c0.a.f5970a);
        }
        T data = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data, "data");
        aVar.a((VideoInfo2) data);
    }

    public final void setListener(@NotNull a aVar) {
        Intrinsics.checkParameterIsNotNull(aVar, "<set-?>");
        this.o0 = aVar;
    }

    public final void setVideoItemViewListener(@NotNull a listener) {
        Intrinsics.checkParameterIsNotNull(listener, "listener");
        this.o0 = listener;
    }

    @Override // com.niming.framework.base.BaseView
    protected void update() {
        Context context = this.context;
        T data = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data, "data");
        String cover = ((VideoInfo2) data).getCover();
        ImageView imageView = this.p0;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivSortBg");
        }
        com.niming.weipa.c.a.b(context, cover, imageView);
        Context context2 = this.context;
        T data2 = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data2, "data");
        VideoInfo2.UserBean user = ((VideoInfo2) data2).getUser();
        Intrinsics.checkExpressionValueIsNotNull(user, "data.user");
        String avatar = user.getAvatar();
        ImageView imageView2 = this.r0;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivAvatar");
        }
        com.niming.weipa.c.a.a(context2, avatar, imageView2);
        TextView textView = this.q0;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvVideoDescription");
        }
        T data3 = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data3, "data");
        textView.setText(((VideoInfo2) data3).getTitle());
        TextView textView2 = this.s0;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvUserName");
        }
        T data4 = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data4, "data");
        VideoInfo2.UserBean user2 = ((VideoInfo2) data4).getUser();
        Intrinsics.checkExpressionValueIsNotNull(user2, "data.user");
        textView2.setText(user2.getNick());
        TextView textView3 = this.t0;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvLikeNum");
        }
        T data5 = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data5, "data");
        textView3.setText(NumericFormatUtils.a(String.valueOf(((VideoInfo2) data5).getLike())));
    }
}
