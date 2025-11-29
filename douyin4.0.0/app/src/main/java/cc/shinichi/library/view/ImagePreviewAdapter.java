package cc.shinichi.library.view;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewpager.widget.PagerAdapter;
import cc.shinichi.library.ImagePreview;
import cc.shinichi.library.bean.ImageInfo;
import cc.shinichi.library.p070a.FileTarget;
import cc.shinichi.library.p070a.ImageLoader;
import cc.shinichi.library.p074b.p075a.p076a.NetworkUtil;
import cc.shinichi.library.p074b.p075a.p079d.ImageUtil;
import cc.shinichi.library.p074b.p075a.p081f.PhoneUtil;
import cc.shinichi.library.p074b.p075a.p081f.ToastUtil;
import cc.shinichi.library.view.helper.FingerDragHelper;
import cc.shinichi.library.view.helper.ImageSource;
import cc.shinichi.library.view.helper.SubsamplingScaleImageViewDragClose;
import cc.shinichi.library.view.photoview.PhotoView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.load.resource.p153d.GifDrawable;
import com.bumptech.glide.request.BaseRequestOptions;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.RequestOptions;
import com.bumptech.glide.request.p155a.Target;
import com.niming.framework.C5124R;
import java.io.File;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: cc.shinichi.library.view.a */
/* loaded from: classes.dex */
public class ImagePreviewAdapter extends PagerAdapter {

    /* renamed from: a */
    private static final String f10180a = "ImagePreview";

    /* renamed from: b */
    private Activity f10181b;

    /* renamed from: e */
    private List<ImageInfo> f10182e;

    /* renamed from: f */
    private HashMap<String, SubsamplingScaleImageViewDragClose> f10183f = new HashMap<>();

    /* renamed from: g */
    private HashMap<String, PhotoView> f10184g = new HashMap<>();

    /* renamed from: h */
    private String f10185h = "";

