package cc.shinichi.library.view;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.support.p019v4.view.PagerAdapter;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import cc.shinichi.library.C1007R;
import cc.shinichi.library.ImagePreview;
import cc.shinichi.library.bean.ImageInfo;
import cc.shinichi.library.p028a.C1014a;
import cc.shinichi.library.p028a.C1015b;
import cc.shinichi.library.p029b.p030a.C1019b;
import cc.shinichi.library.p029b.p033d.C1034b;
import cc.shinichi.library.p029b.p035f.C1036a;
import cc.shinichi.library.p029b.p035f.C1037b;
import cc.shinichi.library.view.helper.C1086a;
import cc.shinichi.library.view.helper.FingerDragHelper;
import cc.shinichi.library.view.helper.SubsamplingScaleImageViewDragClose;
import cc.shinichi.library.view.photoview.PhotoView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.load.resource.gif.GifDrawable;
import com.bumptech.glide.request.BaseRequestOptions;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.RequestOptions;
import com.bumptech.glide.request.target.Target;
import java.io.File;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes2.dex */
public class ImagePreviewAdapter extends PagerAdapter {

    /* renamed from: a */
    private static final String f3088a = "ImagePreview";

    /* renamed from: b */
    private Activity f3089b;

    /* renamed from: c */
    private List<ImageInfo> f3090c;

    /* renamed from: d */
    private HashMap<String, SubsamplingScaleImageViewDragClose> f3091d = new HashMap<>();

    /* renamed from: e */
    private HashMap<String, PhotoView> f3092e = new HashMap<>();

    /* renamed from: f */
    private String f3093f = "";

    @Override // android.support.p019v4.view.PagerAdapter
    public int getItemPosition(@AbstractC0208af Object obj) {
        return -2;
    }

    @Override // android.support.p019v4.view.PagerAdapter
    public boolean isViewFromObject(@AbstractC0208af View view, @AbstractC0208af Object obj) {
        return view == obj;
    }

    public ImagePreviewAdapter(Activity activity, @AbstractC0208af List<ImageInfo> list) {
        this.f3090c = list;
        this.f3089b = activity;
    }

