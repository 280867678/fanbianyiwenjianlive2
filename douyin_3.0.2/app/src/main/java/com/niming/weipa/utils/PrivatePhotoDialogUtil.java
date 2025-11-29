package com.niming.weipa.utils;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import cc.shinichi.library.p068a.p070b.p071a.OnProgressListener;
import cc.shinichi.library.p068a.p070b.p071a.ProgressManager;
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
import com.lxj.xpopup.PhotosInfoModel;
import com.lxj.xpopup.XPopup;
import com.lxj.xpopup.core.PrivatePhotoPopupView;
import com.lxj.xpopup.p252b.OnPrivateOptionListener;
import com.lxj.xpopup.p252b.XPopupImageLoader;
import com.niming.framework.base.BaseDialogFragment;
import com.niming.framework.basedb.ConfigUtil;
import com.niming.framework.image.GlideApp;
import com.niming.framework.net.Result;
import com.niming.weipa.model.AuthLoginDeviceModel;
import com.niming.weipa.notice.PrivatePhotoDialogFragment;
import com.niming.weipa.p268a.AbstractC4806a;
import com.niming.weipa.p270b.ImageLoaderUtils;
import com.niming.weipa.p272d.AbsHttpCallback;
import com.niming.weipa.p272d.HttpHelper2;
import com.niming.weipa.p274ui.focus_on.interfac.PrivatePhotoDialogOption;
import com.niming.weipa.p274ui.vip.DiamondDetailActivity;
import com.niming.weipa.p274ui.vip.VipDetailActivity3;
import com.niming.weipa.share.ShareActivity;
import com.niming.weipa.share.ShareViewModel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: PrivatePhotoDialogUtil.kt */
@Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u001e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bJ\b\u0010\u000e\u001a\u0004\u0018\u00010\u000bJ*\u0010\u000f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0018\u00010\u00102\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\u0018\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cH\u0002J\u0016\u0010\u001d\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00020\u001cR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\u0004¨\u0006\u001e"}, m3936d2 = {"Lcom/niming/weipa/utils/PrivatePhotoDialogUtil;", "", "privatePhotoOption", "Lcom/niming/weipa/ui/focus_on/interfac/PrivatePhotoDialogOption;", "(Lcom/niming/weipa/ui/focus_on/interfac/PrivatePhotoDialogOption;)V", "getPrivatePhotoOption", "()Lcom/niming/weipa/ui/focus_on/interfac/PrivatePhotoDialogOption;", "setPrivatePhotoOption", "errorImages", "", "image_model", "", "image_id", "image_ceb", "getShareText", "loadTransform", "Lcom/bumptech/glide/RequestBuilder;", "Landroid/graphics/drawable/Drawable;", "context", "Landroid/content/Context;", "itemData", "Lcom/lxj/xpopup/PhotosInfoModel;", FirebaseAnalytics.C4012b.f22911Y, "", "showNoticeAppDialog", "privateView", "Lcom/lxj/xpopup/core/PrivatePhotoPopupView;", "activity", "Landroid/app/Activity;", "showPhoto", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
/* renamed from: com.niming.weipa.utils.v  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class PrivatePhotoDialogUtil {
    @NotNull

    /* renamed from: a */
    private PrivatePhotoDialogOption f29180a;

    public PrivatePhotoDialogUtil(@NotNull PrivatePhotoDialogOption privatePhotoOption) {
        Intrinsics.checkParameterIsNotNull(privatePhotoOption, "privatePhotoOption");
        this.f29180a = privatePhotoOption;
    }

    /* renamed from: a */
    public final void m6361a(@NotNull PrivatePhotoDialogOption aVar) {
        Intrinsics.checkParameterIsNotNull(aVar, "<set-?>");
        this.f29180a = aVar;
    }

    @NotNull
    /* renamed from: b */
    public final PrivatePhotoDialogOption m6357b() {
        return this.f29180a;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [T, com.lxj.xpopup.core.PrivatePhotoPopupView] */
    /* renamed from: a */
    public final void m6363a(@NotNull PhotosInfoModel itemData, @NotNull Activity activity) {
        Intrinsics.checkParameterIsNotNull(itemData, "itemData");
        Intrinsics.checkParameterIsNotNull(activity, "activity");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = new XPopup.C4511a(activity).m10776a((ImageView) null, 0, new C5530e(activity), itemData);
        ((PrivatePhotoPopupView) objectRef.element).m10610a(new C5527d(objectRef, activity, itemData));
        ((PrivatePhotoPopupView) objectRef.element).m10661f();
    }

    /* compiled from: PrivatePhotoDialogUtil.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\b\u0010\u0004\u001a\u00020\u0003H\u0016J\u0010\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\n"}, m3936d2 = {"com/niming/weipa/utils/PrivatePhotoDialogUtil$showPhoto$popView$1", "Lcom/lxj/xpopup/interfaces/OnPrivateOptionListener;", "onClickBack", "", "onDisMiss", "onEarnVipClick", "popView", "Lcom/lxj/xpopup/core/PrivatePhotoPopupView;", "onLikeClick", "onViewLimit", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.utils.v$e */
    /* loaded from: classes2.dex */
    public static final class C5530e implements OnPrivateOptionListener {

        /* renamed from: b */
        final /* synthetic */ Activity f29194b;

        @Override // com.lxj.xpopup.p252b.OnPrivateOptionListener
        /* renamed from: a */
        public void mo6347a() {
        }

        C5530e(Activity activity) {
            this.f29194b = activity;
        }

        @Override // com.lxj.xpopup.p252b.OnPrivateOptionListener
        /* renamed from: c */
        public void mo6343c(@NotNull PrivatePhotoPopupView popView) {
            Intrinsics.checkParameterIsNotNull(popView, "popView");
            PrivatePhotoDialogUtil.this.m6362a(popView, this.f29194b);
        }

        @Override // com.lxj.xpopup.p252b.OnPrivateOptionListener
        /* renamed from: a */
        public void mo6346a(@NotNull PrivatePhotoPopupView popView) {
            Intrinsics.checkParameterIsNotNull(popView, "popView");
            PrivatePhotoDialogUtil.this.m6357b().onLikeClick(popView);
        }

        @Override // com.lxj.xpopup.p252b.OnPrivateOptionListener
        /* renamed from: b */
        public void mo6344b(@NotNull PrivatePhotoPopupView popView) {
            Intrinsics.checkParameterIsNotNull(popView, "popView");
            ShareActivity.newInstance(this.f29194b, new ShareViewModel.ShareText(PrivatePhotoDialogUtil.this.m6365a()));
        }

        @Override // com.lxj.xpopup.p252b.OnPrivateOptionListener
        /* renamed from: b */
        public void mo6345b() {
            PrivatePhotoDialogUtil.this.m6357b().onDisMiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PrivatePhotoDialogUtil.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\n¢\u0006\u0002\b\t"}, m3936d2 = {"<anonymous>", "", "currentPosition", "", FirebaseAnalytics.C4012b.f22911Y, "uri", "", "imageView", "Landroid/widget/ImageView;", "loadImage"}, m3935k = 3, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.utils.v$d */
    /* loaded from: classes2.dex */
    public static final class C5527d implements XPopupImageLoader {

        /* renamed from: b */
        final /* synthetic */ Ref.ObjectRef f29187b;

        /* renamed from: c */
        final /* synthetic */ Activity f29188c;

        /* renamed from: d */
        final /* synthetic */ PhotosInfoModel f29189d;

        C5527d(Ref.ObjectRef objectRef, Activity activity, PhotosInfoModel photosInfoModel) {
            this.f29187b = objectRef;
            this.f29188c = activity;
            this.f29189d = photosInfoModel;
        }

        @Override // com.lxj.xpopup.p252b.XPopupImageLoader
        /* renamed from: a */
        public final void mo6352a(int i, int i2, @NotNull final Object uri, @NotNull ImageView imageView) {
            Intrinsics.checkParameterIsNotNull(uri, "uri");
            Intrinsics.checkParameterIsNotNull(imageView, "imageView");
            ProgressManager.m30383a(uri.toString(), new OnProgressListener() { // from class: com.niming.weipa.utils.v.d.1
                @Override // cc.shinichi.library.p068a.p070b.p071a.OnProgressListener
                /* renamed from: a */
                public void mo6351a(@Nullable String str, boolean z, int i3, long j, long j2) {
                    ((PrivatePhotoPopupView) C5527d.this.f29187b.element).m10591i(false);
                }
            });
            GlideApp.m9654a(this.f29188c).mo9425b(uri.toString()).mo9563a((int) R.drawable.icon_img_placeholder).mo9553a(DiskCacheStrategy.f11954a).mo9545a(new RequestBuilder[0]).mo9558a(PrivatePhotoDialogUtil.this.m6364a(this.f29188c, this.f29189d, i2)).mo9549a(new RequestListener<Drawable>() { // from class: com.niming.weipa.utils.v.d.2
                /* renamed from: a  reason: avoid collision after fix types in other method */
                public boolean mo6348a(@Nullable Drawable drawable, @Nullable Object obj, @Nullable Target<Drawable> pVar, @Nullable DataSource dataSource, boolean z) {
                    return false;
                }

                @Override // com.bumptech.glide.request.RequestListener
                /* renamed from: a */
                public boolean mo6349a(@Nullable GlideException glideException, @Nullable Object obj, @Nullable Target<Drawable> pVar, boolean z) {
                    LogUtils.m27671b("e = " + String.valueOf(glideException));
                    if (String.valueOf(glideException).equals("setDataSourceCallback failed: status = 0x80000000")) {
                        PrivatePhotoDialogUtil.this.m6358a("image", String.valueOf(C5527d.this.f29189d.getId()), uri.toString());
                    }
                    return false;
                }
            }).m25366a(imageView);
        }
    }

    @Nullable
    /* renamed from: a */
    public final String m6365a() {
        AuthLoginDeviceModel authLoginDeviceModel = (AuthLoginDeviceModel) ConfigUtil.m9667a().m9665a(AbstractC4806a.f26853i, (Class<Object>) AuthLoginDeviceModel.class);
        Intrinsics.checkExpressionValueIsNotNull(authLoginDeviceModel, "authLoginDeviceModel");
        AuthLoginDeviceModel.ConfigBean config = authLoginDeviceModel.getConfig();
        Intrinsics.checkExpressionValueIsNotNull(config, "authLoginDeviceModel.config");
        AuthLoginDeviceModel.ConfigBean.SysBean sys = config.getSys();
        Intrinsics.checkExpressionValueIsNotNull(sys, "sys");
        return sys.getShare_text();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r0v2, types: [com.niming.weipa.notice.PrivatePhotoDialogFragment, T] */
    /* renamed from: a */
    public final void m6362a(PrivatePhotoPopupView privatePhotoPopupView, Activity activity) {
        PhotosInfoModel data = privatePhotoPopupView.getPhotosInfoModel();
        Intrinsics.checkExpressionValueIsNotNull(data, "data");
        if (data.getIs_free_all() != 1) {
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = PrivatePhotoDialogFragment.m8769a(data.getCoins());
            ((PrivatePhotoDialogFragment) objectRef.element).m8765c(activity);
            ((PrivatePhotoDialogFragment) objectRef.element).m8767a(new C5525b(privatePhotoPopupView, objectRef, activity));
            ((PrivatePhotoDialogFragment) objectRef.element).m8768a(new C5526c(privatePhotoPopupView));
        }
    }

    /* compiled from: PrivatePhotoDialogUtil.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007"}, m3936d2 = {"com/niming/weipa/utils/PrivatePhotoDialogUtil$showNoticeAppDialog$1", "Lcom/niming/weipa/notice/PrivatePhotoDialogFragment$DialogFragmentListener;", "clickClose", "", "clickSure", "state", "", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.utils.v$b */
    /* loaded from: classes2.dex */
    public static final class C5525b implements PrivatePhotoDialogFragment.AbstractC4854a {

        /* renamed from: b */
        final /* synthetic */ PrivatePhotoPopupView f29182b;

        /* renamed from: c */
        final /* synthetic */ Ref.ObjectRef f29183c;

        /* renamed from: d */
        final /* synthetic */ Activity f29184d;

        @Override // com.niming.weipa.notice.PrivatePhotoDialogFragment.AbstractC4854a
        /* renamed from: a */
        public void mo6356a() {
        }

        C5525b(PrivatePhotoPopupView privatePhotoPopupView, Ref.ObjectRef objectRef, Activity activity) {
            this.f29182b = privatePhotoPopupView;
            this.f29183c = objectRef;
            this.f29184d = activity;
        }

        @Override // com.niming.weipa.notice.PrivatePhotoDialogFragment.AbstractC4854a
        /* renamed from: a */
        public void mo6355a(int i) {
            switch (i) {
                case 1:
                    VipDetailActivity3.f28800b.m6720a(this.f29184d);
                    return;
                case 2:
                    PrivatePhotoDialogOption b = PrivatePhotoDialogUtil.this.m6357b();
                    PrivatePhotoPopupView privatePhotoPopupView = this.f29182b;
                    PrivatePhotoDialogFragment dialogFragment = (PrivatePhotoDialogFragment) this.f29183c.element;
                    Intrinsics.checkExpressionValueIsNotNull(dialogFragment, "dialogFragment");
                    b.onPhotosBuy(privatePhotoPopupView, dialogFragment);
                    return;
                case 3:
                    DiamondDetailActivity.f28780b.m6755a(this.f29184d);
                    return;
                default:
                    return;
            }
        }
    }

    /* compiled from: PrivatePhotoDialogUtil.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\b\u0010\u0004\u001a\u00020\u0003H\u0016¨\u0006\u0005"}, m3936d2 = {"com/niming/weipa/utils/PrivatePhotoDialogUtil$showNoticeAppDialog$2", "Lcom/niming/framework/base/BaseDialogFragment$OnShowDismissFragmentListener;", "dismiss", "", "show", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.utils.v$c */
    /* loaded from: classes2.dex */
    public static final class C5526c implements BaseDialogFragment.AbstractC4743a {

        /* renamed from: a */
        final /* synthetic */ PrivatePhotoPopupView f29185a;

        C5526c(PrivatePhotoPopupView privatePhotoPopupView) {
            this.f29185a = privatePhotoPopupView;
        }

        @Override // com.niming.framework.base.BaseDialogFragment.AbstractC4743a
        /* renamed from: b */
        public void mo6353b() {
            this.f29185a.setShowDialog(true);
        }

        @Override // com.niming.framework.base.BaseDialogFragment.AbstractC4743a
        /* renamed from: a */
        public void mo6354a() {
            PrivatePhotoPopupView privatePhotoPopupView = this.f29185a;
            PhotosInfoModel photosInfoModel = privatePhotoPopupView.getPhotosInfoModel();
            Intrinsics.checkExpressionValueIsNotNull(photosInfoModel, "privateView.photosInfoModel");
            String free_count = photosInfoModel.getFree_count();
            Intrinsics.checkExpressionValueIsNotNull(free_count, "privateView.photosInfoModel.free_count");
            privatePhotoPopupView.setViewPagerIndex(Integer.parseInt(free_count) - 1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public final RequestBuilder<Drawable> m6364a(Context context, PhotosInfoModel photosInfoModel, int i) {
        if (ImageLoaderUtils.m9167a(context)) {
            return null;
        }
        if (i == 0) {
            photosInfoModel.getImages().set(0, photosInfoModel.getImages().get(photosInfoModel.getImages().size() - 1));
        } else {
            photosInfoModel.getImages().set(i, photosInfoModel.getImages().get(i - 1));
        }
        String str = photosInfoModel.getImages().get(i);
        Intrinsics.checkExpressionValueIsNotNull(str, "itemData.images[index]");
        return GlideApp.m9644c(context).mo9425b(str).mo9553a(DiskCacheStrategy.f11954a);
    }

    /* compiled from: PrivatePhotoDialogUtil.kt */
    @Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006"}, m3936d2 = {"com/niming/weipa/utils/PrivatePhotoDialogUtil$errorImages$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onSuccess", "", C1496j.f10018c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3935k = 1, m3934mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.utils.v$a */
    /* loaded from: classes2.dex */
    public static final class C5524a extends AbsHttpCallback {
        C5524a() {
        }

        @Override // com.niming.weipa.p272d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            result.isOk();
        }
    }

    /* renamed from: a */
    public final void m6358a(@NotNull String image_model, @NotNull String image_id, @NotNull String image_ceb) {
        Intrinsics.checkParameterIsNotNull(image_model, "image_model");
        Intrinsics.checkParameterIsNotNull(image_id, "image_id");
        Intrinsics.checkParameterIsNotNull(image_ceb, "image_ceb");
        HttpHelper2.m8877a().m8852b(image_model, image_id, image_ceb, new C5524a());
    }
}
