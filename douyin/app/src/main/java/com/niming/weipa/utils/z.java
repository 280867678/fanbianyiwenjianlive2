package com.niming.weipa.utils;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.blankj.utilcode.util.LogUtils;
import com.bumptech.glide.h;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.load.engine.j;
import com.bumptech.glide.request.f;
import com.bumptech.glide.request.k.p;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.lxj.xpopup.PhotosInfoModel;
import com.lxj.xpopup.b;
import com.lxj.xpopup.core.PrivatePhotoPopupView;
import com.lxj.xpopup.d.k;
import com.niming.framework.base.BaseDialogFragment;
import com.niming.framework.net.Result;
import com.niming.weipa.model.AuthLoginDeviceModel;
import com.niming.weipa.model.ChatMessageBean;
import com.niming.weipa.notice.PrivatePhotoDialogFragment;
import com.niming.weipa.share.ShareActivity;
import com.niming.weipa.share.ShareViewModel;
import com.niming.weipa.ui.vip.DiamondDetailActivity;
import com.niming.weipa.ui.vip.VipDetailActivity4;
import com.wechat.zeroone_twenty_five_0125.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: PrivatePhotoDialogUtil.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u001e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bJ\b\u0010\u000e\u001a\u0004\u0018\u00010\u000bJ*\u0010\u000f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0018\u00010\u00102\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0002J\u0018\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cH\u0002J\u0016\u0010\u001d\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00020\u001cR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\u0004¨\u0006\u001e"}, d2 = {"Lcom/niming/weipa/utils/PrivatePhotoDialogUtil;", "", "privatePhotoOption", "Lcom/niming/weipa/ui/focus_on/interfac/PrivatePhotoDialogOption;", "(Lcom/niming/weipa/ui/focus_on/interfac/PrivatePhotoDialogOption;)V", "getPrivatePhotoOption", "()Lcom/niming/weipa/ui/focus_on/interfac/PrivatePhotoDialogOption;", "setPrivatePhotoOption", "errorImages", "", "image_model", "", "image_id", "image_ceb", "getShareText", "loadTransform", "Lcom/bumptech/glide/RequestBuilder;", "Landroid/graphics/drawable/Drawable;", "context", "Landroid/content/Context;", "itemData", "Lcom/lxj/xpopup/PhotosInfoModel;", FirebaseAnalytics.b.Y, "", "showNoticeAppDialog", "privateView", "Lcom/lxj/xpopup/core/PrivatePhotoPopupView;", "activity", "Landroid/app/Activity;", "showPhoto", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public final class z {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private com.niming.weipa.ui.focus_on.g0.a f9345a;

    /* compiled from: PrivatePhotoDialogUtil.kt */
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

    /* compiled from: PrivatePhotoDialogUtil.kt */
    /* loaded from: classes2.dex */
    public static final class b implements PrivatePhotoDialogFragment.b {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ PrivatePhotoPopupView f9347b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ Ref.ObjectRef f9348c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ Activity f9349d;

        b(PrivatePhotoPopupView privatePhotoPopupView, Ref.ObjectRef objectRef, Activity activity) {
            this.f9347b = privatePhotoPopupView;
            this.f9348c = objectRef;
            this.f9349d = activity;
        }

        @Override // com.niming.weipa.notice.PrivatePhotoDialogFragment.b
        public void a() {
        }

        @Override // com.niming.weipa.notice.PrivatePhotoDialogFragment.b
        public void a(int i) {
            if (i == 1) {
                VipDetailActivity4.t0.a(this.f9349d);
            } else if (i == 2) {
                com.niming.weipa.ui.focus_on.g0.a a2 = z.this.a();
                PrivatePhotoPopupView privatePhotoPopupView = this.f9347b;
                PrivatePhotoDialogFragment dialogFragment = (PrivatePhotoDialogFragment) this.f9348c.element;
                Intrinsics.checkExpressionValueIsNotNull(dialogFragment, "dialogFragment");
                a2.onPhotosBuy(privatePhotoPopupView, dialogFragment);
            } else if (i == 3) {
                DiamondDetailActivity.r0.a(this.f9349d);
            }
        }
    }

    /* compiled from: PrivatePhotoDialogUtil.kt */
    /* loaded from: classes2.dex */
    public static final class c implements BaseDialogFragment.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ PrivatePhotoPopupView f9350a;

        c(PrivatePhotoPopupView privatePhotoPopupView) {
            this.f9350a = privatePhotoPopupView;
        }

        @Override // com.niming.framework.base.BaseDialogFragment.a
        public void b() {
            PrivatePhotoPopupView privatePhotoPopupView = this.f9350a;
            PhotosInfoModel photosInfoModel = privatePhotoPopupView.getPhotosInfoModel();
            Intrinsics.checkExpressionValueIsNotNull(photosInfoModel, "privateView.photosInfoModel");
            String free_count = photosInfoModel.getFree_count();
            Intrinsics.checkExpressionValueIsNotNull(free_count, "privateView.photosInfoModel.free_count");
            privatePhotoPopupView.setViewPagerIndex(Integer.parseInt(free_count) - 1);
        }

        @Override // com.niming.framework.base.BaseDialogFragment.a
        public void dismiss() {
            this.f9350a.setShowDialog(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PrivatePhotoDialogUtil.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\n¢\u0006\u0002\b\t"}, d2 = {"<anonymous>", "", "currentPosition", "", FirebaseAnalytics.b.Y, "uri", "", "imageView", "Landroid/widget/ImageView;", "loadImage"}, k = 3, mv = {1, 1, 15})
    /* loaded from: classes2.dex */
    public static final class d implements k {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Ref.ObjectRef f9352b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ Activity f9353c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ PhotosInfoModel f9354d;

        /* compiled from: PrivatePhotoDialogUtil.kt */
        /* loaded from: classes2.dex */
        public static final class a implements cc.shinichi.library.a.e.a.a {
            a() {
            }

            @Override // cc.shinichi.library.a.e.a.a
            public void a(@Nullable String str, boolean z, int i, long j, long j2) {
                ((PrivatePhotoPopupView) d.this.f9352b.element).i(false);
            }
        }

        /* compiled from: PrivatePhotoDialogUtil.kt */
        /* loaded from: classes2.dex */
        public static final class b implements f<Drawable> {
            final /* synthetic */ Object p0;

            b(Object obj) {
                this.p0 = obj;
            }

            public boolean a(@Nullable Drawable drawable, @Nullable Object obj, @Nullable p<Drawable> pVar, @Nullable DataSource dataSource, boolean z) {
                return false;
            }

            @Override // com.bumptech.glide.request.f
            public boolean a(@Nullable GlideException glideException, @Nullable Object obj, @Nullable p<Drawable> pVar, boolean z) {
                LogUtils.b("e = " + String.valueOf(glideException));
                if (String.valueOf(glideException).equals("setDataSourceCallback failed: status = 0x80000000")) {
                    d dVar = d.this;
                    z.this.a(ChatMessageBean.TYPE_IMG, String.valueOf(dVar.f9354d.getId()), this.p0.toString());
                }
                return false;
            }
        }

        d(Ref.ObjectRef objectRef, Activity activity, PhotosInfoModel photosInfoModel) {
            this.f9352b = objectRef;
            this.f9353c = activity;
            this.f9354d = photosInfoModel;
        }

        @Override // com.lxj.xpopup.d.k
        public final void a(int i, int i2, @NotNull Object uri, @NotNull ImageView imageView) {
            Intrinsics.checkParameterIsNotNull(uri, "uri");
            Intrinsics.checkParameterIsNotNull(imageView, "imageView");
            cc.shinichi.library.a.e.a.b.a(uri.toString(), new a());
            com.niming.framework.image.a.a(this.f9353c).a(uri.toString()).e((int) R.drawable.icon_img_placeholder).a(j.f3828a).a(new h[0]).a(z.this.a(this.f9353c, this.f9354d, i2)).b((f<Drawable>) new b(uri)).a(imageView);
        }
    }

    /* compiled from: PrivatePhotoDialogUtil.kt */
    /* loaded from: classes2.dex */
    public static final class e implements com.lxj.xpopup.d.f {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Activity f9357b;

        e(Activity activity) {
            this.f9357b = activity;
        }

        @Override // com.lxj.xpopup.d.f
        public void a() {
        }

        @Override // com.lxj.xpopup.d.f
        public void a(@NotNull PrivatePhotoPopupView popView) {
            Intrinsics.checkParameterIsNotNull(popView, "popView");
            ShareActivity.newInstance(this.f9357b, new ShareViewModel.ShareText(z.this.b()));
        }

        @Override // com.lxj.xpopup.d.f
        public void b(@NotNull PrivatePhotoPopupView popView) {
            Intrinsics.checkParameterIsNotNull(popView, "popView");
            z.this.a(popView, this.f9357b);
        }

        @Override // com.lxj.xpopup.d.f
        public void onDisMiss() {
            z.this.a().onDisMiss();
        }

        @Override // com.lxj.xpopup.d.f
        public void onLikeClick(@NotNull PrivatePhotoPopupView popView) {
            Intrinsics.checkParameterIsNotNull(popView, "popView");
            z.this.a().onLikeClick(popView);
        }
    }

    public z(@NotNull com.niming.weipa.ui.focus_on.g0.a privatePhotoOption) {
        Intrinsics.checkParameterIsNotNull(privatePhotoOption, "privatePhotoOption");
        this.f9345a = privatePhotoOption;
    }

    @Nullable
    public final String b() {
        AuthLoginDeviceModel authLoginDeviceModel = (AuthLoginDeviceModel) com.niming.framework.basedb.h.a().a(com.niming.weipa.b.a.i, (Class<Object>) AuthLoginDeviceModel.class);
        Intrinsics.checkExpressionValueIsNotNull(authLoginDeviceModel, "authLoginDeviceModel");
        AuthLoginDeviceModel.ConfigBean config = authLoginDeviceModel.getConfig();
        Intrinsics.checkExpressionValueIsNotNull(config, "authLoginDeviceModel.config");
        AuthLoginDeviceModel.ConfigBean.SysBean sys = config.getSys();
        Intrinsics.checkExpressionValueIsNotNull(sys, "sys");
        return sys.getShare_text();
    }

    @NotNull
    public final com.niming.weipa.ui.focus_on.g0.a a() {
        return this.f9345a;
    }

    public final void a(@NotNull com.niming.weipa.ui.focus_on.g0.a aVar) {
        Intrinsics.checkParameterIsNotNull(aVar, "<set-?>");
        this.f9345a = aVar;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [T, com.lxj.xpopup.core.PrivatePhotoPopupView] */
    public final void a(@NotNull PhotosInfoModel itemData, @NotNull Activity activity) {
        Intrinsics.checkParameterIsNotNull(itemData, "itemData");
        Intrinsics.checkParameterIsNotNull(activity, "activity");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = new b.a(activity).a((ImageView) null, 0, new e(activity), itemData);
        ((PrivatePhotoPopupView) objectRef.element).a(new d(objectRef, activity, itemData));
        ((PrivatePhotoPopupView) objectRef.element).r();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r0v2, types: [com.niming.weipa.notice.PrivatePhotoDialogFragment, T] */
    public final void a(PrivatePhotoPopupView privatePhotoPopupView, Activity activity) {
        PhotosInfoModel data = privatePhotoPopupView.getPhotosInfoModel();
        Intrinsics.checkExpressionValueIsNotNull(data, "data");
        if (data.getIs_free_all() != 1) {
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = PrivatePhotoDialogFragment.a(data.getCoins());
            ((PrivatePhotoDialogFragment) objectRef.element).c(activity);
            ((PrivatePhotoDialogFragment) objectRef.element).a(new b(privatePhotoPopupView, objectRef, activity));
            ((PrivatePhotoDialogFragment) objectRef.element).a(new c(privatePhotoPopupView));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final h<Drawable> a(Context context, PhotosInfoModel photosInfoModel, int i) {
        if (com.niming.weipa.c.a.a(context)) {
            return null;
        }
        if (i == 0) {
            photosInfoModel.getImages().set(0, photosInfoModel.getImages().get(photosInfoModel.getImages().size() - 1));
        } else {
            photosInfoModel.getImages().set(i, photosInfoModel.getImages().get(i - 1));
        }
        String str = photosInfoModel.getImages().get(i);
        Intrinsics.checkExpressionValueIsNotNull(str, "itemData.images[index]");
        return com.niming.framework.image.a.c(context).a(str).a(j.f3828a);
    }

    public final void a(@NotNull String image_model, @NotNull String image_id, @NotNull String image_ceb) {
        Intrinsics.checkParameterIsNotNull(image_model, "image_model");
        Intrinsics.checkParameterIsNotNull(image_id, "image_id");
        Intrinsics.checkParameterIsNotNull(image_ceb, "image_ceb");
        com.niming.weipa.e.c.b().b(image_model, image_id, image_ceb, new a());
    }
}
