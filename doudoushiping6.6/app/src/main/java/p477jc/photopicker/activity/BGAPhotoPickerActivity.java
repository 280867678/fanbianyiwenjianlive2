package p477jc.photopicker.activity;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.support.annotation.AbstractC0209ag;
import android.support.p019v4.view.ViewCompat;
import android.support.p022v7.app.AppCompatDialog;
import android.support.p022v7.widget.GridLayoutManager;
import android.support.p022v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import co.tinode.tinodesdk.C1908R;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import p477jc.baseadapter.BGAGridDivider;
import p477jc.baseadapter.BGAOnItemChildClickListener;
import p477jc.baseadapter.BGAOnNoDoubleClickListener;
import p477jc.photopicker.activity.BGAPhotoPickerPreviewActivity;
import p477jc.photopicker.adapter.BGAPhotoPickerAdapter;
import p477jc.photopicker.imageloader.BGARVOnScrollListener;
import p477jc.photopicker.model.BGAPhotoFolderModel;
import p477jc.photopicker.p489pw.BGAPhotoFolderPw;
import p477jc.photopicker.util.BGAAsyncTask;
import p477jc.photopicker.util.BGALoadPhotoTask;
import p477jc.photopicker.util.BGAPhotoHelper;
import p477jc.photopicker.util.BGAPhotoPickerUtil;

/* renamed from: jc.photopicker.activity.BGAPhotoPickerActivity */
/* loaded from: classes.dex */
public class BGAPhotoPickerActivity extends BGAPPToolbarActivity implements BGAOnItemChildClickListener, BGAAsyncTask.Callback<ArrayList<BGAPhotoFolderModel>> {
    private static final String EXTRA_CAMERA_FILE_DIR = "EXTRA_CAMERA_FILE_DIR";
    private static final String EXTRA_MAX_CHOOSE_COUNT = "EXTRA_MAX_CHOOSE_COUNT";
    private static final String EXTRA_PAUSE_ON_SCROLL = "EXTRA_PAUSE_ON_SCROLL";
    private static final String EXTRA_SELECTED_PHOTOS = "EXTRA_SELECTED_PHOTOS";
    private static final int RC_PREVIEW = 2;
    private static final int REQUEST_CODE_TAKE_PHOTO = 1;
    private static final int SPAN_COUNT = 3;
    private static final String STATE_SELECTED_PHOTOS = "STATE_SELECTED_PHOTOS";
    private CheckBox cb_issource;
    private RelativeLayout ll_bottom;
    private ImageView mArrowIv;
    private RecyclerView mContentRv;
    private BGAPhotoFolderModel mCurrentPhotoFolderModel;
    private BGALoadPhotoTask mLoadPhotoTask;
    private AppCompatDialog mLoadingDialog;
    private int mMaxChooseCount = 1;
    private BGAOnNoDoubleClickListener mOnClickShowPhotoFolderListener = new BGAOnNoDoubleClickListener() { // from class: jc.photopicker.activity.BGAPhotoPickerActivity.1
        @Override // p477jc.baseadapter.BGAOnNoDoubleClickListener
        public void onNoDoubleClick(View view) {
            if (BGAPhotoPickerActivity.this.mPhotoFolderModels != null && BGAPhotoPickerActivity.this.mPhotoFolderModels.size() > 0) {
                BGAPhotoPickerActivity.this.showPhotoFolderPw();
            }
        }
    };
    private ArrayList<BGAPhotoFolderModel> mPhotoFolderModels;
    private BGAPhotoFolderPw mPhotoFolderPw;
    private BGAPhotoHelper mPhotoHelper;
    private BGAPhotoPickerAdapter mPicAdapter;
    private TextView mSubmitTv;
    private boolean mTakePhotoEnabled;
    private TextView mTitleTv;
    private String mTopRightBtnText;

    /* renamed from: jc.photopicker.activity.BGAPhotoPickerActivity$IntentBuilder */
    /* loaded from: classes.dex */
    public static class IntentBuilder {
        private Intent mIntent;

        public IntentBuilder(Context context) {
            this.mIntent = new Intent(context, BGAPhotoPickerActivity.class);
        }

        public IntentBuilder cameraFileDir(@AbstractC0209ag File file) {
            this.mIntent.putExtra(BGAPhotoPickerActivity.EXTRA_CAMERA_FILE_DIR, file);
            return this;
        }

        public IntentBuilder maxChooseCount(int i) {
            this.mIntent.putExtra(BGAPhotoPickerActivity.EXTRA_MAX_CHOOSE_COUNT, i);
            return this;
        }

        public IntentBuilder selectedPhotos(@AbstractC0209ag ArrayList<String> arrayList) {
            this.mIntent.putStringArrayListExtra(BGAPhotoPickerActivity.EXTRA_SELECTED_PHOTOS, arrayList);
            return this;
        }

