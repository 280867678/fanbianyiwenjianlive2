package p477jc.photopicker.activity;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.support.p019v4.view.ViewCompat;
import android.support.p019v4.view.ViewPager;
import android.support.p019v4.view.ViewPropertyAnimatorListenerAdapter;
import android.text.TextUtils;
import android.view.Menu;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.CheckBox;
import android.widget.RelativeLayout;
import android.widget.TextView;
import co.tinode.tinodesdk.C1908R;
import java.util.ArrayList;
import p477jc.baseadapter.BGAOnNoDoubleClickListener;
import p477jc.photopicker.adapter.BGAPhotoPageAdapter;
import p477jc.photopicker.util.BGAPhotoPickerUtil;
import p477jc.photopicker.widget.BGAHackyViewPager;
import p477jc.photoview.PhotoViewAttacher;

/* renamed from: jc.photopicker.activity.BGAPhotoPickerPreviewActivity */
/* loaded from: classes.dex */
public class BGAPhotoPickerPreviewActivity extends BGAPPToolbarActivity implements PhotoViewAttacher.OnViewTapListener {
    private static final String EXTRA_CURRENT_POSITION = "EXTRA_CURRENT_POSITION";
    private static final String EXTRA_IS_FROM_TAKE_PHOTO = "EXTRA_IS_FROM_TAKE_PHOTO";
    private static final String EXTRA_MAX_CHOOSE_COUNT = "EXTRA_MAX_CHOOSE_COUNT";
    private static final String EXTRA_PREVIEW_PHOTOS = "EXTRA_PREVIEW_PHOTOS";
    private static final String EXTRA_SELECTED_PHOTOS = "EXTRA_SELECTED_PHOTOS";
    private static final String IS_SOURCE = "IS_SOURCE";
    private CheckBox cb_issource;
    private RelativeLayout mChooseRl;
    private TextView mChooseTv;
    private BGAHackyViewPager mContentHvp;
    private boolean mIsFromTakePhoto;
    private long mLastShowHiddenTime;
    private BGAPhotoPageAdapter mPhotoPageAdapter;
    private ArrayList<String> mSelectedPhotos;
    private TextView mSubmitTv;
    private String mTopRightBtnText;
    private int mMaxChooseCount = 1;
    private boolean mIsHidden = false;
    private boolean issource = false;

    /* renamed from: jc.photopicker.activity.BGAPhotoPickerPreviewActivity$IntentBuilder */
    /* loaded from: classes.dex */
    public static class IntentBuilder {
        private Intent mIntent;

        public IntentBuilder(Context context) {
            this.mIntent = new Intent(context, BGAPhotoPickerPreviewActivity.class);
        }

        public IntentBuilder maxChooseCount(int i) {
            this.mIntent.putExtra(BGAPhotoPickerPreviewActivity.EXTRA_MAX_CHOOSE_COUNT, i);
            return this;
        }

        public IntentBuilder selectedPhotos(ArrayList<String> arrayList) {
            this.mIntent.putStringArrayListExtra(BGAPhotoPickerPreviewActivity.EXTRA_SELECTED_PHOTOS, arrayList);
            return this;
        }

        public IntentBuilder previewPhotos(ArrayList<String> arrayList) {
            this.mIntent.putStringArrayListExtra(BGAPhotoPickerPreviewActivity.EXTRA_PREVIEW_PHOTOS, arrayList);
            return this;
        }

        public IntentBuilder currentPosition(int i) {
            this.mIntent.putExtra(BGAPhotoPickerPreviewActivity.EXTRA_CURRENT_POSITION, i);
            return this;
        }

        public IntentBuilder isFromTakePhoto(boolean z) {
            this.mIntent.putExtra(BGAPhotoPickerPreviewActivity.EXTRA_IS_FROM_TAKE_PHOTO, z);
            return this;
        }

        public IntentBuilder isSource(boolean z) {
            this.mIntent.putExtra(BGAPhotoPickerPreviewActivity.IS_SOURCE, z);
            return this;
        }

