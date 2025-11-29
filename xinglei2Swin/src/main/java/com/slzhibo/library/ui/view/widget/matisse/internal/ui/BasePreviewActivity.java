package com.slzhibo.library.ui.view.widget.matisse.internal.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.interpolator.view.animation.FastOutSlowInInterpolator;
import androidx.viewpager.widget.ViewPager;
import androidx.viewpager.widget.ViewPager.OnPageChangeListener;
import com.slzhibo.library.R;
import com.slzhibo.library.ui.view.widget.matisse.internal.entity.IncapableCause;
import com.slzhibo.library.ui.view.widget.matisse.internal.entity.Item;
import com.slzhibo.library.ui.view.widget.matisse.internal.entity.SelectionSpec;
import com.slzhibo.library.ui.view.widget.matisse.internal.model.SelectedItemCollection;
import com.slzhibo.library.ui.view.widget.matisse.internal.ui.adapter.PreviewPagerAdapter;
import com.slzhibo.library.ui.view.widget.matisse.internal.ui.widget.CheckRadioView;
import com.slzhibo.library.ui.view.widget.matisse.internal.ui.widget.CheckView;
import com.slzhibo.library.ui.view.widget.matisse.internal.ui.widget.IncapableDialog;
import com.slzhibo.library.ui.view.widget.matisse.internal.utils.PhotoMetadataUtils;
import com.slzhibo.library.ui.view.widget.matisse.internal.utils.Platform;
import com.slzhibo.library.ui.view.widget.matisse.listener.OnCheckedListener;
import com.slzhibo.library.ui.view.widget.matisse.listener.OnFragmentInteractionListener;
import com.slzhibo.library.ui.view.widget.matisse.listener.OnSelectedListener;
import com.slzhibo.library.ui.view.widget.pop.basepopup.BasePopupFlag;

public abstract class BasePreviewActivity extends AppCompatActivity implements OnClickListener, OnPageChangeListener, OnFragmentInteractionListener {
    public static final String CHECK_STATE = "checkState";
    public static final String EXTRA_DEFAULT_BUNDLE = "extra_default_bundle";
    public static final String EXTRA_RESULT_APPLY = "extra_result_apply";
    public static final String EXTRA_RESULT_BUNDLE = "extra_result_bundle";
    public static final String EXTRA_RESULT_ORIGINAL_ENABLE = "extra_result_original_enable";
    protected PreviewPagerAdapter mAdapter;
    private FrameLayout mBottomToolbar;
    protected TextView mButtonApply;
    protected TextView mButtonBack;
    protected CheckView mCheckView;
    private boolean mIsToolbarHide = false;
    private CheckRadioView mOriginal;
    protected boolean mOriginalEnable;
    private LinearLayout mOriginalLayout;
    protected ViewPager mPager;
    protected int mPreviousPos = -1;
    protected final SelectedItemCollection mSelectedCollection = new SelectedItemCollection(this);
    protected TextView mSize;
    protected SelectionSpec mSpec;
    private FrameLayout mTopToolbar;

    public void onPageScrollStateChanged(int i) {
    }

    public void onPageScrolled(int i, float f, int i2) {
    }

