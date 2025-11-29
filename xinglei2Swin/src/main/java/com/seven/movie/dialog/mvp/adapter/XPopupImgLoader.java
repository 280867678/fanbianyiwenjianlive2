package com.seven.movie.dialog.mvp.adapter;

import android.app.Activity;
import android.content.Context;
import android.widget.ImageView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.load.DecodeFormat;
import com.bumptech.glide.request.RequestOptions;
import com.jess.arms.HGlideUrl;
import com.jess.arms.http.imageloader.glide.GlideApp;
import com.jess.arms.http.imageloader.glide.ProgressInterceptor;
import com.jess.arms.integration.AppManager;
import com.jess.arms.utils.ArmsUtils;
import com.jess.arms.utils.DeviceUtils;
import com.lxj.xpopup.interfaces.XPopupImageLoader;
import com.lxj.xpopup.interfaces.XPopupImageLoader.-CC;
import com.lxj.xpopup.widget.PagerImgLoadingView;
import com.seven.movie.commonres.image.HImageConfig;
import com.seven.movie.commonsdk.imgaEngine.config.CommonImageConfigImpl;
import com.slzhibo.library.ui.view.widget.matisse.internal.loader.AlbumLoader;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref.ObjectRef;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u001a\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\fH\u0016J \u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u0010\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0013"}, d2 = {"Lcom/seven/movie/dialog/mvp/adapter/XPopupImgLoader;", "Lcom/lxj/xpopup/interfaces/XPopupImageLoader;", "()V", "cleanCache", "", "context", "Landroid/content/Context;", "view", "Landroid/widget/ImageView;", "getImageFile", "Ljava/io/File;", "uri", "", "loadImage", "position", "", "pagerImgLoadingView", "Lcom/lxj/xpopup/widget/PagerImgLoadingView;", "releaseMemory", "module_dialog_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class XPopupImgLoader implements XPopupImageLoader {
    public void loadImage(int i, @NotNull Object obj, @NotNull PagerImgLoadingView pagerImgLoadingView) {
        Intrinsics.checkNotNullParameter(obj, AlbumLoader.COLUMN_URI);
        Intrinsics.checkNotNullParameter(pagerImgLoadingView, "pagerImgLoadingView");
        i = new ObjectRef();
        obj = HImageConfig.getImgUrlOutside(obj.toString());
        if (obj == null) {
            obj = "";
        }
        i.element = obj;
        obj = new StringBuilder();
        obj.append((String) i.element);
        obj.append("#progress");
        i.element = obj.toString();
        obj = new HGlideUrl((String) i.element);
        ProgressInterceptor.addListener((String) i.element, new XPopupImgLoader$loadImage$1(pagerImgLoadingView));
        AppManager appManager = AppManager.getAppManager();
        String str = "AppManager.getAppManager()";
        Intrinsics.checkNotNullExpressionValue(appManager, str);
        Context topActivity = appManager.getTopActivity();
        Intrinsics.checkNotNull(topActivity);
        Intrinsics.checkNotNullExpressionValue(topActivity, "AppManager.getAppManager().topActivity!!");
        int screenWidth = (int) DeviceUtils.getScreenWidth(topActivity);
        AppManager appManager2 = AppManager.getAppManager();
        Intrinsics.checkNotNullExpressionValue(appManager2, str);
        Activity topActivity2 = appManager2.getTopActivity();
        Intrinsics.checkNotNull(topActivity2);
        GlideApp.with(topActivity2).load(obj).thumbnail(new RequestBuilder[0]).apply(((RequestOptions) new RequestOptions().override(screenWidth)).format(DecodeFormat.PREFER_RGB_565)).into(new XPopupImgLoader$loadImage$2(i, pagerImgLoadingView, pagerImgLoadingView.getPvImg()));
    }

    @Nullable
    public File getImageFile(@NotNull Context context, @NotNull Object obj) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(obj, AlbumLoader.COLUMN_URI);
        try {
            return (File) Glide.with(context).downloadOnly().load(obj).submit().get();
        } catch (Context context2) {
            context2.printStackTrace();
            return null;
        }
    }

    public void cleanCache(@NotNull Context context, @NotNull ImageView imageView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(imageView, "view");
        -CC.$default$cleanCache(this, context, imageView);
        ArmsUtils.obtainAppComponentFromContext(context).imageLoader().clear(context, CommonImageConfigImpl.builder().imageView(imageView).isClearMemory(true).build());
    }

    public void releaseMemory(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        -CC.$default$releaseMemory(this, context);
        Observable.just(Integer.valueOf(0)).observeOn(AndroidSchedulers.mainThread()).subscribe(new XPopupImgLoader$releaseMemory$1(context));
    }
}
