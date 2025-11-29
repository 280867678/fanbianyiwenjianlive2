package p477jc.photopicker.activity;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.support.annotation.AbstractC0209ag;
import android.support.p019v4.view.ViewCompat;
import android.support.p019v4.view.ViewPager;
import android.support.p019v4.view.ViewPropertyAnimatorListenerAdapter;
import android.view.Menu;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.ImageView;
import android.widget.TextView;
import co.tinode.tinodesdk.C1908R;
import co.tinode.tinodesdk.JCCoreHttpInterface;
import com.google.android.exoplayer2.trackselection.C6676a;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import p477jc.baseadapter.BGAOnNoDoubleClickListener;
import p477jc.photopicker.adapter.BGAPhotoPageAdapter;
import p477jc.photopicker.imageloader.BGAImage;
import p477jc.photopicker.imageloader.BGAImageLoader;
import p477jc.photopicker.util.BGAAsyncTask;
import p477jc.photopicker.util.BGAPhotoPickerUtil;
import p477jc.photopicker.util.BGASavePhotoTask;
import p477jc.photopicker.widget.BGAHackyViewPager;
import p477jc.photoview.PhotoViewAttacher;

/* renamed from: jc.photopicker.activity.BGAPhotoPreviewActivity */
/* loaded from: classes.dex */
public class BGAPhotoPreviewActivity extends BGAPPToolbarActivity implements BGAAsyncTask.Callback<Void>, PhotoViewAttacher.OnViewTapListener {
    private static final String EXTRA_CURRENT_POSITION = "EXTRA_CURRENT_POSITION";
    private static final String EXTRA_PREVIEW_PHOTOS = "EXTRA_PREVIEW_PHOTOS";
    private static final String EXTRA_PREVIEW_PHOTOSBYTE = "EXTRA_PREVIEW_PHOTOS_BYTE";
    private static final String EXTRA_PREVIEW_PHOTOSMULTI = "EXTRA_PREVIEW_PHOTOS_MULTI";
    private static final String EXTRA_SAVE_PHOTO_DIR = "EXTRA_SAVE_PHOTO_DIR";
    private BGAHackyViewPager mContentHvp;
    private ImageView mDownloadIv;
    private boolean mIsHidden = false;
    private boolean mIsSinglePreview;
    private long mLastShowHiddenTime;
    private BGAPhotoPageAdapter mPhotoPageAdapter;
    private File mSavePhotoDir;
    private BGASavePhotoTask mSavePhotoTask;
    private TextView mTitleTv;

    /* renamed from: jc.photopicker.activity.BGAPhotoPreviewActivity$IntentBuilder */
    /* loaded from: classes.dex */
    public static class IntentBuilder {
        private Intent mIntent;

        public IntentBuilder(Context context) {
            this.mIntent = new Intent(context, BGAPhotoPreviewActivity.class);
        }

        public IntentBuilder saveImgDir(@AbstractC0209ag File file) {
            this.mIntent.putExtra(BGAPhotoPreviewActivity.EXTRA_SAVE_PHOTO_DIR, file);
            return this;
        }

        public IntentBuilder previewPhoto(String str) {
            this.mIntent.putStringArrayListExtra(BGAPhotoPreviewActivity.EXTRA_PREVIEW_PHOTOS, new ArrayList<>(Arrays.asList(str)));
            return this;
        }

        public IntentBuilder previewPhotos(ArrayList<String> arrayList) {
            this.mIntent.putStringArrayListExtra(BGAPhotoPreviewActivity.EXTRA_PREVIEW_PHOTOS, arrayList);
            return this;
        }

        public IntentBuilder previewPhotosMulti(ArrayList<Object> arrayList) {
            this.mIntent.putExtra("actionType", "multi");
            this.mIntent.putExtra(BGAPhotoPreviewActivity.EXTRA_PREVIEW_PHOTOSMULTI, arrayList);
            return this;
        }

        public IntentBuilder previewPhotosByte(byte[] bArr) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(bArr);
            this.mIntent.putExtra("actionType", "multi");
            this.mIntent.putExtra(BGAPhotoPreviewActivity.EXTRA_PREVIEW_PHOTOSMULTI, arrayList);
            return this;
        }