    protected void onCreate(@Nullable Bundle bundle) {
        setTheme(SelectionSpec.getInstance().themeId);
        super.onCreate(bundle);
        if (SelectionSpec.getInstance().hasInited) {
            setContentView(R.layout.fq_matisse_activity_media_preview);
            if (Platform.hasKitKat()) {
                getWindow().addFlags(BasePopupFlag.AS_HEIGHT_AS_ANCHOR);
            }
            this.mSpec = SelectionSpec.getInstance();
            if (this.mSpec.needOrientationRestriction()) {
                setRequestedOrientation(this.mSpec.orientation);
            }
            if (bundle == null) {
                this.mSelectedCollection.onCreate(getIntent().getBundleExtra("extra_default_bundle"));
                this.mOriginalEnable = getIntent().getBooleanExtra("extra_result_original_enable", false);
            } else {
                this.mSelectedCollection.onCreate(bundle);
                this.mOriginalEnable = bundle.getBoolean("checkState");
            }
            this.mButtonBack = (TextView) findViewById(R.id.button_back);
            this.mButtonApply = (TextView) findViewById(R.id.button_apply);
            this.mSize = (TextView) findViewById(R.id.size);
            this.mButtonBack.setOnClickListener(this);
            this.mButtonApply.setOnClickListener(this);
            this.mPager = (ViewPager) findViewById(R.id.pager);
            this.mPager.addOnPageChangeListener(this);
            this.mAdapter = new PreviewPagerAdapter(getSupportFragmentManager(), null);
            this.mPager.setAdapter(this.mAdapter);
            this.mCheckView = (CheckView) findViewById(R.id.check_view);
            this.mCheckView.setCountable(this.mSpec.countable);
            this.mBottomToolbar = (FrameLayout) findViewById(R.id.bottom_toolbar);
            this.mTopToolbar = (FrameLayout) findViewById(R.id.top_toolbar);
            this.mCheckView.setOnClickListener(new OnClickListener() {
                public void onClick(View view) {
                    view = BasePreviewActivity.this;
                    view = view.mAdapter.getMediaItem(view.mPager.getCurrentItem());
                    if (BasePreviewActivity.this.mSelectedCollection.isSelected(view)) {
                        BasePreviewActivity.this.mSelectedCollection.remove(view);
                        view = BasePreviewActivity.this;
                        if (view.mSpec.countable) {
                            view.mCheckView.setCheckedNum(Integer.MIN_VALUE);
                        } else {
                            view.mCheckView.setChecked(false);
                        }
                    } else if (BasePreviewActivity.this.assertAddSelection(view)) {
                        BasePreviewActivity.this.mSelectedCollection.add(view);
                        BasePreviewActivity basePreviewActivity = BasePreviewActivity.this;
                        if (basePreviewActivity.mSpec.countable) {
                            basePreviewActivity.mCheckView.setCheckedNum(basePreviewActivity.mSelectedCollection.checkedNumOf(view));
                        } else {
                            basePreviewActivity.mCheckView.setChecked(true);
                        }
                    }
                    BasePreviewActivity.this.updateApplyButton();
                    view = BasePreviewActivity.this;
                    OnSelectedListener onSelectedListener = view.mSpec.onSelectedListener;
                    if (onSelectedListener != null) {
                        onSelectedListener.onSelected(view.mSelectedCollection.asListOfUri(), BasePreviewActivity.this.mSelectedCollection.asListOfString());
                    }
                }
            });
            this.mOriginalLayout = (LinearLayout) findViewById(R.id.originalLayout);
            this.mOriginal = (CheckRadioView) findViewById(R.id.original);
            this.mOriginalLayout.setOnClickListener(new OnClickListener() {
                public void onClick(View view) {
                    if (BasePreviewActivity.this.countOverMaxSize() > null) {
                        String str = "";
                        IncapableDialog.newInstance(str, BasePreviewActivity.this.getString(R.string.fq_matisse_error_over_original_count, new Object[]{Integer.valueOf(view), Integer.valueOf(BasePreviewActivity.this.mSpec.originalMaxSize)})).show(BasePreviewActivity.this.getSupportFragmentManager(), IncapableDialog.class.getName());
                        return;
                    }
                    view = BasePreviewActivity.this;
                    view.mOriginalEnable = true ^ view.mOriginalEnable;
                    view.mOriginal.setChecked(BasePreviewActivity.this.mOriginalEnable);
                    view = BasePreviewActivity.this;
                    if (!view.mOriginalEnable) {
                        view.mOriginal.setColor(-1);
                    }
                    view = BasePreviewActivity.this;
                    OnCheckedListener onCheckedListener = view.mSpec.onCheckedListener;
                    if (onCheckedListener != null) {
                        onCheckedListener.onCheck(view.mOriginalEnable);
                    }
                }
            });
            updateApplyButton();
            return;
        }
        setResult(0);
        finish();
    }

    protected void onSaveInstanceState(Bundle bundle) {
        this.mSelectedCollection.onSaveInstanceState(bundle);
        bundle.putBoolean("checkState", this.mOriginalEnable);
        super.onSaveInstanceState(bundle);
    }

    public void onBackPressed() {
        sendBackResult(false);
        super.onBackPressed();
    }

    public void onClick(View view) {
        if (view.getId() == R.id.button_back) {
            onBackPressed();
        } else if (view.getId() == R.id.button_apply) {
            sendBackResult(true);
            finish();
        }
    }

    public void onClick() {
        if (this.mSpec.autoHideToobar) {
            if (this.mIsToolbarHide) {
                this.mTopToolbar.animate().setInterpolator(new FastOutSlowInInterpolator()).translationYBy((float) this.mTopToolbar.getMeasuredHeight()).start();
                this.mBottomToolbar.animate().translationYBy((float) (-this.mBottomToolbar.getMeasuredHeight())).setInterpolator(new FastOutSlowInInterpolator()).start();
            } else {
                this.mTopToolbar.animate().setInterpolator(new FastOutSlowInInterpolator()).translationYBy((float) (-this.mTopToolbar.getMeasuredHeight())).start();
                this.mBottomToolbar.animate().setInterpolator(new FastOutSlowInInterpolator()).translationYBy((float) this.mBottomToolbar.getMeasuredHeight()).start();
            }
            this.mIsToolbarHide ^= 1;
        }
    }

