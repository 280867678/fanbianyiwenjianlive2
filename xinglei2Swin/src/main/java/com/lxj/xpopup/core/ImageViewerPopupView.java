package com.lxj.xpopup.core;

import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.View.OnClickListener;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.Adapter;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager.SimpleOnPageChangeListener;
import com.lxj.xpopup.R;
import com.lxj.xpopup.XPopup;
import com.lxj.xpopup.enums.PopupStatus;
import com.lxj.xpopup.interfaces.OnDragChangeListener;
import com.lxj.xpopup.interfaces.OnSrcViewUpdateListener;
import com.lxj.xpopup.interfaces.XPopupImageLoader;
import com.lxj.xpopup.photoview.OnMatrixChangedListener;
import com.lxj.xpopup.photoview.PhotoView;
import com.lxj.xpopup.util.XPermission;
import com.lxj.xpopup.util.XPermission.SimpleCallback;
import com.lxj.xpopup.util.XPopupUtils;
import com.lxj.xpopup.widget.BlankView;
import com.lxj.xpopup.widget.HackyViewPager;
import com.lxj.xpopup.widget.PagerImgLoadingView;
import com.lxj.xpopup.widget.PhotoViewContainer;
import java.util.ArrayList;
import java.util.List;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;

public class ImageViewerPopupView extends BasePopupView implements OnDragChangeListener, OnClickListener {
    protected ArgbEvaluator argbEvaluator = new ArgbEvaluator();
    protected int bgColor = Color.rgb(32, 36, 46);
    protected FrameLayout container = ((FrameLayout) findViewById(R.id.container));
    protected View customView;
    protected XPopupImageLoader imageLoader;
    protected IndicatorAdapter indicatorAdapter;
    protected boolean isCircleIndicator = true;
    protected boolean isInfinite = false;
    protected boolean isShowIndicator = true;
    protected boolean isShowPlaceholder = false;
    protected boolean isShowSaveBtn = true;
    protected HackyViewPager pager;
    protected PhotoViewContainer photoViewContainer;
    protected int placeholderColor = -1;
    protected int placeholderRadius = -1;
    protected int placeholderStrokeColor = -1;
    protected BlankView placeholderView;
    protected int position;
    protected Rect rect = null;
    protected RecyclerView rvIndicator;
    protected PhotoView snapshotView;
    protected ImageView srcView;
    protected OnSrcViewUpdateListener srcViewUpdateListener;
    protected TextView tv_pager_indicator;
    protected TextView tv_save;
    protected List<Object> urls = new ArrayList();

    static class IndicatorAdapter extends Adapter<IndicatorViewHolder> {
        private int indicatorCount;
        private int selectPosition;

        public IndicatorAdapter(int i, int i2) {
            this.indicatorCount = i;
            this.selectPosition = i2;
        }

        @NonNull
        public IndicatorViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
            return new IndicatorViewHolder((ImageView) LayoutInflater.from(viewGroup.getContext()).inflate(R.layout._indicator, viewGroup, false));
        }

        public void onBindViewHolder(@NonNull IndicatorViewHolder indicatorViewHolder, int i) {
            int i2 = R.drawable._white_point;
            if (this.selectPosition != i) {
                i2 = R.drawable._grey_point;
            }
            indicatorViewHolder.indicatorView.setImageResource(i2);
        }

