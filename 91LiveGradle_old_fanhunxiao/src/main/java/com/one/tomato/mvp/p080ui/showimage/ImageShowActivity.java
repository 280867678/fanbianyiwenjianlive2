package com.one.tomato.mvp.p080ui.showimage;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.widget.TextView;
import com.luck.picture.lib.widget.PreviewViewPager;
import com.one.tomato.R$id;
import com.one.tomato.adapter.ImagePagerAdapter;
import com.one.tomato.entity.ImageBean;
import com.one.tomato.mvp.base.presenter.MvpBasePresenter;
import com.one.tomato.mvp.base.view.IBaseView;
import com.one.tomato.mvp.base.view.MvpBaseActivity;
import com.one.tomato.widget.image.MNGestureView;
import com.totfq.liverr.R;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.one.tomato.mvp.ui.showimage.ImageShowActivity */
/* compiled from: ImageShowActivity.kt */
public final class ImageShowActivity extends MvpBaseActivity<IBaseView, MvpBasePresenter<IBaseView>> {
    public static final Companion Companion = new Companion(null);
    private static final String INTENT_IMGS = INTENT_IMGS;
    private static final String INTENT_POSITION = INTENT_POSITION;
    private static final String INTENT_REVIEW_POST = INTENT_REVIEW_POST;
    private HashMap _$_findViewCache;
    private ArrayList<ImageBean> imageBeans;
    private ImagePagerAdapter pagerAdapter;
    private int position;

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new HashMap();
        }
        View view = (View) this._$_findViewCache.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseActivity
    public int createLayoutView() {
        return R.layout.activity_image_show;
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseActivity
    public MvpBasePresenter<IBaseView> createPresenter() {
        return null;
    }

    public ImageShowActivity() {
        Boolean.valueOf(false);
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseActivity
    public void initView() {
        this.imageBeans = getIntent().getParcelableArrayListExtra(INTENT_IMGS);
        Intent intent = getIntent();
        Intrinsics.checkExpressionValueIsNotNull(intent, "intent");
        this.position = intent.getExtras().getInt(INTENT_POSITION);
        Intent intent2 = getIntent();
        Intrinsics.checkExpressionValueIsNotNull(intent2, "intent");
        Boolean.valueOf(intent2.getExtras().getBoolean(INTENT_REVIEW_POST));
        TextView textView = (TextView) _$_findCachedViewById(R$id.tv_no);
        Intrinsics.checkExpressionValueIsNotNull(textView, "tv_no");
        StringBuilder sb = new StringBuilder();
        sb.append(String.valueOf(this.position + 1));
        sb.append("/");
        ArrayList<ImageBean> arrayList = this.imageBeans;
        sb.append(arrayList != null ? Integer.valueOf(arrayList.size()) : null);
        textView.setText(sb.toString());
        this.pagerAdapter = new ImagePagerAdapter(getMContext(), this.imageBeans);
        PreviewViewPager previewViewPager = (PreviewViewPager) _$_findCachedViewById(R$id.viewpager);
        Intrinsics.checkExpressionValueIsNotNull(previewViewPager, "viewpager");
        previewViewPager.setAdapter(this.pagerAdapter);
        PreviewViewPager previewViewPager2 = (PreviewViewPager) _$_findCachedViewById(R$id.viewpager);
        Intrinsics.checkExpressionValueIsNotNull(previewViewPager2, "viewpager");
        previewViewPager2.setCurrentItem(this.position);
        ((PreviewViewPager) _$_findCachedViewById(R$id.viewpager)).setOnPageChangeListener(new ImageShowActivity$initView$1(this));
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseActivity
    public void initData() {
        ((MNGestureView) _$_findCachedViewById(R$id.mn_view)).setOnSwipeListener(new ImageShowActivity$initData$1(this));
    }

    @Override // android.support.p002v4.app.FragmentActivity
    public void onBackPressed() {
        this.pagerAdapter = null;
        PreviewViewPager previewViewPager = (PreviewViewPager) _$_findCachedViewById(R$id.viewpager);
        Intrinsics.checkExpressionValueIsNotNull(previewViewPager, "viewpager");
        previewViewPager.setAdapter(null);
        finish();
        overridePendingTransition(0, R.anim.mn_show_image_exit);
    }

    /* renamed from: com.one.tomato.mvp.ui.showimage.ImageShowActivity$Companion */
    /* compiled from: ImageShowActivity.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String getINTENT_IMGS() {
            return ImageShowActivity.INTENT_IMGS;
        }

        public final String getINTENT_POSITION() {
            return ImageShowActivity.INTENT_POSITION;
        }

        public final void startActivity(Context context, ArrayList<ImageBean> arrayList, int i) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            Intrinsics.checkParameterIsNotNull(arrayList, "imageBeans");
            Intent intent = new Intent();
            intent.setClass(context, ImageShowActivity.class);
            intent.putParcelableArrayListExtra(getINTENT_IMGS(), arrayList);
            intent.putExtra(getINTENT_POSITION(), i);
            context.startActivity(intent);
            ((Activity) context).overridePendingTransition(R.anim.scale_small_in, 0);
        }
    }
}
