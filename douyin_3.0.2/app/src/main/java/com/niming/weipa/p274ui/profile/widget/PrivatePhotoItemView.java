package com.niming.weipa.p274ui.profile.widget;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.lili.dwalulu.R;
import com.niming.framework.base.BaseAdapterView;
import com.niming.weipa.model.PhotosListModel;
import com.niming.weipa.p270b.ImageLoaderUtils;
import com.niming.weipa.utils.NumericFormatUtils;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.JvmPlatformAnnotations;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: PrivatePhotoItemView.kt */
@Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0016\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\u0002\u0010\u0005J\b\u0010\u0019\u001a\u00020\u001aH\u0014J\b\u0010\u001b\u001a\u00020\u001cH\u0014J\u0010\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u001fH\u0016J\b\u0010 \u001a\u00020\u001cH\u0014R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\r\u001a\u00020\u0007X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\t\"\u0004\b\u000f\u0010\u000bR\u001a\u0010\u0010\u001a\u00020\u0011X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0016\u001a\u00020\u0011X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0013\"\u0004\b\u0018\u0010\u0015¨\u0006!"}, m3936d2 = {"Lcom/niming/weipa/ui/profile/widget/PrivatePhotoItemView;", "Lcom/niming/framework/base/BaseAdapterView;", "Lcom/niming/weipa/model/PhotosListModel;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "ivAvatar", "Landroid/widget/ImageView;", "getIvAvatar", "()Landroid/widget/ImageView;", "setIvAvatar", "(Landroid/widget/ImageView;)V", "ivCover", "ivLike", "getIvLike", "setIvLike", "tvLikeNum", "Landroid/widget/TextView;", "getTvLikeNum", "()Landroid/widget/TextView;", "setTvLikeNum", "(Landroid/widget/TextView;)V", "tvVideoTitle", "getTvVideoTitle", "setTvVideoTitle", "getViewRes", "", "initView", "", "onClick", "v", "Landroid/view/View;", "update", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.profile.widget.PrivatePhotoItemView */
/* loaded from: classes2.dex */
public class PrivatePhotoItemView extends BaseAdapterView<PhotosListModel> {
    @NotNull

    /* renamed from: a */
    public ImageView f28443a;
    @NotNull

    /* renamed from: b */
    public ImageView f28444b;
    @JvmPlatformAnnotations
    @Nullable

    /* renamed from: c */
    public ImageView f28445c;
    @NotNull

    /* renamed from: d */
    public TextView f28446d;
    @NotNull

    /* renamed from: e */
    public TextView f28447e;

    /* renamed from: f */
    private HashMap f28448f;

    /* renamed from: a */
    public View m7152a(int i) {
        if (this.f28448f == null) {
            this.f28448f = new HashMap();
        }
        View view = (View) this.f28448f.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.f28448f.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* renamed from: a */
    public void m7153a() {
        HashMap hashMap = this.f28448f;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.niming.framework.base.BaseView
    protected int getViewRes() {
        return R.layout.view_item_short_video;
    }

    @Override // com.niming.framework.base.BaseView, android.view.View.OnClickListener
    public void onClick(@NotNull View v) {
        Intrinsics.checkParameterIsNotNull(v, "v");
    }

    public PrivatePhotoItemView(@Nullable Context context) {
        super(context);
    }

    @NotNull
    public final ImageView getIvLike() {
        ImageView imageView = this.f28443a;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivLike");
        }
        return imageView;
    }

    public final void setIvLike(@NotNull ImageView imageView) {
        Intrinsics.checkParameterIsNotNull(imageView, "<set-?>");
        this.f28443a = imageView;
    }

    @NotNull
    public final ImageView getIvAvatar() {
        ImageView imageView = this.f28444b;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivAvatar");
        }
        return imageView;
    }

    public final void setIvAvatar(@NotNull ImageView imageView) {
        Intrinsics.checkParameterIsNotNull(imageView, "<set-?>");
        this.f28444b = imageView;
    }

    @NotNull
    public final TextView getTvLikeNum() {
        TextView textView = this.f28446d;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvLikeNum");
        }
        return textView;
    }

    public final void setTvLikeNum(@NotNull TextView textView) {
        Intrinsics.checkParameterIsNotNull(textView, "<set-?>");
        this.f28446d = textView;
    }

    @NotNull
    public final TextView getTvVideoTitle() {
        TextView textView = this.f28447e;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvVideoTitle");
        }
        return textView;
    }

    public final void setTvVideoTitle(@NotNull TextView textView) {
        Intrinsics.checkParameterIsNotNull(textView, "<set-?>");
        this.f28447e = textView;
    }

    @Override // com.niming.framework.base.BaseView
    protected void initView() {
        this.f28445c = (ImageView) findViewById(R.id.iv_cover);
        View findViewById = findViewById(R.id.ivAvatar);
        Intrinsics.checkExpressionValueIsNotNull(findViewById, "findViewById(R.id.ivAvatar)");
        this.f28444b = (ImageView) findViewById;
        View findViewById2 = findViewById(R.id.tv_like_num);
        Intrinsics.checkExpressionValueIsNotNull(findViewById2, "findViewById(R.id.tv_like_num)");
        this.f28446d = (TextView) findViewById2;
        View findViewById3 = findViewById(R.id.tvVideoTitle);
        Intrinsics.checkExpressionValueIsNotNull(findViewById3, "findViewById(R.id.tvVideoTitle)");
        this.f28447e = (TextView) findViewById3;
        View findViewById4 = findViewById(R.id.iv_like);
        Intrinsics.checkExpressionValueIsNotNull(findViewById4, "findViewById(R.id.iv_like)");
        this.f28443a = (ImageView) findViewById4;
        ImageView imageView = this.f28444b;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivAvatar");
        }
        imageView.setVisibility(8);
    }

    @Override // com.niming.framework.base.BaseView
    protected void update() {
        int i;
        Context context = this.context;
        Intrinsics.checkExpressionValueIsNotNull(context, "context");
        Context applicationContext = context.getApplicationContext();
        PhotosListModel photosListModel = (PhotosListModel) this.data;
        ImageLoaderUtils.m9143f(applicationContext, photosListModel != null ? photosListModel.getCover() : null, this.f28445c);
        TextView textView = this.f28446d;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvLikeNum");
        }
        StringBuilder sb = new StringBuilder();
        T t = this.data;
        if (t == 0) {
            Intrinsics.throwNpe();
        }
        int i2 = 0;
        if (((PhotosListModel) t).getLike_count() < 0) {
            i = 0;
        } else {
            T t2 = this.data;
            if (t2 == 0) {
                Intrinsics.throwNpe();
            }
            i = ((PhotosListModel) t2).getLike_count();
        }
        sb.append(String.valueOf(i));
        sb.append("");
        textView.setText(NumericFormatUtils.m6498a(sb.toString()));
        TextView textView2 = this.f28446d;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvLikeNum");
        }
        StringBuilder sb2 = new StringBuilder();
        T t3 = this.data;
        if (t3 == 0) {
            Intrinsics.throwNpe();
        }
        if (((PhotosListModel) t3).getLike_count() >= 0) {
            T t4 = this.data;
            if (t4 == 0) {
                Intrinsics.throwNpe();
            }
            i2 = ((PhotosListModel) t4).getLike_count();
        }
        sb2.append(String.valueOf(i2));
        sb2.append("");
        textView2.setText(NumericFormatUtils.m6498a(sb2.toString()));
        TextView textView3 = this.f28447e;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvVideoTitle");
        }
        T t5 = this.data;
        if (t5 == 0) {
            Intrinsics.throwNpe();
        }
        textView3.setText(((PhotosListModel) t5).getSource_title());
    }
}
