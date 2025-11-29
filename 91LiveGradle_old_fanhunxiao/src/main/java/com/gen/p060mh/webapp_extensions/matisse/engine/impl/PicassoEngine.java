package com.gen.p060mh.webapp_extensions.matisse.engine.impl;

import android.app.Application;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.widget.ImageView;
import com.gen.p060mh.webapp_extensions.WebApplication;
import com.gen.p060mh.webapp_extensions.matisse.engine.ImageEngine;
import com.gen.p060mh.webapp_extensions.matisse.engine.impl.PicassoEngine;
import com.gen.p060mh.webapps.utils.Logger;
import com.gen.p060mh.webapps.utils.Utils;
import com.p076mh.webappStart.android_plugin_impl.callback.CommonCallBack;
import com.p076mh.webappStart.util.MainHandler;
import com.squareup.picasso.Picasso;
import com.squareup.picasso.Target;
import java.io.File;
import java.io.FileOutputStream;
import java.net.URLDecoder;

/* renamed from: com.gen.mh.webapp_extensions.matisse.engine.impl.PicassoEngine */
public class PicassoEngine implements ImageEngine {
    boolean isUseProxy = false;

    @Override // com.gen.p060mh.webapp_extensions.matisse.engine.ImageEngine
    public void load(Context context, String str, CommonCallBack<byte[]> commonCallBack) {
    }

    @Override // com.gen.p060mh.webapp_extensions.matisse.engine.ImageEngine
    public boolean supportAnimatedGif() {
        return false;
    }

    public PicassoEngine() {
    }

    public PicassoEngine(boolean z) {
        this.isUseProxy = z;
    }

    @Override // com.gen.p060mh.webapp_extensions.matisse.engine.ImageEngine
    public void init(Application application) {
        if (application != null && this.isUseProxy) {
            Picasso.setSingletonInstance(new Picasso.Builder(application).downloader(new OurDownloader()).build());
        }
    }

    @Override // com.gen.p060mh.webapp_extensions.matisse.engine.ImageEngine
    public void loadThumbnail(Context context, int i, Drawable drawable, ImageView imageView, Uri uri) {
        Logger.m1711i("picasso load:" + uri.getPath());
        Picasso.get().load(uri).placeholder(drawable).resize(i, i).centerCrop().into(imageView);
    }

    @Override // com.gen.p060mh.webapp_extensions.matisse.engine.ImageEngine
    public void loadGifThumbnail(Context context, int i, Drawable drawable, ImageView imageView, Uri uri) {
        loadThumbnail(context, i, drawable, imageView, uri);
    }

    @Override // com.gen.p060mh.webapp_extensions.matisse.engine.ImageEngine
    public void loadImage(Context context, int i, int i2, ImageView imageView, Uri uri) {
        Logger.m1711i("picasso load:" + uri.getPath());
        Picasso.get().load(uri).resize(i, i2).priority(Picasso.Priority.HIGH).centerInside().into(imageView);
    }

    @Override // com.gen.p060mh.webapp_extensions.matisse.engine.ImageEngine
    public void loadGifImage(Context context, int i, int i2, ImageView imageView, Uri uri) {
        Logger.m1711i("picasso load:" + uri.getPath());
        loadImage(context, i, i2, imageView, uri);
    }

    @Override // com.gen.p060mh.webapp_extensions.matisse.engine.ImageEngine
    public void load(Context context, ImageView imageView, Uri uri) {
        Logger.m1711i("picasso load:" + uri.getPath());
        Picasso.get().load(uri).into(imageView);
    }

    @Override // com.gen.p060mh.webapp_extensions.matisse.engine.ImageEngine
    public void load(Context context, ImageView imageView, String str) {
        Logger.m1711i("picasso load:" + str);
        Picasso.get().load(str).into(imageView);
    }