        public int getItemCount() {
            return this.indicatorCount;
        }
    }

    static class IndicatorViewHolder extends ViewHolder {
        public ImageView indicatorView;

        public IndicatorViewHolder(@NonNull View view) {
            super(view);
            this.indicatorView = (ImageView) view.findViewById(R.id.iv_indicator);
        }
    }

    public class PhotoViewAdapter extends PagerAdapter {
        public boolean isViewFromObject(@NonNull View view, @NonNull Object obj) {
            return obj == view;
        }

        public int getCount() {
            ImageViewerPopupView imageViewerPopupView = ImageViewerPopupView.this;
            return imageViewerPopupView.isInfinite ? LockFreeTaskQueueCore.MAX_CAPACITY_MASK : imageViewerPopupView.urls.size();
        }

        @NonNull
        public Object instantiateItem(@NonNull ViewGroup viewGroup, int i) {
            final View pagerImgLoadingView = new PagerImgLoadingView(viewGroup.getContext());
            ImageViewerPopupView imageViewerPopupView = ImageViewerPopupView.this;
            XPopupImageLoader xPopupImageLoader = imageViewerPopupView.imageLoader;
            if (xPopupImageLoader != null) {
                List list = imageViewerPopupView.urls;
                xPopupImageLoader.loadImage(i, list.get(imageViewerPopupView.isInfinite ? i % list.size() : i), pagerImgLoadingView);
            }
            pagerImgLoadingView.getPvImg().setOnMatrixChangeListener(new OnMatrixChangedListener() {
                public void onMatrixChanged(RectF rectF) {
                    if (ImageViewerPopupView.this.snapshotView != null) {
                        rectF = new Matrix();
                        pagerImgLoadingView.getPvImg().getSuppMatrix(rectF);
                        ImageViewerPopupView.this.snapshotView.setSuppMatrix(rectF);
                    }
                }
            });
            viewGroup.addView(pagerImgLoadingView);
            pagerImgLoadingView.setOnClickListener(new ImageViewerPopupView$PhotoViewAdapter$2(this));
            return pagerImgLoadingView;
        }

        public void destroyItem(@NonNull ViewGroup viewGroup, int i, @NonNull Object obj) {
            if ((obj instanceof PagerImgLoadingView) != 0) {
                PagerImgLoadingView pagerImgLoadingView = (PagerImgLoadingView) obj;
                ImageViewerPopupView.this.imageLoader.cleanCache(pagerImgLoadingView.getContext(), pagerImgLoadingView.getPvImg());
            }
            viewGroup.removeView((View) obj);
        }
    }

    protected void doAfterShow() {
    }

    public int getAnimationDuration() {
        return 0;
    }

    public ImageViewerPopupView(@NonNull Context context) {
        super(context);
        if (getImplLayoutId() > 0) {
            this.customView = LayoutInflater.from(getContext()).inflate(getImplLayoutId(), this.container, false);
            this.customView.setVisibility(4);
            this.customView.setAlpha(0.0f);
            this.container.addView(this.customView);
        }
    }

    protected int getPopupLayoutId() {
        return R.layout._xpopup_image_viewer_popup_view;
    }

    protected void initPopupContent() {
        super.initPopupContent();
        this.tv_pager_indicator = (TextView) findViewById(R.id.tv_pager_indicator);
        this.rvIndicator = (RecyclerView) findViewById(R.id.rv_indicator);
        this.rvIndicator.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        this.indicatorAdapter = new IndicatorAdapter(this.urls.size(), this.position);
        this.rvIndicator.setAdapter(this.indicatorAdapter);
        this.tv_save = (TextView) findViewById(R.id.tv_save);
        this.placeholderView = (BlankView) findViewById(R.id.placeholderView);
        this.photoViewContainer = (PhotoViewContainer) findViewById(R.id.photoViewContainer);
        this.photoViewContainer.setOnDragChangeListener(this);
        this.pager = (HackyViewPager) findViewById(R.id.pager);
        this.pager.setAdapter(new PhotoViewAdapter());
        this.pager.setCurrentItem(this.position);
        this.pager.setVisibility(4);
        addOrUpdateSnapshot();
        if (this.isInfinite) {
            this.pager.setOffscreenPageLimit(this.urls.size() / 2);
        }
        this.pager.addOnPageChangeListener(new SimpleOnPageChangeListener() {
            public void onPageSelected(int i) {
                ImageViewerPopupView imageViewerPopupView = ImageViewerPopupView.this;
                imageViewerPopupView.position = i;
                imageViewerPopupView.showPagerIndicator();
                imageViewerPopupView = ImageViewerPopupView.this;
                OnSrcViewUpdateListener onSrcViewUpdateListener = imageViewerPopupView.srcViewUpdateListener;
                if (onSrcViewUpdateListener != null) {
                    onSrcViewUpdateListener.onSrcViewUpdate(imageViewerPopupView, i);
                }
            }
        });
        if (!this.isShowIndicator) {
            this.tv_pager_indicator.setVisibility(8);
        }
        if (!this.isCircleIndicator) {
            this.rvIndicator.setVisibility(8);
        }
        if (this.isShowSaveBtn) {
            this.tv_save.setOnClickListener(this);
        } else {
            this.tv_save.setVisibility(8);
        }
    }

    private void setupPlaceholder() {
        this.placeholderView.setVisibility(this.isShowPlaceholder ? 0 : 4);
        if (this.isShowPlaceholder) {
            int i = this.placeholderColor;
            if (i != -1) {
                this.placeholderView.color = i;
            }
            i = this.placeholderRadius;
            if (i != -1) {
                this.placeholderView.radius = i;
            }
            i = this.placeholderStrokeColor;
            if (i != -1) {
                this.placeholderView.strokeColor = i;
            }
            XPopupUtils.setWidthHeight(this.placeholderView, this.rect.width(), this.rect.height());
            this.placeholderView.setTranslationX((float) this.rect.left);
            this.placeholderView.setTranslationY((float) this.rect.top);
            this.placeholderView.invalidate();
        }
    }

    private void showPagerIndicator() {
        if (this.urls.size() > 1) {
            int size = this.isInfinite ? this.position % this.urls.size() : this.position;
            TextView textView = this.tv_pager_indicator;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(size + 1);
            stringBuilder.append("/");
            stringBuilder.append(this.urls.size());
            textView.setText(stringBuilder.toString());
            this.indicatorAdapter.selectPosition = this.position;
            this.indicatorAdapter.notifyDataSetChanged();
        }
        if (this.isShowSaveBtn) {
            this.tv_save.setVisibility(0);
        }
    }

    private void addOrUpdateSnapshot() {
        if (this.srcView != null) {
            if (this.snapshotView == null) {
                this.snapshotView = new PhotoView(getContext());
                this.photoViewContainer.addView(this.snapshotView);
                this.snapshotView.setScaleType(this.srcView.getScaleType());
                this.snapshotView.setTranslationX((float) this.rect.left);
                this.snapshotView.setTranslationY((float) this.rect.top);
                XPopupUtils.setWidthHeight(this.snapshotView, this.rect.width(), this.rect.height());
            }
            setupPlaceholder();
            this.snapshotView.setImageDrawable(this.srcView.getDrawable());
        }
    }

    public void doShowAnimation() {
        if (this.srcView == null) {
            this.photoViewContainer.setBackgroundColor(this.bgColor);
            this.pager.setVisibility(0);
            showPagerIndicator();
            this.photoViewContainer.isReleasing = false;
            super.doAfterShow();
            return;
        }
        this.photoViewContainer.isReleasing = true;
        View view = this.customView;
        if (view != null) {
            view.setVisibility(0);
        }
        this.snapshotView.setVisibility(0);
        this.snapshotView.post(new ImageViewerPopupView$2(this));
    }

    private void animateShadowBg(int i) {
        int color = ((ColorDrawable) this.photoViewContainer.getBackground()).getColor();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(new float[]{0.0f, 1.0f});
        ofFloat.addUpdateListener(new ImageViewerPopupView$3(this, color, i));
        ofFloat.setDuration((long) getDuration()).setInterpolator(new LinearInterpolator());
        ofFloat.start();
    }

    private int getDuration() {
        return XPopup.getAnimationDuration() + 60;
    }

    public void doDismissAnimation() {
        if (this.srcView == null) {
            this.photoViewContainer.setBackgroundColor(0);
            doAfterDismiss();
            this.pager.setVisibility(4);
            this.placeholderView.setVisibility(4);
            return;
        }
        this.tv_pager_indicator.setVisibility(4);
        this.tv_save.setVisibility(4);
        this.pager.setVisibility(4);
        this.photoViewContainer.isReleasing = true;
        this.snapshotView.setVisibility(0);
        this.snapshotView.post(new ImageViewerPopupView$4(this));
    }

    public void dismiss() {
        if (this.popupStatus == PopupStatus.Show) {
            this.popupStatus = PopupStatus.Dismissing;
            doDismissAnimation();
        }
    }

    public ImageViewerPopupView setImageUrls(List<Object> list) {
        this.urls = list;
        return this;
    }

    public ImageViewerPopupView setSrcViewUpdateListener(OnSrcViewUpdateListener onSrcViewUpdateListener) {
        this.srcViewUpdateListener = onSrcViewUpdateListener;
        return this;
    }

    public ImageViewerPopupView setXPopupImageLoader(XPopupImageLoader xPopupImageLoader) {
        this.imageLoader = xPopupImageLoader;
        return this;
    }

    public ImageViewerPopupView isShowPlaceholder(boolean z) {
        this.isShowPlaceholder = z;
        return this;
    }

    public ImageViewerPopupView isShowIndicator(boolean z) {
        this.isShowIndicator = z;
        return this;
    }

    public ImageViewerPopupView isShowCircleIndicator(boolean z) {
        this.isCircleIndicator = z;
        return this;
    }

    public ImageViewerPopupView isShowSaveButton(boolean z) {
        this.isShowSaveBtn = z;
        return this;
    }

    public ImageViewerPopupView isInfinite(boolean z) {
        this.isInfinite = z;
        return this;
    }

    public ImageViewerPopupView setPlaceholderColor(int i) {
        this.placeholderColor = i;
        return this;
    }

    public ImageViewerPopupView setPlaceholderRadius(int i) {
        this.placeholderRadius = i;
        return this;
    }

    public ImageViewerPopupView setPlaceholderStrokeColor(int i) {
        this.placeholderStrokeColor = i;
        return this;
    }

    public ImageViewerPopupView setSingleSrcView(ImageView imageView, Object obj) {
        if (this.urls == null) {
            this.urls = new ArrayList();
        }
        this.urls.clear();
        this.urls.add(obj);
        setSrcView(imageView, null);
        return this;
    }

    public ImageViewerPopupView setSrcView(ImageView imageView, int i) {
        this.srcView = imageView;
        this.position = i;
        if (imageView != null) {
            i = new int[2];
            this.srcView.getLocationInWindow(i);
            this.rect = new Rect(i[0], i[1], i[0] + imageView.getWidth(), i[1] + imageView.getHeight());
        }
        return this;
    }

    public void updateSrcView(ImageView imageView) {
        setSrcView(imageView, this.position);
        addOrUpdateSnapshot();
    }

    public void onRelease() {
        dismiss();
    }

    public void onDragChange(int i, float f, float f2) {
        f = 1.0f - f2;
        this.tv_pager_indicator.setAlpha(f);
        i = this.customView;
        if (i != 0) {
            i.setAlpha(f);
        }
        if (this.isShowSaveBtn != 0) {
            this.tv_save.setAlpha(f);
        }
        this.photoViewContainer.setBackgroundColor(((Integer) this.argbEvaluator.evaluate(f2 * 0.8f, Integer.valueOf(this.bgColor), Integer.valueOf(0))).intValue());
    }

    protected void onDismiss() {
        XPopupImageLoader xPopupImageLoader = this.imageLoader;
        if (xPopupImageLoader != null) {
            xPopupImageLoader.releaseMemory(getContext());
        }
        super.onDismiss();
        this.srcView = null;
        this.srcViewUpdateListener = null;
    }

    public void onClick(View view) {
        if (view == this.tv_save) {
            save();
        }
    }

    protected void save() {
        XPermission.create(getContext(), new String[]{"android.permission-group.STORAGE"}).callback(new SimpleCallback() {
            public void onGranted() {
                Context context = ImageViewerPopupView.this.getContext();
                ImageViewerPopupView imageViewerPopupView = ImageViewerPopupView.this;
                XPopupImageLoader xPopupImageLoader = imageViewerPopupView.imageLoader;
                List list = imageViewerPopupView.urls;
                boolean z = imageViewerPopupView.isInfinite;
                int i = imageViewerPopupView.position;
                if (z) {
                    i %= list.size();
                }
                XPopupUtils.saveBmpToAlbum(context, xPopupImageLoader, list.get(i));
            }

            public void onDenied() {
                Toast.makeText(ImageViewerPopupView.this.getContext(), "没有保存权限，保存功能无法使用！", 0).show();
            }
        }).request();
    }
}