    /* renamed from: a */
    public void m70082a() {
        try {
            if (this.f3091d != null && this.f3091d.size() > 0) {
                for (Map.Entry<String, SubsamplingScaleImageViewDragClose> entry : this.f3091d.entrySet()) {
                    if (!(entry == null || entry.getValue() == null)) {
                        entry.getValue().destroyDrawingCache();
                        entry.getValue().m69964a();
                    }
                }
                this.f3091d.clear();
                this.f3091d = null;
            }
            if (this.f3092e != null && this.f3092e.size() > 0) {
                for (Map.Entry<String, PhotoView> entry2 : this.f3092e.entrySet()) {
                    if (!(entry2 == null || entry2.getValue() == null)) {
                        entry2.getValue().destroyDrawingCache();
                        entry2.getValue().setImageBitmap(null);
                    }
                }
                this.f3092e.clear();
                this.f3092e = null;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // android.support.p019v4.view.PagerAdapter
    public int getCount() {
        return this.f3090c.size();
    }

    /* renamed from: a */
    public void m70081a(ImageInfo imageInfo) {
        String originUrl = imageInfo.getOriginUrl();
        HashMap<String, SubsamplingScaleImageViewDragClose> hashMap = this.f3091d;
        if (hashMap == null || this.f3092e == null) {
            notifyDataSetChanged();
        } else if (hashMap.get(originUrl) == null || this.f3092e.get(originUrl) == null) {
            notifyDataSetChanged();
        } else {
            SubsamplingScaleImageViewDragClose subsamplingScaleImageViewDragClose = this.f3091d.get(imageInfo.getOriginUrl());
            PhotoView photoView = this.f3092e.get(imageInfo.getOriginUrl());
            File a = C1015b.m70280a(this.f3089b, imageInfo.getOriginUrl());
            if (a == null || !a.exists()) {
                notifyDataSetChanged();
            } else if (C1034b.m70127e(a.getAbsolutePath())) {
                if (subsamplingScaleImageViewDragClose != null) {
                    subsamplingScaleImageViewDragClose.setVisibility(8);
                }
                if (photoView != null) {
                    photoView.setVisibility(0);
                    Glide.with(this.f3089b).asGif().load(a).apply((BaseRequestOptions<?>) new RequestOptions().diskCacheStrategy(DiskCacheStrategy.RESOURCE).error(ImagePreview.m70337a().m70290t())).into(photoView);
                }
            } else {
                if (photoView != null) {
                    photoView.setVisibility(8);
                }
                if (subsamplingScaleImageViewDragClose != null) {
                    subsamplingScaleImageViewDragClose.setVisibility(0);
                    File a2 = C1015b.m70280a(this.f3089b, imageInfo.getThumbnailUrl());
                    C1086a aVar = null;
                    if (a2 != null && a2.exists()) {
                        String absolutePath = a2.getAbsolutePath();
                        aVar = C1086a.m69781a(C1034b.m70136a(absolutePath, C1034b.m70138a(absolutePath)));
                        int i = C1034b.m70131c(absolutePath)[0];
                        int i2 = C1034b.m70131c(absolutePath)[1];
                        if (C1034b.m70125f(a.getAbsolutePath())) {
                            aVar.m69776b();
                        }
                        aVar.m69782a(i, i2);
                    }
                    String absolutePath2 = a.getAbsolutePath();
                    C1086a b = C1086a.m69774b(absolutePath2);
                    int i3 = C1034b.m70131c(absolutePath2)[0];
                    int i4 = C1034b.m70131c(absolutePath2)[1];
                    if (C1034b.m70125f(a.getAbsolutePath())) {
                        b.m69776b();
                    }
                    b.m69782a(i3, i4);
                    m70075a(absolutePath2, subsamplingScaleImageViewDragClose);
                    subsamplingScaleImageViewDragClose.setOrientation(-1);
                    subsamplingScaleImageViewDragClose.setImage(b, aVar);
                }
            }
        }
    }

    @Override // android.support.p019v4.view.PagerAdapter
    @AbstractC0208af
    @SuppressLint({"CheckResult"})
    public Object instantiateItem(@AbstractC0208af ViewGroup viewGroup, final int i) {
        Activity activity = this.f3089b;
        if (activity == null) {
            return viewGroup;
        }
        View inflate = View.inflate(activity, C1007R.C1011layout.sh_item_photoview, null);
        ProgressBar progressBar = (ProgressBar) inflate.findViewById(C1007R.C1010id.progress_view);
        FingerDragHelper fingerDragHelper = (FingerDragHelper) inflate.findViewById(C1007R.C1010id.fingerDragHelper);
        final SubsamplingScaleImageViewDragClose subsamplingScaleImageViewDragClose = (SubsamplingScaleImageViewDragClose) inflate.findViewById(C1007R.C1010id.photo_view);
        final PhotoView photoView = (PhotoView) inflate.findViewById(C1007R.C1010id.gif_view);
        ImageInfo imageInfo = this.f3090c.get(i);
        String originUrl = imageInfo.getOriginUrl();
        String thumbnailUrl = imageInfo.getThumbnailUrl();
        subsamplingScaleImageViewDragClose.setMinimumScaleType(1);
        subsamplingScaleImageViewDragClose.setDoubleTapZoomStyle(2);
        subsamplingScaleImageViewDragClose.setDoubleTapZoomDuration(ImagePreview.m70337a().m70300j());
        subsamplingScaleImageViewDragClose.setMinScale(ImagePreview.m70337a().m70307g());
        subsamplingScaleImageViewDragClose.setMaxScale(ImagePreview.m70337a().m70301i());
        subsamplingScaleImageViewDragClose.setDoubleTapZoomScale(ImagePreview.m70337a().m70304h());
        photoView.setZoomTransitionDuration(ImagePreview.m70337a().m70300j());
        photoView.setMinimumScale(ImagePreview.m70337a().m70307g());
        photoView.setMaximumScale(ImagePreview.m70337a().m70301i());
        photoView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        subsamplingScaleImageViewDragClose.setOnClickListener(new View.OnClickListener() { // from class: cc.shinichi.library.view.ImagePreviewAdapter.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (ImagePreview.m70337a().m70296n()) {
                    ImagePreviewAdapter.this.f3089b.finish();
                }
                if (ImagePreview.m70337a().m70289u() != null) {
                    ImagePreview.m70337a().m70289u().onClick(ImagePreviewAdapter.this.f3089b, view, i);
                }
            }
        });
        photoView.setOnClickListener(new View.OnClickListener() { // from class: cc.shinichi.library.view.ImagePreviewAdapter.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (ImagePreview.m70337a().m70296n()) {
                    ImagePreviewAdapter.this.f3089b.finish();
                }
                if (ImagePreview.m70337a().m70289u() != null) {
                    ImagePreview.m70337a().m70289u().onClick(ImagePreviewAdapter.this.f3089b, view, i);
                }
            }
        });
        subsamplingScaleImageViewDragClose.setOnLongClickListener(new View.OnLongClickListener() { // from class: cc.shinichi.library.view.ImagePreviewAdapter.3
            @Override // android.view.View.OnLongClickListener
            public boolean onLongClick(View view) {
                if (ImagePreview.m70337a().m70288v() != null) {
                    return ImagePreview.m70337a().m70288v().onLongClick(ImagePreviewAdapter.this.f3089b, view, i);
                }
                return false;
            }
        });
        photoView.setOnLongClickListener(new View.OnLongClickListener() { // from class: cc.shinichi.library.view.ImagePreviewAdapter.4
            @Override // android.view.View.OnLongClickListener
            public boolean onLongClick(View view) {
                if (ImagePreview.m70337a().m70288v() != null) {
                    return ImagePreview.m70337a().m70288v().onLongClick(ImagePreviewAdapter.this.f3089b, view, i);
                }
                return false;
            }
        });
        Activity activity2 = this.f3089b;
        if (activity2 instanceof ImagePreviewActivity) {
            ((ImagePreviewActivity) activity2).m70098b(1.0f);
        }
        if (ImagePreview.m70337a().m70298l()) {
            fingerDragHelper.setOnAlphaChangeListener(new FingerDragHelper.AbstractC1069a() { // from class: cc.shinichi.library.view.ImagePreviewAdapter.5
                @Override // cc.shinichi.library.view.helper.FingerDragHelper.AbstractC1069a
                /* renamed from: a */
                public void mo69965a(MotionEvent motionEvent, float f) {
                    float abs = 1.0f - (Math.abs(f) / C1036a.m70115b(ImagePreviewAdapter.this.f3089b.getApplicationContext()));
                    if (ImagePreviewAdapter.this.f3089b instanceof ImagePreviewActivity) {
                        ((ImagePreviewActivity) ImagePreviewAdapter.this.f3089b).m70098b(abs);
                    }
                    if (photoView.getVisibility() == 0) {
                        photoView.setScaleY(abs);
                        photoView.setScaleX(abs);
                    }
                    if (subsamplingScaleImageViewDragClose.getVisibility() == 0) {
                        subsamplingScaleImageViewDragClose.setScaleY(abs);
                        subsamplingScaleImageViewDragClose.setScaleX(abs);
                    }
                }
            });
        }
        this.f3092e.remove(originUrl);
        this.f3092e.put(originUrl, photoView);
        this.f3091d.remove(originUrl);
        this.f3091d.put(originUrl, subsamplingScaleImageViewDragClose);
        ImagePreview.LoadStrategy k = ImagePreview.m70337a().m70299k();
        if (k == ImagePreview.LoadStrategy.Default) {
            this.f3093f = thumbnailUrl;
        } else if (k == ImagePreview.LoadStrategy.AlwaysOrigin) {
            this.f3093f = originUrl;
        } else if (k == ImagePreview.LoadStrategy.AlwaysThumb) {
            this.f3093f = thumbnailUrl;
        } else if (k == ImagePreview.LoadStrategy.NetworkAuto) {
            if (C1019b.m70279a(this.f3089b)) {
                this.f3093f = originUrl;
            } else {
                this.f3093f = thumbnailUrl;
            }
        }
        this.f3093f = this.f3093f.trim();
        String str = this.f3093f;
        progressBar.setVisibility(0);
        File a = C1015b.m70280a(this.f3089b, originUrl);
        if (a == null || !a.exists()) {
            Glide.with(this.f3089b).downloadOnly().load(str).addListener(new C10497(str, subsamplingScaleImageViewDragClose, photoView, progressBar)).into((RequestBuilder<File>) new C1014a() { // from class: cc.shinichi.library.view.ImagePreviewAdapter.6
                @Override // cc.shinichi.library.p028a.C1014a, com.bumptech.glide.request.target.Target
                public void onLoadStarted(@AbstractC0209ag Drawable drawable) {
                    super.onLoadStarted(drawable);
                }
            });
        } else if (C1034b.m70127e(a.getAbsolutePath())) {
            m70073b(a.getAbsolutePath(), subsamplingScaleImageViewDragClose, photoView, progressBar);
        } else {
            m70074a(a.getAbsolutePath(), subsamplingScaleImageViewDragClose, photoView, progressBar);
        }
        viewGroup.addView(inflate);
        return inflate;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: cc.shinichi.library.view.ImagePreviewAdapter$7 */
    /* loaded from: classes2.dex */
    public class C10497 implements RequestListener<File> {

