package com.one.cucumber.loading;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.support.p019v4.app.Fragment;
import android.widget.ImageView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.request.BaseRequestOptions;
import com.bumptech.glide.request.RequestOptions;
import com.bumptech.glide.request.target.SimpleTarget;
import com.bumptech.glide.request.transition.Transition;
import com.one.cucumber.C8614a;
import com.one.cucumber.p280d.C8928a;
import com.one.cucumber.utils.C10723w;
import com.previewlibrary.enitity.IThumbViewInfo;
import com.previewlibrary.enitity.ImageViewInfo;
import com.previewlibrary.p313a.AbstractC11287a;
import com.previewlibrary.p313a.AbstractC11288b;
import java.io.File;

/* loaded from: classes3.dex */
public class ZoomLoader implements AbstractC11287a {
    @Override // com.previewlibrary.p313a.AbstractC11287a
    public void clearMemory(@AbstractC0208af Context context) {
    }

    @Override // com.previewlibrary.p313a.AbstractC11287a
    public void displayGifImage(@AbstractC0208af Fragment fragment, @AbstractC0208af String str, ImageView imageView, @AbstractC0208af AbstractC11288b bVar) {
    }

    @Override // com.previewlibrary.p313a.AbstractC11287a
    public void onStop(@AbstractC0208af Fragment fragment) {
    }

    @Override // com.previewlibrary.p313a.AbstractC11287a
    public void displayImage(@AbstractC0208af Fragment fragment, @AbstractC0208af String str, ImageView imageView, @AbstractC0208af AbstractC11288b bVar) {
        Glide.with(fragment).asBitmap().load(Uri.parse(str)).into(imageView);
        bVar.mo33988a();
    }

    @Override // com.previewlibrary.p313a.AbstractC11287a
    public void displayImage(@AbstractC0208af final Context context, @AbstractC0208af final IThumbViewInfo iThumbViewInfo, final ImageView imageView, @AbstractC0208af AbstractC11288b bVar) {
        if (iThumbViewInfo instanceof ImageViewInfo) {
            Glide.with(context).asFile().load(iThumbViewInfo.mo34006a()).into((RequestBuilder<File>) new SimpleTarget<File>() { // from class: com.one.cucumber.loading.ZoomLoader.1
                @Override // com.bumptech.glide.request.target.Target
                public /* bridge */ /* synthetic */ void onResourceReady(@AbstractC0208af Object obj, @AbstractC0209ag Transition transition) {
                    onResourceReady((File) obj, (Transition<? super File>) transition);
                }

                @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
                public void onLoadStarted(@AbstractC0209ag Drawable drawable) {
                    super.onLoadStarted(drawable);
                }

                public void onResourceReady(@AbstractC0208af File file, @AbstractC0209ag Transition<? super File> transition) {
                    String k = C8928a.m41366k(iThumbViewInfo.mo34006a());
                    File f = C10723w.m36018f();
                    File file2 = new File(f, k + C10723w.f36415n);
                    if ((!file2.exists() && iThumbViewInfo.mo34006a().toLowerCase().endsWith("_eny.jpg")) || iThumbViewInfo.mo34006a().toLowerCase().endsWith("_eny.png") || iThumbViewInfo.mo34006a().toLowerCase().endsWith("_eny.jpeg") || iThumbViewInfo.mo34006a().toLowerCase().endsWith("_eny.webp")) {
                        C8928a.m41393a(file, file2, C8614a.m42024c());
                    }
                    if (iThumbViewInfo.mo34006a().toLowerCase().endsWith("_eny.jpg") || iThumbViewInfo.mo34006a().toLowerCase().endsWith("_eny.png") || iThumbViewInfo.mo34006a().toLowerCase().endsWith("_eny.jpeg")) {
                        Glide.with(context).asBitmap().load(file2).into(imageView);
                    } else if (iThumbViewInfo.mo34006a().toLowerCase().endsWith("_eny.webp")) {
                        Glide.with(context).load(file2).apply((BaseRequestOptions<?>) ZoomLoader.getRequestOptions()).into(imageView);
                    } else if (!iThumbViewInfo.mo34006a().toLowerCase().endsWith(".webp")) {
                        Glide.with(context).asBitmap().load(file).into(imageView);
                    }
                }

                @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
                public void onLoadFailed(@AbstractC0209ag Drawable drawable) {
                    super.onLoadFailed(drawable);
                }
            });
        }
        Glide.with(context).asBitmap().load(Uri.parse(iThumbViewInfo.mo34006a())).into(imageView);
        bVar.mo33988a();
    }

    public static RequestOptions getRequestOptions() {
        RequestOptions requestOptions = new RequestOptions();
        requestOptions.diskCacheStrategy(DiskCacheStrategy.DATA);
        return requestOptions;
    }
}
