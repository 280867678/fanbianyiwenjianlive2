package com.wasai.apk.activity;

import android.os.Bundle;
import android.support.p025v4.app.Fragment;
import android.support.p025v4.app.FragmentStatePagerAdapter;
import android.support.p025v4.view.ViewPager;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import butterknife.BindView;
import com.wasai.apk.R;
import com.wasai.apk.base.BaseActivity;
import com.wasai.apk.bean.ActiveFileBean;
import com.wasai.apk.fragment.PhotoFragment;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class PhotoViewActivity extends BaseActivity {
    @BindView
    ViewPager mContentVp;
    private ArrayList<ImageView> mIndicatorImages = new ArrayList<>();
    @BindView
    LinearLayout mIndicatorLl;

    @Override // com.wasai.apk.base.BaseActivity
    protected boolean supportFullScreen() {
        return true;
    }

    @Override // com.wasai.apk.base.BaseActivity
    protected View getContentView() {
        return inflate(R.layout.activity_photo_view_layout);
    }

    @Override // com.wasai.apk.base.BaseActivity
    protected void onContentAdded() {
        needHeader(false);
        initStart();
    }

    private void initStart() {
        int intExtra = getIntent().getIntExtra("actor_id", 0);
        int intExtra2 = getIntent().getIntExtra("click_position", 0);
        List<ActiveFileBean> list = (List) getIntent().getSerializableExtra("image_url");
        final ArrayList arrayList = new ArrayList();
        if (list != null && list.size() > 0) {
            for (ActiveFileBean activeFileBean : list) {
                PhotoFragment photoFragment = new PhotoFragment();
                Bundle bundle = new Bundle();
                bundle.putSerializable("active_file_bean", activeFileBean);
                bundle.putInt("actor_id", intExtra);
                photoFragment.setArguments(bundle);
                arrayList.add(photoFragment);
            }
        }
        if (arrayList.size() > 0) {
            this.mContentVp.setAdapter(new FragmentStatePagerAdapter(getSupportFragmentManager()) { // from class: com.wasai.apk.activity.PhotoViewActivity.1
                @Override // android.support.p025v4.app.FragmentStatePagerAdapter
                /* renamed from: a */
                public Fragment mo4300a(int i) {
                    return (Fragment) arrayList.get(i);
                }

                @Override // android.support.p025v4.view.PagerAdapter
                public int getCount() {
                    return arrayList.size();
                }
            });
            this.mContentVp.addOnPageChangeListener(new ViewPager.AbstractC0467f() { // from class: com.wasai.apk.activity.PhotoViewActivity.2
                @Override // android.support.p025v4.view.ViewPager.AbstractC0467f
                public void onPageScrollStateChanged(int i) {
                }

                @Override // android.support.p025v4.view.ViewPager.AbstractC0467f
                public void onPageScrolled(int i, float f, int i2) {
                }

                @Override // android.support.p025v4.view.ViewPager.AbstractC0467f
                public void onPageSelected(int i) {
                    if (PhotoViewActivity.this.mIndicatorImages != null && PhotoViewActivity.this.mIndicatorImages.size() > i) {
                        for (int i2 = 0; i2 < PhotoViewActivity.this.mIndicatorImages.size(); i2++) {
                            ImageView imageView = (ImageView) PhotoViewActivity.this.mIndicatorImages.get(i2);
                            if (i2 == i) {
                                imageView.setImageResource(R.drawable.indicator_selected);
                            } else {
                                imageView.setImageResource(R.drawable.indicator_normal);
                            }
                        }
                    }
                }
            });
            this.mContentVp.setCurrentItem(intExtra2);
            this.mContentVp.setOffscreenPageLimit(arrayList.size());
            initIndicator(arrayList.size(), intExtra2);
        }
    }

    private void initIndicator(int i, int i2) {
        for (int i3 = 0; i3 < i; i3++) {
            ImageView imageView = new ImageView(getApplicationContext());
            if (i3 == i2) {
                imageView.setImageResource(R.drawable.indicator_selected);
            } else {
                imageView.setImageResource(R.drawable.indicator_normal);
            }
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
            layoutParams.leftMargin = 10;
            layoutParams.rightMargin = 10;
            imageView.setLayoutParams(layoutParams);
            this.mIndicatorLl.addView(imageView);
            this.mIndicatorImages.add(imageView);
        }
    }
}
