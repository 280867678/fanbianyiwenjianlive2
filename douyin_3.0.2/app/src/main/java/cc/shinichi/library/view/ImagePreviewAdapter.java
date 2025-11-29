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
import cc.shinichi.library.p068a.FileTarget;
import cc.shinichi.library.p068a.ImageLoader;
import cc.shinichi.library.p072b.p073a.p074a.NetworkUtil;
import cc.shinichi.library.p072b.p073a.p077d.ImageUtil;
import cc.shinichi.library.p072b.p073a.p079f.PhoneUtil;
import cc.shinichi.library.p072b.p073a.p079f.ToastUtil;
import cc.shinichi.library.view.helper.FingerDragHelper;
import cc.shinichi.library.view.helper.ImageSource;
import cc.shinichi.library.view.helper.SubsamplingScaleImageViewDragClose;
import cc.shinichi.library.view.photoview.PhotoView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.load.resource.p146d.GifDrawable;
import com.bumptech.glide.request.BaseRequestOptions;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.RequestOptions;
import com.bumptech.glide.request.p148a.Target;
import com.niming.framework.C4728R;
import java.io.File;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: cc.shinichi.library.view.a */
/* loaded from: classes.dex */
public class ImagePreviewAdapter extends PagerAdapter {

    /* renamed from: a */
    private static final String f8656a = "ImagePreview";

    /* renamed from: b */
    private Activity f8657b;

    /* renamed from: e */
    private List<ImageInfo> f8658e;

    /* renamed from: f */
    private HashMap<String, SubsamplingScaleImageViewDragClose> f8659f = new HashMap<>();

    /* renamed from: g */
    private HashMap<String, PhotoView> f8660g = new HashMap<>();

    /* renamed from: h */
    private String f8661h = "";

