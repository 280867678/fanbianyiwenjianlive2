package com.seven.movie.dialog.mvp.adapter;

import android.content.Context;
import androidx.appcompat.content.res.AppCompatResources;
import com.bumptech.glide.Glide;
import com.github.piasy.biv.view.BigImageView;
import com.lxj.xpopup.interfaces.XPopupLargeImageLoader;
import com.lxj.xpopup.interfaces.XPopupLargeImageLoader.-CC;
import com.seven.movie.commonres.R$mipmap;
import com.seven.movie.commonres.image.HImageConfig;
import com.slzhibo.library.ui.view.widget.matisse.internal.loader.AlbumLoader;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u001a\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\fH\u0016J \u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\bH\u0016J\u0010\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0012"}, d2 = {"Lcom/seven/movie/dialog/mvp/adapter/LargeImageLoader;", "Lcom/lxj/xpopup/interfaces/XPopupLargeImageLoader;", "()V", "cleanCache", "", "context", "Landroid/content/Context;", "view", "Lcom/github/piasy/biv/view/BigImageView;", "getImageFile", "Ljava/io/File;", "uri", "", "loadImage", "position", "", "imageView", "releaseMemory", "module_dialog_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class LargeImageLoader implements XPopupLargeImageLoader {
    public void loadImage(int i, @NotNull Object obj, @NotNull BigImageView bigImageView) {
        Intrinsics.checkNotNullParameter(obj, AlbumLoader.COLUMN_URI);
        Intrinsics.checkNotNullParameter(bigImageView, "imageView");
        i = HImageConfig.getImgUrlOutside(obj.toString());
        if (i == 0) {
            i = "";
        }
        obj = new StringBuilder();
        obj.append(i);
        obj.append("#progress");
        i = obj.toString();
        bigImageView.setFailureImage(AppCompatResources.getDrawable(bigImageView.getContext(), R$mipmap.plh_failure_pic));
        new HImageConfig(bigImageView.getContext()).loadLargeImg(bigImageView, i);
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

    public void cleanCache(@NotNull Context context, @NotNull BigImageView bigImageView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bigImageView, "view");
        -CC.$default$cleanCache(this, context, bigImageView);
    }

    public void releaseMemory(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        -CC.$default$releaseMemory(this, context);
    }
}
