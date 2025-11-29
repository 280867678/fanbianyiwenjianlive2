package com.niming.weipa.p298ui.discovered.widget;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.niming.framework.base.BaseAdapterView;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.p294b.ImageLoaderUtils;
import com.niming.weipa.utils.NumericFormatUtils;
import com.wechat.gogogo_0423.R;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: DiscoverSortOtherTypeViewItem.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 !2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002!\"B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\b\u0010\u0019\u001a\u00020\u001aH\u0014J\b\u0010\u001b\u001a\u00020\u001cH\u0014J\u0010\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u001fH\u0016J\b\u0010 \u001a\u00020\u001cH\u0014R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\u00020\u0007X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\t\"\u0004\b\u000e\u0010\u000bR\u000e\u0010\u000f\u001a\u00020\u0010X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0010X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0010X\u0082.¢\u0006\u0002\n\u0000R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006#"}, m3940d2 = {"Lcom/niming/weipa/ui/discovered/widget/DiscoverSortOtherTypeViewItem;", "Lcom/niming/framework/base/BaseAdapterView;", "Lcom/niming/weipa/model/VideoInfo2;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "ivAvatar", "Landroid/widget/ImageView;", "getIvAvatar", "()Landroid/widget/ImageView;", "setIvAvatar", "(Landroid/widget/ImageView;)V", "ivSortBg", "getIvSortBg", "setIvSortBg", "tvLikeNum", "Landroid/widget/TextView;", "tvUserName", "tvVideoDescription", "videoItemViewListener", "Lcom/niming/weipa/ui/discovered/widget/DiscoverSortOtherTypeViewItem$VideoItemViewListener;", "getVideoItemViewListener", "()Lcom/niming/weipa/ui/discovered/widget/DiscoverSortOtherTypeViewItem$VideoItemViewListener;", "setVideoItemViewListener", "(Lcom/niming/weipa/ui/discovered/widget/DiscoverSortOtherTypeViewItem$VideoItemViewListener;)V", "getViewRes", "", "initView", "", "onClick", "v", "Landroid/view/View;", "update", "Companion", "VideoItemViewListener", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.discovered.widget.DiscoverSortOtherTypeViewItem */
/* loaded from: classes2.dex */
public final class DiscoverSortOtherTypeViewItem extends BaseAdapterView<VideoInfo2> {

    /* renamed from: c */
    public static final C5346a f29532c = new C5346a(null);
    @NotNull

    /* renamed from: a */
    public ImageView f29533a;
    @NotNull

    /* renamed from: b */
    public ImageView f29534b;

    /* renamed from: d */
    private TextView f29535d;

    /* renamed from: e */
    private TextView f29536e;

    /* renamed from: f */
    private TextView f29537f;
    @Nullable

    /* renamed from: g */
    private AbstractC5347b f29538g;

    /* renamed from: h */
    private HashMap f29539h;

    /* compiled from: DiscoverSortOtherTypeViewItem.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&¨\u0006\u0006"}, m3940d2 = {"Lcom/niming/weipa/ui/discovered/widget/DiscoverSortOtherTypeViewItem$VideoItemViewListener;", "", "clickCell", "", "data", "Lcom/niming/weipa/model/VideoInfo2;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.discovered.widget.DiscoverSortOtherTypeViewItem$b */
    /* loaded from: classes2.dex */
    public interface AbstractC5347b {
        /* renamed from: a */
        void mo10877a(@Nullable VideoInfo2 videoInfo2);
    }

    /* renamed from: a */
    public View m10879a(int i) {
        if (this.f29539h == null) {
            this.f29539h = new HashMap();
        }
        View view = (View) this.f29539h.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.f29539h.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* renamed from: a */
    public void m10880a() {
        HashMap hashMap = this.f29539h;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.niming.framework.base.BaseView
    protected int getViewRes() {
        return R.layout.layout_discover_sort_other_item_view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiscoverSortOtherTypeViewItem(@NotNull Context context) {
        super(context);
        Intrinsics.checkParameterIsNotNull(context, "context");
    }

    @NotNull
    public final ImageView getIvSortBg() {
        ImageView imageView = this.f29533a;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivSortBg");
        }
        return imageView;
    }

    public final void setIvSortBg(@NotNull ImageView imageView) {
        Intrinsics.checkParameterIsNotNull(imageView, "<set-?>");
        this.f29533a = imageView;
    }

    @NotNull
    public final ImageView getIvAvatar() {
        ImageView imageView = this.f29534b;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivAvatar");
        }
        return imageView;
    }

    public final void setIvAvatar(@NotNull ImageView imageView) {
        Intrinsics.checkParameterIsNotNull(imageView, "<set-?>");
        this.f29534b = imageView;
    }

    @Override // com.niming.framework.base.BaseView
    protected void initView() {
        View findViewById = findViewById(R.id.ivSortBg);
        Intrinsics.checkExpressionValueIsNotNull(findViewById, "findViewById(R.id.ivSortBg)");
        this.f29533a = (ImageView) findViewById;
        View findViewById2 = findViewById(R.id.tvVideoDescription);
        Intrinsics.checkExpressionValueIsNotNull(findViewById2, "findViewById(R.id.tvVideoDescription)");
        this.f29535d = (TextView) findViewById2;
        View findViewById3 = findViewById(R.id.ivAvatar);
        Intrinsics.checkExpressionValueIsNotNull(findViewById3, "findViewById(R.id.ivAvatar)");
        this.f29534b = (ImageView) findViewById3;
        View findViewById4 = findViewById(R.id.tvUserName);
        Intrinsics.checkExpressionValueIsNotNull(findViewById4, "findViewById(R.id.tvUserName)");
        this.f29536e = (TextView) findViewById4;
        View findViewById5 = findViewById(R.id.tvLikeNum);
        Intrinsics.checkExpressionValueIsNotNull(findViewById5, "findViewById(R.id.tvLikeNum)");
        this.f29537f = (TextView) findViewById5;
        setOnClickListener(this);
    }

    @Override // com.niming.framework.base.BaseView, android.view.View.OnClickListener
    public void onClick(@NotNull View v) {
        Intrinsics.checkParameterIsNotNull(v, "v");
        super.onClick(v);
        AbstractC5347b bVar = this.f29538g;
        if (bVar != null) {
            bVar.mo10877a((VideoInfo2) this.data);
        }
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
            ImageView imageView = this.f29533a;
            if (imageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivSortBg");
            }
            ImageLoaderUtils.m11497g(context, cover, imageView);
            Context context2 = this.context;
            T data3 = this.data;
            Intrinsics.checkExpressionValueIsNotNull(data3, "data");
            VideoInfo2.UserBean user = ((VideoInfo2) data3).getUser();
            Intrinsics.checkExpressionValueIsNotNull(user, "data.user");
            String avatar = user.getAvatar();
            ImageView imageView2 = this.f29534b;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivAvatar");
            }
            ImageLoaderUtils.m11498f(context2, avatar, imageView2);
            TextView textView = this.f29535d;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvVideoDescription");
            }
            T data4 = this.data;
            Intrinsics.checkExpressionValueIsNotNull(data4, "data");
            textView.setText(((VideoInfo2) data4).getTitle());
            TextView textView2 = this.f29536e;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvUserName");
            }
            T data5 = this.data;
            Intrinsics.checkExpressionValueIsNotNull(data5, "data");
            VideoInfo2.UserBean user2 = ((VideoInfo2) data5).getUser();
            Intrinsics.checkExpressionValueIsNotNull(user2, "data.user");
            textView2.setText(user2.getNick());
            TextView textView3 = this.f29537f;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvLikeNum");
            }
            T data6 = this.data;
            Intrinsics.checkExpressionValueIsNotNull(data6, "data");
            textView3.setText(NumericFormatUtils.m6673a(String.valueOf(((VideoInfo2) data6).getLike())));
        }
    }

    @Nullable
    public final AbstractC5347b getVideoItemViewListener() {
        return this.f29538g;
    }

    public final void setVideoItemViewListener(@Nullable AbstractC5347b bVar) {
        this.f29538g = bVar;
    }

    /* compiled from: DiscoverSortOtherTypeViewItem.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b¨\u0006\t"}, m3940d2 = {"Lcom/niming/weipa/ui/discovered/widget/DiscoverSortOtherTypeViewItem$Companion;", "", "()V", "setVideoItemViewListener", "", "discoverSortOtherTypeViewItem", "Lcom/niming/weipa/ui/discovered/widget/DiscoverSortOtherTypeViewItem;", "videoItemViewListener", "Lcom/niming/weipa/ui/discovered/widget/DiscoverSortOtherTypeViewItem$VideoItemViewListener;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.discovered.widget.DiscoverSortOtherTypeViewItem$a */
    /* loaded from: classes2.dex */
    public static final class C5346a {
        private C5346a() {
        }

        public /* synthetic */ C5346a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final void m10878a(@NotNull DiscoverSortOtherTypeViewItem discoverSortOtherTypeViewItem, @Nullable AbstractC5347b bVar) {
            Intrinsics.checkParameterIsNotNull(discoverSortOtherTypeViewItem, "discoverSortOtherTypeViewItem");
            discoverSortOtherTypeViewItem.setVideoItemViewListener(bVar);
        }
    }
}
