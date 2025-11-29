package com.luck.picture.lib.adapter;

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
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
            return new CameraViewHolder(LayoutInflater.from(this.context).inflate(R.layout.picture_item_camera, viewGroup, false));
        }
        return new ViewHolder(LayoutInflater.from(this.context).inflate(R.layout.picture_image_grid_item, viewGroup, false));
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
            viewHolder2.tvDuration.setCompoundDrawablesRelativeWithIntrinsicBounds(isHasVideo ? R.drawable.picture_icon_video : R.drawable.picture_icon_audio, 0, 0, 0);
        } else {
            viewHolder2.tvDuration.setVisibility(8);
        }
        if (this.config.chooseMode == PictureMimeType.ofAudio()) {
            viewHolder2.ivPicture.setImageResource(R.drawable.picture_audio_placeholder);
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
        ToastUtils.s(context3, PictureMimeType.s(context3, str));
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
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public /* synthetic */ void lambda$onBindViewHolder$2$PictureImageGridAdapter(com.luck.picture.lib.entity.LocalMedia r6, java.lang.String r7, int r8, com.luck.picture.lib.adapter.PictureImageGridAdapter.ViewHolder r9, android.view.View r10) {
        /*
            r5 = this;
            com.luck.picture.lib.config.PictureSelectionConfig r10 = r5.config
            boolean r10 = r10.isMaxSelectEnabledMask
            if (r10 == 0) goto L_0x000d
            boolean r10 = r6.isMaxSelectEnabledMask()
            if (r10 == 0) goto L_0x000d
            return
        L_0x000d:
            java.lang.String r10 = r6.getRealPath()
            boolean r0 = android.text.TextUtils.isEmpty(r10)
            if (r0 != 0) goto L_0x002c
            java.io.File r0 = new java.io.File
            r0.<init>(r10)
            boolean r10 = r0.exists()
            if (r10 != 0) goto L_0x002c
            android.content.Context r6 = r5.context
            java.lang.String r7 = com.luck.picture.lib.config.PictureMimeType.s(r6, r7)
            com.luck.picture.lib.tools.ToastUtils.s(r6, r7)
            return
        L_0x002c:
            boolean r10 = r5.showCamera
            if (r10 == 0) goto L_0x0032
            int r8 = r8 + (-1)
        L_0x0032:
            r10 = -1
            if (r8 != r10) goto L_0x0036
            return
        L_0x0036:
            android.content.Context r10 = r5.context
            com.luck.picture.lib.config.PictureSelectionConfig r0 = r5.config
            boolean r1 = r0.isAndroidQChangeWH
            boolean r0 = r0.isAndroidQChangeVideoWH
            r2 = 0
            com.luck.picture.lib.tools.MediaUtils.setOrientationAsynchronous(r10, r6, r1, r0, r2)
            boolean r10 = com.luck.picture.lib.config.PictureMimeType.isHasImage(r7)
            r0 = 0
            r1 = 1
            if (r10 == 0) goto L_0x0050
            com.luck.picture.lib.config.PictureSelectionConfig r10 = r5.config
            boolean r10 = r10.enablePreview
            if (r10 != 0) goto L_0x0070
        L_0x0050:
            boolean r10 = com.luck.picture.lib.config.PictureMimeType.isHasVideo(r7)
            if (r10 == 0) goto L_0x0060
            com.luck.picture.lib.config.PictureSelectionConfig r10 = r5.config
            boolean r2 = r10.enPreviewVideo
            if (r2 != 0) goto L_0x0070
            int r10 = r10.selectionMode
            if (r10 == r1) goto L_0x0070
        L_0x0060:
            boolean r7 = com.luck.picture.lib.config.PictureMimeType.isHasAudio(r7)
            if (r7 == 0) goto L_0x0072
            com.luck.picture.lib.config.PictureSelectionConfig r7 = r5.config
            boolean r10 = r7.enablePreviewAudio
            if (r10 != 0) goto L_0x0070
            int r7 = r7.selectionMode
            if (r7 != r1) goto L_0x0072
        L_0x0070:
            r7 = 1
            goto L_0x0073
        L_0x0072:
            r7 = 0
        L_0x0073:
            if (r7 == 0) goto L_0x00d7
            java.lang.String r7 = r6.getMimeType()
            boolean r7 = com.luck.picture.lib.config.PictureMimeType.isHasVideo(r7)
            if (r7 == 0) goto L_0x00d1
            com.luck.picture.lib.config.PictureSelectionConfig r7 = r5.config
            int r7 = r7.videoMinSecond
            if (r7 <= 0) goto L_0x00a8
            long r9 = r6.getDuration()
            com.luck.picture.lib.config.PictureSelectionConfig r7 = r5.config
            int r7 = r7.videoMinSecond
            long r2 = (long) r7
            int r4 = (r9 > r2 ? 1 : (r9 == r2 ? 0 : -1))
            if (r4 >= 0) goto L_0x00a8
            android.content.Context r6 = r5.context
            int r8 = com.luck.picture.lib.R.string.picture_choose_min_seconds
            java.lang.Object[] r9 = new java.lang.Object[r1]
            int r7 = r7 / 1000
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            r9[r0] = r7
            java.lang.String r6 = r6.getString(r8, r9)
            r5.showPromptDialog(r6)
            return
        L_0x00a8:
            com.luck.picture.lib.config.PictureSelectionConfig r7 = r5.config
            int r7 = r7.videoMaxSecond
            if (r7 <= 0) goto L_0x00d1
            long r9 = r6.getDuration()
            com.luck.picture.lib.config.PictureSelectionConfig r7 = r5.config
            int r7 = r7.videoMaxSecond
            long r2 = (long) r7
            int r4 = (r9 > r2 ? 1 : (r9 == r2 ? 0 : -1))
            if (r4 <= 0) goto L_0x00d1
            android.content.Context r6 = r5.context
            int r8 = com.luck.picture.lib.R.string.picture_choose_max_seconds
            java.lang.Object[] r9 = new java.lang.Object[r1]
            int r7 = r7 / 1000
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            r9[r0] = r7
            java.lang.String r6 = r6.getString(r8, r9)
            r5.showPromptDialog(r6)
            return
        L_0x00d1:
            com.luck.picture.lib.listener.OnPhotoSelectChangedListener r7 = r5.imageSelectChangedListener
            r7.onPictureClick(r6, r8)
            goto L_0x00da
        L_0x00d7:
            r5.changeCheckboxState(r9, r6)
        L_0x00da:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.luck.picture.lib.adapter.PictureImageGridAdapter.lambda$onBindViewHolder$2$PictureImageGridAdapter(com.luck.picture.lib.entity.LocalMedia, java.lang.String, int, com.luck.picture.lib.adapter.PictureImageGridAdapter$ViewHolder, android.view.View):void");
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
                            viewHolder.ivPicture.setColorFilter(ContextCompat.getColor(this.context, PictureMimeType.isHasVideo(localMedia.getMimeType()) ? R.color.picture_color_half_white : R.color.picture_color_20), PorterDuff.Mode.SRC_ATOP);
                        }
                        localMedia.setMaxSelectEnabledMask(PictureMimeType.isHasVideo(localMedia.getMimeType()));
                    } else if (PictureMimeType.isHasVideo(localMedia2.getMimeType())) {
                        if (!isSelected && !PictureMimeType.isHasVideo(localMedia.getMimeType())) {
                            viewHolder.ivPicture.setColorFilter(ContextCompat.getColor(this.context, PictureMimeType.isHasImage(localMedia.getMimeType()) ? R.color.picture_color_half_white : R.color.picture_color_20), PorterDuff.Mode.SRC_ATOP);
                        }
                        localMedia.setMaxSelectEnabledMask(PictureMimeType.isHasImage(localMedia.getMimeType()));
                    }
                } else if (this.config.chooseMode != PictureMimeType.ofVideo() || this.config.maxVideoSelectNum <= 0) {
                    if (!isSelected && getSelectedSize() == this.config.maxSelectNum) {
                        viewHolder.ivPicture.setColorFilter(ContextCompat.getColor(this.context, R.color.picture_color_half_white), PorterDuff.Mode.SRC_ATOP);
                    }
                    if (isSelected || getSelectedSize() != this.config.maxSelectNum) {
                        z = false;
                    }
                    localMedia.setMaxSelectEnabledMask(z);
                } else {
                    if (!isSelected && getSelectedSize() == this.config.maxVideoSelectNum) {
                        viewHolder.ivPicture.setColorFilter(ContextCompat.getColor(this.context, R.color.picture_color_half_white), PorterDuff.Mode.SRC_ATOP);
                    }
                    if (isSelected || getSelectedSize() != this.config.maxVideoSelectNum) {
                        z = false;
                    }
                    localMedia.setMaxSelectEnabledMask(z);
                }
            }
        } else if (getSelectedSize() >= this.config.maxSelectNum) {
            boolean isSelected2 = viewHolder.tvCheck.isSelected();
            viewHolder.ivPicture.setColorFilter(ContextCompat.getColor(this.context, isSelected2 ? R.color.picture_color_80 : R.color.picture_color_half_white), PorterDuff.Mode.SRC_ATOP);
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
            this.tvCamera = (TextView) view.findViewById(R.id.tvCamera);
            this.tvCamera.setText(PictureImageGridAdapter.this.config.chooseMode == PictureMimeType.ofAudio() ? PictureImageGridAdapter.this.context.getString(R.string.picture_tape) : PictureImageGridAdapter.this.context.getString(R.string.picture_take_picture));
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
            this.ivPicture = (ImageView) view.findViewById(R.id.ivPicture);
            this.tvCheck = (TextView) view.findViewById(R.id.tvCheck);
            this.btnCheck = view.findViewById(R.id.btnCheck);
            this.tvDuration = (TextView) view.findViewById(R.id.tv_duration);
            this.tvIsGif = (TextView) view.findViewById(R.id.tv_isGif);
            this.tvLongChart = (TextView) view.findViewById(R.id.tv_long_chart);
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
    @android.annotation.SuppressLint({"StringFormatMatches"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void changeCheckboxState(com.luck.picture.lib.adapter.PictureImageGridAdapter.ViewHolder r12, com.luck.picture.lib.entity.LocalMedia r13) {
        /*
            Method dump skipped, instructions count: 961
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.luck.picture.lib.adapter.PictureImageGridAdapter.changeCheckboxState(com.luck.picture.lib.adapter.PictureImageGridAdapter$ViewHolder, com.luck.picture.lib.entity.LocalMedia):void");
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
            viewHolder.ivPicture.setColorFilter(ContextCompat.getColor(this.context, R.color.picture_color_80), PorterDuff.Mode.SRC_ATOP);
        } else {
            viewHolder.ivPicture.setColorFilter(ContextCompat.getColor(this.context, R.color.picture_color_20), PorterDuff.Mode.SRC_ATOP);
        }
    }

    private void showPromptDialog(String str) {
        Toast.makeText(this.context, str, 0).show();
    }

    public void setOnPhotoSelectChangedListener(OnPhotoSelectChangedListener onPhotoSelectChangedListener) {
        this.imageSelectChangedListener = onPhotoSelectChangedListener;
    }
}
