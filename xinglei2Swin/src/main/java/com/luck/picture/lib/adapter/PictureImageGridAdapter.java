package com.luck.picture.lib.adapter;

import android.content.Context;
import android.graphics.PorterDuff.Mode;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView.Adapter;
import com.luck.picture.lib.R;
import com.luck.picture.lib.config.PictureMimeType;
import com.luck.picture.lib.config.PictureSelectionConfig;
import com.luck.picture.lib.engine.ImageEngine;
import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.listener.OnPhotoSelectChangedListener;
import com.luck.picture.lib.tools.DateUtils;
import com.luck.picture.lib.tools.MediaUtils;
import com.luck.picture.lib.tools.StringUtils;
import com.luck.picture.lib.tools.ToastUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;

public class PictureImageGridAdapter extends Adapter<androidx.recyclerview.widget.RecyclerView.ViewHolder> {
    private PictureSelectionConfig config;
    private Context context;
    private List<LocalMedia> data = new ArrayList();
    private OnPhotoSelectChangedListener imageSelectChangedListener;
    private List<LocalMedia> selectData = new ArrayList();
    private boolean showCamera;

    public class CameraViewHolder extends androidx.recyclerview.widget.RecyclerView.ViewHolder {
        View headerView;
        TextView tvCamera;

        public CameraViewHolder(View view) {
            PictureImageGridAdapter string;
            super(view);
            this.headerView = view;
            this.tvCamera = (TextView) view.findViewById(R.id.tvCamera);
            if (PictureImageGridAdapter.this.config.chooseMode == PictureMimeType.ofAudio()) {
                string = PictureImageGridAdapter.this.context.getString(R.string.picture_tape);
            } else {
                string = PictureImageGridAdapter.this.context.getString(R.string.picture_take_picture);
            }
            this.tvCamera.setText(string);
        }
    }

    public class ViewHolder extends androidx.recyclerview.widget.RecyclerView.ViewHolder {
        View btnCheck;
        View contentView;
        ImageView ivPicture;
        TextView tvCheck;
        TextView tvDuration;
        TextView tvIsGif;
        TextView tvLongChart;

        public ViewHolder(View view) {
            super(view);
            this.contentView = view;
            this.ivPicture = (ImageView) view.findViewById(R.id.ivPicture);
            this.tvCheck = (TextView) view.findViewById(R.id.tvCheck);
            this.btnCheck = view.findViewById(R.id.btnCheck);
            this.tvDuration = (TextView) view.findViewById(R.id.tv_duration);
            this.tvIsGif = (TextView) view.findViewById(R.id.tv_isGif);
            this.tvLongChart = (TextView) view.findViewById(R.id.tv_long_chart);
            if (PictureImageGridAdapter.this.config.style != null && PictureImageGridAdapter.this.config.style.pictureCheckedStyle != null) {
                this.tvCheck.setBackgroundResource(PictureImageGridAdapter.this.config.style.pictureCheckedStyle);
            }
        }
    }

    public PictureImageGridAdapter(Context context, PictureSelectionConfig pictureSelectionConfig) {
        this.context = context;
        this.config = pictureSelectionConfig;
        this.showCamera = pictureSelectionConfig.isCamera;
    }

    public void setShowCamera(boolean z) {
        this.showCamera = z;
    }

    public boolean isShowCamera() {
        return this.showCamera;
    }

    public void bindData(List<LocalMedia> list) {
        if (list == null) {
            list = new ArrayList();
        }
        this.data = list;
        notifyDataSetChanged();
    }

    public void bindSelectData(List<LocalMedia> list) {
        List arrayList = new ArrayList();
        int size = list.size();
        for (int i = 0; i < size; i++) {
            arrayList.add((LocalMedia) list.get(i));
        }
        this.selectData = arrayList;
        if (this.config.isSingleDirectReturn == null) {
            subSelectPosition();
            list = this.imageSelectChangedListener;
            if (list != null) {
                list.onChange(this.selectData);
            }
        }
    }

    public List<LocalMedia> getSelectedData() {
        List<LocalMedia> list = this.selectData;
        return list == null ? new ArrayList() : list;
    }

    public int getSelectedSize() {
        List list = this.selectData;
        return list == null ? 0 : list.size();
    }

    public List<LocalMedia> getData() {
        List<LocalMedia> list = this.data;
        return list == null ? new ArrayList() : list;
    }

    public boolean isDataEmpty() {
        List list = this.data;
        if (list != null) {
            if (list.size() != 0) {
                return false;
            }
        }
        return true;
    }

    public void clear() {
        if (getSize() > 0) {
            this.data.clear();
        }
    }

    public int getSize() {
        List list = this.data;
        return list == null ? 0 : list.size();
    }

    public LocalMedia getItem(int i) {
        return getSize() > 0 ? (LocalMedia) this.data.get(i) : 0;
    }

    public int getItemViewType(int i) {
        return (this.showCamera && i == 0) ? 1 : 2;
    }

