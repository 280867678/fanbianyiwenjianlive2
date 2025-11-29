package com.luck.picture.lib;

import android.app.Dialog;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.graphics.PointF;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.provider.MediaStore.Images.Media;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.View.OnClickListener;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager.OnPageChangeListener;
import com.luck.picture.lib.broadcast.BroadcastAction;
import com.luck.picture.lib.broadcast.BroadcastManager;
import com.luck.picture.lib.config.PictureConfig;
import com.luck.picture.lib.config.PictureMimeType;
import com.luck.picture.lib.config.PictureSelectionConfig;
import com.luck.picture.lib.dialog.PictureCustomDialog;
import com.luck.picture.lib.engine.ImageEngine;
import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.listener.OnImageCompleteCallback;
import com.luck.picture.lib.permissions.PermissionChecker;
import com.luck.picture.lib.photoview.PhotoView;
import com.luck.picture.lib.style.PictureParameterStyle;
import com.luck.picture.lib.style.PictureWindowAnimationStyle;
import com.luck.picture.lib.thread.PictureThreadUtils;
import com.luck.picture.lib.thread.PictureThreadUtils$SimpleTask;
import com.luck.picture.lib.tools.AttrsUtils;
import com.luck.picture.lib.tools.DateUtils;
import com.luck.picture.lib.tools.JumpUtils;
import com.luck.picture.lib.tools.MediaUtils;
import com.luck.picture.lib.tools.PictureFileUtils;
import com.luck.picture.lib.tools.SdkVersionUtils;
import com.luck.picture.lib.tools.ToastUtils;
import com.luck.picture.lib.tools.ValueOf;
import com.luck.picture.lib.widget.PreviewViewPager;
import com.luck.picture.lib.widget.longimage.ImageSource;
import com.luck.picture.lib.widget.longimage.ImageViewState;
import com.luck.picture.lib.widget.longimage.SubsamplingScaleImageView;
import com.seven.movie.common.utils.IOUtils;
import com.yanzhenjie.permission.Permission;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class PictureExternalPreviewActivity extends PictureBaseActivity implements OnClickListener {
    private SimpleFragmentAdapter adapter;
    private String downloadPath;
    private ImageButton ibDelete;
    private ImageButton ibLeftBack;
    private List<LocalMedia> images = new ArrayList();
    private String mMimeType;
    private int position = 0;
    private View titleViewBg;
    private TextView tvTitle;
    private PreviewViewPager viewPager;

    public class SimpleFragmentAdapter extends PagerAdapter {
        private static final int MAX_CACHE_SIZE = 20;
        private SparseArray<View> mCacheView = new SparseArray();

        public int getItemPosition(@NonNull Object obj) {
            return -2;
        }

        public boolean isViewFromObject(View view, Object obj) {
            return view == obj;
        }

        private void clear() {
            SparseArray sparseArray = this.mCacheView;
            if (sparseArray != null) {
                sparseArray.clear();
                this.mCacheView = null;
            }
        }

        public void removeCacheView(int i) {
            SparseArray sparseArray = this.mCacheView;
            if (sparseArray != null && i < sparseArray.size()) {
                this.mCacheView.removeAt(i);
            }
        }

        public int getCount() {
            return PictureExternalPreviewActivity.this.images != null ? PictureExternalPreviewActivity.this.images.size() : 0;
        }

        public void destroyItem(ViewGroup viewGroup, int i, Object obj) {
            viewGroup.removeView((View) obj);
            if (this.mCacheView.size() > 20) {
                this.mCacheView.remove(i);
            }
        }

        public Object instantiateItem(ViewGroup viewGroup, int i) {
            View view = (View) this.mCacheView.get(i);
            if (view == null) {
                view = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.picture_image_preview, viewGroup, false);
                this.mCacheView.put(i, view);
            }
            ImageView imageView = (PhotoView) view.findViewById(R.id.preview_image);
            SubsamplingScaleImageView subsamplingScaleImageView = (SubsamplingScaleImageView) view.findViewById(R.id.longImg);
            ImageView imageView2 = (ImageView) view.findViewById(R.id.iv_play);
            LocalMedia localMedia = (LocalMedia) PictureExternalPreviewActivity.this.images.get(i);
            if (localMedia != null) {
                String path;
                if (!localMedia.isCut() || localMedia.isCompressed()) {
                    if (!localMedia.isCompressed()) {
                        if (!localMedia.isCut() || !localMedia.isCompressed()) {
                            if (TextUtils.isEmpty(localMedia.getAndroidQToPath())) {
                                path = localMedia.getPath();
                            } else {
                                path = localMedia.getAndroidQToPath();
                            }
                        }
                    }
                    path = localMedia.getCompressPath();
                } else {
                    path = localMedia.getCutPath();
                }
                String str = path;
                boolean isHasHttp = PictureMimeType.isHasHttp(str);
                String imageMimeType = isHasHttp ? PictureMimeType.getImageMimeType(localMedia.getPath()) : localMedia.getMimeType();
                boolean isHasVideo = PictureMimeType.isHasVideo(imageMimeType);
                int i2 = 8;
                imageView2.setVisibility(isHasVideo ? 0 : 8);
                boolean isGif = PictureMimeType.isGif(imageMimeType);
                boolean isLongImg = MediaUtils.isLongImg(localMedia);
                int i3 = (!isLongImg || isGif) ? 0 : 8;
                imageView.setVisibility(i3);
                if (isLongImg && !isGif) {
                    i2 = 0;
                }
                subsamplingScaleImageView.setVisibility(i2);
                if (!isGif || localMedia.isCompressed()) {
                    PictureBaseActivity pictureBaseActivity = PictureExternalPreviewActivity.this;
                    if (pictureBaseActivity.config != null) {
                        ImageEngine imageEngine = PictureSelectionConfig.imageEngine;
                        if (imageEngine != null) {
                            if (isHasHttp) {
                                imageEngine.loadImage(view.getContext(), str, imageView, subsamplingScaleImageView, new OnImageCompleteCallback() {
                                    public void onShowLoading() {
                                        PictureExternalPreviewActivity.this.showPleaseDialog();
                                    }

                                    public void onHideLoading() {
                                        PictureExternalPreviewActivity.this.dismissDialog();
                                    }
                                });
                            } else if (isLongImg) {
                                pictureBaseActivity.displayLongPic(PictureMimeType.isContent(str) ? Uri.parse(str) : Uri.fromFile(new File(str)), subsamplingScaleImageView);
                            } else {
                                imageEngine.loadImage(view.getContext(), str, imageView);
                            }
                        }
                    }
                } else {
                    PictureBaseActivity pictureBaseActivity2 = PictureExternalPreviewActivity.this;
                    if (pictureBaseActivity2.config != null) {
                        ImageEngine imageEngine2 = PictureSelectionConfig.imageEngine;
                        if (imageEngine2 != null) {
                            imageEngine2.loadAsGifImage(pictureBaseActivity2.getContext(), str, imageView);
                        }
                    }
                }
                imageView.setOnViewTapListener(new -$$Lambda$PictureExternalPreviewActivity$SimpleFragmentAdapter$MkgowPnHjx5ddrfk7AJgghO8nPg());
                subsamplingScaleImageView.setOnClickListener(new -$$Lambda$PictureExternalPreviewActivity$SimpleFragmentAdapter$gbfEqjnU6VMmqfOcy1gUV8H5Krk(this));
                if (!isHasVideo) {
                    subsamplingScaleImageView.setOnLongClickListener(new -$$Lambda$PictureExternalPreviewActivity$SimpleFragmentAdapter$QMCBWC0MjLmlbl-DaCykGwK77ig(this, str, localMedia));
                }
                if (!isHasVideo) {
                    imageView.setOnLongClickListener(new -$$Lambda$PictureExternalPreviewActivity$SimpleFragmentAdapter$Vh8dP81InQbUnCEQTLMc1EPqBeg(this, str, localMedia));
                }
                imageView2.setOnClickListener(new -$$Lambda$PictureExternalPreviewActivity$SimpleFragmentAdapter$hQuFHKZ29WMgEDMtIIQdIxQX2to(localMedia, str, viewGroup));
            }
            viewGroup.addView(view, 0);
            return view;
        }

        public /* synthetic */ void lambda$instantiateItem$0$PictureExternalPreviewActivity$SimpleFragmentAdapter(View view, float f, float f2) {
            PictureExternalPreviewActivity.this.finish();
            PictureExternalPreviewActivity.this.exitAnimation();
        }

        public /* synthetic */ void lambda$instantiateItem$1$PictureExternalPreviewActivity$SimpleFragmentAdapter(View view) {
            PictureExternalPreviewActivity.this.finish();
            PictureExternalPreviewActivity.this.exitAnimation();
        }

        public /* synthetic */ boolean lambda$instantiateItem$2$PictureExternalPreviewActivity$SimpleFragmentAdapter(String str, LocalMedia localMedia, View view) {
            view = PictureExternalPreviewActivity.this;
            if (view.config.isNotPreviewDownload) {
                view = view.getContext();
                String str2 = Permission.WRITE_EXTERNAL_STORAGE;
                if (PermissionChecker.checkSelfPermission(view, str2) != null) {
                    PictureExternalPreviewActivity.this.downloadPath = str;
                    str = PictureMimeType.isHasHttp(str) != null ? PictureMimeType.getImageMimeType(localMedia.getPath()) : localMedia.getMimeType();
                    localMedia = PictureExternalPreviewActivity.this;
                    if (PictureMimeType.isJPG(str) != null) {
                        str = "image/jpeg";
                    }
                    localMedia.mMimeType = str;
                    PictureExternalPreviewActivity.this.showDownLoadDialog();
                } else {
                    PermissionChecker.requestPermissions(PictureExternalPreviewActivity.this, new String[]{str2}, 1);
                }
            }
            return true;
        }

        public /* synthetic */ boolean lambda$instantiateItem$3$PictureExternalPreviewActivity$SimpleFragmentAdapter(String str, LocalMedia localMedia, View view) {
            view = PictureExternalPreviewActivity.this;
            if (view.config.isNotPreviewDownload) {
                view = view.getContext();
                String str2 = Permission.WRITE_EXTERNAL_STORAGE;
                if (PermissionChecker.checkSelfPermission(view, str2) != null) {
                    PictureExternalPreviewActivity.this.downloadPath = str;
                    str = PictureMimeType.isHasHttp(str) != null ? PictureMimeType.getImageMimeType(localMedia.getPath()) : localMedia.getMimeType();
                    localMedia = PictureExternalPreviewActivity.this;
                    if (PictureMimeType.isJPG(str) != null) {
                        str = "image/jpeg";
                    }
                    localMedia.mMimeType = str;
                    PictureExternalPreviewActivity.this.showDownLoadDialog();
                } else {
                    PermissionChecker.requestPermissions(PictureExternalPreviewActivity.this, new String[]{str2}, 1);
                }
            }
            return true;
        }

        static /* synthetic */ void lambda$instantiateItem$4(LocalMedia localMedia, String str, ViewGroup viewGroup, View view) {
            view = PictureSelectionConfig.customVideoPlayCallback;
            if (view != null) {
                view.startPlayVideo(localMedia);
                return;
            }
            localMedia = new Intent();
            view = new Bundle();
            view.putString(PictureConfig.EXTRA_VIDEO_PATH, str);
            localMedia.putExtras(view);
            JumpUtils.startPictureVideoPlayActivity(viewGroup.getContext(), view, 166);
        }
    }

    static /* synthetic */ void lambda$onSuccessful$2() {
    }

    public java.lang.String showLoadingImage(java.lang.String r1) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.DecodeException: Load method exception: null in method: com.luck.picture.lib.PictureExternalPreviewActivity.showLoadingImage(java.lang.String):java.lang.String
	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:116)
	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:249)
	at jadx.core.ProcessClass.process(ProcessClass.java:31)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
