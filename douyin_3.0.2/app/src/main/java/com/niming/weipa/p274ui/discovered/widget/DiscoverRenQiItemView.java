package com.niming.weipa.p274ui.discovered.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.lili.dwalulu.R;
import com.niming.framework.base.BaseAdapterView;
import com.niming.framework.image.GlideApp;
import com.niming.framework.image.GlideRequest;
import com.niming.weipa.model.VideoInfo;
import com.niming.weipa.model.VideoUserData;
import com.niming.weipa.p270b.ImageLoaderUtils;
import com.niming.weipa.p274ui.discovered.DiscoveredRenQiDetailActivity;
import com.niming.weipa.p274ui.discovered.model.DiscoverRankItem;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: DiscoverRenQiItemView.kt */
@Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B%\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\b\u0010\u001f\u001a\u00020\bH\u0014J\b\u0010 \u001a\u00020!H\u0014J\u0012\u0010\"\u001a\u00020!2\b\u0010#\u001a\u0004\u0018\u00010$H\u0016J\b\u0010%\u001a\u00020!H\u0014R\u001a\u0010\n\u001a\u00020\u000bX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u000bX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\r\"\u0004\b\u0012\u0010\u000fR\u001a\u0010\u0013\u001a\u00020\u0014X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0019\u001a\u00020\u0014X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0016\"\u0004\b\u001b\u0010\u0018R\u001a\u0010\u001c\u001a\u00020\u0014X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0016\"\u0004\b\u001e\u0010\u0018¨\u0006&"}, m3936d2 = {"Lcom/niming/weipa/ui/discovered/widget/DiscoverRenQiItemView;", "Lcom/niming/framework/base/BaseAdapterView;", "Lcom/niming/weipa/ui/discovered/model/DiscoverRankItem;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "ivIcon", "Landroid/widget/ImageView;", "getIvIcon", "()Landroid/widget/ImageView;", "setIvIcon", "(Landroid/widget/ImageView;)V", "ivRenQiBg", "getIvRenQiBg", "setIvRenQiBg", "tvNickname", "Landroid/widget/TextView;", "getTvNickname", "()Landroid/widget/TextView;", "setTvNickname", "(Landroid/widget/TextView;)V", "tvNum", "getTvNum", "setTvNum", "tvRenQiTitle", "getTvRenQiTitle", "setTvRenQiTitle", "getViewRes", "initView", "", "onClick", "v", "Landroid/view/View;", "update", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.discovered.widget.DiscoverRenQiItemView */
/* loaded from: classes2.dex */
public final class DiscoverRenQiItemView extends BaseAdapterView<DiscoverRankItem> {
    @NotNull

    /* renamed from: a */
    public ImageView f27186a;
    @NotNull

    /* renamed from: b */
    public TextView f27187b;
    @NotNull

    /* renamed from: c */
    public TextView f27188c;
    @NotNull

    /* renamed from: d */
    public TextView f27189d;
    @NotNull

    /* renamed from: e */
    public ImageView f27190e;

    /* renamed from: f */
    private HashMap f27191f;

    @JvmOverloads
    public DiscoverRenQiItemView(@NotNull Context context) {
        this(context, null, 0, 6, null);
    }

    @JvmOverloads
    public DiscoverRenQiItemView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
    }

    /* renamed from: a */
    public View m8671a(int i) {
        if (this.f27191f == null) {
            this.f27191f = new HashMap();
        }
        View view = (View) this.f27191f.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.f27191f.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* renamed from: a */
    public void m8672a() {
        HashMap hashMap = this.f27191f;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.niming.framework.base.BaseView
    protected int getViewRes() {
        return R.layout.layout_discover_renqi_item_view;
    }

    @JvmOverloads
    public /* synthetic */ DiscoverRenQiItemView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public DiscoverRenQiItemView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkParameterIsNotNull(context, "context");
    }

    @NotNull
    public final ImageView getIvRenQiBg() {
        ImageView imageView = this.f27186a;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivRenQiBg");
        }
        return imageView;
    }

    public final void setIvRenQiBg(@NotNull ImageView imageView) {
        Intrinsics.checkParameterIsNotNull(imageView, "<set-?>");
        this.f27186a = imageView;
    }

    @NotNull
    public final TextView getTvRenQiTitle() {
        TextView textView = this.f27187b;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvRenQiTitle");
        }
        return textView;
    }

    public final void setTvRenQiTitle(@NotNull TextView textView) {
        Intrinsics.checkParameterIsNotNull(textView, "<set-?>");
        this.f27187b = textView;
    }

    @NotNull
    public final TextView getTvNickname() {
        TextView textView = this.f27188c;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvNickname");
        }
        return textView;
    }

    public final void setTvNickname(@NotNull TextView textView) {
        Intrinsics.checkParameterIsNotNull(textView, "<set-?>");
        this.f27188c = textView;
    }

    @NotNull
    public final TextView getTvNum() {
        TextView textView = this.f27189d;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvNum");
        }
        return textView;
    }

    public final void setTvNum(@NotNull TextView textView) {
        Intrinsics.checkParameterIsNotNull(textView, "<set-?>");
        this.f27189d = textView;
    }

    @NotNull
    public final ImageView getIvIcon() {
        ImageView imageView = this.f27190e;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivIcon");
        }
        return imageView;
    }

    public final void setIvIcon(@NotNull ImageView imageView) {
        Intrinsics.checkParameterIsNotNull(imageView, "<set-?>");
        this.f27190e = imageView;
    }

    @Override // com.niming.framework.base.BaseView
    protected void initView() {
        View findViewById = findViewById(R.id.ivRenQiBg);
        Intrinsics.checkExpressionValueIsNotNull(findViewById, "findViewById(R.id.ivRenQiBg)");
        this.f27186a = (ImageView) findViewById;
        View findViewById2 = findViewById(R.id.tvRenQiTitle);
        Intrinsics.checkExpressionValueIsNotNull(findViewById2, "findViewById(R.id.tvRenQiTitle)");
        this.f27187b = (TextView) findViewById2;
        View findViewById3 = findViewById(R.id.ivIcon);
        Intrinsics.checkExpressionValueIsNotNull(findViewById3, "findViewById(R.id.ivIcon)");
        this.f27190e = (ImageView) findViewById3;
        View findViewById4 = findViewById(R.id.tvNickname);
        Intrinsics.checkExpressionValueIsNotNull(findViewById4, "findViewById(R.id.tvNickname)");
        this.f27188c = (TextView) findViewById4;
        View findViewById5 = findViewById(R.id.tvNum);
        Intrinsics.checkExpressionValueIsNotNull(findViewById5, "findViewById(R.id.tvNum)");
        this.f27189d = (TextView) findViewById5;
        setOnClickListener(this);
    }

    @Override // com.niming.framework.base.BaseView
    protected void update() {
        if (this.data != 0) {
            T data = this.data;
            Intrinsics.checkExpressionValueIsNotNull(data, "data");
            if (((DiscoverRankItem) data).getVideo_model() != null) {
                Context context = this.context;
                T data2 = this.data;
                Intrinsics.checkExpressionValueIsNotNull(data2, "data");
                VideoInfo video_model = ((DiscoverRankItem) data2).getVideo_model();
                Intrinsics.checkExpressionValueIsNotNull(video_model, "data.video_model");
                VideoUserData user = video_model.getUser();
                Intrinsics.checkExpressionValueIsNotNull(user, "data.video_model.user");
                String cover_path = user.getCover_path();
                ImageView imageView = this.f27190e;
                if (imageView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ivIcon");
                }
                T data3 = this.data;
                Intrinsics.checkExpressionValueIsNotNull(data3, "data");
                VideoInfo video_model2 = ((DiscoverRankItem) data3).getVideo_model();
                Intrinsics.checkExpressionValueIsNotNull(video_model2, "data.video_model");
                VideoUserData user2 = video_model2.getUser();
                Intrinsics.checkExpressionValueIsNotNull(user2, "data.video_model.user");
                ImageLoaderUtils.m9155a(context, cover_path, imageView, String.valueOf(user2.getId()));
                TextView textView = this.f27188c;
                if (textView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvNickname");
                }
                T data4 = this.data;
                Intrinsics.checkExpressionValueIsNotNull(data4, "data");
                VideoInfo video_model3 = ((DiscoverRankItem) data4).getVideo_model();
                Intrinsics.checkExpressionValueIsNotNull(video_model3, "data.video_model");
                VideoUserData user3 = video_model3.getUser();
                Intrinsics.checkExpressionValueIsNotNull(user3, "data.video_model.user");
                textView.setText(user3.getNikename());
                TextView textView2 = this.f27189d;
                if (textView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvNum");
                }
                StringBuilder sb = new StringBuilder();
                sb.append("TOP.");
                T data5 = this.data;
                Intrinsics.checkExpressionValueIsNotNull(data5, "data");
                sb.append(String.valueOf(((DiscoverRankItem) data5).getTop()));
                textView2.setText(sb.toString());
                T data6 = this.data;
                Intrinsics.checkExpressionValueIsNotNull(data6, "data");
                String type = ((DiscoverRankItem) data6).getType();
                if (type != null) {
                    int hashCode = type.hashCode();
                    if (hashCode != -2018226281) {
                        if (hashCode != 3645428) {
                            if (hashCode == 104080000 && type.equals(DiscoverRankItem.month)) {
                                TextView textView3 = this.f27187b;
                                if (textView3 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("tvRenQiTitle");
                                }
                                textView3.setText("本月最热视频");
                                GlideRequest<Drawable> g = GlideApp.m9644c(this.context).mo9427b(Integer.valueOf((int) R.drawable.shape_renqi_blue)).mo9563a((int) R.drawable.shape_renqi_blue);
                                ImageView imageView2 = this.f27186a;
                                if (imageView2 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("ivRenQiBg");
                                }
                                g.m25366a(imageView2);
                            }
                        } else if (type.equals(DiscoverRankItem.week)) {
                            TextView textView4 = this.f27187b;
                            if (textView4 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("tvRenQiTitle");
                            }
                            textView4.setText("本周最热视频");
                            GlideRequest<Drawable> g2 = GlideApp.m9644c(this.context).mo9427b(Integer.valueOf((int) R.drawable.shape_renqi_red)).mo9563a((int) R.drawable.shape_renqi_red);
                            ImageView imageView3 = this.f27186a;
                            if (imageView3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("ivRenQiBg");
                            }
                            g2.m25366a(imageView3);
                        }
                    } else if (type.equals(DiscoverRankItem.lastMonth)) {
                        TextView textView5 = this.f27187b;
                        if (textView5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("tvRenQiTitle");
                        }
                        textView5.setText("上月最热视频");
                        GlideRequest<Drawable> g3 = GlideApp.m9644c(this.context).mo9427b(Integer.valueOf((int) R.drawable.shape_renqi_pink)).mo9563a((int) R.drawable.shape_renqi_pink);
                        ImageView imageView4 = this.f27186a;
                        if (imageView4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("ivRenQiBg");
                        }
                        g3.m25366a(imageView4);
                    }
                }
            }
        }
    }

    @Override // com.niming.framework.base.BaseView, android.view.View.OnClickListener
    public void onClick(@Nullable View view) {
        super.onClick(view);
        DiscoveredRenQiDetailActivity.C4876a aVar = DiscoveredRenQiDetailActivity.f27129g;
        Context context = this.context;
        Intrinsics.checkExpressionValueIsNotNull(context, "context");
        T data = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data, "data");
        String type = ((DiscoverRankItem) data).getType();
        Intrinsics.checkExpressionValueIsNotNull(type, "data.type");
        T data2 = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data2, "data");
        String title_background_img = ((DiscoverRankItem) data2).getTitle_background_img();
        Intrinsics.checkExpressionValueIsNotNull(title_background_img, "data.title_background_img");
        aVar.m8710a(context, type, title_background_img);
    }
}
