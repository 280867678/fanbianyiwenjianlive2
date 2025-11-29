package com.luck.picture.lib;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.os.Parcelable;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import com.luck.picture.lib.PictureSelectorActivity;
import com.luck.picture.lib.adapter.PictureImageGridAdapter;
import com.luck.picture.lib.animators.AlphaInAnimationAdapter;
import com.luck.picture.lib.animators.SlideInBottomAnimationAdapter;
import com.luck.picture.lib.config.PictureConfig;
import com.luck.picture.lib.config.PictureMimeType;
import com.luck.picture.lib.config.PictureSelectionConfig;
import com.luck.picture.lib.decoration.GridSpacingItemDecoration;
import com.luck.picture.lib.dialog.PhotoItemSelectedDialog;
import com.luck.picture.lib.dialog.PictureCustomDialog;
import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.entity.LocalMediaFolder;
import com.luck.picture.lib.listener.OnAlbumItemClickListener;
import com.luck.picture.lib.listener.OnCustomCameraInterfaceListener;
import com.luck.picture.lib.listener.OnCustomImagePreviewCallback;
import com.luck.picture.lib.listener.OnItemClickListener;
import com.luck.picture.lib.listener.OnPhotoSelectChangedListener;
import com.luck.picture.lib.listener.OnQueryDataResultListener;
import com.luck.picture.lib.listener.OnRecyclerViewPreloadMoreListener;
import com.luck.picture.lib.listener.OnResultCallbackListener;
import com.luck.picture.lib.listener.OnVideoSelectedPlayCallback;
import com.luck.picture.lib.model.LocalMediaLoader;
import com.luck.picture.lib.model.LocalMediaPageLoader;
import com.luck.picture.lib.observable.ImagesObservable;
import com.luck.picture.lib.permissions.PermissionChecker;
import com.luck.picture.lib.style.PictureParameterStyle;
import com.luck.picture.lib.style.PictureWindowAnimationStyle;
import com.luck.picture.lib.thread.PictureThreadUtils;
import com.luck.picture.lib.tools.AttrsUtils;
import com.luck.picture.lib.tools.BitmapUtils;
import com.luck.picture.lib.tools.DateUtils;
import com.luck.picture.lib.tools.DoubleUtils;
import com.luck.picture.lib.tools.JumpUtils;
import com.luck.picture.lib.tools.MediaUtils;
import com.luck.picture.lib.tools.PictureFileUtils;
import com.luck.picture.lib.tools.ScreenUtils;
import com.luck.picture.lib.tools.SdkVersionUtils;
import com.luck.picture.lib.tools.StringUtils;
import com.luck.picture.lib.tools.ToastUtils;
import com.luck.picture.lib.tools.ValueOf;
import com.luck.picture.lib.widget.FolderPopWindow;
import com.luck.picture.lib.widget.RecyclerPreloadView;
import com.yalantis1.ucrop1.UCrop;
import com.yalantis1.ucrop1.model.CutInfo;
import com.yanzhenjie.permission.runtime.Permission;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes7.dex */
public class PictureSelectorActivity extends PictureBaseActivity implements View.OnClickListener, OnAlbumItemClickListener, OnPhotoSelectChangedListener<LocalMedia>, OnItemClickListener, OnRecyclerViewPreloadMoreListener {
    private static final String TAG = PictureSelectorActivity.class.getSimpleName();
    private int allFolderSize;
    protected PictureCustomDialog audioDialog;
    protected FolderPopWindow folderWindow;
    protected boolean isEnterSetting;
    protected PictureImageGridAdapter mAdapter;
    protected RelativeLayout mBottomLayout;
    protected CheckBox mCbOriginal;
    protected ImageView mIvArrow;
    protected ImageView mIvPictureLeftBack;
    private int mOpenCameraCount;
    protected RecyclerPreloadView mRecyclerView;
    protected TextView mTvEmpty;
    protected TextView mTvMusicStatus;
    protected TextView mTvMusicTime;
    protected TextView mTvMusicTotal;
    protected TextView mTvPictureImgNum;
    protected TextView mTvPictureOk;
    protected TextView mTvPicturePreview;
    protected TextView mTvPictureRight;
    protected TextView mTvPictureTitle;
    protected TextView mTvPlayPause;
    protected TextView mTvQuit;
    protected TextView mTvStop;
    protected MediaPlayer mediaPlayer;
    protected SeekBar musicSeekBar;
    protected int oldCurrentListSize;
    protected View titleViewBg;
    protected Animation animation = null;
    protected boolean isStartAnimation = false;
    protected boolean isPlayAudio = false;
    private long intervalClickTime = 0;
    public Runnable mRunnable = new Runnable() { // from class: com.luck.picture.lib.PictureSelectorActivity.4
        @Override // java.lang.Runnable
        public void run() {
            try {
                if (PictureSelectorActivity.this.mediaPlayer != null) {
                    PictureSelectorActivity.this.mTvMusicTime.setText(DateUtils.formatDurationTime(PictureSelectorActivity.this.mediaPlayer.getCurrentPosition()));
                    PictureSelectorActivity.this.musicSeekBar.setProgress(PictureSelectorActivity.this.mediaPlayer.getCurrentPosition());
                    PictureSelectorActivity.this.musicSeekBar.setMax(PictureSelectorActivity.this.mediaPlayer.getDuration());
                    PictureSelectorActivity.this.mTvMusicTotal.setText(DateUtils.formatDurationTime(PictureSelectorActivity.this.mediaPlayer.getDuration()));
                    if (PictureSelectorActivity.this.mHandler != null) {
                        PictureSelectorActivity.this.mHandler.postDelayed(PictureSelectorActivity.this.mRunnable, 200L);
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    };

    /* JADX INFO: Access modifiers changed from: protected */
    public void onChangeData(List<LocalMedia> list) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.luck.picture.lib.PictureBaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle != null) {
            this.allFolderSize = bundle.getInt(PictureConfig.EXTRA_ALL_FOLDER_SIZE);
            this.oldCurrentListSize = bundle.getInt(PictureConfig.EXTRA_OLD_CURRENT_LIST_SIZE, 0);
            this.selectionMedias = PictureSelector.obtainSelectorList(bundle);
            PictureImageGridAdapter pictureImageGridAdapter = this.mAdapter;
            if (pictureImageGridAdapter != null) {
                this.isStartAnimation = true;
                pictureImageGridAdapter.bindSelectData(this.selectionMedias);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        CheckBox checkBox;
        super.onResume();
        if (this.isEnterSetting) {
            if (!PermissionChecker.checkSelfPermission(this, Permission.READ_EXTERNAL_STORAGE) || !PermissionChecker.checkSelfPermission(this, Permission.WRITE_EXTERNAL_STORAGE)) {
                showPermissionsDialog(false, getString(C3201R.string.picture_jurisdiction));
            } else if (this.mAdapter.isDataEmpty()) {
                readLocalMedia();
            }
            this.isEnterSetting = false;
        }
        PictureSelectionConfig pictureSelectionConfig = this.config;
        if (pictureSelectionConfig.isOriginalControl && (checkBox = this.mCbOriginal) != null) {
            checkBox.setChecked(pictureSelectionConfig.isCheckOriginalImage);
        }
    }

    @Override // com.luck.picture.lib.PictureBaseActivity
    public int getResourceId() {
        return C3201R.C3207layout.picture_selector;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.luck.picture.lib.PictureBaseActivity
    public void initWidgets() {
        String str;
        super.initWidgets();
        this.container = findViewById(C3201R.C3205id.container);
        this.titleViewBg = findViewById(C3201R.C3205id.titleViewBg);
        this.mIvPictureLeftBack = (ImageView) findViewById(C3201R.C3205id.pictureLeftBack);
        this.mTvPictureTitle = (TextView) findViewById(C3201R.C3205id.picture_title);
        this.mTvPictureRight = (TextView) findViewById(C3201R.C3205id.picture_right);
        this.mTvPictureOk = (TextView) findViewById(C3201R.C3205id.picture_tv_ok);
        this.mCbOriginal = (CheckBox) findViewById(C3201R.C3205id.cb_original);
        this.mIvArrow = (ImageView) findViewById(C3201R.C3205id.ivArrow);
        this.mTvPicturePreview = (TextView) findViewById(C3201R.C3205id.picture_id_preview);
        this.mTvPictureImgNum = (TextView) findViewById(C3201R.C3205id.picture_tvMediaNum);
        this.mRecyclerView = (RecyclerPreloadView) findViewById(C3201R.C3205id.picture_recycler);
        this.mBottomLayout = (RelativeLayout) findViewById(C3201R.C3205id.rl_bottom);
        this.mTvEmpty = (TextView) findViewById(C3201R.C3205id.tv_empty);
        isNumComplete(this.numComplete);
        if (!this.numComplete) {
            this.animation = AnimationUtils.loadAnimation(this, C3201R.C3202anim.picture_anim_modal_in);
        }
        this.mTvPicturePreview.setOnClickListener(this);
        if (this.config.isAutomaticTitleRecyclerTop) {
            this.titleViewBg.setOnClickListener(this);
        }
        int i = 8;
        this.mTvPicturePreview.setVisibility((this.config.chooseMode == PictureMimeType.ofAudio() || !this.config.enablePreview) ? 8 : 0);
        RelativeLayout relativeLayout = this.mBottomLayout;
        PictureSelectionConfig pictureSelectionConfig = this.config;
        if (pictureSelectionConfig.selectionMode != 1 || !pictureSelectionConfig.isSingleDirectReturn) {
            i = 0;
        }
        relativeLayout.setVisibility(i);
        this.mIvPictureLeftBack.setOnClickListener(this);
        this.mTvPictureRight.setOnClickListener(this);
        this.mTvPictureOk.setOnClickListener(this);
        this.mTvPictureImgNum.setOnClickListener(this);
        this.mTvPictureTitle.setOnClickListener(this);
        this.mIvArrow.setOnClickListener(this);
        this.mTvPictureTitle.setText(getString(this.config.chooseMode == PictureMimeType.ofAudio() ? C3201R.string.picture_all_audio : C3201R.string.picture_camera_roll));
        this.mTvPictureTitle.setTag(C3201R.C3205id.view_tag, -1);
        this.folderWindow = new FolderPopWindow(this, this.config);
        this.folderWindow.setArrowImageView(this.mIvArrow);
        this.folderWindow.setOnAlbumItemClickListener(this);
        this.mRecyclerView.addItemDecoration(new GridSpacingItemDecoration(this.config.imageSpanCount, ScreenUtils.dip2px(this, 2.0f), false));
        this.mRecyclerView.setLayoutManager(new GridLayoutManager(getContext(), this.config.imageSpanCount));
        if (!this.config.isPageStrategy) {
            this.mRecyclerView.setHasFixedSize(true);
        } else {
            this.mRecyclerView.setReachBottomRow(2);
            this.mRecyclerView.setOnRecyclerViewPreloadListener(this);
        }
        RecyclerView.ItemAnimator itemAnimator = this.mRecyclerView.getItemAnimator();
        if (itemAnimator != null) {
            ((SimpleItemAnimator) itemAnimator).setSupportsChangeAnimations(false);
            this.mRecyclerView.setItemAnimator(null);
        }
        loadAllMediaData();
        TextView textView = this.mTvEmpty;
        if (this.config.chooseMode == PictureMimeType.ofAudio()) {
            str = getString(C3201R.string.picture_audio_empty);
        } else {
            str = getString(C3201R.string.picture_empty);
        }
        textView.setText(str);
        StringUtils.tempTextFont(this.mTvEmpty, this.config.chooseMode);
        this.mAdapter = new PictureImageGridAdapter(getContext(), this.config);
        this.mAdapter.setOnPhotoSelectChangedListener(this);
        int i2 = this.config.animationMode;
        if (i2 == 1) {
            this.mRecyclerView.setAdapter(new AlphaInAnimationAdapter(this.mAdapter));
        } else if (i2 != 2) {
            this.mRecyclerView.setAdapter(this.mAdapter);
        } else {
            this.mRecyclerView.setAdapter(new SlideInBottomAnimationAdapter(this.mAdapter));
        }
        if (this.config.isOriginalControl) {
            this.mCbOriginal.setVisibility(0);
            this.mCbOriginal.setChecked(this.config.isCheckOriginalImage);
            this.mCbOriginal.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.luck.picture.lib.-$$Lambda$PictureSelectorActivity$_IdUEJ4d65K5VsPqQbOWuj3r2Jo
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                    PictureSelectorActivity.this.lambda$initWidgets$0$PictureSelectorActivity(compoundButton, z);
                }
            });
        }
    }

    public /* synthetic */ void lambda$initWidgets$0$PictureSelectorActivity(CompoundButton compoundButton, boolean z) {
        this.config.isCheckOriginalImage = z;
    }

    @Override // com.luck.picture.lib.listener.OnRecyclerViewPreloadMoreListener
    public void onRecyclerViewPreloadMore() {
        loadMoreData();
    }

    private int getPageLimit() {
        if (ValueOf.toInt(this.mTvPictureTitle.getTag(C3201R.C3205id.view_tag)) != -1) {
            return this.config.pageSize;
        }
        int i = this.mOpenCameraCount;
        int i2 = i > 0 ? this.config.pageSize - i : this.config.pageSize;
        this.mOpenCameraCount = 0;
        return i2;
    }

    private void loadMoreData() {
        if (this.mAdapter != null && this.isHasMore) {
            this.mPage++;
            final long j = ValueOf.toLong(this.mTvPictureTitle.getTag(C3201R.C3205id.view_tag));
            LocalMediaPageLoader.getInstance(getContext(), this.config).loadPageMediaData(j, this.mPage, getPageLimit(), new OnQueryDataResultListener() { // from class: com.luck.picture.lib.-$$Lambda$PictureSelectorActivity$pGXWId0a-641n28B0yLL3o_rbYg
                @Override // com.luck.picture.lib.listener.OnQueryDataResultListener
                public final void onComplete(List list, int i, boolean z) {
                    PictureSelectorActivity.this.lambda$loadMoreData$1$PictureSelectorActivity(j, list, i, z);
                }
            });
        }
    }

    public /* synthetic */ void lambda$loadMoreData$1$PictureSelectorActivity(long j, List list, int i, boolean z) {
        if (!isFinishing()) {
            this.isHasMore = z;
            if (z) {
                hideDataNull();
                int size = list.size();
                if (size > 0) {
                    int size2 = this.mAdapter.getSize();
                    this.mAdapter.getData().addAll(list);
                    this.mAdapter.notifyItemRangeChanged(size2, this.mAdapter.getItemCount());
                } else {
                    onRecyclerViewPreloadMore();
                }
                if (size < 10) {
                    RecyclerPreloadView recyclerPreloadView = this.mRecyclerView;
                    recyclerPreloadView.onScrolled(recyclerPreloadView.getScrollX(), this.mRecyclerView.getScrollY());
                }
            } else if (this.mAdapter.isDataEmpty()) {
                showDataNull(getString(j == -1 ? C3201R.string.picture_empty : C3201R.string.picture_data_null), C3201R.C3204drawable.picture_icon_no_data);
            }
        }
    }

    private void loadAllMediaData() {
        if (!PermissionChecker.checkSelfPermission(this, Permission.READ_EXTERNAL_STORAGE) || !PermissionChecker.checkSelfPermission(this, Permission.WRITE_EXTERNAL_STORAGE)) {
            PermissionChecker.requestPermissions(this, new String[]{Permission.READ_EXTERNAL_STORAGE, Permission.WRITE_EXTERNAL_STORAGE}, 1);
        } else {
            readLocalMedia();
        }
    }

    @Override // com.luck.picture.lib.PictureBaseActivity
    public void initPictureSelectorStyle() {
        PictureSelectionConfig pictureSelectionConfig = this.config;
        PictureParameterStyle pictureParameterStyle = pictureSelectionConfig.style;
        if (pictureParameterStyle != null) {
            int i = pictureParameterStyle.pictureTitleDownResId;
            if (i != 0) {
                this.mIvArrow.setImageDrawable(ContextCompat.getDrawable(this, i));
            }
            int i2 = this.config.style.pictureTitleTextColor;
            if (i2 != 0) {
                this.mTvPictureTitle.setTextColor(i2);
            }
            int i3 = this.config.style.pictureTitleTextSize;
            if (i3 != 0) {
                this.mTvPictureTitle.setTextSize(i3);
            }
            PictureParameterStyle pictureParameterStyle2 = this.config.style;
            int i4 = pictureParameterStyle2.pictureRightDefaultTextColor;
            if (i4 != 0) {
                this.mTvPictureRight.setTextColor(i4);
            } else {
                int i5 = pictureParameterStyle2.pictureCancelTextColor;
                if (i5 != 0) {
                    this.mTvPictureRight.setTextColor(i5);
                }
            }
            int i6 = this.config.style.pictureRightTextSize;
            if (i6 != 0) {
                this.mTvPictureRight.setTextSize(i6);
            }
            int i7 = this.config.style.pictureLeftBackIcon;
            if (i7 != 0) {
                this.mIvPictureLeftBack.setImageResource(i7);
            }
            int i8 = this.config.style.pictureUnPreviewTextColor;
            if (i8 != 0) {
                this.mTvPicturePreview.setTextColor(i8);
            }
            int i9 = this.config.style.picturePreviewTextSize;
            if (i9 != 0) {
                this.mTvPicturePreview.setTextSize(i9);
            }
            int i10 = this.config.style.pictureCheckNumBgStyle;
            if (i10 != 0) {
                this.mTvPictureImgNum.setBackgroundResource(i10);
            }
            int i11 = this.config.style.pictureUnCompleteTextColor;
            if (i11 != 0) {
                this.mTvPictureOk.setTextColor(i11);
            }
            int i12 = this.config.style.pictureCompleteTextSize;
            if (i12 != 0) {
                this.mTvPictureOk.setTextSize(i12);
            }
            int i13 = this.config.style.pictureBottomBgColor;
            if (i13 != 0) {
                this.mBottomLayout.setBackgroundColor(i13);
            }
            int i14 = this.config.style.pictureContainerBackgroundColor;
            if (i14 != 0) {
                this.container.setBackgroundColor(i14);
            }
            if (!TextUtils.isEmpty(this.config.style.pictureRightDefaultText)) {
                this.mTvPictureRight.setText(this.config.style.pictureRightDefaultText);
            }
            if (!TextUtils.isEmpty(this.config.style.pictureUnCompleteText)) {
                this.mTvPictureOk.setText(this.config.style.pictureUnCompleteText);
            }
            if (!TextUtils.isEmpty(this.config.style.pictureUnPreviewText)) {
                this.mTvPicturePreview.setText(this.config.style.pictureUnPreviewText);
            }
        } else {
            int i15 = pictureSelectionConfig.downResId;
            if (i15 != 0) {
                this.mIvArrow.setImageDrawable(ContextCompat.getDrawable(this, i15));
            }
            int typeValueColor = AttrsUtils.getTypeValueColor(getContext(), C3201R.attr.picture_bottom_bg);
            if (typeValueColor != 0) {
                this.mBottomLayout.setBackgroundColor(typeValueColor);
            }
        }
        this.titleViewBg.setBackgroundColor(this.colorPrimary);
        PictureSelectionConfig pictureSelectionConfig2 = this.config;
        if (pictureSelectionConfig2.isOriginalControl) {
            PictureParameterStyle pictureParameterStyle3 = pictureSelectionConfig2.style;
            if (pictureParameterStyle3 != null) {
                int i16 = pictureParameterStyle3.pictureOriginalControlStyle;
                if (i16 != 0) {
                    this.mCbOriginal.setButtonDrawable(i16);
                } else {
                    this.mCbOriginal.setButtonDrawable(ContextCompat.getDrawable(this, C3201R.C3204drawable.picture_original_checkbox));
                }
                int i17 = this.config.style.pictureOriginalFontColor;
                if (i17 != 0) {
                    this.mCbOriginal.setTextColor(i17);
                } else {
                    this.mCbOriginal.setTextColor(ContextCompat.getColor(this, C3201R.C3203color.picture_color_53575e));
                }
                int i18 = this.config.style.pictureOriginalTextSize;
                if (i18 != 0) {
                    this.mCbOriginal.setTextSize(i18);
                }
            } else {
                this.mCbOriginal.setButtonDrawable(ContextCompat.getDrawable(this, C3201R.C3204drawable.picture_original_checkbox));
                this.mCbOriginal.setTextColor(ContextCompat.getColor(this, C3201R.C3203color.picture_color_53575e));
            }
        }
        this.mAdapter.bindSelectData(this.selectionMedias);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.luck.picture.lib.PictureBaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        PictureImageGridAdapter pictureImageGridAdapter = this.mAdapter;
        if (pictureImageGridAdapter != null) {
            bundle.putInt(PictureConfig.EXTRA_OLD_CURRENT_LIST_SIZE, pictureImageGridAdapter.getSize());
            if (this.folderWindow.getFolderData().size() > 0) {
                bundle.putInt(PictureConfig.EXTRA_ALL_FOLDER_SIZE, this.folderWindow.getFolder(0).getImageNum());
            }
            if (this.mAdapter.getSelectedData() != null) {
                PictureSelector.saveSelectorList(bundle, this.mAdapter.getSelectedData());
            }
        }
    }

    private void isNumComplete(boolean z) {
        if (z) {
            initCompleteText(0);
        }
    }

    @Override // com.luck.picture.lib.PictureBaseActivity
    protected void initCompleteText(int i) {
        boolean z = this.config.style != null;
        PictureSelectionConfig pictureSelectionConfig = this.config;
        if (pictureSelectionConfig.selectionMode != 1) {
            boolean z2 = z && pictureSelectionConfig.style.isCompleteReplaceNum;
            if (i <= 0) {
                this.mTvPictureOk.setText((!z || TextUtils.isEmpty(this.config.style.pictureUnCompleteText)) ? getString(C3201R.string.picture_done_front_num, new Object[]{Integer.valueOf(i), Integer.valueOf(this.config.maxSelectNum)}) : this.config.style.pictureUnCompleteText);
            } else if (!z2 || TextUtils.isEmpty(this.config.style.pictureCompleteText)) {
                this.mTvPictureOk.setText(getString(C3201R.string.picture_done_front_num, new Object[]{Integer.valueOf(i), Integer.valueOf(this.config.maxSelectNum)}));
            } else {
                this.mTvPictureOk.setText(String.format(this.config.style.pictureCompleteText, Integer.valueOf(i), Integer.valueOf(this.config.maxSelectNum)));
            }
        } else if (i <= 0) {
            this.mTvPictureOk.setText((!z || TextUtils.isEmpty(pictureSelectionConfig.style.pictureUnCompleteText)) ? getString(C3201R.string.picture_please_select) : this.config.style.pictureUnCompleteText);
        } else {
            if (!(z && pictureSelectionConfig.style.isCompleteReplaceNum) || TextUtils.isEmpty(this.config.style.pictureCompleteText)) {
                this.mTvPictureOk.setText((!z || TextUtils.isEmpty(this.config.style.pictureCompleteText)) ? getString(C3201R.string.picture_done) : this.config.style.pictureCompleteText);
            } else {
                this.mTvPictureOk.setText(String.format(this.config.style.pictureCompleteText, Integer.valueOf(i), 1));
            }
        }
    }

    protected void readLocalMedia() {
        showPleaseDialog();
        if (this.config.isPageStrategy) {
            LocalMediaPageLoader.getInstance(getContext(), this.config).loadAllMedia(new OnQueryDataResultListener() { // from class: com.luck.picture.lib.-$$Lambda$PictureSelectorActivity$RqBGbPlFwb5_dWuL4flIQS9MZLA
                @Override // com.luck.picture.lib.listener.OnQueryDataResultListener
                public final void onComplete(List list, int i, boolean z) {
                    PictureSelectorActivity.this.lambda$readLocalMedia$2$PictureSelectorActivity(list, i, z);
                }
            });
        } else {
            PictureThreadUtils.executeByIo(new PictureThreadUtils.SimpleTask<List<LocalMediaFolder>>() { // from class: com.luck.picture.lib.PictureSelectorActivity.1
                @Override // com.luck.picture.lib.thread.PictureThreadUtils.Task
                public List<LocalMediaFolder> doInBackground() {
                    return new LocalMediaLoader(PictureSelectorActivity.this.getContext(), PictureSelectorActivity.this.config).loadAllMedia();
                }

                public void onSuccess(List<LocalMediaFolder> list) {
                    PictureSelectorActivity.this.initStandardModel(list);
                }
            });
        }
    }

    public /* synthetic */ void lambda$readLocalMedia$2$PictureSelectorActivity(List list, int i, boolean z) {
        if (!isFinishing()) {
            this.isHasMore = true;
            initPageModel(list);
            synchronousCover();
        }
    }

    private void initPageModel(List<LocalMediaFolder> list) {
        if (list != null) {
            this.folderWindow.bindFolder(list);
            this.mPage = 1;
            LocalMediaFolder folder = this.folderWindow.getFolder(0);
            this.mTvPictureTitle.setTag(C3201R.C3205id.view_count_tag, Integer.valueOf(folder != null ? folder.getImageNum() : 0));
            this.mTvPictureTitle.setTag(C3201R.C3205id.view_index_tag, 0);
            long bucketId = folder != null ? folder.getBucketId() : -1L;
            this.mRecyclerView.setEnabledLoadMore(true);
            LocalMediaPageLoader.getInstance(getContext(), this.config).loadPageMediaData(bucketId, this.mPage, new OnQueryDataResultListener() { // from class: com.luck.picture.lib.-$$Lambda$PictureSelectorActivity$m1jFH1RwEpgszVh9qeAwJuTMpok
                @Override // com.luck.picture.lib.listener.OnQueryDataResultListener
                public final void onComplete(List list2, int i, boolean z) {
                    PictureSelectorActivity.this.lambda$initPageModel$3$PictureSelectorActivity(list2, i, z);
                }
            });
            return;
        }
        showDataNull(getString(C3201R.string.picture_data_exception), C3201R.C3204drawable.picture_icon_data_error);
        dismissDialog();
    }

    public /* synthetic */ void lambda$initPageModel$3$PictureSelectorActivity(List list, int i, boolean z) {
        if (!isFinishing()) {
            dismissDialog();
            if (this.mAdapter != null) {
                this.isHasMore = true;
                if (!z || list.size() != 0) {
                    int size = this.mAdapter.getSize();
                    int size2 = list.size();
                    this.oldCurrentListSize += size;
                    if (size2 >= size) {
                        if (size <= 0 || size >= size2 || this.oldCurrentListSize == size2) {
                            this.mAdapter.bindData(list);
                        } else if (isLocalMediaSame((LocalMedia) list.get(0))) {
                            this.mAdapter.bindData(list);
                        } else {
                            this.mAdapter.getData().addAll(list);
                        }
                    }
                    if (this.mAdapter.isDataEmpty()) {
                        showDataNull(getString(C3201R.string.picture_empty), C3201R.C3204drawable.picture_icon_no_data);
                    } else {
                        hideDataNull();
                    }
                } else {
                    onRecyclerViewPreloadMore();
                }
            }
        }
    }

    private void synchronousCover() {
        if (this.config.chooseMode == PictureMimeType.ofAll()) {
            PictureThreadUtils.executeByIo(new PictureThreadUtils.SimpleTask<Boolean>() { // from class: com.luck.picture.lib.PictureSelectorActivity.2
                public void onSuccess(Boolean bool) {
                }

                @Override // com.luck.picture.lib.thread.PictureThreadUtils.Task
                public Boolean doInBackground() {
                    int size = PictureSelectorActivity.this.folderWindow.getFolderData().size();
                    for (int i = 0; i < size; i++) {
                        LocalMediaFolder folder = PictureSelectorActivity.this.folderWindow.getFolder(i);
                        if (folder != null) {
                            folder.setFirstImagePath(LocalMediaPageLoader.getInstance(PictureSelectorActivity.this.getContext(), PictureSelectorActivity.this.config).getFirstCover(folder.getBucketId()));
                        }
                    }
                    return true;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initStandardModel(List<LocalMediaFolder> list) {
        if (list == null) {
            showDataNull(getString(C3201R.string.picture_data_exception), C3201R.C3204drawable.picture_icon_data_error);
        } else if (list.size() > 0) {
            this.folderWindow.bindFolder(list);
            LocalMediaFolder localMediaFolder = list.get(0);
            localMediaFolder.setChecked(true);
            this.mTvPictureTitle.setTag(C3201R.C3205id.view_count_tag, Integer.valueOf(localMediaFolder.getImageNum()));
            List<LocalMedia> data = localMediaFolder.getData();
            PictureImageGridAdapter pictureImageGridAdapter = this.mAdapter;
            if (pictureImageGridAdapter != null) {
                int size = pictureImageGridAdapter.getSize();
                int size2 = data.size();
                this.oldCurrentListSize += size;
                if (size2 >= size) {
                    if (size <= 0 || size >= size2 || this.oldCurrentListSize == size2) {
                        this.mAdapter.bindData(data);
                    } else {
                        this.mAdapter.getData().addAll(data);
                        LocalMedia localMedia = this.mAdapter.getData().get(0);
                        localMediaFolder.setFirstImagePath(localMedia.getPath());
                        localMediaFolder.getData().add(0, localMedia);
                        localMediaFolder.setCheckedNum(1);
                        localMediaFolder.setImageNum(localMediaFolder.getImageNum() + 1);
                        updateMediaFolder(this.folderWindow.getFolderData(), localMedia);
                    }
                }
                if (this.mAdapter.isDataEmpty()) {
                    showDataNull(getString(C3201R.string.picture_empty), C3201R.C3204drawable.picture_icon_no_data);
                } else {
                    hideDataNull();
                }
            }
        } else {
            showDataNull(getString(C3201R.string.picture_empty), C3201R.C3204drawable.picture_icon_no_data);
        }
        dismissDialog();
    }

    private boolean isLocalMediaSame(LocalMedia localMedia) {
        LocalMedia item = this.mAdapter.getItem(0);
        if (!(item == null || localMedia == null)) {
            if (item.getPath().equals(localMedia.getPath())) {
                return true;
            }
            if (PictureMimeType.isContent(localMedia.getPath()) && PictureMimeType.isContent(item.getPath()) && !TextUtils.isEmpty(localMedia.getPath()) && !TextUtils.isEmpty(item.getPath()) && localMedia.getPath().substring(localMedia.getPath().lastIndexOf("/") + 1).equals(item.getPath().substring(item.getPath().lastIndexOf("/") + 1))) {
                return true;
            }
        }
        return false;
    }

    public void startCamera() {
        if (!DoubleUtils.isFastDoubleClick()) {
            OnCustomCameraInterfaceListener onCustomCameraInterfaceListener = PictureSelectionConfig.onCustomCameraInterfaceListener;
            if (onCustomCameraInterfaceListener == null) {
                PictureSelectionConfig pictureSelectionConfig = this.config;
                if (pictureSelectionConfig.isUseCustomCamera) {
                    startCustomCamera();
                    return;
                }
                int i = pictureSelectionConfig.chooseMode;
                if (i == 0) {
                    PhotoItemSelectedDialog newInstance = PhotoItemSelectedDialog.newInstance();
                    newInstance.setOnItemClickListener(this);
                    newInstance.show(getSupportFragmentManager(), "PhotoItemSelectedDialog");
                } else if (i == 1) {
                    startOpenCamera();
                } else if (i == 2) {
                    startOpenCameraVideo();
                } else if (i == 3) {
                    startOpenCameraAudio();
                }
            } else if (this.config.chooseMode == 0) {
                PhotoItemSelectedDialog newInstance2 = PhotoItemSelectedDialog.newInstance();
                newInstance2.setOnItemClickListener(this);
                newInstance2.show(getSupportFragmentManager(), "PhotoItemSelectedDialog");
            } else {
                Context context = getContext();
                PictureSelectionConfig pictureSelectionConfig2 = this.config;
                onCustomCameraInterfaceListener.onCameraClick(context, pictureSelectionConfig2, pictureSelectionConfig2.chooseMode);
                PictureSelectionConfig pictureSelectionConfig3 = this.config;
                pictureSelectionConfig3.cameraMimeType = pictureSelectionConfig3.chooseMode;
            }
        }
    }

    private void startCustomCamera() {
        int i;
        if (PermissionChecker.checkSelfPermission(this, Permission.RECORD_AUDIO)) {
            startActivityForResult(new Intent(this, PictureCustomCameraActivity.class), 909);
            PictureWindowAnimationStyle pictureWindowAnimationStyle = this.config.windowAnimationStyle;
            if (pictureWindowAnimationStyle == null || (i = pictureWindowAnimationStyle.activityEnterAnimation) == 0) {
                i = C3201R.C3202anim.picture_anim_enter;
            }
            overridePendingTransition(i, C3201R.C3202anim.picture_anim_fade_in);
            return;
        }
        PermissionChecker.requestPermissions(this, new String[]{Permission.RECORD_AUDIO}, 4);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id == C3201R.C3205id.pictureLeftBack || id == C3201R.C3205id.picture_right) {
            FolderPopWindow folderPopWindow = this.folderWindow;
            if (folderPopWindow == null || !folderPopWindow.isShowing()) {
                onBackPressed();
            } else {
                this.folderWindow.dismiss();
            }
        } else if (id == C3201R.C3205id.picture_title || id == C3201R.C3205id.ivArrow) {
            if (this.folderWindow.isShowing()) {
                this.folderWindow.dismiss();
            } else if (!this.folderWindow.isEmpty()) {
                this.folderWindow.showAsDropDown(this.titleViewBg);
                if (!this.config.isSingleDirectReturn) {
                    this.folderWindow.updateFolderCheckStatus(this.mAdapter.getSelectedData());
                }
            }
        } else if (id == C3201R.C3205id.picture_id_preview) {
            onPreview();
        } else if (id == C3201R.C3205id.picture_tv_ok || id == C3201R.C3205id.picture_tvMediaNum) {
            onComplete();
        } else if (id == C3201R.C3205id.titleViewBg && this.config.isAutomaticTitleRecyclerTop) {
            if (SystemClock.uptimeMillis() - this.intervalClickTime >= 500) {
                this.intervalClickTime = SystemClock.uptimeMillis();
            } else if (this.mAdapter.getItemCount() > 0) {
                this.mRecyclerView.scrollToPosition(0);
            }
        }
    }

    private void onPreview() {
        int i;
        List<LocalMedia> selectedData = this.mAdapter.getSelectedData();
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
        int size = selectedData.size();
        for (int i2 = 0; i2 < size; i2++) {
            arrayList.add(selectedData.get(i2));
        }
        OnCustomImagePreviewCallback onCustomImagePreviewCallback = PictureSelectionConfig.onCustomImagePreviewCallback;
        if (onCustomImagePreviewCallback != null) {
            onCustomImagePreviewCallback.onCustomPreviewCallback(getContext(), selectedData, 0);
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList(PictureConfig.EXTRA_PREVIEW_SELECT_LIST, arrayList);
        bundle.putParcelableArrayList(PictureConfig.EXTRA_SELECT_LIST, (ArrayList) selectedData);
        bundle.putBoolean(PictureConfig.EXTRA_BOTTOM_PREVIEW, true);
        bundle.putBoolean(PictureConfig.EXTRA_CHANGE_ORIGINAL, this.config.isCheckOriginalImage);
        bundle.putBoolean(PictureConfig.EXTRA_SHOW_CAMERA, this.mAdapter.isShowCamera());
        bundle.putString(PictureConfig.EXTRA_IS_CURRENT_DIRECTORY, this.mTvPictureTitle.getText().toString());
        Context context = getContext();
        PictureSelectionConfig pictureSelectionConfig = this.config;
        JumpUtils.startPicturePreviewActivity(context, pictureSelectionConfig.isWeChatStyle, bundle, pictureSelectionConfig.selectionMode == 1 ? 69 : UCrop.REQUEST_MULTI_CROP);
        PictureWindowAnimationStyle pictureWindowAnimationStyle = this.config.windowAnimationStyle;
        if (pictureWindowAnimationStyle == null || (i = pictureWindowAnimationStyle.activityPreviewEnterAnimation) == 0) {
            i = C3201R.C3202anim.picture_anim_enter;
        }
        overridePendingTransition(i, C3201R.C3202anim.picture_anim_fade_in);
    }

    private void onComplete() {
        int i;
        int i2;
        List<LocalMedia> selectedData = this.mAdapter.getSelectedData();
        int size = selectedData.size();
        LocalMedia localMedia = selectedData.size() > 0 ? selectedData.get(0) : null;
        String mimeType = localMedia != null ? localMedia.getMimeType() : "";
        boolean isHasImage = PictureMimeType.isHasImage(mimeType);
        PictureSelectionConfig pictureSelectionConfig = this.config;
        if (pictureSelectionConfig.isWithVideoImage) {
            int i3 = 0;
            int i4 = 0;
            for (int i5 = 0; i5 < size; i5++) {
                if (PictureMimeType.isHasVideo(selectedData.get(i5).getMimeType())) {
                    i4++;
                } else {
                    i3++;
                }
            }
            PictureSelectionConfig pictureSelectionConfig2 = this.config;
            if (pictureSelectionConfig2.selectionMode == 2) {
                int i6 = pictureSelectionConfig2.minSelectNum;
                if (i6 <= 0 || i3 >= i6) {
                    int i7 = this.config.minVideoSelectNum;
                    if (i7 > 0 && i4 < i7) {
                        showPromptDialog(getString(C3201R.string.picture_min_video_num, new Object[]{Integer.valueOf(i7)}));
                        return;
                    }
                } else {
                    showPromptDialog(getString(C3201R.string.picture_min_img_num, new Object[]{Integer.valueOf(i6)}));
                    return;
                }
            }
        } else if (pictureSelectionConfig.selectionMode == 2) {
            if (PictureMimeType.isHasImage(mimeType) && (i2 = this.config.minSelectNum) > 0 && size < i2) {
                showPromptDialog(getString(C3201R.string.picture_min_img_num, new Object[]{Integer.valueOf(i2)}));
                return;
            } else if (PictureMimeType.isHasVideo(mimeType) && (i = this.config.minVideoSelectNum) > 0 && size < i) {
                showPromptDialog(getString(C3201R.string.picture_min_video_num, new Object[]{Integer.valueOf(i)}));
                return;
            }
        }
        PictureSelectionConfig pictureSelectionConfig3 = this.config;
        if (!pictureSelectionConfig3.returnEmpty || size != 0) {
            PictureSelectionConfig pictureSelectionConfig4 = this.config;
            if (pictureSelectionConfig4.isCheckOriginalImage) {
                onResult(selectedData);
            } else if (pictureSelectionConfig4.chooseMode != PictureMimeType.ofAll() || !this.config.isWithVideoImage) {
                separateMimeTypeWith(isHasImage, selectedData);
            } else {
                bothMimeTypeWith(isHasImage, selectedData);
            }
        } else {
            if (pictureSelectionConfig3.selectionMode == 2) {
                int i8 = pictureSelectionConfig3.minSelectNum;
                if (i8 <= 0 || size >= i8) {
                    int i9 = this.config.minVideoSelectNum;
                    if (i9 > 0 && size < i9) {
                        showPromptDialog(getString(C3201R.string.picture_min_video_num, new Object[]{Integer.valueOf(i9)}));
                        return;
                    }
                } else {
                    showPromptDialog(getString(C3201R.string.picture_min_img_num, new Object[]{Integer.valueOf(i8)}));
                    return;
                }
            }
            OnResultCallbackListener onResultCallbackListener = PictureSelectionConfig.listener;
            if (onResultCallbackListener != null) {
                onResultCallbackListener.onResult(selectedData);
            } else {
                setResult(-1, PictureSelector.putIntentResult(selectedData));
            }
            closeActivity();
        }
    }

    private void bothMimeTypeWith(boolean z, List<LocalMedia> list) {
        int i = 0;
        LocalMedia localMedia = list.size() > 0 ? list.get(0) : null;
        if (localMedia != null) {
            PictureSelectionConfig pictureSelectionConfig = this.config;
            if (pictureSelectionConfig.enableCrop) {
                if (pictureSelectionConfig.selectionMode != 1 || !z) {
                    ArrayList<CutInfo> arrayList = new ArrayList<>();
                    int size = list.size();
                    int i2 = 0;
                    while (i < size) {
                        LocalMedia localMedia2 = list.get(i);
                        if (localMedia2 != null && !TextUtils.isEmpty(localMedia2.getPath())) {
                            if (PictureMimeType.isHasImage(localMedia2.getMimeType())) {
                                i2++;
                            }
                            CutInfo cutInfo = new CutInfo();
                            cutInfo.setId(localMedia2.getId());
                            cutInfo.setPath(localMedia2.getPath());
                            cutInfo.setImageWidth(localMedia2.getWidth());
                            cutInfo.setImageHeight(localMedia2.getHeight());
                            cutInfo.setMimeType(localMedia2.getMimeType());
                            cutInfo.setDuration(localMedia2.getDuration());
                            cutInfo.setRealPath(localMedia2.getRealPath());
                            arrayList.add(cutInfo);
                        }
                        i++;
                    }
                    if (i2 <= 0) {
                        onResult(list);
                    } else {
                        startCrop(arrayList);
                    }
                } else {
                    pictureSelectionConfig.originalPath = localMedia.getPath();
                    startCrop(this.config.originalPath, localMedia.getMimeType());
                }
            } else if (pictureSelectionConfig.isCompress) {
                int size2 = list.size();
                int i3 = 0;
                while (true) {
                    if (i3 >= size2) {
                        break;
                    } else if (PictureMimeType.isHasImage(list.get(i3).getMimeType())) {
                        i = 1;
                        break;
                    } else {
                        i3++;
                    }
                }
                if (i <= 0) {
                    onResult(list);
                } else {
                    compressImage(list);
                }
            } else {
                onResult(list);
            }
        }
    }

    private void separateMimeTypeWith(boolean z, List<LocalMedia> list) {
        LocalMedia localMedia = list.size() > 0 ? list.get(0) : null;
        if (localMedia != null) {
            PictureSelectionConfig pictureSelectionConfig = this.config;
            if (!pictureSelectionConfig.enableCrop || !z) {
                if (!this.config.isCompress || !z) {
                    onResult(list);
                } else {
                    compressImage(list);
                }
            } else if (pictureSelectionConfig.selectionMode == 1) {
                pictureSelectionConfig.originalPath = localMedia.getPath();
                startCrop(this.config.originalPath, localMedia.getMimeType());
            } else {
                ArrayList<CutInfo> arrayList = new ArrayList<>();
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    LocalMedia localMedia2 = list.get(i);
                    if (localMedia2 != null && !TextUtils.isEmpty(localMedia2.getPath())) {
                        CutInfo cutInfo = new CutInfo();
                        cutInfo.setId(localMedia2.getId());
                        cutInfo.setPath(localMedia2.getPath());
                        cutInfo.setImageWidth(localMedia2.getWidth());
                        cutInfo.setImageHeight(localMedia2.getHeight());
                        cutInfo.setMimeType(localMedia2.getMimeType());
                        cutInfo.setDuration(localMedia2.getDuration());
                        cutInfo.setRealPath(localMedia2.getRealPath());
                        arrayList.add(cutInfo);
                    }
                }
                startCrop(arrayList);
            }
        }
    }

    private void AudioDialog(final String str) {
        if (!isFinishing()) {
            this.audioDialog = new PictureCustomDialog(getContext(), C3201R.C3207layout.picture_audio_dialog);
            if (this.audioDialog.getWindow() != null) {
                this.audioDialog.getWindow().setWindowAnimations(C3201R.C3209style.Picture_Theme_Dialog_AudioStyle);
            }
            this.mTvMusicStatus = (TextView) this.audioDialog.findViewById(C3201R.C3205id.tv_musicStatus);
            this.mTvMusicTime = (TextView) this.audioDialog.findViewById(C3201R.C3205id.tv_musicTime);
            this.musicSeekBar = (SeekBar) this.audioDialog.findViewById(C3201R.C3205id.musicSeekBar);
            this.mTvMusicTotal = (TextView) this.audioDialog.findViewById(C3201R.C3205id.tv_musicTotal);
            this.mTvPlayPause = (TextView) this.audioDialog.findViewById(C3201R.C3205id.tv_PlayPause);
            this.mTvStop = (TextView) this.audioDialog.findViewById(C3201R.C3205id.tv_Stop);
            this.mTvQuit = (TextView) this.audioDialog.findViewById(C3201R.C3205id.tv_Quit);
            Handler handler = this.mHandler;
            if (handler != null) {
                handler.postDelayed(new Runnable() { // from class: com.luck.picture.lib.-$$Lambda$PictureSelectorActivity$4kolV5_qMtOagREFGZTrJy06Wuk
                    @Override // java.lang.Runnable
                    public final void run() {
                        PictureSelectorActivity.this.lambda$AudioDialog$4$PictureSelectorActivity(str);
                    }
                }, 30L);
            }
            this.mTvPlayPause.setOnClickListener(new AudioOnClick(str));
            this.mTvStop.setOnClickListener(new AudioOnClick(str));
            this.mTvQuit.setOnClickListener(new AudioOnClick(str));
            this.musicSeekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: com.luck.picture.lib.PictureSelectorActivity.3
                @Override // android.widget.SeekBar.OnSeekBarChangeListener
                public void onStartTrackingTouch(SeekBar seekBar) {
                }

                @Override // android.widget.SeekBar.OnSeekBarChangeListener
                public void onStopTrackingTouch(SeekBar seekBar) {
                }

                @Override // android.widget.SeekBar.OnSeekBarChangeListener
                public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
                    if (z) {
                        PictureSelectorActivity.this.mediaPlayer.seekTo(i);
                    }
                }
            });
            this.audioDialog.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.luck.picture.lib.-$$Lambda$PictureSelectorActivity$mtDXiwvkTQ1xdKqnUohcrY_Oop8
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    PictureSelectorActivity.this.lambda$AudioDialog$6$PictureSelectorActivity(str, dialogInterface);
                }
            });
            Handler handler2 = this.mHandler;
            if (handler2 != null) {
                handler2.post(this.mRunnable);
            }
            this.audioDialog.show();
        }
    }

