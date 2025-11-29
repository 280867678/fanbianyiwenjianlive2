package com.niming.weipa.p298ui.focus_on.adapter;

import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.niming.weipa.p294b.ImageLoaderUtils;
import com.youth.banner.adapter.BannerAdapter;
import com.youth.banner.util.BannerUtils;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: BannerImageAdapter.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0018B\u001d\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ,\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0012H\u0016J\u001a\u0010\u0014\u001a\u00020\u00032\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0017\u001a\u00020\u0012H\u0016R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\f¨\u0006\u0019"}, m3940d2 = {"Lcom/niming/weipa/ui/focus_on/adapter/BannerImageAdapter;", "Lcom/youth/banner/adapter/BannerAdapter;", "", "Lcom/niming/weipa/ui/focus_on/adapter/BannerImageAdapter$ImageHolder;", "imageUrls", "", "bannerRound", "", "(Ljava/util/List;F)V", "getBannerRound", "()F", "setBannerRound", "(F)V", "onBindView", "", "holder", "data", "position", "", "size", "onCreateHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "ImageHolder", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.focus_on.adapter.c  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class BannerImageAdapter extends BannerAdapter<String, C5568a> {

    /* renamed from: a */
    private float f30089a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BannerImageAdapter(@NotNull List<String> imageUrls, float f) {
        super(imageUrls);
        Intrinsics.checkParameterIsNotNull(imageUrls, "imageUrls");
        this.f30089a = f;
    }

    public /* synthetic */ BannerImageAdapter(List list, float f, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, (i & 2) != 0 ? 10.0f : f);
    }

    /* renamed from: a */
    public final float m10116a() {
        return this.f30089a;
    }

    /* renamed from: a */
    public final void m10115a(float f) {
        this.f30089a = f;
    }

    @NotNull
    /* renamed from: a */
    public C5568a onCreateHolder(@Nullable ViewGroup viewGroup, int i) {
        if (viewGroup == null) {
            Intrinsics.throwNpe();
        }
        ImageView imageView = new ImageView(viewGroup.getContext());
        imageView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        if (Build.VERSION.SDK_INT >= 21) {
            float f = this.f30089a;
            if (f != 0.0f) {
                BannerUtils.setBannerRound(imageView, f);
            }
        }
        return new C5568a(imageView);
    }

    /* renamed from: a */
    public void onBindView(@Nullable C5568a aVar, @Nullable String str, int i, int i2) {
        if (aVar == null) {
            Intrinsics.throwNpe();
        }
        View view = aVar.itemView;
        Intrinsics.checkExpressionValueIsNotNull(view, "holder!!.itemView");
        ImageLoaderUtils.m11504c(view.getContext(), str, aVar.m10112a());
    }

    /* compiled from: BannerImageAdapter.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\u000b"}, m3940d2 = {"Lcom/niming/weipa/ui/focus_on/adapter/BannerImageAdapter$ImageHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "view", "Landroid/view/View;", "(Landroid/view/View;)V", "imageView", "Landroid/widget/ImageView;", "getImageView", "()Landroid/widget/ImageView;", "setImageView", "(Landroid/widget/ImageView;)V", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.adapter.c$a */
    /* loaded from: classes2.dex */
    public static final class C5568a extends RecyclerView.AbstractC0959t {
        @NotNull

        /* renamed from: a */
        private ImageView f30090a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5568a(@NotNull View view) {
            super(view);
            Intrinsics.checkParameterIsNotNull(view, "view");
            this.f30090a = (ImageView) view;
        }

        @NotNull
        /* renamed from: a */
        public final ImageView m10112a() {
            return this.f30090a;
        }

        /* renamed from: a */
        public final void m10111a(@NotNull ImageView imageView) {
            Intrinsics.checkParameterIsNotNull(imageView, "<set-?>");
            this.f30090a = imageView;
        }
    }
}
