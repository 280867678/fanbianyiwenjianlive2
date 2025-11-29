package com.seven.movie.smallweb.mvp.p105ui.fragment;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import com.alipay.sdk.util.C1050l;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.request.target.SimpleTarget;
import com.bumptech.glide.request.transition.Transition;
import com.cgfay.scan.engine.MediaScanEngine;
import com.cgfay.scan.listener.OnCaptureListener;
import com.cgfay.scan.listener.OnMediaSelectedListener;
import com.cgfay.scan.loader.impl.GlideMediaLoader;
import com.cgfay.scan.model.MimeType;
import com.gen.p031mh.webapp_extensions.fragments.MainFragment;
import com.gen.p031mh.webapps.Plugin;
import com.google.gson.Gson;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.utils.DeviceUtils;
import com.jess.arms.utils.PermissionUtil;
import com.seven.movie.commonres.utils.BitmapUtil;
import com.seven.movie.commonres.widget.dialog.JumpDialog;
import com.seven.movie.smallweb.mvp.p105ui.fragment.BaseWebFragment;
import com.seven.movie.smallweb.plugin.AppToolsPlugin;
import com.seven.movie.smallweb.plugin.ClosePlugin;
import com.seven.movie.smallweb.plugin.DownloadImagePlugin;
import com.seven.movie.smallweb.plugin.HttpHeaderPlugin;
import com.seven.movie.smallweb.plugin.OpenURLPlugin;
import com.seven.movie.smallweb.plugin.PickImagePlugin;
import com.seven.movie.smallweb.plugin.PotatoUrlPlugin;
import com.seven.movie.smallweb.plugin.QuitPlugin;
import com.seven.movie.smallweb.plugin.UserInfoPlugin;
import com.seven.movie.smallweb.plugin.UserLoginPlugin;
import com.slzhibo.library.p115ui.view.widget.matisse.internal.loader.AlbumLoader;
import java.util.HashMap;
import java.util.List;
import me.jessyan.autosize.internal.CancelAdapt;
import timber.log.Timber;

/* renamed from: com.seven.movie.smallweb.mvp.ui.fragment.BaseWebFragment */
/* loaded from: classes4.dex */
public class BaseWebFragment extends MainFragment implements CancelAdapt {
    Plugin.PluginCallback callback;
    private JumpDialog jumpDialog;
    protected IRepositoryManager mRepositoryManager;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void lambda$refreshData$0(Object obj) {
    }

    @Override // com.gen.p031mh.webapp_extensions.fragments.MainFragment, androidx.fragment.app.Fragment
    public void onHiddenChanged(boolean z) {
    }

    public void openUrl(String str) {
    }

    public void toLogin() {
    }

    @Override // com.gen.p031mh.webapp_extensions.fragments.MainFragment, com.gen.p031mh.webapp_extensions.fragments.WebAppFragment, com.gen.p031mh.webapps.WebViewLaunchFragment, com.gen.p031mh.webapps.listener.IWebFragmentController
    public void initializerPlugins() {
        super.initializerPlugins();
        registerPlugin(new HttpHeaderPlugin());
        registerPlugin(new UserInfoPlugin());
        registerPlugin(new OpenURLPlugin());
        registerPlugin(new QuitPlugin());
        registerPlugin(new PotatoUrlPlugin());
        registerPlugin(new UserLoginPlugin());
        registerPlugin(new ClosePlugin());
        registerPlugin(new DownloadImagePlugin());
        registerPlugin(new PickImagePlugin());
        registerPlugin(new AppToolsPlugin());
    }