    @Override // androidx.viewpager.widget.PagerAdapter
    /* renamed from: a */
    public int mo26530a(Object obj) {
        return -2;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    /* renamed from: a */
    public boolean mo6278a(View view, Object obj) {
        return view == obj;
    }

    public ImagePreviewAdapter(Activity activity, @NonNull List<ImageInfo> list) {
        this.f10182e = list;
        this.f10181b = activity;
    }

    /* renamed from: d */
    public void m34024d() {
        try {
            if (this.f10183f != null && this.f10183f.size() > 0) {
                for (Map.Entry<String, SubsamplingScaleImageViewDragClose> entry : this.f10183f.entrySet()) {
                    if (!(entry == null || entry.getValue() == null)) {
                        entry.getValue().destroyDrawingCache();
                        entry.getValue().m33908a();
                    }
                }
                this.f10183f.clear();
                this.f10183f = null;
            }
            if (this.f10184g != null && this.f10184g.size() > 0) {
                for (Map.Entry<String, PhotoView> entry2 : this.f10184g.entrySet()) {
                    if (!(entry2 == null || entry2.getValue() == null)) {
                        entry2.getValue().destroyDrawingCache();
                        entry2.getValue().setImageBitmap(null);
                    }
                }
                this.f10184g.clear();
                this.f10184g = null;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    /* renamed from: b */
    public int mo6275b() {
        return this.f10182e.size();
    }

    /* renamed from: a */
    public void m34033a(ImageInfo imageInfo) {
        String originUrl = imageInfo.getOriginUrl();
        HashMap<String, SubsamplingScaleImageViewDragClose> hashMap = this.f10183f;
        if (hashMap == null || this.f10184g == null) {
            m35079c();
        } else if (hashMap.get(originUrl) == null || this.f10184g.get(originUrl) == null) {
            m35079c();
        } else {
            SubsamplingScaleImageViewDragClose subsamplingScaleImageViewDragClose = this.f10183f.get(imageInfo.getOriginUrl());
            PhotoView photoView = this.f10184g.get(imageInfo.getOriginUrl());
            File a = ImageLoader.m34243a(this.f10181b, imageInfo.getOriginUrl());
            if (a == null || !a.exists()) {
                m35079c();
            } else if (ImageUtil.m34077e(a.getAbsolutePath())) {
                photoView.setVisibility(0);
                subsamplingScaleImageViewDragClose.setVisibility(8);
                Glide.m28657a(this.f10181b).mo11786l().mo11820a(a).mo11930a((BaseRequestOptions<?>) new RequestOptions().mo11933a(DiskCacheStrategy.f13701d).mo11883c(ImagePreview.m34297a().m34256q())).m28499a((ImageView) photoView);
            } else {
                photoView.setVisibility(8);
                subsamplingScaleImageViewDragClose.setVisibility(0);
                File a2 = ImageLoader.m34243a(this.f10181b, imageInfo.getThumbnailUrl());
                ImageSource aVar = null;
                if (a2 != null && a2.exists()) {
                    String absolutePath = a2.getAbsolutePath();
                    aVar = ImageSource.m33720a(ImageUtil.m34086a(absolutePath, ImageUtil.m34088a(absolutePath)));
                    int i = ImageUtil.m34081c(absolutePath)[0];
                    int i2 = ImageUtil.m34081c(absolutePath)[1];
                    if (ImageUtil.m34075f(a.getAbsolutePath())) {
                        aVar.m33715b();
                    }
                    aVar.m33721a(i, i2);
                }
                String absolutePath2 = a.getAbsolutePath();
                ImageSource b = ImageSource.m33713b(absolutePath2);
                int i3 = ImageUtil.m34081c(absolutePath2)[0];
                int i4 = ImageUtil.m34081c(absolutePath2)[1];
                if (ImageUtil.m34075f(a.getAbsolutePath())) {
                    b.m33715b();
                }
                b.m33721a(i3, i4);
                m34027a(absolutePath2, subsamplingScaleImageViewDragClose);
                subsamplingScaleImageViewDragClose.setOrientation(-1);
                subsamplingScaleImageViewDragClose.m33865a(b, aVar);
            }
        }
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    @NonNull
    @SuppressLint({"CheckResult"})
    /* renamed from: a */
    public Object mo6277a(@NonNull ViewGroup viewGroup, final int i) {
        Activity activity = this.f10181b;
        if (activity == null) {
            return viewGroup;
        }
        View inflate = View.inflate(activity, C5124R.C5127layout.sh_item_photoview, null);
        ProgressBar progressBar = (ProgressBar) inflate.findViewById(C5124R.C5126id.progress_view);
        FingerDragHelper fingerDragHelper = (FingerDragHelper) inflate.findViewById(C5124R.C5126id.fingerDragHelper);
        final SubsamplingScaleImageViewDragClose subsamplingScaleImageViewDragClose = (SubsamplingScaleImageViewDragClose) inflate.findViewById(C5124R.C5126id.photo_view);
        final PhotoView photoView = (PhotoView) inflate.findViewById(C5124R.C5126id.gif_view);
        ImageInfo imageInfo = this.f10182e.get(i);
        String originUrl = imageInfo.getOriginUrl();
        String thumbnailUrl = imageInfo.getThumbnailUrl();
        subsamplingScaleImageViewDragClose.setMinimumScaleType(1);
        subsamplingScaleImageViewDragClose.setDoubleTapZoomStyle(2);
        subsamplingScaleImageViewDragClose.setDoubleTapZoomDuration(ImagePreview.m34297a().m34263j());
        subsamplingScaleImageViewDragClose.setMinScale(ImagePreview.m34297a().m34267g());
        subsamplingScaleImageViewDragClose.setMaxScale(ImagePreview.m34297a().m34264i());
        subsamplingScaleImageViewDragClose.setDoubleTapZoomScale(ImagePreview.m34297a().m34265h());
        photoView.setZoomTransitionDuration(ImagePreview.m34297a().m34263j());
        photoView.setMinimumScale(ImagePreview.m34297a().m34267g());
        photoView.setMaximumScale(ImagePreview.m34297a().m34264i());
        photoView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        subsamplingScaleImageViewDragClose.setOnClickListener(new View.OnClickListener() { // from class: cc.shinichi.library.view.a.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (ImagePreview.m34297a().m34260m()) {
                    ImagePreviewAdapter.this.f10181b.finish();
                }
                if (ImagePreview.m34297a().m34255r() != null) {
                    ImagePreview.m34297a().m34255r().m34019a(view, i);
                }
            }
        });
        photoView.setOnClickListener(new View.OnClickListener() { // from class: cc.shinichi.library.view.a.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (ImagePreview.m34297a().m34260m()) {
                    ImagePreviewAdapter.this.f10181b.finish();
                }
                if (ImagePreview.m34297a().m34255r() != null) {
                    ImagePreview.m34297a().m34255r().m34019a(view, i);
                }
            }
        });
        subsamplingScaleImageViewDragClose.setOnLongClickListener(new View.OnLongClickListener() { // from class: cc.shinichi.library.view.a.3
            @Override // android.view.View.OnLongClickListener
            public boolean onLongClick(View view) {
                if (ImagePreview.m34297a().m34254s() != null) {
                    return ImagePreview.m34297a().m34254s().m34018a(view, i);
                }
                return false;
            }
        });
        photoView.setOnLongClickListener(new View.OnLongClickListener() { // from class: cc.shinichi.library.view.a.4
            @Override // android.view.View.OnLongClickListener
            public boolean onLongClick(View view) {
                if (ImagePreview.m34297a().m34254s() != null) {
                    return ImagePreview.m34297a().m34254s().m34018a(view, i);
                }
                return false;
            }
        });
        if (ImagePreview.m34297a().m34261l()) {
            fingerDragHelper.setOnAlphaChangeListener(new FingerDragHelper.AbstractC1476a() { // from class: cc.shinichi.library.view.a.5
                @Override // cc.shinichi.library.view.helper.FingerDragHelper.AbstractC1476a
                /* renamed from: a */
                public void mo33909a(MotionEvent motionEvent, float f) {
                    float abs = 1.0f - (Math.abs(f) / PhoneUtil.m34065b(ImagePreviewAdapter.this.f10181b.getApplicationContext()));
                    if (ImagePreviewAdapter.this.f10181b instanceof ImagePreviewActivity) {
                        ((ImagePreviewActivity) ImagePreviewAdapter.this.f10181b).m34049b(abs);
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
        this.f10184g.remove(originUrl);
        this.f10184g.put(originUrl, photoView);
        this.f10183f.remove(originUrl);
        this.f10183f.put(originUrl, subsamplingScaleImageViewDragClose);
        ImagePreview.LoadStrategy k = ImagePreview.m34297a().m34262k();
        if (k == ImagePreview.LoadStrategy.Default) {
            this.f10185h = thumbnailUrl;
        } else if (k == ImagePreview.LoadStrategy.AlwaysOrigin) {
            this.f10185h = originUrl;
        } else if (k == ImagePreview.LoadStrategy.AlwaysThumb) {
            this.f10185h = thumbnailUrl;
        } else if (k == ImagePreview.LoadStrategy.NetworkAuto) {
            if (NetworkUtil.m34230a(this.f10181b)) {
                this.f10185h = originUrl;
            } else {
                this.f10185h = thumbnailUrl;
            }
        }
        this.f10185h = this.f10185h.trim();
        String str = this.f10185h;
        progressBar.setVisibility(0);
        File a = ImageLoader.m34243a(this.f10181b, originUrl);
        if (a == null || !a.exists()) {
            Glide.m28657a(this.f10181b).mo11784n().mo11816a(str).mo11896b((RequestListener<File>) new C14627(str, subsamplingScaleImageViewDragClose, photoView, progressBar)).m28498a((RequestBuilder<File>) new FileTarget() { // from class: cc.shinichi.library.view.a.6
                @Override // cc.shinichi.library.p070a.FileTarget, com.bumptech.glide.request.p155a.Target
                /* renamed from: a */
                public void mo27462a(@Nullable Drawable drawable) {
                    super.mo27462a(drawable);
                }
            });
        } else if (ImageUtil.m34077e(a.getAbsolutePath())) {
            m34025b(a.getAbsolutePath(), subsamplingScaleImageViewDragClose, photoView, progressBar);
        } else {
            m34026a(a.getAbsolutePath(), subsamplingScaleImageViewDragClose, photoView, progressBar);
        }
        viewGroup.addView(inflate);
        return inflate;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ImagePreviewAdapter.java */
    /* renamed from: cc.shinichi.library.view.a$7 */
    /* loaded from: classes.dex */
    public class C14627 implements RequestListener<File> {

        /* renamed from: a */
        final /* synthetic */ String f10198a;

        /* renamed from: b */
        final /* synthetic */ SubsamplingScaleImageViewDragClose f10199b;

        /* renamed from: c */
        final /* synthetic */ PhotoView f10200c;

        /* renamed from: d */
        final /* synthetic */ ProgressBar f10201d;

        C14627(String str, SubsamplingScaleImageViewDragClose subsamplingScaleImageViewDragClose, PhotoView photoView, ProgressBar progressBar) {
            this.f10198a = str;
            this.f10199b = subsamplingScaleImageViewDragClose;
            this.f10200c = photoView;
            this.f10201d = progressBar;
        }

        @Override // com.bumptech.glide.request.RequestListener
        /* renamed from: a */
        public boolean mo6382a(@Nullable GlideException glideException, Object obj, Target<File> pVar, boolean z) {
            Glide.m28657a(ImagePreviewAdapter.this.f10181b).mo11784n().mo11816a(this.f10198a).mo11896b(new RequestListener<File>() { // from class: cc.shinichi.library.view.a.7.2
                @Override // com.bumptech.glide.request.RequestListener
                /* renamed from: a */
                public boolean mo6382a(@Nullable GlideException glideException2, Object obj2, Target<File> pVar2, boolean z2) {
                    Glide.m28657a(ImagePreviewAdapter.this.f10181b).mo11784n().mo11816a(C14627.this.f10198a).mo11896b(new RequestListener<File>() { // from class: cc.shinichi.library.view.a.7.2.2
                        @Override // com.bumptech.glide.request.RequestListener
                        /* renamed from: a */
                        public boolean mo6382a(@Nullable GlideException glideException3, Object obj3, Target<File> pVar3, boolean z3) {
                            ImagePreviewAdapter.this.m34029a(C14627.this.f10199b, C14627.this.f10200c, C14627.this.f10201d, glideException3);
                            return true;
                        }

                        /* renamed from: a  reason: avoid collision after fix types in other method */
                        public boolean mo6381a(File file, Object obj3, Target<File> pVar3, DataSource dataSource, boolean z3) {
                            ImagePreviewAdapter.this.m34028a(file, C14627.this.f10199b, C14627.this.f10200c, C14627.this.f10201d);
                            return true;
                        }
                    }).m28498a((RequestBuilder<File>) new FileTarget() { // from class: cc.shinichi.library.view.a.7.2.1
                        @Override // cc.shinichi.library.p070a.FileTarget, com.bumptech.glide.request.p155a.Target
                        /* renamed from: a */
                        public void mo27462a(@Nullable Drawable drawable) {
                            super.mo27462a(drawable);
                        }
                    });
                    return true;
                }

                /* renamed from: a  reason: avoid collision after fix types in other method */
                public boolean mo6381a(File file, Object obj2, Target<File> pVar2, DataSource dataSource, boolean z2) {
                    ImagePreviewAdapter.this.m34028a(file, C14627.this.f10199b, C14627.this.f10200c, C14627.this.f10201d);
                    return true;
                }
            }).m28498a((RequestBuilder<File>) new FileTarget() { // from class: cc.shinichi.library.view.a.7.1
                @Override // cc.shinichi.library.p070a.FileTarget, com.bumptech.glide.request.p155a.Target
                /* renamed from: a */
                public void mo27462a(@Nullable Drawable drawable) {
                    super.mo27462a(drawable);
                }
            });
            return true;
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public boolean mo6381a(File file, Object obj, Target<File> pVar, DataSource dataSource, boolean z) {
            ImagePreviewAdapter.this.m34028a(file, this.f10199b, this.f10200c, this.f10201d);
            return true;
        }
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    /* renamed from: a */
    public void mo6276a(ViewGroup viewGroup, int i, Object obj) {
        try {
            viewGroup.removeView((View) obj);
        } catch (Exception e) {
            e.printStackTrace();
        }
        try {
            ImageLoader.m34245a(this.f10181b);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        try {
            if (!(this.f10183f == null || this.f10183f.get(this.f10182e.get(i).getOriginUrl()) == null)) {
                this.f10183f.get(this.f10182e.get(i).getOriginUrl()).destroyDrawingCache();
                this.f10183f.get(this.f10182e.get(i).getOriginUrl()).m33908a();
            }
        } catch (Exception e3) {
            e3.printStackTrace();
        }
        try {
            if (this.f10184g != null && this.f10184g.get(this.f10182e.get(i).getOriginUrl()) != null) {
                this.f10184g.get(this.f10182e.get(i).getOriginUrl()).destroyDrawingCache();
                this.f10184g.get(this.f10182e.get(i).getOriginUrl()).setImageBitmap(null);
            }
        } catch (Exception e4) {
            e4.printStackTrace();
        }
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    /* renamed from: b */
    public void mo10087b(ViewGroup viewGroup, int i, Object obj) {
        super.mo10087b(viewGroup, i, obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m34029a(SubsamplingScaleImageViewDragClose subsamplingScaleImageViewDragClose, ImageView imageView, ProgressBar progressBar, GlideException glideException) {
        progressBar.setVisibility(8);
        imageView.setVisibility(8);
        subsamplingScaleImageViewDragClose.setVisibility(0);
        subsamplingScaleImageViewDragClose.setZoomEnabled(false);
        subsamplingScaleImageViewDragClose.setImage(ImageSource.m33722a(ImagePreview.m34297a().m34256q()));
        String str = "加载失败";
        if (glideException != null) {
            str = str.concat(":\n").concat(glideException.getMessage());
        }
        if (str.length() > 200) {
            str = str.substring(0, 199);
        }
        ToastUtil.m34062a().m34061a(this.f10181b.getApplicationContext(), str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m34028a(File file, SubsamplingScaleImageViewDragClose subsamplingScaleImageViewDragClose, ImageView imageView, ProgressBar progressBar) {
        String absolutePath = file.getAbsolutePath();
        if (ImageUtil.m34077e(absolutePath)) {
            m34025b(absolutePath, subsamplingScaleImageViewDragClose, imageView, progressBar);
        } else {
            m34026a(absolutePath, subsamplingScaleImageViewDragClose, imageView, progressBar);
        }
    }

    /* renamed from: a */
    private void m34027a(String str, SubsamplingScaleImageViewDragClose subsamplingScaleImageViewDragClose) {
        if (ImageUtil.m34092a(this.f10181b, str)) {
            subsamplingScaleImageViewDragClose.setMinimumScaleType(4);
            subsamplingScaleImageViewDragClose.setMinScale(ImageUtil.m34080d(this.f10181b, str));
            subsamplingScaleImageViewDragClose.setMaxScale(ImageUtil.m34078e(this.f10181b, str));
            subsamplingScaleImageViewDragClose.setDoubleTapZoomScale(ImageUtil.m34078e(this.f10181b, str));
            return;
        }
        boolean b = ImageUtil.m34085b(this.f10181b, str);
        boolean c = ImageUtil.m34082c(this.f10181b, str);
        if (b) {
            subsamplingScaleImageViewDragClose.setMinimumScaleType(1);
            subsamplingScaleImageViewDragClose.setMinScale(ImagePreview.m34297a().m34267g());
            subsamplingScaleImageViewDragClose.setMaxScale(ImagePreview.m34297a().m34264i());
            subsamplingScaleImageViewDragClose.setDoubleTapZoomScale(ImageUtil.m34076f(this.f10181b, str));
        } else if (c) {
            subsamplingScaleImageViewDragClose.setMinimumScaleType(3);
            subsamplingScaleImageViewDragClose.setMinScale(ImageUtil.m34074g(this.f10181b, str));
            subsamplingScaleImageViewDragClose.setMaxScale(ImageUtil.m34072h(this.f10181b, str));
            subsamplingScaleImageViewDragClose.setDoubleTapZoomScale(ImageUtil.m34072h(this.f10181b, str));
        } else {
            subsamplingScaleImageViewDragClose.setMinimumScaleType(1);
            subsamplingScaleImageViewDragClose.setMinScale(ImagePreview.m34297a().m34267g());
            subsamplingScaleImageViewDragClose.setMaxScale(ImagePreview.m34297a().m34264i());
            subsamplingScaleImageViewDragClose.setDoubleTapZoomScale(ImagePreview.m34297a().m34265h());
        }
    }

    /* renamed from: a */
    private void m34026a(String str, SubsamplingScaleImageViewDragClose subsamplingScaleImageViewDragClose, ImageView imageView, final ProgressBar progressBar) {
        imageView.setVisibility(8);
        subsamplingScaleImageViewDragClose.setVisibility(0);
        m34027a(str, subsamplingScaleImageViewDragClose);
        subsamplingScaleImageViewDragClose.setOrientation(-1);
        ImageSource a = ImageSource.m33718a(Uri.fromFile(new File(str)));
        if (ImageUtil.m34075f(str)) {
            a.m33715b();
        }
        subsamplingScaleImageViewDragClose.setImage(a);
        subsamplingScaleImageViewDragClose.setOnImageEventListener(new SubsamplingScaleImageViewDragClose.AbstractC1487h() { // from class: cc.shinichi.library.view.a.8
            @Override // cc.shinichi.library.view.helper.SubsamplingScaleImageViewDragClose.AbstractC1487h
            /* renamed from: a */
            public void mo33751a(Exception exc) {
            }

            @Override // cc.shinichi.library.view.helper.SubsamplingScaleImageViewDragClose.AbstractC1487h
            /* renamed from: b */
            public void mo33750b() {
            }

            @Override // cc.shinichi.library.view.helper.SubsamplingScaleImageViewDragClose.AbstractC1487h
            /* renamed from: b */
            public void mo33749b(Exception exc) {
            }

            @Override // cc.shinichi.library.view.helper.SubsamplingScaleImageViewDragClose.AbstractC1487h
            /* renamed from: c */
            public void mo33748c() {
            }

            @Override // cc.shinichi.library.view.helper.SubsamplingScaleImageViewDragClose.AbstractC1487h
            /* renamed from: c */
            public void mo33747c(Exception exc) {
            }

            @Override // cc.shinichi.library.view.helper.SubsamplingScaleImageViewDragClose.AbstractC1487h
            /* renamed from: a */
            public void mo33752a() {
                progressBar.setVisibility(8);
            }
        });
    }

    /* renamed from: b */
    private void m34025b(String str, final SubsamplingScaleImageViewDragClose subsamplingScaleImageViewDragClose, final ImageView imageView, final ProgressBar progressBar) {
        imageView.setVisibility(0);
        subsamplingScaleImageViewDragClose.setVisibility(8);
        Glide.m28657a(this.f10181b).mo11786l().mo11816a(str).mo11930a((BaseRequestOptions<?>) new RequestOptions().mo11933a(DiskCacheStrategy.f13701d).mo11883c(ImagePreview.m34297a().m34256q())).mo11929a(new RequestListener<GifDrawable>() { // from class: cc.shinichi.library.view.a.9
            @Override // com.bumptech.glide.request.RequestListener
            /* renamed from: a */
            public boolean mo6382a(@Nullable GlideException glideException, Object obj, Target<GifDrawable> pVar, boolean z) {
                imageView.setVisibility(8);
                subsamplingScaleImageViewDragClose.setVisibility(0);
                subsamplingScaleImageViewDragClose.setImage(ImageSource.m33722a(ImagePreview.m34297a().m34256q()));
                return false;
            }

            /* renamed from: a  reason: avoid collision after fix types in other method */
            public boolean mo6381a(GifDrawable cVar, Object obj, Target<GifDrawable> pVar, DataSource dataSource, boolean z) {
                progressBar.setVisibility(8);
                return false;
            }
        }).m28499a(imageView);
    }
}
