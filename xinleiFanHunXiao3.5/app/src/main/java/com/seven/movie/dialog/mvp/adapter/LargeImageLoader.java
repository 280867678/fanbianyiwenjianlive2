package com.seven.movie.dialog.mvp.adapter;

import android.content.Context;
import androidx.appcompat.content.res.AppCompatResources;
import com.bumptech.glide.Glide;
import com.github.piasy.biv.view.BigImageView;
import com.lxj.xpopup.interfaces.XPopupLargeImageLoader;
import com.seven.movie.commonres.C4053R;
import com.seven.movie.commonres.image.HImageConfig;
import com.slzhibo.library.p115ui.view.widget.matisse.internal.loader.AlbumLoader;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u001a\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\fH\u0016J \u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\bH\u0016J\u0010\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0012"}, m104d2 = {"Lcom/seven/movie/dialog/mvp/adapter/LargeImageLoader;", "Lcom/lxj/xpopup/interfaces/XPopupLargeImageLoader;", "()V", "cleanCache", "", "context", "Landroid/content/Context;", "view", "Lcom/github/piasy/biv/view/BigImageView;", "getImageFile", "Ljava/io/File;", AlbumLoader.COLUMN_URI, "", "loadImage", "position", "", "imageView", "releaseMemory", "module_dialog_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes11.dex */
public final class LargeImageLoader implements XPopupLargeImageLoader {
    @Override // com.lxj.xpopup.interfaces.XPopupLargeImageLoader
    public void loadImage(int i, @NotNull Object uri, @NotNull BigImageView imageView) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        String imgUrlOutside = HImageConfig.getImgUrlOutside(uri.toString());
        if (imgUrlOutside == null) {
            imgUrlOutside = "";
        }
        imageView.setFailureImage(AppCompatResources.getDrawable(imageView.getContext(), C4053R.mipmap.plh_failure_pic));
        new HImageConfig(imageView.getContext()).loadLargeImg(imageView, imgUrlOutside + "#progress");
    }

    @Override // com.lxj.xpopup.interfaces.XPopupLargeImageLoader
    @Nullable
    public File getImageFile(@NotNull Context context, @NotNull Object uri) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        try {
            return Glide.with(context).downloadOnly().load(uri).submit().get();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override // com.lxj.xpopup.interfaces.XPopupLargeImageLoader
    public void cleanCache(@NotNull Context context, @NotNull BigImageView view) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(view, "view");
        XPopupLargeImageLoader.CC.$default$cleanCache(this, context, view);
    }

    @Override // com.lxj.xpopup.interfaces.XPopupLargeImageLoader
    public void releaseMemory(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        XPopupLargeImageLoader.CC.$default$releaseMemory(this, context);
    }
}