        public IntentBuilder pauseOnScroll(boolean z) {
            this.mIntent.putExtra(BGAPhotoPickerActivity.EXTRA_PAUSE_ON_SCROLL, z);
            return this;
        }

        public Intent build() {
            return this.mIntent;
        }
    }

    public static ArrayList<String> getSelectedPhotos(Intent intent) {
        return intent.getStringArrayListExtra(EXTRA_SELECTED_PHOTOS);
    }

    @Override // p477jc.photopicker.activity.BGAPPToolbarActivity
    protected void initView(Bundle bundle) {
        setContentView(C1908R.C1912layout.jccore_bga_pp_activity_photo_picker);
        this.mContentRv = (RecyclerView) findViewById(C1908R.C1911id.rv_photo_picker_content);
        this.ll_bottom = (RelativeLayout) findViewById(C1908R.C1911id.ll_bottom);
        this.cb_issource = (CheckBox) findViewById(C1908R.C1911id.cb_issource);
        this.mSubmitTv = (TextView) findViewById(C1908R.C1911id.tv_photo_picker_submit);
    }

    @Override // p477jc.photopicker.activity.BGAPPToolbarActivity
    protected void setListener() {
        this.mPicAdapter = new BGAPhotoPickerAdapter(this.mContentRv);
        this.mPicAdapter.setOnItemChildClickListener(this);
        if (getIntent().getBooleanExtra(EXTRA_PAUSE_ON_SCROLL, false)) {
            this.mContentRv.addOnScrollListener(new BGARVOnScrollListener(this));
        }
    }

    @Override // p477jc.photopicker.activity.BGAPPToolbarActivity
    protected void processLogic(Bundle bundle) {
        this.ll_bottom.setVisibility(0);
        this.mTopRightBtnText = getString(C1908R.string.jccore_send);
        this.mSubmitTv.setOnClickListener(new BGAOnNoDoubleClickListener() { // from class: jc.photopicker.activity.BGAPhotoPickerActivity.2
            @Override // p477jc.baseadapter.BGAOnNoDoubleClickListener
            public void onNoDoubleClick(View view) {
                BGAPhotoPickerActivity bGAPhotoPickerActivity = BGAPhotoPickerActivity.this;
                bGAPhotoPickerActivity.returnSelectedPhotos(bGAPhotoPickerActivity.mPicAdapter.getSelectedPhotos());
            }
        });
        File file = (File) getIntent().getSerializableExtra(EXTRA_CAMERA_FILE_DIR);
        if (file != null) {
            this.mTakePhotoEnabled = false;
            this.mPhotoHelper = new BGAPhotoHelper(file);
        }
        this.mMaxChooseCount = getIntent().getIntExtra(EXTRA_MAX_CHOOSE_COUNT, 1);
        if (this.mMaxChooseCount < 1) {
            this.mMaxChooseCount = 1;
        }
        this.mContentRv.setLayoutManager(new GridLayoutManager((Context) this, 3, 1, false));
        this.mContentRv.addItemDecoration(BGAGridDivider.newInstanceWithSpaceRes(C1908R.dimen.jccore_bga_pp_size_photo_divider));
        ArrayList<String> stringArrayListExtra = getIntent().getStringArrayListExtra(EXTRA_SELECTED_PHOTOS);
        if (stringArrayListExtra != null && stringArrayListExtra.size() > this.mMaxChooseCount) {
            stringArrayListExtra.clear();
            stringArrayListExtra.add(stringArrayListExtra.get(0));
        }
        this.mContentRv.setAdapter(this.mPicAdapter);
        this.mPicAdapter.setSelectedPhotos(stringArrayListExtra);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        showLoadingDialog();
        this.mLoadPhotoTask = new BGALoadPhotoTask(this, this, this.mTakePhotoEnabled).perform();
    }

    private void showLoadingDialog() {
        if (this.mLoadingDialog == null) {
            this.mLoadingDialog = new AppCompatDialog(this);
            this.mLoadingDialog.setContentView(C1908R.C1912layout.jccore_bga_pp_dialog_loading);
            this.mLoadingDialog.setCancelable(false);
        }
        this.mLoadingDialog.show();
    }