        public Intent build() {
            return this.mIntent;
        }
    }

    public static ArrayList<String> getSelectedPhotos(Intent intent) {
        return intent.getStringArrayListExtra(EXTRA_SELECTED_PHOTOS);
    }

    public static boolean getIsFromTakePhoto(Intent intent) {
        return intent.getBooleanExtra(EXTRA_IS_FROM_TAKE_PHOTO, false);
    }

    @Override // p477jc.photopicker.activity.BGAPPToolbarActivity
    protected void initView(Bundle bundle) {
        setNoLinearContentView(C1908R.C1912layout.jccore_bga_pp_activity_photo_picker_preview);
        this.mContentHvp = (BGAHackyViewPager) findViewById(C1908R.C1911id.hvp_photo_picker_preview_content);
        this.mChooseRl = (RelativeLayout) findViewById(C1908R.C1911id.rl_photo_picker_preview_choose);
        this.cb_issource = (CheckBox) findViewById(C1908R.C1911id.cb_issource);
        this.mSubmitTv = (TextView) findViewById(C1908R.C1911id.tv_photo_picker_preview_submit);
        this.mSubmitTv.setOnClickListener(new BGAOnNoDoubleClickListener() { // from class: jc.photopicker.activity.BGAPhotoPickerPreviewActivity.1
            @Override // p477jc.baseadapter.BGAOnNoDoubleClickListener
            public void onNoDoubleClick(View view) {
                Intent intent = new Intent();
                intent.putStringArrayListExtra(BGAPhotoPickerPreviewActivity.EXTRA_SELECTED_PHOTOS, BGAPhotoPickerPreviewActivity.this.mSelectedPhotos);
                intent.putExtra(BGAPhotoPickerPreviewActivity.EXTRA_IS_FROM_TAKE_PHOTO, BGAPhotoPickerPreviewActivity.this.mIsFromTakePhoto);
                intent.putExtra("issource", BGAPhotoPickerPreviewActivity.this.cb_issource.isChecked());
                BGAPhotoPickerPreviewActivity.this.setResult(-1, intent);
                BGAPhotoPickerPreviewActivity.this.finish();
            }
        });
    }

    @Override // p477jc.photopicker.activity.BGAPPToolbarActivity
    protected void setListener() {
        this.mContentHvp.addOnPageChangeListener(new ViewPager.SimpleOnPageChangeListener() { // from class: jc.photopicker.activity.BGAPhotoPickerPreviewActivity.2
            @Override // android.support.p019v4.view.ViewPager.SimpleOnPageChangeListener, android.support.p019v4.view.ViewPager.OnPageChangeListener
            public void onPageSelected(int i) {
                BGAPhotoPickerPreviewActivity.this.handlePageSelectedStatus();
            }
        });
    }