    public androidx.recyclerview.widget.RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        if (i == 1) {
            return new CameraViewHolder(LayoutInflater.from(this.context).inflate(R.layout.picture_item_camera, viewGroup, false));
        }
        return new ViewHolder(LayoutInflater.from(this.context).inflate(R.layout.picture_image_grid_item, viewGroup, false));
    }

    public void onBindViewHolder(@NotNull androidx.recyclerview.widget.RecyclerView.ViewHolder viewHolder, int i) {
        if (getItemViewType(i) == 1) {
            ((CameraViewHolder) viewHolder).headerView.setOnClickListener(new -$$Lambda$PictureImageGridAdapter$qvbHL3G2CY7hZL16_NieLEof5nI(this));
            return;
        }
        ImageEngine imageEngine;
        ViewHolder viewHolder2 = (ViewHolder) viewHolder;
        LocalMedia localMedia = (LocalMedia) this.data.get(this.showCamera ? i - 1 : i);
        localMedia.position = viewHolder2.getAdapterPosition();
        viewHolder = localMedia.getPath();
        String mimeType = localMedia.getMimeType();
        if (this.config.checkNumMode) {
            notifyCheckChanged(viewHolder2, localMedia);
        }
        if (this.config.isSingleDirectReturn) {
            viewHolder2.tvCheck.setVisibility(8);
            viewHolder2.btnCheck.setVisibility(8);
        } else {
            selectImage(viewHolder2, isSelected(localMedia));
            viewHolder2.tvCheck.setVisibility(0);
            viewHolder2.btnCheck.setVisibility(0);
            if (this.config.isMaxSelectEnabledMask) {
                dispatchHandleMask(viewHolder2, localMedia);
            }
        }
        viewHolder2.tvIsGif.setVisibility(PictureMimeType.isGif(mimeType) ? 0 : 8);
        if (PictureMimeType.isHasImage(localMedia.getMimeType())) {
            if (localMedia.loadLongImageStatus == -1) {
                localMedia.isLongImage = MediaUtils.isLongImg(localMedia);
                localMedia.loadLongImageStatus = 0;
            }
            viewHolder2.tvLongChart.setVisibility(localMedia.isLongImage ? 0 : 8);
        } else {
            localMedia.loadLongImageStatus = -1;
            viewHolder2.tvLongChart.setVisibility(8);
        }
        boolean isHasVideo = PictureMimeType.isHasVideo(mimeType);
        if (!isHasVideo) {
            if (!PictureMimeType.isHasAudio(mimeType)) {
                viewHolder2.tvDuration.setVisibility(8);
                if (this.config.chooseMode != PictureMimeType.ofAudio()) {
                    viewHolder2.ivPicture.setImageResource(R.drawable.picture_audio_placeholder);
                } else {
                    imageEngine = PictureSelectionConfig.imageEngine;
                    if (imageEngine != null) {
                        imageEngine.loadGridImage(this.context, viewHolder, viewHolder2.ivPicture);
                    }
                }
                viewHolder = this.config;
                if (viewHolder.enablePreview || viewHolder.enPreviewVideo || viewHolder.enablePreviewAudio != null) {
                    viewHolder2.btnCheck.setOnClickListener(new -$$Lambda$PictureImageGridAdapter$uWypJ7SggKAZmJ-3tZnGmgpWnc4(this, viewHolder2, localMedia, mimeType));
                }
                viewHolder2.contentView.setOnClickListener(new -$$Lambda$PictureImageGridAdapter$PgVgZMJtlqgUy4Fuo95Ra5c5haQ(this, localMedia, mimeType, i, viewHolder2));
            }
        }
        viewHolder2.tvDuration.setVisibility(0);
        viewHolder2.tvDuration.setText(DateUtils.formatDurationTime(localMedia.getDuration()));
        viewHolder2.tvDuration.setCompoundDrawablesRelativeWithIntrinsicBounds(isHasVideo ? R.drawable.picture_icon_video : R.drawable.picture_icon_audio, 0, 0, 0);
        if (this.config.chooseMode != PictureMimeType.ofAudio()) {
            imageEngine = PictureSelectionConfig.imageEngine;
            if (imageEngine != null) {
                imageEngine.loadGridImage(this.context, viewHolder, viewHolder2.ivPicture);
            }
        } else {
            viewHolder2.ivPicture.setImageResource(R.drawable.picture_audio_placeholder);
        }
        viewHolder = this.config;
        viewHolder2.btnCheck.setOnClickListener(new -$$Lambda$PictureImageGridAdapter$uWypJ7SggKAZmJ-3tZnGmgpWnc4(this, viewHolder2, localMedia, mimeType));
        viewHolder2.contentView.setOnClickListener(new -$$Lambda$PictureImageGridAdapter$PgVgZMJtlqgUy4Fuo95Ra5c5haQ(this, localMedia, mimeType, i, viewHolder2));
    }

    public /* synthetic */ void lambda$onBindViewHolder$0$PictureImageGridAdapter(View view) {
        view = this.imageSelectChangedListener;
        if (view != null) {
            view.onTakePhoto();
        }
    }

    public /* synthetic */ void lambda$onBindViewHolder$1$PictureImageGridAdapter(ViewHolder viewHolder, LocalMedia localMedia, String str, View view) {
        String str2 = null;
        if (this.config.isMaxSelectEnabledMask != null && viewHolder.tvCheck.isSelected() == null) {
            view = getSelectedSize();
            PictureSelectionConfig pictureSelectionConfig = this.config;
            if (view >= pictureSelectionConfig.maxSelectNum) {
                viewHolder = this.context;
                if (pictureSelectionConfig.chooseMode != PictureMimeType.ofAll()) {
                    str2 = localMedia.getMimeType();
                }
                showPromptDialog(StringUtils.getMsg(viewHolder, str2, this.config.maxSelectNum));
                return;
            }
        }
        view = localMedia.getRealPath();
        if (TextUtils.isEmpty(view) || new File(view).exists() != null) {
            str = this.context;
            view = this.config;
            MediaUtils.setOrientationAsynchronous(str, localMedia, view.isAndroidQChangeWH, view.isAndroidQChangeVideoWH, null);
            changeCheckboxState(viewHolder, localMedia);
            return;
        }
        viewHolder = this.context;
        ToastUtils.s(viewHolder, PictureMimeType.s(viewHolder, str));
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ void lambda$onBindViewHolder$2$PictureImageGridAdapter(com.luck.picture.lib.entity.LocalMedia r6, java.lang.String r7, int r8, com.luck.picture.lib.adapter.PictureImageGridAdapter.ViewHolder r9, android.view.View r10) {
        /*
        r5 = this;
        r10 = r5.config;
        r10 = r10.isMaxSelectEnabledMask;
        if (r10 == 0) goto L_0x000d;
    L_0x0006:
        r10 = r6.isMaxSelectEnabledMask();
        if (r10 == 0) goto L_0x000d;
    L_0x000c:
        return;
    L_0x000d:
        r10 = r6.getRealPath();
        r0 = android.text.TextUtils.isEmpty(r10);
        if (r0 != 0) goto L_0x002c;
    L_0x0017:
        r0 = new java.io.File;
        r0.<init>(r10);
        r10 = r0.exists();
        if (r10 != 0) goto L_0x002c;
    L_0x0022:
        r6 = r5.context;
        r7 = com.luck.picture.lib.config.PictureMimeType.s(r6, r7);
        com.luck.picture.lib.tools.ToastUtils.s(r6, r7);
        return;
    L_0x002c:
        r10 = r5.showCamera;
        if (r10 == 0) goto L_0x0032;
    L_0x0030:
        r8 = r8 + -1;
    L_0x0032:
        r10 = -1;
        if (r8 != r10) goto L_0x0036;
    L_0x0035:
        return;
    L_0x0036:
        r10 = r5.context;
        r0 = r5.config;
        r1 = r0.isAndroidQChangeWH;
        r0 = r0.isAndroidQChangeVideoWH;
        r2 = 0;
        com.luck.picture.lib.tools.MediaUtils.setOrientationAsynchronous(r10, r6, r1, r0, r2);
        r10 = com.luck.picture.lib.config.PictureMimeType.isHasImage(r7);
        r0 = 0;
        r1 = 1;
        if (r10 == 0) goto L_0x0050;
    L_0x004a:
        r10 = r5.config;
        r10 = r10.enablePreview;
        if (r10 != 0) goto L_0x0070;
    L_0x0050:
        r10 = com.luck.picture.lib.config.PictureMimeType.isHasVideo(r7);
        if (r10 == 0) goto L_0x0060;
    L_0x0056:
        r10 = r5.config;
        r2 = r10.enPreviewVideo;
        if (r2 != 0) goto L_0x0070;
    L_0x005c:
        r10 = r10.selectionMode;
        if (r10 == r1) goto L_0x0070;
    L_0x0060:
        r7 = com.luck.picture.lib.config.PictureMimeType.isHasAudio(r7);
        if (r7 == 0) goto L_0x0072;
    L_0x0066:
        r7 = r5.config;
        r10 = r7.enablePreviewAudio;
        if (r10 != 0) goto L_0x0070;
    L_0x006c:
        r7 = r7.selectionMode;
        if (r7 != r1) goto L_0x0072;
    L_0x0070:
        r7 = 1;
        goto L_0x0073;
    L_0x0072:
        r7 = 0;
    L_0x0073:
        if (r7 == 0) goto L_0x00d7;
    L_0x0075:
        r7 = r6.getMimeType();
        r7 = com.luck.picture.lib.config.PictureMimeType.isHasVideo(r7);
        if (r7 == 0) goto L_0x00d1;
    L_0x007f:
        r7 = r5.config;
        r7 = r7.videoMinSecond;
        if (r7 <= 0) goto L_0x00a8;
    L_0x0085:
        r9 = r6.getDuration();
        r7 = r5.config;
        r7 = r7.videoMinSecond;
        r2 = (long) r7;
        r4 = (r9 > r2 ? 1 : (r9 == r2 ? 0 : -1));
        if (r4 >= 0) goto L_0x00a8;
    L_0x0092:
        r6 = r5.context;
        r8 = com.luck.picture.lib.R.string.picture_choose_min_seconds;
        r9 = new java.lang.Object[r1];
        r7 = r7 / 1000;
        r7 = java.lang.Integer.valueOf(r7);
        r9[r0] = r7;
        r6 = r6.getString(r8, r9);
        r5.showPromptDialog(r6);
        return;
    L_0x00a8:
        r7 = r5.config;
        r7 = r7.videoMaxSecond;
        if (r7 <= 0) goto L_0x00d1;
    L_0x00ae:
        r9 = r6.getDuration();
        r7 = r5.config;
        r7 = r7.videoMaxSecond;
        r2 = (long) r7;
        r4 = (r9 > r2 ? 1 : (r9 == r2 ? 0 : -1));
        if (r4 <= 0) goto L_0x00d1;
    L_0x00bb:
        r6 = r5.context;
        r8 = com.luck.picture.lib.R.string.picture_choose_max_seconds;
        r9 = new java.lang.Object[r1];
        r7 = r7 / 1000;
        r7 = java.lang.Integer.valueOf(r7);
        r9[r0] = r7;
        r6 = r6.getString(r8, r9);
        r5.showPromptDialog(r6);
        return;
    L_0x00d1:
        r7 = r5.imageSelectChangedListener;
        r7.onPictureClick(r6, r8);
        goto L_0x00da;
    L_0x00d7:
        r5.changeCheckboxState(r9, r6);
    L_0x00da:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.luck.picture.lib.adapter.PictureImageGridAdapter.lambda$onBindViewHolder$2$PictureImageGridAdapter(com.luck.picture.lib.entity.LocalMedia, java.lang.String, int, com.luck.picture.lib.adapter.PictureImageGridAdapter$ViewHolder, android.view.View):void");
    }

    private void dispatchHandleMask(ViewHolder viewHolder, LocalMedia localMedia) {
        PictureSelectionConfig pictureSelectionConfig = this.config;
        boolean z = true;
        if (!pictureSelectionConfig.isWithVideoImage || pictureSelectionConfig.maxVideoSelectNum <= 0) {
            LocalMedia localMedia2 = this.selectData.size() > 0 ? (LocalMedia) this.selectData.get(0) : null;
            if (localMedia2 != null) {
                boolean isSelected = viewHolder.tvCheck.isSelected();
                if (this.config.chooseMode == PictureMimeType.ofAll()) {
                    if (PictureMimeType.isHasImage(localMedia2.getMimeType())) {
                        if (!(isSelected || PictureMimeType.isHasImage(localMedia.getMimeType()))) {
                            viewHolder.ivPicture.setColorFilter(ContextCompat.getColor(this.context, PictureMimeType.isHasVideo(localMedia.getMimeType()) ? R.color.picture_color_half_white : R.color.picture_color_20), Mode.SRC_ATOP);
                        }
                        localMedia.setMaxSelectEnabledMask(PictureMimeType.isHasVideo(localMedia.getMimeType()));
                    } else if (PictureMimeType.isHasVideo(localMedia2.getMimeType())) {
                        if (!(isSelected || PictureMimeType.isHasVideo(localMedia.getMimeType()))) {
                            viewHolder.ivPicture.setColorFilter(ContextCompat.getColor(this.context, PictureMimeType.isHasImage(localMedia.getMimeType()) ? R.color.picture_color_half_white : R.color.picture_color_20), Mode.SRC_ATOP);
                        }
                        localMedia.setMaxSelectEnabledMask(PictureMimeType.isHasImage(localMedia.getMimeType()));
                    }
                } else if (this.config.chooseMode != PictureMimeType.ofVideo() || this.config.maxVideoSelectNum <= 0) {
                    if (!isSelected && getSelectedSize() == this.config.maxSelectNum) {
                        viewHolder.ivPicture.setColorFilter(ContextCompat.getColor(this.context, R.color.picture_color_half_white), Mode.SRC_ATOP);
                    }
                    if (isSelected || getSelectedSize() != this.config.maxSelectNum) {
                        z = false;
                    }
                    localMedia.setMaxSelectEnabledMask(z);
                } else {
                    if (!isSelected && getSelectedSize() == this.config.maxVideoSelectNum) {
                        viewHolder.ivPicture.setColorFilter(ContextCompat.getColor(this.context, R.color.picture_color_half_white), Mode.SRC_ATOP);
                    }
                    if (isSelected || getSelectedSize() != this.config.maxVideoSelectNum) {
                        z = false;
                    }
                    localMedia.setMaxSelectEnabledMask(z);
                }
            }
        } else if (getSelectedSize() >= this.config.maxSelectNum) {
            boolean isSelected2 = viewHolder.tvCheck.isSelected();
            viewHolder.ivPicture.setColorFilter(ContextCompat.getColor(this.context, isSelected2 ? R.color.picture_color_80 : R.color.picture_color_half_white), Mode.SRC_ATOP);
            localMedia.setMaxSelectEnabledMask(isSelected2 ^ 1);
        } else {
            localMedia.setMaxSelectEnabledMask(false);
        }
    }

    public int getItemCount() {
        return this.showCamera ? this.data.size() + 1 : this.data.size();
    }

    public boolean isSelected(LocalMedia localMedia) {
        int size = this.selectData.size();
        for (int i = 0; i < size; i++) {
            LocalMedia localMedia2 = (LocalMedia) this.selectData.get(i);
            if (localMedia2 != null) {
                if (!TextUtils.isEmpty(localMedia2.getPath())) {
                    if (localMedia2.getPath().equals(localMedia.getPath()) || localMedia2.getId() == localMedia.getId()) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    private void notifyCheckChanged(ViewHolder viewHolder, LocalMedia localMedia) {
        viewHolder.tvCheck.setText("");
        int size = this.selectData.size();
        for (int i = 0; i < size; i++) {
            LocalMedia localMedia2 = (LocalMedia) this.selectData.get(i);
            if (localMedia2.getPath().equals(localMedia.getPath()) || localMedia2.getId() == localMedia.getId()) {
                localMedia.setNum(localMedia2.getNum());
                localMedia2.setPosition(localMedia.getPosition());
                viewHolder.tvCheck.setText(String.valueOf(localMedia.getNum()));
            }
        }
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    @android.annotation.SuppressLint({"StringFormatMatches"})
    private void changeCheckboxState(com.luck.picture.lib.adapter.PictureImageGridAdapter.ViewHolder r12, com.luck.picture.lib.entity.LocalMedia r13) {
        /*
        r11 = this;
        r0 = r12.tvCheck;
        r0 = r0.isSelected();
        r1 = r11.selectData;
        r1 = r1.size();
        r2 = 0;
        if (r1 <= 0) goto L_0x001c;
    L_0x000f:
        r3 = r11.selectData;
        r3 = r3.get(r2);
        r3 = (com.luck.picture.lib.entity.LocalMedia) r3;
        r3 = r3.getMimeType();
        goto L_0x001e;
    L_0x001c:
        r3 = "";
    L_0x001e:
        r4 = r11.config;
        r4 = r4.isWithVideoImage;
        r5 = 1;
        if (r4 == 0) goto L_0x0116;
    L_0x0025:
        r3 = 0;
        r4 = 0;
    L_0x0027:
        if (r3 >= r1) goto L_0x0040;
    L_0x0029:
        r6 = r11.selectData;
        r6 = r6.get(r3);
        r6 = (com.luck.picture.lib.entity.LocalMedia) r6;
        r6 = r6.getMimeType();
        r6 = com.luck.picture.lib.config.PictureMimeType.isHasVideo(r6);
        if (r6 == 0) goto L_0x003d;
    L_0x003b:
        r4 = r4 + 1;
    L_0x003d:
        r3 = r3 + 1;
        goto L_0x0027;
    L_0x0040:
        r3 = r13.getMimeType();
        r3 = com.luck.picture.lib.config.PictureMimeType.isHasVideo(r3);
        if (r3 == 0) goto L_0x00ec;
    L_0x004a:
        r3 = r11.config;
        r3 = r3.maxVideoSelectNum;
        if (r3 > 0) goto L_0x005c;
    L_0x0050:
        r12 = r11.context;
        r13 = com.luck.picture.lib.R.string.picture_rule;
        r12 = r12.getString(r13);
        r11.showPromptDialog(r12);
        return;
    L_0x005c:
        r3 = r11.getSelectedSize();
        r6 = r11.config;
        r6 = r6.maxSelectNum;
        if (r3 < r6) goto L_0x007c;
    L_0x0066:
        if (r0 != 0) goto L_0x007c;
    L_0x0068:
        r12 = r11.context;
        r13 = com.luck.picture.lib.R.string.picture_message_max_num;
        r0 = new java.lang.Object[r5];
        r1 = java.lang.Integer.valueOf(r6);
        r0[r2] = r1;
        r12 = r12.getString(r13, r0);
        r11.showPromptDialog(r12);
        return;
    L_0x007c:
        r3 = r11.config;
        r3 = r3.maxVideoSelectNum;
        if (r4 < r3) goto L_0x0096;
    L_0x0082:
        if (r0 != 0) goto L_0x0096;
    L_0x0084:
        r12 = r11.context;
        r13 = r13.getMimeType();
        r0 = r11.config;
        r0 = r0.maxVideoSelectNum;
        r12 = com.luck.picture.lib.tools.StringUtils.getMsg(r12, r13, r0);
        r11.showPromptDialog(r12);
        return;
    L_0x0096:
        if (r0 != 0) goto L_0x00c1;
    L_0x0098:
        r3 = r11.config;
        r3 = r3.videoMinSecond;
        if (r3 <= 0) goto L_0x00c1;
    L_0x009e:
        r3 = r13.getDuration();
        r6 = r11.config;
        r6 = r6.videoMinSecond;
        r7 = (long) r6;
        r9 = (r3 > r7 ? 1 : (r3 == r7 ? 0 : -1));
        if (r9 >= 0) goto L_0x00c1;
    L_0x00ab:
        r12 = r11.context;
        r13 = com.luck.picture.lib.R.string.picture_choose_min_seconds;
        r0 = new java.lang.Object[r5];
        r6 = r6 / 1000;
        r1 = java.lang.Integer.valueOf(r6);
        r0[r2] = r1;
        r12 = r12.getString(r13, r0);
        r11.showPromptDialog(r12);
        return;
    L_0x00c1:
        if (r0 != 0) goto L_0x00ec;
    L_0x00c3:
        r3 = r11.config;
        r3 = r3.videoMaxSecond;
        if (r3 <= 0) goto L_0x00ec;
    L_0x00c9:
        r3 = r13.getDuration();
        r6 = r11.config;
        r6 = r6.videoMaxSecond;
        r7 = (long) r6;
        r9 = (r3 > r7 ? 1 : (r3 == r7 ? 0 : -1));
        if (r9 <= 0) goto L_0x00ec;
    L_0x00d6:
        r12 = r11.context;
        r13 = com.luck.picture.lib.R.string.picture_choose_max_seconds;
        r0 = new java.lang.Object[r5];
        r6 = r6 / 1000;
        r1 = java.lang.Integer.valueOf(r6);
        r0[r2] = r1;
        r12 = r12.getString(r13, r0);
        r11.showPromptDialog(r12);
        return;
    L_0x00ec:
        r3 = r13.getMimeType();
        r3 = com.luck.picture.lib.config.PictureMimeType.isHasImage(r3);
        if (r3 == 0) goto L_0x0214;
    L_0x00f6:
        r3 = r11.getSelectedSize();
        r4 = r11.config;
        r4 = r4.maxSelectNum;
        if (r3 < r4) goto L_0x0214;
    L_0x0100:
        if (r0 != 0) goto L_0x0214;
    L_0x0102:
        r12 = r11.context;
        r13 = com.luck.picture.lib.R.string.picture_message_max_num;
        r0 = new java.lang.Object[r5];
        r1 = java.lang.Integer.valueOf(r4);
        r0[r2] = r1;
        r12 = r12.getString(r13, r0);
        r11.showPromptDialog(r12);
        return;
    L_0x0116:
        r4 = android.text.TextUtils.isEmpty(r3);
        if (r4 != 0) goto L_0x0132;
    L_0x011c:
        r4 = r13.getMimeType();
        r4 = com.luck.picture.lib.config.PictureMimeType.isMimeTypeSame(r3, r4);
        if (r4 != 0) goto L_0x0132;
    L_0x0126:
        r12 = r11.context;
        r13 = com.luck.picture.lib.R.string.picture_rule;
        r12 = r12.getString(r13);
        r11.showPromptDialog(r12);
        return;
    L_0x0132:
        r4 = com.luck.picture.lib.config.PictureMimeType.isHasVideo(r3);
        if (r4 == 0) goto L_0x01a2;
    L_0x0138:
        r4 = r11.config;
        r4 = r4.maxVideoSelectNum;
        if (r4 <= 0) goto L_0x01a2;
    L_0x013e:
        if (r1 < r4) goto L_0x014c;
    L_0x0140:
        if (r0 != 0) goto L_0x014c;
    L_0x0142:
        r12 = r11.context;
        r12 = com.luck.picture.lib.tools.StringUtils.getMsg(r12, r3, r4);
        r11.showPromptDialog(r12);
        return;
    L_0x014c:
        if (r0 != 0) goto L_0x0177;
    L_0x014e:
        r3 = r11.config;
        r3 = r3.videoMinSecond;
        if (r3 <= 0) goto L_0x0177;
    L_0x0154:
        r3 = r13.getDuration();
        r6 = r11.config;
        r6 = r6.videoMinSecond;
        r7 = (long) r6;
        r9 = (r3 > r7 ? 1 : (r3 == r7 ? 0 : -1));
        if (r9 >= 0) goto L_0x0177;
    L_0x0161:
        r12 = r11.context;
        r13 = com.luck.picture.lib.R.string.picture_choose_min_seconds;
        r0 = new java.lang.Object[r5];
        r6 = r6 / 1000;
        r1 = java.lang.Integer.valueOf(r6);
        r0[r2] = r1;
        r12 = r12.getString(r13, r0);
        r11.showPromptDialog(r12);
        return;
    L_0x0177:
        if (r0 != 0) goto L_0x0214;
    L_0x0179:
        r3 = r11.config;
        r3 = r3.videoMaxSecond;
        if (r3 <= 0) goto L_0x0214;
    L_0x017f:
        r3 = r13.getDuration();
        r6 = r11.config;
        r6 = r6.videoMaxSecond;
        r7 = (long) r6;
        r9 = (r3 > r7 ? 1 : (r3 == r7 ? 0 : -1));
        if (r9 <= 0) goto L_0x0214;
    L_0x018c:
        r12 = r11.context;
        r13 = com.luck.picture.lib.R.string.picture_choose_max_seconds;
        r0 = new java.lang.Object[r5];
        r6 = r6 / 1000;
        r1 = java.lang.Integer.valueOf(r6);
        r0[r2] = r1;
        r12 = r12.getString(r13, r0);
        r11.showPromptDialog(r12);
        return;
    L_0x01a2:
        r4 = r11.config;
        r4 = r4.maxSelectNum;
        if (r1 < r4) goto L_0x01b4;
    L_0x01a8:
        if (r0 != 0) goto L_0x01b4;
    L_0x01aa:
        r12 = r11.context;
        r12 = com.luck.picture.lib.tools.StringUtils.getMsg(r12, r3, r4);
        r11.showPromptDialog(r12);
        return;
    L_0x01b4:
        r3 = r13.getMimeType();
        r3 = com.luck.picture.lib.config.PictureMimeType.isHasVideo(r3);
        if (r3 == 0) goto L_0x0214;
    L_0x01be:
        if (r0 != 0) goto L_0x01e9;
    L_0x01c0:
        r3 = r11.config;
        r3 = r3.videoMinSecond;
        if (r3 <= 0) goto L_0x01e9;
    L_0x01c6:
        r3 = r13.getDuration();
        r6 = r11.config;
        r6 = r6.videoMinSecond;
        r7 = (long) r6;
        r9 = (r3 > r7 ? 1 : (r3 == r7 ? 0 : -1));
        if (r9 >= 0) goto L_0x01e9;
    L_0x01d3:
        r12 = r11.context;
        r13 = com.luck.picture.lib.R.string.picture_choose_min_seconds;
        r0 = new java.lang.Object[r5];
        r6 = r6 / 1000;
        r1 = java.lang.Integer.valueOf(r6);
        r0[r2] = r1;
        r12 = r12.getString(r13, r0);
        r11.showPromptDialog(r12);
        return;
    L_0x01e9:
        if (r0 != 0) goto L_0x0214;
    L_0x01eb:
        r3 = r11.config;
        r3 = r3.videoMaxSecond;
        if (r3 <= 0) goto L_0x0214;
    L_0x01f1:
        r3 = r13.getDuration();
        r6 = r11.config;
        r6 = r6.videoMaxSecond;
        r7 = (long) r6;
        r9 = (r3 > r7 ? 1 : (r3 == r7 ? 0 : -1));
        if (r9 <= 0) goto L_0x0214;
    L_0x01fe:
        r12 = r11.context;
        r13 = com.luck.picture.lib.R.string.picture_choose_max_seconds;
        r0 = new java.lang.Object[r5];
        r6 = r6 / 1000;
        r1 = java.lang.Integer.valueOf(r6);
        r0[r2] = r1;
        r12 = r12.getString(r13, r0);
        r11.showPromptDialog(r12);
        return;
    L_0x0214:
        if (r0 == 0) goto L_0x025e;
    L_0x0216:
        r3 = 0;
    L_0x0217:
        if (r3 >= r1) goto L_0x031c;
    L_0x0219:
        r4 = r11.selectData;
        r4 = r4.get(r3);
        r4 = (com.luck.picture.lib.entity.LocalMedia) r4;
        if (r4 == 0) goto L_0x025b;
    L_0x0223:
        r6 = r4.getPath();
        r6 = android.text.TextUtils.isEmpty(r6);
        if (r6 == 0) goto L_0x022e;
    L_0x022d:
        goto L_0x025b;
    L_0x022e:
        r6 = r4.getPath();
        r7 = r13.getPath();
        r6 = r6.equals(r7);
        if (r6 != 0) goto L_0x0248;
    L_0x023c:
        r6 = r4.getId();
        r8 = r13.getId();
        r10 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1));
        if (r10 != 0) goto L_0x025b;
    L_0x0248:
        r13 = r11.selectData;
        r13.remove(r4);
        r11.subSelectPosition();
        r13 = r12.ivPicture;
        r1 = r11.config;
        r1 = r1.zoomAnim;
        com.luck.picture.lib.tools.AnimUtils.disZoom(r13, r1);
        goto L_0x031c;
    L_0x025b:
        r3 = r3 + 1;
        goto L_0x0217;
    L_0x025e:
        r1 = r11.config;
        r1 = r1.selectionMode;
        if (r1 != r5) goto L_0x0267;
    L_0x0264:
        r11.singleRadioMediaImage();
    L_0x0267:
        r1 = r13.getWidth();
        if (r1 == 0) goto L_0x0273;
    L_0x026d:
        r1 = r13.getHeight();
        if (r1 != 0) goto L_0x02f1;
    L_0x0273:
        r1 = -1;
        r13.setOrientation(r1);
        r1 = r13.getPath();
        r1 = com.luck.picture.lib.config.PictureMimeType.isContent(r1);
        if (r1 == 0) goto L_0x02bb;
    L_0x0281:
        r1 = r13.getMimeType();
        r1 = com.luck.picture.lib.config.PictureMimeType.isHasVideo(r1);
        if (r1 == 0) goto L_0x029e;
    L_0x028b:
        r1 = r11.context;
        r3 = r13.getPath();
        r3 = android.net.Uri.parse(r3);
        r1 = com.luck.picture.lib.tools.MediaUtils.getVideoSizeForUri(r1, r3);
        r3 = r1[r2];
        r1 = r1[r5];
        goto L_0x02eb;
    L_0x029e:
        r1 = r13.getMimeType();
        r1 = com.luck.picture.lib.config.PictureMimeType.isHasImage(r1);
        if (r1 == 0) goto L_0x02e9;
    L_0x02a8:
        r1 = r11.context;
        r3 = r13.getPath();
        r3 = android.net.Uri.parse(r3);
        r1 = com.luck.picture.lib.tools.MediaUtils.getImageSizeForUri(r1, r3);
        r3 = r1[r2];
        r1 = r1[r5];
        goto L_0x02eb;
    L_0x02bb:
        r1 = r13.getMimeType();
        r1 = com.luck.picture.lib.config.PictureMimeType.isHasVideo(r1);
        if (r1 == 0) goto L_0x02d2;
    L_0x02c5:
        r1 = r13.getPath();
        r1 = com.luck.picture.lib.tools.MediaUtils.getVideoSizeForUrl(r1);
        r3 = r1[r2];
        r1 = r1[r5];
        goto L_0x02eb;
    L_0x02d2:
        r1 = r13.getMimeType();
        r1 = com.luck.picture.lib.config.PictureMimeType.isHasImage(r1);
        if (r1 == 0) goto L_0x02e9;
    L_0x02dc:
        r1 = r13.getPath();
        r1 = com.luck.picture.lib.tools.MediaUtils.getImageSizeForUrl(r1);
        r3 = r1[r2];
        r1 = r1[r5];
        goto L_0x02eb;
    L_0x02e9:
        r1 = 0;
        r3 = 0;
    L_0x02eb:
        r13.setWidth(r3);
        r13.setHeight(r1);
    L_0x02f1:
        r1 = r11.selectData;
        r1.add(r13);
        r1 = r11.selectData;
        r1 = r1.size();
        r13.setNum(r1);
        r13 = com.luck.picture.lib.tools.VoiceUtils.getInstance();
        r13.play();
        r13 = r12.ivPicture;
        r1 = r11.config;
        r1 = r1.zoomAnim;
        com.luck.picture.lib.tools.AnimUtils.zoom(r13, r1);
        r13 = r12.tvCheck;
        r1 = r11.context;
        r3 = com.luck.picture.lib.R.anim.picture_anim_modal_in;
        r1 = android.view.animation.AnimationUtils.loadAnimation(r1, r3);
        r13.startAnimation(r1);
    L_0x031c:
        r13 = r11.config;
        r1 = r13.isMaxSelectEnabledMask;
        if (r1 == 0) goto L_0x03a5;
    L_0x0322:
        r13 = r13.chooseMode;
        r1 = com.luck.picture.lib.config.PictureMimeType.ofAll();
        if (r13 != r1) goto L_0x035f;
    L_0x032a:
        r13 = r11.config;
        r1 = r13.isWithVideoImage;
        if (r1 == 0) goto L_0x034d;
    L_0x0330:
        r13 = r13.maxVideoSelectNum;
        if (r13 <= 0) goto L_0x034d;
    L_0x0334:
        r13 = r11.getSelectedSize();
        r1 = r11.config;
        r1 = r1.maxSelectNum;
        if (r13 < r1) goto L_0x033f;
    L_0x033e:
        r2 = 1;
    L_0x033f:
        if (r0 == 0) goto L_0x03a5;
    L_0x0341:
        r13 = r11.getSelectedSize();
        r1 = r11.config;
        r1 = r1.maxSelectNum;
        r1 = r1 - r5;
        if (r13 != r1) goto L_0x03a5;
    L_0x034c:
        goto L_0x03a4;
    L_0x034d:
        if (r0 != 0) goto L_0x0356;
    L_0x034f:
        r13 = r11.getSelectedSize();
        if (r13 != r5) goto L_0x0356;
    L_0x0355:
        r2 = 1;
    L_0x0356:
        if (r0 == 0) goto L_0x03a5;
    L_0x0358:
        r13 = r11.getSelectedSize();
        if (r13 != 0) goto L_0x03a5;
    L_0x035e:
        goto L_0x03a4;
    L_0x035f:
        r13 = r11.config;
        r13 = r13.chooseMode;
        r1 = com.luck.picture.lib.config.PictureMimeType.ofVideo();
        if (r13 != r1) goto L_0x038a;
    L_0x0369:
        r13 = r11.config;
        r13 = r13.maxVideoSelectNum;
        if (r13 <= 0) goto L_0x038a;
    L_0x036f:
        if (r0 != 0) goto L_0x037c;
    L_0x0371:
        r13 = r11.getSelectedSize();
        r1 = r11.config;
        r1 = r1.maxVideoSelectNum;
        if (r13 != r1) goto L_0x037c;
    L_0x037b:
        r2 = 1;
    L_0x037c:
        if (r0 == 0) goto L_0x03a5;
    L_0x037e:
        r13 = r11.getSelectedSize();
        r1 = r11.config;
        r1 = r1.maxVideoSelectNum;
        r1 = r1 - r5;
        if (r13 != r1) goto L_0x03a5;
    L_0x0389:
        goto L_0x03a4;
    L_0x038a:
        if (r0 != 0) goto L_0x0397;
    L_0x038c:
        r13 = r11.getSelectedSize();
        r1 = r11.config;
        r1 = r1.maxSelectNum;
        if (r13 != r1) goto L_0x0397;
    L_0x0396:
        r2 = 1;
    L_0x0397:
        if (r0 == 0) goto L_0x03a5;
    L_0x0399:
        r13 = r11.getSelectedSize();
        r1 = r11.config;
        r1 = r1.maxSelectNum;
        r1 = r1 - r5;
        if (r13 != r1) goto L_0x03a5;
    L_0x03a4:
        r2 = 1;
    L_0x03a5:
        if (r2 == 0) goto L_0x03ab;
    L_0x03a7:
        r11.notifyDataSetChanged();
        goto L_0x03b2;
    L_0x03ab:
        r13 = r12.getAdapterPosition();
        r11.notifyItemChanged(r13);
    L_0x03b2:
        r13 = r0 ^ 1;
        r11.selectImage(r12, r13);
        r12 = r11.imageSelectChangedListener;
        if (r12 == 0) goto L_0x03c0;
    L_0x03bb:
        r13 = r11.selectData;
        r12.onChange(r13);
    L_0x03c0:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.luck.picture.lib.adapter.PictureImageGridAdapter.changeCheckboxState(com.luck.picture.lib.adapter.PictureImageGridAdapter$ViewHolder, com.luck.picture.lib.entity.LocalMedia):void");
    }

    private void singleRadioMediaImage() {
        List list = this.selectData;
        if (list != null && list.size() > 0) {
            notifyItemChanged(((LocalMedia) this.selectData.get(0)).position);
            this.selectData.clear();
        }
    }

    private void subSelectPosition() {
        if (this.config.checkNumMode) {
            int size = this.selectData.size();
            int i = 0;
            while (i < size) {
                LocalMedia localMedia = (LocalMedia) this.selectData.get(i);
                i++;
                localMedia.setNum(i);
                notifyItemChanged(localMedia.position);
            }
        }
    }

    public void selectImage(ViewHolder viewHolder, boolean z) {
        viewHolder.tvCheck.setSelected(z);
        if (z) {
            viewHolder.ivPicture.setColorFilter(ContextCompat.getColor(this.context, R.color.picture_color_80), Mode.SRC_ATOP);
        } else {
            viewHolder.ivPicture.setColorFilter(ContextCompat.getColor(this.context, R.color.picture_color_20), Mode.SRC_ATOP);
        }
    }

    private void showPromptDialog(String str) {
        Toast.makeText(this.context, str, 0).show();
    }

    public void setOnPhotoSelectChangedListener(OnPhotoSelectChangedListener onPhotoSelectChangedListener) {
        this.imageSelectChangedListener = onPhotoSelectChangedListener;
    }
}
