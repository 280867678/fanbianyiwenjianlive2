package com.gen.p060mh.webapp_extensions.matisse.engine.impl;

import android.annotation.SuppressLint;
import android.app.Application;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.widget.ImageView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.model.GlideUrl;
import com.bumptech.glide.request.BaseRequestOptions;
import com.bumptech.glide.request.RequestOptions;
import com.bumptech.glide.request.target.SimpleTarget;
import com.bumptech.glide.request.transition.Transition;
import com.gen.p060mh.webapp_extensions.WebApplication;
import com.gen.p060mh.webapp_extensions.matisse.engine.ImageEngine;
import com.gen.p060mh.webapps.utils.Logger;
import com.gen.p060mh.webapps.utils.Utils;
import com.p076mh.webappStart.android_plugin_impl.callback.CommonCallBack;
import com.p076mh.webappStart.util.MainHandler;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;

/* renamed from: com.gen.mh.webapp_extensions.matisse.engine.impl.GlideEngine */
public class GlideEngine implements ImageEngine {
    boolean isUseProxy = false;

    private void checkCache(String str) {
    }

    @Override // com.gen.p060mh.webapp_extensions.matisse.engine.ImageEngine
    public boolean supportAnimatedGif() {
        return true;
    }

    public GlideEngine() {
    }

    public GlideEngine(boolean z) {
        this.isUseProxy = z;
    }

    @Override // com.gen.p060mh.webapp_extensions.matisse.engine.ImageEngine
    public void init(Application application) {
        if (application != null && this.isUseProxy) {
            Glide.get(application).getRegistry().replace(GlideUrl.class, InputStream.class, new OurLoadFactory());
        }
    }

    @Override // com.gen.p060mh.webapp_extensions.matisse.engine.ImageEngine
    public void loadThumbnail(Context context, int i, Drawable drawable, ImageView imageView, Uri uri) {
        Logger.m1711i("glide load::" + uri.getPath());
        RequestOptions requestOptions = new RequestOptions();
        ((RequestOptions) ((RequestOptions) requestOptions.placeholder(drawable)).override(i, i)).centerCrop();
        Glide.with(context).asBitmap().load(uri).apply((BaseRequestOptions<?>) requestOptions).into(imageView);
    }

    @Override // com.gen.p060mh.webapp_extensions.matisse.engine.ImageEngine
    public void loadGifThumbnail(Context context, int i, Drawable drawable, ImageView imageView, Uri uri) {
        Logger.m1711i("glide load:" + uri.getPath());
        RequestOptions requestOptions = new RequestOptions();
        ((RequestOptions) ((RequestOptions) requestOptions.placeholder(drawable)).override(i, i)).centerCrop();
        Glide.with(context).asBitmap().load(uri).apply((BaseRequestOptions<?>) requestOptions).into(imageView);
    }

    @Override // com.gen.p060mh.webapp_extensions.matisse.engine.ImageEngine
    public void loadImage(Context context, int i, int i2, ImageView imageView, Uri uri) {
        Logger.m1711i("glide load:" + uri.getPath());
        RequestOptions requestOptions = new RequestOptions();
        ((RequestOptions) ((RequestOptions) ((RequestOptions) requestOptions.override(i, i2)).centerCrop()).priority(Priority.HIGH)).fitCenter();
        Glide.with(context).load(uri).apply((BaseRequestOptions<?>) requestOptions).into(imageView);
    }

    @Override // com.gen.p060mh.webapp_extensions.matisse.engine.ImageEngine
    public void loadGifImage(Context context, int i, int i2, ImageView imageView, Uri uri) {
        Logger.m1711i("glide load:" + uri.getPath());
        RequestOptions requestOptions = new RequestOptions();
        ((RequestOptions) ((RequestOptions) ((RequestOptions) requestOptions.override(i, i2)).centerCrop()).priority(Priority.HIGH)).fitCenter();
        Glide.with(context).asGif().load(uri).apply((BaseRequestOptions<?>) requestOptions).into(imageView);
    }

    @Override // com.gen.p060mh.webapp_extensions.matisse.engine.ImageEngine
    public void load(Context context, ImageView imageView, Uri uri) {
        Logger.m1711i("glide load:" + uri.getPath());
        Glide.with(context).load(uri).into(imageView);
    }