        /* renamed from: a */
        final /* synthetic */ String f3106a;

        /* renamed from: b */
        final /* synthetic */ SubsamplingScaleImageViewDragClose f3107b;

        /* renamed from: c */
        final /* synthetic */ PhotoView f3108c;

        /* renamed from: d */
        final /* synthetic */ ProgressBar f3109d;

        C10497(String str, SubsamplingScaleImageViewDragClose subsamplingScaleImageViewDragClose, PhotoView photoView, ProgressBar progressBar) {
            this.f3106a = str;
            this.f3107b = subsamplingScaleImageViewDragClose;
            this.f3108c = photoView;
            this.f3109d = progressBar;
        }

        @Override // com.bumptech.glide.request.RequestListener
        public boolean onLoadFailed(@AbstractC0209ag GlideException glideException, Object obj, Target<File> target, boolean z) {
            Glide.with(ImagePreviewAdapter.this.f3089b).downloadOnly().load(this.f3106a).addListener(new RequestListener<File>() { // from class: cc.shinichi.library.view.ImagePreviewAdapter.7.2
                @Override // com.bumptech.glide.request.RequestListener
                public boolean onLoadFailed(@AbstractC0209ag GlideException glideException2, Object obj2, Target<File> target2, boolean z2) {
                    Glide.with(ImagePreviewAdapter.this.f3089b).downloadOnly().load(C10497.this.f3106a).addListener(new RequestListener<File>() { // from class: cc.shinichi.library.view.ImagePreviewAdapter.7.2.2
                        @Override // com.bumptech.glide.request.RequestListener
                        public boolean onLoadFailed(@AbstractC0209ag GlideException glideException3, Object obj3, Target<File> target3, boolean z3) {
                            ImagePreviewAdapter.this.m70077a(C10497.this.f3107b, C10497.this.f3108c, C10497.this.f3109d, glideException3);
                            return true;
                        }

                        /* renamed from: a */
                        public boolean onResourceReady(File file, Object obj3, Target<File> target3, DataSource dataSource, boolean z3) {
                            ImagePreviewAdapter.this.m70076a(file, C10497.this.f3107b, C10497.this.f3108c, C10497.this.f3109d);
                            return true;
                        }
                    }).into((RequestBuilder<File>) new C1014a() { // from class: cc.shinichi.library.view.ImagePreviewAdapter.7.2.1
                        @Override // cc.shinichi.library.p028a.C1014a, com.bumptech.glide.request.target.Target
                        public void onLoadStarted(@AbstractC0209ag Drawable drawable) {
                            super.onLoadStarted(drawable);
                        }
                    });
                    return true;
                }

                /* renamed from: a */
                public boolean onResourceReady(File file, Object obj2, Target<File> target2, DataSource dataSource, boolean z2) {
                    ImagePreviewAdapter.this.m70076a(file, C10497.this.f3107b, C10497.this.f3108c, C10497.this.f3109d);
                    return true;
                }
            }).into((RequestBuilder<File>) new C1014a() { // from class: cc.shinichi.library.view.ImagePreviewAdapter.7.1
                @Override // cc.shinichi.library.p028a.C1014a, com.bumptech.glide.request.target.Target
                public void onLoadStarted(@AbstractC0209ag Drawable drawable) {
                    super.onLoadStarted(drawable);
                }
            });
            return true;
        }

