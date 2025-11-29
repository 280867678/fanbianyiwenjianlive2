package com.wasai.apk.activity;

import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.support.p025v4.app.FragmentActivity;
import android.support.p025v4.view.PagerAdapter;
import android.support.p025v4.view.ViewPager;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import butterknife.BindView;
import butterknife.OnClick;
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
import com.tencent.qcloud.tim.uikit.utils.TUIKitConstants;
import com.wasai.apk.R;
import com.wasai.apk.base.BaseActivity;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public class SlidePhotoActivity extends BaseActivity {
    @BindView
    ViewPager contentVp;
    private int currentPosition;
    @BindView
    TextView indexTv;

    @Override // com.wasai.apk.base.BaseActivity
    protected boolean isImmersionBarEnabled() {
        return true;
    }

    public static void start(Context context, ArrayList<String> arrayList, int i) {
        if (arrayList != null && arrayList.size() != 0) {
            Intent intent = new Intent(context, SlidePhotoActivity.class);
            intent.putStringArrayListExtra(TUIKitConstants.Selection.LIST, arrayList);
            intent.putExtra("selected", i);
            context.startActivity(intent);
        }
    }

    @Override // com.wasai.apk.base.BaseActivity
    protected View getContentView() {
        return inflate(R.layout.activity_slide_photo);
    }

    @Override // com.wasai.apk.base.BaseActivity
    protected void onContentAdded() {
        needHeader(false);
        initVp();
    }

    @OnClick
    public void onClick() {
        finish();
    }

    private void initVp() {
        final int size;
        final ArrayList<String> stringArrayListExtra = getIntent().getStringArrayListExtra(TUIKitConstants.Selection.LIST);
        if (stringArrayListExtra != null && (size = stringArrayListExtra.size()) != 0) {
            this.contentVp.setAdapter(new PagerAdapter() { // from class: com.wasai.apk.activity.SlidePhotoActivity.1
                @Override // android.support.p025v4.view.PagerAdapter
                public boolean isViewFromObject(View view, Object obj) {
                    return view == obj;
                }

                @Override // android.support.p025v4.view.PagerAdapter
                public int getCount() {
                    return size;
                }

                @Override // android.support.p025v4.view.PagerAdapter
                public Object instantiateItem(ViewGroup viewGroup, int i) {
                    PhotoView createPhotoView = SlidePhotoActivity.this.createPhotoView((String) stringArrayListExtra.get(i));
                    viewGroup.addView(createPhotoView);
                    return createPhotoView;
                }

                @Override // android.support.p025v4.view.PagerAdapter
                public void destroyItem(ViewGroup viewGroup, int i, Object obj) {
                    viewGroup.removeView((View) obj);
                }
            });
            this.contentVp.addOnPageChangeListener(new ViewPager.AbstractC0467f() { // from class: com.wasai.apk.activity.SlidePhotoActivity.2
                @Override // android.support.p025v4.view.ViewPager.AbstractC0467f
                public void onPageScrollStateChanged(int i) {
                }

                @Override // android.support.p025v4.view.ViewPager.AbstractC0467f
                public void onPageScrolled(int i, float f, int i2) {
                }

                @Override // android.support.p025v4.view.ViewPager.AbstractC0467f
                public void onPageSelected(int i) {
                    SlidePhotoActivity.this.currentPosition = i;
                    SlidePhotoActivity.this.indexTv.setText(String.format("%s / %s", Integer.valueOf(i + 1), Integer.valueOf(size)));
                }
            });
            this.currentPosition = getIntent().getIntExtra("selected", 0);
            this.indexTv.setText(String.format("%s / %s", Integer.valueOf(this.currentPosition + 1), Integer.valueOf(size)));
            this.contentVp.setCurrentItem(this.currentPosition);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public PhotoView createPhotoView(String str) {
        PhotoView photoView = new PhotoView(this.mContext);
        final PhotoViewAttacher kVar = new PhotoViewAttacher(photoView);
        Glide.m11477a((FragmentActivity) this).m11132a(str).m11158a((TransitionOptions<?, ? super Drawable>) DrawableTransitionOptions.m10574a(300)).m11159a(new RequestListener<Drawable>() { // from class: com.wasai.apk.activity.SlidePhotoActivity.3
            @Override // com.bumptech.glide.p237e.RequestListener
            public boolean onLoadFailed(GlideException qVar, Object obj, Target<Drawable> hVar, boolean z) {
                return false;
            }

            /* renamed from: a */
            public boolean onResourceReady(Drawable drawable, Object obj, Target<Drawable> hVar, DataSource aVar, boolean z) {
                kVar.m9864g();
                return false;
            }
        }).m11167a((ImageView) photoView);
        kVar.m9892a(new OnPhotoTapListener() { // from class: com.wasai.apk.activity.SlidePhotoActivity.4
            @Override // com.github.chrisbanes.photoview.OnPhotoTapListener
            /* renamed from: a */
            public void mo4112a(ImageView imageView, float f, float f2) {
                SlidePhotoActivity.this.finish();
            }
        });
        return photoView;
    }
}
