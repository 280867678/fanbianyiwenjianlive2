package com.niming.weipa.p298ui.focus_on.adapter;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.viewpager.widget.PagerAdapter;
import cc.shinichi.library.p070a.p072b.p073a.OnProgressListener;
import cc.shinichi.library.p070a.p072b.p073a.ProgressManager;
import cc.shinichi.library.view.photoview.PhotoView;
import com.alipay.sdk.util.C1708j;
import com.blankj.utilcode.util.LogUtils;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.p155a.Target;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.liulishuo.filedownloader.services.FileDownloadBroadcastHandler;
import com.lxj.xpopup.XPopup;
import com.lxj.xpopup.core.ImageViewerPopupView;
import com.lxj.xpopup.p276b.XPopupImageLoader;
import com.niming.framework.image.GlideApp;
import com.niming.framework.net.Result;
import com.niming.weipa.p294b.ImageLoaderUtils;
import com.niming.weipa.p296d.AbsHttpCallback;
import com.niming.weipa.p296d.HttpHelper2;
import com.niming.weipa.utils.CommonExt;
import com.wechat.gogogo_0423.R;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: LouFengDetailAdapter.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u001d\u0012\u0016\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005¢\u0006\u0002\u0010\u0006J\u000e\u0010\u0007\u001a\u00020\u00102\u0006\u0010\u0007\u001a\u00020\bJ \u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0016J\u001e\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u0004J\b\u0010\u001c\u001a\u00020\u0015H\u0016J\u0018\u0010\u001d\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\u0018\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010\u0016\u001a\u00020\u0017H\u0016J.\u0010!\u001a\u00020\u00102\u0006\u0010\"\u001a\u00020#2\u0006\u0010\u0014\u001a\u00020\u00152\u0016\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005J\u001e\u0010$\u001a\u00020\u00102\u0006\u0010\"\u001a\u00020#2\u0006\u0010%\u001a\u00020\u00042\u0006\u0010&\u001a\u00020'R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR*\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0006¨\u0006("}, m3940d2 = {"Lcom/niming/weipa/ui/focus_on/adapter/LouFengDetailAdapter;", "Landroidx/viewpager/widget/PagerAdapter;", "dataList", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "(Ljava/util/ArrayList;)V", "clickAble", "", "getClickAble", "()Z", "setClickAble", "(Z)V", "getDataList", "()Ljava/util/ArrayList;", "setDataList", "", "destroyItem", "container", "Landroid/view/ViewGroup;", "position", "", "object", "", "errorImages", "image_model", "image_id", "image_ceb", "getCount", "instantiateItem", "isViewFromObject", "view", "Landroid/view/View;", "itemClick", "context", "Landroid/content/Context;", "loadImage", "url", "imageview", "Landroid/widget/ImageView;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.focus_on.adapter.r  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class LouFengDetailAdapter extends PagerAdapter {

    /* renamed from: a */
    private boolean f30128a = true;
    @NotNull

    /* renamed from: b */
    private ArrayList<String> f30129b;

    public LouFengDetailAdapter(@NotNull ArrayList<String> dataList) {
        Intrinsics.checkParameterIsNotNull(dataList, "dataList");
        this.f30129b = dataList;
    }

    /* renamed from: a */
    public final void m10056a(@NotNull ArrayList<String> arrayList) {
        Intrinsics.checkParameterIsNotNull(arrayList, "<set-?>");
        this.f30129b = arrayList;
    }

    @NotNull
    /* renamed from: e */
    public final ArrayList<String> m10052e() {
        return this.f30129b;
    }

    /* renamed from: a */
    public final void m10055a(boolean z) {
        this.f30128a = z;
    }

    /* renamed from: d */
    public final boolean m10053d() {
        return this.f30128a;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    /* renamed from: a */
    public boolean mo6278a(@NotNull View view, @NotNull Object object) {
        Intrinsics.checkParameterIsNotNull(view, "view");
        Intrinsics.checkParameterIsNotNull(object, "object");
        return Intrinsics.areEqual(view, object);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    /* renamed from: b */
    public int mo6275b() {
        return this.f30129b.size();
    }

    /* renamed from: b */
    public final void m10054b(boolean z) {
        this.f30128a = z;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    @NotNull
    /* renamed from: a */
    public Object mo6277a(@NotNull ViewGroup container, int i) {
        LouFengVideoView louFengVideoView;
        Intrinsics.checkParameterIsNotNull(container, "container");
        String str = this.f30129b.get(i);
        Intrinsics.checkExpressionValueIsNotNull(str, "dataList[position]");
        String str2 = str;
        if (StringsKt.endsWith$default(str2, ".m3u8", false, 2, (Object) null) || StringsKt.endsWith$default(str2, ".mp4", false, 2, (Object) null) || !StringsKt.endsWith$default(str2, ".ceb", false, 2, (Object) null)) {
            Context context = container.getContext();
            Intrinsics.checkExpressionValueIsNotNull(context, "container.context");
            louFengVideoView = new LouFengVideoView(context, null, 0, 6, null);
            LouFengVideoView louFengVideoView2 = louFengVideoView;
            String str3 = "";
            if (this.f30129b.size() > 1) {
                String str4 = this.f30129b.get(1);
                Intrinsics.checkExpressionValueIsNotNull(str4, "dataList[1]");
                str3 = str4;
            }
            louFengVideoView2.m10210a(str2, str3);
        } else {
            louFengVideoView = new PhotoView(container.getContext());
            Context context2 = container.getContext();
            Intrinsics.checkExpressionValueIsNotNull(context2, "container.context");
            String str5 = this.f30129b.get(i);
            Intrinsics.checkExpressionValueIsNotNull(str5, "dataList[position]");
            PhotoView photoView = louFengVideoView;
            m10058a(context2, str5, photoView);
            ImageLoaderUtils.m11501d(container.getContext(), this.f30129b.get(i), photoView);
            louFengVideoView.setOnClickListener(new View$OnClickListenerC5580b(container, i));
        }
        container.addView(louFengVideoView);
        return louFengVideoView;
    }

    /* compiled from: LouFengDetailAdapter.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.adapter.r$b */
    /* loaded from: classes2.dex */
    static final class View$OnClickListenerC5580b implements View.OnClickListener {

        /* renamed from: b */
        final /* synthetic */ ViewGroup f30131b;

        /* renamed from: c */
        final /* synthetic */ int f30132c;

        View$OnClickListenerC5580b(ViewGroup viewGroup, int i) {
            this.f30131b = viewGroup;
            this.f30132c = i;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (LouFengDetailAdapter.this.m10053d()) {
                ArrayList<String> a = CommonExt.m6539a(new String[0]);
                ArrayList a2 = CommonExt.m6539a(new String[0]);
                for (String str : LouFengDetailAdapter.this.m10052e()) {
                    if (!StringsKt.endsWith$default(str, ".m3u8", false, 2, (Object) null)) {
                        a.add(str);
                    } else {
                        a2.add(str);
                    }
                }
                LouFengDetailAdapter rVar = LouFengDetailAdapter.this;
                Context context = this.f30131b.getContext();
                Intrinsics.checkExpressionValueIsNotNull(context, "container.context");
                rVar.m10059a(context, this.f30132c - a2.size(), a);
            }
        }
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    /* renamed from: a */
    public void mo6276a(@NotNull ViewGroup container, int i, @NotNull Object object) {
        Intrinsics.checkParameterIsNotNull(container, "container");
        Intrinsics.checkParameterIsNotNull(object, "object");
        container.removeView((View) object);
    }

    /* JADX WARN: Type inference failed for: r5v1, types: [T, com.lxj.xpopup.core.ImageViewerPopupView] */
    /* renamed from: a */
    public final void m10059a(@NotNull Context context, int i, @NotNull ArrayList<String> dataList) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(dataList, "dataList");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = new XPopup.C4900a(context).m13177a((ImageView) null, i, dataList);
        ((ImageViewerPopupView) objectRef.element).m13039a(new C5581c(objectRef, context));
        ((ImageViewerPopupView) objectRef.element).m13063f();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LouFengDetailAdapter.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\n¢\u0006\u0002\b\t"}, m3940d2 = {"<anonymous>", "", "curentPosition", "", FirebaseAnalytics.C4375b.f24937Y, "uri", "", "imageView", "Landroid/widget/ImageView;", "loadImage"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.adapter.r$c */
    /* loaded from: classes2.dex */
    public static final class C5581c implements XPopupImageLoader {

        /* renamed from: a */
        final /* synthetic */ Ref.ObjectRef f30133a;

        /* renamed from: b */
        final /* synthetic */ Context f30134b;

        C5581c(Ref.ObjectRef objectRef, Context context) {
            this.f30133a = objectRef;
            this.f30134b = context;
        }

        @Override // com.lxj.xpopup.p276b.XPopupImageLoader
        /* renamed from: a */
        public final void mo6385a(int i, int i2, @NotNull Object uri, @NotNull ImageView imageView) {
            Intrinsics.checkParameterIsNotNull(uri, "uri");
            Intrinsics.checkParameterIsNotNull(imageView, "imageView");
            ProgressManager.m34240a(uri.toString(), new OnProgressListener() { // from class: com.niming.weipa.ui.focus_on.adapter.r.c.1
                @Override // cc.shinichi.library.p070a.p072b.p073a.OnProgressListener
                /* renamed from: a */
                public void mo6384a(@Nullable String str, boolean z, int i3, long j, long j2) {
                    ((ImageViewerPopupView) C5581c.this.f30133a.element).m13025h(false);
                }
            });
            GlideApp.m12024c(this.f30134b).mo11805b(uri.toString()).mo11943a((int) R.drawable.icon_img_placeholder).mo11933a(DiskCacheStrategy.f13698a).mo11826s().m28499a(imageView);
        }
    }

    /* renamed from: a */
    public final void m10058a(@NotNull Context context, @NotNull String url, @NotNull ImageView imageview) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(url, "url");
        Intrinsics.checkParameterIsNotNull(imageview, "imageview");
        GlideApp.m12024c(context).mo11805b(url).mo11943a((int) R.drawable.icon_img_placeholder).mo11933a(DiskCacheStrategy.f13698a).mo11925a(new RequestBuilder[0]).mo11883c((int) R.drawable.icon_img_placeholder).mo11929a((RequestListener<Drawable>) new C5583d()).m28499a(imageview);
    }

    /* compiled from: LouFengDetailAdapter.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000/\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J4\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\u0004H\u0016J>\u0010\f\u001a\u00020\u00042\b\u0010\r\u001a\u0004\u0018\u00010\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u000b\u001a\u00020\u0004H\u0016¨\u0006\u0010"}, m3940d2 = {"com/niming/weipa/ui/focus_on/adapter/LouFengDetailAdapter$loadImage$1", "Lcom/bumptech/glide/request/RequestListener;", "Landroid/graphics/drawable/Drawable;", "onLoadFailed", "", "e", "Lcom/bumptech/glide/load/engine/GlideException;", FileDownloadBroadcastHandler.f27633b, "", "target", "Lcom/bumptech/glide/request/target/Target;", "isFirstResource", "onResourceReady", "resource", "dataSource", "Lcom/bumptech/glide/load/DataSource;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.adapter.r$d */
    /* loaded from: classes2.dex */
    public static final class C5583d implements RequestListener<Drawable> {
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public boolean mo6381a(@Nullable Drawable drawable, @Nullable Object obj, @Nullable Target<Drawable> pVar, @Nullable DataSource dataSource, boolean z) {
            return false;
        }

        C5583d() {
        }

        @Override // com.bumptech.glide.request.RequestListener
        /* renamed from: a */
        public boolean mo6382a(@Nullable GlideException glideException, @Nullable Object obj, @Nullable Target<Drawable> pVar, boolean z) {
            LogUtils.m31413b("e = " + String.valueOf(glideException));
            StringsKt.contains$default((CharSequence) String.valueOf(glideException), (CharSequence) "setDataSourceCallback failed: status = 0x80000000", false, 2, (Object) null);
            return false;
        }
    }

    /* compiled from: LouFengDetailAdapter.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006"}, m3940d2 = {"com/niming/weipa/ui/focus_on/adapter/LouFengDetailAdapter$errorImages$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onSuccess", "", C1708j.f11548c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.adapter.r$a */
    /* loaded from: classes2.dex */
    public static final class C5579a extends AbsHttpCallback {
        C5579a() {
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            result.isOk();
        }
    }

    /* renamed from: a */
    public final void m10057a(@NotNull String image_model, @NotNull String image_id, @NotNull String image_ceb) {
        Intrinsics.checkParameterIsNotNull(image_model, "image_model");
        Intrinsics.checkParameterIsNotNull(image_id, "image_id");
        Intrinsics.checkParameterIsNotNull(image_ceb, "image_ceb");
        HttpHelper2.m11293a().m11232c(image_model, image_id, image_ceb, new C5579a());
    }
}
