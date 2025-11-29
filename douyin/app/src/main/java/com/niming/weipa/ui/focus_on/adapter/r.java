package com.niming.weipa.ui.focus_on.adapter;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import cc.shinichi.library.view.photoview.PhotoView;
import com.blankj.utilcode.util.LogUtils;
import com.bumptech.glide.h;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.request.f;
import com.bumptech.glide.request.k.p;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.lxj.xpopup.b;
import com.lxj.xpopup.core.ImageViewerPopupView;
import com.lxj.xpopup.d.k;
import com.niming.framework.net.Result;
import com.niming.weipa.utils.j;
import com.wechat.zeroone_twenty_five_0125.R;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: LouFengDetailAdapter.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u001d\u0012\u0016\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005¢\u0006\u0002\u0010\u0006J\u000e\u0010\u0007\u001a\u00020\u00102\u0006\u0010\u0007\u001a\u00020\bJ \u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0016J\u001e\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u0004J\b\u0010\u001c\u001a\u00020\u0015H\u0016J\u0018\u0010\u001d\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\u0018\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010\u0016\u001a\u00020\u0017H\u0016J.\u0010!\u001a\u00020\u00102\u0006\u0010\"\u001a\u00020#2\u0006\u0010\u0014\u001a\u00020\u00152\u0016\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005J\u001e\u0010$\u001a\u00020\u00102\u0006\u0010\"\u001a\u00020#2\u0006\u0010%\u001a\u00020\u00042\u0006\u0010&\u001a\u00020'R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR*\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0006¨\u0006("}, d2 = {"Lcom/niming/weipa/ui/focus_on/adapter/LouFengDetailAdapter;", "Landroidx/viewpager/widget/PagerAdapter;", "dataList", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "(Ljava/util/ArrayList;)V", "clickAble", "", "getClickAble", "()Z", "setClickAble", "(Z)V", "getDataList", "()Ljava/util/ArrayList;", "setDataList", "", "destroyItem", "container", "Landroid/view/ViewGroup;", "position", "", "object", "", "errorImages", "image_model", "image_id", "image_ceb", "getCount", "instantiateItem", "isViewFromObject", "view", "Landroid/view/View;", "itemClick", "context", "Landroid/content/Context;", "loadImage", "url", "imageview", "Landroid/widget/ImageView;", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public final class r extends androidx.viewpager.widget.a {
    private boolean e = true;
    @NotNull
    private ArrayList<String> f;

    /* compiled from: LouFengDetailAdapter.kt */
    /* loaded from: classes2.dex */
    public static final class a extends com.niming.weipa.e.a {
        a() {
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            result.isOk();
        }
    }

    /* compiled from: LouFengDetailAdapter.kt */
    /* loaded from: classes2.dex */
    static final class b implements View.OnClickListener {
        final /* synthetic */ ViewGroup p0;
        final /* synthetic */ int q0;

        b(ViewGroup viewGroup, int i) {
            this.p0 = viewGroup;
            this.q0 = i;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            boolean endsWith$default;
            if (r.this.d()) {
                ArrayList<String> a2 = j.a(new String[0]);
                ArrayList a3 = j.a(new String[0]);
                for (String str : r.this.e()) {
                    endsWith$default = StringsKt__StringsJVMKt.endsWith$default(str, ".m3u8", false, 2, null);
                    if (!endsWith$default) {
                        a2.add(str);
                    } else {
                        a3.add(str);
                    }
                }
                r rVar = r.this;
                Context context = this.p0.getContext();
                Intrinsics.checkExpressionValueIsNotNull(context, "container.context");
                rVar.a(context, this.q0 - a3.size(), a2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LouFengDetailAdapter.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\n¢\u0006\u0002\b\t"}, d2 = {"<anonymous>", "", "curentPosition", "", FirebaseAnalytics.b.Y, "uri", "", "imageView", "Landroid/widget/ImageView;", "loadImage"}, k = 3, mv = {1, 1, 15})
    /* loaded from: classes2.dex */
    public static final class c implements k {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Ref.ObjectRef f8613a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Context f8614b;

        /* compiled from: LouFengDetailAdapter.kt */
        /* loaded from: classes2.dex */
        public static final class a implements cc.shinichi.library.a.e.a.a {
            a() {
            }

            @Override // cc.shinichi.library.a.e.a.a
            public void a(@Nullable String str, boolean z, int i, long j, long j2) {
                ((ImageViewerPopupView) c.this.f8613a.element).h(false);
            }
        }

        c(Ref.ObjectRef objectRef, Context context) {
            this.f8613a = objectRef;
            this.f8614b = context;
        }

        @Override // com.lxj.xpopup.d.k
        public final void a(int i, int i2, @NotNull Object uri, @NotNull ImageView imageView) {
            Intrinsics.checkParameterIsNotNull(uri, "uri");
            Intrinsics.checkParameterIsNotNull(imageView, "imageView");
            cc.shinichi.library.a.e.a.b.a(uri.toString(), new a());
            com.niming.framework.image.a.c(this.f8614b).a(uri.toString()).e((int) R.drawable.icon_img_placeholder).a(com.bumptech.glide.load.engine.j.f3828a).h().a(imageView);
        }
    }

    /* compiled from: LouFengDetailAdapter.kt */
    /* loaded from: classes2.dex */
    public static final class d implements f<Drawable> {
        d() {
        }

        public boolean a(@Nullable Drawable drawable, @Nullable Object obj, @Nullable p<Drawable> pVar, @Nullable DataSource dataSource, boolean z) {
            return false;
        }

        @Override // com.bumptech.glide.request.f
        public boolean a(@Nullable GlideException glideException, @Nullable Object obj, @Nullable p<Drawable> pVar, boolean z) {
            LogUtils.b("e = " + String.valueOf(glideException));
            StringsKt__StringsKt.contains$default((CharSequence) String.valueOf(glideException), (CharSequence) "setDataSourceCallback failed: status = 0x80000000", false, 2, (Object) null);
            return false;
        }
    }

    public r(@NotNull ArrayList<String> dataList) {
        Intrinsics.checkParameterIsNotNull(dataList, "dataList");
        this.f = dataList;
    }

    public final void a(@NotNull ArrayList<String> arrayList) {
        Intrinsics.checkParameterIsNotNull(arrayList, "<set-?>");
        this.f = arrayList;
    }

    public final void b(boolean z) {
        this.e = z;
    }

    public final boolean d() {
        return this.e;
    }

    @NotNull
    public final ArrayList<String> e() {
        return this.f;
    }

    @Override // androidx.viewpager.widget.a
    public boolean a(@NotNull View view, @NotNull Object object) {
        Intrinsics.checkParameterIsNotNull(view, "view");
        Intrinsics.checkParameterIsNotNull(object, "object");
        return Intrinsics.areEqual(view, object);
    }

    @Override // androidx.viewpager.widget.a
    public int a() {
        return this.f.size();
    }

    public final void a(boolean z) {
        this.e = z;
    }

    @Override // androidx.viewpager.widget.a
    @NotNull
    public Object a(@NotNull ViewGroup container, int i) {
        boolean endsWith$default;
        PhotoView photoView;
        String str;
        boolean endsWith$default2;
        boolean endsWith$default3;
        Intrinsics.checkParameterIsNotNull(container, "container");
        String str2 = this.f.get(i);
        Intrinsics.checkExpressionValueIsNotNull(str2, "dataList[position]");
        String str3 = str2;
        endsWith$default = StringsKt__StringsJVMKt.endsWith$default(str3, ".m3u8", false, 2, null);
        if (!endsWith$default) {
            endsWith$default2 = StringsKt__StringsJVMKt.endsWith$default(str3, ".mp4", false, 2, null);
            if (!endsWith$default2) {
                endsWith$default3 = StringsKt__StringsJVMKt.endsWith$default(str3, ".ceb", false, 2, null);
                if (endsWith$default3) {
                    PhotoView photoView2 = new PhotoView(container.getContext());
                    Context context = container.getContext();
                    Intrinsics.checkExpressionValueIsNotNull(context, "container.context");
                    String str4 = this.f.get(i);
                    Intrinsics.checkExpressionValueIsNotNull(str4, "dataList[position]");
                    a(context, str4, photoView2);
                    com.niming.weipa.c.a.d(container.getContext(), this.f.get(i), photoView2);
                    photoView2.setOnClickListener(new b(container, i));
                    photoView = photoView2;
                    container.addView(photoView);
                    return photoView;
                }
            }
        }
        Context context2 = container.getContext();
        Intrinsics.checkExpressionValueIsNotNull(context2, "container.context");
        LouFengVideoView louFengVideoView = new LouFengVideoView(context2, null, 0, 6, null);
        if (this.f.size() > 1) {
            String str5 = this.f.get(1);
            Intrinsics.checkExpressionValueIsNotNull(str5, "dataList[1]");
            str = str5;
        } else {
            str = "";
        }
        louFengVideoView.a(str3, str);
        photoView = louFengVideoView;
        container.addView(photoView);
        return photoView;
    }

    @Override // androidx.viewpager.widget.a
    public void a(@NotNull ViewGroup container, int i, @NotNull Object object) {
        Intrinsics.checkParameterIsNotNull(container, "container");
        Intrinsics.checkParameterIsNotNull(object, "object");
        container.removeView((View) object);
    }

    /* JADX WARN: Type inference failed for: r5v1, types: [T, com.lxj.xpopup.core.ImageViewerPopupView] */
    public final void a(@NotNull Context context, int i, @NotNull ArrayList<String> dataList) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(dataList, "dataList");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = new b.a(context).a((ImageView) null, i, dataList);
        ((ImageViewerPopupView) objectRef.element).a(new c(objectRef, context));
        ((ImageViewerPopupView) objectRef.element).r();
    }

    public final void a(@NotNull Context context, @NotNull String url, @NotNull ImageView imageview) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(url, "url");
        Intrinsics.checkParameterIsNotNull(imageview, "imageview");
        com.niming.framework.image.a.c(context).a(url).e((int) R.drawable.icon_img_placeholder).a(com.bumptech.glide.load.engine.j.f3828a).a(new h[0]).b((int) R.drawable.icon_img_placeholder).b((f<Drawable>) new d()).a(imageview);
    }

    public final void a(@NotNull String image_model, @NotNull String image_id, @NotNull String image_ceb) {
        Intrinsics.checkParameterIsNotNull(image_model, "image_model");
        Intrinsics.checkParameterIsNotNull(image_id, "image_id");
        Intrinsics.checkParameterIsNotNull(image_ceb, "image_ceb");
        com.niming.weipa.e.c.b().b(image_model, image_id, image_ceb, new a());
    }
}
