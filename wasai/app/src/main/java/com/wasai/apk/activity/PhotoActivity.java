package com.wasai.apk.activity;

import android.graphics.drawable.Drawable;
import android.support.p025v4.app.FragmentActivity;
import android.view.View;
import android.widget.ImageView;
import butterknife.BindView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.TransitionOptions;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.p245b.GlideException;
import com.bumptech.glide.load.p252d.p255c.DrawableTransitionOptions;
import com.bumptech.glide.p237e.RequestListener;
import com.bumptech.glide.p237e.p238a.Target;
import com.github.chrisbanes.photoview.OnPhotoTapListener;
import com.github.chrisbanes.photoview.PhotoView;
import com.github.chrisbanes.photoview.PhotoViewAttacher;
import com.wasai.apk.R;
import com.wasai.apk.base.BaseActivity;

/* loaded from: classes2.dex */
public class PhotoActivity extends BaseActivity {
    @BindView
    PhotoView mContentPv;

    @Override // com.wasai.apk.base.BaseActivity
    protected boolean supportFullScreen() {
        return true;
    }

    @Override // com.wasai.apk.base.BaseActivity
    protected View getContentView() {
        return inflate(R.layout.activity_photo_layout);
    }

    @Override // com.wasai.apk.base.BaseActivity
    protected void onContentAdded() {
        needHeader(false);
        String stringExtra = getIntent().getStringExtra("image_url");
        final PhotoViewAttacher kVar = new PhotoViewAttacher(this.mContentPv);
        Glide.m11477a((FragmentActivity) this).m11132a(stringExtra).m11158a((TransitionOptions<?, ? super Drawable>) DrawableTransitionOptions.m10574a(300)).m11159a(new RequestListener<Drawable>() { // from class: com.wasai.apk.activity.PhotoActivity.1
            @Override // com.bumptech.glide.p237e.RequestListener
            public boolean onLoadFailed(GlideException qVar, Object obj, Target<Drawable> hVar, boolean z) {
                return false;
            }

            /* renamed from: a */
            public boolean onResourceReady(Drawable drawable, Object obj, Target<Drawable> hVar, DataSource aVar, boolean z) {
                kVar.m9864g();
                return false;
            }
        }).m11167a((ImageView) this.mContentPv);
        kVar.m9892a(new OnPhotoTapListener() { // from class: com.wasai.apk.activity.PhotoActivity.2
            @Override // com.github.chrisbanes.photoview.OnPhotoTapListener
            /* renamed from: a */
            public void mo4112a(ImageView imageView, float f, float f2) {
                PhotoActivity.this.finish();
            }
        });
    }
}