    @Override // com.gen.p031mh.webapp_extensions.fragments.WebAppFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
    }

    public void shareResult() {
        HashMap hashMap = new HashMap();
        hashMap.put("code", 0);
        Timber.m27w(" shareResult======\n" + new Gson().toJson(hashMap), new Object[0]);
        this.callback.response(new Gson().toJson(hashMap));
    }

    @Override // com.gen.p031mh.webapps.WebViewLaunchFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
    }

    @Override // com.gen.p031mh.webapps.WebViewLaunchFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
    }

    public void refreshData() {
        executeEvent("refreshData", new HashMap(), $$Lambda$BaseWebFragment$Dm4AiRCkFm_bT7t_DdoCTco45zw.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.seven.movie.smallweb.mvp.ui.fragment.BaseWebFragment$1 */
    /* loaded from: classes4.dex */
    public class C55541 implements PermissionUtil.RequestPermission {
        final /* synthetic */ String val$url;

        C55541(String str) {
            this.val$url = str;
        }

        @Override // com.jess.arms.utils.PermissionUtil.RequestPermission
        public void onRequestPermissionSuccess() {
            FragmentActivity activity = BaseWebFragment.this.getActivity();
            final String str = this.val$url;
            activity.runOnUiThread(new Runnable() { // from class: com.seven.movie.smallweb.mvp.ui.fragment.-$$Lambda$BaseWebFragment$1$cOrNx7Xqvj7uhK43iLTLIbuTqGQ
                @Override // java.lang.Runnable
                public final void run() {
                    BaseWebFragment.C55541.this.lambda$onRequestPermissionSuccess$0$BaseWebFragment$1(str);
                }
            });
        }

        public /* synthetic */ void lambda$onRequestPermissionSuccess$0$BaseWebFragment$1(String str) {
            Glide.with(BaseWebFragment.this.getContext()).load(str).into((RequestBuilder<Drawable>) new SimpleTarget<Drawable>() { // from class: com.seven.movie.smallweb.mvp.ui.fragment.BaseWebFragment.1.1
                @Override // com.bumptech.glide.request.target.Target
                public /* bridge */ /* synthetic */ void onResourceReady(@NonNull Object obj, @Nullable Transition transition) {
                    onResourceReady((Drawable) obj, (Transition<? super Drawable>) transition);
                }

                public void onResourceReady(@NonNull Drawable drawable, @Nullable Transition<? super Drawable> transition) {
                    BitmapUtil.save2Album(BaseWebFragment.scanForActivity(BaseWebFragment.this.getContext()), BitmapUtil.drawableToBitmap(drawable));
                }
            });
        }

        @Override // com.jess.arms.utils.PermissionUtil.RequestPermission
        public void onRequestPermissionFailure(List<String> list) {
            BaseWebFragment.this.showPermissionSettingDialog("存储权限缺失，无法保存到相册");
        }
    }

    public void downloadImage(String str) {
        if (str != null) {
            PermissionUtil.externalStorage(AppManager.getAppManager().getTopActivity(), new C55541(str));
        }
    }

    public static Activity scanForActivity(Context context) {
        if (context == null) {
            return null;
        }
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (context instanceof ContextWrapper) {
            return scanForActivity(((ContextWrapper) context).getBaseContext());
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.seven.movie.smallweb.mvp.ui.fragment.BaseWebFragment$2 */
    /* loaded from: classes4.dex */
    public class C55562 implements PermissionUtil.RequestPermission {
        final /* synthetic */ boolean val$enableGif;
        final /* synthetic */ boolean val$enableImage;
        final /* synthetic */ boolean val$enableVideo;
        final /* synthetic */ Plugin.PluginCallback val$pluginCallback;

        C55562(boolean z, boolean z2, boolean z3, Plugin.PluginCallback pluginCallback) {
            this.val$enableImage = z;
            this.val$enableVideo = z2;
            this.val$enableGif = z3;
            this.val$pluginCallback = pluginCallback;
        }

        @Override // com.jess.arms.utils.PermissionUtil.RequestPermission
        public void onRequestPermissionSuccess() {
            MediaScanEngine.from(BaseWebFragment.this.getActivity()).setMimeTypes(MimeType.ofAll()).ImageLoader(new GlideMediaLoader()).spanCount(4).showCapture(true).showImage(this.val$enableImage).showVideo(this.val$enableVideo).enableSelectGif(this.val$enableGif).setCaptureListener(new OnCaptureListener() { // from class: com.seven.movie.smallweb.mvp.ui.fragment.BaseWebFragment.2.2
                @Override // com.cgfay.scan.listener.OnCaptureListener
                public void onCapture() {
                }
            }).setMediaSelectedListener(new OnMediaSelectedListener() { // from class: com.seven.movie.smallweb.mvp.ui.fragment.BaseWebFragment.2.1
                @Override // com.cgfay.scan.listener.OnMediaSelectedListener
                public void onSelected(List<Uri> list, List<String> list2, boolean z) {
                    if (!z) {
                        Log.e("uriList", AlbumLoader.COLUMN_URI + list.toString());
                        Glide.with(BaseWebFragment.this.getContext()).load(list2.get(0)).into((RequestBuilder<Drawable>) new SimpleTarget<Drawable>() { // from class: com.seven.movie.smallweb.mvp.ui.fragment.BaseWebFragment.2.1.1
                            @Override // com.bumptech.glide.request.target.Target
                            public /* bridge */ /* synthetic */ void onResourceReady(@NonNull Object obj, @Nullable Transition transition) {
                                onResourceReady((Drawable) obj, (Transition<? super Drawable>) transition);
                            }

                            public void onResourceReady(@NonNull Drawable drawable, @Nullable Transition<? super Drawable> transition) {
                                String imgBase64 = BitmapUtil.getImgBase64(BitmapUtil.drawableToBitmap(drawable));
                                HashMap hashMap = new HashMap();
                                hashMap.put("code", 0);
                                hashMap.put("data", imgBase64);
                                hashMap.put("mime-type", "image/png");
                                Log.e(C1050l.f661c, "result:" + imgBase64);
                                C55562.this.val$pluginCallback.response(hashMap);
                            }
                        });
                    }
                }
            }).scanMedia();
        }

        @Override // com.jess.arms.utils.PermissionUtil.RequestPermission
        public void onRequestPermissionFailure(List<String> list) {
            BaseWebFragment.this.showPermissionSettingDialog("相册权限缺失，无法访问相册");
        }
    }

    public void scanMedia(boolean z, boolean z2, boolean z3, Plugin.PluginCallback pluginCallback) {
        PermissionUtil.launchCamera(getContext(), new C55562(z2, z3, z, pluginCallback));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showPermissionSettingDialog(String str) {
        JumpDialog jumpDialog = this.jumpDialog;
        if (jumpDialog == null) {
            this.jumpDialog = new JumpDialog(getActivity());
            return;
        }
        jumpDialog.setTitle("温馨提示");
        this.jumpDialog.setContent(str);
        this.jumpDialog.setRightText("立即设置");
        this.jumpDialog.setLeftText("以后再说");
        this.jumpDialog.onConfirmClickListener(new View.OnClickListener() { // from class: com.seven.movie.smallweb.mvp.ui.fragment.BaseWebFragment.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                DeviceUtils.startAppSetting(BaseWebFragment.this.getActivity());
            }
        });
        this.jumpDialog.show();
    }
}