Caused by: java.lang.NullPointerException
*/
        /*
        r0 = this;
        r0 = "mounted";
        r1 = 0;
        r2 = com.luck.picture.lib.tools.SdkVersionUtils.checkedAndroid_Q();
        if (r2 == 0) goto L_0x000f;
        r0 = r6.createOutImageUri();
        goto L_0x0093;
        r2 = r6.mMimeType;
        r2 = com.luck.picture.lib.config.PictureMimeType.getLastImgSuffix(r2);
        r3 = android.os.Environment.getExternalStorageState();
        r4 = r3.equals(r0);
        if (r4 == 0) goto L_0x0026;
        r4 = android.os.Environment.DIRECTORY_DCIM;
        r4 = android.os.Environment.getExternalStoragePublicDirectory(r4);
        goto L_0x0030;
        r4 = r6.getContext();
        r5 = android.os.Environment.DIRECTORY_PICTURES;
        r4 = r4.getExternalFilesDir(r5);
        if (r4 == 0) goto L_0x0092;
        r5 = r4.exists();
        if (r5 != 0) goto L_0x003b;
        r4.mkdirs();
        r5 = new java.io.File;
        r0 = r3.equals(r0);
        if (r0 != 0) goto L_0x0048;
        r0 = r4.getAbsolutePath();
        goto L_0x0067;
        r0 = new java.lang.StringBuilder;
        r0.<init>();
        r3 = r4.getAbsolutePath();
        r0.append(r3);
        r3 = java.io.File.separator;
        r0.append(r3);
        r3 = "Camera";
        r0.append(r3);
        r3 = java.io.File.separator;
        r0.append(r3);
        r0 = r0.toString();
        r5.<init>(r0);
        r0 = r5.exists();
        if (r0 != 0) goto L_0x0073;
        r5.mkdirs();
        r0 = new java.lang.StringBuilder;
        r0.<init>();
        r3 = "IMG_";
        r3 = com.luck.picture.lib.tools.DateUtils.getCreateFileName(r3);
        r0.append(r3);
        r0.append(r2);
        r0 = r0.toString();
        r2 = new java.io.File;
        r2.<init>(r5, r0);
        r0 = android.net.Uri.fromFile(r2);
        goto L_0x0093;
        r0 = r1;
        if (r0 == 0) goto L_0x00d8;
        r2 = r6.getContentResolver();
        r2 = r2.openOutputStream(r0);
        r2 = java.util.Objects.requireNonNull(r2);
        r2 = (java.io.OutputStream) r2;
        r3 = new java.net.URL;
        r3.<init>(r7);
        r7 = r3.openStream();
        r3 = okio.Okio.source(r7);
        r3 = okio.Okio.buffer(r3);
        r4 = com.luck.picture.lib.tools.PictureFileUtils.bufferCopy(r3, r2);
        if (r4 == 0) goto L_0x0101;
        r0 = com.luck.picture.lib.tools.PictureFileUtils.getPath(r6, r0);
        com.luck.picture.lib.tools.PictureFileUtils.close(r7);
        com.luck.picture.lib.tools.PictureFileUtils.close(r2);
        com.luck.picture.lib.tools.PictureFileUtils.close(r3);
        return r0;
        goto L_0x00e4;
    L_0x00ca:
        r0 = move-exception;
        r3 = r1;
        goto L_0x00f5;
    L_0x00cd:
        r3 = r1;
        goto L_0x00e4;
    L_0x00cf:
        r7 = move-exception;
        r3 = r1;
        goto L_0x00f7;
    L_0x00d2:
        r7 = r1;
        r3 = r7;
        goto L_0x00e4;
    L_0x00d5:
        r7 = r1;
        r2 = r7;
        goto L_0x00e3;
        r7 = r1;
        r2 = r7;
        r3 = r2;
        goto L_0x0101;
    L_0x00dc:
        r7 = move-exception;
        r2 = r1;
        r3 = r2;
        goto L_0x00f7;
    L_0x00e0:
        r7 = r1;
        r0 = r7;
        r2 = r0;
        r3 = r2;
        if (r0 == 0) goto L_0x0101;
        r4 = com.luck.picture.lib.tools.SdkVersionUtils.checkedAndroid_Q();
        if (r4 == 0) goto L_0x0101;
        r4 = r6.getContentResolver();
        r4.delete(r0, r1, r1);
        goto L_0x0101;
        r0 = move-exception;
        r1 = r7;
        r7 = r0;
        com.luck.picture.lib.tools.PictureFileUtils.close(r1);
        com.luck.picture.lib.tools.PictureFileUtils.close(r2);
        com.luck.picture.lib.tools.PictureFileUtils.close(r3);
        throw r7;
        com.luck.picture.lib.tools.PictureFileUtils.close(r7);
        com.luck.picture.lib.tools.PictureFileUtils.close(r2);
        com.luck.picture.lib.tools.PictureFileUtils.close(r3);
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.luck.picture.lib.PictureExternalPreviewActivity.showLoadingImage(java.lang.String):java.lang.String");
    }

    public int getResourceId() {
        return R.layout.picture_activity_external_preview;
    }

    protected void initWidgets() {
        super.initWidgets();
        this.titleViewBg = findViewById(R.id.titleViewBg);
        this.tvTitle = (TextView) findViewById(R.id.picture_title);
        this.ibLeftBack = (ImageButton) findViewById(R.id.left_back);
        this.ibDelete = (ImageButton) findViewById(R.id.ib_delete);
        this.viewPager = (PreviewViewPager) findViewById(R.id.preview_pager);
        this.position = getIntent().getIntExtra("position", 0);
        this.images = (List) getIntent().getSerializableExtra(PictureConfig.EXTRA_PREVIEW_SELECT_LIST);
        this.ibLeftBack.setOnClickListener(this);
        this.ibDelete.setOnClickListener(this);
        ImageButton imageButton = this.ibDelete;
        PictureParameterStyle pictureParameterStyle = this.config.style;
        int i = 8;
        if (pictureParameterStyle != null && pictureParameterStyle.pictureExternalPreviewGonePreviewDelete) {
            i = 0;
        }
        imageButton.setVisibility(i);
        initViewPageAdapterData();
    }

    public void initPictureSelectorStyle() {
        PictureParameterStyle pictureParameterStyle = this.config.style;
        int i;
        if (pictureParameterStyle != null) {
            i = pictureParameterStyle.pictureTitleTextColor;
            if (i != 0) {
                this.tvTitle.setTextColor(i);
            }
            i = this.config.style.pictureTitleTextSize;
            if (i != 0) {
                this.tvTitle.setTextSize((float) i);
            }
            i = this.config.style.pictureLeftBackIcon;
            if (i != 0) {
                this.ibLeftBack.setImageResource(i);
            }
            i = this.config.style.pictureExternalPreviewDeleteStyle;
            if (i != 0) {
                this.ibDelete.setImageResource(i);
            }
            if (this.config.style.pictureTitleBarBackgroundColor != 0) {
                this.titleViewBg.setBackgroundColor(this.colorPrimary);
                return;
            }
            return;
        }
        i = AttrsUtils.getTypeValueColor(getContext(), R.attr.picture_ac_preview_title_bg);
        if (i != 0) {
            this.titleViewBg.setBackgroundColor(i);
        } else {
            this.titleViewBg.setBackgroundColor(this.colorPrimary);
        }
    }

    private void initViewPageAdapterData() {
        this.tvTitle.setText(getString(R.string.picture_preview_image_num, new Object[]{Integer.valueOf(this.position + 1), Integer.valueOf(this.images.size())}));
        this.adapter = new SimpleFragmentAdapter();
        this.viewPager.setAdapter(this.adapter);
        this.viewPager.setCurrentItem(this.position);
        this.viewPager.addOnPageChangeListener(new OnPageChangeListener() {
            public void onPageScrollStateChanged(int i) {
            }

            public void onPageScrolled(int i, float f, int i2) {
            }

            public void onPageSelected(int i) {
                PictureExternalPreviewActivity.this.tvTitle.setText(PictureExternalPreviewActivity.this.getString(R.string.picture_preview_image_num, new Object[]{Integer.valueOf(i + 1), Integer.valueOf(PictureExternalPreviewActivity.this.images.size())}));
                PictureExternalPreviewActivity.this.position = i;
            }
        });
    }

    public void onClick(View view) {
        view = view.getId();
        if (view == R.id.left_back) {
            finish();
            exitAnimation();
        } else if (view == R.id.ib_delete) {
            view = this.images;
            if (view != null && view.size() > null) {
                view = this.viewPager.getCurrentItem();
                this.images.remove(view);
                this.adapter.removeCacheView(view);
                Bundle bundle = new Bundle();
                bundle.putInt("position", view);
                BroadcastManager.getInstance(getContext()).action(BroadcastAction.ACTION_DELETE_PREVIEW_POSITION).extras(bundle).broadcast();
                if (this.images.size() == 0) {
                    onBackPressed();
                    return;
                }
                this.tvTitle.setText(getString(R.string.picture_preview_image_num, new Object[]{Integer.valueOf(this.position + 1), Integer.valueOf(this.images.size())}));
                this.position = view;
                this.adapter.notifyDataSetChanged();
            }
        }
    }

    private void displayLongPic(Uri uri, SubsamplingScaleImageView subsamplingScaleImageView) {
        subsamplingScaleImageView.setQuickScaleEnabled(true);
        subsamplingScaleImageView.setZoomEnabled(true);
        subsamplingScaleImageView.setPanEnabled(true);
        subsamplingScaleImageView.setDoubleTapZoomDuration(100);
        subsamplingScaleImageView.setMinimumScaleType(2);
        subsamplingScaleImageView.setDoubleTapZoomDpi(2);
        subsamplingScaleImageView.setImage(ImageSource.uri(uri), new ImageViewState(0.0f, new PointF(0.0f, 0.0f), 0));
    }

    private void showDownLoadDialog() {
        if (!isFinishing() && !TextUtils.isEmpty(this.downloadPath)) {
            Dialog pictureCustomDialog = new PictureCustomDialog(getContext(), R.layout.picture_wind_base_dialog);
            Button button = (Button) pictureCustomDialog.findViewById(R.id.btn_cancel);
            Button button2 = (Button) pictureCustomDialog.findViewById(R.id.btn_commit);
            TextView textView = (TextView) pictureCustomDialog.findViewById(R.id.tv_content);
            ((TextView) pictureCustomDialog.findViewById(R.id.tvTitle)).setText(getString(R.string.picture_prompt));
            textView.setText(getString(R.string.picture_prompt_content));
            button.setOnClickListener(new -$$Lambda$PictureExternalPreviewActivity$qKVtHY2I5kxeVkmP4Pw0AdtjFDU(this, pictureCustomDialog));
            button2.setOnClickListener(new -$$Lambda$PictureExternalPreviewActivity$wteLrkruQxV_Pz_YQfcha8xSBUA(this, pictureCustomDialog));
            pictureCustomDialog.show();
        }
    }

    public /* synthetic */ void lambda$showDownLoadDialog$0$PictureExternalPreviewActivity(PictureCustomDialog pictureCustomDialog, View view) {
        if (isFinishing() == null) {
            pictureCustomDialog.dismiss();
        }
    }

    public /* synthetic */ void lambda$showDownLoadDialog$1$PictureExternalPreviewActivity(PictureCustomDialog pictureCustomDialog, View view) {
        view = PictureMimeType.isHasHttp(this.downloadPath);
        showPleaseDialog();
        if (view != null) {
            PictureThreadUtils.executeByIo(new PictureThreadUtils$SimpleTask<String>() {
                public String doInBackground() {
                    PictureExternalPreviewActivity pictureExternalPreviewActivity = PictureExternalPreviewActivity.this;
                    return pictureExternalPreviewActivity.showLoadingImage(pictureExternalPreviewActivity.downloadPath);
                }

                public void onSuccess(String str) {
                    PictureExternalPreviewActivity.this.onSuccessful(str);
                }
            });
        } else {
            try {
                if (PictureMimeType.isContent(this.downloadPath) != null) {
                    savePictureAlbumAndroidQ(PictureMimeType.isContent(this.downloadPath) != null ? Uri.parse(this.downloadPath) : Uri.fromFile(new File(this.downloadPath)));
                } else {
                    savePictureAlbum();
                }
            } catch (View view2) {
                Context context = getContext();
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(getString(R.string.picture_save_error));
                stringBuilder.append(IOUtils.LINE_SEPARATOR_UNIX);
                stringBuilder.append(view2.getMessage());
                ToastUtils.s(context, stringBuilder.toString());
                dismissDialog();
                view2.printStackTrace();
            }
        }
        if (isFinishing() == null) {
            pictureCustomDialog.dismiss();
        }
    }

    private void savePictureAlbum() throws Exception {
        File externalStoragePublicDirectory;
        StringBuilder stringBuilder;
        File file;
        File file2;
        String lastImgSuffix = PictureMimeType.getLastImgSuffix(this.mMimeType);
        String externalStorageState = Environment.getExternalStorageState();
        String str = "mounted";
        if (externalStorageState.equals(str)) {
            externalStoragePublicDirectory = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM);
        } else {
            externalStoragePublicDirectory = getContext().getExternalFilesDir(Environment.DIRECTORY_PICTURES);
        }
        if (!(externalStoragePublicDirectory == null || externalStoragePublicDirectory.exists())) {
            externalStoragePublicDirectory.mkdirs();
        }
        if (!SdkVersionUtils.checkedAndroid_Q()) {
            if (externalStorageState.equals(str)) {
                stringBuilder = new StringBuilder();
                stringBuilder.append(externalStoragePublicDirectory.getAbsolutePath());
                stringBuilder.append(File.separator);
                stringBuilder.append("Camera");
                stringBuilder.append(File.separator);
                externalStorageState = stringBuilder.toString();
                file = new File(externalStorageState);
                if (!file.exists()) {
                    file.mkdirs();
                }
                stringBuilder = new StringBuilder();
                stringBuilder.append(DateUtils.getCreateFileName("IMG_"));
                stringBuilder.append(lastImgSuffix);
                file2 = new File(file, stringBuilder.toString());
                PictureFileUtils.copyFile(this.downloadPath, file2.getAbsolutePath());
                onSuccessful(file2.getAbsolutePath());
            }
        }
        externalStorageState = externalStoragePublicDirectory.getAbsolutePath();
        file = new File(externalStorageState);
        if (file.exists()) {
            file.mkdirs();
        }
        stringBuilder = new StringBuilder();
        stringBuilder.append(DateUtils.getCreateFileName("IMG_"));
        stringBuilder.append(lastImgSuffix);
        file2 = new File(file, stringBuilder.toString());
        PictureFileUtils.copyFile(this.downloadPath, file2.getAbsolutePath());
        onSuccessful(file2.getAbsolutePath());
    }

    private void onSuccessful(String str) {
        dismissDialog();
        if (TextUtils.isEmpty(str)) {
            ToastUtils.s(getContext(), getString(R.string.picture_save_error));
            return;
        }
        try {
            if (!SdkVersionUtils.checkedAndroid_Q()) {
                File file = new File(str);
                Media.insertImage(getContentResolver(), file.getAbsolutePath(), file.getName(), null);
                PictureMediaScannerConnection pictureMediaScannerConnection = new PictureMediaScannerConnection(getContext(), file.getAbsolutePath(), -$$Lambda$PictureExternalPreviewActivity$gva7b6rUctWQr62K08HaUc0SYxs.INSTANCE);
            }
            Context context = getContext();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(getString(R.string.picture_save_success));
            stringBuilder.append(IOUtils.LINE_SEPARATOR_UNIX);
            stringBuilder.append(str);
            ToastUtils.s(context, stringBuilder.toString());
        } catch (String str2) {
            str2.printStackTrace();
        }
    }

    private void savePictureAlbumAndroidQ(final Uri uri) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("_display_name", DateUtils.getCreateFileName("IMG_"));
        contentValues.put("datetaken", ValueOf.toString(Long.valueOf(System.currentTimeMillis())));
        contentValues.put("mime_type", this.mMimeType);
        contentValues.put("relative_path", PictureMimeType.DCIM);
        final Uri insert = getContentResolver().insert(Media.EXTERNAL_CONTENT_URI, contentValues);
        if (insert == null) {
            ToastUtils.s(getContext(), getString(R.string.picture_save_error));
        } else {
            PictureThreadUtils.executeByIo(new PictureThreadUtils$SimpleTask<String>() {
                public java.lang.String doInBackground() {
                    /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.JadxRuntimeException: Can't find block by offset: 0x005f in list []
	at jadx.core.utils.BlockUtils.getBlockByOffset(BlockUtils.java:43)
	at jadx.core.dex.instructions.IfNode.initBlocks(IfNode.java:60)
	at jadx.core.dex.visitors.blocksmaker.BlockFinish.initBlocksInIfNodes(BlockFinish.java:48)
	at jadx.core.dex.visitors.blocksmaker.BlockFinish.visit(BlockFinish.java:33)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:14)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
                    /*
                    r3 = this;
                    r0 = 0;
                    r1 = com.luck.picture.lib.PictureExternalPreviewActivity.this;	 Catch:{ Exception -> 0x0050, all -> 0x004e }
                    r1 = r1.getContentResolver();	 Catch:{ Exception -> 0x0050, all -> 0x004e }
                    r2 = r4;	 Catch:{ Exception -> 0x0050, all -> 0x004e }
                    r1 = r1.openInputStream(r2);	 Catch:{ Exception -> 0x0050, all -> 0x004e }
                    r1 = java.util.Objects.requireNonNull(r1);	 Catch:{ Exception -> 0x0050, all -> 0x004e }
                    r1 = (java.io.InputStream) r1;	 Catch:{ Exception -> 0x0050, all -> 0x004e }
                    r1 = okio.Okio.source(r1);	 Catch:{ Exception -> 0x0050, all -> 0x004e }
                    r0 = okio.Okio.buffer(r1);	 Catch:{ Exception -> 0x0050, all -> 0x004e }
                    r1 = com.luck.picture.lib.PictureExternalPreviewActivity.this;	 Catch:{ Exception -> 0x0050, all -> 0x004e }
                    r1 = r1.getContentResolver();	 Catch:{ Exception -> 0x0050, all -> 0x004e }
                    r2 = r0;	 Catch:{ Exception -> 0x0050, all -> 0x004e }
                    r1 = r1.openOutputStream(r2);	 Catch:{ Exception -> 0x0050, all -> 0x004e }
                    r1 = com.luck.picture.lib.tools.PictureFileUtils.bufferCopy(r0, r1);	 Catch:{ Exception -> 0x0050, all -> 0x004e }
                    if (r1 == 0) goto L_0x0045;	 Catch:{ Exception -> 0x0050, all -> 0x004e }
                L_0x002d:
                    r1 = com.luck.picture.lib.PictureExternalPreviewActivity.this;	 Catch:{ Exception -> 0x0050, all -> 0x004e }
                    r1 = r1.getContext();	 Catch:{ Exception -> 0x0050, all -> 0x004e }
                    r2 = r0;	 Catch:{ Exception -> 0x0050, all -> 0x004e }
                    r1 = com.luck.picture.lib.tools.PictureFileUtils.getPath(r1, r2);	 Catch:{ Exception -> 0x0050, all -> 0x004e }
                    if (r0 == 0) goto L_0x0044;
                L_0x003b:
                    r2 = r0.isOpen();
                    if (r2 == 0) goto L_0x0044;
                L_0x0041:
                    com.luck.picture.lib.tools.PictureFileUtils.close(r0);
                L_0x0044:
                    return r1;
                L_0x0045:
                    if (r0 == 0) goto L_0x005f;
                L_0x0047:
                    r1 = r0.isOpen();
                    if (r1 == 0) goto L_0x005f;
                L_0x004d:
                    goto L_0x005c;
                L_0x004e:
                    r1 = move-exception;
                    goto L_0x0062;
                L_0x0050:
                    r1 = move-exception;
                    r1.printStackTrace();	 Catch:{ Exception -> 0x0050, all -> 0x004e }
                    if (r0 == 0) goto L_0x005f;
                L_0x0056:
                    r1 = r0.isOpen();
                    if (r1 == 0) goto L_0x005f;
                L_0x005c:
                    com.luck.picture.lib.tools.PictureFileUtils.close(r0);
                L_0x005f:
                    r0 = "";
                    return r0;
                L_0x0062:
                    if (r0 == 0) goto L_0x006d;
                L_0x0064:
                    r2 = r0.isOpen();
                    if (r2 == 0) goto L_0x006d;
                L_0x006a:
                    com.luck.picture.lib.tools.PictureFileUtils.close(r0);
                L_0x006d:
                    throw r1;
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.luck.picture.lib.PictureExternalPreviewActivity.3.doInBackground():java.lang.String");
                }

                public void onSuccess(String str) {
                    PictureThreadUtils.cancel(PictureThreadUtils.getIoPool());
                    PictureExternalPreviewActivity.this.onSuccessful(str);
                }
            });
        }
    }

    private Uri createOutImageUri() {
        ContentValues contentValues = new ContentValues();
        contentValues.put("_display_name", DateUtils.getCreateFileName("IMG_"));
        contentValues.put("datetaken", ValueOf.toString(Long.valueOf(System.currentTimeMillis())));
        contentValues.put("mime_type", this.mMimeType);
        contentValues.put("relative_path", PictureMimeType.DCIM);
        return getContentResolver().insert(Media.EXTERNAL_CONTENT_URI, contentValues);
    }

    public void onBackPressed() {
        super.onBackPressed();
        finish();
        exitAnimation();
    }

    private void exitAnimation() {
        int i;
        int i2 = R.anim.picture_anim_fade_in;
        PictureWindowAnimationStyle pictureWindowAnimationStyle = this.config.windowAnimationStyle;
        if (pictureWindowAnimationStyle != null) {
            i = pictureWindowAnimationStyle.activityPreviewExitAnimation;
            if (i != 0) {
                overridePendingTransition(i2, i);
            }
        }
        i = R.anim.picture_anim_exit;
        overridePendingTransition(i2, i);
    }

    protected void onDestroy() {
        super.onDestroy();
        SimpleFragmentAdapter simpleFragmentAdapter = this.adapter;
        if (simpleFragmentAdapter != null) {
            simpleFragmentAdapter.clear();
        }
        if (PictureSelectionConfig.customVideoPlayCallback != null) {
            PictureSelectionConfig.customVideoPlayCallback = null;
        }
        if (PictureSelectionConfig.onCustomCameraInterfaceListener != null) {
            PictureSelectionConfig.onCustomCameraInterfaceListener = null;
        }
    }

    public void onRequestPermissionsResult(int i, @NonNull String[] strArr, @NonNull int[] iArr) {
        super.onRequestPermissionsResult(i, strArr, iArr);
        if (i == 1) {
            for (String[] strArr2 : iArr) {
                if (strArr2 == null) {
                    showDownLoadDialog();
                } else {
                    ToastUtils.s(getContext(), getString(R.string.picture_jurisdiction));
                }
            }
        }
    }
}