    public /* synthetic */ void lambda$AudioDialog$6$PictureSelectorActivity(final String str, DialogInterface dialogInterface) {
        Handler handler = this.mHandler;
        if (handler != null) {
            handler.removeCallbacks(this.mRunnable);
        }
        new Handler().postDelayed(new Runnable() { // from class: com.luck.picture.lib.-$$Lambda$PictureSelectorActivity$zmJauPK5armKStLMxuuLwLXuZxc
            @Override // java.lang.Runnable
            public final void run() {
                PictureSelectorActivity.this.lambda$null$5$PictureSelectorActivity(str);
            }
        }, 30L);
        try {
            if (this.audioDialog != null && this.audioDialog.isShowing()) {
                this.audioDialog.dismiss();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: initPlayer */
    public void lambda$AudioDialog$4$PictureSelectorActivity(String str) {
        this.mediaPlayer = new MediaPlayer();
        try {
            this.mediaPlayer.setDataSource(str);
            this.mediaPlayer.prepare();
            this.mediaPlayer.setLooping(true);
            playAudio();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* loaded from: classes7.dex */
    public class AudioOnClick implements View.OnClickListener {
        private String path;

        public AudioOnClick(String str) {
            this.path = str;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Handler handler;
            int id = view.getId();
            if (id == C3201R.C3205id.tv_PlayPause) {
                PictureSelectorActivity.this.playAudio();
            }
            if (id == C3201R.C3205id.tv_Stop) {
                PictureSelectorActivity pictureSelectorActivity = PictureSelectorActivity.this;
                pictureSelectorActivity.mTvMusicStatus.setText(pictureSelectorActivity.getString(C3201R.string.picture_stop_audio));
                PictureSelectorActivity pictureSelectorActivity2 = PictureSelectorActivity.this;
                pictureSelectorActivity2.mTvPlayPause.setText(pictureSelectorActivity2.getString(C3201R.string.picture_play_audio));
                PictureSelectorActivity.this.lambda$null$5$PictureSelectorActivity(this.path);
            }
            if (id == C3201R.C3205id.tv_Quit && (handler = PictureSelectorActivity.this.mHandler) != null) {
                handler.postDelayed(new Runnable() { // from class: com.luck.picture.lib.-$$Lambda$PictureSelectorActivity$AudioOnClick$Ei9pxzmo9NtT8qzEKiqnFE8OvPU
                    @Override // java.lang.Runnable
                    public final void run() {
                        PictureSelectorActivity.AudioOnClick.this.lambda$onClick$0$PictureSelectorActivity$AudioOnClick();
                    }
                }, 30L);
                try {
                    if (PictureSelectorActivity.this.audioDialog != null && PictureSelectorActivity.this.audioDialog.isShowing()) {
                        PictureSelectorActivity.this.audioDialog.dismiss();
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
                PictureSelectorActivity pictureSelectorActivity3 = PictureSelectorActivity.this;
                pictureSelectorActivity3.mHandler.removeCallbacks(pictureSelectorActivity3.mRunnable);
            }
        }

        public /* synthetic */ void lambda$onClick$0$PictureSelectorActivity$AudioOnClick() {
            PictureSelectorActivity.this.lambda$null$5$PictureSelectorActivity(this.path);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void playAudio() {
        MediaPlayer mediaPlayer = this.mediaPlayer;
        if (mediaPlayer != null) {
            this.musicSeekBar.setProgress(mediaPlayer.getCurrentPosition());
            this.musicSeekBar.setMax(this.mediaPlayer.getDuration());
        }
        if (this.mTvPlayPause.getText().toString().equals(getString(C3201R.string.picture_play_audio))) {
            this.mTvPlayPause.setText(getString(C3201R.string.picture_pause_audio));
            this.mTvMusicStatus.setText(getString(C3201R.string.picture_play_audio));
            playOrPause();
        } else {
            this.mTvPlayPause.setText(getString(C3201R.string.picture_play_audio));
            this.mTvMusicStatus.setText(getString(C3201R.string.picture_pause_audio));
            playOrPause();
        }
        if (!this.isPlayAudio) {
            Handler handler = this.mHandler;
            if (handler != null) {
                handler.post(this.mRunnable);
            }
            this.isPlayAudio = true;
        }
    }

    /* renamed from: stop */
    public void lambda$null$5$PictureSelectorActivity(String str) {
        MediaPlayer mediaPlayer = this.mediaPlayer;
        if (mediaPlayer != null) {
            try {
                mediaPlayer.stop();
                this.mediaPlayer.reset();
                this.mediaPlayer.setDataSource(str);
                this.mediaPlayer.prepare();
                this.mediaPlayer.seekTo(0);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public void playOrPause() {
        try {
            if (this.mediaPlayer != null) {
                if (this.mediaPlayer.isPlaying()) {
                    this.mediaPlayer.pause();
                } else {
                    this.mediaPlayer.start();
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.luck.picture.lib.listener.OnAlbumItemClickListener
    public void onItemClick(int i, boolean z, long j, String str, List<LocalMedia> list) {
        this.mAdapter.setShowCamera(this.config.isCamera && z);
        this.mTvPictureTitle.setText(str);
        long j2 = ValueOf.toLong(this.mTvPictureTitle.getTag(C3201R.C3205id.view_tag));
        this.mTvPictureTitle.setTag(C3201R.C3205id.view_count_tag, Integer.valueOf(this.folderWindow.getFolder(i) != null ? this.folderWindow.getFolder(i).getImageNum() : 0));
        if (!this.config.isPageStrategy) {
            this.mAdapter.bindData(list);
            this.mRecyclerView.smoothScrollToPosition(0);
        } else if (j2 != j) {
            setLastCacheFolderData();
            if (!isCurrentCacheFolderData(i)) {
                this.mPage = 1;
                showPleaseDialog();
                LocalMediaPageLoader.getInstance(getContext(), this.config).loadPageMediaData(j, this.mPage, new OnQueryDataResultListener() { // from class: com.luck.picture.lib.-$$Lambda$PictureSelectorActivity$yexUFZ8EwI0zzOQa5qXVJw9Rrek
                    @Override // com.luck.picture.lib.listener.OnQueryDataResultListener
                    public final void onComplete(List list2, int i2, boolean z2) {
                        PictureSelectorActivity.this.lambda$onItemClick$7$PictureSelectorActivity(list2, i2, z2);
                    }
                });
            }
        }
        this.mTvPictureTitle.setTag(C3201R.C3205id.view_tag, Long.valueOf(j));
        this.folderWindow.dismiss();
    }

    public /* synthetic */ void lambda$onItemClick$7$PictureSelectorActivity(List list, int i, boolean z) {
        this.isHasMore = z;
        if (!isFinishing()) {
            if (list.size() == 0) {
                this.mAdapter.clear();
            }
            this.mAdapter.bindData(list);
            this.mRecyclerView.onScrolled(0, 0);
            this.mRecyclerView.smoothScrollToPosition(0);
            dismissDialog();
        }
    }

    private void setLastCacheFolderData() {
        LocalMediaFolder folder = this.folderWindow.getFolder(ValueOf.toInt(this.mTvPictureTitle.getTag(C3201R.C3205id.view_index_tag)));
        folder.setData(this.mAdapter.getData());
        folder.setCurrentDataPage(this.mPage);
        folder.setHasMore(this.isHasMore);
    }

    private boolean isCurrentCacheFolderData(int i) {
        this.mTvPictureTitle.setTag(C3201R.C3205id.view_index_tag, Integer.valueOf(i));
        LocalMediaFolder folder = this.folderWindow.getFolder(i);
        if (folder == null || folder.getData() == null || folder.getData().size() <= 0) {
            return false;
        }
        this.mAdapter.bindData(folder.getData());
        this.mPage = folder.getCurrentDataPage();
        this.isHasMore = folder.isHasMore();
        this.mRecyclerView.smoothScrollToPosition(0);
        return true;
    }

    @Override // com.luck.picture.lib.listener.OnPhotoSelectChangedListener
    public void onTakePhoto() {
        if (!PermissionChecker.checkSelfPermission(this, Permission.CAMERA)) {
            PermissionChecker.requestPermissions(this, new String[]{Permission.CAMERA}, 2);
        } else if (!PermissionChecker.checkSelfPermission(this, Permission.READ_EXTERNAL_STORAGE) || !PermissionChecker.checkSelfPermission(this, Permission.WRITE_EXTERNAL_STORAGE)) {
            PermissionChecker.requestPermissions(this, new String[]{Permission.READ_EXTERNAL_STORAGE, Permission.WRITE_EXTERNAL_STORAGE}, 5);
        } else {
            startCamera();
        }
    }

    @Override // com.luck.picture.lib.listener.OnPhotoSelectChangedListener
    public void onChange(List<LocalMedia> list) {
        changeImageNumber(list);
    }

    public void onPictureClick(LocalMedia localMedia, int i) {
        PictureSelectionConfig pictureSelectionConfig = this.config;
        if (pictureSelectionConfig.selectionMode != 1 || !pictureSelectionConfig.isSingleDirectReturn) {
            startPreview(this.mAdapter.getData(), i);
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(localMedia);
        if (!this.config.enableCrop || !PictureMimeType.isHasImage(localMedia.getMimeType()) || this.config.isCheckOriginalImage) {
            handlerResult(arrayList);
            return;
        }
        this.mAdapter.bindSelectData(arrayList);
        startCrop(localMedia.getPath(), localMedia.getMimeType());
    }

    public void startPreview(List<LocalMedia> list, int i) {
        int i2;
        LocalMedia localMedia = list.get(i);
        String mimeType = localMedia.getMimeType();
        Bundle bundle = new Bundle();
        ArrayList arrayList = new ArrayList();
        if (PictureMimeType.isHasVideo(mimeType)) {
            PictureSelectionConfig pictureSelectionConfig = this.config;
            if (pictureSelectionConfig.selectionMode != 1 || pictureSelectionConfig.enPreviewVideo) {
                OnVideoSelectedPlayCallback onVideoSelectedPlayCallback = PictureSelectionConfig.customVideoPlayCallback;
                if (onVideoSelectedPlayCallback != null) {
                    onVideoSelectedPlayCallback.startPlayVideo(localMedia);
                    return;
                }
                bundle.putParcelable(PictureConfig.EXTRA_MEDIA_KEY, localMedia);
                JumpUtils.startPictureVideoPlayActivity(getContext(), bundle, 166);
                return;
            }
            arrayList.add(localMedia);
            onResult(arrayList);
        } else if (!PictureMimeType.isHasAudio(mimeType)) {
            OnCustomImagePreviewCallback onCustomImagePreviewCallback = PictureSelectionConfig.onCustomImagePreviewCallback;
            if (onCustomImagePreviewCallback != null) {
                onCustomImagePreviewCallback.onCustomPreviewCallback(getContext(), list, i);
                return;
            }
            List<LocalMedia> selectedData = this.mAdapter.getSelectedData();
            ImagesObservable.getInstance().savePreviewMediaData(new ArrayList(list));
            bundle.putParcelableArrayList(PictureConfig.EXTRA_SELECT_LIST, (ArrayList) selectedData);
            bundle.putInt("position", i);
            bundle.putBoolean(PictureConfig.EXTRA_CHANGE_ORIGINAL, this.config.isCheckOriginalImage);
            bundle.putBoolean(PictureConfig.EXTRA_SHOW_CAMERA, this.mAdapter.isShowCamera());
            bundle.putLong(PictureConfig.EXTRA_BUCKET_ID, ValueOf.toLong(this.mTvPictureTitle.getTag(C3201R.C3205id.view_tag)));
            bundle.putInt(PictureConfig.EXTRA_PAGE, this.mPage);
            bundle.putParcelable(PictureConfig.EXTRA_CONFIG, this.config);
            bundle.putInt("count", ValueOf.toInt(this.mTvPictureTitle.getTag(C3201R.C3205id.view_count_tag)));
            bundle.putString(PictureConfig.EXTRA_IS_CURRENT_DIRECTORY, this.mTvPictureTitle.getText().toString());
            Context context = getContext();
            PictureSelectionConfig pictureSelectionConfig2 = this.config;
            JumpUtils.startPicturePreviewActivity(context, pictureSelectionConfig2.isWeChatStyle, bundle, pictureSelectionConfig2.selectionMode == 1 ? 69 : UCrop.REQUEST_MULTI_CROP);
            PictureWindowAnimationStyle pictureWindowAnimationStyle = this.config.windowAnimationStyle;
            if (pictureWindowAnimationStyle == null || (i2 = pictureWindowAnimationStyle.activityPreviewEnterAnimation) == 0) {
                i2 = C3201R.C3202anim.picture_anim_enter;
            }
            overridePendingTransition(i2, C3201R.C3202anim.picture_anim_fade_in);
        } else if (this.config.selectionMode == 1) {
            arrayList.add(localMedia);
            onResult(arrayList);
        } else {
            AudioDialog(localMedia.getPath());
        }
    }

    protected void changeImageNumber(List<LocalMedia> list) {
        if (list.size() != 0) {
            this.mTvPictureOk.setEnabled(true);
            this.mTvPictureOk.setSelected(true);
            this.mTvPicturePreview.setEnabled(true);
            this.mTvPicturePreview.setSelected(true);
            PictureParameterStyle pictureParameterStyle = this.config.style;
            if (pictureParameterStyle != null) {
                int i = pictureParameterStyle.pictureCompleteTextColor;
                if (i != 0) {
                    this.mTvPictureOk.setTextColor(i);
                }
                int i2 = this.config.style.picturePreviewTextColor;
                if (i2 != 0) {
                    this.mTvPicturePreview.setTextColor(i2);
                }
            }
            PictureParameterStyle pictureParameterStyle2 = this.config.style;
            if (pictureParameterStyle2 == null || TextUtils.isEmpty(pictureParameterStyle2.picturePreviewText)) {
                this.mTvPicturePreview.setText(getString(C3201R.string.picture_preview_num, new Object[]{Integer.valueOf(list.size())}));
            } else {
                this.mTvPicturePreview.setText(this.config.style.picturePreviewText);
            }
            if (this.numComplete) {
                initCompleteText(list.size());
                return;
            }
            if (!this.isStartAnimation) {
                this.mTvPictureImgNum.startAnimation(this.animation);
            }
            this.mTvPictureImgNum.setVisibility(0);
            this.mTvPictureImgNum.setText(String.valueOf(list.size()));
            PictureParameterStyle pictureParameterStyle3 = this.config.style;
            if (pictureParameterStyle3 == null || TextUtils.isEmpty(pictureParameterStyle3.pictureCompleteText)) {
                this.mTvPictureOk.setText(getString(C3201R.string.picture_completed));
            } else {
                this.mTvPictureOk.setText(this.config.style.pictureCompleteText);
            }
            this.isStartAnimation = false;
            return;
        }
        this.mTvPictureOk.setEnabled(this.config.returnEmpty);
        this.mTvPictureOk.setSelected(false);
        this.mTvPicturePreview.setEnabled(false);
        this.mTvPicturePreview.setSelected(false);
        PictureParameterStyle pictureParameterStyle4 = this.config.style;
        if (pictureParameterStyle4 != null) {
            int i3 = pictureParameterStyle4.pictureUnCompleteTextColor;
            if (i3 != 0) {
                this.mTvPictureOk.setTextColor(i3);
            }
            int i4 = this.config.style.pictureUnPreviewTextColor;
            if (i4 != 0) {
                this.mTvPicturePreview.setTextColor(i4);
            }
        }
        PictureParameterStyle pictureParameterStyle5 = this.config.style;
        if (pictureParameterStyle5 == null || TextUtils.isEmpty(pictureParameterStyle5.pictureUnPreviewText)) {
            this.mTvPicturePreview.setText(getString(C3201R.string.picture_preview));
        } else {
            this.mTvPicturePreview.setText(this.config.style.pictureUnPreviewText);
        }
        if (this.numComplete) {
            initCompleteText(list.size());
            return;
        }
        this.mTvPictureImgNum.setVisibility(4);
        PictureParameterStyle pictureParameterStyle6 = this.config.style;
        if (pictureParameterStyle6 == null || TextUtils.isEmpty(pictureParameterStyle6.pictureUnCompleteText)) {
            this.mTvPictureOk.setText(getString(C3201R.string.picture_please_select));
        } else {
            this.mTvPictureOk.setText(this.config.style.pictureUnCompleteText);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        Throwable th;
        ArrayList parcelableArrayListExtra;
        super.onActivityResult(i, i2, intent);
        if (i2 == -1) {
            if (i == 69) {
                singleCropHandleResult(intent);
            } else if (i != 166) {
                if (i == 609) {
                    multiCropHandleResult(intent);
                } else if (i == 909) {
                    dispatchHandleCamera(intent);
                }
            } else if (intent != null && (parcelableArrayListExtra = intent.getParcelableArrayListExtra(PictureConfig.EXTRA_SELECT_LIST)) != null && parcelableArrayListExtra.size() > 0) {
                onResult(parcelableArrayListExtra);
            }
        } else if (i2 == 0) {
            previewCallback(intent);
        } else if (i2 == 96 && intent != null && (th = (Throwable) intent.getSerializableExtra(UCrop.EXTRA_ERROR)) != null) {
            ToastUtils.m1314s(getContext(), th.getMessage());
        }
    }

    private void previewCallback(Intent intent) {
        if (intent != null) {
            PictureSelectionConfig pictureSelectionConfig = this.config;
            if (pictureSelectionConfig.isOriginalControl) {
                pictureSelectionConfig.isCheckOriginalImage = intent.getBooleanExtra(PictureConfig.EXTRA_CHANGE_ORIGINAL, pictureSelectionConfig.isCheckOriginalImage);
                this.mCbOriginal.setChecked(this.config.isCheckOriginalImage);
            }
            ArrayList parcelableArrayListExtra = intent.getParcelableArrayListExtra(PictureConfig.EXTRA_SELECT_LIST);
            if (this.mAdapter != null && parcelableArrayListExtra != null) {
                char c = 0;
                if (intent.getBooleanExtra(PictureConfig.EXTRA_COMPLETE_SELECTED, false)) {
                    onChangeData(parcelableArrayListExtra);
                    if (this.config.isWithVideoImage) {
                        int size = parcelableArrayListExtra.size();
                        int i = 0;
                        while (true) {
                            if (i >= size) {
                                break;
                            } else if (PictureMimeType.isHasImage(parcelableArrayListExtra.get(i).getMimeType())) {
                                c = 1;
                                break;
                            } else {
                                i++;
                            }
                        }
                        if (c > 0) {
                            PictureSelectionConfig pictureSelectionConfig2 = this.config;
                            if (pictureSelectionConfig2.isCompress && !pictureSelectionConfig2.isCheckOriginalImage) {
                                compressImage(parcelableArrayListExtra);
                            }
                        }
                        onResult(parcelableArrayListExtra);
                    } else {
                        String mimeType = parcelableArrayListExtra.size() > 0 ? parcelableArrayListExtra.get(0).getMimeType() : "";
                        if (!this.config.isCompress || !PictureMimeType.isHasImage(mimeType) || this.config.isCheckOriginalImage) {
                            onResult(parcelableArrayListExtra);
                        } else {
                            compressImage(parcelableArrayListExtra);
                        }
                    }
                } else {
                    this.isStartAnimation = true;
                }
                this.mAdapter.bindSelectData(parcelableArrayListExtra);
                this.mAdapter.notifyDataSetChanged();
            }
        }
    }

    private void singleDirectReturnCameraHandleResult(String str) {
        boolean isHasImage = PictureMimeType.isHasImage(str);
        PictureSelectionConfig pictureSelectionConfig = this.config;
        if (pictureSelectionConfig.enableCrop && isHasImage) {
            String str2 = pictureSelectionConfig.cameraPath;
            pictureSelectionConfig.originalPath = str2;
            startCrop(str2, str);
        } else if (!this.config.isCompress || !isHasImage) {
            onResult(this.mAdapter.getSelectedData());
        } else {
            compressImage(this.mAdapter.getSelectedData());
        }
    }

    private void dispatchHandleCamera(final Intent intent) {
        PictureSelectionConfig pictureSelectionConfig = intent != null ? (PictureSelectionConfig) intent.getParcelableExtra(PictureConfig.EXTRA_CONFIG) : null;
        if (pictureSelectionConfig != null) {
            this.config = pictureSelectionConfig;
        }
        final boolean z = this.config.chooseMode == PictureMimeType.ofAudio();
        PictureSelectionConfig pictureSelectionConfig2 = this.config;
        pictureSelectionConfig2.cameraPath = z ? getAudioPath(intent) : pictureSelectionConfig2.cameraPath;
        if (!TextUtils.isEmpty(this.config.cameraPath)) {
            showPleaseDialog();
            PictureThreadUtils.executeByIo(new PictureThreadUtils.SimpleTask<LocalMedia>() { // from class: com.luck.picture.lib.PictureSelectorActivity.5
                @Override // com.luck.picture.lib.thread.PictureThreadUtils.Task
                public LocalMedia doInBackground() {
                    LocalMedia localMedia = new LocalMedia();
                    String str = z ? "audio/mpeg" : "";
                    int[] iArr = new int[2];
                    long j = 0;
                    if (!z) {
                        if (PictureMimeType.isContent(PictureSelectorActivity.this.config.cameraPath)) {
                            String path = PictureFileUtils.getPath(PictureSelectorActivity.this.getContext(), Uri.parse(PictureSelectorActivity.this.config.cameraPath));
                            if (!TextUtils.isEmpty(path)) {
                                File file = new File(path);
                                str = PictureMimeType.getMimeType(PictureSelectorActivity.this.config.cameraMimeType);
                                localMedia.setSize(file.length());
                            }
                            if (PictureMimeType.isHasImage(str)) {
                                iArr = MediaUtils.getImageSizeForUrlToAndroidQ(PictureSelectorActivity.this.getContext(), PictureSelectorActivity.this.config.cameraPath);
                            } else if (PictureMimeType.isHasVideo(str)) {
                                iArr = MediaUtils.getVideoSizeForUri(PictureSelectorActivity.this.getContext(), Uri.parse(PictureSelectorActivity.this.config.cameraPath));
                                j = MediaUtils.extractDuration(PictureSelectorActivity.this.getContext(), SdkVersionUtils.checkedAndroid_Q(), PictureSelectorActivity.this.config.cameraPath);
                            }
                            int lastIndexOf = PictureSelectorActivity.this.config.cameraPath.lastIndexOf("/") + 1;
                            localMedia.setId(lastIndexOf > 0 ? ValueOf.toLong(PictureSelectorActivity.this.config.cameraPath.substring(lastIndexOf)) : -1L);
                            localMedia.setRealPath(path);
                            Intent intent2 = intent;
                            localMedia.setAndroidQToPath(intent2 != null ? intent2.getStringExtra(PictureConfig.EXTRA_MEDIA_PATH) : null);
                        } else {
                            File file2 = new File(PictureSelectorActivity.this.config.cameraPath);
                            String mimeType = PictureMimeType.getMimeType(PictureSelectorActivity.this.config.cameraMimeType);
                            localMedia.setSize(file2.length());
                            if (PictureMimeType.isHasImage(mimeType)) {
                                BitmapUtils.rotateImage(PictureFileUtils.readPictureDegree(PictureSelectorActivity.this.getContext(), PictureSelectorActivity.this.config.cameraPath), PictureSelectorActivity.this.config.cameraPath);
                                iArr = MediaUtils.getImageSizeForUrl(PictureSelectorActivity.this.config.cameraPath);
                            } else if (PictureMimeType.isHasVideo(mimeType)) {
                                iArr = MediaUtils.getVideoSizeForUrl(PictureSelectorActivity.this.config.cameraPath);
                                j = MediaUtils.extractDuration(PictureSelectorActivity.this.getContext(), SdkVersionUtils.checkedAndroid_Q(), PictureSelectorActivity.this.config.cameraPath);
                            }
                            localMedia.setId(System.currentTimeMillis());
                            str = mimeType;
                        }
                        localMedia.setPath(PictureSelectorActivity.this.config.cameraPath);
                        localMedia.setDuration(j);
                        localMedia.setMimeType(str);
                        localMedia.setWidth(iArr[0]);
                        localMedia.setHeight(iArr[1]);
                        if (!SdkVersionUtils.checkedAndroid_Q() || !PictureMimeType.isHasVideo(localMedia.getMimeType())) {
                            localMedia.setParentFolderName("Camera");
                        } else {
                            localMedia.setParentFolderName(Environment.DIRECTORY_MOVIES);
                        }
                        localMedia.setChooseModel(PictureSelectorActivity.this.config.chooseMode);
                        localMedia.setBucketId(MediaUtils.getCameraFirstBucketId(PictureSelectorActivity.this.getContext()));
                        Context context = PictureSelectorActivity.this.getContext();
                        PictureSelectionConfig pictureSelectionConfig3 = PictureSelectorActivity.this.config;
                        MediaUtils.setOrientationSynchronous(context, localMedia, pictureSelectionConfig3.isAndroidQChangeWH, pictureSelectionConfig3.isAndroidQChangeVideoWH);
                    }
                    return localMedia;
                }

                public void onSuccess(LocalMedia localMedia) {
                    int dCIMLastImageId;
                    PictureSelectorActivity.this.dismissDialog();
                    if (!SdkVersionUtils.checkedAndroid_Q()) {
                        PictureSelectorActivity pictureSelectorActivity = PictureSelectorActivity.this;
                        PictureSelectionConfig pictureSelectionConfig3 = pictureSelectorActivity.config;
                        if (pictureSelectionConfig3.isFallbackVersion3) {
                            new PictureMediaScannerConnection(pictureSelectorActivity.getContext(), PictureSelectorActivity.this.config.cameraPath);
                        } else {
                            pictureSelectorActivity.sendBroadcast(new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE", Uri.fromFile(new File(pictureSelectionConfig3.cameraPath))));
                        }
                    }
                    PictureSelectorActivity.this.notifyAdapterData(localMedia);
                    if (!SdkVersionUtils.checkedAndroid_Q() && PictureMimeType.isHasImage(localMedia.getMimeType()) && (dCIMLastImageId = MediaUtils.getDCIMLastImageId(PictureSelectorActivity.this.getContext())) != -1) {
                        MediaUtils.removeMedia(PictureSelectorActivity.this.getContext(), dCIMLastImageId);
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyAdapterData(LocalMedia localMedia) {
        if (this.mAdapter != null) {
            if (!isAddSameImp(this.folderWindow.getFolder(0) != null ? this.folderWindow.getFolder(0).getImageNum() : 0)) {
                this.mAdapter.getData().add(0, localMedia);
                this.mOpenCameraCount++;
            }
            if (checkVideoLegitimacy(localMedia)) {
                if (this.config.selectionMode == 1) {
                    dispatchHandleSingle(localMedia);
                } else {
                    dispatchHandleMultiple(localMedia);
                }
            }
            this.mAdapter.notifyItemInserted(this.config.isCamera ? 1 : 0);
            PictureImageGridAdapter pictureImageGridAdapter = this.mAdapter;
            pictureImageGridAdapter.notifyItemRangeChanged(this.config.isCamera ? 1 : 0, pictureImageGridAdapter.getSize());
            if (this.config.isPageStrategy) {
                manualSaveFolderForPageModel(localMedia);
            } else {
                manualSaveFolder(localMedia);
            }
            this.mTvEmpty.setVisibility((this.mAdapter.getSize() > 0 || this.config.isSingleDirectReturn) ? 8 : 0);
            if (this.folderWindow.getFolder(0) != null) {
                this.mTvPictureTitle.setTag(C3201R.C3205id.view_count_tag, Integer.valueOf(this.folderWindow.getFolder(0).getImageNum()));
            }
            this.allFolderSize = 0;
        }
    }

    private void dispatchHandleMultiple(LocalMedia localMedia) {
        int i;
        List<LocalMedia> selectedData = this.mAdapter.getSelectedData();
        int size = selectedData.size();
        String mimeType = size > 0 ? selectedData.get(0).getMimeType() : "";
        boolean isMimeTypeSame = PictureMimeType.isMimeTypeSame(mimeType, localMedia.getMimeType());
        if (this.config.isWithVideoImage) {
            int i2 = 0;
            for (int i3 = 0; i3 < size; i3++) {
                if (PictureMimeType.isHasVideo(selectedData.get(i3).getMimeType())) {
                    i2++;
                }
            }
            if (PictureMimeType.isHasVideo(localMedia.getMimeType())) {
                if (this.config.maxVideoSelectNum <= 0) {
                    showPromptDialog(getString(C3201R.string.picture_rule));
                    return;
                }
                int size2 = selectedData.size();
                PictureSelectionConfig pictureSelectionConfig = this.config;
                int i4 = pictureSelectionConfig.maxSelectNum;
                if (size2 >= i4) {
                    showPromptDialog(getString(C3201R.string.picture_message_max_num, new Object[]{Integer.valueOf(i4)}));
                } else if (i2 < pictureSelectionConfig.maxVideoSelectNum) {
                    selectedData.add(0, localMedia);
                    this.mAdapter.bindSelectData(selectedData);
                } else {
                    showPromptDialog(StringUtils.getMsg(getContext(), localMedia.getMimeType(), this.config.maxVideoSelectNum));
                }
            } else if (selectedData.size() < this.config.maxSelectNum) {
                selectedData.add(0, localMedia);
                this.mAdapter.bindSelectData(selectedData);
            } else {
                showPromptDialog(StringUtils.getMsg(getContext(), localMedia.getMimeType(), this.config.maxSelectNum));
            }
        } else if (!PictureMimeType.isHasVideo(mimeType) || (i = this.config.maxVideoSelectNum) <= 0) {
            if (size >= this.config.maxSelectNum) {
                showPromptDialog(StringUtils.getMsg(getContext(), mimeType, this.config.maxSelectNum));
            } else if (isMimeTypeSame || size == 0) {
                selectedData.add(0, localMedia);
                this.mAdapter.bindSelectData(selectedData);
            }
        } else if (size >= i) {
            showPromptDialog(StringUtils.getMsg(getContext(), mimeType, this.config.maxVideoSelectNum));
        } else if ((isMimeTypeSame || size == 0) && selectedData.size() < this.config.maxVideoSelectNum) {
            selectedData.add(0, localMedia);
            this.mAdapter.bindSelectData(selectedData);
        }
    }

    private void dispatchHandleSingle(LocalMedia localMedia) {
        if (this.config.isSingleDirectReturn) {
            List<LocalMedia> selectedData = this.mAdapter.getSelectedData();
            selectedData.add(localMedia);
            this.mAdapter.bindSelectData(selectedData);
            singleDirectReturnCameraHandleResult(localMedia.getMimeType());
            return;
        }
        List<LocalMedia> selectedData2 = this.mAdapter.getSelectedData();
        if (PictureMimeType.isMimeTypeSame(selectedData2.size() > 0 ? selectedData2.get(0).getMimeType() : "", localMedia.getMimeType()) || selectedData2.size() == 0) {
            singleRadioMediaImage();
            selectedData2.add(localMedia);
            this.mAdapter.bindSelectData(selectedData2);
        }
    }

    private boolean checkVideoLegitimacy(LocalMedia localMedia) {
        if (PictureMimeType.isHasVideo(localMedia.getMimeType())) {
            PictureSelectionConfig pictureSelectionConfig = this.config;
            if (pictureSelectionConfig.videoMinSecond <= 0 || pictureSelectionConfig.videoMaxSecond <= 0) {
                PictureSelectionConfig pictureSelectionConfig2 = this.config;
                if (pictureSelectionConfig2.videoMinSecond > 0) {
                    long duration = localMedia.getDuration();
                    int i = this.config.videoMinSecond;
                    if (duration < i) {
                        showPromptDialog(getString(C3201R.string.picture_choose_min_seconds, new Object[]{Integer.valueOf(i / 1000)}));
                        return false;
                    }
                } else if (pictureSelectionConfig2.videoMaxSecond > 0) {
                    long duration2 = localMedia.getDuration();
                    int i2 = this.config.videoMaxSecond;
                    if (duration2 > i2) {
                        showPromptDialog(getString(C3201R.string.picture_choose_max_seconds, new Object[]{Integer.valueOf(i2 / 1000)}));
                        return false;
                    }
                }
            } else if (localMedia.getDuration() < this.config.videoMinSecond || localMedia.getDuration() > this.config.videoMaxSecond) {
                showPromptDialog(getString(C3201R.string.picture_choose_limit_seconds, new Object[]{Integer.valueOf(this.config.videoMinSecond / 1000), Integer.valueOf(this.config.videoMaxSecond / 1000)}));
                return false;
            }
        }
        return true;
    }

    private void singleCropHandleResult(Intent intent) {
        Uri output;
        if (intent != null && (output = UCrop.getOutput(intent)) != null) {
            ArrayList arrayList = new ArrayList();
            String path = output.getPath();
            if (this.mAdapter != null) {
                ArrayList parcelableArrayListExtra = intent.getParcelableArrayListExtra(PictureConfig.EXTRA_SELECT_LIST);
                if (parcelableArrayListExtra != null) {
                    this.mAdapter.bindSelectData(parcelableArrayListExtra);
                    this.mAdapter.notifyDataSetChanged();
                }
                List<LocalMedia> selectedData = this.mAdapter.getSelectedData();
                LocalMedia localMedia = null;
                LocalMedia localMedia2 = (selectedData == null || selectedData.size() <= 0) ? null : selectedData.get(0);
                long j = 0;
                if (localMedia2 != null) {
                    this.config.originalPath = localMedia2.getPath();
                    localMedia2.setCutPath(path);
                    localMedia2.setChooseModel(this.config.chooseMode);
                    boolean z = !TextUtils.isEmpty(path);
                    if (!SdkVersionUtils.checkedAndroid_Q() || !PictureMimeType.isContent(localMedia2.getPath())) {
                        if (z) {
                            j = new File(path).length();
                        }
                        localMedia2.setSize(j);
                    } else {
                        if (z) {
                            localMedia2.setSize(new File(path).length());
                        } else {
                            if (!TextUtils.isEmpty(localMedia2.getRealPath())) {
                                j = new File(localMedia2.getRealPath()).length();
                            }
                            localMedia2.setSize(j);
                        }
                        localMedia2.setAndroidQToPath(path);
                    }
                    localMedia2.setCut(z);
                    arrayList.add(localMedia2);
                    handlerResult(arrayList);
                    return;
                }
                if (parcelableArrayListExtra != null && parcelableArrayListExtra.size() > 0) {
                    localMedia = (LocalMedia) parcelableArrayListExtra.get(0);
                }
                if (localMedia != null) {
                    this.config.originalPath = localMedia.getPath();
                    localMedia.setCutPath(path);
                    localMedia.setChooseModel(this.config.chooseMode);
                    boolean z2 = !TextUtils.isEmpty(path);
                    if (!SdkVersionUtils.checkedAndroid_Q() || !PictureMimeType.isContent(localMedia.getPath())) {
                        if (z2) {
                            j = new File(path).length();
                        }
                        localMedia.setSize(j);
                    } else {
                        if (z2) {
                            localMedia.setSize(new File(path).length());
                        } else {
                            if (!TextUtils.isEmpty(localMedia.getRealPath())) {
                                j = new File(localMedia.getRealPath()).length();
                            }
                            localMedia.setSize(j);
                        }
                        localMedia.setAndroidQToPath(path);
                    }
                    localMedia.setCut(z2);
                    arrayList.add(localMedia);
                    handlerResult(arrayList);
                }
            }
        }
    }

    protected void multiCropHandleResult(Intent intent) {
        List<CutInfo> multipleOutput;
        if (intent != null && (multipleOutput = UCrop.getMultipleOutput(intent)) != null && multipleOutput.size() != 0) {
            int size = multipleOutput.size();
            boolean checkedAndroid_Q = SdkVersionUtils.checkedAndroid_Q();
            ArrayList parcelableArrayListExtra = intent.getParcelableArrayListExtra(PictureConfig.EXTRA_SELECT_LIST);
            if (parcelableArrayListExtra != null) {
                this.mAdapter.bindSelectData(parcelableArrayListExtra);
                this.mAdapter.notifyDataSetChanged();
            }
            PictureImageGridAdapter pictureImageGridAdapter = this.mAdapter;
            int i = 0;
            if ((pictureImageGridAdapter != null ? pictureImageGridAdapter.getSelectedData().size() : 0) == size) {
                List<LocalMedia> selectedData = this.mAdapter.getSelectedData();
                while (i < size) {
                    CutInfo cutInfo = multipleOutput.get(i);
                    LocalMedia localMedia = selectedData.get(i);
                    localMedia.setCut(!TextUtils.isEmpty(cutInfo.getCutPath()));
                    localMedia.setPath(cutInfo.getPath());
                    localMedia.setMimeType(cutInfo.getMimeType());
                    localMedia.setCutPath(cutInfo.getCutPath());
                    localMedia.setWidth(cutInfo.getImageWidth());
                    localMedia.setHeight(cutInfo.getImageHeight());
                    localMedia.setAndroidQToPath(checkedAndroid_Q ? cutInfo.getCutPath() : localMedia.getAndroidQToPath());
                    localMedia.setSize(!TextUtils.isEmpty(cutInfo.getCutPath()) ? new File(cutInfo.getCutPath()).length() : localMedia.getSize());
                    i++;
                }
                handlerResult(selectedData);
                return;
            }
            ArrayList arrayList = new ArrayList();
            while (i < size) {
                CutInfo cutInfo2 = multipleOutput.get(i);
                LocalMedia localMedia2 = new LocalMedia();
                localMedia2.setId(cutInfo2.getId());
                localMedia2.setCut(!TextUtils.isEmpty(cutInfo2.getCutPath()));
                localMedia2.setPath(cutInfo2.getPath());
                localMedia2.setCutPath(cutInfo2.getCutPath());
                localMedia2.setMimeType(cutInfo2.getMimeType());
                localMedia2.setWidth(cutInfo2.getImageWidth());
                localMedia2.setHeight(cutInfo2.getImageHeight());
                localMedia2.setDuration(cutInfo2.getDuration());
                localMedia2.setChooseModel(this.config.chooseMode);
                localMedia2.setAndroidQToPath(checkedAndroid_Q ? cutInfo2.getCutPath() : cutInfo2.getAndroidQToPath());
                if (!TextUtils.isEmpty(cutInfo2.getCutPath())) {
                    localMedia2.setSize(new File(cutInfo2.getCutPath()).length());
                } else if (!SdkVersionUtils.checkedAndroid_Q() || !PictureMimeType.isContent(cutInfo2.getPath())) {
                    localMedia2.setSize(new File(cutInfo2.getPath()).length());
                } else {
                    localMedia2.setSize(!TextUtils.isEmpty(cutInfo2.getRealPath()) ? new File(cutInfo2.getRealPath()).length() : 0L);
                }
                arrayList.add(localMedia2);
                i++;
            }
            handlerResult(arrayList);
        }
    }

    private void singleRadioMediaImage() {
        List<LocalMedia> selectedData = this.mAdapter.getSelectedData();
        if (selectedData != null && selectedData.size() > 0) {
            int position = selectedData.get(0).getPosition();
            selectedData.clear();
            this.mAdapter.notifyItemChanged(position);
        }
    }

    private void manualSaveFolderForPageModel(LocalMedia localMedia) {
        if (localMedia != null) {
            int size = this.folderWindow.getFolderData().size();
            boolean z = false;
            LocalMediaFolder localMediaFolder = size > 0 ? this.folderWindow.getFolderData().get(0) : new LocalMediaFolder();
            if (localMediaFolder != null) {
                int imageNum = localMediaFolder.getImageNum();
                localMediaFolder.setFirstImagePath(localMedia.getPath());
                localMediaFolder.setImageNum(isAddSameImp(imageNum) ? localMediaFolder.getImageNum() : localMediaFolder.getImageNum() + 1);
                if (size == 0) {
                    localMediaFolder.setName(getString(this.config.chooseMode == PictureMimeType.ofAudio() ? C3201R.string.picture_all_audio : C3201R.string.picture_camera_roll));
                    localMediaFolder.setOfAllType(this.config.chooseMode);
                    localMediaFolder.setCameraFolder(true);
                    localMediaFolder.setChecked(true);
                    localMediaFolder.setBucketId(-1L);
                    this.folderWindow.getFolderData().add(0, localMediaFolder);
                    LocalMediaFolder localMediaFolder2 = new LocalMediaFolder();
                    localMediaFolder2.setName(localMedia.getParentFolderName());
                    localMediaFolder2.setImageNum(isAddSameImp(imageNum) ? localMediaFolder2.getImageNum() : localMediaFolder2.getImageNum() + 1);
                    localMediaFolder2.setFirstImagePath(localMedia.getPath());
                    localMediaFolder2.setBucketId(localMedia.getBucketId());
                    this.folderWindow.getFolderData().add(this.folderWindow.getFolderData().size(), localMediaFolder2);
                } else {
                    String str = (!SdkVersionUtils.checkedAndroid_Q() || !PictureMimeType.isHasVideo(localMedia.getMimeType())) ? "Camera" : Environment.DIRECTORY_MOVIES;
                    int i = 0;
                    while (true) {
                        if (i >= size) {
                            break;
                        }
                        LocalMediaFolder localMediaFolder3 = this.folderWindow.getFolderData().get(i);
                        if (TextUtils.isEmpty(localMediaFolder3.getName()) || !localMediaFolder3.getName().startsWith(str)) {
                            i++;
                        } else {
                            localMedia.setBucketId(localMediaFolder3.getBucketId());
                            localMediaFolder3.setFirstImagePath(this.config.cameraPath);
                            localMediaFolder3.setImageNum(isAddSameImp(imageNum) ? localMediaFolder3.getImageNum() : localMediaFolder3.getImageNum() + 1);
                            if (localMediaFolder3.getData() != null && localMediaFolder3.getData().size() > 0) {
                                localMediaFolder3.getData().add(0, localMedia);
                            }
                            z = true;
                        }
                    }
                    if (!z) {
                        LocalMediaFolder localMediaFolder4 = new LocalMediaFolder();
                        localMediaFolder4.setName(localMedia.getParentFolderName());
                        localMediaFolder4.setImageNum(isAddSameImp(imageNum) ? localMediaFolder4.getImageNum() : localMediaFolder4.getImageNum() + 1);
                        localMediaFolder4.setFirstImagePath(localMedia.getPath());
                        localMediaFolder4.setBucketId(localMedia.getBucketId());
                        this.folderWindow.getFolderData().add(localMediaFolder4);
                        sortFolder(this.folderWindow.getFolderData());
                    }
                }
                FolderPopWindow folderPopWindow = this.folderWindow;
                folderPopWindow.bindFolder(folderPopWindow.getFolderData());
            }
        }
    }

    private void manualSaveFolder(LocalMedia localMedia) {
        LocalMediaFolder localMediaFolder;
        try {
            boolean isEmpty = this.folderWindow.isEmpty();
            int imageNum = this.folderWindow.getFolder(0) != null ? this.folderWindow.getFolder(0).getImageNum() : 0;
            if (isEmpty) {
                createNewFolder(this.folderWindow.getFolderData());
                localMediaFolder = this.folderWindow.getFolderData().size() > 0 ? this.folderWindow.getFolderData().get(0) : null;
                if (localMediaFolder == null) {
                    localMediaFolder = new LocalMediaFolder();
                    this.folderWindow.getFolderData().add(0, localMediaFolder);
                }
            } else {
                localMediaFolder = this.folderWindow.getFolderData().get(0);
            }
            localMediaFolder.setFirstImagePath(localMedia.getPath());
            localMediaFolder.setData(this.mAdapter.getData());
            localMediaFolder.setBucketId(-1L);
            localMediaFolder.setImageNum(isAddSameImp(imageNum) ? localMediaFolder.getImageNum() : localMediaFolder.getImageNum() + 1);
            LocalMediaFolder imageFolder = getImageFolder(localMedia.getPath(), localMedia.getRealPath(), this.folderWindow.getFolderData());
            if (imageFolder != null) {
                imageFolder.setImageNum(isAddSameImp(imageNum) ? imageFolder.getImageNum() : imageFolder.getImageNum() + 1);
                if (!isAddSameImp(imageNum)) {
                    imageFolder.getData().add(0, localMedia);
                }
                imageFolder.setBucketId(localMedia.getBucketId());
                imageFolder.setFirstImagePath(this.config.cameraPath);
            }
            this.folderWindow.bindFolder(this.folderWindow.getFolderData());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private boolean isAddSameImp(int i) {
        int i2;
        return i != 0 && (i2 = this.allFolderSize) > 0 && i2 < i;
    }

    private void updateMediaFolder(List<LocalMediaFolder> list, LocalMedia localMedia) {
        File parentFile = new File(localMedia.getRealPath()).getParentFile();
        if (parentFile != null) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                LocalMediaFolder localMediaFolder = list.get(i);
                String name = localMediaFolder.getName();
                if (!TextUtils.isEmpty(name) && name.equals(parentFile.getName())) {
                    localMediaFolder.setFirstImagePath(this.config.cameraPath);
                    localMediaFolder.setImageNum(localMediaFolder.getImageNum() + 1);
                    localMediaFolder.setCheckedNum(1);
                    localMediaFolder.getData().add(0, localMedia);
                    return;
                }
            }
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        OnResultCallbackListener onResultCallbackListener;
        super.onBackPressed();
        if (!(this.config == null || (onResultCallbackListener = PictureSelectionConfig.listener) == null)) {
            onResultCallbackListener.onCancel();
        }
        closeActivity();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.luck.picture.lib.PictureBaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        Handler handler;
        super.onDestroy();
        Animation animation = this.animation;
        if (animation != null) {
            animation.cancel();
            this.animation = null;
        }
        if (this.mediaPlayer != null && (handler = this.mHandler) != null) {
            handler.removeCallbacks(this.mRunnable);
            this.mediaPlayer.release();
            this.mediaPlayer = null;
        }
    }

    @Override // com.luck.picture.lib.listener.OnItemClickListener
    public void onItemClick(View view, int i) {
        if (i == 0) {
            OnCustomCameraInterfaceListener onCustomCameraInterfaceListener = PictureSelectionConfig.onCustomCameraInterfaceListener;
            if (onCustomCameraInterfaceListener != null) {
                onCustomCameraInterfaceListener.onCameraClick(getContext(), this.config, 1);
                this.config.cameraMimeType = PictureMimeType.ofImage();
                return;
            }
            startOpenCamera();
        } else if (i == 1) {
            OnCustomCameraInterfaceListener onCustomCameraInterfaceListener2 = PictureSelectionConfig.onCustomCameraInterfaceListener;
            if (onCustomCameraInterfaceListener2 != null) {
                onCustomCameraInterfaceListener2.onCameraClick(getContext(), this.config, 1);
                this.config.cameraMimeType = PictureMimeType.ofVideo();
                return;
            }
            startOpenCameraVideo();
        }
    }

    @Override // com.luck.picture.lib.PictureBaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity, androidx.core.app.ActivityCompat.OnRequestPermissionsResultCallback
    public void onRequestPermissionsResult(int i, @NonNull String[] strArr, @NonNull int[] iArr) {
        super.onRequestPermissionsResult(i, strArr, iArr);
        if (i != 1) {
            if (i != 2) {
                if (i != 4) {
                    if (i == 5) {
                        if (iArr.length <= 0 || iArr[0] != 0) {
                            showPermissionsDialog(false, getString(C3201R.string.picture_jurisdiction));
                        } else {
                            startCamera();
                        }
                    }
                } else if (iArr.length <= 0 || iArr[0] != 0) {
                    showPermissionsDialog(false, getString(C3201R.string.picture_audio));
                } else {
                    startCustomCamera();
                }
            } else if (iArr.length <= 0 || iArr[0] != 0) {
                showPermissionsDialog(true, getString(C3201R.string.picture_camera));
            } else {
                onTakePhoto();
            }
        } else if (iArr.length <= 0 || iArr[0] != 0) {
            showPermissionsDialog(false, getString(C3201R.string.picture_jurisdiction));
        } else {
            readLocalMedia();
        }
    }

    @Override // com.luck.picture.lib.PictureBaseActivity
    protected void showPermissionsDialog(final boolean z, String str) {
        if (!isFinishing()) {
            final PictureCustomDialog pictureCustomDialog = new PictureCustomDialog(getContext(), C3201R.C3207layout.picture_wind_base_dialog);
            pictureCustomDialog.setCancelable(false);
            pictureCustomDialog.setCanceledOnTouchOutside(false);
            Button button = (Button) pictureCustomDialog.findViewById(C3201R.C3205id.btn_commit);
            button.setText(getString(C3201R.string.picture_go_setting));
            ((TextView) pictureCustomDialog.findViewById(C3201R.C3205id.tvTitle)).setText(getString(C3201R.string.picture_prompt));
            ((TextView) pictureCustomDialog.findViewById(C3201R.C3205id.tv_content)).setText(str);
            ((Button) pictureCustomDialog.findViewById(C3201R.C3205id.btn_cancel)).setOnClickListener(new View.OnClickListener() { // from class: com.luck.picture.lib.-$$Lambda$PictureSelectorActivity$7CQeAVJLlhO5Qn2ja-4sPGgsWrQ
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PictureSelectorActivity.this.lambda$showPermissionsDialog$8$PictureSelectorActivity(pictureCustomDialog, z, view);
                }
            });
            button.setOnClickListener(new View.OnClickListener() { // from class: com.luck.picture.lib.-$$Lambda$PictureSelectorActivity$jMj66EL41hJOfBpwmul_haEvfnc
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PictureSelectorActivity.this.lambda$showPermissionsDialog$9$PictureSelectorActivity(pictureCustomDialog, view);
                }
            });
            pictureCustomDialog.show();
        }
    }

    public /* synthetic */ void lambda$showPermissionsDialog$8$PictureSelectorActivity(PictureCustomDialog pictureCustomDialog, boolean z, View view) {
        if (!isFinishing()) {
            pictureCustomDialog.dismiss();
        }
        if (!z) {
            closeActivity();
        }
    }

    public /* synthetic */ void lambda$showPermissionsDialog$9$PictureSelectorActivity(PictureCustomDialog pictureCustomDialog, View view) {
        if (!isFinishing()) {
            pictureCustomDialog.dismiss();
        }
        PermissionChecker.launchAppDetailsSettings(getContext());
        this.isEnterSetting = true;
    }

    private void showDataNull(String str, int i) {
        if (this.mTvEmpty.getVisibility() == 8 || this.mTvEmpty.getVisibility() == 4) {
            this.mTvEmpty.setCompoundDrawablesRelativeWithIntrinsicBounds(0, i, 0, 0);
            this.mTvEmpty.setText(str);
            this.mTvEmpty.setVisibility(0);
        }
    }

    private void hideDataNull() {
        if (this.mTvEmpty.getVisibility() == 0) {
            this.mTvEmpty.setVisibility(8);
        }
    }
}
