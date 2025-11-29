package com.niming.weipa.ui.discovered.widget;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.niming.framework.base.BaseAdapterView;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.utils.NumericFormatUtils;
import com.wechat.zeroone_twenty_five_0125.R;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: DiscoverSortOtherTypeViewItem.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 !2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002!\"B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\b\u0010\u0019\u001a\u00020\u001aH\u0014J\b\u0010\u001b\u001a\u00020\u001cH\u0014J\u0010\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u001fH\u0016J\b\u0010 \u001a\u00020\u001cH\u0014R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\u00020\u0007X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\t\"\u0004\b\u000e\u0010\u000bR\u000e\u0010\u000f\u001a\u00020\u0010X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0010X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0010X\u0082.¢\u0006\u0002\n\u0000R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006#"}, d2 = {"Lcom/niming/weipa/ui/discovered/widget/DiscoverSortOtherTypeViewItem;", "Lcom/niming/framework/base/BaseAdapterView;", "Lcom/niming/weipa/model/VideoInfo2;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "ivAvatar", "Landroid/widget/ImageView;", "getIvAvatar", "()Landroid/widget/ImageView;", "setIvAvatar", "(Landroid/widget/ImageView;)V", "ivSortBg", "getIvSortBg", "setIvSortBg", "tvLikeNum", "Landroid/widget/TextView;", "tvUserName", "tvVideoDescription", "videoItemViewListener", "Lcom/niming/weipa/ui/discovered/widget/DiscoverSortOtherTypeViewItem$VideoItemViewListener;", "getVideoItemViewListener", "()Lcom/niming/weipa/ui/discovered/widget/DiscoverSortOtherTypeViewItem$VideoItemViewListener;", "setVideoItemViewListener", "(Lcom/niming/weipa/ui/discovered/widget/DiscoverSortOtherTypeViewItem$VideoItemViewListener;)V", "getViewRes", "", "initView", "", "onClick", "v", "Landroid/view/View;", "update", "Companion", "VideoItemViewListener", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public final class DiscoverSortOtherTypeViewItem extends BaseAdapterView<VideoInfo2> {
    public static final a v0 = new a(null);
    @NotNull
    public ImageView o0;
    private TextView p0;
    @NotNull
    public ImageView q0;
    private TextView r0;
    private TextView s0;
    @Nullable
    private b t0;
    private HashMap u0;

    /* compiled from: DiscoverSortOtherTypeViewItem.kt */
    /* loaded from: classes2.dex */
    public static final class a {
        private a() {
        }

        public final void a(@NotNull DiscoverSortOtherTypeViewItem discoverSortOtherTypeViewItem, @Nullable b bVar) {
            Intrinsics.checkParameterIsNotNull(discoverSortOtherTypeViewItem, "discoverSortOtherTypeViewItem");
            discoverSortOtherTypeViewItem.setVideoItemViewListener(bVar);
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* compiled from: DiscoverSortOtherTypeViewItem.kt */
    /* loaded from: classes2.dex */
    public interface b {
        void a(@Nullable VideoInfo2 videoInfo2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiscoverSortOtherTypeViewItem(@NotNull Context context) {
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
    public final ImageView getIvAvatar() {
        ImageView imageView = this.q0;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivAvatar");
        }
        return imageView;
    }

    @NotNull
    public final ImageView getIvSortBg() {
        ImageView imageView = this.o0;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivSortBg");
        }
        return imageView;
    }

    @Nullable
    public final b getVideoItemViewListener() {
        return this.t0;
    }

    @Override // com.niming.framework.base.BaseView
    protected int getViewRes() {
        return R.layout.layout_discover_sort_other_item_view;
    }

    @Override // com.niming.framework.base.BaseView
    protected void initView() {
        View findViewById = findViewById(R.id.ivSortBg);
        Intrinsics.checkExpressionValueIsNotNull(findViewById, "findViewById(R.id.ivSortBg)");
        this.o0 = (ImageView) findViewById;
        View findViewById2 = findViewById(R.id.tvVideoDescription);
        Intrinsics.checkExpressionValueIsNotNull(findViewById2, "findViewById(R.id.tvVideoDescription)");
        this.p0 = (TextView) findViewById2;
        View findViewById3 = findViewById(R.id.ivAvatar);
        Intrinsics.checkExpressionValueIsNotNull(findViewById3, "findViewById(R.id.ivAvatar)");
        this.q0 = (ImageView) findViewById3;
        View findViewById4 = findViewById(R.id.tvUserName);
        Intrinsics.checkExpressionValueIsNotNull(findViewById4, "findViewById(R.id.tvUserName)");
        this.r0 = (TextView) findViewById4;
        View findViewById5 = findViewById(R.id.tvLikeNum);
        Intrinsics.checkExpressionValueIsNotNull(findViewById5, "findViewById(R.id.tvLikeNum)");
        this.s0 = (TextView) findViewById5;
        setOnClickListener(this);
    }

    @Override // com.niming.framework.base.BaseView, android.view.View.OnClickListener
    public void onClick(@NotNull View v) {
        Intrinsics.checkParameterIsNotNull(v, "v");
        super.onClick(v);
        b bVar = this.t0;
        if (bVar != null) {
            bVar.a((VideoInfo2) this.data);
        }
    }

    public final void setIvAvatar(@NotNull ImageView imageView) {
        Intrinsics.checkParameterIsNotNull(imageView, "<set-?>");
        this.q0 = imageView;
    }

    public final void setIvSortBg(@NotNull ImageView imageView) {
        Intrinsics.checkParameterIsNotNull(imageView, "<set-?>");
        this.o0 = imageView;
    }

    public final void setVideoItemViewListener(@Nullable b bVar) {
        this.t0 = bVar;
    }

    @Override // com.niming.framework.base.BaseView
    protected void update() {
        T data = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data, "data");
        if (((VideoInfo2) data).getUser() != null) {
            Context context = this.context;
            T data2 = this.data;
            Intrinsics.checkExpressionValueIsNotNull(data2, "data");
            String cover = ((VideoInfo2) data2).getCover();
            ImageView imageView = this.o0;
            if (imageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivSortBg");
            }
            com.niming.weipa.c.a.e(context, cover, imageView);
            Context context2 = this.context;
            T data3 = this.data;
            Intrinsics.checkExpressionValueIsNotNull(data3, "data");
            VideoInfo2.UserBean user = ((VideoInfo2) data3).getUser();
            Intrinsics.checkExpressionValueIsNotNull(user, "data.user");
            String avatar = user.getAvatar();
            ImageView imageView2 = this.q0;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivAvatar");
            }
            com.niming.weipa.c.a.a(context2, avatar, imageView2);
            TextView textView = this.p0;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvVideoDescription");
            }
            T data4 = this.data;
            Intrinsics.checkExpressionValueIsNotNull(data4, "data");
            textView.setText(((VideoInfo2) data4).getTitle());
            TextView textView2 = this.r0;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvUserName");
            }
            T data5 = this.data;
            Intrinsics.checkExpressionValueIsNotNull(data5, "data");
            VideoInfo2.UserBean user2 = ((VideoInfo2) data5).getUser();
            Intrinsics.checkExpressionValueIsNotNull(user2, "data.user");
            textView2.setText(user2.getNick());
            TextView textView3 = this.s0;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvLikeNum");
            }
            T data6 = this.data;
            Intrinsics.checkExpressionValueIsNotNull(data6, "data");
            textView3.setText(NumericFormatUtils.a(String.valueOf(((VideoInfo2) data6).getLike())));
        }
    }
}