        public IntentBuilder currentPosition(int i) {
            this.mIntent.putExtra(BGAPhotoPreviewActivity.EXTRA_CURRENT_POSITION, i);
            return this;
        }

        public Intent build() {
            return this.mIntent;
        }
    }

    @Override // p477jc.photopicker.activity.BGAPPToolbarActivity
    protected void initView(Bundle bundle) {
        setNoLinearContentView(C1908R.C1912layout.jccore_bga_pp_activity_photo_preview);
        this.mContentHvp = (BGAHackyViewPager) findViewById(C1908R.C1911id.hvp_photo_preview_content);
    }

    @Override // p477jc.photopicker.activity.BGAPPToolbarActivity
    protected void setListener() {
        this.mContentHvp.addOnPageChangeListener(new ViewPager.SimpleOnPageChangeListener() { // from class: jc.photopicker.activity.BGAPhotoPreviewActivity.1
            @Override // android.support.p019v4.view.ViewPager.SimpleOnPageChangeListener, android.support.p019v4.view.ViewPager.OnPageChangeListener
            public void onPageSelected(int i) {
                BGAPhotoPreviewActivity.this.renderTitleTv();
            }
        });
    }

    @Override // p477jc.photopicker.activity.BGAPPToolbarActivity
    protected void processLogic(Bundle bundle) {
        this.mSavePhotoDir = (File) getIntent().getSerializableExtra(EXTRA_SAVE_PHOTO_DIR);
        File file = this.mSavePhotoDir;
        if (file != null && !file.exists()) {
            this.mSavePhotoDir.mkdirs();
        }
        String stringExtra = getIntent().getStringExtra("actionType");
        if (!JCCoreHttpInterface.isNull(stringExtra) && stringExtra.equals("multi")) {
            ArrayList arrayList = (ArrayList) getIntent().getSerializableExtra(EXTRA_PREVIEW_PHOTOSMULTI);
            int intExtra = getIntent().getIntExtra(EXTRA_CURRENT_POSITION, 0);
            this.mPhotoPageAdapter = new BGAPhotoPageAdapter(this, arrayList, true);
            this.mContentHvp.setAdapter(this.mPhotoPageAdapter);
            this.mContentHvp.setCurrentItem((arrayList.size() * 10) + intExtra);
        }
        this.mToolbar.postDelayed(new Runnable() { // from class: jc.photopicker.activity.BGAPhotoPreviewActivity.2
            @Override // java.lang.Runnable
            public void run() {
                BGAPhotoPreviewActivity.this.hiddenTitleBar();
            }
        }, C6676a.f21793f);
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(C1908R.C1913menu.jccore_bga_pp_menu_photo_preview, menu);
        View actionView = menu.findItem(C1908R.C1911id.item_photo_preview_title).getActionView();
        this.mTitleTv = (TextView) actionView.findViewById(C1908R.C1911id.tv_photo_preview_title);
        this.mDownloadIv = (ImageView) actionView.findViewById(C1908R.C1911id.iv_photo_preview_download);
        this.mDownloadIv.setOnClickListener(new BGAOnNoDoubleClickListener() { // from class: jc.photopicker.activity.BGAPhotoPreviewActivity.3
            @Override // p477jc.baseadapter.BGAOnNoDoubleClickListener
            public void onNoDoubleClick(View view) {
                if (BGAPhotoPreviewActivity.this.mSavePhotoTask == null) {
                    BGAPhotoPreviewActivity.this.savePic();
                }
            }
        });
        if (this.mSavePhotoDir == null) {
            this.mDownloadIv.setVisibility(4);
        }
        renderTitleTv();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void renderTitleTv() {
        TextView textView = this.mTitleTv;
        if (textView != null && this.mPhotoPageAdapter != null) {
            if (this.mIsSinglePreview) {
                textView.setText(C1908R.string.jccore_bga_pp_view_photo);
                return;
            }
            textView.setText((this.mContentHvp.getCurrentItem() + 1) + "/" + this.mPhotoPageAdapter.getCount());
        }
    }

    @Override // p477jc.photoview.PhotoViewAttacher.OnViewTapListener
    public void onViewTap(View view, float f, float f2) {
        if (System.currentTimeMillis() - this.mLastShowHiddenTime > 500) {
            this.mLastShowHiddenTime = System.currentTimeMillis();
            if (this.mIsHidden) {
                showTitleBar();
            } else {
                hiddenTitleBar();
            }
        }
    }

    private void showTitleBar() {
        if (this.mToolbar != null) {
            ViewCompat.animate(this.mToolbar).translationY(0.0f).setInterpolator(new DecelerateInterpolator(2.0f)).setListener(new ViewPropertyAnimatorListenerAdapter() { // from class: jc.photopicker.activity.BGAPhotoPreviewActivity.4
                @Override // android.support.p019v4.view.ViewPropertyAnimatorListenerAdapter, android.support.p019v4.view.ViewPropertyAnimatorListener
                public void onAnimationEnd(View view) {
                    BGAPhotoPreviewActivity.this.mIsHidden = false;
                }
            }).start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void hiddenTitleBar() {
        if (this.mToolbar != null) {
            ViewCompat.animate(this.mToolbar).translationY(-this.mToolbar.getHeight()).setInterpolator(new DecelerateInterpolator(2.0f)).setListener(new ViewPropertyAnimatorListenerAdapter() { // from class: jc.photopicker.activity.BGAPhotoPreviewActivity.5
                @Override // android.support.p019v4.view.ViewPropertyAnimatorListenerAdapter, android.support.p019v4.view.ViewPropertyAnimatorListener
                public void onAnimationEnd(View view) {
                    BGAPhotoPreviewActivity.this.mIsHidden = true;
                }
            }).start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void savePic() {
        String item;
        if (this.mSavePhotoTask == null) {
            if (this.mPhotoPageAdapter.getItem(this.mContentHvp.getCurrentItem()) instanceof String) {
                String str = "" + ((Object) item);
                if (str.startsWith("file")) {
                    File file = new File(str.replace("file://", ""));
                    if (file.exists()) {
                        BGAPhotoPickerUtil.showSafe(getString(C1908R.string.jccore_bga_pp_save_img_success_folder, new Object[]{file.getParentFile().getAbsolutePath()}));
                        return;
                    }
                }
                File file2 = new File(this.mSavePhotoDir, BGAPhotoPickerUtil.md5(str) + ".png");
                if (file2.exists()) {
                    BGAPhotoPickerUtil.showSafe(getString(C1908R.string.jccore_bga_pp_save_img_success_folder, new Object[]{this.mSavePhotoDir.getAbsolutePath()}));
                } else {
                    this.mSavePhotoTask = new BGASavePhotoTask(this, this, file2);
                    BGAImage.download(str, new BGAImageLoader.DownloadDelegate() { // from class: jc.photopicker.activity.BGAPhotoPreviewActivity.6
                        @Override // p477jc.photopicker.imageloader.BGAImageLoader.DownloadDelegate
                        public void onSuccess(String str2, Bitmap bitmap) {
                            if (BGAPhotoPreviewActivity.this.mSavePhotoTask != null) {
                                BGAPhotoPreviewActivity.this.mSavePhotoTask.setBitmapAndPerform(bitmap);
                            }
                        }

                        @Override // p477jc.photopicker.imageloader.BGAImageLoader.DownloadDelegate
                        public void onFailed(String str2) {
                            BGAPhotoPreviewActivity.this.mSavePhotoTask = null;
                            BGAPhotoPickerUtil.show(C1908R.string.jccore_bga_pp_save_img_failure);
                        }
                    });
                }
            }
        }
    }

    public void onPostExecute(Void r1) {
        this.mSavePhotoTask = null;
    }

    @Override // p477jc.photopicker.util.BGAAsyncTask.Callback
    public void onTaskCancelled() {
        this.mSavePhotoTask = null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        BGASavePhotoTask bGASavePhotoTask = this.mSavePhotoTask;
        if (bGASavePhotoTask != null) {
            bGASavePhotoTask.cancelTask();
            this.mSavePhotoTask = null;
        }
        super.onDestroy();
    }
}
