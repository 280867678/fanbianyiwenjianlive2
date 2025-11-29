package com.luck.picture.lib;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.support.annotation.RequiresApi;
import android.support.p001v4.content.FileProvider;
import android.support.p004v7.widget.GridLayoutManager;
import android.support.p004v7.widget.RecyclerView;
import android.support.p004v7.widget.SimpleItemAnimator;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import com.luck.picture.lib.PictureSelectorActivity;
import com.luck.picture.lib.adapter.PictureAlbumDirectoryAdapter;
import com.luck.picture.lib.adapter.PictureImageGridAdapter;
import com.luck.picture.lib.config.PictureConfig;
import com.luck.picture.lib.config.PictureMimeType;
import com.luck.picture.lib.config.PictureSelectionConfig;
import com.luck.picture.lib.decoration.GridSpacingItemDecoration;
import com.luck.picture.lib.dialog.CustomDialog;
import com.luck.picture.lib.entity.EventEntity;
import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.entity.LocalMediaFolder;
import com.luck.picture.lib.model.LocalMediaLoader;
import com.luck.picture.lib.observable.ImagesObservable;
import com.luck.picture.lib.permissions.RxPermissions;
import com.luck.picture.lib.rxbus2.RxBus;
import com.luck.picture.lib.rxbus2.Subscribe;
import com.luck.picture.lib.rxbus2.ThreadMode;
import com.luck.picture.lib.tools.DateUtils;
import com.luck.picture.lib.tools.DoubleUtils;
import com.luck.picture.lib.tools.PhotoTools;
import com.luck.picture.lib.tools.PictureFileUtils;
import com.luck.picture.lib.tools.ScreenUtils;
import com.luck.picture.lib.tools.SdkVersionUtils;
import com.luck.picture.lib.tools.StringUtils;
import com.luck.picture.lib.tools.ToastManage;
import com.luck.picture.lib.widget.FolderPopWindow;
import com.luck.picture.lib.widget.PhotoPopupWindow;
import com.yalantis.ucrop.UCrop;
import com.yalantis.ucrop.UCropMulti;
import com.yalantis.ucrop.model.CutInfo;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import p481f.p482a.Observer;
import p481f.p482a.p507y.Disposable;

