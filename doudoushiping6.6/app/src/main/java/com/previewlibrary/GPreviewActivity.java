package com.previewlibrary;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.support.annotation.AbstractC0235i;
import android.support.p019v4.app.Fragment;
import android.support.p019v4.app.FragmentActivity;
import android.support.p019v4.app.FragmentManager;
import android.support.p019v4.app.FragmentStatePagerAdapter;
import android.support.p019v4.view.ViewPager;
import android.view.ViewTreeObserver;
import android.widget.TextView;
import com.previewlibrary.GPreviewBuilder;
import com.previewlibrary.enitity.IThumbViewInfo;
import com.previewlibrary.enitity.ImageViewInfo;
import com.previewlibrary.view.BasePhotoFragment;
import com.previewlibrary.wight.BezierBannerView;
import com.previewlibrary.wight.PhotoViewPager;
import com.previewlibrary.wight.SmoothImageView;
import com.umeng.socialize.net.dplus.C16398a;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes4.dex */
public class GPreviewActivity extends FragmentActivity {

    /* renamed from: c */
    private static final String f38582c = "com.previewlibrary.GPreviewActivity";

    /* renamed from: b */
    protected int f38584b;

    /* renamed from: d */
    private List<IThumbViewInfo> f38585d;

    /* renamed from: f */
    private PhotoViewPager f38587f;

    /* renamed from: g */
    private TextView f38588g;

    /* renamed from: h */
    private BezierBannerView f38589h;

    /* renamed from: i */
    private GPreviewBuilder.IndicatorType f38590i;

    /* renamed from: a */
    protected boolean f38583a = false;

    /* renamed from: e */
    private List<BasePhotoFragment> f38586e = new ArrayList();

    /* renamed from: j */
    private boolean f38591j = true;

    /* renamed from: d */
    public int m34034d() {
        return 0;
    }

    /* renamed from: a */
    public static void m34042a(Context context, ArrayList<ImageViewInfo> arrayList, int i) {
        Intent intent = new Intent(context, GPreviewActivity.class);
        intent.putExtra(C16398a.f51281O, i);
        intent.putParcelableArrayListExtra("imagePaths", arrayList);
        intent.putExtra("type", GPreviewBuilder.IndicatorType.Dot);
        context.startActivity(intent);
    }