    @Override // com.gen.p060mh.webapp_extensions.matisse.engine.ImageEngine
    public void load(Context context, ImageView imageView, String str) {
        Logger.m1711i("glide load:" + str);
        Glide.with(context).load(str).into(imageView);
    }

    @Override // com.gen.p060mh.webapp_extensions.matisse.engine.ImageEngine
    public void load(final Context context, final ImageView imageView, final String str, boolean z) {
        if (z) {
            new Thread() {
                /* class com.gen.p060mh.webapp_extensions.matisse.engine.impl.GlideEngine.C14571 */

                public void run() {
                    byte[] downloadImage = Utils.downloadImage(context, str, true, true);
                    Bitmap decodeByteArray = BitmapFactory.decodeByteArray(downloadImage, 0, downloadImage.length);
                    if (imageView != null) {
                        MainHandler.getInstance().post(new Runnable(imageView, decodeByteArray) {
                            /* class com.gen.p060mh.webapp_extensions.matisse.engine.impl.$$Lambda$GlideEngine$1$3b1Jy7hjK_TaCBW6BWSGkB_qZfE */
                            private final /* synthetic */ ImageView f$0;
                            private final /* synthetic */ Bitmap f$1;

                            {
                                this.f$0 = r1;
                                this.f$1 = r2;
                            }

                            public final void run() {
                                this.f$0.setImageBitmap(this.f$1);
                            }
                        });
                    }
                }
            }.start();
        } else {
            load(context, imageView, str);
        }
    }

    @Override // com.gen.p060mh.webapp_extensions.matisse.engine.ImageEngine
    public void load(Context context, ImageView imageView, File file) {
        Logger.m1711i("glide load:" + file.getPath());
        Glide.with(context).load(file).into(imageView);
    }

    @Override // com.gen.p060mh.webapp_extensions.matisse.engine.ImageEngine
    public void load(Context context, ImageView imageView, int i) {
        Glide.with(context).load(Integer.valueOf(i)).into(imageView);
    }

    @Override // com.gen.p060mh.webapp_extensions.matisse.engine.ImageEngine
    public void load(Context context, ImageView imageView, String str, final CommonCallBack<Drawable> commonCallBack) {
        Logger.m1711i("glide load:" + str);
        Glide.with(context).load(str).into(new SimpleTarget<Drawable>() {
            /* class com.gen.p060mh.webapp_extensions.matisse.engine.impl.GlideEngine.C14582 */

            @Override // com.bumptech.glide.request.target.Target
            public /* bridge */ /* synthetic */ void onResourceReady(@NonNull Object obj, @Nullable Transition transition) {
                onResourceReady((Drawable) obj, (Transition<? super Drawable>) transition);
            }

            public void onResourceReady(@NonNull Drawable drawable, @Nullable Transition<? super Drawable> transition) {
                CommonCallBack commonCallBack;
                if (drawable != null && (commonCallBack = commonCallBack) != null) {
                    commonCallBack.onResult(drawable);
                }
            }
        });
    }

    @Override // com.gen.p060mh.webapp_extensions.matisse.engine.ImageEngine
    public void loadImage(Context context, String str, final CommonCallBack<Drawable> commonCallBack) {
        Glide.with(context).load(str).into(new SimpleTarget<Drawable>() {
            /* class com.gen.p060mh.webapp_extensions.matisse.engine.impl.GlideEngine.C14593 */

            @Override // com.bumptech.glide.request.target.Target
            public /* bridge */ /* synthetic */ void onResourceReady(@NonNull Object obj, @Nullable Transition transition) {
                onResourceReady((Drawable) obj, (Transition<? super Drawable>) transition);
            }

            public void onResourceReady(@NonNull Drawable drawable, @Nullable Transition<? super Drawable> transition) {
                CommonCallBack commonCallBack;
                if (drawable != null && (commonCallBack = commonCallBack) != null) {
                    commonCallBack.onResult(drawable);
                }
            }
        });
    }