    @Override // p477jc.photopicker.activity.BGAPPToolbarActivity
    protected void processLogic(Bundle bundle) {
        this.issource = getIntent().getBooleanExtra(IS_SOURCE, false);
        this.mMaxChooseCount = getIntent().getIntExtra(EXTRA_MAX_CHOOSE_COUNT, 1);
        if (this.mMaxChooseCount < 1) {
            this.mMaxChooseCount = 1;
        }
        this.mSelectedPhotos = getIntent().getStringArrayListExtra(EXTRA_SELECTED_PHOTOS);
        if (this.mSelectedPhotos == null) {
            this.mSelectedPhotos = new ArrayList<>();
        }
        ArrayList<String> stringArrayListExtra = getIntent().getStringArrayListExtra(EXTRA_PREVIEW_PHOTOS);
        if (TextUtils.isEmpty(stringArrayListExtra.get(0))) {
            stringArrayListExtra.remove(0);
        }
        this.mIsFromTakePhoto = getIntent().getBooleanExtra(EXTRA_IS_FROM_TAKE_PHOTO, false);
        if (this.mIsFromTakePhoto) {
            this.mChooseRl.setVisibility(4);
        }
        int intExtra = getIntent().getIntExtra(EXTRA_CURRENT_POSITION, 0);
        this.mTopRightBtnText = getString(C1908R.string.jccore_send);
        this.cb_issource.setVisibility(0);
        this.cb_issource.setChecked(this.issource);
        this.mPhotoPageAdapter = new BGAPhotoPageAdapter(this, stringArrayListExtra);
        this.mContentHvp.setAdapter(this.mPhotoPageAdapter);
        this.mContentHvp.setCurrentItem(intExtra);
        renderTopRightBtn();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(C1908R.C1913menu.jccore_bga_pp_menu_photo_picker_preview, menu);
        this.mChooseTv = (TextView) menu.findItem(C1908R.C1911id.item_photo_picker_preview_title).getActionView().findViewById(C1908R.C1911id.tv_photo_picker_preview_choose);
        this.mChooseTv.setOnClickListener(new BGAOnNoDoubleClickListener() { // from class: jc.photopicker.activity.BGAPhotoPickerPreviewActivity.3
            @Override // p477jc.baseadapter.BGAOnNoDoubleClickListener
            public void onNoDoubleClick(View view) {
                String item = BGAPhotoPickerPreviewActivity.this.mPhotoPageAdapter.getItem(BGAPhotoPickerPreviewActivity.this.mContentHvp.getCurrentItem());
                if (BGAPhotoPickerPreviewActivity.this.mSelectedPhotos.contains(item)) {
                    BGAPhotoPickerPreviewActivity.this.mSelectedPhotos.remove(item);
                    BGAPhotoPickerPreviewActivity.this.mChooseTv.setCompoundDrawablesWithIntrinsicBounds(0, 0, C1908R.C1910drawable.jccore_chat_icon_yuantu_unselect_gray1, 0);
                    BGAPhotoPickerPreviewActivity.this.renderTopRightBtn();
                } else if (BGAPhotoPickerPreviewActivity.this.mMaxChooseCount == 1) {
                    BGAPhotoPickerPreviewActivity.this.mSelectedPhotos.clear();
                    BGAPhotoPickerPreviewActivity.this.mSelectedPhotos.add(item);
                    BGAPhotoPickerPreviewActivity.this.mChooseTv.setCompoundDrawablesWithIntrinsicBounds(0, 0, C1908R.C1910drawable.jccore_checkbox_selected, 0);
                    BGAPhotoPickerPreviewActivity.this.renderTopRightBtn();
                } else if (BGAPhotoPickerPreviewActivity.this.mMaxChooseCount == BGAPhotoPickerPreviewActivity.this.mSelectedPhotos.size()) {
                    BGAPhotoPickerUtil.show(BGAPhotoPickerPreviewActivity.this.getString(C1908R.string.jccore_bga_pp_toast_photo_picker_max, new Object[]{Integer.valueOf(BGAPhotoPickerPreviewActivity.this.mMaxChooseCount)}));
                } else {
                    BGAPhotoPickerPreviewActivity.this.mSelectedPhotos.add(item);
                    BGAPhotoPickerPreviewActivity.this.mChooseTv.setCompoundDrawablesWithIntrinsicBounds(0, 0, C1908R.C1910drawable.jccore_checkbox_selected, 0);
                    BGAPhotoPickerPreviewActivity.this.renderTopRightBtn();
                }
            }
        });
        handlePageSelectedStatus();
        return true;
    }

