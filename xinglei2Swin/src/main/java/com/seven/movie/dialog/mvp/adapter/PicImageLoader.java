package com.seven.movie.dialog.mvp.adapter;

import android.content.Context;
import android.widget.ImageView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.request.RequestOptions;
import com.lxj.xpopup.interfaces.XPopupImageLoader;
import com.lxj.xpopup.interfaces.XPopupImageLoader.-CC;
import com.lxj.xpopup.widget.PagerImgLoadingView;
import com.seven.movie.commonres.R$mipmap;
import com.slzhibo.library.ui.view.widget.matisse.internal.loader.AlbumLoader;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u001a\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0003H\u0016J \u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u000fH\u0016R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/seven/movie/dialog/mvp/adapter/PicImageLoader;", "Lcom/lxj/xpopup/interfaces/XPopupImageLoader;", "url", "", "(Ljava/lang/Object;)V", "getImageFile", "Ljava/io/File;", "context", "Landroid/content/Context;", "uri", "loadImage", "", "position", "", "imageView", "Lcom/lxj/xpopup/widget/PagerImgLoadingView;", "module_dialog_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class PicImageLoader implements XPopupImageLoader {
    private Object url;

    public /* synthetic */ void cleanCache(Context context, ImageView imageView) {
        -CC.$default$cleanCache(this, context, imageView);
    }

    public /* synthetic */ void releaseMemory(Context context) {
        -CC.$default$releaseMemory(this, context);
    }

    public PicImageLoader(@Nullable Object obj) {
        this.url = obj;
    }

    public void loadImage(int i, @NotNull Object obj, @NotNull PagerImgLoadingView pagerImgLoadingView) {
        Intrinsics.checkNotNullParameter(obj, AlbumLoader.COLUMN_URI);
        Intrinsics.checkNotNullParameter(pagerImgLoadingView, "imageView");
        Glide.with(pagerImgLoadingView).load(this.url).apply(((RequestOptions) new RequestOptions().placeholder(R$mipmap.rchg_record_plh)).override(Integer.MIN_VALUE)).into(pagerImgLoadingView.getPvImg());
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
}
