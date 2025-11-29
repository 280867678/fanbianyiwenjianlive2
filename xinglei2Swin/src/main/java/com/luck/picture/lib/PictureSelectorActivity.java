package com.luck.picture.lib;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.View.OnClickListener;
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
import androidx.recyclerview.widget.RecyclerView.Adapter;
import androidx.recyclerview.widget.RecyclerView.ItemAnimator;
import androidx.recyclerview.widget.SimpleItemAnimator;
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
import com.luck.picture.lib.listener.OnRecyclerViewPreloadMoreListener;
import com.luck.picture.lib.listener.OnResultCallbackListener;
import com.luck.picture.lib.model.LocalMediaLoader;
import com.luck.picture.lib.model.LocalMediaPageLoader;
import com.luck.picture.lib.observable.ImagesObservable;
import com.luck.picture.lib.permissions.PermissionChecker;
import com.luck.picture.lib.style.PictureParameterStyle;
import com.luck.picture.lib.style.PictureWindowAnimationStyle;
import com.luck.picture.lib.thread.PictureThreadUtils;
import com.luck.picture.lib.thread.PictureThreadUtils$SimpleTask;
import com.luck.picture.lib.tools.AttrsUtils;
import com.luck.picture.lib.tools.BitmapUtils;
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
import com.yanzhenjie.permission.Permission;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class PictureSelectorActivity extends PictureBaseActivity implements OnClickListener, OnAlbumItemClickListener, OnPhotoSelectChangedListener<LocalMedia>, OnItemClickListener, OnRecyclerViewPreloadMoreListener {
    private static final String TAG = PictureSelectorActivity.class.getSimpleName();
    private int allFolderSize;
    protected Animation animation = null;
    protected PictureCustomDialog audioDialog;
    protected FolderPopWindow folderWindow;
    private long intervalClickTime = 0;
    protected boolean isEnterSetting;
    protected boolean isPlayAudio = false;
    protected boolean isStartAnimation = false;
    protected PictureImageGridAdapter mAdapter;
    protected RelativeLayout mBottomLayout;
    protected CheckBox mCbOriginal;
    protected ImageView mIvArrow;
    protected ImageView mIvPictureLeftBack;
    private int mOpenCameraCount;
    protected RecyclerPreloadView mRecyclerView;
    public Runnable mRunnable = new PictureSelectorActivity$4(this);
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

    protected void onChangeData(List<LocalMedia> list) {
    }

    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle != null) {
            this.allFolderSize = bundle.getInt(PictureConfig.EXTRA_ALL_FOLDER_SIZE);
            this.oldCurrentListSize = bundle.getInt(PictureConfig.EXTRA_OLD_CURRENT_LIST_SIZE, 0);
            this.selectionMedias = PictureSelector.obtainSelectorList(bundle);
            bundle = this.mAdapter;
            if (bundle != null) {
                this.isStartAnimation = true;
                bundle.bindSelectData(this.selectionMedias);
            }
        }
    }

    protected void onResume() {
        super.onResume();
        if (this.isEnterSetting) {
            if (!PermissionChecker.checkSelfPermission(this, Permission.READ_EXTERNAL_STORAGE) || !PermissionChecker.checkSelfPermission(this, Permission.WRITE_EXTERNAL_STORAGE)) {
                showPermissionsDialog(false, getString(R.string.picture_jurisdiction));
            } else if (this.mAdapter.isDataEmpty()) {
                readLocalMedia();
            }
            this.isEnterSetting = false;
        }
        PictureSelectionConfig pictureSelectionConfig = this.config;
        if (pictureSelectionConfig.isOriginalControl) {
            CheckBox checkBox = this.mCbOriginal;
            if (checkBox != null) {
                checkBox.setChecked(pictureSelectionConfig.isCheckOriginalImage);
            }
        }
    }

    public int getResourceId() {
        return R.layout.picture_selector;
    }

    protected void initWidgets() {
        int i;
        CharSequence string;
        super.initWidgets();
        this.container = findViewById(R.id.container);
        this.titleViewBg = findViewById(R.id.titleViewBg);
        this.mIvPictureLeftBack = (ImageView) findViewById(R.id.pictureLeftBack);
        this.mTvPictureTitle = (TextView) findViewById(R.id.picture_title);
        this.mTvPictureRight = (TextView) findViewById(R.id.picture_right);
        this.mTvPictureOk = (TextView) findViewById(R.id.picture_tv_ok);
        this.mCbOriginal = (CheckBox) findViewById(R.id.cb_original);
        this.mIvArrow = (ImageView) findViewById(R.id.ivArrow);
        this.mTvPicturePreview = (TextView) findViewById(R.id.picture_id_preview);
        this.mTvPictureImgNum = (TextView) findViewById(R.id.picture_tvMediaNum);
        this.mRecyclerView = (RecyclerPreloadView) findViewById(R.id.picture_recycler);
        this.mBottomLayout = (RelativeLayout) findViewById(R.id.rl_bottom);
        this.mTvEmpty = (TextView) findViewById(R.id.tv_empty);
        isNumComplete(this.numComplete);
        if (!this.numComplete) {
            this.animation = AnimationUtils.loadAnimation(this, R.anim.picture_anim_modal_in);
        }
        this.mTvPicturePreview.setOnClickListener(this);
        if (this.config.isAutomaticTitleRecyclerTop) {
            this.titleViewBg.setOnClickListener(this);
        }
        TextView textView = this.mTvPicturePreview;
        int i2 = 8;
        int i3 = (this.config.chooseMode == PictureMimeType.ofAudio() || !this.config.enablePreview) ? 8 : 0;
        textView.setVisibility(i3);
        RelativeLayout relativeLayout = this.mBottomLayout;
        PictureSelectionConfig pictureSelectionConfig = this.config;
        if (pictureSelectionConfig.selectionMode != 1 || !pictureSelectionConfig.isSingleDirectReturn) {
            i2 = 0;
        }
        relativeLayout.setVisibility(i2);
        this.mIvPictureLeftBack.setOnClickListener(this);
        this.mTvPictureRight.setOnClickListener(this);
        this.mTvPictureOk.setOnClickListener(this);
        this.mTvPictureImgNum.setOnClickListener(this);
        this.mTvPictureTitle.setOnClickListener(this);
        this.mIvArrow.setOnClickListener(this);
        if (this.config.chooseMode == PictureMimeType.ofAudio()) {
            i = R.string.picture_all_audio;
        } else {
            i = R.string.picture_camera_roll;
        }
        this.mTvPictureTitle.setText(getString(i));
        this.mTvPictureTitle.setTag(R.id.view_tag, Integer.valueOf(-1));
        this.folderWindow = new FolderPopWindow(this, this.config);
        this.folderWindow.setArrowImageView(this.mIvArrow);
        this.folderWindow.setOnAlbumItemClickListener(this);
        this.mRecyclerView.addItemDecoration(new GridSpacingItemDecoration(this.config.imageSpanCount, ScreenUtils.dip2px(this, 2.0f), false));
        this.mRecyclerView.setLayoutManager(new GridLayoutManager(getContext(), this.config.imageSpanCount));
        if (this.config.isPageStrategy) {
            this.mRecyclerView.setReachBottomRow(2);
            this.mRecyclerView.setOnRecyclerViewPreloadListener(this);
        } else {
            this.mRecyclerView.setHasFixedSize(true);
        }
        ItemAnimator itemAnimator = this.mRecyclerView.getItemAnimator();
        if (itemAnimator != null) {
            ((SimpleItemAnimator) itemAnimator).setSupportsChangeAnimations(false);
            this.mRecyclerView.setItemAnimator(null);
        }
        loadAllMediaData();
        textView = this.mTvEmpty;
        if (this.config.chooseMode == PictureMimeType.ofAudio()) {
            string = getString(R.string.picture_audio_empty);
        } else {
            string = getString(R.string.picture_empty);
        }
        textView.setText(string);
        StringUtils.tempTextFont(this.mTvEmpty, this.config.chooseMode);
        this.mAdapter = new PictureImageGridAdapter(getContext(), this.config);
        this.mAdapter.setOnPhotoSelectChangedListener(this);
        i = this.config.animationMode;
        if (i == 1) {
            this.mRecyclerView.setAdapter(new AlphaInAnimationAdapter(this.mAdapter));
        } else if (i != 2) {
            this.mRecyclerView.setAdapter(this.mAdapter);
        } else {
            this.mRecyclerView.setAdapter(new SlideInBottomAnimationAdapter(this.mAdapter));
        }
        if (this.config.isOriginalControl) {
            this.mCbOriginal.setVisibility(0);
            this.mCbOriginal.setChecked(this.config.isCheckOriginalImage);
            this.mCbOriginal.setOnCheckedChangeListener(new -$$Lambda$PictureSelectorActivity$_IdUEJ4d65K5VsPqQbOWuj3r2Jo(this));
        }
    }

    public /* synthetic */ void lambda$initWidgets$0$PictureSelectorActivity(CompoundButton compoundButton, boolean z) {
        this.config.isCheckOriginalImage = z;
    }

    public void onRecyclerViewPreloadMore() {
        loadMoreData();
    }

    private int getPageLimit() {
        if (ValueOf.toInt(this.mTvPictureTitle.getTag(R.id.view_tag)) != -1) {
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
            long toLong = ValueOf.toLong(this.mTvPictureTitle.getTag(R.id.view_tag));
            LocalMediaPageLoader.getInstance(getContext(), this.config).loadPageMediaData(toLong, this.mPage, getPageLimit(), new -$$Lambda$PictureSelectorActivity$pGXWId0a-641n28B0yLL3o_rbYg(this, toLong));
        }
    }

    public /* synthetic */ void lambda$loadMoreData$1$PictureSelectorActivity(long j, List list, int i, boolean z) {
        if (isFinishing() == 0) {
            this.isHasMore = z;
            if (z) {
                hideDataNull();
                j = list.size();
                if (j > null) {
                    int size = this.mAdapter.getSize();
                    this.mAdapter.getData().addAll(list);
                    this.mAdapter.notifyItemRangeChanged(size, this.mAdapter.getItemCount());
                } else {
                    onRecyclerViewPreloadMore();
                }
                if (j < 10) {
                    j = this.mRecyclerView;
                    j.onScrolled(j.getScrollX(), this.mRecyclerView.getScrollY());
                }
            } else if (this.mAdapter.isDataEmpty() != null) {
                showDataNull(getString(j == -1 ? R.string.picture_empty : R.string.picture_data_null), R.drawable.picture_icon_no_data);
            }
        }
    }

    private void loadAllMediaData() {
        String str = Permission.READ_EXTERNAL_STORAGE;
        boolean checkSelfPermission = PermissionChecker.checkSelfPermission(this, str);
        String str2 = Permission.WRITE_EXTERNAL_STORAGE;
        if (checkSelfPermission && PermissionChecker.checkSelfPermission(this, str2)) {
            readLocalMedia();
        } else {
            PermissionChecker.requestPermissions(this, new String[]{str, str2}, 1);
        }
    }

    public void initPictureSelectorStyle() {
        int i;
        PictureParameterStyle pictureParameterStyle;
        PictureSelectionConfig pictureSelectionConfig = this.config;
        PictureParameterStyle pictureParameterStyle2 = pictureSelectionConfig.style;
        if (pictureParameterStyle2 != null) {
            i = pictureParameterStyle2.pictureTitleDownResId;
            if (i != 0) {
                this.mIvArrow.setImageDrawable(ContextCompat.getDrawable(this, i));
            }
            i = this.config.style.pictureTitleTextColor;
            if (i != 0) {
                this.mTvPictureTitle.setTextColor(i);
            }
            i = this.config.style.pictureTitleTextSize;
            if (i != 0) {
                this.mTvPictureTitle.setTextSize((float) i);
            }
            pictureParameterStyle = this.config.style;
            int i2 = pictureParameterStyle.pictureRightDefaultTextColor;
            if (i2 != 0) {
                this.mTvPictureRight.setTextColor(i2);
            } else {
                i = pictureParameterStyle.pictureCancelTextColor;
                if (i != 0) {
                    this.mTvPictureRight.setTextColor(i);
                }
            }
            i = this.config.style.pictureRightTextSize;
            if (i != 0) {
                this.mTvPictureRight.setTextSize((float) i);
            }
            i = this.config.style.pictureLeftBackIcon;
            if (i != 0) {
                this.mIvPictureLeftBack.setImageResource(i);
            }
            i = this.config.style.pictureUnPreviewTextColor;
            if (i != 0) {
                this.mTvPicturePreview.setTextColor(i);
            }
            i = this.config.style.picturePreviewTextSize;
            if (i != 0) {
                this.mTvPicturePreview.setTextSize((float) i);
            }
            i = this.config.style.pictureCheckNumBgStyle;
            if (i != 0) {
                this.mTvPictureImgNum.setBackgroundResource(i);
            }
            i = this.config.style.pictureUnCompleteTextColor;
            if (i != 0) {
                this.mTvPictureOk.setTextColor(i);
            }
            i = this.config.style.pictureCompleteTextSize;
            if (i != 0) {
                this.mTvPictureOk.setTextSize((float) i);
            }
            i = this.config.style.pictureBottomBgColor;
            if (i != 0) {
                this.mBottomLayout.setBackgroundColor(i);
            }
            i = this.config.style.pictureContainerBackgroundColor;
            if (i != 0) {
                this.container.setBackgroundColor(i);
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
            i = pictureSelectionConfig.downResId;
            if (i != 0) {
                this.mIvArrow.setImageDrawable(ContextCompat.getDrawable(this, i));
            }
            i = AttrsUtils.getTypeValueColor(getContext(), R.attr.picture_bottom_bg);
            if (i != 0) {
                this.mBottomLayout.setBackgroundColor(i);
            }
        }
        this.titleViewBg.setBackgroundColor(this.colorPrimary);
        pictureSelectionConfig = this.config;
        if (pictureSelectionConfig.isOriginalControl) {
            pictureParameterStyle = pictureSelectionConfig.style;
            if (pictureParameterStyle != null) {
                i = pictureParameterStyle.pictureOriginalControlStyle;
                if (i != 0) {
                    this.mCbOriginal.setButtonDrawable(i);
                } else {
                    this.mCbOriginal.setButtonDrawable(ContextCompat.getDrawable(this, R.drawable.picture_original_checkbox));
                }
                i = this.config.style.pictureOriginalFontColor;
                if (i != 0) {
                    this.mCbOriginal.setTextColor(i);
                } else {
                    this.mCbOriginal.setTextColor(ContextCompat.getColor(this, R.color.picture_color_53575e));
                }
                i = this.config.style.pictureOriginalTextSize;
                if (i != 0) {
                    this.mCbOriginal.setTextSize((float) i);
                }
            } else {
                this.mCbOriginal.setButtonDrawable(ContextCompat.getDrawable(this, R.drawable.picture_original_checkbox));
                this.mCbOriginal.setTextColor(ContextCompat.getColor(this, R.color.picture_color_53575e));
            }
        }
        this.mAdapter.bindSelectData(this.selectionMedias);
    }

    protected void onSaveInstanceState(Bundle bundle) {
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
            initCompleteText(false);
        }
    }

    protected void initCompleteText(int i) {
        Object obj = this.config.style != null ? 1 : null;
        PictureSelectionConfig pictureSelectionConfig = this.config;
        Object obj2;
        if (pictureSelectionConfig.selectionMode != 1) {
            obj2 = (obj == null || !pictureSelectionConfig.style.isCompleteReplaceNum) ? null : 1;
            if (i <= 0) {
                TextView textView = this.mTvPictureOk;
                if (obj == null || TextUtils.isEmpty(this.config.style.pictureUnCompleteText)) {
                    i = getString(R.string.picture_done_front_num, new Object[]{Integer.valueOf(i), Integer.valueOf(this.config.maxSelectNum)});
                } else {
                    i = this.config.style.pictureUnCompleteText;
                }
                textView.setText(i);
            } else if (obj2 == null || TextUtils.isEmpty(this.config.style.pictureCompleteText)) {
                this.mTvPictureOk.setText(getString(R.string.picture_done_front_num, new Object[]{Integer.valueOf(i), Integer.valueOf(this.config.maxSelectNum)}));
            } else {
                this.mTvPictureOk.setText(String.format(this.config.style.pictureCompleteText, new Object[]{Integer.valueOf(i), Integer.valueOf(this.config.maxSelectNum)}));
            }
        } else if (i <= 0) {
            i = this.mTvPictureOk;
            if (obj == null || TextUtils.isEmpty(pictureSelectionConfig.style.pictureUnCompleteText)) {
                r0 = getString(R.string.picture_please_select);
            } else {
                r0 = this.config.style.pictureUnCompleteText;
            }
            i.setText(r0);
        } else {
            obj2 = (obj == null || !pictureSelectionConfig.style.isCompleteReplaceNum) ? null : 1;
            if (obj2 == null || TextUtils.isEmpty(this.config.style.pictureCompleteText)) {
                i = this.mTvPictureOk;
                if (obj == null || TextUtils.isEmpty(this.config.style.pictureCompleteText)) {
                    r0 = getString(R.string.picture_done);
                } else {
                    r0 = this.config.style.pictureCompleteText;
                }
                i.setText(r0);
                return;
            }
            this.mTvPictureOk.setText(String.format(this.config.style.pictureCompleteText, new Object[]{Integer.valueOf(i), Integer.valueOf(1)}));
        }
    }

    protected void readLocalMedia() {
        showPleaseDialog();
        if (this.config.isPageStrategy) {
            LocalMediaPageLoader.getInstance(getContext(), this.config).loadAllMedia(new -$$Lambda$PictureSelectorActivity$RqBGbPlFwb5_dWuL4flIQS9MZLA());
        } else {
            PictureThreadUtils.executeByIo(new PictureThreadUtils$SimpleTask<List<LocalMediaFolder>>() {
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
        if (isFinishing() == 0) {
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
            this.mTvPictureTitle.setTag(R.id.view_count_tag, Integer.valueOf(folder != null ? folder.getImageNum() : 0));
            this.mTvPictureTitle.setTag(R.id.view_index_tag, Integer.valueOf(0));
            long bucketId = folder != null ? folder.getBucketId() : -1;
            this.mRecyclerView.setEnabledLoadMore(true);
            LocalMediaPageLoader.getInstance(getContext(), this.config).loadPageMediaData(bucketId, this.mPage, new -$$Lambda$PictureSelectorActivity$m1jFH1RwEpgszVh9qeAwJuTMpok());
            return;
        }
        showDataNull(getString(R.string.picture_data_exception), R.drawable.picture_icon_data_error);
        dismissDialog();
    }

    public /* synthetic */ void lambda$initPageModel$3$PictureSelectorActivity(List list, int i, boolean z) {
        if (isFinishing() == 0) {
            dismissDialog();
            if (this.mAdapter != 0) {
                this.isHasMore = true;
                if (z && list.size() == 0) {
                    onRecyclerViewPreloadMore();
                    return;
                }
                boolean size = this.mAdapter.getSize();
                z = list.size();
                this.oldCurrentListSize += size;
                if (z >= size) {
                    if (size > false || size >= z || this.oldCurrentListSize == z) {
                        this.mAdapter.bindData(list);
                    } else if (isLocalMediaSame((LocalMedia) list.get(0)) != 0) {
                        this.mAdapter.bindData(list);
                    } else {
                        this.mAdapter.getData().addAll(list);
                    }
                }
                if (this.mAdapter.isDataEmpty() != null) {
                    showDataNull(getString(R.string.picture_empty), R.drawable.picture_icon_no_data);
                } else {
                    hideDataNull();
                }
            }
        }
    }

    private void synchronousCover() {
        if (this.config.chooseMode == PictureMimeType.ofAll()) {
            PictureThreadUtils.executeByIo(new PictureThreadUtils$SimpleTask<Boolean>() {
                public void onSuccess(Boolean bool) {
                }

                public Boolean doInBackground() {
                    int size = PictureSelectorActivity.this.folderWindow.getFolderData().size();
                    for (int i = 0; i < size; i++) {
                        LocalMediaFolder folder = PictureSelectorActivity.this.folderWindow.getFolder(i);
                        if (folder != null) {
                            folder.setFirstImagePath(LocalMediaPageLoader.getInstance(PictureSelectorActivity.this.getContext(), PictureSelectorActivity.this.config).getFirstCover(folder.getBucketId()));
                        }
                    }
                    return Boolean.valueOf(true);
                }
            });
        }
    }

    private void initStandardModel(List<LocalMediaFolder> list) {
        if (list == null) {
            showDataNull(getString(R.string.picture_data_exception), R.drawable.picture_icon_data_error);
        } else if (list.size() > 0) {
            this.folderWindow.bindFolder(list);
            LocalMediaFolder localMediaFolder = (LocalMediaFolder) list.get(0);
            localMediaFolder.setChecked(true);
            this.mTvPictureTitle.setTag(R.id.view_count_tag, Integer.valueOf(localMediaFolder.getImageNum()));
            Object data = localMediaFolder.getData();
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
                        LocalMedia localMedia = (LocalMedia) this.mAdapter.getData().get(0);
                        localMediaFolder.setFirstImagePath(localMedia.getPath());
                        localMediaFolder.getData().add(0, localMedia);
                        localMediaFolder.setCheckedNum(1);
                        localMediaFolder.setImageNum(localMediaFolder.getImageNum() + 1);
                        updateMediaFolder(this.folderWindow.getFolderData(), localMedia);
                    }
                }
                if (this.mAdapter.isDataEmpty() != null) {
                    showDataNull(getString(R.string.picture_empty), R.drawable.picture_icon_no_data);
                } else {
                    hideDataNull();
                }
            }
        } else {
            showDataNull(getString(R.string.picture_empty), R.drawable.picture_icon_no_data);
        }
        dismissDialog();
    }

    private boolean isLocalMediaSame(LocalMedia localMedia) {
        LocalMedia item = this.mAdapter.getItem(0);
        if (item != null) {
            if (localMedia != null) {
                if (item.getPath().equals(localMedia.getPath())) {
                    return true;
                }
                if (PictureMimeType.isContent(localMedia.getPath()) && PictureMimeType.isContent(item.getPath()) && !TextUtils.isEmpty(localMedia.getPath()) && !TextUtils.isEmpty(item.getPath())) {
                    String str = "/";
                    if (localMedia.getPath().substring(localMedia.getPath().lastIndexOf(str) + 1).equals(item.getPath().substring(item.getPath().lastIndexOf(str) + 1)) != null) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public void startCamera() {
        if (!DoubleUtils.isFastDoubleClick()) {
            OnCustomCameraInterfaceListener onCustomCameraInterfaceListener = PictureSelectionConfig.onCustomCameraInterfaceListener;
            String str = "PhotoItemSelectedDialog";
            PhotoItemSelectedDialog newInstance;
            PictureSelectionConfig pictureSelectionConfig;
            if (onCustomCameraInterfaceListener != null) {
                if (this.config.chooseMode == 0) {
                    newInstance = PhotoItemSelectedDialog.newInstance();
                    newInstance.setOnItemClickListener(this);
                    newInstance.show(getSupportFragmentManager(), str);
                } else {
                    Context context = getContext();
                    PictureSelectionConfig pictureSelectionConfig2 = this.config;
                    onCustomCameraInterfaceListener.onCameraClick(context, pictureSelectionConfig2, pictureSelectionConfig2.chooseMode);
                    pictureSelectionConfig = this.config;
                    pictureSelectionConfig.cameraMimeType = pictureSelectionConfig.chooseMode;
                }
                return;
            }
            pictureSelectionConfig = this.config;
            if (pictureSelectionConfig.isUseCustomCamera) {
                startCustomCamera();
                return;
            }
            int i = pictureSelectionConfig.chooseMode;
            if (i == 0) {
                newInstance = PhotoItemSelectedDialog.newInstance();
                newInstance.setOnItemClickListener(this);
                newInstance.show(getSupportFragmentManager(), str);
            } else if (i == 1) {
                startOpenCamera();
            } else if (i == 2) {
                startOpenCameraVideo();
            } else if (i == 3) {
                startOpenCameraAudio();
            }
        }
    }

    private void startCustomCamera() {
        String str = Permission.RECORD_AUDIO;
        if (PermissionChecker.checkSelfPermission(this, str)) {
            int i;
            startActivityForResult(new Intent(this, PictureCustomCameraActivity.class), 909);
            PictureWindowAnimationStyle pictureWindowAnimationStyle = this.config.windowAnimationStyle;
            if (pictureWindowAnimationStyle != null) {
                i = pictureWindowAnimationStyle.activityEnterAnimation;
                if (i != 0) {
                    overridePendingTransition(i, R.anim.picture_anim_fade_in);
                    return;
                }
            }
            i = R.anim.picture_anim_enter;
            overridePendingTransition(i, R.anim.picture_anim_fade_in);
            return;
        }
        PermissionChecker.requestPermissions(this, new String[]{str}, 4);
    }

    public void onClick(View view) {
        view = view.getId();
        if (view != R.id.pictureLeftBack) {
            if (view != R.id.picture_right) {
                if (view != R.id.picture_title) {
                    if (view != R.id.ivArrow) {
                        if (view == R.id.picture_id_preview) {
                            onPreview();
                            return;
                        }
                        if (view != R.id.picture_tv_ok) {
                            if (view != R.id.picture_tvMediaNum) {
                                if (view == R.id.titleViewBg && this.config.isAutomaticTitleRecyclerTop != null) {
                                    if (SystemClock.uptimeMillis() - this.intervalClickTime >= ((long) 500)) {
                                        this.intervalClickTime = SystemClock.uptimeMillis();
                                    } else if (this.mAdapter.getItemCount() > null) {
                                        this.mRecyclerView.scrollToPosition(0);
                                    }
                                }
                                return;
                            }
                        }
                        onComplete();
                        return;
                    }
                }
                if (this.folderWindow.isShowing() != null) {
                    this.folderWindow.dismiss();
                } else if (this.folderWindow.isEmpty() == null) {
                    this.folderWindow.showAsDropDown(this.titleViewBg);
                    if (this.config.isSingleDirectReturn == null) {
                        this.folderWindow.updateFolderCheckStatus(this.mAdapter.getSelectedData());
                    }
                }
                return;
            }
        }
        view = this.folderWindow;
        if (view == null || view.isShowing() == null) {
            onBackPressed();
        } else {
            this.folderWindow.dismiss();
        }
    }

    private void onPreview() {
        List selectedData = this.mAdapter.getSelectedData();
        Object arrayList = new ArrayList();
        int size = selectedData.size();
        for (int i = 0; i < size; i++) {
            arrayList.add((LocalMedia) selectedData.get(i));
        }
        OnCustomImagePreviewCallback onCustomImagePreviewCallback = PictureSelectionConfig.onCustomImagePreviewCallback;
        if (onCustomImagePreviewCallback != null) {
            onCustomImagePreviewCallback.onCustomPreviewCallback(getContext(), selectedData, 0);
            return;
        }
        int i2;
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
        if (pictureWindowAnimationStyle != null) {
            i2 = pictureWindowAnimationStyle.activityPreviewEnterAnimation;
            if (i2 != 0) {
                overridePendingTransition(i2, R.anim.picture_anim_fade_in);
            }
        }
        i2 = R.anim.picture_anim_enter;
        overridePendingTransition(i2, R.anim.picture_anim_fade_in);
    }

    private void onComplete() {
        int i;
        PictureSelectionConfig pictureSelectionConfig;
        List selectedData = this.mAdapter.getSelectedData();
        int size = selectedData.size();
        LocalMedia localMedia = selectedData.size() > 0 ? (LocalMedia) selectedData.get(0) : null;
        String mimeType = localMedia != null ? localMedia.getMimeType() : "";
        boolean isHasImage = PictureMimeType.isHasImage(mimeType);
        PictureSelectionConfig pictureSelectionConfig2 = this.config;
        int i2;
        if (pictureSelectionConfig2.isWithVideoImage) {
            i2 = 0;
            int i3 = 0;
            for (i = 0; i < size; i++) {
                if (PictureMimeType.isHasVideo(((LocalMedia) selectedData.get(i)).getMimeType())) {
                    i3++;
                } else {
                    i2++;
                }
            }
            pictureSelectionConfig = this.config;
            if (pictureSelectionConfig.selectionMode == 2) {
                i = pictureSelectionConfig.minSelectNum;
                if (i <= 0 || i2 >= i) {
                    i = this.config.minVideoSelectNum;
                    if (i > 0 && i3 < i) {
                        showPromptDialog(getString(R.string.picture_min_video_num, new Object[]{Integer.valueOf(i)}));
                        return;
                    }
                }
                showPromptDialog(getString(R.string.picture_min_img_num, new Object[]{Integer.valueOf(i)}));
                return;
            }
        } else if (pictureSelectionConfig2.selectionMode == 2) {
            if (PictureMimeType.isHasImage(mimeType)) {
                i2 = this.config.minSelectNum;
                if (i2 > 0 && size < i2) {
                    showPromptDialog(getString(R.string.picture_min_img_num, new Object[]{Integer.valueOf(i2)}));
                    return;
                }
            }
            if (PictureMimeType.isHasVideo(mimeType)) {
                i = this.config.minVideoSelectNum;
                if (i > 0 && size < i) {
                    showPromptDialog(getString(R.string.picture_min_video_num, new Object[]{Integer.valueOf(i)}));
                    return;
                }
            }
        }
        pictureSelectionConfig = this.config;
        if (pictureSelectionConfig.returnEmpty && size == 0) {
            if (pictureSelectionConfig.selectionMode == 2) {
                i = pictureSelectionConfig.minSelectNum;
                if (i <= 0 || size >= i) {
                    i = this.config.minVideoSelectNum;
                    if (i > 0 && size < i) {
                        showPromptDialog(getString(R.string.picture_min_video_num, new Object[]{Integer.valueOf(i)}));
                        return;
                    }
                }
                showPromptDialog(getString(R.string.picture_min_img_num, new Object[]{Integer.valueOf(i)}));
                return;
            }
            OnResultCallbackListener onResultCallbackListener = PictureSelectionConfig.listener;
            if (onResultCallbackListener != null) {
                onResultCallbackListener.onResult(selectedData);
            } else {
                setResult(-1, PictureSelector.putIntentResult(selectedData));
            }
            closeActivity();
            return;
        }
        PictureSelectionConfig pictureSelectionConfig3 = this.config;
        if (pictureSelectionConfig3.isCheckOriginalImage) {
            onResult(selectedData);
            return;
        }
        if (pictureSelectionConfig3.chooseMode == PictureMimeType.ofAll() && this.config.isWithVideoImage) {
            bothMimeTypeWith(isHasImage, selectedData);
        } else {
            separateMimeTypeWith(isHasImage, selectedData);
        }
    }

    private void bothMimeTypeWith(boolean z, List<LocalMedia> list) {
        int i = 0;
        LocalMedia localMedia = list.size() > 0 ? (LocalMedia) list.get(0) : null;
        if (localMedia != null) {
            PictureSelectionConfig pictureSelectionConfig = this.config;
            if (pictureSelectionConfig.enableCrop) {
                if (pictureSelectionConfig.selectionMode == 1 && z) {
                    pictureSelectionConfig.originalPath = localMedia.getPath();
                    startCrop(this.config.originalPath, localMedia.getMimeType());
                } else {
                    z = new ArrayList();
                    int size = list.size();
                    int i2 = 0;
                    while (i < size) {
                        LocalMedia localMedia2 = (LocalMedia) list.get(i);
                        if (localMedia2 != null) {
                            if (!TextUtils.isEmpty(localMedia2.getPath())) {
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
                                z.add(cutInfo);
                            }
                        }
                        i++;
                    }
                    if (i2 <= 0) {
                        onResult(list);
                    } else {
                        startCrop(z);
                    }
                }
            } else if (pictureSelectionConfig.isCompress) {
                z = list.size();
                for (boolean z2 = false; z2 < z; z2++) {
                    if (PictureMimeType.isHasImage(((LocalMedia) list.get(z2)).getMimeType())) {
                        i = 1;
                        break;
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
        int i = 0;
        LocalMedia localMedia = list.size() > 0 ? (LocalMedia) list.get(0) : null;
        if (localMedia != null) {
            PictureSelectionConfig pictureSelectionConfig = this.config;
            if (pictureSelectionConfig.enableCrop && z) {
                if (pictureSelectionConfig.selectionMode) {
                    pictureSelectionConfig.originalPath = localMedia.getPath();
                    startCrop(this.config.originalPath, localMedia.getMimeType());
                } else {
                    z = new ArrayList();
                    int size = list.size();
                    while (i < size) {
                        LocalMedia localMedia2 = (LocalMedia) list.get(i);
                        if (localMedia2 != null) {
                            if (!TextUtils.isEmpty(localMedia2.getPath())) {
                                CutInfo cutInfo = new CutInfo();
                                cutInfo.setId(localMedia2.getId());
                                cutInfo.setPath(localMedia2.getPath());
                                cutInfo.setImageWidth(localMedia2.getWidth());
                                cutInfo.setImageHeight(localMedia2.getHeight());
                                cutInfo.setMimeType(localMedia2.getMimeType());
                                cutInfo.setDuration(localMedia2.getDuration());
                                cutInfo.setRealPath(localMedia2.getRealPath());
                                z.add(cutInfo);
                            }
                        }
                        i++;
                    }
                    startCrop(z);
                }
            } else if (this.config.isCompress && z) {
                compressImage(list);
            } else {
                onResult(list);
            }
        }
    }

    private void AudioDialog(String str) {
        if (!isFinishing()) {
            this.audioDialog = new PictureCustomDialog(getContext(), R.layout.picture_audio_dialog);
            if (this.audioDialog.getWindow() != null) {
                this.audioDialog.getWindow().setWindowAnimations(R.style.Picture_Theme_Dialog_AudioStyle);
            }
            this.mTvMusicStatus = (TextView) this.audioDialog.findViewById(R.id.tv_musicStatus);
            this.mTvMusicTime = (TextView) this.audioDialog.findViewById(R.id.tv_musicTime);
            this.musicSeekBar = (SeekBar) this.audioDialog.findViewById(R.id.musicSeekBar);
            this.mTvMusicTotal = (TextView) this.audioDialog.findViewById(R.id.tv_musicTotal);
            this.mTvPlayPause = (TextView) this.audioDialog.findViewById(R.id.tv_PlayPause);
            this.mTvStop = (TextView) this.audioDialog.findViewById(R.id.tv_Stop);
            this.mTvQuit = (TextView) this.audioDialog.findViewById(R.id.tv_Quit);
            Handler handler = this.mHandler;
            if (handler != null) {
                handler.postDelayed(new -$$Lambda$PictureSelectorActivity$4kolV5_qMtOagREFGZTrJy06Wuk(this, str), 30);
            }
            this.mTvPlayPause.setOnClickListener(new PictureSelectorActivity$AudioOnClick(this, str));
            this.mTvStop.setOnClickListener(new PictureSelectorActivity$AudioOnClick(this, str));
            this.mTvQuit.setOnClickListener(new PictureSelectorActivity$AudioOnClick(this, str));
            this.musicSeekBar.setOnSeekBarChangeListener(new PictureSelectorActivity$3(this));
            this.audioDialog.setOnDismissListener(new -$$Lambda$PictureSelectorActivity$mtDXiwvkTQ1xdKqnUohcrY_Oop8(this, str));
            str = this.mHandler;
            if (str != null) {
                str.post(this.mRunnable);
            }
            this.audioDialog.show();
        }
    }

    public /* synthetic */ void lambda$AudioDialog$4$PictureSelectorActivity(String str) {
        initPlayer(str);
    }

    public /* synthetic */ void lambda$AudioDialog$6$PictureSelectorActivity(String str, DialogInterface dialogInterface) {
        dialogInterface = this.mHandler;
        if (dialogInterface != null) {
            dialogInterface.removeCallbacks(this.mRunnable);
        }
        new Handler().postDelayed(new -$$Lambda$PictureSelectorActivity$zmJauPK5armKStLMxuuLwLXuZxc(this, str), 30);
        try {
            if (this.audioDialog != null && this.audioDialog.isShowing() != null) {
                this.audioDialog.dismiss();
            }
        } catch (String str2) {
            str2.printStackTrace();
        }
    }

    public /* synthetic */ void lambda$null$5$PictureSelectorActivity(String str) {
        stop(str);
    }

    private void initPlayer(String str) {
        this.mediaPlayer = new MediaPlayer();
        try {
            this.mediaPlayer.setDataSource(str);
            this.mediaPlayer.prepare();
            this.mediaPlayer.setLooping(true);
            playAudio();
        } catch (String str2) {
            str2.printStackTrace();
        }
    }

    private void playAudio() {
        MediaPlayer mediaPlayer = this.mediaPlayer;
        if (mediaPlayer != null) {
            this.musicSeekBar.setProgress(mediaPlayer.getCurrentPosition());
            this.musicSeekBar.setMax(this.mediaPlayer.getDuration());
        }
        if (this.mTvPlayPause.getText().toString().equals(getString(R.string.picture_play_audio))) {
            this.mTvPlayPause.setText(getString(R.string.picture_pause_audio));
            this.mTvMusicStatus.setText(getString(R.string.picture_play_audio));
            playOrPause();
        } else {
            this.mTvPlayPause.setText(getString(R.string.picture_play_audio));
            this.mTvMusicStatus.setText(getString(R.string.picture_pause_audio));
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

    public void stop(String str) {
        MediaPlayer mediaPlayer = this.mediaPlayer;
        if (mediaPlayer != null) {
            try {
                mediaPlayer.stop();
                this.mediaPlayer.reset();
                this.mediaPlayer.setDataSource(str);
                this.mediaPlayer.prepare();
                this.mediaPlayer.seekTo(0);
            } catch (String str2) {
                str2.printStackTrace();
            }
        }
    }

    public void playOrPause() {
        try {
            if (this.mediaPlayer == null) {
                return;
            }
            if (this.mediaPlayer.isPlaying()) {
                this.mediaPlayer.pause();
            } else {
                this.mediaPlayer.start();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void onItemClick(int i, boolean z, long j, String str, List<LocalMedia> list) {
        z = this.config.isCamera && z;
        this.mAdapter.setShowCamera(z);
        this.mTvPictureTitle.setText(str);
        long toLong = ValueOf.toLong(this.mTvPictureTitle.getTag(R.id.view_tag));
        this.mTvPictureTitle.setTag(R.id.view_count_tag, Integer.valueOf(this.folderWindow.getFolder(i) != null ? this.folderWindow.getFolder(i).getImageNum() : 0));
        if (!this.config.isPageStrategy) {
            this.mAdapter.bindData(list);
            this.mRecyclerView.smoothScrollToPosition(0);
        } else if (toLong != j) {
            setLastCacheFolderData();
            if (isCurrentCacheFolderData(i) == 0) {
                this.mPage = 1;
                showPleaseDialog();
                LocalMediaPageLoader.getInstance(getContext(), this.config).loadPageMediaData(j, this.mPage, new -$$Lambda$PictureSelectorActivity$yexUFZ8EwI0zzOQa5qXVJw9Rrek());
            }
        }
        this.mTvPictureTitle.setTag(R.id.view_tag, Long.valueOf(j));
        this.folderWindow.dismiss();
    }

    public /* synthetic */ void lambda$onItemClick$7$PictureSelectorActivity(List list, int i, boolean z) {
        this.isHasMore = z;
        if (isFinishing() == 0) {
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
        LocalMediaFolder folder = this.folderWindow.getFolder(ValueOf.toInt(this.mTvPictureTitle.getTag(R.id.view_index_tag)));
        folder.setData(this.mAdapter.getData());
        folder.setCurrentDataPage(this.mPage);
        folder.setHasMore(this.isHasMore);
    }

    private boolean isCurrentCacheFolderData(int i) {
        this.mTvPictureTitle.setTag(R.id.view_index_tag, Integer.valueOf(i));
        i = this.folderWindow.getFolder(i);
        if (i == 0 || i.getData() == null || i.getData().size() <= 0) {
            return false;
        }
        this.mAdapter.bindData(i.getData());
        this.mPage = i.getCurrentDataPage();
        this.isHasMore = i.isHasMore();
        this.mRecyclerView.smoothScrollToPosition(0);
        return true;
    }

    public void onTakePhoto() {
        String str = Permission.CAMERA;
        if (PermissionChecker.checkSelfPermission(this, str)) {
            str = Permission.READ_EXTERNAL_STORAGE;
            boolean checkSelfPermission = PermissionChecker.checkSelfPermission(this, str);
            String str2 = Permission.WRITE_EXTERNAL_STORAGE;
            if (checkSelfPermission && PermissionChecker.checkSelfPermission(this, str2)) {
                startCamera();
                return;
            } else {
                PermissionChecker.requestPermissions(this, new String[]{str, str2}, 5);
                return;
            }
        }
        PermissionChecker.requestPermissions(this, new String[]{str}, 2);
    }

    public void onChange(List<LocalMedia> list) {
        changeImageNumber(list);
    }

    public void onPictureClick(LocalMedia localMedia, int i) {
        PictureSelectionConfig pictureSelectionConfig = this.config;
        if (pictureSelectionConfig.selectionMode == 1 && pictureSelectionConfig.isSingleDirectReturn) {
            i = new ArrayList();
            i.add(localMedia);
            if (this.config.enableCrop && PictureMimeType.isHasImage(localMedia.getMimeType()) && !this.config.isCheckOriginalImage) {
                this.mAdapter.bindSelectData(i);
                startCrop(localMedia.getPath(), localMedia.getMimeType());
                return;
            }
            handlerResult(i);
            return;
        }
        startPreview(this.mAdapter.getData(), i);
    }

    public void startPreview(List<LocalMedia> list, int i) {
        LocalMedia localMedia = (LocalMedia) list.get(i);
        String mimeType = localMedia.getMimeType();
        Bundle bundle = new Bundle();
        List arrayList = new ArrayList();
        if (PictureMimeType.isHasVideo(mimeType)) {
            list = this.config;
            if (list.selectionMode == 1 && list.enPreviewVideo == null) {
                arrayList.add(localMedia);
                onResult(arrayList);
            } else {
                list = PictureSelectionConfig.customVideoPlayCallback;
                if (list != null) {
                    list.startPlayVideo(localMedia);
                } else {
                    bundle.putParcelable(PictureConfig.EXTRA_MEDIA_KEY, localMedia);
                    JumpUtils.startPictureVideoPlayActivity(getContext(), bundle, 166);
                }
            }
        } else if (!PictureMimeType.isHasAudio(mimeType)) {
            OnCustomImagePreviewCallback onCustomImagePreviewCallback = PictureSelectionConfig.onCustomImagePreviewCallback;
            if (onCustomImagePreviewCallback != null) {
                onCustomImagePreviewCallback.onCustomPreviewCallback(getContext(), list, i);
                return;
            }
            List selectedData = this.mAdapter.getSelectedData();
            ImagesObservable.getInstance().savePreviewMediaData(new ArrayList(list));
            bundle.putParcelableArrayList(PictureConfig.EXTRA_SELECT_LIST, (ArrayList) selectedData);
            bundle.putInt("position", i);
            bundle.putBoolean(PictureConfig.EXTRA_CHANGE_ORIGINAL, this.config.isCheckOriginalImage);
            bundle.putBoolean(PictureConfig.EXTRA_SHOW_CAMERA, this.mAdapter.isShowCamera());
            bundle.putLong(PictureConfig.EXTRA_BUCKET_ID, ValueOf.toLong(this.mTvPictureTitle.getTag(R.id.view_tag)));
            bundle.putInt(PictureConfig.EXTRA_PAGE, this.mPage);
            bundle.putParcelable(PictureConfig.EXTRA_CONFIG, this.config);
            bundle.putInt("count", ValueOf.toInt(this.mTvPictureTitle.getTag(R.id.view_count_tag)));
            bundle.putString(PictureConfig.EXTRA_IS_CURRENT_DIRECTORY, this.mTvPictureTitle.getText().toString());
            list = getContext();
            i = this.config;
            JumpUtils.startPicturePreviewActivity(list, i.isWeChatStyle, bundle, i.selectionMode == 1 ? 69 : UCrop.REQUEST_MULTI_CROP);
            list = this.config.windowAnimationStyle;
            if (list != null) {
                list = list.activityPreviewEnterAnimation;
                if (list != null) {
                    overridePendingTransition(list, R.anim.picture_anim_fade_in);
                }
            }
            list = R.anim.picture_anim_enter;
            overridePendingTransition(list, R.anim.picture_anim_fade_in);
        } else if (this.config.selectionMode == 1) {
            arrayList.add(localMedia);
            onResult(arrayList);
        } else {
            AudioDialog(localMedia.getPath());
        }
    }

    protected void changeImageNumber(List<LocalMedia> list) {
        PictureParameterStyle pictureParameterStyle;
        int i;
        if ((list.size() != 0 ? 1 : null) != null) {
            this.mTvPictureOk.setEnabled(true);
            this.mTvPictureOk.setSelected(true);
            this.mTvPicturePreview.setEnabled(true);
            this.mTvPicturePreview.setSelected(true);
            pictureParameterStyle = this.config.style;
            if (pictureParameterStyle != null) {
                i = pictureParameterStyle.pictureCompleteTextColor;
                if (i != 0) {
                    this.mTvPictureOk.setTextColor(i);
                }
                i = this.config.style.picturePreviewTextColor;
                if (i != 0) {
                    this.mTvPicturePreview.setTextColor(i);
                }
            }
            pictureParameterStyle = this.config.style;
            if (pictureParameterStyle == null || TextUtils.isEmpty(pictureParameterStyle.picturePreviewText)) {
                this.mTvPicturePreview.setText(getString(R.string.picture_preview_num, new Object[]{Integer.valueOf(list.size())}));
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
            list = this.config.style;
            if (list == null || TextUtils.isEmpty(list.pictureCompleteText) != null) {
                this.mTvPictureOk.setText(getString(R.string.picture_completed));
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
        pictureParameterStyle = this.config.style;
        if (pictureParameterStyle != null) {
            i = pictureParameterStyle.pictureUnCompleteTextColor;
            if (i != 0) {
                this.mTvPictureOk.setTextColor(i);
            }
            i = this.config.style.pictureUnPreviewTextColor;
            if (i != 0) {
                this.mTvPicturePreview.setTextColor(i);
            }
        }
        pictureParameterStyle = this.config.style;
        if (pictureParameterStyle == null || TextUtils.isEmpty(pictureParameterStyle.pictureUnPreviewText)) {
            this.mTvPicturePreview.setText(getString(R.string.picture_preview));
        } else {
            this.mTvPicturePreview.setText(this.config.style.pictureUnPreviewText);
        }
        if (this.numComplete) {
            initCompleteText(list.size());
            return;
        }
        this.mTvPictureImgNum.setVisibility(4);
        list = this.config.style;
        if (list == null || TextUtils.isEmpty(list.pictureUnCompleteText) != null) {
            this.mTvPictureOk.setText(getString(R.string.picture_please_select));
        } else {
            this.mTvPictureOk.setText(this.config.style.pictureUnCompleteText);
        }
    }

    protected void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i2 == -1) {
            if (i == 69) {
                singleCropHandleResult(intent);
            } else if (i != 166) {
                if (i == UCrop.REQUEST_MULTI_CROP) {
                    multiCropHandleResult(intent);
                } else if (i == 909) {
                    dispatchHandleCamera(intent);
                }
            } else if (intent != null) {
                i = intent.getParcelableArrayListExtra(PictureConfig.EXTRA_SELECT_LIST);
                if (i != 0 && i.size() > 0) {
                    onResult(i);
                }
            }
        } else if (i2 == 0) {
            previewCallback(intent);
        } else if (i2 == 96 && intent != null) {
            Throwable th = (Throwable) intent.getSerializableExtra(UCrop.EXTRA_ERROR);
            if (th != null) {
                ToastUtils.s(getContext(), th.getMessage());
            }
        }
    }

    private void previewCallback(Intent intent) {
        if (intent != null) {
            PictureSelectionConfig pictureSelectionConfig = this.config;
            if (pictureSelectionConfig.isOriginalControl) {
                pictureSelectionConfig.isCheckOriginalImage = intent.getBooleanExtra(PictureConfig.EXTRA_CHANGE_ORIGINAL, pictureSelectionConfig.isCheckOriginalImage);
                this.mCbOriginal.setChecked(this.config.isCheckOriginalImage);
            }
            List parcelableArrayListExtra = intent.getParcelableArrayListExtra(PictureConfig.EXTRA_SELECT_LIST);
            if (!(this.mAdapter == null || parcelableArrayListExtra == null)) {
                boolean z = false;
                if (intent.getBooleanExtra(PictureConfig.EXTRA_COMPLETE_SELECTED, false) != null) {
                    onChangeData(parcelableArrayListExtra);
                    if (this.config.isWithVideoImage != null) {
                        intent = parcelableArrayListExtra.size();
                        for (int i = 0; i < intent; i++) {
                            if (PictureMimeType.isHasImage(((LocalMedia) parcelableArrayListExtra.get(i)).getMimeType())) {
                                z = true;
                                break;
                            }
                        }
                        if (z <= false) {
                            intent = this.config;
                            if (intent.isCompress) {
                                if (intent.isCheckOriginalImage == null) {
                                    compressImage(parcelableArrayListExtra);
                                }
                            }
                        }
                        onResult(parcelableArrayListExtra);
                    } else {
                        intent = parcelableArrayListExtra.size() > null ? ((LocalMedia) parcelableArrayListExtra.get(0)).getMimeType() : "";
                        if (this.config.isCompress && PictureMimeType.isHasImage(intent) != null && this.config.isCheckOriginalImage == null) {
                            compressImage(parcelableArrayListExtra);
                        } else {
                            onResult(parcelableArrayListExtra);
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
        } else if (this.config.isCompress == null || !isHasImage) {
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
            PictureThreadUtils.executeByIo(new PictureThreadUtils$SimpleTask<LocalMedia>() {
                public LocalMedia doInBackground() {
                    LocalMedia localMedia = new LocalMedia();
                    String str = z ? "audio/mpeg" : "";
                    int[] iArr = new int[2];
                    long j = 0;
                    if (!z) {
                        String path;
                        File file;
                        if (PictureMimeType.isContent(PictureSelectorActivity.this.config.cameraPath)) {
                            path = PictureFileUtils.getPath(PictureSelectorActivity.this.getContext(), Uri.parse(PictureSelectorActivity.this.config.cameraPath));
                            if (!TextUtils.isEmpty(path)) {
                                file = new File(path);
                                String mimeType = PictureMimeType.getMimeType(PictureSelectorActivity.this.config.cameraMimeType);
                                localMedia.setSize(file.length());
                                str = mimeType;
                            }
                            if (PictureMimeType.isHasImage(str)) {
                                iArr = MediaUtils.getImageSizeForUrlToAndroidQ(PictureSelectorActivity.this.getContext(), PictureSelectorActivity.this.config.cameraPath);
                            } else if (PictureMimeType.isHasVideo(str)) {
                                iArr = MediaUtils.getVideoSizeForUri(PictureSelectorActivity.this.getContext(), Uri.parse(PictureSelectorActivity.this.config.cameraPath));
                                j = MediaUtils.extractDuration(PictureSelectorActivity.this.getContext(), SdkVersionUtils.checkedAndroid_Q(), PictureSelectorActivity.this.config.cameraPath);
                            }
                            int lastIndexOf = PictureSelectorActivity.this.config.cameraPath.lastIndexOf("/") + 1;
                            localMedia.setId(lastIndexOf > 0 ? ValueOf.toLong(PictureSelectorActivity.this.config.cameraPath.substring(lastIndexOf)) : -1);
                            localMedia.setRealPath(path);
                            Intent intent = intent;
                            localMedia.setAndroidQToPath(intent != null ? intent.getStringExtra(PictureConfig.EXTRA_MEDIA_PATH) : null);
                        } else {
                            file = new File(PictureSelectorActivity.this.config.cameraPath);
                            path = PictureMimeType.getMimeType(PictureSelectorActivity.this.config.cameraMimeType);
                            localMedia.setSize(file.length());
                            if (PictureMimeType.isHasImage(path)) {
                                BitmapUtils.rotateImage(PictureFileUtils.readPictureDegree(PictureSelectorActivity.this.getContext(), PictureSelectorActivity.this.config.cameraPath), PictureSelectorActivity.this.config.cameraPath);
                                iArr = MediaUtils.getImageSizeForUrl(PictureSelectorActivity.this.config.cameraPath);
                            } else if (PictureMimeType.isHasVideo(path)) {
                                iArr = MediaUtils.getVideoSizeForUrl(PictureSelectorActivity.this.config.cameraPath);
                                j = MediaUtils.extractDuration(PictureSelectorActivity.this.getContext(), SdkVersionUtils.checkedAndroid_Q(), PictureSelectorActivity.this.config.cameraPath);
                            }
                            localMedia.setId(System.currentTimeMillis());
                            str = path;
                        }
                        localMedia.setPath(PictureSelectorActivity.this.config.cameraPath);
                        localMedia.setDuration(j);
                        localMedia.setMimeType(str);
                        localMedia.setWidth(iArr[0]);
                        localMedia.setHeight(iArr[1]);
                        if (SdkVersionUtils.checkedAndroid_Q() && PictureMimeType.isHasVideo(localMedia.getMimeType())) {
                            localMedia.setParentFolderName(Environment.DIRECTORY_MOVIES);
                        } else {
                            localMedia.setParentFolderName("Camera");
                        }
                        localMedia.setChooseModel(PictureSelectorActivity.this.config.chooseMode);
                        localMedia.setBucketId(MediaUtils.getCameraFirstBucketId(PictureSelectorActivity.this.getContext()));
                        Context context = PictureSelectorActivity.this.getContext();
                        PictureSelectionConfig pictureSelectionConfig = PictureSelectorActivity.this.config;
                        MediaUtils.setOrientationSynchronous(context, localMedia, pictureSelectionConfig.isAndroidQChangeWH, pictureSelectionConfig.isAndroidQChangeVideoWH);
                    }
                    return localMedia;
                }

                public void onSuccess(LocalMedia localMedia) {
                    PictureSelectorActivity.this.dismissDialog();
                    if (!SdkVersionUtils.checkedAndroid_Q()) {
                        Activity activity = PictureSelectorActivity.this;
                        PictureSelectionConfig pictureSelectionConfig = activity.config;
                        if (pictureSelectionConfig.isFallbackVersion3) {
                            PictureMediaScannerConnection pictureMediaScannerConnection = new PictureMediaScannerConnection(activity.getContext(), PictureSelectorActivity.this.config.cameraPath);
                        } else {
                            activity.sendBroadcast(new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE", Uri.fromFile(new File(pictureSelectionConfig.cameraPath))));
                        }
                    }
                    PictureSelectorActivity.this.notifyAdapterData(localMedia);
                    if (!SdkVersionUtils.checkedAndroid_Q() && PictureMimeType.isHasImage(localMedia.getMimeType()) != null) {
                        localMedia = MediaUtils.getDCIMLastImageId(PictureSelectorActivity.this.getContext());
                        if (localMedia != -1) {
                            MediaUtils.removeMedia(PictureSelectorActivity.this.getContext(), localMedia);
                        }
                    }
                }
            });
        }
    }

    private void notifyAdapterData(LocalMedia localMedia) {
        if (this.mAdapter != null) {
            int i;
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
            this.mAdapter.notifyItemInserted(this.config.isCamera);
            Adapter adapter = this.mAdapter;
            adapter.notifyItemRangeChanged(this.config.isCamera, adapter.getSize());
            if (this.config.isPageStrategy) {
                manualSaveFolderForPageModel(localMedia);
            } else {
                manualSaveFolder(localMedia);
            }
            localMedia = this.mTvEmpty;
            if (this.mAdapter.getSize() <= 0) {
                if (!this.config.isSingleDirectReturn) {
                    i = 0;
                    localMedia.setVisibility(i);
                    if (this.folderWindow.getFolder(0) != null) {
                        this.mTvPictureTitle.setTag(R.id.view_count_tag, Integer.valueOf(this.folderWindow.getFolder(0).getImageNum()));
                    }
                    this.allFolderSize = 0;
                }
            }
            i = 8;
            localMedia.setVisibility(i);
            if (this.folderWindow.getFolder(0) != null) {
                this.mTvPictureTitle.setTag(R.id.view_count_tag, Integer.valueOf(this.folderWindow.getFolder(0).getImageNum()));
            }
            this.allFolderSize = 0;
        }
    }

    private void dispatchHandleMultiple(LocalMedia localMedia) {
        List selectedData = this.mAdapter.getSelectedData();
        int size = selectedData.size();
        String mimeType = size > 0 ? ((LocalMedia) selectedData.get(0)).getMimeType() : "";
        boolean isMimeTypeSame = PictureMimeType.isMimeTypeSame(mimeType, localMedia.getMimeType());
        if (this.config.isWithVideoImage) {
            int i = 0;
            for (int i2 = 0; i2 < size; i2++) {
                if (PictureMimeType.isHasVideo(((LocalMedia) selectedData.get(i2)).getMimeType())) {
                    i++;
                }
            }
            if (PictureMimeType.isHasVideo(localMedia.getMimeType())) {
                if (this.config.maxVideoSelectNum <= 0) {
                    showPromptDialog(getString(R.string.picture_rule));
                    return;
                }
                size = selectedData.size();
                PictureSelectionConfig pictureSelectionConfig = this.config;
                if (size >= pictureSelectionConfig.maxSelectNum) {
                    showPromptDialog(getString(R.string.picture_message_max_num, new Object[]{Integer.valueOf(pictureSelectionConfig.maxSelectNum)}));
                    return;
                } else if (i < pictureSelectionConfig.maxVideoSelectNum) {
                    selectedData.add(0, localMedia);
                    this.mAdapter.bindSelectData(selectedData);
                    return;
                } else {
                    showPromptDialog(StringUtils.getMsg(getContext(), localMedia.getMimeType(), this.config.maxVideoSelectNum));
                    return;
                }
            } else if (selectedData.size() < this.config.maxSelectNum) {
                selectedData.add(0, localMedia);
                this.mAdapter.bindSelectData(selectedData);
                return;
            } else {
                showPromptDialog(StringUtils.getMsg(getContext(), localMedia.getMimeType(), this.config.maxSelectNum));
                return;
            }
        }
        if (PictureMimeType.isHasVideo(mimeType)) {
            int i3 = this.config.maxVideoSelectNum;
            if (i3 > 0) {
                if (size >= i3) {
                    showPromptDialog(StringUtils.getMsg(getContext(), mimeType, this.config.maxVideoSelectNum));
                    return;
                } else if ((isMimeTypeSame || size == 0) && selectedData.size() < this.config.maxVideoSelectNum) {
                    selectedData.add(0, localMedia);
                    this.mAdapter.bindSelectData(selectedData);
                    return;
                } else {
                    return;
                }
            }
        }
        if (size >= this.config.maxSelectNum) {
            showPromptDialog(StringUtils.getMsg(getContext(), mimeType, this.config.maxSelectNum));
        } else if (isMimeTypeSame || size == 0) {
            selectedData.add(0, localMedia);
            this.mAdapter.bindSelectData(selectedData);
        }
    }

    private void dispatchHandleSingle(LocalMedia localMedia) {
        if (this.config.isSingleDirectReturn) {
            List selectedData = this.mAdapter.getSelectedData();
            selectedData.add(localMedia);
            this.mAdapter.bindSelectData(selectedData);
            singleDirectReturnCameraHandleResult(localMedia.getMimeType());
            return;
        }
        selectedData = this.mAdapter.getSelectedData();
        if (PictureMimeType.isMimeTypeSame(selectedData.size() > 0 ? ((LocalMedia) selectedData.get(0)).getMimeType() : "", localMedia.getMimeType()) || selectedData.size() == 0) {
            singleRadioMediaImage();
            selectedData.add(localMedia);
            this.mAdapter.bindSelectData(selectedData);
        }
    }

    private boolean checkVideoLegitimacy(LocalMedia localMedia) {
        if (PictureMimeType.isHasVideo(localMedia.getMimeType())) {
            PictureSelectionConfig pictureSelectionConfig = this.config;
            if (pictureSelectionConfig.videoMinSecond <= 0 || pictureSelectionConfig.videoMaxSecond <= 0) {
                pictureSelectionConfig = this.config;
                if (pictureSelectionConfig.videoMinSecond > 0) {
                    if (localMedia.getDuration() < ((long) this.config.videoMinSecond)) {
                        showPromptDialog(getString(R.string.picture_choose_min_seconds, new Object[]{Integer.valueOf(localMedia / 1000)}));
                        return false;
                    }
                } else if (pictureSelectionConfig.videoMaxSecond > 0) {
                    if (localMedia.getDuration() > ((long) this.config.videoMaxSecond)) {
                        showPromptDialog(getString(R.string.picture_choose_max_seconds, new Object[]{Integer.valueOf(localMedia / 1000)}));
                        return false;
                    }
                }
            } else if (localMedia.getDuration() < ((long) this.config.videoMinSecond) || localMedia.getDuration() > ((long) this.config.videoMaxSecond)) {
                showPromptDialog(getString(R.string.picture_choose_limit_seconds, new Object[]{Integer.valueOf(this.config.videoMinSecond / 1000), Integer.valueOf(this.config.videoMaxSecond / 1000)}));
                return false;
            }
        }
        return true;
    }

    private void singleCropHandleResult(Intent intent) {
        if (intent != null) {
            Uri output = UCrop.getOutput(intent);
            if (output != null) {
                List arrayList = new ArrayList();
                String path = output.getPath();
                if (this.mAdapter != null) {
                    intent = intent.getParcelableArrayListExtra(PictureConfig.EXTRA_SELECT_LIST);
                    if (intent != null) {
                        this.mAdapter.bindSelectData(intent);
                        this.mAdapter.notifyDataSetChanged();
                    }
                    List selectedData = this.mAdapter.getSelectedData();
                    LocalMedia localMedia = null;
                    LocalMedia localMedia2 = (selectedData == null || selectedData.size() <= 0) ? null : (LocalMedia) selectedData.get(0);
                    long j = 0;
                    if (localMedia2 != null) {
                        this.config.originalPath = localMedia2.getPath();
                        localMedia2.setCutPath(path);
                        localMedia2.setChooseModel(this.config.chooseMode);
                        intent = TextUtils.isEmpty(path) ^ 1;
                        if (SdkVersionUtils.checkedAndroid_Q() && PictureMimeType.isContent(localMedia2.getPath())) {
                            if (intent != null) {
                                localMedia2.setSize(new File(path).length());
                            } else {
                                if (!TextUtils.isEmpty(localMedia2.getRealPath())) {
                                    j = new File(localMedia2.getRealPath()).length();
                                }
                                localMedia2.setSize(j);
                            }
                            localMedia2.setAndroidQToPath(path);
                        } else {
                            if (intent != null) {
                                j = new File(path).length();
                            }
                            localMedia2.setSize(j);
                        }
                        localMedia2.setCut(intent);
                        arrayList.add(localMedia2);
                        handlerResult(arrayList);
                    } else {
                        if (intent != null && intent.size() > 0) {
                            localMedia = (LocalMedia) intent.get(0);
                        }
                        if (localMedia != null) {
                            this.config.originalPath = localMedia.getPath();
                            localMedia.setCutPath(path);
                            localMedia.setChooseModel(this.config.chooseMode);
                            intent = TextUtils.isEmpty(path) ^ 1;
                            if (SdkVersionUtils.checkedAndroid_Q() && PictureMimeType.isContent(localMedia.getPath())) {
                                if (intent != null) {
                                    localMedia.setSize(new File(path).length());
                                } else {
                                    if (!TextUtils.isEmpty(localMedia.getRealPath())) {
                                        j = new File(localMedia.getRealPath()).length();
                                    }
                                    localMedia.setSize(j);
                                }
                                localMedia.setAndroidQToPath(path);
                            } else {
                                if (intent != null) {
                                    j = new File(path).length();
                                }
                                localMedia.setSize(j);
                            }
                            localMedia.setCut(intent);
                            arrayList.add(localMedia);
                            handlerResult(arrayList);
                        }
                    }
                }
            }
        }
    }

    protected void multiCropHandleResult(Intent intent) {
        if (intent != null) {
            List multipleOutput = UCrop.getMultipleOutput(intent);
            if (multipleOutput != null) {
                if (multipleOutput.size() != 0) {
                    int size = multipleOutput.size();
                    boolean checkedAndroid_Q = SdkVersionUtils.checkedAndroid_Q();
                    intent = intent.getParcelableArrayListExtra(PictureConfig.EXTRA_SELECT_LIST);
                    if (intent != null) {
                        this.mAdapter.bindSelectData(intent);
                        this.mAdapter.notifyDataSetChanged();
                    }
                    intent = this.mAdapter;
                    int i = 0;
                    CutInfo cutInfo;
                    LocalMedia localMedia;
                    if ((intent != null ? intent.getSelectedData().size() : null) == size) {
                        intent = this.mAdapter.getSelectedData();
                        while (i < size) {
                            cutInfo = (CutInfo) multipleOutput.get(i);
                            localMedia = (LocalMedia) intent.get(i);
                            localMedia.setCut(TextUtils.isEmpty(cutInfo.getCutPath()) ^ 1);
                            localMedia.setPath(cutInfo.getPath());
                            localMedia.setMimeType(cutInfo.getMimeType());
                            localMedia.setCutPath(cutInfo.getCutPath());
                            localMedia.setWidth(cutInfo.getImageWidth());
                            localMedia.setHeight(cutInfo.getImageHeight());
                            localMedia.setAndroidQToPath(checkedAndroid_Q ? cutInfo.getCutPath() : localMedia.getAndroidQToPath());
                            localMedia.setSize(!TextUtils.isEmpty(cutInfo.getCutPath()) ? new File(cutInfo.getCutPath()).length() : localMedia.getSize());
                            i++;
                        }
                        handlerResult(intent);
                    } else {
                        intent = new ArrayList();
                        while (i < size) {
                            cutInfo = (CutInfo) multipleOutput.get(i);
                            localMedia = new LocalMedia();
                            localMedia.setId(cutInfo.getId());
                            localMedia.setCut(TextUtils.isEmpty(cutInfo.getCutPath()) ^ 1);
                            localMedia.setPath(cutInfo.getPath());
                            localMedia.setCutPath(cutInfo.getCutPath());
                            localMedia.setMimeType(cutInfo.getMimeType());
                            localMedia.setWidth(cutInfo.getImageWidth());
                            localMedia.setHeight(cutInfo.getImageHeight());
                            localMedia.setDuration(cutInfo.getDuration());
                            localMedia.setChooseModel(this.config.chooseMode);
                            localMedia.setAndroidQToPath(checkedAndroid_Q ? cutInfo.getCutPath() : cutInfo.getAndroidQToPath());
                            if (!TextUtils.isEmpty(cutInfo.getCutPath())) {
                                localMedia.setSize(new File(cutInfo.getCutPath()).length());
                            } else if (SdkVersionUtils.checkedAndroid_Q() && PictureMimeType.isContent(cutInfo.getPath())) {
                                localMedia.setSize(!TextUtils.isEmpty(cutInfo.getRealPath()) ? new File(cutInfo.getRealPath()).length() : 0);
                            } else {
                                localMedia.setSize(new File(cutInfo.getPath()).length());
                            }
                            intent.add(localMedia);
                            i++;
                        }
                        handlerResult(intent);
                    }
                }
            }
        }
    }

    private void singleRadioMediaImage() {
        List selectedData = this.mAdapter.getSelectedData();
        if (selectedData != null && selectedData.size() > 0) {
            int position = ((LocalMedia) selectedData.get(0)).getPosition();
            selectedData.clear();
            this.mAdapter.notifyItemChanged(position);
        }
    }

    private void manualSaveFolderForPageModel(LocalMedia localMedia) {
        if (localMedia != null) {
            int size = this.folderWindow.getFolderData().size();
            int i = 0;
            LocalMediaFolder localMediaFolder = size > 0 ? (LocalMediaFolder) this.folderWindow.getFolderData().get(0) : new LocalMediaFolder();
            if (localMediaFolder != null) {
                int imageNum = localMediaFolder.getImageNum();
                localMediaFolder.setFirstImagePath(localMedia.getPath());
                localMediaFolder.setImageNum(isAddSameImp(imageNum) ? localMediaFolder.getImageNum() : localMediaFolder.getImageNum() + 1);
                LocalMediaFolder localMediaFolder2;
                if (size == 0) {
                    if (this.config.chooseMode == PictureMimeType.ofAudio()) {
                        size = R.string.picture_all_audio;
                    } else {
                        size = R.string.picture_camera_roll;
                    }
                    localMediaFolder.setName(getString(size));
                    localMediaFolder.setOfAllType(this.config.chooseMode);
                    localMediaFolder.setCameraFolder(true);
                    localMediaFolder.setChecked(true);
                    localMediaFolder.setBucketId(-1);
                    this.folderWindow.getFolderData().add(0, localMediaFolder);
                    localMediaFolder2 = new LocalMediaFolder();
                    localMediaFolder2.setName(localMedia.getParentFolderName());
                    localMediaFolder2.setImageNum(isAddSameImp(imageNum) ? localMediaFolder2.getImageNum() : localMediaFolder2.getImageNum() + 1);
                    localMediaFolder2.setFirstImagePath(localMedia.getPath());
                    localMediaFolder2.setBucketId(localMedia.getBucketId());
                    this.folderWindow.getFolderData().add(this.folderWindow.getFolderData().size(), localMediaFolder2);
                } else {
                    String str = (SdkVersionUtils.checkedAndroid_Q() && PictureMimeType.isHasVideo(localMedia.getMimeType())) ? Environment.DIRECTORY_MOVIES : "Camera";
                    int i2 = 0;
                    while (i2 < size) {
                        LocalMediaFolder localMediaFolder3 = (LocalMediaFolder) this.folderWindow.getFolderData().get(i2);
                        if (TextUtils.isEmpty(localMediaFolder3.getName()) || !localMediaFolder3.getName().startsWith(str)) {
                            i2++;
                        } else {
                            localMedia.setBucketId(localMediaFolder3.getBucketId());
                            localMediaFolder3.setFirstImagePath(this.config.cameraPath);
                            localMediaFolder3.setImageNum(isAddSameImp(imageNum) ? localMediaFolder3.getImageNum() : localMediaFolder3.getImageNum() + 1);
                            if (localMediaFolder3.getData() != null && localMediaFolder3.getData().size() > 0) {
                                localMediaFolder3.getData().add(0, localMedia);
                            }
                            i = 1;
                            if (i == 0) {
                                localMediaFolder2 = new LocalMediaFolder();
                                localMediaFolder2.setName(localMedia.getParentFolderName());
                                localMediaFolder2.setImageNum(isAddSameImp(imageNum) ? localMediaFolder2.getImageNum() : localMediaFolder2.getImageNum() + 1);
                                localMediaFolder2.setFirstImagePath(localMedia.getPath());
                                localMediaFolder2.setBucketId(localMedia.getBucketId());
                                this.folderWindow.getFolderData().add(localMediaFolder2);
                                sortFolder(this.folderWindow.getFolderData());
                            }
                        }
                    }
                    if (i == 0) {
                        localMediaFolder2 = new LocalMediaFolder();
                        localMediaFolder2.setName(localMedia.getParentFolderName());
                        if (isAddSameImp(imageNum)) {
                        }
                        localMediaFolder2.setImageNum(isAddSameImp(imageNum) ? localMediaFolder2.getImageNum() : localMediaFolder2.getImageNum() + 1);
                        localMediaFolder2.setFirstImagePath(localMedia.getPath());
                        localMediaFolder2.setBucketId(localMedia.getBucketId());
                        this.folderWindow.getFolderData().add(localMediaFolder2);
                        sortFolder(this.folderWindow.getFolderData());
                    }
                }
                localMedia = this.folderWindow;
                localMedia.bindFolder(localMedia.getFolderData());
            }
        }
    }

    private void manualSaveFolder(LocalMedia localMedia) {
        try {
            LocalMediaFolder localMediaFolder;
            boolean isEmpty = this.folderWindow.isEmpty();
            int imageNum = this.folderWindow.getFolder(0) != null ? this.folderWindow.getFolder(0).getImageNum() : 0;
            if (isEmpty) {
                createNewFolder(this.folderWindow.getFolderData());
                localMediaFolder = this.folderWindow.getFolderData().size() > 0 ? (LocalMediaFolder) this.folderWindow.getFolderData().get(0) : null;
                if (localMediaFolder == null) {
                    localMediaFolder = new LocalMediaFolder();
                    this.folderWindow.getFolderData().add(0, localMediaFolder);
                }
            } else {
                localMediaFolder = (LocalMediaFolder) this.folderWindow.getFolderData().get(0);
            }
            localMediaFolder.setFirstImagePath(localMedia.getPath());
            localMediaFolder.setData(this.mAdapter.getData());
            localMediaFolder.setBucketId(-1);
            localMediaFolder.setImageNum(isAddSameImp(imageNum) ? localMediaFolder.getImageNum() : localMediaFolder.getImageNum() + 1);
            localMediaFolder = getImageFolder(localMedia.getPath(), localMedia.getRealPath(), this.folderWindow.getFolderData());
            if (localMediaFolder != null) {
                localMediaFolder.setImageNum(isAddSameImp(imageNum) ? localMediaFolder.getImageNum() : localMediaFolder.getImageNum() + 1);
                if (!isAddSameImp(imageNum)) {
                    localMediaFolder.getData().add(0, localMedia);
                }
                localMediaFolder.setBucketId(localMedia.getBucketId());
                localMediaFolder.setFirstImagePath(this.config.cameraPath);
            }
            this.folderWindow.bindFolder(this.folderWindow.getFolderData());
        } catch (LocalMedia localMedia2) {
            localMedia2.printStackTrace();
        }
    }

    private boolean isAddSameImp(int i) {
        boolean z = false;
        if (i == 0) {
            return false;
        }
        int i2 = this.allFolderSize;
        if (i2 > 0 && i2 < i) {
            z = true;
        }
        return z;
    }

    private void updateMediaFolder(List<LocalMediaFolder> list, LocalMedia localMedia) {
        File parentFile = new File(localMedia.getRealPath()).getParentFile();
        if (parentFile != null) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                LocalMediaFolder localMediaFolder = (LocalMediaFolder) list.get(i);
                Object name = localMediaFolder.getName();
                if (!TextUtils.isEmpty(name)) {
                    if (name.equals(parentFile.getName())) {
                        localMediaFolder.setFirstImagePath(this.config.cameraPath);
                        localMediaFolder.setImageNum(localMediaFolder.getImageNum() + 1);
                        localMediaFolder.setCheckedNum(1);
                        localMediaFolder.getData().add(0, localMedia);
                        break;
                    }
                }
            }
        }
    }

    public void onBackPressed() {
        super.onBackPressed();
        if (this.config != null) {
            OnResultCallbackListener onResultCallbackListener = PictureSelectionConfig.listener;
            if (onResultCallbackListener != null) {
                onResultCallbackListener.onCancel();
            }
        }
        closeActivity();
    }

    protected void onDestroy() {
        super.onDestroy();
        Animation animation = this.animation;
        if (animation != null) {
            animation.cancel();
            this.animation = null;
        }
        if (this.mediaPlayer != null) {
            Handler handler = this.mHandler;
            if (handler != null) {
                handler.removeCallbacks(this.mRunnable);
                this.mediaPlayer.release();
                this.mediaPlayer = null;
            }
        }
    }

    public void onItemClick(View view, int i) {
        if (i == 0) {
            i = PictureSelectionConfig.onCustomCameraInterfaceListener;
            if (i != 0) {
                i.onCameraClick(getContext(), this.config, 1);
                this.config.cameraMimeType = PictureMimeType.ofImage();
                return;
            }
            startOpenCamera();
        } else if (i == 1) {
            i = PictureSelectionConfig.onCustomCameraInterfaceListener;
            if (i != 0) {
                i.onCameraClick(getContext(), this.config, 1);
                this.config.cameraMimeType = PictureMimeType.ofVideo();
                return;
            }
            startOpenCameraVideo();
        }
    }

    public void onRequestPermissionsResult(int i, @NonNull String[] strArr, @NonNull int[] iArr) {
        super.onRequestPermissionsResult(i, strArr, iArr);
        if (i != 1) {
            if (i != 2) {
                if (i != 4) {
                    if (i == 5) {
                        if (iArr.length <= 0 || iArr[0] != 0) {
                            showPermissionsDialog(false, getString(R.string.picture_jurisdiction));
                        } else {
                            startCamera();
                        }
                    }
                } else if (iArr.length <= 0 || iArr[0] != 0) {
                    showPermissionsDialog(false, getString(R.string.picture_audio));
                } else {
                    startCustomCamera();
                }
            } else if (iArr.length <= 0 || iArr[0] != 0) {
                showPermissionsDialog(true, getString(R.string.picture_camera));
            } else {
                onTakePhoto();
            }
        } else if (iArr.length <= 0 || iArr[0] != 0) {
            showPermissionsDialog(false, getString(R.string.picture_jurisdiction));
        } else {
            readLocalMedia();
        }
    }

    protected void showPermissionsDialog(boolean z, String str) {
        if (!isFinishing()) {
            Dialog pictureCustomDialog = new PictureCustomDialog(getContext(), R.layout.picture_wind_base_dialog);
            pictureCustomDialog.setCancelable(false);
            pictureCustomDialog.setCanceledOnTouchOutside(false);
            Button button = (Button) pictureCustomDialog.findViewById(R.id.btn_cancel);
            Button button2 = (Button) pictureCustomDialog.findViewById(R.id.btn_commit);
            button2.setText(getString(R.string.picture_go_setting));
            TextView textView = (TextView) pictureCustomDialog.findViewById(R.id.tv_content);
            ((TextView) pictureCustomDialog.findViewById(R.id.tvTitle)).setText(getString(R.string.picture_prompt));
            textView.setText(str);
            button.setOnClickListener(new -$$Lambda$PictureSelectorActivity$7CQeAVJLlhO5Qn2ja-4sPGgsWrQ(this, pictureCustomDialog, z));
            button2.setOnClickListener(new -$$Lambda$PictureSelectorActivity$jMj66EL41hJOfBpwmul_haEvfnc(this, pictureCustomDialog));
            pictureCustomDialog.show();
        }
    }

    public /* synthetic */ void lambda$showPermissionsDialog$8$PictureSelectorActivity(PictureCustomDialog pictureCustomDialog, boolean z, View view) {
        if (isFinishing() == null) {
            pictureCustomDialog.dismiss();
        }
        if (!z) {
            closeActivity();
        }
    }

    public /* synthetic */ void lambda$showPermissionsDialog$9$PictureSelectorActivity(PictureCustomDialog pictureCustomDialog, View view) {
        if (isFinishing() == null) {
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