    @Override // android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onBackPressed() {
        Intent intent = new Intent();
        intent.putStringArrayListExtra(EXTRA_SELECTED_PHOTOS, this.mSelectedPhotos);
        intent.putExtra(EXTRA_IS_FROM_TAKE_PHOTO, this.mIsFromTakePhoto);
        intent.putExtra("issource", this.cb_issource.isChecked());
        setResult(0, intent);
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handlePageSelectedStatus() {
        BGAPhotoPageAdapter bGAPhotoPageAdapter;
        if (this.mChooseTv != null && (bGAPhotoPageAdapter = this.mPhotoPageAdapter) != null) {
            if (this.mSelectedPhotos.contains(bGAPhotoPageAdapter.getItem(this.mContentHvp.getCurrentItem()))) {
                this.mChooseTv.setCompoundDrawablesWithIntrinsicBounds(0, 0, C1908R.C1910drawable.jccore_checkbox_selected, 0);
            } else {
                this.mChooseTv.setCompoundDrawablesWithIntrinsicBounds(0, 0, C1908R.C1910drawable.jccore_chat_icon_yuantu_unselect_gray1, 0);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void renderTopRightBtn() {
        if (this.mIsFromTakePhoto) {
            this.mSubmitTv.setEnabled(true);
            this.mSubmitTv.setText(this.mTopRightBtnText);
        } else if (this.mSelectedPhotos.size() == 0) {
            this.mSubmitTv.setEnabled(false);
            this.mSubmitTv.setText(this.mTopRightBtnText);
        } else {
            this.mSubmitTv.setEnabled(true);
            TextView textView = this.mSubmitTv;
            textView.setText(this.mTopRightBtnText + "(" + this.mSelectedPhotos.size() + "/" + this.mMaxChooseCount + ")");
        }
    }

    @Override // p477jc.photoview.PhotoViewAttacher.OnViewTapListener
    public void onViewTap(View view, float f, float f2) {
        if (System.currentTimeMillis() - this.mLastShowHiddenTime > 500) {
            this.mLastShowHiddenTime = System.currentTimeMillis();
            if (this.mIsHidden) {
                showTitleBarAndChooseBar();
            } else {
                hiddenToolBarAndChooseBar();
            }
        }
    }

    private void showTitleBarAndChooseBar() {
        RelativeLayout relativeLayout;
        if (this.mToolbar != null) {
            ViewCompat.animate(this.mToolbar).translationY(0.0f).setInterpolator(new DecelerateInterpolator(2.0f)).setListener(new ViewPropertyAnimatorListenerAdapter() { // from class: jc.photopicker.activity.BGAPhotoPickerPreviewActivity.4
                @Override // android.support.p019v4.view.ViewPropertyAnimatorListenerAdapter, android.support.p019v4.view.ViewPropertyAnimatorListener
                public void onAnimationEnd(View view) {
                    BGAPhotoPickerPreviewActivity.this.mIsHidden = false;
                }
            }).start();
        }
        if (!this.mIsFromTakePhoto && (relativeLayout = this.mChooseRl) != null) {
            relativeLayout.setVisibility(0);
            ViewCompat.setAlpha(this.mChooseRl, 0.0f);
            ViewCompat.animate(this.mChooseRl).alpha(1.0f).setInterpolator(new DecelerateInterpolator(2.0f)).start();
        }
    }

    private void hiddenToolBarAndChooseBar() {
        RelativeLayout relativeLayout;
        if (this.mToolbar != null) {
            ViewCompat.animate(this.mToolbar).translationY(-this.mToolbar.getHeight()).setInterpolator(new DecelerateInterpolator(2.0f)).setListener(new ViewPropertyAnimatorListenerAdapter() { // from class: jc.photopicker.activity.BGAPhotoPickerPreviewActivity.5
                @Override // android.support.p019v4.view.ViewPropertyAnimatorListenerAdapter, android.support.p019v4.view.ViewPropertyAnimatorListener
                public void onAnimationEnd(View view) {
                    BGAPhotoPickerPreviewActivity.this.mIsHidden = true;
                    if (BGAPhotoPickerPreviewActivity.this.mChooseRl != null) {
                        BGAPhotoPickerPreviewActivity.this.mChooseRl.setVisibility(4);
                    }
                }
            }).start();
        }
        if (!this.mIsFromTakePhoto && (relativeLayout = this.mChooseRl) != null) {
            ViewCompat.animate(relativeLayout).alpha(0.0f).setInterpolator(new DecelerateInterpolator(2.0f)).start();
        }
    }
}
