package com.luck.picture.lib;

import android.text.TextUtils;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.luck.picture.lib.adapter.PictureWeChatPreviewGalleryAdapter;
import com.luck.picture.lib.config.PictureMimeType;
import com.luck.picture.lib.config.PictureSelectionConfig;
import com.luck.picture.lib.decoration.GridSpacingItemDecoration;
import com.luck.picture.lib.decoration.WrapContentLinearLayoutManager;
import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.style.PictureParameterStyle;
import com.luck.picture.lib.tools.ScreenUtils;
import java.util.List;

/* loaded from: classes7.dex */
public class PictureSelectorPreviewWeChatStyleActivity extends PicturePreviewActivity {
    private static final int ALPHA_DURATION = 300;
    private View bottomLine;
    private PictureWeChatPreviewGalleryAdapter mGalleryAdapter;
    private TextView mPictureSendView;
    private RecyclerView mRvGallery;
    private TextView tvSelected;

    @Override // com.luck.picture.lib.PicturePreviewActivity, com.luck.picture.lib.PictureBaseActivity
    public int getResourceId() {
        return C3201R.C3207layout.picture_wechat_style_preview;
    }

    private void goneParent() {
        if (this.tvMediaNum.getVisibility() == 0) {
            this.tvMediaNum.setVisibility(8);
        }
        if (this.mTvPictureOk.getVisibility() == 0) {
            this.mTvPictureOk.setVisibility(8);
        }
        if (!TextUtils.isEmpty(this.check.getText())) {
            this.check.setText("");
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00eb, code lost:
        r5 = true;
     */
    @Override // com.luck.picture.lib.PicturePreviewActivity, com.luck.picture.lib.PictureBaseActivity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void initWidgets() {
        super.initWidgets();
        goneParent();
        this.mRvGallery = (RecyclerView) findViewById(C3201R.C3205id.rv_gallery);
        this.bottomLine = findViewById(C3201R.C3205id.bottomLine);
        this.tvSelected = (TextView) findViewById(C3201R.C3205id.tv_selected);
        this.mPictureSendView = (TextView) findViewById(C3201R.C3205id.picture_send);
        this.mPictureSendView.setOnClickListener(this);
        this.mPictureSendView.setText(getString(C3201R.string.picture_send));
        this.mCbOriginal.setTextSize(16.0f);
        this.mGalleryAdapter = new PictureWeChatPreviewGalleryAdapter(this.config);
        WrapContentLinearLayoutManager wrapContentLinearLayoutManager = new WrapContentLinearLayoutManager(getContext());
        wrapContentLinearLayoutManager.setOrientation(0);
        this.mRvGallery.setLayoutManager(wrapContentLinearLayoutManager);
        this.mRvGallery.addItemDecoration(new GridSpacingItemDecoration(Integer.MAX_VALUE, ScreenUtils.dip2px(this, 8.0f), false));
        this.mRvGallery.setAdapter(this.mGalleryAdapter);
        this.mGalleryAdapter.setItemClickListener(new PictureWeChatPreviewGalleryAdapter.OnItemClickListener() { // from class: com.luck.picture.lib.-$$Lambda$PictureSelectorPreviewWeChatStyleActivity$97r5QCu-IyU6ssyaPnvNBU2xzfw
            @Override // com.luck.picture.lib.adapter.PictureWeChatPreviewGalleryAdapter.OnItemClickListener
            public final void onItemClick(int i, LocalMedia localMedia, View view) {
                PictureSelectorPreviewWeChatStyleActivity.this.lambda$initWidgets$0$PictureSelectorPreviewWeChatStyleActivity(i, localMedia, view);
            }
        });
        if (this.isBottomPreview) {
            List<LocalMedia> list = this.selectData;
            if (list != null && list.size() > this.position) {
                int size = this.selectData.size();
                for (int i = 0; i < size; i++) {
                    this.selectData.get(i).setChecked(false);
                }
                this.selectData.get(this.position).setChecked(true);
                return;
            }
            return;
        }
        List<LocalMedia> list2 = this.selectData;
        int size2 = list2 != null ? list2.size() : 0;
        for (int i2 = 0; i2 < size2; i2++) {
            LocalMedia localMedia = this.selectData.get(i2);
            if (isEqualsDirectory(localMedia.getParentFolderName(), this.currentDirectory)) {
                boolean z = this.isShowCamera ? false : false;
                localMedia.setChecked(z);
            }
        }
    }

    public /* synthetic */ void lambda$initWidgets$0$PictureSelectorPreviewWeChatStyleActivity(int i, LocalMedia localMedia, View view) {
        if (this.viewPager != null && localMedia != null && isEqualsDirectory(localMedia.getParentFolderName(), this.currentDirectory)) {
            if (!this.isBottomPreview) {
                i = this.isShowCamera ? localMedia.position - 1 : localMedia.position;
            }
            this.viewPager.setCurrentItem(i);
        }
    }

    private boolean isEqualsDirectory(String str, String str2) {
        return this.isBottomPreview || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || str2.equals(getString(C3201R.string.picture_camera_roll)) || str.equals(str2);
    }

    @Override // com.luck.picture.lib.PicturePreviewActivity, com.luck.picture.lib.PictureBaseActivity
    public void initPictureSelectorStyle() {
        super.initPictureSelectorStyle();
        PictureParameterStyle pictureParameterStyle = this.config.style;
        if (pictureParameterStyle != null) {
            int i = pictureParameterStyle.pictureCompleteBackgroundStyle;
            if (i != 0) {
                this.mPictureSendView.setBackgroundResource(i);
            } else {
                this.mPictureSendView.setBackgroundResource(C3201R.C3204drawable.picture_send_button_bg);
            }
            int i2 = this.config.style.pictureRightTextSize;
            if (i2 != 0) {
                this.mPictureSendView.setTextSize(i2);
            }
            if (!TextUtils.isEmpty(this.config.style.pictureWeChatPreviewSelectedText)) {
                this.tvSelected.setText(this.config.style.pictureWeChatPreviewSelectedText);
            }
            int i3 = this.config.style.pictureWeChatPreviewSelectedTextSize;
            if (i3 != 0) {
                this.tvSelected.setTextSize(i3);
            }
            int i4 = this.config.style.picturePreviewBottomBgColor;
            if (i4 != 0) {
                this.selectBarLayout.setBackgroundColor(i4);
            } else {
                this.selectBarLayout.setBackgroundColor(ContextCompat.getColor(getContext(), C3201R.C3203color.picture_color_half_grey));
            }
            PictureParameterStyle pictureParameterStyle2 = this.config.style;
            int i5 = pictureParameterStyle2.pictureCompleteTextColor;
            if (i5 != 0) {
                this.mPictureSendView.setTextColor(i5);
            } else {
                int i6 = pictureParameterStyle2.pictureCancelTextColor;
                if (i6 != 0) {
                    this.mPictureSendView.setTextColor(i6);
                } else {
                    this.mPictureSendView.setTextColor(ContextCompat.getColor(getContext(), C3201R.C3203color.picture_color_white));
                }
            }
            if (this.config.style.pictureOriginalFontColor == 0) {
                this.mCbOriginal.setTextColor(ContextCompat.getColor(this, C3201R.C3203color.picture_color_white));
            }
            int i7 = this.config.style.pictureWeChatChooseStyle;
            if (i7 != 0) {
                this.check.setBackgroundResource(i7);
            } else {
                this.check.setBackgroundResource(C3201R.C3204drawable.picture_wechat_select_cb);
            }
            PictureSelectionConfig pictureSelectionConfig = this.config;
            if (pictureSelectionConfig.isOriginalControl && pictureSelectionConfig.style.pictureOriginalControlStyle == 0) {
                this.mCbOriginal.setButtonDrawable(ContextCompat.getDrawable(this, C3201R.C3204drawable.picture_original_wechat_checkbox));
            }
            int i8 = this.config.style.pictureWeChatLeftBackStyle;
            if (i8 != 0) {
                this.pictureLeftBack.setImageResource(i8);
            } else {
                this.pictureLeftBack.setImageResource(C3201R.C3204drawable.picture_icon_back);
            }
            if (!TextUtils.isEmpty(this.config.style.pictureUnCompleteText)) {
                this.mPictureSendView.setText(this.config.style.pictureUnCompleteText);
            }
        } else {
            this.mPictureSendView.setBackgroundResource(C3201R.C3204drawable.picture_send_button_bg);
            this.mPictureSendView.setTextColor(ContextCompat.getColor(getContext(), C3201R.C3203color.picture_color_white));
            this.selectBarLayout.setBackgroundColor(ContextCompat.getColor(getContext(), C3201R.C3203color.picture_color_half_grey));
            this.check.setBackgroundResource(C3201R.C3204drawable.picture_wechat_select_cb);
            this.pictureLeftBack.setImageResource(C3201R.C3204drawable.picture_icon_back);
            this.mCbOriginal.setTextColor(ContextCompat.getColor(this, C3201R.C3203color.picture_color_white));
            if (this.config.isOriginalControl) {
                this.mCbOriginal.setButtonDrawable(ContextCompat.getDrawable(this, C3201R.C3204drawable.picture_original_wechat_checkbox));
            }
        }
        onSelectNumChange(false);
    }

    @Override // com.luck.picture.lib.PicturePreviewActivity, android.view.View.OnClickListener
    public void onClick(View view) {
        super.onClick(view);
        if (view.getId() == C3201R.C3205id.picture_send) {
            boolean z = true;
            if (this.selectData.size() != 0) {
                this.mTvPictureOk.performClick();
                return;
            }
            this.btnCheck.performClick();
            if (this.selectData.size() == 0) {
                z = false;
            }
            if (z) {
                this.mTvPictureOk.performClick();
            }
        }
    }

    @Override // com.luck.picture.lib.PicturePreviewActivity
    protected void onUpdateSelectedChange(LocalMedia localMedia) {
        onChangeMediaStatus(localMedia);
    }

    @Override // com.luck.picture.lib.PicturePreviewActivity
    protected void onSelectedChange(boolean z, LocalMedia localMedia) {
        if (z) {
            localMedia.setChecked(true);
            if (this.config.selectionMode == 1) {
                this.mGalleryAdapter.addSingleMediaToData(localMedia);
            }
        } else {
            localMedia.setChecked(false);
            this.mGalleryAdapter.removeMediaToData(localMedia);
            if (this.isBottomPreview) {
                List<LocalMedia> list = this.selectData;
                if (list != null) {
                    int size = list.size();
                    int i = this.position;
                    if (size > i) {
                        this.selectData.get(i).setChecked(true);
                    }
                }
                if (this.mGalleryAdapter.isDataEmpty()) {
                    onActivityBackPressed();
                } else {
                    int currentItem = this.viewPager.getCurrentItem();
                    this.adapter.remove(currentItem);
                    this.adapter.removeCacheView(currentItem);
                    this.position = currentItem;
                    this.tvTitle.setText(getString(C3201R.string.picture_preview_image_num, new Object[]{Integer.valueOf(this.position + 1), Integer.valueOf(this.adapter.getSize())}));
                    this.check.setSelected(true);
                    this.adapter.notifyDataSetChanged();
                }
            }
        }
        int itemCount = this.mGalleryAdapter.getItemCount();
        if (itemCount > 5) {
            this.mRvGallery.smoothScrollToPosition(itemCount - 1);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.luck.picture.lib.PicturePreviewActivity
    public void onPageSelectedChange(LocalMedia localMedia) {
        super.onPageSelectedChange(localMedia);
        goneParent();
        if (!this.config.previewEggs) {
            onChangeMediaStatus(localMedia);
        }
    }

    private void onChangeMediaStatus(LocalMedia localMedia) {
        int itemCount;
        PictureWeChatPreviewGalleryAdapter pictureWeChatPreviewGalleryAdapter = this.mGalleryAdapter;
        if (pictureWeChatPreviewGalleryAdapter != null && (itemCount = pictureWeChatPreviewGalleryAdapter.getItemCount()) > 0) {
            boolean z = false;
            for (int i = 0; i < itemCount; i++) {
                LocalMedia item = this.mGalleryAdapter.getItem(i);
                if (item != null && !TextUtils.isEmpty(item.getPath())) {
                    boolean isChecked = item.isChecked();
                    boolean z2 = item.getPath().equals(localMedia.getPath()) || item.getId() == localMedia.getId();
                    if (!z) {
                        z = (isChecked && !z2) || (!isChecked && z2);
                    }
                    item.setChecked(z2);
                }
            }
            if (z) {
                this.mGalleryAdapter.notifyDataSetChanged();
            }
        }
    }

    @Override // com.luck.picture.lib.PicturePreviewActivity
    protected void onSelectNumChange(boolean z) {
        if (this.mPictureSendView != null) {
            goneParent();
            if (this.selectData.size() != 0) {
                initCompleteText(this.selectData.size());
                if (this.mRvGallery.getVisibility() == 8) {
                    this.mRvGallery.animate().alpha(1.0f).setDuration(300L).setInterpolator(new AccelerateInterpolator());
                    this.mRvGallery.setVisibility(0);
                    this.bottomLine.animate().alpha(1.0f).setDuration(300L).setInterpolator(new AccelerateInterpolator());
                    this.bottomLine.setVisibility(0);
                    this.mGalleryAdapter.setNewData(this.selectData);
                }
                PictureParameterStyle pictureParameterStyle = this.config.style;
                if (pictureParameterStyle != null) {
                    int i = pictureParameterStyle.pictureCompleteTextColor;
                    if (i != 0) {
                        this.mPictureSendView.setTextColor(i);
                    }
                    int i2 = this.config.style.pictureCompleteBackgroundStyle;
                    if (i2 != 0) {
                        this.mPictureSendView.setBackgroundResource(i2);
                        return;
                    }
                    return;
                }
                this.mPictureSendView.setTextColor(ContextCompat.getColor(getContext(), C3201R.C3203color.picture_color_white));
                this.mPictureSendView.setBackgroundResource(C3201R.C3204drawable.picture_send_button_bg);
                return;
            }
            PictureParameterStyle pictureParameterStyle2 = this.config.style;
            if (pictureParameterStyle2 == null || TextUtils.isEmpty(pictureParameterStyle2.pictureUnCompleteText)) {
                this.mPictureSendView.setText(getString(C3201R.string.picture_send));
            } else {
                this.mPictureSendView.setText(this.config.style.pictureUnCompleteText);
            }
            this.mRvGallery.animate().alpha(0.0f).setDuration(300L).setInterpolator(new AccelerateInterpolator());
            this.mRvGallery.setVisibility(8);
            this.bottomLine.animate().alpha(0.0f).setDuration(300L).setInterpolator(new AccelerateInterpolator());
            this.bottomLine.setVisibility(8);
        }
    }

    @Override // com.luck.picture.lib.PicturePreviewActivity, com.luck.picture.lib.PictureBaseActivity
    protected void initCompleteText(int i) {
        int i2;
        boolean z = this.config.style != null;
        PictureSelectionConfig pictureSelectionConfig = this.config;
        if (!pictureSelectionConfig.isWithVideoImage) {
            if (!PictureMimeType.isHasVideo(this.selectData.get(0).getMimeType()) || (i2 = this.config.maxVideoSelectNum) <= 0) {
                i2 = this.config.maxSelectNum;
            }
            PictureSelectionConfig pictureSelectionConfig2 = this.config;
            if (pictureSelectionConfig2.selectionMode != 1) {
                if (!(z && pictureSelectionConfig2.style.isCompleteReplaceNum) || TextUtils.isEmpty(this.config.style.pictureCompleteText)) {
                    this.mPictureSendView.setText((!z || TextUtils.isEmpty(this.config.style.pictureUnCompleteText)) ? getString(C3201R.string.picture_send_num, new Object[]{Integer.valueOf(this.selectData.size()), Integer.valueOf(i2)}) : this.config.style.pictureUnCompleteText);
                } else {
                    this.mPictureSendView.setText(String.format(this.config.style.pictureCompleteText, Integer.valueOf(this.selectData.size()), Integer.valueOf(i2)));
                }
            } else if (i <= 0) {
                this.mPictureSendView.setText((!z || TextUtils.isEmpty(pictureSelectionConfig2.style.pictureUnCompleteText)) ? getString(C3201R.string.picture_send) : this.config.style.pictureUnCompleteText);
            } else {
                if (!(z && pictureSelectionConfig2.style.isCompleteReplaceNum) || TextUtils.isEmpty(this.config.style.pictureCompleteText)) {
                    this.mPictureSendView.setText((!z || TextUtils.isEmpty(this.config.style.pictureCompleteText)) ? getString(C3201R.string.picture_send) : this.config.style.pictureCompleteText);
                } else {
                    this.mPictureSendView.setText(String.format(this.config.style.pictureCompleteText, Integer.valueOf(this.selectData.size()), 1));
                }
            }
        } else if (pictureSelectionConfig.selectionMode != 1) {
            if (!(z && pictureSelectionConfig.style.isCompleteReplaceNum) || TextUtils.isEmpty(this.config.style.pictureCompleteText)) {
                this.mPictureSendView.setText((!z || TextUtils.isEmpty(this.config.style.pictureUnCompleteText)) ? getString(C3201R.string.picture_send_num, new Object[]{Integer.valueOf(this.selectData.size()), Integer.valueOf(this.config.maxSelectNum)}) : this.config.style.pictureUnCompleteText);
            } else {
                this.mPictureSendView.setText(String.format(this.config.style.pictureCompleteText, Integer.valueOf(this.selectData.size()), Integer.valueOf(this.config.maxSelectNum)));
            }
        } else if (i <= 0) {
            this.mPictureSendView.setText((!z || TextUtils.isEmpty(pictureSelectionConfig.style.pictureUnCompleteText)) ? getString(C3201R.string.picture_send) : this.config.style.pictureUnCompleteText);
        } else {
            if (!(z && pictureSelectionConfig.style.isCompleteReplaceNum) || TextUtils.isEmpty(this.config.style.pictureCompleteText)) {
                this.mPictureSendView.setText((!z || TextUtils.isEmpty(this.config.style.pictureCompleteText)) ? getString(C3201R.string.picture_send) : this.config.style.pictureCompleteText);
            } else {
                this.mPictureSendView.setText(String.format(this.config.style.pictureCompleteText, Integer.valueOf(this.selectData.size()), 1));
            }
        }
    }
}
