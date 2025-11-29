package com.luck.picture.lib;

import android.text.TextUtils;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.luck.picture.lib.config.PictureMimeType;
import com.luck.picture.lib.config.PictureSelectionConfig;
import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.style.PictureParameterStyle;
import com.luck.picture.lib.tools.AttrsUtils;
import com.luck.picture.lib.widget.FolderPopWindow;
import java.util.List;

/* loaded from: classes7.dex */
public class PictureSelectorWeChatStyleActivity extends PictureSelectorActivity {
    private TextView mPictureSendView;
    private RelativeLayout rlAlbum;

    @Override // com.luck.picture.lib.PictureSelectorActivity, com.luck.picture.lib.PictureBaseActivity
    public int getResourceId() {
        return C3201R.C3207layout.picture_wechat_style_selector;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.luck.picture.lib.PictureSelectorActivity, com.luck.picture.lib.PictureBaseActivity
    public void initWidgets() {
        super.initWidgets();
        this.rlAlbum = (RelativeLayout) findViewById(C3201R.C3205id.rlAlbum);
        this.mPictureSendView = (TextView) findViewById(C3201R.C3205id.picture_send);
        this.mPictureSendView.setOnClickListener(this);
        this.mPictureSendView.setText(getString(C3201R.string.picture_send));
        this.mTvPicturePreview.setTextSize(16.0f);
        this.mCbOriginal.setTextSize(16.0f);
        PictureSelectionConfig pictureSelectionConfig = this.config;
        int i = 0;
        boolean z = pictureSelectionConfig.selectionMode == 1 && pictureSelectionConfig.isSingleDirectReturn;
        TextView textView = this.mPictureSendView;
        if (z) {
            i = 8;
        }
        textView.setVisibility(i);
        if (this.rlAlbum.getLayoutParams() != null && (this.rlAlbum.getLayoutParams() instanceof RelativeLayout.LayoutParams)) {
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.rlAlbum.getLayoutParams();
            if (z) {
                layoutParams.addRule(14);
            } else {
                layoutParams.addRule(1, C3201R.C3205id.pictureLeftBack);
            }
        }
    }

    @Override // com.luck.picture.lib.PictureSelectorActivity, com.luck.picture.lib.PictureBaseActivity
    public void initPictureSelectorStyle() {
        PictureParameterStyle pictureParameterStyle = this.config.style;
        if (pictureParameterStyle != null) {
            int i = pictureParameterStyle.pictureUnCompleteBackgroundStyle;
            if (i != 0) {
                this.mPictureSendView.setBackgroundResource(i);
            } else {
                this.mPictureSendView.setBackgroundResource(C3201R.C3204drawable.picture_send_button_default_bg);
            }
            int i2 = this.config.style.pictureBottomBgColor;
            if (i2 != 0) {
                this.mBottomLayout.setBackgroundColor(i2);
            } else {
                this.mBottomLayout.setBackgroundColor(ContextCompat.getColor(getContext(), C3201R.C3203color.picture_color_grey));
            }
            PictureParameterStyle pictureParameterStyle2 = this.config.style;
            int i3 = pictureParameterStyle2.pictureUnCompleteTextColor;
            if (i3 != 0) {
                this.mPictureSendView.setTextColor(i3);
            } else {
                int i4 = pictureParameterStyle2.pictureCancelTextColor;
                if (i4 != 0) {
                    this.mPictureSendView.setTextColor(i4);
                } else {
                    this.mPictureSendView.setTextColor(ContextCompat.getColor(getContext(), C3201R.C3203color.picture_color_53575e));
                }
            }
            int i5 = this.config.style.pictureRightTextSize;
            if (i5 != 0) {
                this.mPictureSendView.setTextSize(i5);
            }
            if (this.config.style.pictureOriginalFontColor == 0) {
                this.mCbOriginal.setTextColor(ContextCompat.getColor(this, C3201R.C3203color.picture_color_white));
            }
            PictureSelectionConfig pictureSelectionConfig = this.config;
            if (pictureSelectionConfig.isOriginalControl && pictureSelectionConfig.style.pictureOriginalControlStyle == 0) {
                this.mCbOriginal.setButtonDrawable(ContextCompat.getDrawable(this, C3201R.C3204drawable.picture_original_wechat_checkbox));
            }
            int i6 = this.config.style.pictureContainerBackgroundColor;
            if (i6 != 0) {
                this.container.setBackgroundColor(i6);
            }
            int i7 = this.config.style.pictureWeChatTitleBackgroundStyle;
            if (i7 != 0) {
                this.rlAlbum.setBackgroundResource(i7);
            } else {
                this.rlAlbum.setBackgroundResource(C3201R.C3204drawable.picture_album_bg);
            }
            if (!TextUtils.isEmpty(this.config.style.pictureUnCompleteText)) {
                this.mPictureSendView.setText(this.config.style.pictureUnCompleteText);
            }
        } else {
            this.mPictureSendView.setBackgroundResource(C3201R.C3204drawable.picture_send_button_default_bg);
            this.rlAlbum.setBackgroundResource(C3201R.C3204drawable.picture_album_bg);
            this.mPictureSendView.setTextColor(ContextCompat.getColor(getContext(), C3201R.C3203color.picture_color_53575e));
            int typeValueColor = AttrsUtils.getTypeValueColor(getContext(), C3201R.attr.picture_bottom_bg);
            RelativeLayout relativeLayout = this.mBottomLayout;
            if (typeValueColor == 0) {
                typeValueColor = ContextCompat.getColor(getContext(), C3201R.C3203color.picture_color_grey);
            }
            relativeLayout.setBackgroundColor(typeValueColor);
            this.mCbOriginal.setTextColor(ContextCompat.getColor(this, C3201R.C3203color.picture_color_white));
            this.mIvArrow.setImageDrawable(ContextCompat.getDrawable(this, C3201R.C3204drawable.picture_icon_wechat_down));
            if (this.config.isOriginalControl) {
                this.mCbOriginal.setButtonDrawable(ContextCompat.getDrawable(this, C3201R.C3204drawable.picture_original_wechat_checkbox));
            }
        }
        super.initPictureSelectorStyle();
        goneParentView();
    }

    private void goneParentView() {
        this.mTvPictureRight.setVisibility(8);
        this.mTvPictureImgNum.setVisibility(8);
        this.mTvPictureOk.setVisibility(8);
    }

    @Override // com.luck.picture.lib.PictureSelectorActivity
    protected void changeImageNumber(List<LocalMedia> list) {
        if (this.mPictureSendView != null) {
            int size = list.size();
            if (size != 0) {
                this.mPictureSendView.setEnabled(true);
                this.mPictureSendView.setSelected(true);
                this.mTvPicturePreview.setEnabled(true);
                this.mTvPicturePreview.setSelected(true);
                initCompleteText(list);
                PictureParameterStyle pictureParameterStyle = this.config.style;
                if (pictureParameterStyle != null) {
                    int i = pictureParameterStyle.pictureCompleteBackgroundStyle;
                    if (i != 0) {
                        this.mPictureSendView.setBackgroundResource(i);
                    } else {
                        this.mPictureSendView.setBackgroundResource(C3201R.C3204drawable.picture_send_button_bg);
                    }
                    int i2 = this.config.style.pictureCompleteTextColor;
                    if (i2 != 0) {
                        this.mPictureSendView.setTextColor(i2);
                    } else {
                        this.mPictureSendView.setTextColor(ContextCompat.getColor(getContext(), C3201R.C3203color.picture_color_white));
                    }
                    int i3 = this.config.style.picturePreviewTextColor;
                    if (i3 != 0) {
                        this.mTvPicturePreview.setTextColor(i3);
                    } else {
                        this.mTvPicturePreview.setTextColor(ContextCompat.getColor(getContext(), C3201R.C3203color.picture_color_white));
                    }
                    if (!TextUtils.isEmpty(this.config.style.picturePreviewText)) {
                        this.mTvPicturePreview.setText(this.config.style.picturePreviewText);
                    } else {
                        this.mTvPicturePreview.setText(getString(C3201R.string.picture_preview_num, new Object[]{Integer.valueOf(size)}));
                    }
                } else {
                    this.mPictureSendView.setBackgroundResource(C3201R.C3204drawable.picture_send_button_bg);
                    this.mPictureSendView.setTextColor(ContextCompat.getColor(getContext(), C3201R.C3203color.picture_color_white));
                    this.mTvPicturePreview.setTextColor(ContextCompat.getColor(getContext(), C3201R.C3203color.picture_color_white));
                    this.mTvPicturePreview.setText(getString(C3201R.string.picture_preview_num, new Object[]{Integer.valueOf(size)}));
                }
            } else {
                this.mPictureSendView.setEnabled(false);
                this.mPictureSendView.setSelected(false);
                this.mTvPicturePreview.setEnabled(false);
                this.mTvPicturePreview.setSelected(false);
                PictureParameterStyle pictureParameterStyle2 = this.config.style;
                if (pictureParameterStyle2 != null) {
                    int i4 = pictureParameterStyle2.pictureUnCompleteBackgroundStyle;
                    if (i4 != 0) {
                        this.mPictureSendView.setBackgroundResource(i4);
                    } else {
                        this.mPictureSendView.setBackgroundResource(C3201R.C3204drawable.picture_send_button_default_bg);
                    }
                    int i5 = this.config.style.pictureUnCompleteTextColor;
                    if (i5 != 0) {
                        this.mPictureSendView.setTextColor(i5);
                    } else {
                        this.mPictureSendView.setTextColor(ContextCompat.getColor(getContext(), C3201R.C3203color.picture_color_53575e));
                    }
                    int i6 = this.config.style.pictureUnPreviewTextColor;
                    if (i6 != 0) {
                        this.mTvPicturePreview.setTextColor(i6);
                    } else {
                        this.mTvPicturePreview.setTextColor(ContextCompat.getColor(getContext(), C3201R.C3203color.picture_color_9b));
                    }
                    if (!TextUtils.isEmpty(this.config.style.pictureUnCompleteText)) {
                        this.mPictureSendView.setText(this.config.style.pictureUnCompleteText);
                    } else {
                        this.mPictureSendView.setText(getString(C3201R.string.picture_send));
                    }
                    if (!TextUtils.isEmpty(this.config.style.pictureUnPreviewText)) {
                        this.mTvPicturePreview.setText(this.config.style.pictureUnPreviewText);
                    } else {
                        this.mTvPicturePreview.setText(getString(C3201R.string.picture_preview));
                    }
                } else {
                    this.mPictureSendView.setBackgroundResource(C3201R.C3204drawable.picture_send_button_default_bg);
                    this.mPictureSendView.setTextColor(ContextCompat.getColor(getContext(), C3201R.C3203color.picture_color_53575e));
                    this.mTvPicturePreview.setTextColor(ContextCompat.getColor(getContext(), C3201R.C3203color.picture_color_9b));
                    this.mTvPicturePreview.setText(getString(C3201R.string.picture_preview));
                    this.mPictureSendView.setText(getString(C3201R.string.picture_send));
                }
            }
        }
    }

    @Override // com.luck.picture.lib.PictureSelectorActivity, android.view.View.OnClickListener
    public void onClick(View view) {
        super.onClick(view);
        if (view.getId() == C3201R.C3205id.picture_send) {
            FolderPopWindow folderPopWindow = this.folderWindow;
            if (folderPopWindow == null || !folderPopWindow.isShowing()) {
                this.mTvPictureOk.performClick();
            } else {
                this.folderWindow.dismiss();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.luck.picture.lib.PictureSelectorActivity
    public void onChangeData(List<LocalMedia> list) {
        super.onChangeData(list);
        initCompleteText(list);
    }

    @Override // com.luck.picture.lib.PictureBaseActivity
    protected void initCompleteText(List<LocalMedia> list) {
        int i;
        int size = list.size();
        boolean z = this.config.style != null;
        PictureSelectionConfig pictureSelectionConfig = this.config;
        if (!pictureSelectionConfig.isWithVideoImage) {
            if (!PictureMimeType.isHasVideo(list.get(0).getMimeType()) || (i = this.config.maxVideoSelectNum) <= 0) {
                i = this.config.maxSelectNum;
            }
            PictureSelectionConfig pictureSelectionConfig2 = this.config;
            if (pictureSelectionConfig2.selectionMode == 1) {
                if (!(z && pictureSelectionConfig2.style.isCompleteReplaceNum) || TextUtils.isEmpty(this.config.style.pictureCompleteText)) {
                    this.mPictureSendView.setText((!z || TextUtils.isEmpty(this.config.style.pictureCompleteText)) ? getString(C3201R.string.picture_send) : this.config.style.pictureCompleteText);
                } else {
                    this.mPictureSendView.setText(String.format(this.config.style.pictureCompleteText, Integer.valueOf(size), 1));
                }
            } else {
                if (!(z && pictureSelectionConfig2.style.isCompleteReplaceNum) || TextUtils.isEmpty(this.config.style.pictureCompleteText)) {
                    this.mPictureSendView.setText((!z || TextUtils.isEmpty(this.config.style.pictureUnCompleteText)) ? getString(C3201R.string.picture_send_num, new Object[]{Integer.valueOf(size), Integer.valueOf(i)}) : this.config.style.pictureUnCompleteText);
                } else {
                    this.mPictureSendView.setText(String.format(this.config.style.pictureCompleteText, Integer.valueOf(size), Integer.valueOf(i)));
                }
            }
        } else if (pictureSelectionConfig.selectionMode != 1) {
            if (!(z && pictureSelectionConfig.style.isCompleteReplaceNum) || TextUtils.isEmpty(this.config.style.pictureCompleteText)) {
                this.mPictureSendView.setText((!z || TextUtils.isEmpty(this.config.style.pictureUnCompleteText)) ? getString(C3201R.string.picture_send_num, new Object[]{Integer.valueOf(size), Integer.valueOf(this.config.maxSelectNum)}) : this.config.style.pictureUnCompleteText);
            } else {
                this.mPictureSendView.setText(String.format(this.config.style.pictureCompleteText, Integer.valueOf(size), Integer.valueOf(this.config.maxSelectNum)));
            }
        } else if (size <= 0) {
            this.mPictureSendView.setText((!z || TextUtils.isEmpty(pictureSelectionConfig.style.pictureUnCompleteText)) ? getString(C3201R.string.picture_send) : this.config.style.pictureUnCompleteText);
        } else {
            if (!(z && pictureSelectionConfig.style.isCompleteReplaceNum) || TextUtils.isEmpty(this.config.style.pictureCompleteText)) {
                this.mPictureSendView.setText((!z || TextUtils.isEmpty(this.config.style.pictureCompleteText)) ? getString(C3201R.string.picture_send) : this.config.style.pictureCompleteText);
            } else {
                this.mPictureSendView.setText(String.format(this.config.style.pictureCompleteText, Integer.valueOf(size), 1));
            }
        }
    }
}