    public void onPageSelected(int i) {
        PreviewPagerAdapter previewPagerAdapter = (PreviewPagerAdapter) this.mPager.getAdapter();
        int i2 = this.mPreviousPos;
        if (!(i2 == -1 || i2 == i)) {
            ((PreviewItemFragment) previewPagerAdapter.instantiateItem(this.mPager, i2)).resetView();
            Item mediaItem = previewPagerAdapter.getMediaItem(i);
            if (this.mSpec.countable) {
                i2 = this.mSelectedCollection.checkedNumOf(mediaItem);
                this.mCheckView.setCheckedNum(i2);
                if (i2 > 0) {
                    this.mCheckView.setEnabled(true);
                } else {
                    this.mCheckView.setEnabled(true ^ this.mSelectedCollection.maxSelectableReached());
                }
            } else {
                boolean isSelected = this.mSelectedCollection.isSelected(mediaItem);
                this.mCheckView.setChecked(isSelected);
                if (isSelected) {
                    this.mCheckView.setEnabled(true);
                } else {
                    this.mCheckView.setEnabled(true ^ this.mSelectedCollection.maxSelectableReached());
                }
            }
            updateSize(mediaItem);
        }
        this.mPreviousPos = i;
    }

    private void updateApplyButton() {
        int count = this.mSelectedCollection.count();
        if (count == 0) {
            this.mButtonApply.setText(R.string.fq_matisse_button_sure_default);
            this.mButtonApply.setEnabled(false);
        } else if (count == 1 && this.mSpec.singleSelectionModeEnabled()) {
            this.mButtonApply.setText(R.string.fq_matisse_button_sure_default);
            this.mButtonApply.setEnabled(true);
        } else {
            this.mButtonApply.setEnabled(true);
            this.mButtonApply.setText(getString(R.string.fq_matisse_button_sure, new Object[]{Integer.valueOf(count)}));
        }
        if (this.mSpec.originalable) {
            this.mOriginalLayout.setVisibility(0);
            updateOriginalState();
            return;
        }
        this.mOriginalLayout.setVisibility(8);
    }

    private void updateOriginalState() {
        this.mOriginal.setChecked(this.mOriginalEnable);
        if (!this.mOriginalEnable) {
            this.mOriginal.setColor(-1);
        }
        if (countOverMaxSize() > 0 && this.mOriginalEnable) {
            IncapableDialog.newInstance("", getString(R.string.fq_matisse_error_over_original_size, new Object[]{Integer.valueOf(this.mSpec.originalMaxSize)})).show(getSupportFragmentManager(), IncapableDialog.class.getName());
            this.mOriginal.setChecked(false);
            this.mOriginal.setColor(-1);
            this.mOriginalEnable = false;
        }
    }

    private int countOverMaxSize() {
        int count = this.mSelectedCollection.count();
        int i = 0;
        for (int i2 = 0; i2 < count; i2++) {
            Item item = (Item) this.mSelectedCollection.asList().get(i2);
            if (item.isImage() && PhotoMetadataUtils.getSizeInMB(item.size) > ((float) this.mSpec.originalMaxSize)) {
                i++;
            }
        }
        return i;
    }

    protected void updateSize(Item item) {
        if (item.isGif()) {
            this.mSize.setVisibility(0);
            TextView textView = this.mSize;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(PhotoMetadataUtils.getSizeInMB(item.size));
            stringBuilder.append("M");
            textView.setText(stringBuilder.toString());
        } else {
            this.mSize.setVisibility(8);
        }
        if (item.isVideo() != null) {
            this.mOriginalLayout.setVisibility(8);
        } else if (this.mSpec.originalable != null) {
            this.mOriginalLayout.setVisibility(0);
        }
    }

    protected void sendBackResult(boolean z) {
        Intent intent = new Intent();
        intent.putExtra("extra_result_bundle", this.mSelectedCollection.getDataWithBundle());
        intent.putExtra("extra_result_apply", z);
        intent.putExtra("extra_result_original_enable", this.mOriginalEnable);
        setResult(true, intent);
    }

    private boolean assertAddSelection(Item item) {
        item = this.mSelectedCollection.isAcceptable(item);
        IncapableCause.handleCause(this, item);
        return item == null ? true : null;
    }
}