/* loaded from: classes.dex */
public class PictureSelectorActivity extends PictureBaseActivity implements View.OnClickListener, PictureAlbumDirectoryAdapter.OnItemClickListener, PictureImageGridAdapter.OnPhotoSelectChangedListener, PhotoPopupWindow.OnItemClickListener {
    public static final int DISMISS_DIALOG = 1;
    public static final int SHOW_DIALOG = 0;
    public static final String TAG = PictureSelectorActivity.class.getSimpleName();
    public PictureImageGridAdapter adapter;
    public CustomDialog audioDialog;
    public int audioH;
    public FolderPopWindow folderWindow;
    public LinearLayout id_ll_ok;
    public LocalMediaLoader mediaLoader;
    public MediaPlayer mediaPlayer;
    public SeekBar musicSeekBar;
    public TextView picture_id_preview;
    public ImageView picture_left_back;
    public RecyclerView picture_recycler;
    public TextView picture_right;
    public TextView picture_title;
    public TextView picture_tv_img_num;
    public TextView picture_tv_ok;
    public PhotoPopupWindow popupWindow;
    public RelativeLayout rl_picture_title;
    public RxPermissions rxPermissions;
    public TextView tv_PlayPause;
    public TextView tv_Quit;
    public TextView tv_Stop;
    public TextView tv_empty;
    public TextView tv_musicStatus;
    public TextView tv_musicTime;
    public TextView tv_musicTotal;
    public List<LocalMedia> images = new ArrayList();
    public List<LocalMediaFolder> foldersList = new ArrayList();
    public Animation animation = null;
    public boolean anim = false;
    public boolean isPlayAudio = false;
    public Handler mHandler = new Handler() { // from class: com.luck.picture.lib.PictureSelectorActivity.1
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            int i = message.what;
            if (i == 0) {
                PictureSelectorActivity.this.showPleaseDialog();
            } else if (i == 1) {
                PictureSelectorActivity.this.dismissDialog();
            }
        }
    };
    public Handler handler = new Handler();
    public Runnable runnable = new Runnable() { // from class: com.luck.picture.lib.PictureSelectorActivity.7
        @Override // java.lang.Runnable
        public void run() {
            try {
                if (PictureSelectorActivity.this.mediaPlayer != null) {
                    PictureSelectorActivity.this.tv_musicTime.setText(DateUtils.timeParse(PictureSelectorActivity.this.mediaPlayer.getCurrentPosition()));
                    PictureSelectorActivity.this.musicSeekBar.setProgress(PictureSelectorActivity.this.mediaPlayer.getCurrentPosition());
                    PictureSelectorActivity.this.musicSeekBar.setMax(PictureSelectorActivity.this.mediaPlayer.getDuration());
                    PictureSelectorActivity.this.tv_musicTotal.setText(DateUtils.timeParse(PictureSelectorActivity.this.mediaPlayer.getDuration()));
                    PictureSelectorActivity.this.handler.postDelayed(PictureSelectorActivity.this.runnable, 200L);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    };

    /* loaded from: classes.dex */
    public class audioOnClick implements View.OnClickListener {
        public String path;

        public audioOnClick(String str) {
            this.path = str;
        }

        /* renamed from: a */
        public /* synthetic */ void m18697a() {
            PictureSelectorActivity.this.stop(this.path);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int id = view.getId();
            if (id == C1668R.C1671id.tv_PlayPause) {
                PictureSelectorActivity.this.playAudio();
            }
            if (id == C1668R.C1671id.tv_Stop) {
                PictureSelectorActivity.this.tv_musicStatus.setText(PictureSelectorActivity.this.getString(C1668R.string.picture_stop_audio));
                PictureSelectorActivity.this.tv_PlayPause.setText(PictureSelectorActivity.this.getString(C1668R.string.picture_play_audio));
                PictureSelectorActivity.this.stop(this.path);
            }
            if (id == C1668R.C1671id.tv_Quit) {
                PictureSelectorActivity pictureSelectorActivity = PictureSelectorActivity.this;
                pictureSelectorActivity.handler.removeCallbacks(pictureSelectorActivity.runnable);
                new Handler().postDelayed(new Runnable() { // from class: e.p.a.a.c
                    @Override // java.lang.Runnable
                    public final void run() {
                        PictureSelectorActivity.audioOnClick.this.m18697a();
                    }
                }, 30L);
                try {
                    if (PictureSelectorActivity.this.audioDialog != null && PictureSelectorActivity.this.audioDialog.isShowing()) {
                        PictureSelectorActivity.this.audioDialog.dismiss();
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
    }

    private void audioDialog(final String str) {
        this.audioDialog = new CustomDialog(this.mContext, -1, this.audioH, C1668R.C1672layout.picture_audio_dialog, C1668R.style.Theme_dialog);
        this.audioDialog.getWindow().setWindowAnimations(C1668R.style.Dialog_Audio_StyleAnim);
        this.tv_musicStatus = (TextView) this.audioDialog.findViewById(C1668R.C1671id.tv_musicStatus);
        this.tv_musicTime = (TextView) this.audioDialog.findViewById(C1668R.C1671id.tv_musicTime);
        this.musicSeekBar = (SeekBar) this.audioDialog.findViewById(C1668R.C1671id.musicSeekBar);
        this.tv_musicTotal = (TextView) this.audioDialog.findViewById(C1668R.C1671id.tv_musicTotal);
        this.tv_PlayPause = (TextView) this.audioDialog.findViewById(C1668R.C1671id.tv_PlayPause);
        this.tv_Stop = (TextView) this.audioDialog.findViewById(C1668R.C1671id.tv_Stop);
        this.tv_Quit = (TextView) this.audioDialog.findViewById(C1668R.C1671id.tv_Quit);
        this.handler.postDelayed(new Runnable() { // from class: e.p.a.a.d
            @Override // java.lang.Runnable
            public final void run() {
                PictureSelectorActivity.this.m18699c(str);
            }
        }, 30L);
        this.tv_PlayPause.setOnClickListener(new audioOnClick(str));
        this.tv_Stop.setOnClickListener(new audioOnClick(str));
        this.tv_Quit.setOnClickListener(new audioOnClick(str));
        this.musicSeekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: com.luck.picture.lib.PictureSelectorActivity.5
            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
                if (z) {
                    PictureSelectorActivity.this.mediaPlayer.seekTo(i);
                }
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStartTrackingTouch(SeekBar seekBar) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStopTrackingTouch(SeekBar seekBar) {
            }
        });
        this.audioDialog.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.luck.picture.lib.PictureSelectorActivity.6
            @Override // android.content.DialogInterface.OnDismissListener
            public void onDismiss(DialogInterface dialogInterface) {
                PictureSelectorActivity pictureSelectorActivity = PictureSelectorActivity.this;
                pictureSelectorActivity.handler.removeCallbacks(pictureSelectorActivity.runnable);
                new Handler().postDelayed(new Runnable() { // from class: com.luck.picture.lib.PictureSelectorActivity.6.1
                    @Override // java.lang.Runnable
                    public void run() {
                        DialogInterface$OnDismissListenerC16626 r0 = DialogInterface$OnDismissListenerC16626.this;
                        PictureSelectorActivity.this.stop(str);
                    }
                }, 30L);
                try {
                    if (PictureSelectorActivity.this.audioDialog != null && PictureSelectorActivity.this.audioDialog.isShowing()) {
                        PictureSelectorActivity.this.audioDialog.dismiss();
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
        this.handler.post(this.runnable);
        this.audioDialog.show();
    }

    private void cameraHandleResult(List<LocalMedia> list, LocalMedia localMedia, String str) {
        boolean startsWith = str.startsWith(PictureConfig.IMAGE);
        if (this.config.enableCrop && startsWith) {
            String str2 = this.cameraPath;
            this.originalPath = str2;
            startCrop(str2);
        } else if (!this.config.isCompress || !startsWith) {
            list.add(localMedia);
            onResult(list);
        } else {
            list.add(localMedia);
            compressImage(list);
            if (this.adapter != null) {
                this.images.add(0, localMedia);
                this.adapter.notifyDataSetChanged();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: initPlayer */
    public void m18699c(String str) {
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

    private void initView(Bundle bundle) {
        String str;
        String str2;
        this.rl_picture_title = (RelativeLayout) findViewById(C1668R.C1671id.rl_picture_title);
        this.picture_left_back = (ImageView) findViewById(C1668R.C1671id.picture_left_back);
        this.picture_title = (TextView) findViewById(C1668R.C1671id.picture_title);
        this.picture_right = (TextView) findViewById(C1668R.C1671id.picture_right);
        this.picture_tv_ok = (TextView) findViewById(C1668R.C1671id.picture_tv_ok);
        this.picture_id_preview = (TextView) findViewById(C1668R.C1671id.picture_id_preview);
        this.picture_tv_img_num = (TextView) findViewById(C1668R.C1671id.picture_tv_img_num);
        this.picture_recycler = (RecyclerView) findViewById(C1668R.C1671id.picture_recycler);
        this.id_ll_ok = (LinearLayout) findViewById(C1668R.C1671id.id_ll_ok);
        this.tv_empty = (TextView) findViewById(C1668R.C1671id.tv_empty);
        isNumComplete(this.numComplete);
        if (this.config.mimeType == PictureMimeType.ofAll()) {
            this.popupWindow = new PhotoPopupWindow(this);
            this.popupWindow.setOnItemClickListener(this);
        }
        this.picture_id_preview.setOnClickListener(this);
        int i = 8;
        if (this.config.mimeType == PictureMimeType.ofAudio()) {
            this.picture_id_preview.setVisibility(8);
            this.audioH = ScreenUtils.getScreenHeight(this.mContext) + ScreenUtils.getStatusBarHeight(this.mContext);
        } else {
            TextView textView = this.picture_id_preview;
            if (this.config.mimeType != 2) {
                i = 0;
            }
            textView.setVisibility(i);
        }
        this.picture_left_back.setOnClickListener(this);
        this.picture_right.setOnClickListener(this);
        this.id_ll_ok.setOnClickListener(this);
        this.picture_title.setOnClickListener(this);
        if (this.config.mimeType == PictureMimeType.ofAudio()) {
            str = getString(C1668R.string.picture_all_audio);
        } else {
            str = getString(C1668R.string.picture_camera_roll);
        }
        this.picture_title.setText(str);
        this.folderWindow = new FolderPopWindow(this, this.config.mimeType);
        this.folderWindow.setPictureTitleView(this.picture_title);
        this.folderWindow.setOnItemClickListener(this);
        this.picture_recycler.setHasFixedSize(true);
        this.picture_recycler.addItemDecoration(new GridSpacingItemDecoration(this.config.imageSpanCount, ScreenUtils.dip2px(this, 2.0f), false));
        this.picture_recycler.setLayoutManager(new GridLayoutManager(this, this.config.imageSpanCount));
        ((SimpleItemAnimator) this.picture_recycler.getItemAnimator()).setSupportsChangeAnimations(false);
        PictureSelectionConfig pictureSelectionConfig = this.config;
        this.mediaLoader = new LocalMediaLoader(this, pictureSelectionConfig.mimeType, pictureSelectionConfig.isGif, pictureSelectionConfig.videoMaxSecond, pictureSelectionConfig.videoMinSecond);
        this.rxPermissions.request("android.permission.READ_EXTERNAL_STORAGE").mo118a(new Observer<Boolean>() { // from class: com.luck.picture.lib.PictureSelectorActivity.3
            @Override // p481f.p482a.Observer
            public void onComplete() {
            }

            @Override // p481f.p482a.Observer
            public void onError(Throwable th) {
            }

            @Override // p481f.p482a.Observer
            public void onSubscribe(Disposable bVar) {
            }

            public void onNext(Boolean bool) {
                if (bool.booleanValue()) {
                    PictureSelectorActivity.this.mHandler.sendEmptyMessage(0);
                    PictureSelectorActivity.this.readLocalMedia();
                    return;
                }
                PictureSelectorActivity pictureSelectorActivity = PictureSelectorActivity.this;
                ToastManage.m18687s(pictureSelectorActivity.mContext, pictureSelectorActivity.getString(C1668R.string.picture_jurisdiction));
            }
        });
        TextView textView2 = this.tv_empty;
        if (this.config.mimeType == PictureMimeType.ofAudio()) {
            str2 = getString(C1668R.string.picture_audio_empty);
        } else {
            str2 = getString(C1668R.string.picture_empty);
        }
        textView2.setText(str2);
        StringUtils.tempTextFont(this.tv_empty, this.config.mimeType);
        if (bundle != null) {
            this.selectionMedias = PictureSelector.obtainSelectorList(bundle);
        }
        this.adapter = new PictureImageGridAdapter(this.mContext, this.config);
        this.adapter.setOnPhotoSelectChangedListener(this);
        this.adapter.bindSelectImages(this.selectionMedias);
        this.picture_recycler.setAdapter(this.adapter);
        String trim = this.picture_title.getText().toString().trim();
        PictureSelectionConfig pictureSelectionConfig2 = this.config;
        if (pictureSelectionConfig2.isCamera) {
            pictureSelectionConfig2.isCamera = StringUtils.isCamera(trim);
        }
    }

    private void isNumComplete(boolean z) {
        String str;
        TextView textView = this.picture_tv_ok;
        if (z) {
            int i = C1668R.string.picture_done_front_num;
            Object[] objArr = new Object[2];
            objArr[0] = 0;
            PictureSelectionConfig pictureSelectionConfig = this.config;
            objArr[1] = Integer.valueOf(pictureSelectionConfig.selectionMode == 1 ? 1 : pictureSelectionConfig.maxSelectNum);
            str = getString(i, objArr);
        } else {
            str = getString(C1668R.string.picture_please_select);
        }
        textView.setText(str);
        if (!z) {
            this.animation = AnimationUtils.loadAnimation(this, C1668R.C1669anim.modal_in);
        }
        this.animation = z ? null : AnimationUtils.loadAnimation(this, C1668R.C1669anim.modal_in);
    }

    private void manualSaveFolder(LocalMedia localMedia) {
        try {
            createNewFolder(this.foldersList);
            LocalMediaFolder imageFolder = getImageFolder(localMedia.getPath(), this.foldersList);
            LocalMediaFolder localMediaFolder = this.foldersList.size() > 0 ? this.foldersList.get(0) : null;
            if (localMediaFolder != null && imageFolder != null) {
                localMediaFolder.setFirstImagePath(localMedia.getPath());
                localMediaFolder.setImages(this.images);
                localMediaFolder.setImageNum(localMediaFolder.getImageNum() + 1);
                imageFolder.setImageNum(imageFolder.getImageNum() + 1);
                imageFolder.getImages().add(0, localMedia);
                imageFolder.setFirstImagePath(this.cameraPath);
                this.folderWindow.bindFolder(this.foldersList);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void multiCropHandleResult(Intent intent) {
        ArrayList arrayList = new ArrayList();
        for (CutInfo cutInfo : UCropMulti.getOutput(intent)) {
            LocalMedia localMedia = new LocalMedia();
            String createImageType = PictureMimeType.createImageType(cutInfo.getPath());
            localMedia.setCut(true);
            localMedia.setPath(cutInfo.getPath());
            localMedia.setCutPath(cutInfo.getCutPath());
            localMedia.setPictureType(createImageType);
            localMedia.setMimeType(this.config.mimeType);
            arrayList.add(localMedia);
        }
        handlerResult(arrayList);
    }

    private Uri parUri(File file) {
        String str = getPackageName() + ".provider";
        if (Build.VERSION.SDK_INT > 23) {
            return FileProvider.getUriForFile(this.mContext, str, file);
        }
        return Uri.fromFile(file);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void playAudio() {
        MediaPlayer mediaPlayer = this.mediaPlayer;
        if (mediaPlayer != null) {
            this.musicSeekBar.setProgress(mediaPlayer.getCurrentPosition());
            this.musicSeekBar.setMax(this.mediaPlayer.getDuration());
        }
        if (this.tv_PlayPause.getText().toString().equals(getString(C1668R.string.picture_play_audio))) {
            this.tv_PlayPause.setText(getString(C1668R.string.picture_pause_audio));
            this.tv_musicStatus.setText(getString(C1668R.string.picture_play_audio));
            playOrPause();
        } else {
            this.tv_PlayPause.setText(getString(C1668R.string.picture_play_audio));
            this.tv_musicStatus.setText(getString(C1668R.string.picture_pause_audio));
            playOrPause();
        }
        if (!this.isPlayAudio) {
            this.handler.post(this.runnable);
            this.isPlayAudio = true;
        }
    }

    @RequiresApi(api = 26)
    private void requestCamera(Intent intent) {
        String str;
        int i;
        String str2;
        int lastImageId;
        ArrayList arrayList = new ArrayList();
        if (this.config.mimeType == PictureMimeType.ofAudio()) {
            this.cameraPath = getAudioPath(intent);
        }
        File file = new File(this.cameraPath);
        sendBroadcast(new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE", Uri.fromFile(file)));
        boolean checkedAndroid_Q = SdkVersionUtils.checkedAndroid_Q();
        if (checkedAndroid_Q) {
            str = PictureMimeType.fileToType(new File(PictureFileUtils.getPath(getApplicationContext(), Uri.parse(this.cameraPath))));
        } else {
            str = PictureMimeType.fileToType(file);
        }
        if (this.config.mimeType != PictureMimeType.ofAudio()) {
            rotateImage(PictureFileUtils.readPictureDegree(file.getAbsolutePath()), file);
        }
        LocalMedia localMedia = new LocalMedia();
        localMedia.setPath(this.cameraPath);
        boolean startsWith = str.startsWith("video");
        int i2 = 0;
        if (!startsWith || !checkedAndroid_Q) {
            i = startsWith ? PictureMimeType.getLocalVideoDuration(this.cameraPath) : 0;
        } else {
            i = PictureMimeType.getLocalVideoDurationToAndroidQ(getApplicationContext(), this.cameraPath);
        }
        if (this.config.mimeType == PictureMimeType.ofAudio()) {
            i = PictureMimeType.getLocalVideoDuration(this.cameraPath);
            str2 = "audio/mpeg";
        } else if (startsWith) {
            str2 = PictureMimeType.createVideoType(getApplicationContext(), this.cameraPath);
        } else {
            str2 = PictureMimeType.createImageType(this.cameraPath);
        }
        localMedia.setPictureType(str2);
        localMedia.setDuration(i);
        localMedia.setMimeType(this.config.mimeType);
        if (this.config.camera) {
            cameraHandleResult(arrayList, localMedia, str);
        } else {
            this.images.add(0, localMedia);
            PictureImageGridAdapter pictureImageGridAdapter = this.adapter;
            if (pictureImageGridAdapter != null) {
                List<LocalMedia> selectedImages = pictureImageGridAdapter.getSelectedImages();
                if (selectedImages.size() < this.config.maxSelectNum) {
                    if (PictureMimeType.mimeToEqual(selectedImages.size() > 0 ? selectedImages.get(0).getPictureType() : "", localMedia.getPictureType()) || selectedImages.size() == 0) {
                        int size = selectedImages.size();
                        PictureSelectionConfig pictureSelectionConfig = this.config;
                        if (size < pictureSelectionConfig.maxSelectNum) {
                            if (pictureSelectionConfig.selectionMode == 1) {
                                singleRadioMediaImage();
                            }
                            selectedImages.add(localMedia);
                            this.adapter.bindSelectImages(selectedImages);
                        }
                    }
                }
                this.adapter.notifyDataSetChanged();
            }
        }
        if (this.adapter != null) {
            manualSaveFolder(localMedia);
            TextView textView = this.tv_empty;
            if (this.images.size() > 0) {
                i2 = 4;
            }
            textView.setVisibility(i2);
        }
        if (this.config.mimeType != PictureMimeType.ofAudio() && (lastImageId = getLastImageId(startsWith)) != -1) {
            removeImage(lastImageId, startsWith);
        }
    }

    private void singleCropHandleResult(Intent intent) {
        ArrayList arrayList = new ArrayList();
        String path = UCrop.getOutput(intent).getPath();
        PictureImageGridAdapter pictureImageGridAdapter = this.adapter;
        if (pictureImageGridAdapter != null) {
            List<LocalMedia> selectedImages = pictureImageGridAdapter.getSelectedImages();
            LocalMedia localMedia = (selectedImages == null || selectedImages.size() <= 0) ? null : selectedImages.get(0);
            if (localMedia != null) {
                this.originalPath = localMedia.getPath();
                LocalMedia localMedia2 = new LocalMedia(this.originalPath, localMedia.getDuration(), false, localMedia.getPosition(), localMedia.getNum(), this.config.mimeType);
                localMedia2.setCutPath(path);
                localMedia2.setCut(true);
                localMedia2.setPictureType(PictureMimeType.createImageType(path));
                arrayList.add(localMedia2);
                handlerResult(arrayList);
                return;
            }
            return;
        }
        PictureSelectionConfig pictureSelectionConfig = this.config;
        if (pictureSelectionConfig.camera) {
            LocalMedia localMedia3 = new LocalMedia(this.cameraPath, 0L, false, pictureSelectionConfig.isCamera ? 1 : 0, 0, pictureSelectionConfig.mimeType);
            localMedia3.setCut(true);
            localMedia3.setCutPath(path);
            localMedia3.setPictureType(PictureMimeType.createImageType(path));
            arrayList.add(localMedia3);
            handlerResult(arrayList);
        }
    }

    private void singleRadioMediaImage() {
        List<LocalMedia> selectedImages;
        PictureImageGridAdapter pictureImageGridAdapter = this.adapter;
        if (pictureImageGridAdapter != null && (selectedImages = pictureImageGridAdapter.getSelectedImages()) != null && selectedImages.size() > 0) {
            selectedImages.clear();
        }
    }

    public void changeImageNumber(List<LocalMedia> list) {
        String pictureType = list.size() > 0 ? list.get(0).getPictureType() : "";
        int i = 8;
        if (this.config.mimeType == PictureMimeType.ofAudio()) {
            this.picture_id_preview.setVisibility(8);
        } else {
            boolean isVideo = PictureMimeType.isVideo(pictureType);
            boolean z = this.config.mimeType == 2;
            TextView textView = this.picture_id_preview;
            if (!isVideo && !z) {
                i = 0;
            }
            textView.setVisibility(i);
        }
        if (list.size() != 0) {
            this.id_ll_ok.setEnabled(true);
            this.picture_id_preview.setEnabled(true);
            this.picture_id_preview.setSelected(true);
            this.picture_tv_ok.setSelected(true);
            if (this.numComplete) {
                TextView textView2 = this.picture_tv_ok;
                int i2 = C1668R.string.picture_done_front_num;
                Object[] objArr = new Object[2];
                objArr[0] = Integer.valueOf(list.size());
                PictureSelectionConfig pictureSelectionConfig = this.config;
                objArr[1] = Integer.valueOf(pictureSelectionConfig.selectionMode == 1 ? 1 : pictureSelectionConfig.maxSelectNum);
                textView2.setText(getString(i2, objArr));
                return;
            }
            if (!this.anim) {
                this.picture_tv_img_num.startAnimation(this.animation);
            }
            this.picture_tv_img_num.setVisibility(0);
            this.picture_tv_img_num.setText(String.valueOf(list.size()));
            this.picture_tv_ok.setText(getString(C1668R.string.picture_completed));
            this.anim = false;
            return;
        }
        this.id_ll_ok.setEnabled(false);
        this.picture_id_preview.setEnabled(false);
        this.picture_id_preview.setSelected(false);
        this.picture_tv_ok.setSelected(false);
        if (this.numComplete) {
            TextView textView3 = this.picture_tv_ok;
            int i3 = C1668R.string.picture_done_front_num;
            Object[] objArr2 = new Object[2];
            objArr2[0] = 0;
            PictureSelectionConfig pictureSelectionConfig2 = this.config;
            objArr2[1] = Integer.valueOf(pictureSelectionConfig2.selectionMode == 1 ? 1 : pictureSelectionConfig2.maxSelectNum);
            textView3.setText(getString(i3, objArr2));
            return;
        }
        this.picture_tv_img_num.setVisibility(4);
        this.picture_tv_ok.setText(getString(C1668R.string.picture_please_select));
    }

    /* renamed from: d */
    public /* synthetic */ void m18698d(List list) {
        int i = 0;
        if (list.size() > 0) {
            this.foldersList = list;
            LocalMediaFolder localMediaFolder = (LocalMediaFolder) list.get(0);
            localMediaFolder.setChecked(true);
            List<LocalMedia> images = localMediaFolder.getImages();
            if (images.size() >= this.images.size()) {
                this.images = images;
                this.folderWindow.bindFolder(list);
            }
        }
        if (this.adapter != null) {
            if (this.images == null) {
                this.images = new ArrayList();
            }
            this.adapter.bindImagesData(this.images);
            TextView textView = this.tv_empty;
            if (this.images.size() > 0) {
                i = 4;
            }
            textView.setVisibility(i);
        }
        this.mHandler.sendEmptyMessage(1);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void eventBus(EventEntity eventEntity) {
        int i = eventEntity.what;
        boolean z = false;
        if (i == 2771) {
            List<LocalMedia> list = eventEntity.medias;
            if (list.size() > 0) {
                String pictureType = list.get(0).getPictureType();
                if (!this.config.isCompress || !pictureType.startsWith(PictureConfig.IMAGE)) {
                    onResult(list);
                } else {
                    compressImage(list);
                }
            }
        } else if (i == 2774) {
            List<LocalMedia> list2 = eventEntity.medias;
            if (list2.size() > 0) {
                z = true;
            }
            this.anim = z;
            int i2 = eventEntity.position;
            this.adapter.bindSelectImages(list2);
            this.adapter.notifyItemChanged(i2);
        }
    }

    @Override // android.support.p001v4.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        if (i2 == -1) {
            if (i == 69) {
                singleCropHandleResult(intent);
            } else if (i == 609) {
                multiCropHandleResult(intent);
            } else if (i == 909) {
                requestCamera(intent);
            }
        } else if (i2 == 0) {
            if (this.config.camera) {
                closeActivity();
            }
        } else if (i2 == 96) {
            ToastManage.m18687s(this.mContext, ((Throwable) intent.getSerializableExtra("com.yalantis.ucrop.Error")).getMessage());
        }
    }

    @Override // android.support.p001v4.app.FragmentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
        closeActivity();
    }

    @Override // com.luck.picture.lib.adapter.PictureImageGridAdapter.OnPhotoSelectChangedListener
    public void onChange(List<LocalMedia> list) {
        changeImageNumber(list);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id == C1668R.C1671id.picture_left_back || id == C1668R.C1671id.picture_right) {
            if (this.folderWindow.isShowing()) {
                this.folderWindow.dismiss();
            } else {
                closeActivity();
            }
        }
        if (id == C1668R.C1671id.picture_title) {
            if (this.folderWindow.isShowing()) {
                this.folderWindow.dismiss();
            } else {
                List<LocalMedia> list = this.images;
                if (list != null && list.size() > 0) {
                    this.folderWindow.showAsDropDown(this.rl_picture_title);
                    this.folderWindow.notifyDataCheckedStatus(this.adapter.getSelectedImages());
                }
            }
        }
        if (id == C1668R.C1671id.picture_id_preview) {
            List<LocalMedia> selectedImages = this.adapter.getSelectedImages();
            ArrayList arrayList = new ArrayList();
            for (LocalMedia localMedia : selectedImages) {
                arrayList.add(localMedia);
            }
            Bundle bundle = new Bundle();
            bundle.putSerializable(PictureConfig.EXTRA_PREVIEW_SELECT_LIST, arrayList);
            bundle.putSerializable(PictureConfig.EXTRA_SELECT_LIST, (Serializable) selectedImages);
            bundle.putBoolean(PictureConfig.EXTRA_BOTTOM_PREVIEW, true);
            startActivity(PicturePreviewActivity.class, bundle, this.config.selectionMode == 1 ? 69 : UCropMulti.REQUEST_MULTI_CROP);
            overridePendingTransition(C1668R.C1669anim.f4014a5, 0);
        }
        if (id == C1668R.C1671id.id_ll_ok) {
            List<LocalMedia> selectedImages2 = this.adapter.getSelectedImages();
            LocalMedia localMedia2 = selectedImages2.size() > 0 ? selectedImages2.get(0) : null;
            String pictureType = localMedia2 != null ? localMedia2.getPictureType() : "";
            int size = selectedImages2.size();
            boolean startsWith = pictureType.startsWith(PictureConfig.IMAGE);
            PictureSelectionConfig pictureSelectionConfig = this.config;
            int i = pictureSelectionConfig.minSelectNum;
            if (i <= 0 || pictureSelectionConfig.selectionMode != 2 || size >= i) {
                PictureSelectionConfig pictureSelectionConfig2 = this.config;
                if (!pictureSelectionConfig2.enableCrop || !startsWith) {
                    if (!this.config.isCompress || !startsWith) {
                        onResult(selectedImages2);
                    } else {
                        compressImage(selectedImages2);
                    }
                } else if (pictureSelectionConfig2.selectionMode == 1) {
                    this.originalPath = localMedia2.getPath();
                    startCrop(this.originalPath);
                } else {
                    ArrayList<String> arrayList2 = new ArrayList<>();
                    for (LocalMedia localMedia3 : selectedImages2) {
                        arrayList2.add(localMedia3.getPath());
                    }
                    startCrop(arrayList2);
                }
            } else {
                ToastManage.m18687s(this.mContext, startsWith ? getString(C1668R.string.picture_min_img_num, new Object[]{Integer.valueOf(i)}) : getString(C1668R.string.picture_min_video_num, new Object[]{Integer.valueOf(i)}));
            }
        }
    }

    @Override // com.luck.picture.lib.PictureBaseActivity, android.support.p001v4.app.FragmentActivity, android.support.p001v4.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (!RxBus.getDefault().isRegistered(this)) {
            RxBus.getDefault().register(this);
        }
        this.rxPermissions = new RxPermissions(this);
        if (this.config.camera) {
            if (bundle == null) {
                this.rxPermissions.request("android.permission.READ_EXTERNAL_STORAGE").mo118a(new Observer<Boolean>() { // from class: com.luck.picture.lib.PictureSelectorActivity.2
                    @Override // p481f.p482a.Observer
                    public void onComplete() {
                    }

                    @Override // p481f.p482a.Observer
                    public void onError(Throwable th) {
                    }

                    @Override // p481f.p482a.Observer
                    public void onSubscribe(Disposable bVar) {
                    }

                    public void onNext(Boolean bool) {
                        if (bool.booleanValue()) {
                            PictureSelectorActivity.this.onTakePhoto();
                            return;
                        }
                        PictureSelectorActivity pictureSelectorActivity = PictureSelectorActivity.this;
                        ToastManage.m18687s(pictureSelectorActivity.mContext, pictureSelectorActivity.getString(C1668R.string.picture_camera));
                        PictureSelectorActivity.this.closeActivity();
                    }
                });
            }
            getWindow().setFlags(1024, 1024);
            setContentView(C1668R.C1672layout.picture_empty);
            return;
        }
        setContentView(C1668R.C1672layout.picture_selector);
        initView(bundle);
    }

    @Override // com.luck.picture.lib.PictureBaseActivity, android.support.p001v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        Handler handler;
        super.onDestroy();
        if (RxBus.getDefault().isRegistered(this)) {
            RxBus.getDefault().unregister(this);
        }
        ImagesObservable.getInstance().clearLocalMedia();
        Animation animation = this.animation;
        if (animation != null) {
            animation.cancel();
            this.animation = null;
        }
        if (this.mediaPlayer != null && (handler = this.handler) != null) {
            handler.removeCallbacks(this.runnable);
            this.mediaPlayer.release();
            this.mediaPlayer = null;
        }
    }

    @Override // com.luck.picture.lib.adapter.PictureAlbumDirectoryAdapter.OnItemClickListener
    public void onItemClick(String str, List<LocalMedia> list) {
        boolean isCamera = StringUtils.isCamera(str);
        if (!this.config.isCamera) {
            isCamera = false;
        }
        this.adapter.setShowCamera(isCamera);
        this.picture_title.setText(str);
        this.adapter.bindImagesData(list);
        this.folderWindow.dismiss();
    }

    @Override // com.luck.picture.lib.adapter.PictureImageGridAdapter.OnPhotoSelectChangedListener
    public void onPictureClick(LocalMedia localMedia, int i) {
        startPreview(this.adapter.getImages(), i);
    }

    @Override // com.luck.picture.lib.PictureBaseActivity, android.support.p001v4.app.FragmentActivity, android.support.p001v4.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        PictureImageGridAdapter pictureImageGridAdapter = this.adapter;
        if (pictureImageGridAdapter != null) {
            PictureSelector.saveSelectorList(bundle, pictureImageGridAdapter.getSelectedImages());
        }
    }

    @Override // com.luck.picture.lib.adapter.PictureImageGridAdapter.OnPhotoSelectChangedListener
    public void onTakePhoto() {
        this.rxPermissions.request("android.permission.CAMERA").mo118a(new Observer<Boolean>() { // from class: com.luck.picture.lib.PictureSelectorActivity.8
            @Override // p481f.p482a.Observer
            public void onComplete() {
            }

            @Override // p481f.p482a.Observer
            public void onError(Throwable th) {
            }

            @Override // p481f.p482a.Observer
            public void onSubscribe(Disposable bVar) {
            }

            public void onNext(Boolean bool) {
                if (bool.booleanValue()) {
                    PictureSelectorActivity.this.startCamera();
                    return;
                }
                PictureSelectorActivity pictureSelectorActivity = PictureSelectorActivity.this;
                ToastManage.m18687s(pictureSelectorActivity.mContext, pictureSelectorActivity.getString(C1668R.string.picture_camera));
                PictureSelectorActivity pictureSelectorActivity2 = PictureSelectorActivity.this;
                if (pictureSelectorActivity2.config.camera) {
                    pictureSelectorActivity2.closeActivity();
                }
            }
        });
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

    public void readLocalMedia() {
        this.mediaLoader.loadAllMedia(new LocalMediaLoader.LocalMediaLoadListener() { // from class: e.p.a.a.e
            @Override // com.luck.picture.lib.model.LocalMediaLoader.LocalMediaLoadListener
            public final void loadComplete(List list) {
                PictureSelectorActivity.this.m18698d(list);
            }
        });
    }

    public void startCamera() {
        if (!DoubleUtils.isFastDoubleClick() || this.config.camera) {
            int i = this.config.mimeType;
            if (i == 0) {
                PhotoPopupWindow photoPopupWindow = this.popupWindow;
                if (photoPopupWindow != null) {
                    if (photoPopupWindow.isShowing()) {
                        this.popupWindow.dismiss();
                    }
                    this.popupWindow.showAsDropDown(this.rl_picture_title);
                    return;
                }
                startOpenCamera();
            } else if (i == 1) {
                startOpenCamera();
            } else if (i == 2) {
                startOpenCameraVideo();
            } else if (i == 3) {
                startOpenCameraAudio();
            }
        }
    }

    public void startOpenCamera() {
        Uri uri;
        Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
        if (intent.resolveActivity(getPackageManager()) != null) {
            if (SdkVersionUtils.checkedAndroid_Q()) {
                uri = PhotoTools.createImagePathUri(getApplicationContext());
                this.cameraPath = uri.toString();
            } else {
                int i = this.config.mimeType;
                if (i == 0) {
                    i = 1;
                }
                File createCameraFile = PictureFileUtils.createCameraFile(getApplicationContext(), i, this.outputCameraPath, this.config.suffixType);
                this.cameraPath = createCameraFile.getAbsolutePath();
                uri = parUri(createCameraFile);
            }
            intent.putExtra("output", uri);
            startActivityForResult(intent, 909);
        }
    }

    public void startOpenCameraAudio() {
        this.rxPermissions.request("android.permission.RECORD_AUDIO").mo118a(new Observer<Boolean>() { // from class: com.luck.picture.lib.PictureSelectorActivity.4
            @Override // p481f.p482a.Observer
            public void onComplete() {
            }

            @Override // p481f.p482a.Observer
            public void onError(Throwable th) {
            }

            @Override // p481f.p482a.Observer
            public void onSubscribe(Disposable bVar) {
            }

            public void onNext(Boolean bool) {
                if (bool.booleanValue()) {
                    Intent intent = new Intent("android.provider.MediaStore.RECORD_SOUND");
                    if (intent.resolveActivity(PictureSelectorActivity.this.getPackageManager()) != null) {
                        PictureSelectorActivity.this.startActivityForResult(intent, 909);
                        return;
                    }
                    return;
                }
                PictureSelectorActivity pictureSelectorActivity = PictureSelectorActivity.this;
                ToastManage.m18687s(pictureSelectorActivity.mContext, pictureSelectorActivity.getString(C1668R.string.picture_audio));
            }
        });
    }

    public void startOpenCameraVideo() {
        Uri uri;
        Intent intent = new Intent("android.media.action.VIDEO_CAPTURE");
        if (intent.resolveActivity(getPackageManager()) != null) {
            if (SdkVersionUtils.checkedAndroid_Q()) {
                uri = PhotoTools.createImageVideoUri(getApplicationContext());
                this.cameraPath = uri.toString();
            } else {
                Context applicationContext = getApplicationContext();
                int i = this.config.mimeType;
                if (i == 0) {
                    i = 2;
                }
                File createCameraFile = PictureFileUtils.createCameraFile(applicationContext, i, this.outputCameraPath, this.config.suffixType);
                this.cameraPath = createCameraFile.getAbsolutePath();
                uri = parUri(createCameraFile);
            }
            intent.putExtra("output", uri);
            intent.putExtra("android.intent.extra.durationLimit", this.config.recordVideoSecond);
            intent.putExtra("android.intent.extra.videoQuality", this.config.videoQuality);
            startActivityForResult(intent, 909);
        }
    }

    public void startPreview(List<LocalMedia> list, int i) {
        LocalMedia localMedia = list.get(i);
        String pictureType = localMedia.getPictureType();
        Bundle bundle = new Bundle();
        ArrayList arrayList = new ArrayList();
        int isPictureType = PictureMimeType.isPictureType(pictureType);
        if (isPictureType == 1) {
            List<LocalMedia> selectedImages = this.adapter.getSelectedImages();
            ImagesObservable.getInstance().saveLocalMedia(list);
            bundle.putSerializable(PictureConfig.EXTRA_SELECT_LIST, (Serializable) selectedImages);
            bundle.putInt(PictureConfig.EXTRA_POSITION, i);
            startActivity(PicturePreviewActivity.class, bundle, this.config.selectionMode == 1 ? 69 : UCropMulti.REQUEST_MULTI_CROP);
            overridePendingTransition(C1668R.C1669anim.f4014a5, 0);
        } else if (isPictureType != 2) {
            if (isPictureType == 3) {
                if (this.config.selectionMode == 1) {
                    arrayList.add(localMedia);
                    onResult(arrayList);
                    return;
                }
                audioDialog(localMedia.getPath());
            }
        } else if (this.config.selectionMode == 1) {
            arrayList.add(localMedia);
            onResult(arrayList);
        } else {
            bundle.putString("video_path", localMedia.getPath());
            startActivity(PictureVideoPlayActivity.class, bundle);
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
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    @Override // com.luck.picture.lib.widget.PhotoPopupWindow.OnItemClickListener
    public void onItemClick(int i) {
        if (i == 0) {
            startOpenCamera();
        } else if (i == 1) {
            startOpenCameraVideo();
        }
    }
}