    @Override // androidx.viewpager.widget.PagerAdapter
    /* renamed from: a */
    public int mo23847a(Object obj) {
        return -2;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    /* renamed from: a */
    public boolean mo4054a(View view, Object obj) {
        return view == obj;
    }

    public ImagePreviewAdapter(Activity activity, @NonNull List<ImageInfo> list) {
        this.f8658e = list;
        this.f8657b = activity;
    }

    /* renamed from: d */
    public void m30167d() {
        try {
            if (this.f8659f != null && this.f8659f.size() > 0) {
                for (Map.Entry<String, SubsamplingScaleImageViewDragClose> entry : this.f8659f.entrySet()) {
                    if (!(entry == null || entry.getValue() == null)) {
                        entry.getValue().destroyDrawingCache();
                        entry.getValue().m30051a();
                    }
                }
                this.f8659f.clear();
                this.f8659f = null;
            }
            if (this.f8660g != null && this.f8660g.size() > 0) {
                for (Map.Entry<String, PhotoView> entry2 : this.f8660g.entrySet()) {
                    if (!(entry2 == null || entry2.getValue() == null)) {
                        entry2.getValue().destroyDrawingCache();
                        entry2.getValue().setImageBitmap(null);
                    }
                }
                this.f8660g.clear();
                this.f8660g = null;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    /* renamed from: b */
    public int mo4051b() {
        return this.f8658e.size();
    }

    /* renamed from: a */
    public void m30176a(ImageInfo imageInfo) {
        String originUrl = imageInfo.getOriginUrl();
        HashMap<String, SubsamplingScaleImageViewDragClose> hashMap = this.f8659f;
        if (hashMap == null || this.f8660g == null) {
            m31094c();
        } else if (hashMap.get(originUrl) == null || this.f8660g.get(originUrl) == null) {
            m31094c();
        } else {
            SubsamplingScaleImageViewDragClose subsamplingScaleImageViewDragClose = this.f8659f.get(imageInfo.getOriginUrl());
            PhotoView photoView = this.f8660g.get(imageInfo.getOriginUrl());
            File a = ImageLoader.m30386a(this.f8657b, imageInfo.getOriginUrl());
            if (a == null || !a.exists()) {
                m31094c();
            } else if (ImageUtil.m30220e(a.getAbsolutePath())) {
                photoView.setVisibility(0);
                subsamplingScaleImageViewDragClose.setVisibility(8);
                Glide.m25524a(this.f8657b).mo9406l().mo9440a(a).mo9550a((BaseRequestOptions<?>) new RequestOptions().mo9553a(DiskCacheStrategy.f11957d).mo9503c(ImagePreview.m30440a().m30399q())).m25366a((ImageView) photoView);
            } else {
                photoView.setVisibility(8);
                subsamplingScaleImageViewDragClose.setVisibility(0);
                File a2 = ImageLoader.m30386a(this.f8657b, imageInfo.getThumbnailUrl());
                ImageSource aVar = null;
                if (a2 != null && a2.exists()) {
                    String absolutePath = a2.getAbsolutePath();
                    aVar = ImageSource.m29863a(ImageUtil.m30229a(absolutePath, ImageUtil.m30231a(absolutePath)));
                    int i = ImageUtil.m30224c(absolutePath)[0];
                    int i2 = ImageUtil.m30224c(absolutePath)[1];
                    if (ImageUtil.m30218f(a.getAbsolutePath())) {
                        aVar.m29858b();
                    }
                    aVar.m29864a(i, i2);
                }
                String absolutePath2 = a.getAbsolutePath();
                ImageSource b = ImageSource.m29856b(absolutePath2);
                int i3 = ImageUtil.m30224c(absolutePath2)[0];
                int i4 = ImageUtil.m30224c(absolutePath2)[1];
                if (ImageUtil.m30218f(a.getAbsolutePath())) {
                    b.m29858b();
                }
                b.m29864a(i3, i4);
                m30170a(absolutePath2, subsamplingScaleImageViewDragClose);
                subsamplingScaleImageViewDragClose.setOrientation(-1);
                subsamplingScaleImageViewDragClose.m30008a(b, aVar);
            }
        }
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    @NonNull
    @SuppressLint({"CheckResult"})
    /* renamed from: a */
    public Object mo4053a(@NonNull ViewGroup viewGroup, final int i) {
        Activity activity = this.f8657b;
        if (activity == null) {
            return viewGroup;
        }
        View inflate = View.inflate(activity, C4728R.C4731layout.sh_item_photoview, null);
        ProgressBar progressBar = (ProgressBar) inflate.findViewById(C4728R.C4730id.progress_view);
        FingerDragHelper fingerDragHelper = (FingerDragHelper) inflate.findViewById(C4728R.C4730id.fingerDragHelper);
        final SubsamplingScaleImageViewDragClose subsamplingScaleImageViewDragClose = (SubsamplingScaleImageViewDragClose) inflate.findViewById(C4728R.C4730id.photo_view);
        final PhotoView photoView = (PhotoView) inflate.findViewById(C4728R.C4730id.gif_view);
        ImageInfo imageInfo = this.f8658e.get(i);
        String originUrl = imageInfo.getOriginUrl();
        String thumbnailUrl = imageInfo.getThumbnailUrl();
        subsamplingScaleImageViewDragClose.setMinimumScaleType(1);
        subsamplingScaleImageViewDragClose.setDoubleTapZoomStyle(2);
        subsamplingScaleImageViewDragClose.setDoubleTapZoomDuration(ImagePreview.m30440a().m30406j());
        subsamplingScaleImageViewDragClose.setMinScale(ImagePreview.m30440a().m30410g());
        subsamplingScaleImageViewDragClose.setMaxScale(ImagePreview.m30440a().m30407i());
        subsamplingScaleImageViewDragClose.setDoubleTapZoomScale(ImagePreview.m30440a().m30408h());
        photoView.setZoomTransitionDuration(ImagePreview.m30440a().m30406j());
        photoView.setMinimumScale(ImagePreview.m30440a().m30410g());
        photoView.setMaximumScale(ImagePreview.m30440a().m30407i());
        photoView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        subsamplingScaleImageViewDragClose.setOnClickListener(new View.OnClickListener() { // from class: cc.shinichi.library.view.a.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (ImagePreview.m30440a().m30403m()) {
                    ImagePreviewAdapter.this.f8657b.finish();
                }
                if (ImagePreview.m30440a().m30398r() != null) {
                    ImagePreview.m30440a().m30398r().m30162a(view, i);
                }
            }
        });
        photoView.setOnClickListener(new View.OnClickListener() { // from class: cc.shinichi.library.view.a.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (ImagePreview.m30440a().m30403m()) {
                    ImagePreviewAdapter.this.f8657b.finish();
                }
                if (ImagePreview.m30440a().m30398r() != null) {
                    ImagePreview.m30440a().m30398r().m30162a(view, i);
                }
            }
        });
        subsamplingScaleImageViewDragClose.setOnLongClickListener(new View.OnLongClickListener() { // from class: cc.shinichi.library.view.a.3
            @Override // android.view.View.OnLongClickListener
            public boolean onLongClick(View view) {
                if (ImagePreview.m30440a().m30397s() != null) {
                    return ImagePreview.m30440a().m30397s().m30161a(view, i);
                }
                return false;
            }
        });
        photoView.setOnLongClickListener(new View.OnLongClickListener() { // from class: cc.shinichi.library.view.a.4
            @Override // android.view.View.OnLongClickListener
            public boolean onLongClick(View view) {
                if (ImagePreview.m30440a().m30397s() != null) {
                    return ImagePreview.m30440a().m30397s().m30161a(view, i);
                }
                return false;
            }
        });
        if (ImagePreview.m30440a().m30404l()) {
            fingerDragHelper.setOnAlphaChangeListener(new FingerDragHelper.AbstractC1270a() { // from class: cc.shinichi.library.view.a.5
                @Override // cc.shinichi.library.view.helper.FingerDragHelper.AbstractC1270a
                /* renamed from: a */
                public void mo30052a(MotionEvent motionEvent, float f) {
                    float abs = 1.0f - (Math.abs(f) / PhoneUtil.m30208b(ImagePreviewAdapter.this.f8657b.getApplicationContext()));
                    if (ImagePreviewAdapter.this.f8657b instanceof ImagePreviewActivity) {
                        ((ImagePreviewActivity) ImagePreviewAdapter.this.f8657b).m30192b(abs);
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
        this.f8660g.remove(originUrl);
        this.f8660g.put(originUrl, photoView);
        this.f8659f.remove(originUrl);
        this.f8659f.put(originUrl, subsamplingScaleImageViewDragClose);
        ImagePreview.LoadStrategy k = ImagePreview.m30440a().m30405k();
        if (k == ImagePreview.LoadStrategy.Default) {
            this.f8661h = thumbnailUrl;
        } else if (k == ImagePreview.LoadStrategy.AlwaysOrigin) {
            this.f8661h = originUrl;
        } else if (k == ImagePreview.LoadStrategy.AlwaysThumb) {
            this.f8661h = thumbnailUrl;
        } else if (k == ImagePreview.LoadStrategy.NetworkAuto) {
            if (NetworkUtil.m30373a(this.f8657b)) {
                this.f8661h = originUrl;
            } else {
                this.f8661h = thumbnailUrl;
            }
        }
        this.f8661h = this.f8661h.trim();
        String str = this.f8661h;
        progressBar.setVisibility(0);
        File a = ImageLoader.m30386a(this.f8657b, originUrl);
        if (a == null || !a.exists()) {
            Glide.m25524a(this.f8657b).mo9404n().mo9436a(str).mo9516b((RequestListener<File>) new C12567(str, subsamplingScaleImageViewDragClose, photoView, progressBar)).m25365a((RequestBuilder<File>) new FileTarget() { // from class: cc.shinichi.library.view.a.6
                @Override // cc.shinichi.library.p068a.FileTarget, com.bumptech.glide.request.p148a.Target
                /* renamed from: a */
                public void mo24329a(@Nullable Drawable drawable) {
                    super.mo24329a(drawable);
                }
            });
        } else if (ImageUtil.m30220e(a.getAbsolutePath())) {
            m30168b(a.getAbsolutePath(), subsamplingScaleImageViewDragClose, photoView, progressBar);
        } else {
            m30169a(a.getAbsolutePath(), subsamplingScaleImageViewDragClose, photoView, progressBar);
        }
        viewGroup.addView(inflate);
        return inflate;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ImagePreviewAdapter.java */
    /* renamed from: cc.shinichi.library.view.a$7 */
    /* loaded from: classes.dex */
    public class C12567 implements RequestListener<File> {

        /* renamed from: a */
        final /* synthetic */ String f8674a;

        /* renamed from: b */
        final /* synthetic */ SubsamplingScaleImageViewDragClose f8675b;

        /* renamed from: c */
        final /* synthetic */ PhotoView f8676c;

        /* renamed from: d */
        final /* synthetic */ ProgressBar f8677d;

        C12567(String str, SubsamplingScaleImageViewDragClose subsamplingScaleImageViewDragClose, PhotoView photoView, ProgressBar progressBar) {
            this.f8674a = str;
            this.f8675b = subsamplingScaleImageViewDragClose;
            this.f8676c = photoView;
            this.f8677d = progressBar;
        }

        @Override // com.bumptech.glide.request.RequestListener
        /* renamed from: a */
        public boolean mo6349a(@Nullable GlideException glideException, Object obj, Target<File> pVar, boolean z) {
            Glide.m25524a(ImagePreviewAdapter.this.f8657b).mo9404n().mo9436a(this.f8674a).mo9516b(new RequestListener<File>() { // from class: cc.shinichi.library.view.a.7.2
                @Override // com.bumptech.glide.request.RequestListener
                /* renamed from: a */
                public boolean mo6349a(@Nullable GlideException glideException2, Object obj2, Target<File> pVar2, boolean z2) {
                    Glide.m25524a(ImagePreviewAdapter.this.f8657b).mo9404n().mo9436a(C12567.this.f8674a).mo9516b(new RequestListener<File>() { // from class: cc.shinichi.library.view.a.7.2.2
                        @Override // com.bumptech.glide.request.RequestListener
                        /* renamed from: a */
                        public boolean mo6349a(@Nullable GlideException glideException3, Object obj3, Target<File> pVar3, boolean z3) {
                            ImagePreviewAdapter.this.m30172a(C12567.this.f8675b, C12567.this.f8676c, C12567.this.f8677d, glideException3);
                            return true;
                        }

                        /* renamed from: a  reason: avoid collision after fix types in other method */
                        public boolean mo6348a(File file, Object obj3, Target<File> pVar3, DataSource dataSource, boolean z3) {
                            ImagePreviewAdapter.this.m30171a(file, C12567.this.f8675b, C12567.this.f8676c, C12567.this.f8677d);
                            return true;
                        }
                    }).m25365a((RequestBuilder<File>) new FileTarget() { // from class: cc.shinichi.library.view.a.7.2.1
                        @Override // cc.shinichi.library.p068a.FileTarget, com.bumptech.glide.request.p148a.Target
                        /* renamed from: a */
                        public void mo24329a(@Nullable Drawable drawable) {
                            super.mo24329a(drawable);
                        }
                    });
                    return true;
                }

                /* renamed from: a  reason: avoid collision after fix types in other method */
                public boolean mo6348a(File file, Object obj2, Target<File> pVar2, DataSource dataSource, boolean z2) {
                    ImagePreviewAdapter.this.m30171a(file, C12567.this.f8675b, C12567.this.f8676c, C12567.this.f8677d);
                    return true;
                }
            }).m25365a((RequestBuilder<File>) new FileTarget() { // from class: cc.shinichi.library.view.a.7.1
                @Override // cc.shinichi.library.p068a.FileTarget, com.bumptech.glide.request.p148a.Target
                /* renamed from: a */
                public void mo24329a(@Nullable Drawable drawable) {
                    super.mo24329a(drawable);
                }
            });
            return true;
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public boolean mo6348a(File file, Object obj, Target<File> pVar, DataSource dataSource, boolean z) {
            ImagePreviewAdapter.this.m30171a(file, this.f8675b, this.f8676c, this.f8677d);
            return true;
        }
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    /* renamed from: a */
    public void mo4052a(ViewGroup viewGroup, int i, Object obj) {
        try {
            viewGroup.removeView((View) obj);
        } catch (Exception e) {
            e.printStackTrace();
        }
        try {
            ImageLoader.m30388a(this.f8657b);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        try {
            if (!(this.f8659f == null || this.f8659f.get(this.f8658e.get(i).getOriginUrl()) == null)) {
                this.f8659f.get(this.f8658e.get(i).getOriginUrl()).destroyDrawingCache();
                this.f8659f.get(this.f8658e.get(i).getOriginUrl()).m30051a();
            }
        } catch (Exception e3) {
            e3.printStackTrace();
        }
        try {
            if (this.f8660g != null && this.f8660g.get(this.f8658e.get(i).getOriginUrl()) != null) {
                this.f8660g.get(this.f8658e.get(i).getOriginUrl()).destroyDrawingCache();
                this.f8660g.get(this.f8658e.get(i).getOriginUrl()).setImageBitmap(null);
            }
        } catch (Exception e4) {
            e4.printStackTrace();
        }
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    /* renamed from: b */
    public void mo8465b(ViewGroup viewGroup, int i, Object obj) {
        super.mo8465b(viewGroup, i, obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m30172a(SubsamplingScaleImageViewDragClose subsamplingScaleImageViewDragClose, ImageView imageView, ProgressBar progressBar, GlideException glideException) {
        progressBar.setVisibility(8);
        imageView.setVisibility(8);
        subsamplingScaleImageViewDragClose.setVisibility(0);
        subsamplingScaleImageViewDragClose.setZoomEnabled(false);
        subsamplingScaleImageViewDragClose.setImage(ImageSource.m29865a(ImagePreview.m30440a().m30399q()));
        String str = "加载失败";
        if (glideException != null) {
            str = str.concat(":\n").concat(glideException.getMessage());
        }
        if (str.length() > 200) {
            str = str.substring(0, 199);
        }
        ToastUtil.m30205a().m30204a(this.f8657b.getApplicationContext(), str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m30171a(File file, SubsamplingScaleImageViewDragClose subsamplingScaleImageViewDragClose, ImageView imageView, ProgressBar progressBar) {
        String absolutePath = file.getAbsolutePath();
        if (ImageUtil.m30220e(absolutePath)) {
            m30168b(absolutePath, subsamplingScaleImageViewDragClose, imageView, progressBar);
        } else {
            m30169a(absolutePath, subsamplingScaleImageViewDragClose, imageView, progressBar);
        }
    }

    /* renamed from: a */
    private void m30170a(String str, SubsamplingScaleImageViewDragClose subsamplingScaleImageViewDragClose) {
        if (ImageUtil.m30235a(this.f8657b, str)) {
            subsamplingScaleImageViewDragClose.setMinimumScaleType(4);
            subsamplingScaleImageViewDragClose.setMinScale(ImageUtil.m30223d(this.f8657b, str));
            subsamplingScaleImageViewDragClose.setMaxScale(ImageUtil.m30221e(this.f8657b, str));
            subsamplingScaleImageViewDragClose.setDoubleTapZoomScale(ImageUtil.m30221e(this.f8657b, str));
            return;
        }
        boolean b = ImageUtil.m30228b(this.f8657b, str);
        boolean c = ImageUtil.m30225c(this.f8657b, str);
        if (b) {
            subsamplingScaleImageViewDragClose.setMinimumScaleType(1);
            subsamplingScaleImageViewDragClose.setMinScale(ImagePreview.m30440a().m30410g());
            subsamplingScaleImageViewDragClose.setMaxScale(ImagePreview.m30440a().m30407i());
            subsamplingScaleImageViewDragClose.setDoubleTapZoomScale(ImageUtil.m30219f(this.f8657b, str));
        } else if (c) {
            subsamplingScaleImageViewDragClose.setMinimumScaleType(3);
            subsamplingScaleImageViewDragClose.setMinScale(ImageUtil.m30217g(this.f8657b, str));
            subsamplingScaleImageViewDragClose.setMaxScale(ImageUtil.m30215h(this.f8657b, str));
            subsamplingScaleImageViewDragClose.setDoubleTapZoomScale(ImageUtil.m30215h(this.f8657b, str));
        } else {
            subsamplingScaleImageViewDragClose.setMinimumScaleType(1);
            subsamplingScaleImageViewDragClose.setMinScale(ImagePreview.m30440a().m30410g());
            subsamplingScaleImageViewDragClose.setMaxScale(ImagePreview.m30440a().m30407i());
            subsamplingScaleImageViewDragClose.setDoubleTapZoomScale(ImagePreview.m30440a().m30408h());
        }
    }

    /* renamed from: a */
    private void m30169a(String str, SubsamplingScaleImageViewDragClose subsamplingScaleImageViewDragClose, ImageView imageView, final ProgressBar progressBar) {
        imageView.setVisibility(8);
        subsamplingScaleImageViewDragClose.setVisibility(0);
        m30170a(str, subsamplingScaleImageViewDragClose);
        subsamplingScaleImageViewDragClose.setOrientation(-1);
        ImageSource a = ImageSource.m29861a(Uri.fromFile(new File(str)));
        if (ImageUtil.m30218f(str)) {
            a.m29858b();
        }
        subsamplingScaleImageViewDragClose.setImage(a);
        subsamplingScaleImageViewDragClose.setOnImageEventListener(new SubsamplingScaleImageViewDragClose.AbstractC1281h() { // from class: cc.shinichi.library.view.a.8
            @Override // cc.shinichi.library.view.helper.SubsamplingScaleImageViewDragClose.AbstractC1281h
            /* renamed from: a */
            public void mo29894a(Exception exc) {
            }

            @Override // cc.shinichi.library.view.helper.SubsamplingScaleImageViewDragClose.AbstractC1281h
            /* renamed from: b */
            public void mo29893b() {
            }

            @Override // cc.shinichi.library.view.helper.SubsamplingScaleImageViewDragClose.AbstractC1281h
            /* renamed from: b */
            public void mo29892b(Exception exc) {
            }

            @Override // cc.shinichi.library.view.helper.SubsamplingScaleImageViewDragClose.AbstractC1281h
            /* renamed from: c */
            public void mo29891c() {
            }

            @Override // cc.shinichi.library.view.helper.SubsamplingScaleImageViewDragClose.AbstractC1281h
            /* renamed from: c */
            public void mo29890c(Exception exc) {
            }

            @Override // cc.shinichi.library.view.helper.SubsamplingScaleImageViewDragClose.AbstractC1281h
            /* renamed from: a */
            public void mo29895a() {
                progressBar.setVisibility(8);
            }
        });
    }

    /* renamed from: b */
    private void m30168b(String str, final SubsamplingScaleImageViewDragClose subsamplingScaleImageViewDragClose, final ImageView imageView, final ProgressBar progressBar) {
        imageView.setVisibility(0);
        subsamplingScaleImageViewDragClose.setVisibility(8);
        Glide.m25524a(this.f8657b).mo9406l().mo9436a(str).mo9550a((BaseRequestOptions<?>) new RequestOptions().mo9553a(DiskCacheStrategy.f11957d).mo9503c(ImagePreview.m30440a().m30399q())).mo9549a(new RequestListener<GifDrawable>() { // from class: cc.shinichi.library.view.a.9
            @Override // com.bumptech.glide.request.RequestListener
            /* renamed from: a */
            public boolean mo6349a(@Nullable GlideException glideException, Object obj, Target<GifDrawable> pVar, boolean z) {
                imageView.setVisibility(8);
                subsamplingScaleImageViewDragClose.setVisibility(0);
                subsamplingScaleImageViewDragClose.setImage(ImageSource.m29865a(ImagePreview.m30440a().m30399q()));
                return false;
            }

            /* renamed from: a  reason: avoid collision after fix types in other method */
            public boolean mo6348a(GifDrawable cVar, Object obj, Target<GifDrawable> pVar, DataSource dataSource, boolean z) {
                progressBar.setVisibility(8);
                return false;
            }
        }).m25366a(imageView);
    }
}