    @Override // com.gen.p060mh.webapp_extensions.matisse.engine.ImageEngine
    public void load(final Context context, final ImageView imageView, final String str, boolean z) {
        if (z) {
            new Thread() {
                /* class com.gen.p060mh.webapp_extensions.matisse.engine.impl.PicassoEngine.C14661 */

                public void run() {
                    byte[] downloadImage = Utils.downloadImage(context, str, true, true);
                    Bitmap decodeByteArray = BitmapFactory.decodeByteArray(downloadImage, 0, downloadImage.length);
                    if (imageView != null) {
                        MainHandler.getInstance().post(new Runnable(imageView, decodeByteArray) {
                            /* class com.gen.p060mh.webapp_extensions.matisse.engine.impl.$$Lambda$PicassoEngine$1$09Y8TX1F9y4voMvBrP2tgvccA */
                            private final /* synthetic */ ImageView f$0;
                            private final /* synthetic */ Bitmap f$1;

                            {
                                this.f$0 = r1;
                                this.f$1 = r2;
                            }

                            public final void run() {
                                PicassoEngine.C14661.lambda$run$0(this.f$0, this.f$1);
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
        Logger.m1711i("picasso load:" + file.getPath());
        Picasso.get().load(file).into(imageView);
    }

    @Override // com.gen.p060mh.webapp_extensions.matisse.engine.ImageEngine
    public void load(Context context, ImageView imageView, int i) {
        Logger.m1711i("picasso load:" + i);
        Picasso.get().load(i).into(imageView);
    }

    @Override // com.gen.p060mh.webapp_extensions.matisse.engine.ImageEngine
    public void load(final Context context, ImageView imageView, String str, final CommonCallBack<Drawable> commonCallBack) {
        Logger.m1711i("picasso load:" + str);
        Picasso.get().load(str).into(new Target() {
            /* class com.gen.p060mh.webapp_extensions.matisse.engine.impl.PicassoEngine.C14672 */

            public void onPrepareLoad(Drawable drawable) {
            }

            public void onBitmapLoaded(Bitmap bitmap, Picasso.LoadedFrom loadedFrom) {
                if (bitmap != null) {
                    BitmapDrawable bitmapDrawable = new BitmapDrawable(context.getResources(), bitmap);
                    CommonCallBack commonCallBack = commonCallBack;
                    if (commonCallBack != null) {
                        commonCallBack.onResult(bitmapDrawable);
                    }
                }
            }

            public void onBitmapFailed(Exception exc, Drawable drawable) {
                CommonCallBack commonCallBack = commonCallBack;
                if (commonCallBack != null) {
                    commonCallBack.onFailure(exc);
                }
            }
        });
    }

    @Override // com.gen.p060mh.webapp_extensions.matisse.engine.ImageEngine
    public void loadImage(final Context context, String str, final CommonCallBack<Drawable> commonCallBack) {
        Picasso.get().load(str).into(new Target() {
            /* class com.gen.p060mh.webapp_extensions.matisse.engine.impl.PicassoEngine.C14683 */

            public void onPrepareLoad(Drawable drawable) {
            }

            public void onBitmapLoaded(Bitmap bitmap, Picasso.LoadedFrom loadedFrom) {
                if (bitmap != null) {
                    BitmapDrawable bitmapDrawable = new BitmapDrawable(context.getResources(), bitmap);
                    CommonCallBack commonCallBack = commonCallBack;
                    if (commonCallBack != null) {
                        commonCallBack.onResult(bitmapDrawable);
                    }
                }
            }

            public void onBitmapFailed(Exception exc, Drawable drawable) {
                CommonCallBack commonCallBack = commonCallBack;
                if (commonCallBack != null) {
                    commonCallBack.onFailure(exc);
                }
            }
        });
    }

    @Override // com.gen.p060mh.webapp_extensions.matisse.engine.ImageEngine
    public void loadImage(final Context context, final String str, final CommonCallBack<Drawable> commonCallBack, boolean z) {
        if (z) {
            new Thread() {
                /* class com.gen.p060mh.webapp_extensions.matisse.engine.impl.PicassoEngine.C14694 */

                public void run() {
                    byte[] downloadImage = Utils.downloadImage(context, str, true, true);
                    MainHandler.getInstance().post(new Runnable(BitmapFactory.decodeByteArray(downloadImage, 0, downloadImage.length)) {
                        /* class com.gen.p060mh.webapp_extensions.matisse.engine.impl.$$Lambda$PicassoEngine$4$ngv531HU57IY7rCkmVDZHc7GBHU */
                        private final /* synthetic */ Bitmap f$1;

                        {
                            this.f$1 = r2;
                        }

                        public final void run() {
                            PicassoEngine.C14694.lambda$run$0(CommonCallBack.this, this.f$1);
                        }
                    });
                }
            }.start();
        } else {
            loadImage(context, str, commonCallBack);
        }
    }

    @Override // com.gen.p060mh.webapp_extensions.matisse.engine.ImageEngine
    public void download(Context context, String str, final CommonCallBack<File> commonCallBack) {
        String decode = URLDecoder.decode(str);
        Logger.m1711i("picasso download " + decode);
        Picasso.get().load(Uri.parse(decode)).into(new Target() {
            /* class com.gen.p060mh.webapp_extensions.matisse.engine.impl.PicassoEngine.C14705 */

            public void onPrepareLoad(Drawable drawable) {
            }

            public void onBitmapLoaded(Bitmap bitmap, Picasso.LoadedFrom loadedFrom) {
                File file = new File(WebApplication.getInstance().getApplication().getFilesDir(), System.currentTimeMillis() + ".png");
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    bitmap.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
                    fileOutputStream.close();
                } catch (Exception e) {
                    e.printStackTrace();
                }
                if (commonCallBack != null) {
                    MainHandler.getInstance().post(new Runnable(file) {
                        /* class com.gen.p060mh.webapp_extensions.matisse.engine.impl.$$Lambda$PicassoEngine$5$xFJHRmtGY0yQUVOnzexRf_d9c */
                        private final /* synthetic */ File f$1;

                        {
                            this.f$1 = r2;
                        }

                        public final void run() {
                            PicassoEngine.C14705.lambda$onBitmapLoaded$0(CommonCallBack.this, this.f$1);
                        }
                    });
                }
            }

            public void onBitmapFailed(Exception exc, Drawable drawable) {
                exc.printStackTrace();
                if (commonCallBack != null) {
                    MainHandler.getInstance().post(new Runnable(exc) {
                        /* class com.gen.p060mh.webapp_extensions.matisse.engine.impl.$$Lambda$PicassoEngine$5$ARl495mB4PoiG2p2Sulm9OlHBb4 */
                        private final /* synthetic */ Exception f$1;

                        {
                            this.f$1 = r2;
                        }

                        public final void run() {
                            PicassoEngine.C14705.lambda$onBitmapFailed$1(CommonCallBack.this, this.f$1);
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
                /* class com.gen.p060mh.webapp_extensions.matisse.engine.impl.PicassoEngine.C14716 */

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
                        /* class com.gen.p060mh.webapp_extensions.matisse.engine.impl.$$Lambda$PicassoEngine$6$zt0qWLjgtULLM0Tzi3JsKJJ5bEs */
                        private final /* synthetic */ File f$1;

                        {
                            this.f$1 = r2;
                        }

                        public final void run() {
                            PicassoEngine.C14716.lambda$run$0(CommonCallBack.this, this.f$1);
                        }
                    });
                }
            }.start();
        } else {
            download(context, str, commonCallBack);
        }
    }
}
