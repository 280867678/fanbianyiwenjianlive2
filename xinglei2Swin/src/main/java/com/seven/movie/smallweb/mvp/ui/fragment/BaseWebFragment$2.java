package com.seven.movie.smallweb.mvp.ui.fragment;

import android.net.Uri;
import android.util.Log;
import com.bumptech.glide.Glide;
import com.cgfay.scan.engine.MediaScanEngine;
import com.cgfay.scan.listener.OnCaptureListener;
import com.cgfay.scan.listener.OnMediaSelectedListener;
import com.cgfay.scan.loader.impl.GlideMediaLoader;
import com.cgfay.scan.model.MimeType;
import com.gen.mh.webapps.Plugin.PluginCallback;
import com.jess.arms.utils.PermissionUtil.RequestPermission;
import com.slzhibo.library.ui.view.widget.matisse.internal.loader.AlbumLoader;
import java.util.List;

class BaseWebFragment$2 implements RequestPermission {
    final /* synthetic */ BaseWebFragment this$0;
    final /* synthetic */ boolean val$enableGif;
    final /* synthetic */ boolean val$enableImage;
    final /* synthetic */ boolean val$enableVideo;
    final /* synthetic */ PluginCallback val$pluginCallback;

    BaseWebFragment$2(BaseWebFragment baseWebFragment, boolean z, boolean z2, boolean z3, PluginCallback pluginCallback) {
        this.this$0 = baseWebFragment;
        this.val$enableImage = z;
        this.val$enableVideo = z2;
        this.val$enableGif = z3;
        this.val$pluginCallback = pluginCallback;
    }

    public void onRequestPermissionSuccess() {
        MediaScanEngine.from(this.this$0.getActivity()).setMimeTypes(MimeType.ofAll()).ImageLoader(new GlideMediaLoader()).spanCount(4).showCapture(true).showImage(this.val$enableImage).showVideo(this.val$enableVideo).enableSelectGif(this.val$enableGif).setCaptureListener(new OnCaptureListener() {
            public void onCapture() {
            }
        }).setMediaSelectedListener(new OnMediaSelectedListener() {
            public void onSelected(List<Uri> list, List<String> list2, boolean z) {
                if (!z) {
                    z = new StringBuilder();
                    z.append(AlbumLoader.COLUMN_URI);
                    z.append(list.toString());
                    Log.e("uriList", z.toString());
                    Glide.with(BaseWebFragment$2.this.this$0.getContext()).load((String) list2.get(false)).into(new BaseWebFragment$2$1$1(this));
                }
            }
        }).scanMedia();
    }

    public void onRequestPermissionFailure(List<String> list) {
        BaseWebFragment.access$000(this.this$0, "相册权限缺失，无法访问相册");
    }
}
