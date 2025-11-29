package com.niming.weipa.p274ui.focus_on.adapter;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.viewpager.widget.PagerAdapter;
import cc.shinichi.library.p068a.p070b.p071a.OnProgressListener;
import cc.shinichi.library.p068a.p070b.p071a.ProgressManager;
import cc.shinichi.library.view.photoview.PhotoView;
import com.alipay.sdk.util.C1496j;
import com.blankj.utilcode.util.LogUtils;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.p148a.Target;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.lili.dwalulu.R;
import com.liulishuo.filedownloader.services.FileDownloadBroadcastHandler;
import com.lxj.xpopup.XPopup;
import com.lxj.xpopup.core.ImageViewerPopupView;
import com.lxj.xpopup.p252b.XPopupImageLoader;
import com.niming.framework.image.GlideApp;
import com.niming.framework.net.Result;
import com.niming.weipa.p270b.ImageLoaderUtils;
import com.niming.weipa.p272d.AbsHttpCallback;
import com.niming.weipa.p272d.HttpHelper2;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: LouFengDetailAdapter.kt */
@Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0016\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00030\u0005j\b\u0012\u0004\u0012\u00020\u0003`\u0006¢\u0006\u0002\u0010\u0007J \u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0016J\u001e\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u0003J\b\u0010\u001c\u001a\u00020\u0015H\u0016J\u0018\u0010\u001d\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\u0018\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!2\u0006\u0010\u0016\u001a\u00020\u0017H\u0016J\u0016\u0010\"\u001a\u00020\u00112\u0006\u0010#\u001a\u00020$2\u0006\u0010\u0014\u001a\u00020\u0015J&\u0010%\u001a\u00020\u00112\u0006\u0010#\u001a\u00020$2\u0006\u0010&\u001a\u00020\u00032\u0006\u0010'\u001a\u00020(2\u0006\u0010\u0002\u001a\u00020\u0003R*\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00030\u0005j\b\u0012\u0004\u0012\u00020\u0003`\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006)"}, m3936d2 = {"Lcom/niming/weipa/ui/focus_on/adapter/LouFengDetailAdapter;", "Landroidx/viewpager/widget/PagerAdapter;", "id", "", "dataList", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "(Ljava/lang/String;Ljava/util/ArrayList;)V", "getDataList", "()Ljava/util/ArrayList;", "setDataList", "(Ljava/util/ArrayList;)V", "getId", "()Ljava/lang/String;", "setId", "(Ljava/lang/String;)V", "destroyItem", "", "container", "Landroid/view/ViewGroup;", "position", "", "object", "", "errorImages", "image_model", "image_id", "image_ceb", "getCount", "instantiateItem", "isViewFromObject", "", "view", "Landroid/view/View;", "itemClick", "context", "Landroid/content/Context;", "loadImage", "url", "imageview", "Landroid/widget/ImageView;", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.focus_on.a.g  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class LouFengDetailAdapter extends PagerAdapter {
    @NotNull

    /* renamed from: a */
    private String f27453a;
    @NotNull

    /* renamed from: b */
    private ArrayList<String> f27454b;

    public LouFengDetailAdapter(@NotNull String id, @NotNull ArrayList<String> dataList) {
        Intrinsics.checkParameterIsNotNull(id, "id");
        Intrinsics.checkParameterIsNotNull(dataList, "dataList");
        this.f27453a = id;
        this.f27454b = dataList;
    }

    /* renamed from: a */
    public final void m8454a(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.f27453a = str;
    }

    /* renamed from: a */
    public final void m8452a(@NotNull ArrayList<String> arrayList) {
        Intrinsics.checkParameterIsNotNull(arrayList, "<set-?>");
        this.f27454b = arrayList;
    }

    @NotNull
    /* renamed from: d */
    public final String m8451d() {
        return this.f27453a;
    }

    @NotNull
    /* renamed from: e */
    public final ArrayList<String> m8450e() {
        return this.f27454b;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    /* renamed from: a */
    public boolean mo4054a(@NotNull View view, @NotNull Object object) {
        Intrinsics.checkParameterIsNotNull(view, "view");
        Intrinsics.checkParameterIsNotNull(object, "object");
        return Intrinsics.areEqual(view, object);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    /* renamed from: b */
    public int mo4051b() {
        return this.f27454b.size();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    @NotNull
    /* renamed from: a */
    public Object mo4053a(@NotNull ViewGroup container, int i) {
        Intrinsics.checkParameterIsNotNull(container, "container");
        PhotoView photoView = new PhotoView(container.getContext());
        Context context = container.getContext();
        Intrinsics.checkExpressionValueIsNotNull(context, "container.context");
        String str = this.f27454b.get(i);
        Intrinsics.checkExpressionValueIsNotNull(str, "dataList[position]");
        PhotoView photoView2 = photoView;
        m8455a(context, str, photoView2, this.f27453a);
        ImageLoaderUtils.m9148c(container.getContext(), this.f27454b.get(i), photoView2);
        container.addView(photoView);
        photoView.setOnClickListener(new View$OnClickListenerC4983b(container, i));
        return photoView;
    }

    /* compiled from: LouFengDetailAdapter.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3936d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, m3935k = 3, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.a.g$b */
    /* loaded from: classes2.dex */
    static final class View$OnClickListenerC4983b implements View.OnClickListener {

        /* renamed from: b */
        final /* synthetic */ ViewGroup f27456b;

        /* renamed from: c */
        final /* synthetic */ int f27457c;

        View$OnClickListenerC4983b(ViewGroup viewGroup, int i) {
            this.f27456b = viewGroup;
            this.f27457c = i;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            LouFengDetailAdapter gVar = LouFengDetailAdapter.this;
            Context context = this.f27456b.getContext();
            Intrinsics.checkExpressionValueIsNotNull(context, "container.context");
            gVar.m8456a(context, this.f27457c);
        }
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    /* renamed from: a */
    public void mo4052a(@NotNull ViewGroup container, int i, @NotNull Object object) {
        Intrinsics.checkParameterIsNotNull(container, "container");
        Intrinsics.checkParameterIsNotNull(object, "object");
        container.removeView((View) object);
    }

    /* JADX WARN: Type inference failed for: r6v1, types: [T, com.lxj.xpopup.core.ImageViewerPopupView] */
    /* renamed from: a */
    public final void m8456a(@NotNull Context context, int i) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = new XPopup.C4511a(context).m10775a((ImageView) null, i, this.f27454b);
        ((ImageViewerPopupView) objectRef.element).m10636a(new C4984c(objectRef, context));
        ((ImageViewerPopupView) objectRef.element).m10661f();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LouFengDetailAdapter.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\n¢\u0006\u0002\b\t"}, m3936d2 = {"<anonymous>", "", "curentPosition", "", FirebaseAnalytics.C4012b.f22911Y, "uri", "", "imageView", "Landroid/widget/ImageView;", "loadImage"}, m3935k = 3, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.a.g$c */
    /* loaded from: classes2.dex */
    public static final class C4984c implements XPopupImageLoader {

        /* renamed from: a */
        final /* synthetic */ Ref.ObjectRef f27458a;

        /* renamed from: b */
        final /* synthetic */ Context f27459b;

        C4984c(Ref.ObjectRef objectRef, Context context) {
            this.f27458a = objectRef;
            this.f27459b = context;
        }

        @Override // com.lxj.xpopup.p252b.XPopupImageLoader
        /* renamed from: a */
        public final void mo6352a(int i, int i2, @NotNull Object uri, @NotNull ImageView imageView) {
            Intrinsics.checkParameterIsNotNull(uri, "uri");
            Intrinsics.checkParameterIsNotNull(imageView, "imageView");
            ProgressManager.m30383a(uri.toString(), new OnProgressListener() { // from class: com.niming.weipa.ui.focus_on.a.g.c.1
                @Override // cc.shinichi.library.p068a.p070b.p071a.OnProgressListener
                /* renamed from: a */
                public void mo6351a(@Nullable String str, boolean z, int i3, long j, long j2) {
                    ((ImageViewerPopupView) C4984c.this.f27458a.element).m10622h(false);
                }
            });
            GlideApp.m9644c(this.f27459b).mo9425b(uri.toString()).mo9563a((int) R.drawable.icon_img_placeholder).mo9553a(DiskCacheStrategy.f11954a).mo9446s().m25366a(imageView);
        }
    }

    /* renamed from: a */
    public final void m8455a(@NotNull Context context, @NotNull String url, @NotNull ImageView imageview, @NotNull String id) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(url, "url");
        Intrinsics.checkParameterIsNotNull(imageview, "imageview");
        Intrinsics.checkParameterIsNotNull(id, "id");
        GlideApp.m9644c(context).mo9425b(url).mo9563a((int) R.drawable.icon_img_placeholder).mo9553a(DiskCacheStrategy.f11954a).mo9545a(new RequestBuilder[0]).mo9503c((int) R.drawable.icon_img_placeholder).mo9549a((RequestListener<Drawable>) new C4986d(id, url)).m25366a(imageview);
    }

    /* compiled from: LouFengDetailAdapter.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000/\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J4\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\u0004H\u0016J>\u0010\f\u001a\u00020\u00042\b\u0010\r\u001a\u0004\u0018\u00010\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u000b\u001a\u00020\u0004H\u0016¨\u0006\u0010"}, m3936d2 = {"com/niming/weipa/ui/focus_on/adapter/LouFengDetailAdapter$loadImage$1", "Lcom/bumptech/glide/request/RequestListener;", "Landroid/graphics/drawable/Drawable;", "onLoadFailed", "", "e", "Lcom/bumptech/glide/load/engine/GlideException;", FileDownloadBroadcastHandler.f25449b, "", "target", "Lcom/bumptech/glide/request/target/Target;", "isFirstResource", "onResourceReady", "resource", "dataSource", "Lcom/bumptech/glide/load/DataSource;", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.a.g$d */
    /* loaded from: classes2.dex */
    public static final class C4986d implements RequestListener<Drawable> {

        /* renamed from: b */
        final /* synthetic */ String f27462b;

        /* renamed from: c */
        final /* synthetic */ String f27463c;

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public boolean mo6348a(@Nullable Drawable drawable, @Nullable Object obj, @Nullable Target<Drawable> pVar, @Nullable DataSource dataSource, boolean z) {
            return false;
        }

        C4986d(String str, String str2) {
            this.f27462b = str;
            this.f27463c = str2;
        }

        @Override // com.bumptech.glide.request.RequestListener
        /* renamed from: a */
        public boolean mo6349a(@Nullable GlideException glideException, @Nullable Object obj, @Nullable Target<Drawable> pVar, boolean z) {
            LogUtils.m27671b("e = " + String.valueOf(glideException));
            if (StringsKt.contains$default((CharSequence) String.valueOf(glideException), (CharSequence) "setDataSourceCallback failed: status = 0x80000000", false, 2, (Object) null)) {
                LouFengDetailAdapter.this.m8453a("floor", this.f27462b, this.f27463c);
            }
            return false;
        }
    }

    /* compiled from: LouFengDetailAdapter.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006"}, m3936d2 = {"com/niming/weipa/ui/focus_on/adapter/LouFengDetailAdapter$errorImages$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onSuccess", "", C1496j.f10018c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.a.g$a */
    /* loaded from: classes2.dex */
    public static final class C4982a extends AbsHttpCallback {
        C4982a() {
        }

        @Override // com.niming.weipa.p272d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            result.isOk();
        }
    }

    /* renamed from: a */
    public final void m8453a(@NotNull String image_model, @NotNull String image_id, @NotNull String image_ceb) {
        Intrinsics.checkParameterIsNotNull(image_model, "image_model");
        Intrinsics.checkParameterIsNotNull(image_id, "image_id");
        Intrinsics.checkParameterIsNotNull(image_ceb, "image_ceb");
        HttpHelper2.m8877a().m8852b(image_model, image_id, image_ceb, new C4982a());
    }
}