    /* renamed from: b */
    public static void m34038b(Context context, ArrayList<String> arrayList, int i) {
        ArrayList arrayList2 = new ArrayList();
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            arrayList2.add(new ImageViewInfo(arrayList.get(i2)));
        }
        m34042a(context, arrayList2, i);
    }

    /* renamed from: a */
    public static void m34043a(Context context, String str) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(str);
        m34038b(context, arrayList, 0);
    }

    /* renamed from: a */
    public static void m34044a(Context context, ImageViewInfo imageViewInfo) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(imageViewInfo);
        m34042a(context, arrayList, 0);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    @AbstractC0235i
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        m34032e();
        if (m34034d() == 0) {
            setContentView(C11281R.C11285layout.activity_image_preview_photo);
        } else {
            setContentView(m34034d());
        }
        m34030f();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        C11290b.m34009a().m34007b().clearMemory(this);
        PhotoViewPager photoViewPager = this.f38587f;
        if (photoViewPager != null) {
            photoViewPager.setAdapter(null);
            this.f38587f.clearOnPageChangeListeners();
            this.f38587f.removeAllViews();
            this.f38587f = null;
        }
        List<BasePhotoFragment> list = this.f38586e;
        if (list != null) {
            list.clear();
            this.f38586e = null;
        }
        List<IThumbViewInfo> list2 = this.f38585d;
        if (list2 != null) {
            list2.clear();
            this.f38585d = null;
        }
        super.onDestroy();
    }

    /* renamed from: e */
    private void m34032e() {
        this.f38585d = getIntent().getParcelableArrayListExtra("imagePaths");
        this.f38584b = getIntent().getIntExtra(C16398a.f51281O, 0);
        this.f38590i = (GPreviewBuilder.IndicatorType) getIntent().getSerializableExtra("type");
        this.f38591j = getIntent().getBooleanExtra("isShow", true);
        int intExtra = getIntent().getIntExtra("duration", 300);
        boolean booleanExtra = getIntent().getBooleanExtra("isFullscreen", false);
        boolean booleanExtra2 = getIntent().getBooleanExtra("isScale", false);
        SmoothImageView.setFullscreen(booleanExtra);
        SmoothImageView.setIsScale(booleanExtra2);
        if (booleanExtra) {
            setTheme(16973841);
        }
        try {
            SmoothImageView.setDuration(intExtra);
            m34040a(this.f38585d, this.f38584b, (Class) getIntent().getSerializableExtra("className"));
        } catch (Exception unused) {
            m34040a(this.f38585d, this.f38584b, BasePhotoFragment.class);
        }
    }

    /* renamed from: a */
    protected void m34040a(List<IThumbViewInfo> list, int i, Class<? extends BasePhotoFragment> cls) {
        if (list != null) {
            int size = list.size();
            int i2 = 0;
            while (i2 < size) {
                this.f38586e.add(BasePhotoFragment.m33992a(cls, list.get(i2), i == i2, getIntent().getBooleanExtra("isSingleFling", false), getIntent().getBooleanExtra("isDrag", false), getIntent().getFloatExtra("sensitivity", 0.5f)));
                i2++;
            }
            return;
        }
        finish();
    }

    @SuppressLint({"StringFormatMatches"})
    /* renamed from: f */
    private void m34030f() {
        this.f38587f = (PhotoViewPager) findViewById(C11281R.C11284id.viewPager);
        this.f38587f.setAdapter(new C11280a(getSupportFragmentManager()));
        this.f38587f.setCurrentItem(this.f38584b);
        this.f38587f.setOffscreenPageLimit(3);
        this.f38589h = (BezierBannerView) findViewById(C11281R.C11284id.bezierBannerView);
        this.f38588g = (TextView) findViewById(C11281R.C11284id.ltAddDot);
        if (this.f38590i == GPreviewBuilder.IndicatorType.Dot) {
            this.f38589h.setVisibility(0);
            this.f38589h.m33979a(this.f38587f);
        } else {
            this.f38588g.setVisibility(0);
            this.f38588g.setText(getString(C11281R.string.string_count, new Object[]{Integer.valueOf(this.f38584b + 1), Integer.valueOf(this.f38585d.size())}));
            this.f38587f.addOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: com.previewlibrary.GPreviewActivity.1
                @Override // android.support.p019v4.view.ViewPager.OnPageChangeListener
                public void onPageScrollStateChanged(int i) {
                }

                @Override // android.support.p019v4.view.ViewPager.OnPageChangeListener
                public void onPageScrolled(int i, float f, int i2) {
                }

                @Override // android.support.p019v4.view.ViewPager.OnPageChangeListener
                public void onPageSelected(int i) {
                    if (GPreviewActivity.this.f38588g != null) {
                        GPreviewActivity.this.f38588g.setText(GPreviewActivity.this.getString(C11281R.string.string_count, new Object[]{Integer.valueOf(i + 1), Integer.valueOf(GPreviewActivity.this.f38585d.size())}));
                    }
                    GPreviewActivity gPreviewActivity = GPreviewActivity.this;
                    gPreviewActivity.f38584b = i;
                    gPreviewActivity.f38587f.setCurrentItem(GPreviewActivity.this.f38584b, true);
                }
            });
        }
        if (this.f38586e.size() == 1 && !this.f38591j) {
            this.f38589h.setVisibility(8);
            this.f38588g.setVisibility(8);
        }
        this.f38587f.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.previewlibrary.GPreviewActivity.2
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                GPreviewActivity.this.f38587f.getViewTreeObserver().removeGlobalOnLayoutListener(this);
                ((BasePhotoFragment) GPreviewActivity.this.f38586e.get(GPreviewActivity.this.f38584b)).m33991b();
            }
        });
    }

    /* renamed from: a */
    public void m34045a() {
        if (this.f38583a) {
            m34029g();
            return;
        }
        m34036c().setEnabled(false);
        this.f38583a = true;
        int currentItem = this.f38587f.getCurrentItem();
        if (currentItem < this.f38585d.size()) {
            BasePhotoFragment basePhotoFragment = this.f38586e.get(currentItem);
            TextView textView = this.f38588g;
            if (textView != null) {
                textView.setVisibility(8);
            } else {
                this.f38589h.setVisibility(8);
            }
            basePhotoFragment.m33996a(0);
            basePhotoFragment.m33993a(new SmoothImageView.AbstractC11313d() { // from class: com.previewlibrary.GPreviewActivity.3
                @Override // com.previewlibrary.wight.SmoothImageView.AbstractC11313d
                /* renamed from: a */
                public void mo33954a(SmoothImageView.Status status) {
                    GPreviewActivity.this.m34036c().setEnabled(true);
                    GPreviewActivity.this.m34029g();
                }
            });
            m34029g();
            return;
        }
        m34029g();
    }

    @Override // android.app.Activity
    public void finish() {
        BasePhotoFragment.f38612f = null;
        super.finish();
    }

    /* renamed from: b */
    public List<BasePhotoFragment> m34039b() {
        return this.f38586e;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public void m34029g() {
        finish();
        overridePendingTransition(0, 0);
    }

    /* renamed from: c */
    public PhotoViewPager m34036c() {
        return this.f38587f;
    }

    @Override // android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onBackPressed() {
        this.f38583a = false;
        m34045a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.previewlibrary.GPreviewActivity$a */
    /* loaded from: classes4.dex */
    public class C11280a extends FragmentStatePagerAdapter {
        C11280a(FragmentManager fragmentManager) {
            super(fragmentManager);
        }

        @Override // android.support.p019v4.app.FragmentStatePagerAdapter
        public Fragment getItem(int i) {
            return (Fragment) GPreviewActivity.this.f38586e.get(i);
        }

        @Override // android.support.p019v4.view.PagerAdapter
        public int getCount() {
            if (GPreviewActivity.this.f38586e == null) {
                return 0;
            }
            return GPreviewActivity.this.f38586e.size();
        }
    }
}