    private void dismissLoadingDialog() {
        AppCompatDialog appCompatDialog = this.mLoadingDialog;
        if (appCompatDialog != null && appCompatDialog.isShowing()) {
            this.mLoadingDialog.dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void returnSelectedPhotos(ArrayList<String> arrayList) {
        Intent intent = new Intent();
        intent.putStringArrayListExtra(EXTRA_SELECTED_PHOTOS, arrayList);
        intent.putExtra("issource", this.cb_issource.isChecked());
        setResult(-1, intent);
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showPhotoFolderPw() {
        if (this.mArrowIv != null) {
            if (this.mPhotoFolderPw == null) {
                this.mPhotoFolderPw = new BGAPhotoFolderPw(this, this.mToolbar, new BGAPhotoFolderPw.Delegate() { // from class: jc.photopicker.activity.BGAPhotoPickerActivity.3
                    @Override // p477jc.photopicker.p489pw.BGAPhotoFolderPw.Delegate
                    public void onSelectedFolder(int i) {
                        BGAPhotoPickerActivity.this.reloadPhotos(i);
                    }

                    @Override // p477jc.photopicker.p489pw.BGAPhotoFolderPw.Delegate
                    public void executeDismissAnim() {
                        ViewCompat.animate(BGAPhotoPickerActivity.this.mArrowIv).setDuration(300L).rotation(0.0f).start();
                    }
                });
            }
            this.mPhotoFolderPw.setData(this.mPhotoFolderModels);
            this.mPhotoFolderPw.show();
            ViewCompat.animate(this.mArrowIv).setDuration(300L).rotation(-180.0f).start();
        }
    }

    private void toastMaxCountTip() {
        BGAPhotoPickerUtil.show(getString(C1908R.string.jccore_bga_pp_toast_photo_picker_max, new Object[]{Integer.valueOf(this.mMaxChooseCount)}));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        boolean z = false;
        if (i2 == -1) {
            if (i == 1) {
                ArrayList<String> arrayList = new ArrayList<>(Arrays.asList(this.mPhotoHelper.getCameraFilePath()));
                startActivityForResult(new BGAPhotoPickerPreviewActivity.IntentBuilder(this).isSource(this.cb_issource.isChecked()).isFromTakePhoto(true).maxChooseCount(1).previewPhotos(arrayList).selectedPhotos(arrayList).currentPosition(0).build(), 2);
            } else if (i == 2) {
                if (BGAPhotoPickerPreviewActivity.getIsFromTakePhoto(intent)) {
                    this.mPhotoHelper.refreshGallery();
                }
                if (intent != null) {
                    z = intent.getBooleanExtra("issource", false);
                }
                this.cb_issource.setChecked(z);
                returnSelectedPhotos(BGAPhotoPickerPreviewActivity.getSelectedPhotos(intent));
            }
        } else if (i2 != 0 || i != 2) {
        } else {
            if (BGAPhotoPickerPreviewActivity.getIsFromTakePhoto(intent)) {
                this.mPhotoHelper.deleteCameraFile();
                return;
            }
            if (intent != null) {
                z = intent.getBooleanExtra("issource", false);
            }
            this.cb_issource.setChecked(z);
            this.mPicAdapter.setSelectedPhotos(BGAPhotoPickerPreviewActivity.getSelectedPhotos(intent));
            renderTopRightBtn();
        }
    }

    private void renderTopRightBtn() {
        if (this.mSubmitTv != null) {
            if (this.mPicAdapter.getSelectedCount() == 0) {
                this.mSubmitTv.setEnabled(false);
                this.mSubmitTv.setText(this.mTopRightBtnText);
                return;
            }
            this.mSubmitTv.setEnabled(true);
            TextView textView = this.mSubmitTv;
            textView.setText(this.mTopRightBtnText + "(" + this.mPicAdapter.getSelectedCount() + "/" + this.mMaxChooseCount + ")");
        }
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(C1908R.C1913menu.jccore_bga_pp_menu_photo_picker, menu);
        View actionView = menu.findItem(C1908R.C1911id.item_photo_picker_title).getActionView();
        this.mTitleTv = (TextView) actionView.findViewById(C1908R.C1911id.tv_photo_picker_title);
        this.mArrowIv = (ImageView) actionView.findViewById(C1908R.C1911id.iv_photo_picker_arrow);
        this.mArrowIv.setColorFilter(Color.parseColor("#333333"));
        this.mTitleTv.setOnClickListener(this.mOnClickShowPhotoFolderListener);
        this.mArrowIv.setOnClickListener(this.mOnClickShowPhotoFolderListener);
        this.mTitleTv.setText(C1908R.string.jccore_bga_pp_all_image);
        BGAPhotoFolderModel bGAPhotoFolderModel = this.mCurrentPhotoFolderModel;
        if (bGAPhotoFolderModel != null) {
            this.mTitleTv.setText(bGAPhotoFolderModel.name);
        }
        renderTopRightBtn();
        return true;
    }

    @Override // android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        BGAPhotoHelper.onSaveInstanceState(this.mPhotoHelper, bundle);
        bundle.putStringArrayList(STATE_SELECTED_PHOTOS, this.mPicAdapter.getSelectedPhotos());
    }

    @Override // android.app.Activity
    protected void onRestoreInstanceState(Bundle bundle) {
        super.onRestoreInstanceState(bundle);
        BGAPhotoHelper.onRestoreInstanceState(this.mPhotoHelper, bundle);
        this.mPicAdapter.setSelectedPhotos(bundle.getStringArrayList(STATE_SELECTED_PHOTOS));
    }

    @Override // p477jc.baseadapter.BGAOnItemChildClickListener
    public void onItemChildClick(ViewGroup viewGroup, View view, int i) {
        if (view.getId() == C1908R.C1911id.iv_item_photo_camera_camera) {
            handleTakePhoto();
        } else if (view.getId() == C1908R.C1911id.iv_item_photo_picker_photo) {
            changeToPreview(i);
        } else if (view.getId() == C1908R.C1911id.iv_item_photo_picker_flag) {
            handleClickSelectFlagIv(i);
        }
    }

    private void handleTakePhoto() {
        if (this.mMaxChooseCount == 1) {
            takePhoto();
        } else if (this.mPicAdapter.getSelectedCount() == this.mMaxChooseCount) {
            toastMaxCountTip();
        } else {
            takePhoto();
        }
    }

    private void takePhoto() {
        try {
            startActivityForResult(this.mPhotoHelper.getTakePhotoIntent(), 1);
        } catch (Exception e) {
            e.printStackTrace();
            BGAPhotoPickerUtil.show(C1908R.string.jccore_bga_pp_not_support_take_photo);
        }
    }

    private void changeToPreview(int i) {
        if (this.mCurrentPhotoFolderModel.isTakePhotoEnabled()) {
            i--;
        }
        startActivityForResult(new BGAPhotoPickerPreviewActivity.IntentBuilder(this).isSource(this.cb_issource.isChecked()).previewPhotos((ArrayList) this.mPicAdapter.getData()).selectedPhotos(this.mPicAdapter.getSelectedPhotos()).maxChooseCount(this.mMaxChooseCount).currentPosition(i).isFromTakePhoto(false).build(), 2);
    }

    private void handleClickSelectFlagIv(int i) {
        String item = this.mPicAdapter.getItem(i);
        if (this.mMaxChooseCount == 1) {
            if (this.mPicAdapter.getSelectedCount() > 0) {
                String remove = this.mPicAdapter.getSelectedPhotos().remove(0);
                if (TextUtils.equals(remove, item)) {
                    this.mPicAdapter.notifyItemChanged(i);
                } else {
                    this.mPicAdapter.notifyItemChanged(this.mPicAdapter.getData().indexOf(remove));
                    this.mPicAdapter.getSelectedPhotos().add(item);
                    this.mPicAdapter.notifyItemChanged(i);
                }
            } else {
                this.mPicAdapter.getSelectedPhotos().add(item);
                this.mPicAdapter.notifyItemChanged(i);
            }
            renderTopRightBtn();
        } else if (this.mPicAdapter.getSelectedPhotos().contains(item) || this.mPicAdapter.getSelectedCount() != this.mMaxChooseCount) {
            if (this.mPicAdapter.getSelectedPhotos().contains(item)) {
                this.mPicAdapter.getSelectedPhotos().remove(item);
            } else {
                this.mPicAdapter.getSelectedPhotos().add(item);
            }
            this.mPicAdapter.notifyItemChanged(i);
            renderTopRightBtn();
        } else {
            toastMaxCountTip();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void reloadPhotos(int i) {
        if (i < this.mPhotoFolderModels.size()) {
            this.mCurrentPhotoFolderModel = this.mPhotoFolderModels.get(i);
            TextView textView = this.mTitleTv;
            if (textView != null) {
                textView.setText(this.mCurrentPhotoFolderModel.name);
            }
            this.mPicAdapter.setPhotoFolderModel(this.mCurrentPhotoFolderModel);
        }
    }

    public void onPostExecute(ArrayList<BGAPhotoFolderModel> arrayList) {
        dismissLoadingDialog();
        this.mLoadPhotoTask = null;
        this.mPhotoFolderModels = arrayList;
        BGAPhotoFolderPw bGAPhotoFolderPw = this.mPhotoFolderPw;
        reloadPhotos(bGAPhotoFolderPw == null ? 0 : bGAPhotoFolderPw.getCurrentPosition());
    }

    @Override // p477jc.photopicker.util.BGAAsyncTask.Callback
    public void onTaskCancelled() {
        dismissLoadingDialog();
        this.mLoadPhotoTask = null;
    }

    private void cancelLoadPhotoTask() {
        BGALoadPhotoTask bGALoadPhotoTask = this.mLoadPhotoTask;
        if (bGALoadPhotoTask != null) {
            bGALoadPhotoTask.cancelTask();
            this.mLoadPhotoTask = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        dismissLoadingDialog();
        cancelLoadPhotoTask();
        super.onDestroy();
    }
}
