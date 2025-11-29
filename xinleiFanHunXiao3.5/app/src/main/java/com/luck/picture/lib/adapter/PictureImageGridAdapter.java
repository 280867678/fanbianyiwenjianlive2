package com.luck.picture.lib.adapter;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.PorterDuff;
import android.net.Uri;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.luck.picture.lib.C3201R;
import com.luck.picture.lib.config.PictureMimeType;
import com.luck.picture.lib.config.PictureSelectionConfig;
import com.luck.picture.lib.engine.ImageEngine;
import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.listener.OnPhotoSelectChangedListener;
import com.luck.picture.lib.tools.AnimUtils;
import com.luck.picture.lib.tools.DateUtils;
import com.luck.picture.lib.tools.MediaUtils;
import com.luck.picture.lib.tools.StringUtils;
import com.luck.picture.lib.tools.ToastUtils;
import com.luck.picture.lib.tools.VoiceUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes7.dex */
public class PictureImageGridAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    private PictureSelectionConfig config;
    private Context context;
    private OnPhotoSelectChangedListener imageSelectChangedListener;
    private boolean showCamera;
    private List<LocalMedia> data = new ArrayList();
    private List<LocalMedia> selectData = new ArrayList();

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
            list = new ArrayList<>();
        }
        this.data = list;
        notifyDataSetChanged();
    }

    public void bindSelectData(List<LocalMedia> list) {
        ArrayList arrayList = new ArrayList();
        int size = list.size();
        for (int i = 0; i < size; i++) {
            arrayList.add(list.get(i));
        }
        this.selectData = arrayList;
        if (!this.config.isSingleDirectReturn) {
            subSelectPosition();
            OnPhotoSelectChangedListener onPhotoSelectChangedListener = this.imageSelectChangedListener;
            if (onPhotoSelectChangedListener != null) {
                onPhotoSelectChangedListener.onChange(this.selectData);
            }
        }
    }

    public List<LocalMedia> getSelectedData() {
        List<LocalMedia> list = this.selectData;
        return list == null ? new ArrayList() : list;
    }

    public int getSelectedSize() {
        List<LocalMedia> list = this.selectData;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public List<LocalMedia> getData() {
        List<LocalMedia> list = this.data;
        return list == null ? new ArrayList() : list;
    }

    public boolean isDataEmpty() {
        List<LocalMedia> list = this.data;
        return list == null || list.size() == 0;
    }

    public void clear() {
        if (getSize() > 0) {
            this.data.clear();
        }
    }

    public int getSize() {
        List<LocalMedia> list = this.data;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public LocalMedia getItem(int i) {
        if (getSize() > 0) {
            return this.data.get(i);
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        return (!this.showCamera || i != 0) ? 2 : 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        if (i == 1) {
            return new CameraViewHolder(LayoutInflater.from(this.context).inflate(C3201R.C3207layout.picture_item_camera, viewGroup, false));
        }
        return new ViewHolder(LayoutInflater.from(this.context).inflate(C3201R.C3207layout.picture_image_grid_item, viewGroup, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NotNull RecyclerView.ViewHolder viewHolder, final int i) {
        if (getItemViewType(i) == 1) {
            ((CameraViewHolder) viewHolder).headerView.setOnClickListener(new View.OnClickListener() { // from class: com.luck.picture.lib.adapter.-$$Lambda$PictureImageGridAdapter$qvbHL3G2CY7hZL16_NieLEof5nI
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PictureImageGridAdapter.this.lambda$onBindViewHolder$0$PictureImageGridAdapter(view);
                }
            });
            return;
        }
        final ViewHolder viewHolder2 = (ViewHolder) viewHolder;
        final LocalMedia localMedia = this.data.get(this.showCamera ? i - 1 : i);
        localMedia.position = viewHolder2.getAdapterPosition();
        String path = localMedia.getPath();
        final String mimeType = localMedia.getMimeType();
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
        if (isHasVideo || PictureMimeType.isHasAudio(mimeType)) {
            viewHolder2.tvDuration.setVisibility(0);
            viewHolder2.tvDuration.setText(DateUtils.formatDurationTime(localMedia.getDuration()));
            viewHolder2.tvDuration.setCompoundDrawablesRelativeWithIntrinsicBounds(isHasVideo ? C3201R.C3204drawable.picture_icon_video : C3201R.C3204drawable.picture_icon_audio, 0, 0, 0);
        } else {
            viewHolder2.tvDuration.setVisibility(8);
        }
        if (this.config.chooseMode == PictureMimeType.ofAudio()) {
            viewHolder2.ivPicture.setImageResource(C3201R.C3204drawable.picture_audio_placeholder);
        } else {
            ImageEngine imageEngine = PictureSelectionConfig.imageEngine;
            if (imageEngine != null) {
                imageEngine.loadGridImage(this.context, path, viewHolder2.ivPicture);
            }
        }
        PictureSelectionConfig pictureSelectionConfig = this.config;
        if (pictureSelectionConfig.enablePreview || pictureSelectionConfig.enPreviewVideo || pictureSelectionConfig.enablePreviewAudio) {
            viewHolder2.btnCheck.setOnClickListener(new View.OnClickListener() { // from class: com.luck.picture.lib.adapter.-$$Lambda$PictureImageGridAdapter$uWypJ7SggKAZmJ-3tZnGmgpWnc4
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PictureImageGridAdapter.this.lambda$onBindViewHolder$1$PictureImageGridAdapter(viewHolder2, localMedia, mimeType, view);
                }
            });
        }
        viewHolder2.contentView.setOnClickListener(new View.OnClickListener() { // from class: com.luck.picture.lib.adapter.-$$Lambda$PictureImageGridAdapter$PgVgZMJtlqgUy4Fuo95Ra5c5haQ
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PictureImageGridAdapter.this.lambda$onBindViewHolder$2$PictureImageGridAdapter(localMedia, mimeType, i, viewHolder2, view);
            }
        });
    }

    public /* synthetic */ void lambda$onBindViewHolder$0$PictureImageGridAdapter(View view) {
        OnPhotoSelectChangedListener onPhotoSelectChangedListener = this.imageSelectChangedListener;
        if (onPhotoSelectChangedListener != null) {
            onPhotoSelectChangedListener.onTakePhoto();
        }
    }

    public /* synthetic */ void lambda$onBindViewHolder$1$PictureImageGridAdapter(ViewHolder viewHolder, LocalMedia localMedia, String str, View view) {
        String str2 = null;
        if (this.config.isMaxSelectEnabledMask && !viewHolder.tvCheck.isSelected()) {
            int selectedSize = getSelectedSize();
            PictureSelectionConfig pictureSelectionConfig = this.config;
            if (selectedSize >= pictureSelectionConfig.maxSelectNum) {
                Context context = this.context;
                if (pictureSelectionConfig.chooseMode != PictureMimeType.ofAll()) {
                    str2 = localMedia.getMimeType();
                }
                showPromptDialog(StringUtils.getMsg(context, str2, this.config.maxSelectNum));
                return;
            }
        }
        String realPath = localMedia.getRealPath();
        if (TextUtils.isEmpty(realPath) || new File(realPath).exists()) {
            Context context2 = this.context;
            PictureSelectionConfig pictureSelectionConfig2 = this.config;
            MediaUtils.setOrientationAsynchronous(context2, localMedia, pictureSelectionConfig2.isAndroidQChangeWH, pictureSelectionConfig2.isAndroidQChangeVideoWH, null);
            changeCheckboxState(viewHolder, localMedia);
            return;
        }
        Context context3 = this.context;
        ToastUtils.m1314s(context3, PictureMimeType.m1315s(context3, str));
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x005e, code lost:
        if (r10.selectionMode != 1) goto L_0x0060;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x006e, code lost:
        if (r7.selectionMode != 1) goto L_0x0072;
     */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00d7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* synthetic */ void lambda$onBindViewHolder$2$PictureImageGridAdapter(LocalMedia localMedia, String str, int i, ViewHolder viewHolder, View view) {
        boolean z;
        if (!this.config.isMaxSelectEnabledMask || !localMedia.isMaxSelectEnabledMask()) {
            String realPath = localMedia.getRealPath();
            if (TextUtils.isEmpty(realPath) || new File(realPath).exists()) {
                if (this.showCamera) {
                    i--;
                }
                if (i != -1) {
                    Context context = this.context;
                    PictureSelectionConfig pictureSelectionConfig = this.config;
                    MediaUtils.setOrientationAsynchronous(context, localMedia, pictureSelectionConfig.isAndroidQChangeWH, pictureSelectionConfig.isAndroidQChangeVideoWH, null);
                    if (!PictureMimeType.isHasImage(str) || !this.config.enablePreview) {
                        if (PictureMimeType.isHasVideo(str)) {
                            PictureSelectionConfig pictureSelectionConfig2 = this.config;
                            if (!pictureSelectionConfig2.enPreviewVideo) {
                            }
                        }
                        if (PictureMimeType.isHasAudio(str)) {
                            PictureSelectionConfig pictureSelectionConfig3 = this.config;
                            if (!pictureSelectionConfig3.enablePreviewAudio) {
                            }
                        }
                        z = false;
                        if (!z) {
                            if (PictureMimeType.isHasVideo(localMedia.getMimeType())) {
                                if (this.config.videoMinSecond > 0) {
                                    long duration = localMedia.getDuration();
                                    int i2 = this.config.videoMinSecond;
                                    if (duration < i2) {
                                        showPromptDialog(this.context.getString(C3201R.string.picture_choose_min_seconds, Integer.valueOf(i2 / 1000)));
                                        return;
                                    }
                                }
                                if (this.config.videoMaxSecond > 0) {
                                    long duration2 = localMedia.getDuration();
                                    int i3 = this.config.videoMaxSecond;
                                    if (duration2 > i3) {
                                        showPromptDialog(this.context.getString(C3201R.string.picture_choose_max_seconds, Integer.valueOf(i3 / 1000)));
                                        return;
                                    }
                                }
                            }
                            this.imageSelectChangedListener.onPictureClick(localMedia, i);
                            return;
                        }
                        changeCheckboxState(viewHolder, localMedia);
                        return;
                    }
                    z = true;
                    if (!z) {
                    }
                }
            } else {
                Context context2 = this.context;
                ToastUtils.m1314s(context2, PictureMimeType.m1315s(context2, str));
            }
        }
    }

    private void dispatchHandleMask(ViewHolder viewHolder, LocalMedia localMedia) {
        PictureSelectionConfig pictureSelectionConfig = this.config;
        boolean z = true;
        if (!pictureSelectionConfig.isWithVideoImage || pictureSelectionConfig.maxVideoSelectNum <= 0) {
            LocalMedia localMedia2 = this.selectData.size() > 0 ? this.selectData.get(0) : null;
            if (localMedia2 != null) {
                boolean isSelected = viewHolder.tvCheck.isSelected();
                if (this.config.chooseMode == PictureMimeType.ofAll()) {
                    if (PictureMimeType.isHasImage(localMedia2.getMimeType())) {
                        if (!isSelected && !PictureMimeType.isHasImage(localMedia.getMimeType())) {
                            viewHolder.ivPicture.setColorFilter(ContextCompat.getColor(this.context, PictureMimeType.isHasVideo(localMedia.getMimeType()) ? C3201R.C3203color.picture_color_half_white : C3201R.C3203color.picture_color_20), PorterDuff.Mode.SRC_ATOP);
                        }
                        localMedia.setMaxSelectEnabledMask(PictureMimeType.isHasVideo(localMedia.getMimeType()));
                    } else if (PictureMimeType.isHasVideo(localMedia2.getMimeType())) {
                        if (!isSelected && !PictureMimeType.isHasVideo(localMedia.getMimeType())) {
                            viewHolder.ivPicture.setColorFilter(ContextCompat.getColor(this.context, PictureMimeType.isHasImage(localMedia.getMimeType()) ? C3201R.C3203color.picture_color_half_white : C3201R.C3203color.picture_color_20), PorterDuff.Mode.SRC_ATOP);
                        }
                        localMedia.setMaxSelectEnabledMask(PictureMimeType.isHasImage(localMedia.getMimeType()));
                    }
                } else if (this.config.chooseMode != PictureMimeType.ofVideo() || this.config.maxVideoSelectNum <= 0) {
                    if (!isSelected && getSelectedSize() == this.config.maxSelectNum) {
                        viewHolder.ivPicture.setColorFilter(ContextCompat.getColor(this.context, C3201R.C3203color.picture_color_half_white), PorterDuff.Mode.SRC_ATOP);
                    }
                    if (isSelected || getSelectedSize() != this.config.maxSelectNum) {
                        z = false;
                    }
                    localMedia.setMaxSelectEnabledMask(z);
                } else {
                    if (!isSelected && getSelectedSize() == this.config.maxVideoSelectNum) {
                        viewHolder.ivPicture.setColorFilter(ContextCompat.getColor(this.context, C3201R.C3203color.picture_color_half_white), PorterDuff.Mode.SRC_ATOP);
                    }
                    if (isSelected || getSelectedSize() != this.config.maxVideoSelectNum) {
                        z = false;
                    }
                    localMedia.setMaxSelectEnabledMask(z);
                }
            }
        } else if (getSelectedSize() >= this.config.maxSelectNum) {
            boolean isSelected2 = viewHolder.tvCheck.isSelected();
            viewHolder.ivPicture.setColorFilter(ContextCompat.getColor(this.context, isSelected2 ? C3201R.C3203color.picture_color_80 : C3201R.C3203color.picture_color_half_white), PorterDuff.Mode.SRC_ATOP);
            localMedia.setMaxSelectEnabledMask(!isSelected2);
        } else {
            localMedia.setMaxSelectEnabledMask(false);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.showCamera ? this.data.size() + 1 : this.data.size();
    }

    /* loaded from: classes7.dex */
    public class CameraViewHolder extends RecyclerView.ViewHolder {
        View headerView;
        TextView tvCamera;

        public CameraViewHolder(View view) {
            super(view);
            this.headerView = view;
            this.tvCamera = (TextView) view.findViewById(C3201R.C3205id.tvCamera);
            this.tvCamera.setText(PictureImageGridAdapter.this.config.chooseMode == PictureMimeType.ofAudio() ? PictureImageGridAdapter.this.context.getString(C3201R.string.picture_tape) : PictureImageGridAdapter.this.context.getString(C3201R.string.picture_take_picture));
        }
    }

    /* loaded from: classes7.dex */
    public class ViewHolder extends RecyclerView.ViewHolder {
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
            this.ivPicture = (ImageView) view.findViewById(C3201R.C3205id.ivPicture);
            this.tvCheck = (TextView) view.findViewById(C3201R.C3205id.tvCheck);
            this.btnCheck = view.findViewById(C3201R.C3205id.btnCheck);
            this.tvDuration = (TextView) view.findViewById(C3201R.C3205id.tv_duration);
            this.tvIsGif = (TextView) view.findViewById(C3201R.C3205id.tv_isGif);
            this.tvLongChart = (TextView) view.findViewById(C3201R.C3205id.tv_long_chart);
            if (PictureImageGridAdapter.this.config.style != null && PictureImageGridAdapter.this.config.style.pictureCheckedStyle != 0) {
                this.tvCheck.setBackgroundResource(PictureImageGridAdapter.this.config.style.pictureCheckedStyle);
            }
        }
    }

    public boolean isSelected(LocalMedia localMedia) {
        int size = this.selectData.size();
        for (int i = 0; i < size; i++) {
            LocalMedia localMedia2 = this.selectData.get(i);
            if (!(localMedia2 == null || TextUtils.isEmpty(localMedia2.getPath()) || (!localMedia2.getPath().equals(localMedia.getPath()) && localMedia2.getId() != localMedia.getId()))) {
                return true;
            }
        }
        return false;
    }

    private void notifyCheckChanged(ViewHolder viewHolder, LocalMedia localMedia) {
        viewHolder.tvCheck.setText("");
        int size = this.selectData.size();
        for (int i = 0; i < size; i++) {
            LocalMedia localMedia2 = this.selectData.get(i);
            if (localMedia2.getPath().equals(localMedia.getPath()) || localMedia2.getId() == localMedia.getId()) {
                localMedia.setNum(localMedia2.getNum());
                localMedia2.setPosition(localMedia.getPosition());
                viewHolder.tvCheck.setText(String.valueOf(localMedia.getNum()));
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:150:0x034a, code lost:
        if (getSelectedSize() == (r11.config.maxSelectNum - 1)) goto L_0x03a4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:157:0x035c, code lost:
        if (getSelectedSize() == 0) goto L_0x03a4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:168:0x0387, code lost:
        if (getSelectedSize() == (r11.config.maxVideoSelectNum - 1)) goto L_0x03a4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:175:0x03a2, code lost:
        if (getSelectedSize() == (r11.config.maxSelectNum - 1)) goto L_0x03a4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:176:0x03a4, code lost:
        r2 = true;
     */
    @SuppressLint({"StringFormatMatches"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void changeCheckboxState(ViewHolder viewHolder, LocalMedia localMedia) {
        int i;
        int i2;
        int i3;
        boolean isSelected = viewHolder.tvCheck.isSelected();
        int size = this.selectData.size();
        boolean z = false;
        String mimeType = size > 0 ? this.selectData.get(0).getMimeType() : "";
        if (this.config.isWithVideoImage) {
            int i4 = 0;
            for (int i5 = 0; i5 < size; i5++) {
                if (PictureMimeType.isHasVideo(this.selectData.get(i5).getMimeType())) {
                    i4++;
                }
            }
            if (PictureMimeType.isHasVideo(localMedia.getMimeType())) {
                if (this.config.maxVideoSelectNum <= 0) {
                    showPromptDialog(this.context.getString(C3201R.string.picture_rule));
                    return;
                }
                int selectedSize = getSelectedSize();
                int i6 = this.config.maxSelectNum;
                if (selectedSize >= i6 && !isSelected) {
                    showPromptDialog(this.context.getString(C3201R.string.picture_message_max_num, Integer.valueOf(i6)));
                    return;
                } else if (i4 < this.config.maxVideoSelectNum || isSelected) {
                    if (!isSelected && this.config.videoMinSecond > 0) {
                        long duration = localMedia.getDuration();
                        int i7 = this.config.videoMinSecond;
                        if (duration < i7) {
                            showPromptDialog(this.context.getString(C3201R.string.picture_choose_min_seconds, Integer.valueOf(i7 / 1000)));
                            return;
                        }
                    }
                    if (!isSelected && this.config.videoMaxSecond > 0) {
                        long duration2 = localMedia.getDuration();
                        int i8 = this.config.videoMaxSecond;
                        if (duration2 > i8) {
                            showPromptDialog(this.context.getString(C3201R.string.picture_choose_max_seconds, Integer.valueOf(i8 / 1000)));
                            return;
                        }
                    }
                } else {
                    showPromptDialog(StringUtils.getMsg(this.context, localMedia.getMimeType(), this.config.maxVideoSelectNum));
                    return;
                }
            }
            if (PictureMimeType.isHasImage(localMedia.getMimeType())) {
                int selectedSize2 = getSelectedSize();
                int i9 = this.config.maxSelectNum;
                if (selectedSize2 >= i9 && !isSelected) {
                    showPromptDialog(this.context.getString(C3201R.string.picture_message_max_num, Integer.valueOf(i9)));
                    return;
                }
            }
        } else if (!TextUtils.isEmpty(mimeType) && !PictureMimeType.isMimeTypeSame(mimeType, localMedia.getMimeType())) {
            showPromptDialog(this.context.getString(C3201R.string.picture_rule));
            return;
        } else if (!PictureMimeType.isHasVideo(mimeType) || (i3 = this.config.maxVideoSelectNum) <= 0) {
            int i10 = this.config.maxSelectNum;
            if (size >= i10 && !isSelected) {
                showPromptDialog(StringUtils.getMsg(this.context, mimeType, i10));
                return;
            } else if (PictureMimeType.isHasVideo(localMedia.getMimeType())) {
                if (!isSelected && this.config.videoMinSecond > 0) {
                    long duration3 = localMedia.getDuration();
                    int i11 = this.config.videoMinSecond;
                    if (duration3 < i11) {
                        showPromptDialog(this.context.getString(C3201R.string.picture_choose_min_seconds, Integer.valueOf(i11 / 1000)));
                        return;
                    }
                }
                if (!isSelected && this.config.videoMaxSecond > 0) {
                    long duration4 = localMedia.getDuration();
                    int i12 = this.config.videoMaxSecond;
                    if (duration4 > i12) {
                        showPromptDialog(this.context.getString(C3201R.string.picture_choose_max_seconds, Integer.valueOf(i12 / 1000)));
                        return;
                    }
                }
            }
        } else if (size < i3 || isSelected) {
            if (!isSelected && this.config.videoMinSecond > 0) {
                long duration5 = localMedia.getDuration();
                int i13 = this.config.videoMinSecond;
                if (duration5 < i13) {
                    showPromptDialog(this.context.getString(C3201R.string.picture_choose_min_seconds, Integer.valueOf(i13 / 1000)));
                    return;
                }
            }
            if (!isSelected && this.config.videoMaxSecond > 0) {
                long duration6 = localMedia.getDuration();
                int i14 = this.config.videoMaxSecond;
                if (duration6 > i14) {
                    showPromptDialog(this.context.getString(C3201R.string.picture_choose_max_seconds, Integer.valueOf(i14 / 1000)));
                    return;
                }
            }
        } else {
            showPromptDialog(StringUtils.getMsg(this.context, mimeType, i3));
            return;
        }
        if (isSelected) {
            for (int i15 = 0; i15 < size; i15++) {
                LocalMedia localMedia2 = this.selectData.get(i15);
                if (!(localMedia2 == null || TextUtils.isEmpty(localMedia2.getPath()) || (!localMedia2.getPath().equals(localMedia.getPath()) && localMedia2.getId() != localMedia.getId()))) {
                    this.selectData.remove(localMedia2);
                    subSelectPosition();
                    AnimUtils.disZoom(viewHolder.ivPicture, this.config.zoomAnim);
                    break;
                }
            }
        } else {
            if (this.config.selectionMode == 1) {
                singleRadioMediaImage();
            }
            if (localMedia.getWidth() == 0 || localMedia.getHeight() == 0) {
                localMedia.setOrientation(-1);
                if (PictureMimeType.isContent(localMedia.getPath())) {
                    if (PictureMimeType.isHasVideo(localMedia.getMimeType())) {
                        int[] videoSizeForUri = MediaUtils.getVideoSizeForUri(this.context, Uri.parse(localMedia.getPath()));
                        i = videoSizeForUri[0];
                        i2 = videoSizeForUri[1];
                    } else {
                        if (PictureMimeType.isHasImage(localMedia.getMimeType())) {
                            int[] imageSizeForUri = MediaUtils.getImageSizeForUri(this.context, Uri.parse(localMedia.getPath()));
                            i = imageSizeForUri[0];
                            i2 = imageSizeForUri[1];
                        }
                        i2 = 0;
                        i = 0;
                    }
                    localMedia.setWidth(i);
                    localMedia.setHeight(i2);
                } else {
                    if (PictureMimeType.isHasVideo(localMedia.getMimeType())) {
                        int[] videoSizeForUrl = MediaUtils.getVideoSizeForUrl(localMedia.getPath());
                        i = videoSizeForUrl[0];
                        i2 = videoSizeForUrl[1];
                    } else {
                        if (PictureMimeType.isHasImage(localMedia.getMimeType())) {
                            int[] imageSizeForUrl = MediaUtils.getImageSizeForUrl(localMedia.getPath());
                            i = imageSizeForUrl[0];
                            i2 = imageSizeForUrl[1];
                        }
                        i2 = 0;
                        i = 0;
                    }
                    localMedia.setWidth(i);
                    localMedia.setHeight(i2);
                }
            }
            this.selectData.add(localMedia);
            localMedia.setNum(this.selectData.size());
            VoiceUtils.getInstance().play();
            AnimUtils.zoom(viewHolder.ivPicture, this.config.zoomAnim);
            viewHolder.tvCheck.startAnimation(AnimationUtils.loadAnimation(this.context, C3201R.C3202anim.picture_anim_modal_in));
        }
        PictureSelectionConfig pictureSelectionConfig = this.config;
        if (pictureSelectionConfig.isMaxSelectEnabledMask) {
            if (pictureSelectionConfig.chooseMode == PictureMimeType.ofAll()) {
                PictureSelectionConfig pictureSelectionConfig2 = this.config;
                if (!pictureSelectionConfig2.isWithVideoImage || pictureSelectionConfig2.maxVideoSelectNum <= 0) {
                    if (!isSelected && getSelectedSize() == 1) {
                        z = true;
                    }
                    if (isSelected) {
                    }
                } else {
                    if (getSelectedSize() >= this.config.maxSelectNum) {
                        z = true;
                    }
                    if (isSelected) {
                    }
                }
            } else if (this.config.chooseMode != PictureMimeType.ofVideo() || this.config.maxVideoSelectNum <= 0) {
                if (!isSelected && getSelectedSize() == this.config.maxSelectNum) {
                    z = true;
                }
                if (isSelected) {
                }
            } else {
                if (!isSelected && getSelectedSize() == this.config.maxVideoSelectNum) {
                    z = true;
                }
                if (isSelected) {
                }
            }
        }
        if (z) {
            notifyDataSetChanged();
        } else {
            notifyItemChanged(viewHolder.getAdapterPosition());
        }
        selectImage(viewHolder, !isSelected);
        OnPhotoSelectChangedListener onPhotoSelectChangedListener = this.imageSelectChangedListener;
        if (onPhotoSelectChangedListener != null) {
            onPhotoSelectChangedListener.onChange(this.selectData);
        }
    }

    private void singleRadioMediaImage() {
        List<LocalMedia> list = this.selectData;
        if (list != null && list.size() > 0) {
            notifyItemChanged(this.selectData.get(0).position);
            this.selectData.clear();
        }
    }

    private void subSelectPosition() {
        if (this.config.checkNumMode) {
            int size = this.selectData.size();
            int i = 0;
            while (i < size) {
                LocalMedia localMedia = this.selectData.get(i);
                i++;
                localMedia.setNum(i);
                notifyItemChanged(localMedia.position);
            }
        }
    }

    public void selectImage(ViewHolder viewHolder, boolean z) {
        viewHolder.tvCheck.setSelected(z);
        if (z) {
            viewHolder.ivPicture.setColorFilter(ContextCompat.getColor(this.context, C3201R.C3203color.picture_color_80), PorterDuff.Mode.SRC_ATOP);
        } else {
            viewHolder.ivPicture.setColorFilter(ContextCompat.getColor(this.context, C3201R.C3203color.picture_color_20), PorterDuff.Mode.SRC_ATOP);
        }
    }

    private void showPromptDialog(String str) {
        Toast.makeText(this.context, str, 0).show();
    }

    public void setOnPhotoSelectChangedListener(OnPhotoSelectChangedListener onPhotoSelectChangedListener) {
        this.imageSelectChangedListener = onPhotoSelectChangedListener;
    }
}
