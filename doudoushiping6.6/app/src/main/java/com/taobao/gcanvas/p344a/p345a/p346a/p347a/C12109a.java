package com.taobao.gcanvas.p344a.p345a.p346a.p347a;

import android.content.Context;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import com.facebook.common.executors.CallerThreadExecutor;
import com.facebook.common.references.CloseableReference;
import com.facebook.datasource.DataSource;
import com.facebook.datasource.DataSubscriber;
import com.facebook.drawee.backends.pipeline.DraweeConfig;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.imagepipeline.common.RotationOptions;
import com.facebook.imagepipeline.core.ImagePipelineConfig;
import com.facebook.imagepipeline.image.CloseableBitmap;
import com.facebook.imagepipeline.image.CloseableImage;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.taobao.gcanvas.p344a.p345a.AbstractC12107a;

/* renamed from: com.taobao.gcanvas.a.a.a.a.a */
/* loaded from: classes5.dex */
public class C12109a implements AbstractC12107a {

    /* renamed from: a */
    private static final String f41084a = "a";

    /* renamed from: b */
    private ImagePipelineConfig f41085b;

    /* renamed from: c */
    private DraweeConfig f41086c;

    /* renamed from: d */
    private Handler f41087d;

    public C12109a() {
        this(null, null);
    }

    public C12109a(DraweeConfig draweeConfig) {
        this(null, draweeConfig);
    }

    public C12109a(ImagePipelineConfig imagePipelineConfig) {
        this(imagePipelineConfig, null);
    }

    public C12109a(ImagePipelineConfig imagePipelineConfig, DraweeConfig draweeConfig) {
        this.f41085b = imagePipelineConfig;
        this.f41086c = draweeConfig;
    }

    @Override // com.taobao.gcanvas.p344a.p345a.AbstractC12107a
    /* renamed from: a */
    public void mo31338a(Context context, String str, AbstractC12107a.AbstractC12108a aVar) {
        if (TextUtils.isEmpty(str)) {
            Log.i(f41084a, "url is null or empty");
            return;
        }
        if (!Fresco.hasBeenInitialized()) {
            Log.i(f41084a, "fresco not init, do initialization");
            Fresco.initialize(context, this.f41085b, this.f41086c);
        }
        RunnableC12110a aVar2 = new RunnableC12110a(context, str, aVar);
        if (Looper.myLooper() != Looper.getMainLooper()) {
            if (this.f41087d == null) {
                this.f41087d = new Handler(Looper.getMainLooper());
            }
            this.f41087d.post(aVar2);
            return;
        }
        aVar2.run();
    }

    /* renamed from: com.taobao.gcanvas.a.a.a.a.a$a */
    /* loaded from: classes5.dex */
    private static class RunnableC12110a implements Runnable {

        /* renamed from: a */
        private Context f41088a;

        /* renamed from: b */
        private String f41089b;

        /* renamed from: c */
        private final AbstractC12107a.AbstractC12108a f41090c;

        public RunnableC12110a(Context context, String str, AbstractC12107a.AbstractC12108a aVar) {
            this.f41088a = context;
            this.f41089b = str;
            this.f41090c = aVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            DataSource dataSource;
            Uri parse = Uri.parse(this.f41089b);
            ImageRequestBuilder newBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(parse);
            newBuilderWithSource.setAutoRotateEnabled(false);
            newBuilderWithSource.setRotationOptions(RotationOptions.disableRotation());
            ImageRequest build = newBuilderWithSource.build();
            if (Fresco.getImagePipeline().isInBitmapMemoryCache(parse)) {
                dataSource = Fresco.getImagePipeline().fetchImageFromBitmapCache(build, this);
            } else {
                dataSource = Fresco.getImagePipeline().fetchDecodedImage(build, this);
            }
            dataSource.subscribe(new DataSubscriber<CloseableReference<CloseableImage>>() { // from class: com.taobao.gcanvas.a.a.a.a.a.a.1
                /* renamed from: d */
                public void m31333d(DataSource<CloseableReference<CloseableImage>> dataSource2) {
                }

                /* renamed from: a */
                public void m31336a(DataSource<CloseableReference<CloseableImage>> dataSource2) {
                    CloseableReference closeableReference;
                    if (dataSource2.isFinished() && (closeableReference = (CloseableReference) dataSource2.getResult()) != null) {
                        try {
                            CloseableBitmap closeableBitmap = (CloseableImage) closeableReference.get();
                            if (closeableBitmap instanceof CloseableBitmap) {
                                RunnableC12110a.this.f41090c.mo31201a(closeableBitmap.getUnderlyingBitmap());
                            } else {
                                byte[] bArr = new byte[closeableBitmap.getSizeInBytes()];
                                RunnableC12110a.this.f41090c.mo31201a(BitmapFactory.decodeByteArray(bArr, 0, bArr.length));
                            }
                        } catch (Throwable th) {
                            try {
                                RunnableC12110a.this.f41090c.mo31200a(th.getMessage());
                            } finally {
                                CloseableReference.closeSafely(closeableReference);
                            }
                        }
                    }
                }

                /* renamed from: b */
                public void m31335b(DataSource<CloseableReference<CloseableImage>> dataSource2) {
                    RunnableC12110a.this.f41090c.mo31200a(dataSource2.getFailureCause() != null ? dataSource2.getFailureCause().getMessage() : null);
                }

                /* renamed from: c */
                public void m31334c(DataSource<CloseableReference<CloseableImage>> dataSource2) {
                    RunnableC12110a.this.f41090c.mo31202a();
                }
            }, CallerThreadExecutor.getInstance());
        }
    }
}