    @Override // com.gen.p060mh.webapp_extensions.matisse.engine.ImageEngine
    public void loadImage(final Context context, final String str, final CommonCallBack<Drawable> commonCallBack, boolean z) {
        if (z) {
            new Thread() {
                /* class com.gen.p060mh.webapp_extensions.matisse.engine.impl.GlideEngine.C14604 */

                public void run() {
                    byte[] downloadImage = Utils.downloadImage(context, str, true, true);
                    MainHandler.getInstance().post(new Runnable(BitmapFactory.decodeByteArray(downloadImage, 0, downloadImage.length)) {
                        /* class com.gen.p060mh.webapp_extensions.matisse.engine.impl.$$Lambda$GlideEngine$4$zg3e1_nrod9pdvW6zyG596OHIg */
                        private final /* synthetic */ Bitmap f$1;

                        {
                            this.f$1 = r2;
                        }

                        public final void run() {
                            CommonCallBack.this.onResult(new BitmapDrawable(this.f$1));
                        }
                    });
                }
            }.start();
        } else {
            loadImage(context, str, commonCallBack);
        }
    }

    @Override // com.gen.p060mh.webapp_extensions.matisse.engine.ImageEngine
    public void load(Context context, String str, final CommonCallBack<byte[]> commonCallBack) {
        Glide.with(context).load(str).into(new SimpleTarget<Drawable>() {
            /* class com.gen.p060mh.webapp_extensions.matisse.engine.impl.GlideEngine.C14615 */

            @Override // com.bumptech.glide.request.target.Target
            public /* bridge */ /* synthetic */ void onResourceReady(@NonNull Object obj, @Nullable Transition transition) {
                onResourceReady((Drawable) obj, (Transition<? super Drawable>) transition);
            }

            public void onResourceReady(@NonNull Drawable drawable, @Nullable Transition<? super Drawable> transition) {
                if (drawable != null) {
                    Bitmap bitmap = ((BitmapDrawable) drawable).getBitmap();
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    bitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
                    commonCallBack.onResult(byteArrayOutputStream.toByteArray());
                }
            }
        });
    }

    @Override // com.gen.p060mh.webapp_extensions.matisse.engine.ImageEngine
    @SuppressLint({"CheckResult"})
    public void download(Context context, String str, final CommonCallBack<File> commonCallBack) {
        Logger.m1711i("glide load:" + str);
        Glide.with(context).load(str).downloadOnly(new SimpleTarget<File>() {
            /* class com.gen.p060mh.webapp_extensions.matisse.engine.impl.GlideEngine.C14626 */

            @Override // com.bumptech.glide.request.target.Target
            public /* bridge */ /* synthetic */ void onResourceReady(@NonNull Object obj, @Nullable Transition transition) {
                onResourceReady((File) obj, (Transition<? super File>) transition);
            }

            public void onResourceReady(@NonNull File file, @Nullable Transition<? super File> transition) {
                if (commonCallBack != null) {
                    MainHandler.getInstance().post(new Runnable(file) {
                        /* class com.gen.p060mh.webapp_extensions.matisse.engine.impl.$$Lambda$GlideEngine$6$3qmXuzWeV3yzuYKPu47uWwAL4UM */
                        private final /* synthetic */ File f$1;

                        {
                            this.f$1 = r2;
                        }

                        public final void run() {
                            CommonCallBack.this.onResult(this.f$1);
                        }
                    });
                }
            }
        });
    }

    @Override // com.gen.p060mh.webapp_extensions.matisse.engine.ImageEngine
    public void download(final Context context, final String str, final CommonCallBack<File> commonCallBack, boolean z) {
        if (z) {
            new Thread() {
                /* class com.gen.p060mh.webapp_extensions.matisse.engine.impl.GlideEngine.C14637 */

                public void run() {
                    byte[] downloadImage = Utils.downloadImage(context, str, true, true);
                    Bitmap decodeByteArray = BitmapFactory.decodeByteArray(downloadImage, 0, downloadImage.length);
                    File file = new File(WebApplication.getInstance().getApplication().getFilesDir(), System.currentTimeMillis() + ".png");
                    try {
                        FileOutputStream fileOutputStream = new FileOutputStream(file);
                        decodeByteArray.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
                        fileOutputStream.close();
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    MainHandler.getInstance().post(new Runnable(file) {
                        /* class com.gen.p060mh.webapp_extensions.matisse.engine.impl.$$Lambda$GlideEngine$7$zPAPCJBIcaOHhP7gxkGLQQ7ZH4 */
                        private final /* synthetic */ File f$1;

                        {
                            this.f$1 = r2;
                        }

                        public final void run() {
                            CommonCallBack.this.onResult(this.f$1);
                        }
                    });
                }
            }.start();
        } else {
            download(context, str, commonCallBack);
        }
    }
}