        /* renamed from: a */
        public boolean onResourceReady(File file, Object obj, Target<File> target, DataSource dataSource, boolean z) {
            ImagePreviewAdapter.this.m70076a(file, this.f3107b, this.f3108c, this.f3109d);
            return true;
        }
    }

    @Override // android.support.p019v4.view.PagerAdapter
    public void destroyItem(@AbstractC0208af ViewGroup viewGroup, int i, @AbstractC0208af Object obj) {
        PhotoView photoView;
        SubsamplingScaleImageViewDragClose subsamplingScaleImageViewDragClose;
        String originUrl = this.f3090c.get(i).getOriginUrl();
        try {
            if (!(this.f3091d == null || (subsamplingScaleImageViewDragClose = this.f3091d.get(originUrl)) == null)) {
                subsamplingScaleImageViewDragClose.m69916b();
                subsamplingScaleImageViewDragClose.destroyDrawingCache();
                subsamplingScaleImageViewDragClose.m69964a();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        try {
            if (!(this.f3092e == null || (photoView = this.f3092e.get(originUrl)) == null)) {
                photoView.destroyDrawingCache();
                photoView.setImageBitmap(null);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        try {
            C1015b.m70282a(this.f3089b);
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }

    @Override // android.support.p019v4.view.PagerAdapter
    public void setPrimaryItem(@AbstractC0208af ViewGroup viewGroup, int i, @AbstractC0208af Object obj) {
        super.setPrimaryItem(viewGroup, i, obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m70077a(SubsamplingScaleImageViewDragClose subsamplingScaleImageViewDragClose, ImageView imageView, ProgressBar progressBar, GlideException glideException) {
        progressBar.setVisibility(8);
        imageView.setVisibility(8);
        subsamplingScaleImageViewDragClose.setVisibility(0);
        subsamplingScaleImageViewDragClose.setZoomEnabled(false);
        subsamplingScaleImageViewDragClose.setImage(C1086a.m69783a(ImagePreview.m70337a().m70290t()));
        if (ImagePreview.m70337a().m70295o()) {
            String str = "加载失败";
            if (glideException != null) {
                str = str.concat(":\n").concat(glideException.getMessage());
            }
            if (str.length() > 200) {
                str = str.substring(0, 199);
            }
            C1037b.m70112a().m70111a(this.f3089b.getApplicationContext(), str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m70076a(File file, SubsamplingScaleImageViewDragClose subsamplingScaleImageViewDragClose, ImageView imageView, ProgressBar progressBar) {
        String absolutePath = file.getAbsolutePath();
        if (C1034b.m70127e(absolutePath)) {
            m70073b(absolutePath, subsamplingScaleImageViewDragClose, imageView, progressBar);
        } else {
            m70074a(absolutePath, subsamplingScaleImageViewDragClose, imageView, progressBar);
        }
    }

    /* renamed from: a */
    private void m70075a(String str, SubsamplingScaleImageViewDragClose subsamplingScaleImageViewDragClose) {
        if (C1034b.m70142a(this.f3089b, str)) {
            subsamplingScaleImageViewDragClose.setMinimumScaleType(4);
            subsamplingScaleImageViewDragClose.setMinScale(C1034b.m70130d(this.f3089b, str));
            subsamplingScaleImageViewDragClose.setMaxScale(C1034b.m70128e(this.f3089b, str));
            subsamplingScaleImageViewDragClose.setDoubleTapZoomScale(C1034b.m70128e(this.f3089b, str));
            return;
        }
        boolean b = C1034b.m70135b(this.f3089b, str);
        boolean c = C1034b.m70132c(this.f3089b, str);
        if (b) {
            subsamplingScaleImageViewDragClose.setMinimumScaleType(1);
            subsamplingScaleImageViewDragClose.setMinScale(ImagePreview.m70337a().m70307g());
            subsamplingScaleImageViewDragClose.setMaxScale(ImagePreview.m70337a().m70301i());
            subsamplingScaleImageViewDragClose.setDoubleTapZoomScale(C1034b.m70126f(this.f3089b, str));
        } else if (c) {
            subsamplingScaleImageViewDragClose.setMinimumScaleType(3);
            subsamplingScaleImageViewDragClose.setMinScale(C1034b.m70124g(this.f3089b, str));
            subsamplingScaleImageViewDragClose.setMaxScale(C1034b.m70122h(this.f3089b, str));
            subsamplingScaleImageViewDragClose.setDoubleTapZoomScale(C1034b.m70122h(this.f3089b, str));
        } else {
            subsamplingScaleImageViewDragClose.setMinimumScaleType(1);
            subsamplingScaleImageViewDragClose.setMinScale(ImagePreview.m70337a().m70307g());
            subsamplingScaleImageViewDragClose.setMaxScale(ImagePreview.m70337a().m70301i());
            subsamplingScaleImageViewDragClose.setDoubleTapZoomScale(ImagePreview.m70337a().m70304h());
        }
    }

    /* renamed from: a */
    private void m70074a(String str, SubsamplingScaleImageViewDragClose subsamplingScaleImageViewDragClose, ImageView imageView, final ProgressBar progressBar) {
        imageView.setVisibility(8);
        subsamplingScaleImageViewDragClose.setVisibility(0);
        m70075a(str, subsamplingScaleImageViewDragClose);
        subsamplingScaleImageViewDragClose.setOrientation(-1);
        C1086a a = C1086a.m69779a(Uri.fromFile(new File(str)));
        if (C1034b.m70125f(str)) {
            a.m69776b();
        }
        subsamplingScaleImageViewDragClose.setImage(a);
        subsamplingScaleImageViewDragClose.setOnImageEventListener(new SubsamplingScaleImageViewDragClose.AbstractC1080h() { // from class: cc.shinichi.library.view.ImagePreviewAdapter.8
            @Override // cc.shinichi.library.view.helper.SubsamplingScaleImageViewDragClose.AbstractC1080h
            /* renamed from: a */
            public void mo69812a(Exception exc) {
            }

            @Override // cc.shinichi.library.view.helper.SubsamplingScaleImageViewDragClose.AbstractC1080h
            /* renamed from: b */
            public void mo69811b() {
            }

            @Override // cc.shinichi.library.view.helper.SubsamplingScaleImageViewDragClose.AbstractC1080h
            /* renamed from: b */
            public void mo69810b(Exception exc) {
            }

            @Override // cc.shinichi.library.view.helper.SubsamplingScaleImageViewDragClose.AbstractC1080h
            /* renamed from: c */
            public void mo69809c() {
            }

            @Override // cc.shinichi.library.view.helper.SubsamplingScaleImageViewDragClose.AbstractC1080h
            /* renamed from: c */
            public void mo69808c(Exception exc) {
            }

            @Override // cc.shinichi.library.view.helper.SubsamplingScaleImageViewDragClose.AbstractC1080h
            /* renamed from: a */
            public void mo69813a() {
                progressBar.setVisibility(8);
            }
        });
    }

    /* renamed from: b */
    private void m70073b(String str, final SubsamplingScaleImageViewDragClose subsamplingScaleImageViewDragClose, final ImageView imageView, final ProgressBar progressBar) {
        imageView.setVisibility(0);
        subsamplingScaleImageViewDragClose.setVisibility(8);
        Glide.with(this.f3089b).asGif().load(str).apply((BaseRequestOptions<?>) new RequestOptions().diskCacheStrategy(DiskCacheStrategy.RESOURCE).error(ImagePreview.m70337a().m70290t())).listener(new RequestListener<GifDrawable>() { // from class: cc.shinichi.library.view.ImagePreviewAdapter.9
            @Override // com.bumptech.glide.request.RequestListener
            public boolean onLoadFailed(@AbstractC0209ag GlideException glideException, Object obj, Target<GifDrawable> target, boolean z) {
                imageView.setVisibility(8);
                subsamplingScaleImageViewDragClose.setVisibility(0);
                subsamplingScaleImageViewDragClose.setImage(C1086a.m69783a(ImagePreview.m70337a().m70290t()));
                return false;
            }

            /* renamed from: a */
            public boolean onResourceReady(GifDrawable gifDrawable, Object obj, Target<GifDrawable> target, DataSource dataSource, boolean z) {
                progressBar.setVisibility(8);
                return false;
            }
        }).into(imageView);
    }
}
