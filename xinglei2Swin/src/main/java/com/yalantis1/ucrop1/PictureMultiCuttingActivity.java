package com.yalantis1.ucrop1;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.RelativeLayout.LayoutParams;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.LayoutManager;
import androidx.recyclerview.widget.SimpleItemAnimator;
import com.yalantis.ucrop1.R;
import com.yalantis1.ucrop1.PicturePhotoGalleryAdapter.OnItemClickListener;
import com.yalantis1.ucrop1.UCrop.Options;
import com.yalantis1.ucrop1.model.CutInfo;
import com.yalantis1.ucrop1.util.FileUtils;
import com.yalantis1.ucrop1.util.MimeType;
import com.yalantis1.ucrop1.util.ScreenUtils;
import java.io.File;
import java.util.ArrayList;

public class PictureMultiCuttingActivity extends UCropActivity {
    private static final int MIN_NUM = 1;
    private int cutIndex;
    private boolean isAnimation;
    private boolean isCamera;
    private boolean isWithVideoImage;
    private ArrayList<CutInfo> list;
    private PicturePhotoGalleryAdapter mAdapter;
    private RecyclerView mRecyclerView;
    private int oldCutIndex;
    private String renameCropFilename;

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        bundle = getIntent();
        this.renameCropFilename = bundle.getStringExtra(Options.EXTRA_RENAME_CROP_FILENAME);
        this.isCamera = bundle.getBooleanExtra(Options.EXTRA_CAMERA, false);
        this.isWithVideoImage = bundle.getBooleanExtra(Options.EXTRA_WITH_VIDEO_IMAGE, false);
        this.list = getIntent().getParcelableArrayListExtra(Options.EXTRA_CUT_CROP);
        this.isAnimation = getIntent().getBooleanExtra(Options.EXTRA_MULTIPLE_RECYCLERANIMATION, true);
        bundle = this.list;
        if (bundle != null) {
            if (bundle.size() != null) {
                if (this.list.size() > 1) {
                    initLoadCutData();
                    addPhotoRecyclerView();
                }
                return;
            }
        }
        onBackPressed();
    }

    private void addPhotoRecyclerView() {
        boolean booleanExtra = getIntent().getBooleanExtra(Options.EXTRA_SKIP_MULTIPLE_CROP, true);
        this.mRecyclerView = new RecyclerView(this);
        this.mRecyclerView.setId(R.id.id_recycler);
        this.mRecyclerView.setBackgroundColor(ContextCompat.getColor(this, R.color.ucrop_color_widget_background));
        this.mRecyclerView.setLayoutParams(new LayoutParams(-1, ScreenUtils.dip2px(this, 80.0f)));
        LayoutManager linearLayoutManager = new LinearLayoutManager(this);
        linearLayoutManager.setOrientation(0);
        if (this.isAnimation) {
            this.mRecyclerView.setLayoutAnimation(AnimationUtils.loadLayoutAnimation(getApplicationContext(), R.anim.ucrop_layout_animation_fall_down));
        }
        this.mRecyclerView.setLayoutManager(linearLayoutManager);
        ((SimpleItemAnimator) this.mRecyclerView.getItemAnimator()).setSupportsChangeAnimations(false);
        resetCutDataStatus();
        ((CutInfo) this.list.get(this.cutIndex)).setCut(true);
        this.mAdapter = new PicturePhotoGalleryAdapter(this, this.list);
        this.mRecyclerView.setAdapter(this.mAdapter);
        if (booleanExtra) {
            this.mAdapter.setOnItemClickListener(new OnItemClickListener() {
                public void onItemClick(int i, View view) {
                    if (MimeType.isHasVideo(((CutInfo) PictureMultiCuttingActivity.this.list.get(i)).getMimeType()) == null && PictureMultiCuttingActivity.this.cutIndex != i) {
                        PictureMultiCuttingActivity.this.resetLastCropStatus();
                        PictureMultiCuttingActivity.this.cutIndex = i;
                        i = PictureMultiCuttingActivity.this;
                        i.oldCutIndex = i.cutIndex;
                        PictureMultiCuttingActivity.this.resetCutData();
                    }
                }
            });
        }
        this.uCropPhotoBox.addView(this.mRecyclerView);
        changeLayoutParams(this.mShowBottomControls);
        ((LayoutParams) ((FrameLayout) findViewById(R.id.ucrop_frame)).getLayoutParams()).addRule(2, R.id.id_recycler);
        ((LayoutParams) this.mRecyclerView.getLayoutParams()).addRule(2, R.id.controls_wrapper);
    }

    protected void resetCutData() {
        Parcelable fromFile;
        String stringBuilder;
        this.uCropPhotoBox.removeView(this.mRecyclerView);
        View view = this.mBlockingView;
        if (view != null) {
            this.uCropPhotoBox.removeView(view);
        }
        setContentView(R.layout.ucrop_activity_photobox1);
        this.uCropPhotoBox = (RelativeLayout) findViewById(R.id.ucrop_photobox);
        addBlockingView();
        Intent intent = getIntent();
        Bundle extras = intent.getExtras();
        if (extras == null) {
            extras = new Bundle();
        }
        CutInfo cutInfo = (CutInfo) this.list.get(this.cutIndex);
        String path = cutInfo.getPath();
        boolean isHttp = MimeType.isHttp(path);
        String lastImgType = MimeType.getLastImgType(MimeType.isContent(path) ? FileUtils.getPath(this, Uri.parse(path)) : path);
        if (TextUtils.isEmpty(cutInfo.getAndroidQToPath())) {
            if (!isHttp) {
                if (!MimeType.isContent(path)) {
                    fromFile = Uri.fromFile(new File(path));
                }
            }
            fromFile = Uri.parse(path);
        } else {
            fromFile = Uri.fromFile(new File(cutInfo.getAndroidQToPath()));
        }
        extras.putParcelable(UCrop.EXTRA_INPUT_URI, fromFile);
        File externalFilesDir = Environment.getExternalStorageState().equals("mounted") ? getExternalFilesDir(Environment.DIRECTORY_PICTURES) : getCacheDir();
        if (TextUtils.isEmpty(this.renameCropFilename)) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append(FileUtils.getCreateFileName("IMG_CROP_"));
            stringBuilder2.append(lastImgType);
            stringBuilder = stringBuilder2.toString();
        } else {
            stringBuilder = this.isCamera ? this.renameCropFilename : FileUtils.rename(this.renameCropFilename);
        }
        extras.putParcelable(UCrop.EXTRA_OUTPUT_URI, Uri.fromFile(new File(externalFilesDir, stringBuilder)));
        intent.putExtras(extras);
        setupViews(intent);
        refreshPhotoRecyclerData();
        setImageData(intent);
        setInitialState();
        double dip2px = (double) (this.cutIndex * ScreenUtils.dip2px(this, 60.0f));
        int i = this.mScreenWidth;
        double d = (double) i;
        Double.isNaN(d);
        if (dip2px > d * 0.8d) {
            this.mRecyclerView.scrollBy(ScreenUtils.dip2px(this, 60.0f), 0);
            return;
        }
        double d2 = (double) i;
        Double.isNaN(d2);
        if (dip2px < d2 * 0.4d) {
            this.mRecyclerView.scrollBy(ScreenUtils.dip2px(this, -60.0f), 0);
        }
    }

    private void refreshPhotoRecyclerData() {
        resetCutDataStatus();
        ((CutInfo) this.list.get(this.cutIndex)).setCut(true);
        this.mAdapter.notifyItemChanged(this.cutIndex);
        this.uCropPhotoBox.addView(this.mRecyclerView);
        changeLayoutParams(this.mShowBottomControls);
        ((LayoutParams) ((FrameLayout) findViewById(R.id.ucrop_frame)).getLayoutParams()).addRule(2, R.id.id_recycler);
        ((LayoutParams) this.mRecyclerView.getLayoutParams()).addRule(2, R.id.controls_wrapper);
    }

    private void resetLastCropStatus() {
        int size = this.list.size();
        if (size > 1) {
            int i = this.oldCutIndex;
            if (size > i) {
                ((CutInfo) this.list.get(i)).setCut(false);
                this.mAdapter.notifyItemChanged(this.cutIndex);
            }
        }
    }

    private void resetCutDataStatus() {
        int size = this.list.size();
        for (int i = 0; i < size; i++) {
            ((CutInfo) this.list.get(i)).setCut(false);
        }
    }

    private void initLoadCutData() {
        ArrayList arrayList = this.list;
        if (arrayList != null) {
            if (arrayList.size() != 0) {
                int size = this.list.size();
                if (this.isWithVideoImage) {
                    getIndex(size);
                }
                for (int i = 0; i < size; i++) {
                    CutInfo cutInfo = (CutInfo) this.list.get(i);
                    if (MimeType.isHttp(cutInfo.getPath())) {
                        Object path = ((CutInfo) this.list.get(i)).getPath();
                        Object lastImgType = MimeType.getLastImgType(path);
                        if (!TextUtils.isEmpty(path)) {
                            if (!TextUtils.isEmpty(lastImgType)) {
                                File externalFilesDir = Environment.getExternalStorageState().equals("mounted") ? getExternalFilesDir(Environment.DIRECTORY_PICTURES) : getCacheDir();
                                StringBuilder stringBuilder = new StringBuilder();
                                stringBuilder.append("temporary_thumbnail_");
                                stringBuilder.append(i);
                                stringBuilder.append(lastImgType);
                                File file = new File(externalFilesDir, stringBuilder.toString());
                                cutInfo.setMimeType(MimeType.getImageMimeType(path));
                                cutInfo.setHttpOutUri(Uri.fromFile(file));
                            }
                        }
                    }
                }
                return;
            }
        }
        onBackPressed();
    }

    private void getIndex(int i) {
        int i2 = 0;
        while (i2 < i) {
            CutInfo cutInfo = (CutInfo) this.list.get(i2);
            if (cutInfo == null || !MimeType.isHasImage(cutInfo.getMimeType())) {
                i2++;
            } else {
                this.cutIndex = i2;
                return;
            }
        }
    }

    private void changeLayoutParams(boolean z) {
        if (this.mRecyclerView.getLayoutParams() != null) {
            if (z) {
                ((LayoutParams) this.mRecyclerView.getLayoutParams()).addRule(12, 0);
                ((LayoutParams) this.mRecyclerView.getLayoutParams()).addRule(2, R.id.wrapper_controls);
            } else {
                ((LayoutParams) this.mRecyclerView.getLayoutParams()).addRule(12);
                ((LayoutParams) this.mRecyclerView.getLayoutParams()).addRule(2, 0);
            }
        }
    }

    protected void setResultUri(Uri uri, float f, int i, int i2, int i3, int i4) {
        try {
            if (this.list.size() < this.cutIndex) {
                onBackPressed();
                return;
            }
            CutInfo cutInfo = (CutInfo) this.list.get(this.cutIndex);
            cutInfo.setCutPath(uri.getPath());
            cutInfo.setCut(true);
            cutInfo.setResultAspectRatio(f);
            cutInfo.setOffsetX(i);
            cutInfo.setOffsetY(i2);
            cutInfo.setImageWidth(i3);
            cutInfo.setImageHeight(i4);
            resetLastCropStatus();
            this.cutIndex += Float.MIN_VALUE;
            if (this.isWithVideoImage != null && this.cutIndex < this.list.size() && MimeType.isHasVideo(((CutInfo) this.list.get(this.cutIndex)).getMimeType()) != null) {
                while (this.cutIndex < this.list.size()) {
                    if (MimeType.isHasImage(((CutInfo) this.list.get(this.cutIndex)).getMimeType()) != null) {
                        break;
                    }
                    this.cutIndex += Float.MIN_VALUE;
                }
            }
            this.oldCutIndex = this.cutIndex;
            if (this.cutIndex >= this.list.size()) {
                setResult(-1, new Intent().putExtra(Options.EXTRA_OUTPUT_URI_LIST, this.list));
                onBackPressed();
            } else {
                resetCutData();
            }
        } catch (Uri uri2) {
            uri2.printStackTrace();
        }
    }

    protected void onDestroy() {
        PicturePhotoGalleryAdapter picturePhotoGalleryAdapter = this.mAdapter;
        if (picturePhotoGalleryAdapter != null) {
            picturePhotoGalleryAdapter.setOnItemClickListener(null);
        }
        super.onDestroy();
    }
}
