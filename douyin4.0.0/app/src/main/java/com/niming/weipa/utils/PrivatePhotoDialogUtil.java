package com.niming.weipa.utils;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import cc.shinichi.library.p070a.p072b.p073a.OnProgressListener;
import cc.shinichi.library.p070a.p072b.p073a.ProgressManager;
import com.alipay.sdk.util.C1708j;
import com.blankj.utilcode.util.LogUtils;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.p155a.Target;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.lxj.xpopup.PhotosInfoModel;
import com.lxj.xpopup.XPopup;
import com.lxj.xpopup.core.PrivatePhotoPopupView;
import com.lxj.xpopup.p276b.OnPrivateOptionListener;
import com.lxj.xpopup.p276b.XPopupImageLoader;
import com.niming.framework.base.BaseDialogFragment;
import com.niming.framework.basedb.ConfigUtil;
import com.niming.framework.image.GlideApp;
import com.niming.framework.net.Result;
import com.niming.weipa.model.AuthLoginDeviceModel;
import com.niming.weipa.model.ChatMessageBean;
import com.niming.weipa.notice.PrivatePhotoDialogFragment;
import com.niming.weipa.p292a.AbstractC5211a;
import com.niming.weipa.p294b.ImageLoaderUtils;
import com.niming.weipa.p296d.AbsHttpCallback;
import com.niming.weipa.p296d.HttpHelper2;
import com.niming.weipa.p298ui.focus_on.interfac.PrivatePhotoDialogOption;
import com.niming.weipa.p298ui.vip.DiamondDetailActivity;
import com.niming.weipa.p298ui.vip.VipDetailActivity4;
import com.niming.weipa.share.ShareActivity;
import com.niming.weipa.share.ShareViewModel;
import com.wechat.gogogo_0423.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: PrivatePhotoDialogUtil.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u001e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bJ\b\u0010\u000e\u001a\u0004\u0018\u00010\u000bJ*\u0010\u000f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0018\u00010\u00102\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\u0018\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cH\u0002J\u0016\u0010\u001d\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00020\u001cR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\u0004¨\u0006\u001e"}, m3940d2 = {"Lcom/niming/weipa/utils/PrivatePhotoDialogUtil;", "", "privatePhotoOption", "Lcom/niming/weipa/ui/focus_on/interfac/PrivatePhotoDialogOption;", "(Lcom/niming/weipa/ui/focus_on/interfac/PrivatePhotoDialogOption;)V", "getPrivatePhotoOption", "()Lcom/niming/weipa/ui/focus_on/interfac/PrivatePhotoDialogOption;", "setPrivatePhotoOption", "errorImages", "", "image_model", "", "image_id", "image_ceb", "getShareText", "loadTransform", "Lcom/bumptech/glide/RequestBuilder;", "Landroid/graphics/drawable/Drawable;", "context", "Landroid/content/Context;", "itemData", "Lcom/lxj/xpopup/PhotosInfoModel;", FirebaseAnalytics.C4375b.f24937Y, "", "showNoticeAppDialog", "privateView", "Lcom/lxj/xpopup/core/PrivatePhotoPopupView;", "activity", "Landroid/app/Activity;", "showPhoto", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.utils.z  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class PrivatePhotoDialogUtil {
    @NotNull

    /* renamed from: a */
    private PrivatePhotoDialogOption f32709a;

    public PrivatePhotoDialogUtil(@NotNull PrivatePhotoDialogOption privatePhotoOption) {
        Intrinsics.checkParameterIsNotNull(privatePhotoOption, "privatePhotoOption");
        this.f32709a = privatePhotoOption;
    }

    /* renamed from: a */
    public final void m6394a(@NotNull PrivatePhotoDialogOption aVar) {
        Intrinsics.checkParameterIsNotNull(aVar, "<set-?>");
        this.f32709a = aVar;
    }

    @NotNull
    /* renamed from: b */
    public final PrivatePhotoDialogOption m6390b() {
        return this.f32709a;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [T, com.lxj.xpopup.core.PrivatePhotoPopupView] */
    /* renamed from: a */
    public final void m6396a(@NotNull PhotosInfoModel itemData, @NotNull Activity activity) {
        Intrinsics.checkParameterIsNotNull(itemData, "itemData");
        Intrinsics.checkParameterIsNotNull(activity, "activity");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = new XPopup.C4900a(activity).m13178a((ImageView) null, 0, new C6574e(activity), itemData);
        ((PrivatePhotoPopupView) objectRef.element).m13014a(new C6571d(objectRef, activity, itemData));
        ((PrivatePhotoPopupView) objectRef.element).m13063f();
    }

    /* compiled from: PrivatePhotoDialogUtil.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\b\u0010\u0004\u001a\u00020\u0003H\u0016J\u0010\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\n"}, m3940d2 = {"com/niming/weipa/utils/PrivatePhotoDialogUtil$showPhoto$popView$1", "Lcom/lxj/xpopup/interfaces/OnPrivateOptionListener;", "onClickBack", "", "onDisMiss", "onEarnVipClick", "popView", "Lcom/lxj/xpopup/core/PrivatePhotoPopupView;", "onLikeClick", "onViewLimit", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.utils.z$e */
    /* loaded from: classes2.dex */
    public static final class C6574e implements OnPrivateOptionListener {

        /* renamed from: b */
        final /* synthetic */ Activity f32723b;

        @Override // com.lxj.xpopup.p276b.OnPrivateOptionListener
        /* renamed from: a */
        public void mo6380a() {
        }

        C6574e(Activity activity) {
            this.f32723b = activity;
        }

        @Override // com.lxj.xpopup.p276b.OnPrivateOptionListener
        /* renamed from: c */
        public void mo6376c(@NotNull PrivatePhotoPopupView popView) {
            Intrinsics.checkParameterIsNotNull(popView, "popView");
            PrivatePhotoDialogUtil.this.m6395a(popView, this.f32723b);
        }

        @Override // com.lxj.xpopup.p276b.OnPrivateOptionListener
        /* renamed from: a */
        public void mo6379a(@NotNull PrivatePhotoPopupView popView) {
            Intrinsics.checkParameterIsNotNull(popView, "popView");
            PrivatePhotoDialogUtil.this.m6390b().onLikeClick(popView);
        }

        @Override // com.lxj.xpopup.p276b.OnPrivateOptionListener
        /* renamed from: b */
        public void mo6377b(@NotNull PrivatePhotoPopupView popView) {
            Intrinsics.checkParameterIsNotNull(popView, "popView");
            ShareActivity.newInstance(this.f32723b, new ShareViewModel.ShareText(PrivatePhotoDialogUtil.this.m6398a()));
        }

        @Override // com.lxj.xpopup.p276b.OnPrivateOptionListener
        /* renamed from: b */
        public void mo6378b() {
            PrivatePhotoDialogUtil.this.m6390b().onDisMiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PrivatePhotoDialogUtil.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\n¢\u0006\u0002\b\t"}, m3940d2 = {"<anonymous>", "", "currentPosition", "", FirebaseAnalytics.C4375b.f24937Y, "uri", "", "imageView", "Landroid/widget/ImageView;", "loadImage"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.utils.z$d */
    /* loaded from: classes2.dex */
    public static final class C6571d implements XPopupImageLoader {

        /* renamed from: b */
        final /* synthetic */ Ref.ObjectRef f32716b;

        /* renamed from: c */
        final /* synthetic */ Activity f32717c;

        /* renamed from: d */
        final /* synthetic */ PhotosInfoModel f32718d;

        C6571d(Ref.ObjectRef objectRef, Activity activity, PhotosInfoModel photosInfoModel) {
            this.f32716b = objectRef;
            this.f32717c = activity;
            this.f32718d = photosInfoModel;
        }

        @Override // com.lxj.xpopup.p276b.XPopupImageLoader
        /* renamed from: a */
        public final void mo6385a(int i, int i2, @NotNull final Object uri, @NotNull ImageView imageView) {
            Intrinsics.checkParameterIsNotNull(uri, "uri");
            Intrinsics.checkParameterIsNotNull(imageView, "imageView");
            ProgressManager.m34240a(uri.toString(), new OnProgressListener() { // from class: com.niming.weipa.utils.z.d.1
                @Override // cc.shinichi.library.p070a.p072b.p073a.OnProgressListener
                /* renamed from: a */
                public void mo6384a(@Nullable String str, boolean z, int i3, long j, long j2) {
                    ((PrivatePhotoPopupView) C6571d.this.f32716b.element).m12998i(false);
                }
            });
            GlideApp.m12034a(this.f32717c).mo11805b(uri.toString()).mo11943a((int) R.drawable.icon_img_placeholder).mo11933a(DiskCacheStrategy.f13698a).mo11925a(new RequestBuilder[0]).mo11938a(PrivatePhotoDialogUtil.this.m6397a(this.f32717c, this.f32718d, i2)).mo11929a(new RequestListener<Drawable>() { // from class: com.niming.weipa.utils.z.d.2
                /* renamed from: a  reason: avoid collision after fix types in other method */
                public boolean mo6381a(@Nullable Drawable drawable, @Nullable Object obj, @Nullable Target<Drawable> pVar, @Nullable DataSource dataSource, boolean z) {
                    return false;
                }

                @Override // com.bumptech.glide.request.RequestListener
                /* renamed from: a */
                public boolean mo6382a(@Nullable GlideException glideException, @Nullable Object obj, @Nullable Target<Drawable> pVar, boolean z) {
                    LogUtils.m31413b("e = " + String.valueOf(glideException));
                    if (String.valueOf(glideException).equals("setDataSourceCallback failed: status = 0x80000000")) {
                        PrivatePhotoDialogUtil.this.m6391a(ChatMessageBean.TYPE_IMG, String.valueOf(C6571d.this.f32718d.getId()), uri.toString());
                    }
                    return false;
                }
            }).m28499a(imageView);
        }
    }

    @Nullable
    /* renamed from: a */
    public final String m6398a() {
        AuthLoginDeviceModel authLoginDeviceModel = (AuthLoginDeviceModel) ConfigUtil.m12047a().m12045a(AbstractC5211a.f29091i, (Class<Object>) AuthLoginDeviceModel.class);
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
    public final void m6395a(PrivatePhotoPopupView privatePhotoPopupView, Activity activity) {
        PhotosInfoModel data = privatePhotoPopupView.getPhotosInfoModel();
        Intrinsics.checkExpressionValueIsNotNull(data, "data");
        if (data.getIs_free_all() != 1) {
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = PrivatePhotoDialogFragment.m11087a(data.getCoins());
            ((PrivatePhotoDialogFragment) objectRef.element).m11086a(activity);
            ((PrivatePhotoDialogFragment) objectRef.element).m11084a(new C6569b(privatePhotoPopupView, objectRef, activity));
            ((PrivatePhotoDialogFragment) objectRef.element).m11085a(new C6570c(privatePhotoPopupView));
        }
    }

    /* compiled from: PrivatePhotoDialogUtil.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007"}, m3940d2 = {"com/niming/weipa/utils/PrivatePhotoDialogUtil$showNoticeAppDialog$1", "Lcom/niming/weipa/notice/PrivatePhotoDialogFragment$DialogFragmentListener;", "clickClose", "", "clickSure", "state", "", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.utils.z$b */
    /* loaded from: classes2.dex */
    public static final class C6569b implements PrivatePhotoDialogFragment.AbstractC5273a {

        /* renamed from: b */
        final /* synthetic */ PrivatePhotoPopupView f32711b;

        /* renamed from: c */
        final /* synthetic */ Ref.ObjectRef f32712c;

        /* renamed from: d */
        final /* synthetic */ Activity f32713d;

        @Override // com.niming.weipa.notice.PrivatePhotoDialogFragment.AbstractC5273a
        /* renamed from: a */
        public void mo6389a() {
        }

        C6569b(PrivatePhotoPopupView privatePhotoPopupView, Ref.ObjectRef objectRef, Activity activity) {
            this.f32711b = privatePhotoPopupView;
            this.f32712c = objectRef;
            this.f32713d = activity;
        }

        @Override // com.niming.weipa.notice.PrivatePhotoDialogFragment.AbstractC5273a
        /* renamed from: a */
        public void mo6388a(int i) {
            switch (i) {
                case 1:
                    VipDetailActivity4.f32256b.m6939a(this.f32713d);
                    return;
                case 2:
                    PrivatePhotoDialogOption b = PrivatePhotoDialogUtil.this.m6390b();
                    PrivatePhotoPopupView privatePhotoPopupView = this.f32711b;
                    PrivatePhotoDialogFragment dialogFragment = (PrivatePhotoDialogFragment) this.f32712c.element;
                    Intrinsics.checkExpressionValueIsNotNull(dialogFragment, "dialogFragment");
                    b.onPhotosBuy(privatePhotoPopupView, dialogFragment);
                    return;
                case 3:
                    DiamondDetailActivity.f32216b.m7016a(this.f32713d);
                    return;
                default:
                    return;
            }
        }
    }

    /* compiled from: PrivatePhotoDialogUtil.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\b\u0010\u0004\u001a\u00020\u0003H\u0016¨\u0006\u0005"}, m3940d2 = {"com/niming/weipa/utils/PrivatePhotoDialogUtil$showNoticeAppDialog$2", "Lcom/niming/framework/base/BaseDialogFragment$OnShowDismissFragmentListener;", "dismiss", "", "show", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.utils.z$c */
    /* loaded from: classes2.dex */
    public static final class C6570c implements BaseDialogFragment.AbstractC5141a {

        /* renamed from: a */
        final /* synthetic */ PrivatePhotoPopupView f32714a;

        C6570c(PrivatePhotoPopupView privatePhotoPopupView) {
            this.f32714a = privatePhotoPopupView;
        }

        @Override // com.niming.framework.base.BaseDialogFragment.AbstractC5141a
        /* renamed from: b */
        public void mo6386b() {
            this.f32714a.setShowDialog(true);
        }

        @Override // com.niming.framework.base.BaseDialogFragment.AbstractC5141a
        /* renamed from: a */
        public void mo6387a() {
            PrivatePhotoPopupView privatePhotoPopupView = this.f32714a;
            PhotosInfoModel photosInfoModel = privatePhotoPopupView.getPhotosInfoModel();
            Intrinsics.checkExpressionValueIsNotNull(photosInfoModel, "privateView.photosInfoModel");
            String free_count = photosInfoModel.getFree_count();
            Intrinsics.checkExpressionValueIsNotNull(free_count, "privateView.photosInfoModel.free_count");
            privatePhotoPopupView.setViewPagerIndex(Integer.parseInt(free_count) - 1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public final RequestBuilder<Drawable> m6397a(Context context, PhotosInfoModel photosInfoModel, int i) {
        if (ImageLoaderUtils.m11524a(context)) {
            return null;
        }
        if (i == 0) {
            photosInfoModel.getImages().set(0, photosInfoModel.getImages().get(photosInfoModel.getImages().size() - 1));
        } else {
            photosInfoModel.getImages().set(i, photosInfoModel.getImages().get(i - 1));
        }
        String str = photosInfoModel.getImages().get(i);
        Intrinsics.checkExpressionValueIsNotNull(str, "itemData.images[index]");
        return GlideApp.m12024c(context).mo11805b(str).mo11933a(DiskCacheStrategy.f13698a);
    }

    /* compiled from: PrivatePhotoDialogUtil.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006"}, m3940d2 = {"com/niming/weipa/utils/PrivatePhotoDialogUtil$errorImages$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onSuccess", "", C1708j.f11548c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.utils.z$a */
    /* loaded from: classes2.dex */
    public static final class C6568a extends AbsHttpCallback {
        C6568a() {
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            result.isOk();
        }
    }

    /* renamed from: a */
    public final void m6391a(@NotNull String image_model, @NotNull String image_id, @NotNull String image_ceb) {
        Intrinsics.checkParameterIsNotNull(image_model, "image_model");
        Intrinsics.checkParameterIsNotNull(image_id, "image_id");
        Intrinsics.checkParameterIsNotNull(image_ceb, "image_ceb");
        HttpHelper2.m11293a().m11232c(image_model, image_id, image_ceb, new C6568a());
    }
}
