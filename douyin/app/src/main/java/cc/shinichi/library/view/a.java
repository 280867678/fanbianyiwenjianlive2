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
import cc.shinichi.library.ImagePreview;
import cc.shinichi.library.bean.ImageInfo;
import cc.shinichi.library.view.helper.FingerDragHelper;
import cc.shinichi.library.view.helper.SubsamplingScaleImageViewDragClose;
import cc.shinichi.library.view.photoview.PhotoView;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.load.engine.j;
import com.bumptech.glide.request.k.p;
import com.niming.framework.R;
import java.io.File;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: ImagePreviewAdapter.java */
/* loaded from: classes.dex */
public class a extends androidx.viewpager.widget.a {
    private static final String j = "ImagePreview";
    private Activity e;
    private List<ImageInfo> f;
    private HashMap<String, SubsamplingScaleImageViewDragClose> g = new HashMap<>();
    private HashMap<String, PhotoView> h = new HashMap<>();
    private String i = "";

    /* compiled from: ImagePreviewAdapter.java */
    /* renamed from: cc.shinichi.library.view.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    class View$OnClickListenerC0110a implements View.OnClickListener {
        final /* synthetic */ int o0;

        View$OnClickListenerC0110a(int i) {
            this.o0 = i;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (ImagePreview.x().q()) {
                a.this.e.finish();
            }
            if (ImagePreview.x().a() != null) {
                ImagePreview.x().a().a(view, this.o0);
            }
        }
    }

    /* compiled from: ImagePreviewAdapter.java */
    /* loaded from: classes.dex */
    class b implements View.OnClickListener {
        final /* synthetic */ int o0;

        b(int i) {
            this.o0 = i;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (ImagePreview.x().q()) {
                a.this.e.finish();
            }
            if (ImagePreview.x().a() != null) {
                ImagePreview.x().a().a(view, this.o0);
            }
        }
    }

    /* compiled from: ImagePreviewAdapter.java */
    /* loaded from: classes.dex */
    class c implements View.OnLongClickListener {
        final /* synthetic */ int o0;

        c(int i) {
            this.o0 = i;
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            if (ImagePreview.x().b() != null) {
                return ImagePreview.x().b().a(view, this.o0);
            }
            return false;
        }
    }

    /* compiled from: ImagePreviewAdapter.java */
    /* loaded from: classes.dex */
    class d implements View.OnLongClickListener {
        final /* synthetic */ int o0;

        d(int i) {
            this.o0 = i;
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            if (ImagePreview.x().b() != null) {
                return ImagePreview.x().b().a(view, this.o0);
            }
            return false;
        }
    }

    /* compiled from: ImagePreviewAdapter.java */
    /* loaded from: classes.dex */
    class e implements FingerDragHelper.g {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ PhotoView f2854a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ SubsamplingScaleImageViewDragClose f2855b;

        e(PhotoView photoView, SubsamplingScaleImageViewDragClose subsamplingScaleImageViewDragClose) {
            this.f2854a = photoView;
            this.f2855b = subsamplingScaleImageViewDragClose;
        }

        @Override // cc.shinichi.library.view.helper.FingerDragHelper.g
        public void a(MotionEvent motionEvent, float f) {
            float abs = 1.0f - (Math.abs(f) / cc.shinichi.library.b.a.f.a.a(a.this.e.getApplicationContext()));
            if (a.this.e instanceof ImagePreviewActivity) {
                ((ImagePreviewActivity) a.this.e).b(abs);
            }
            if (this.f2854a.getVisibility() == 0) {
                this.f2854a.setScaleY(abs);
                this.f2854a.setScaleX(abs);
            }
            if (this.f2855b.getVisibility() == 0) {
                this.f2855b.setScaleY(abs);
                this.f2855b.setScaleX(abs);
            }
        }
    }

    /* compiled from: ImagePreviewAdapter.java */
    /* loaded from: classes.dex */
    class f extends cc.shinichi.library.a.a {
        f() {
        }

        @Override // cc.shinichi.library.a.a, com.bumptech.glide.request.k.p
        public void b(@Nullable Drawable drawable) {
            super.b(drawable);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ImagePreviewAdapter.java */
    /* loaded from: classes.dex */
    public class g implements com.bumptech.glide.request.f<File> {
        final /* synthetic */ String o0;
        final /* synthetic */ SubsamplingScaleImageViewDragClose p0;
        final /* synthetic */ PhotoView q0;
        final /* synthetic */ ProgressBar r0;

        /* compiled from: ImagePreviewAdapter.java */
        /* renamed from: cc.shinichi.library.view.a$g$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        class C0111a extends cc.shinichi.library.a.a {
            C0111a() {
            }

            @Override // cc.shinichi.library.a.a, com.bumptech.glide.request.k.p
            public void b(@Nullable Drawable drawable) {
                super.b(drawable);
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: ImagePreviewAdapter.java */
        /* loaded from: classes.dex */
        public class b implements com.bumptech.glide.request.f<File> {

            /* compiled from: ImagePreviewAdapter.java */
            /* renamed from: cc.shinichi.library.view.a$g$b$a  reason: collision with other inner class name */
            /* loaded from: classes.dex */
            class C0112a extends cc.shinichi.library.a.a {
                C0112a() {
                }

                @Override // cc.shinichi.library.a.a, com.bumptech.glide.request.k.p
                public void b(@Nullable Drawable drawable) {
                    super.b(drawable);
                }
            }

            /* compiled from: ImagePreviewAdapter.java */
            /* renamed from: cc.shinichi.library.view.a$g$b$b  reason: collision with other inner class name */
            /* loaded from: classes.dex */
            class C0113b implements com.bumptech.glide.request.f<File> {
                C0113b() {
                }

                @Override // com.bumptech.glide.request.f
                public boolean a(@Nullable GlideException glideException, Object obj, p<File> pVar, boolean z) {
                    g gVar = g.this;
                    a.this.a(gVar.p0, gVar.q0, gVar.r0, glideException);
                    return true;
                }

                public boolean a(File file, Object obj, p<File> pVar, DataSource dataSource, boolean z) {
                    g gVar = g.this;
                    a.this.a(file, gVar.p0, gVar.q0, gVar.r0);
                    return true;
                }
            }

            b() {
            }

            @Override // com.bumptech.glide.request.f
            public boolean a(@Nullable GlideException glideException, Object obj, p<File> pVar, boolean z) {
                com.bumptech.glide.c.a(a.this.e).g().a(g.this.o0).a((com.bumptech.glide.request.f<File>) new C0113b()).b((com.bumptech.glide.h<File>) new C0112a());
                return true;
            }

            public boolean a(File file, Object obj, p<File> pVar, DataSource dataSource, boolean z) {
                g gVar = g.this;
                a.this.a(file, gVar.p0, gVar.q0, gVar.r0);
                return true;
            }
        }

        g(String str, SubsamplingScaleImageViewDragClose subsamplingScaleImageViewDragClose, PhotoView photoView, ProgressBar progressBar) {
            this.o0 = str;
            this.p0 = subsamplingScaleImageViewDragClose;
            this.q0 = photoView;
            this.r0 = progressBar;
        }

        @Override // com.bumptech.glide.request.f
        public boolean a(@Nullable GlideException glideException, Object obj, p<File> pVar, boolean z) {
            com.bumptech.glide.c.a(a.this.e).g().a(this.o0).a((com.bumptech.glide.request.f<File>) new b()).b((com.bumptech.glide.h<File>) new C0111a());
            return true;
        }

        public boolean a(File file, Object obj, p<File> pVar, DataSource dataSource, boolean z) {
            a.this.a(file, this.p0, this.q0, this.r0);
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ImagePreviewAdapter.java */
    /* loaded from: classes.dex */
    public class h implements SubsamplingScaleImageViewDragClose.k {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ ProgressBar f2857a;

        h(ProgressBar progressBar) {
            this.f2857a = progressBar;
        }

        @Override // cc.shinichi.library.view.helper.SubsamplingScaleImageViewDragClose.k
        public void onImageLoadError(Exception exc) {
        }

        @Override // cc.shinichi.library.view.helper.SubsamplingScaleImageViewDragClose.k
        public void onImageLoaded() {
        }

        @Override // cc.shinichi.library.view.helper.SubsamplingScaleImageViewDragClose.k
        public void onPreviewLoadError(Exception exc) {
        }

        @Override // cc.shinichi.library.view.helper.SubsamplingScaleImageViewDragClose.k
        public void onPreviewReleased() {
        }

        @Override // cc.shinichi.library.view.helper.SubsamplingScaleImageViewDragClose.k
        public void onReady() {
            this.f2857a.setVisibility(8);
        }

        @Override // cc.shinichi.library.view.helper.SubsamplingScaleImageViewDragClose.k
        public void onTileLoadError(Exception exc) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ImagePreviewAdapter.java */
    /* loaded from: classes.dex */
    public class i implements com.bumptech.glide.request.f<com.bumptech.glide.load.l.g.c> {
        final /* synthetic */ ImageView o0;
        final /* synthetic */ SubsamplingScaleImageViewDragClose p0;
        final /* synthetic */ ProgressBar q0;

        i(ImageView imageView, SubsamplingScaleImageViewDragClose subsamplingScaleImageViewDragClose, ProgressBar progressBar) {
            this.o0 = imageView;
            this.p0 = subsamplingScaleImageViewDragClose;
            this.q0 = progressBar;
        }

        @Override // com.bumptech.glide.request.f
        public boolean a(@Nullable GlideException glideException, Object obj, p<com.bumptech.glide.load.l.g.c> pVar, boolean z) {
            this.o0.setVisibility(8);
            this.p0.setVisibility(0);
            this.p0.setImage(cc.shinichi.library.view.helper.a.a(ImagePreview.x().f()));
            return false;
        }

        public boolean a(com.bumptech.glide.load.l.g.c cVar, Object obj, p<com.bumptech.glide.load.l.g.c> pVar, DataSource dataSource, boolean z) {
            this.q0.setVisibility(8);
            return false;
        }
    }

    public a(Activity activity, @NonNull List<ImageInfo> list) {
        this.f = list;
        this.e = activity;
    }

    @Override // androidx.viewpager.widget.a
    public int a(Object obj) {
        return -2;
    }

    @Override // androidx.viewpager.widget.a
    public boolean a(View view, Object obj) {
        return view == obj;
    }

    @Override // androidx.viewpager.widget.a
    public void b(ViewGroup viewGroup, int i2, Object obj) {
        super.b(viewGroup, i2, obj);
    }

    public void d() {
        try {
            if (this.g != null && this.g.size() > 0) {
                for (Map.Entry<String, SubsamplingScaleImageViewDragClose> entry : this.g.entrySet()) {
                    if (!(entry == null || entry.getValue() == null)) {
                        entry.getValue().destroyDrawingCache();
                        entry.getValue().j();
                    }
                }
                this.g.clear();
                this.g = null;
            }
            if (this.h != null && this.h.size() > 0) {
                for (Map.Entry<String, PhotoView> entry2 : this.h.entrySet()) {
                    if (!(entry2 == null || entry2.getValue() == null)) {
                        entry2.getValue().destroyDrawingCache();
                        entry2.getValue().setImageBitmap(null);
                    }
                }
                this.h.clear();
                this.h = null;
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    private void b(String str, SubsamplingScaleImageViewDragClose subsamplingScaleImageViewDragClose, ImageView imageView, ProgressBar progressBar) {
        imageView.setVisibility(8);
        subsamplingScaleImageViewDragClose.setVisibility(0);
        a(str, subsamplingScaleImageViewDragClose);
        subsamplingScaleImageViewDragClose.setOrientation(-1);
        cc.shinichi.library.view.helper.a a2 = cc.shinichi.library.view.helper.a.a(Uri.fromFile(new File(str)));
        if (cc.shinichi.library.b.a.d.b.e(str)) {
            a2.i();
        }
        subsamplingScaleImageViewDragClose.setImage(a2);
        subsamplingScaleImageViewDragClose.setOnImageEventListener(new h(progressBar));
    }

    @Override // androidx.viewpager.widget.a
    public int a() {
        return this.f.size();
    }

    public void a(ImageInfo imageInfo) {
        String originUrl = imageInfo.getOriginUrl();
        HashMap<String, SubsamplingScaleImageViewDragClose> hashMap = this.g;
        if (hashMap == null || this.h == null) {
            b();
        } else if (hashMap.get(originUrl) == null || this.h.get(originUrl) == null) {
            b();
        } else {
            SubsamplingScaleImageViewDragClose subsamplingScaleImageViewDragClose = this.g.get(imageInfo.getOriginUrl());
            PhotoView photoView = this.h.get(imageInfo.getOriginUrl());
            File a2 = cc.shinichi.library.a.b.a(this.e, imageInfo.getOriginUrl());
            if (a2 == null || !a2.exists()) {
                b();
            } else if (cc.shinichi.library.b.a.d.b.f(a2.getAbsolutePath())) {
                photoView.setVisibility(0);
                subsamplingScaleImageViewDragClose.setVisibility(8);
                com.bumptech.glide.c.a(this.e).f().a(a2).a((com.bumptech.glide.request.a<?>) new com.bumptech.glide.request.g().a(j.f3831d).b(ImagePreview.x().f())).a((ImageView) photoView);
            } else {
                photoView.setVisibility(8);
                subsamplingScaleImageViewDragClose.setVisibility(0);
                File a3 = cc.shinichi.library.a.b.a(this.e, imageInfo.getThumbnailUrl());
                cc.shinichi.library.view.helper.a aVar = null;
                if (a3 != null && a3.exists()) {
                    String absolutePath = a3.getAbsolutePath();
                    aVar = cc.shinichi.library.view.helper.a.a(cc.shinichi.library.b.a.d.b.a(absolutePath, cc.shinichi.library.b.a.d.b.a(absolutePath)));
                    int i2 = cc.shinichi.library.b.a.d.b.d(absolutePath)[0];
                    int i3 = cc.shinichi.library.b.a.d.b.d(absolutePath)[1];
                    if (cc.shinichi.library.b.a.d.b.e(a2.getAbsolutePath())) {
                        aVar.i();
                    }
                    aVar.a(i2, i3);
                }
                String absolutePath2 = a2.getAbsolutePath();
                cc.shinichi.library.view.helper.a b2 = cc.shinichi.library.view.helper.a.b(absolutePath2);
                int i4 = cc.shinichi.library.b.a.d.b.d(absolutePath2)[0];
                int i5 = cc.shinichi.library.b.a.d.b.d(absolutePath2)[1];
                if (cc.shinichi.library.b.a.d.b.e(a2.getAbsolutePath())) {
                    b2.i();
                }
                b2.a(i4, i5);
                a(absolutePath2, subsamplingScaleImageViewDragClose);
                subsamplingScaleImageViewDragClose.setOrientation(-1);
                subsamplingScaleImageViewDragClose.a(b2, aVar);
            }
        }
    }

    @Override // androidx.viewpager.widget.a
    @NonNull
    @SuppressLint({"CheckResult"})
    public Object a(@NonNull ViewGroup viewGroup, int i2) {
        Activity activity = this.e;
        if (activity == null) {
            return viewGroup;
        }
        View inflate = View.inflate(activity, R.layout.sh_item_photoview, null);
        ProgressBar progressBar = (ProgressBar) inflate.findViewById(R.id.progress_view);
        FingerDragHelper fingerDragHelper = (FingerDragHelper) inflate.findViewById(R.id.fingerDragHelper);
        SubsamplingScaleImageViewDragClose subsamplingScaleImageViewDragClose = (SubsamplingScaleImageViewDragClose) inflate.findViewById(R.id.photo_view);
        PhotoView photoView = (PhotoView) inflate.findViewById(R.id.gif_view);
        ImageInfo imageInfo = this.f.get(i2);
        String originUrl = imageInfo.getOriginUrl();
        String thumbnailUrl = imageInfo.getThumbnailUrl();
        subsamplingScaleImageViewDragClose.setMinimumScaleType(1);
        subsamplingScaleImageViewDragClose.setDoubleTapZoomStyle(2);
        subsamplingScaleImageViewDragClose.setDoubleTapZoomDuration(ImagePreview.x().p());
        subsamplingScaleImageViewDragClose.setMinScale(ImagePreview.x().m());
        subsamplingScaleImageViewDragClose.setMaxScale(ImagePreview.x().k());
        subsamplingScaleImageViewDragClose.setDoubleTapZoomScale(ImagePreview.x().l());
        photoView.setZoomTransitionDuration(ImagePreview.x().p());
        photoView.setMinimumScale(ImagePreview.x().m());
        photoView.setMaximumScale(ImagePreview.x().k());
        photoView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        subsamplingScaleImageViewDragClose.setOnClickListener(new View$OnClickListenerC0110a(i2));
        photoView.setOnClickListener(new b(i2));
        subsamplingScaleImageViewDragClose.setOnLongClickListener(new c(i2));
        photoView.setOnLongClickListener(new d(i2));
        if (ImagePreview.x().r()) {
            fingerDragHelper.setOnAlphaChangeListener(new e(photoView, subsamplingScaleImageViewDragClose));
        }
        this.h.remove(originUrl);
        this.h.put(originUrl, photoView);
        this.g.remove(originUrl);
        this.g.put(originUrl, subsamplingScaleImageViewDragClose);
        ImagePreview.LoadStrategy j2 = ImagePreview.x().j();
        if (j2 == ImagePreview.LoadStrategy.Default) {
            this.i = thumbnailUrl;
        } else if (j2 == ImagePreview.LoadStrategy.AlwaysOrigin) {
            this.i = originUrl;
        } else if (j2 == ImagePreview.LoadStrategy.AlwaysThumb) {
            this.i = thumbnailUrl;
        } else if (j2 == ImagePreview.LoadStrategy.NetworkAuto) {
            if (cc.shinichi.library.b.a.a.b.b(this.e)) {
                this.i = originUrl;
            } else {
                this.i = thumbnailUrl;
            }
        }
        this.i = this.i.trim();
        String str = this.i;
        progressBar.setVisibility(0);
        File a2 = cc.shinichi.library.a.b.a(this.e, originUrl);
        if (a2 == null || !a2.exists()) {
            com.bumptech.glide.c.a(this.e).g().a(str).a((com.bumptech.glide.request.f<File>) new g(str, subsamplingScaleImageViewDragClose, photoView, progressBar)).b((com.bumptech.glide.h<File>) new f());
        } else if (cc.shinichi.library.b.a.d.b.f(a2.getAbsolutePath())) {
            a(a2.getAbsolutePath(), subsamplingScaleImageViewDragClose, photoView, progressBar);
        } else {
            b(a2.getAbsolutePath(), subsamplingScaleImageViewDragClose, photoView, progressBar);
        }
        viewGroup.addView(inflate);
        return inflate;
    }

    @Override // androidx.viewpager.widget.a
    public void a(ViewGroup viewGroup, int i2, Object obj) {
        try {
            viewGroup.removeView((View) obj);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        try {
            cc.shinichi.library.a.b.a(this.e);
        } catch (Exception e3) {
            e3.printStackTrace();
        }
        try {
            if (!(this.g == null || this.g.get(this.f.get(i2).getOriginUrl()) == null)) {
                this.g.get(this.f.get(i2).getOriginUrl()).destroyDrawingCache();
                this.g.get(this.f.get(i2).getOriginUrl()).j();
            }
        } catch (Exception e4) {
            e4.printStackTrace();
        }
        try {
            if (this.h != null && this.h.get(this.f.get(i2).getOriginUrl()) != null) {
                this.h.get(this.f.get(i2).getOriginUrl()).destroyDrawingCache();
                this.h.get(this.f.get(i2).getOriginUrl()).setImageBitmap(null);
            }
        } catch (Exception e5) {
            e5.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(SubsamplingScaleImageViewDragClose subsamplingScaleImageViewDragClose, ImageView imageView, ProgressBar progressBar, GlideException glideException) {
        progressBar.setVisibility(8);
        imageView.setVisibility(8);
        subsamplingScaleImageViewDragClose.setVisibility(0);
        subsamplingScaleImageViewDragClose.setZoomEnabled(false);
        subsamplingScaleImageViewDragClose.setImage(cc.shinichi.library.view.helper.a.a(ImagePreview.x().f()));
        String str = "加载失败";
        if (glideException != null) {
            str = str.concat(":\n").concat(glideException.getMessage());
        }
        if (str.length() > 200) {
            str = str.substring(0, 199);
        }
        cc.shinichi.library.b.a.f.b.a().b(this.e.getApplicationContext(), str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(File file, SubsamplingScaleImageViewDragClose subsamplingScaleImageViewDragClose, ImageView imageView, ProgressBar progressBar) {
        String absolutePath = file.getAbsolutePath();
        if (cc.shinichi.library.b.a.d.b.f(absolutePath)) {
            a(absolutePath, subsamplingScaleImageViewDragClose, imageView, progressBar);
        } else {
            b(absolutePath, subsamplingScaleImageViewDragClose, imageView, progressBar);
        }
    }

    private void a(String str, SubsamplingScaleImageViewDragClose subsamplingScaleImageViewDragClose) {
        if (cc.shinichi.library.b.a.d.b.f(this.e, str)) {
            subsamplingScaleImageViewDragClose.setMinimumScaleType(4);
            subsamplingScaleImageViewDragClose.setMinScale(cc.shinichi.library.b.a.d.b.b(this.e, str));
            subsamplingScaleImageViewDragClose.setMaxScale(cc.shinichi.library.b.a.d.b.a(this.e, str));
            subsamplingScaleImageViewDragClose.setDoubleTapZoomScale(cc.shinichi.library.b.a.d.b.a(this.e, str));
            return;
        }
        boolean h2 = cc.shinichi.library.b.a.d.b.h(this.e, str);
        boolean g2 = cc.shinichi.library.b.a.d.b.g(this.e, str);
        if (h2) {
            subsamplingScaleImageViewDragClose.setMinimumScaleType(1);
            subsamplingScaleImageViewDragClose.setMinScale(ImagePreview.x().m());
            subsamplingScaleImageViewDragClose.setMaxScale(ImagePreview.x().k());
            subsamplingScaleImageViewDragClose.setDoubleTapZoomScale(cc.shinichi.library.b.a.d.b.e(this.e, str));
        } else if (g2) {
            subsamplingScaleImageViewDragClose.setMinimumScaleType(3);
            subsamplingScaleImageViewDragClose.setMinScale(cc.shinichi.library.b.a.d.b.d(this.e, str));
            subsamplingScaleImageViewDragClose.setMaxScale(cc.shinichi.library.b.a.d.b.c(this.e, str));
            subsamplingScaleImageViewDragClose.setDoubleTapZoomScale(cc.shinichi.library.b.a.d.b.c(this.e, str));
        } else {
            subsamplingScaleImageViewDragClose.setMinimumScaleType(1);
            subsamplingScaleImageViewDragClose.setMinScale(ImagePreview.x().m());
            subsamplingScaleImageViewDragClose.setMaxScale(ImagePreview.x().k());
            subsamplingScaleImageViewDragClose.setDoubleTapZoomScale(ImagePreview.x().l());
        }
    }

    private void a(String str, SubsamplingScaleImageViewDragClose subsamplingScaleImageViewDragClose, ImageView imageView, ProgressBar progressBar) {
        imageView.setVisibility(0);
        subsamplingScaleImageViewDragClose.setVisibility(8);
        com.bumptech.glide.c.a(this.e).f().a(str).a((com.bumptech.glide.request.a<?>) new com.bumptech.glide.request.g().a(j.f3831d).b(ImagePreview.x().f())).b((com.bumptech.glide.request.f<com.bumptech.glide.load.l.g.c>) new i(imageView, subsamplingScaleImageViewDragClose, progressBar)).a(imageView);
    }
}
