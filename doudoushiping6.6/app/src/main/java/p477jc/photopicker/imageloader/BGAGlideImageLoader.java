package p477jc.photopicker.imageloader;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.support.annotation.AbstractC0209ag;
import android.support.annotation.AbstractC0242p;
import android.util.Log;
import android.widget.ImageView;
import co.tinode.tinodesdk.JCCoreInterface;
import p477jc.baseadapter.BGABaseAdapterUtil;
import p477jc.glide.Glide;
import p477jc.glide.RequestBuilder;
import p477jc.glide.load.DataSource;
import p477jc.glide.load.engine.GlideException;
import p477jc.glide.load.model.GlideUrl;
import p477jc.glide.request.RequestListener;
import p477jc.glide.request.RequestOptions;
import p477jc.glide.request.target.SimpleTarget;
import p477jc.glide.request.target.Target;
import p477jc.glide.request.transition.Transition;
import p477jc.photopicker.imageloader.BGAImageLoader;

/* renamed from: jc.photopicker.imageloader.BGAGlideImageLoader */
/* loaded from: classes.dex */
public class BGAGlideImageLoader extends BGAImageLoader {
    @Override // p477jc.photopicker.imageloader.BGAImageLoader
    public void display(final ImageView imageView, String str, @AbstractC0242p int i, @AbstractC0242p int i2, int i3, int i4, final BGAImageLoader.DisplayDelegate displayDelegate) {
        final String path = getPath(str);
        Activity activity = getActivity(imageView);
        if (path == null || !path.startsWith("http")) {
            Glide.with(activity).load(path).apply(new RequestOptions().placeholder(i).error(i2).override(i3, i4).dontAnimate()).listener(new RequestListener<Drawable>() { // from class: jc.photopicker.imageloader.BGAGlideImageLoader.2
                @Override // p477jc.glide.request.RequestListener
                public boolean onLoadFailed(@AbstractC0209ag GlideException glideException, Object obj, Target<Drawable> target, boolean z) {
                    return false;
                }

                public boolean onResourceReady(Drawable drawable, Object obj, Target<Drawable> target, DataSource dataSource, boolean z) {
                    BGAImageLoader.DisplayDelegate displayDelegate2 = displayDelegate;
                    if (displayDelegate2 == null) {
                        return false;
                    }
                    displayDelegate2.onSuccess(imageView, path);
                    return false;
                }
            }).into(imageView);
            return;
        }
        Glide.with(activity).load((Object) new GlideUrl(path, JCCoreInterface.getLazyHeaders())).apply(new RequestOptions().placeholder(i).error(i2).override(i3, i4).dontAnimate()).listener(new RequestListener<Drawable>() { // from class: jc.photopicker.imageloader.BGAGlideImageLoader.1
            @Override // p477jc.glide.request.RequestListener
            public boolean onLoadFailed(@AbstractC0209ag GlideException glideException, Object obj, Target<Drawable> target, boolean z) {
                return false;
            }

            public boolean onResourceReady(Drawable drawable, Object obj, Target<Drawable> target, DataSource dataSource, boolean z) {
                BGAImageLoader.DisplayDelegate displayDelegate2 = displayDelegate;
                if (displayDelegate2 == null) {
                    return false;
                }
                displayDelegate2.onSuccess(imageView, path);
                return false;
            }
        }).into(imageView);
    }

    @Override // p477jc.photopicker.imageloader.BGAImageLoader
    public void display(final ImageView imageView, byte[] bArr, int i, int i2, int i3, int i4, final BGAImageLoader.DisplayDelegate displayDelegate) {
        Glide.with(getActivity(imageView)).load(bArr).apply(new RequestOptions().placeholder(i).error(i2).override(i3, i4).dontAnimate()).thumbnail(0.1f).listener(new RequestListener<Drawable>() { // from class: jc.photopicker.imageloader.BGAGlideImageLoader.3
            @Override // p477jc.glide.request.RequestListener
            public boolean onLoadFailed(@AbstractC0209ag GlideException glideException, Object obj, Target<Drawable> target, boolean z) {
                return false;
            }

            public boolean onResourceReady(Drawable drawable, Object obj, Target<Drawable> target, DataSource dataSource, boolean z) {
                BGAImageLoader.DisplayDelegate displayDelegate2 = displayDelegate;
                if (displayDelegate2 == null) {
                    return false;
                }
                displayDelegate2.onSuccess(imageView, "");
                return false;
            }
        }).into(imageView);
    }

    @Override // p477jc.photopicker.imageloader.BGAImageLoader
    public void download(String str, final BGAImageLoader.DownloadDelegate downloadDelegate) {
        final String path = getPath(str);
        Log.e("BGAGlideImageLoader", "" + str);
        Glide.with(BGABaseAdapterUtil.getApp()).asBitmap().load(path).into((RequestBuilder<Bitmap>) new SimpleTarget<Bitmap>() { // from class: jc.photopicker.imageloader.BGAGlideImageLoader.4
            @Override // p477jc.glide.request.target.Target
            public /* bridge */ /* synthetic */ void onResourceReady(Object obj, Transition transition) {
                onResourceReady((Bitmap) obj, (Transition<? super Bitmap>) transition);
            }

            public void onResourceReady(Bitmap bitmap, Transition<? super Bitmap> transition) {
                BGAImageLoader.DownloadDelegate downloadDelegate2 = downloadDelegate;
                if (downloadDelegate2 != null) {
                    downloadDelegate2.onSuccess(path, bitmap);
                }
            }

            @Override // p477jc.glide.request.target.BaseTarget, p477jc.glide.request.target.Target
            public void onLoadFailed(@AbstractC0209ag Drawable drawable) {
                BGAImageLoader.DownloadDelegate downloadDelegate2 = downloadDelegate;
                if (downloadDelegate2 != null) {
                    downloadDelegate2.onFailed(path);
                }
            }
        });
    }

    @Override // p477jc.photopicker.imageloader.BGAImageLoader
    public void pause(Activity activity) {
        Glide.with(activity).pauseRequests();
    }

    @Override // p477jc.photopicker.imageloader.BGAImageLoader
    public void resume(Activity activity) {
        Glide.with(activity).resumeRequestsRecursive();
    }
}
