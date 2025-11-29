package com.luck.picture.lib;

import android.text.TextUtils;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.RelativeLayout.LayoutParams;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.luck.picture.lib.config.PictureMimeType;
import com.luck.picture.lib.config.PictureSelectionConfig;
import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.style.PictureParameterStyle;
import com.luck.picture.lib.tools.AttrsUtils;
import java.util.List;

public class PictureSelectorWeChatStyleActivity extends PictureSelectorActivity {
    private TextView mPictureSendView;
    private RelativeLayout rlAlbum;

    public int getResourceId() {
        return R.layout.picture_wechat_style_selector;
    }

    protected void initWidgets() {
        super.initWidgets();
        this.rlAlbum = (RelativeLayout) findViewById(R.id.rlAlbum);
        this.mPictureSendView = (TextView) findViewById(R.id.picture_send);
        this.mPictureSendView.setOnClickListener(this);
        this.mPictureSendView.setText(getString(R.string.picture_send));
        this.mTvPicturePreview.setTextSize(16.0f);
        this.mCbOriginal.setTextSize(16.0f);
        PictureSelectionConfig pictureSelectionConfig = this.config;
        int i = 0;
        Object obj = (pictureSelectionConfig.selectionMode == 1 && pictureSelectionConfig.isSingleDirectReturn) ? 1 : null;
        TextView textView = this.mPictureSendView;
        if (obj != null) {
            i = 8;
        }
        textView.setVisibility(i);
        if (this.rlAlbum.getLayoutParams() != null && (this.rlAlbum.getLayoutParams() instanceof LayoutParams)) {
            LayoutParams layoutParams = (LayoutParams) this.rlAlbum.getLayoutParams();
            if (obj != null) {
                layoutParams.addRule(14);
            } else {
                layoutParams.addRule(1, R.id.pictureLeftBack);
            }
        }
    }

    public void initPictureSelectorStyle() {
        PictureParameterStyle pictureParameterStyle = this.config.style;
        int i;
        if (pictureParameterStyle != null) {
            i = pictureParameterStyle.pictureUnCompleteBackgroundStyle;
            if (i != 0) {
                this.mPictureSendView.setBackgroundResource(i);
            } else {
                this.mPictureSendView.setBackgroundResource(R.drawable.picture_send_button_default_bg);
            }
            i = this.config.style.pictureBottomBgColor;
            if (i != 0) {
                this.mBottomLayout.setBackgroundColor(i);
            } else {
                this.mBottomLayout.setBackgroundColor(ContextCompat.getColor(getContext(), R.color.picture_color_grey));
            }
            pictureParameterStyle = this.config.style;
            int i2 = pictureParameterStyle.pictureUnCompleteTextColor;
            if (i2 != 0) {
                this.mPictureSendView.setTextColor(i2);
            } else {
                i = pictureParameterStyle.pictureCancelTextColor;
                if (i != 0) {
                    this.mPictureSendView.setTextColor(i);
                } else {
                    this.mPictureSendView.setTextColor(ContextCompat.getColor(getContext(), R.color.picture_color_53575e));
                }
            }
            i = this.config.style.pictureRightTextSize;
            if (i != 0) {
                this.mPictureSendView.setTextSize((float) i);
            }
            if (this.config.style.pictureOriginalFontColor == 0) {
                this.mCbOriginal.setTextColor(ContextCompat.getColor(this, R.color.picture_color_white));
            }
            PictureSelectionConfig pictureSelectionConfig = this.config;
            if (pictureSelectionConfig.isOriginalControl && pictureSelectionConfig.style.pictureOriginalControlStyle == 0) {
                this.mCbOriginal.setButtonDrawable(ContextCompat.getDrawable(this, R.drawable.picture_original_wechat_checkbox));
            }
            i = this.config.style.pictureContainerBackgroundColor;
            if (i != 0) {
                this.container.setBackgroundColor(i);
            }
            i = this.config.style.pictureWeChatTitleBackgroundStyle;
            if (i != 0) {
                this.rlAlbum.setBackgroundResource(i);
            } else {
                this.rlAlbum.setBackgroundResource(R.drawable.picture_album_bg);
            }
            if (!TextUtils.isEmpty(this.config.style.pictureUnCompleteText)) {
                this.mPictureSendView.setText(this.config.style.pictureUnCompleteText);
            }
        } else {
            this.mPictureSendView.setBackgroundResource(R.drawable.picture_send_button_default_bg);
            this.rlAlbum.setBackgroundResource(R.drawable.picture_album_bg);
            this.mPictureSendView.setTextColor(ContextCompat.getColor(getContext(), R.color.picture_color_53575e));
            i = AttrsUtils.getTypeValueColor(getContext(), R.attr.picture_bottom_bg);
            RelativeLayout relativeLayout = this.mBottomLayout;
            if (i == 0) {
                i = ContextCompat.getColor(getContext(), R.color.picture_color_grey);
            }
            relativeLayout.setBackgroundColor(i);
            this.mCbOriginal.setTextColor(ContextCompat.getColor(this, R.color.picture_color_white));
            this.mIvArrow.setImageDrawable(ContextCompat.getDrawable(this, R.drawable.picture_icon_wechat_down));
            if (this.config.isOriginalControl) {
                this.mCbOriginal.setButtonDrawable(ContextCompat.getDrawable(this, R.drawable.picture_original_wechat_checkbox));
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

    protected void changeImageNumber(List<LocalMedia> list) {
        if (this.mPictureSendView != null) {
            if ((list.size() != 0 ? 1 : null) != null) {
                this.mPictureSendView.setEnabled(true);
                this.mPictureSendView.setSelected(true);
                this.mTvPicturePreview.setEnabled(true);
                this.mTvPicturePreview.setSelected(true);
                initCompleteText(list);
                list = this.config.style;
                if (list != null) {
                    list = list.pictureCompleteBackgroundStyle;
                    if (list != null) {
                        this.mPictureSendView.setBackgroundResource(list);
                    } else {
                        this.mPictureSendView.setBackgroundResource(R.drawable.picture_send_button_bg);
                    }
                    list = this.config.style.pictureCompleteTextColor;
                    if (list != null) {
                        this.mPictureSendView.setTextColor(list);
                    } else {
                        this.mPictureSendView.setTextColor(ContextCompat.getColor(getContext(), R.color.picture_color_white));
                    }
                    list = this.config.style.picturePreviewTextColor;
                    if (list != null) {
                        this.mTvPicturePreview.setTextColor(list);
                    } else {
                        this.mTvPicturePreview.setTextColor(ContextCompat.getColor(getContext(), R.color.picture_color_white));
                    }
                    if (TextUtils.isEmpty(this.config.style.picturePreviewText) == null) {
                        this.mTvPicturePreview.setText(this.config.style.picturePreviewText);
                    } else {
                        this.mTvPicturePreview.setText(getString(R.string.picture_preview_num, new Object[]{Integer.valueOf(r0)}));
                    }
                } else {
                    this.mPictureSendView.setBackgroundResource(R.drawable.picture_send_button_bg);
                    this.mPictureSendView.setTextColor(ContextCompat.getColor(getContext(), R.color.picture_color_white));
                    this.mTvPicturePreview.setTextColor(ContextCompat.getColor(getContext(), R.color.picture_color_white));
                    this.mTvPicturePreview.setText(getString(R.string.picture_preview_num, new Object[]{Integer.valueOf(r0)}));
                }
            } else {
                this.mPictureSendView.setEnabled(false);
                this.mPictureSendView.setSelected(false);
                this.mTvPicturePreview.setEnabled(false);
                this.mTvPicturePreview.setSelected(false);
                list = this.config.style;
                if (list != null) {
                    list = list.pictureUnCompleteBackgroundStyle;
                    if (list != null) {
                        this.mPictureSendView.setBackgroundResource(list);
                    } else {
                        this.mPictureSendView.setBackgroundResource(R.drawable.picture_send_button_default_bg);
                    }
                    list = this.config.style.pictureUnCompleteTextColor;
                    if (list != null) {
                        this.mPictureSendView.setTextColor(list);
                    } else {
                        this.mPictureSendView.setTextColor(ContextCompat.getColor(getContext(), R.color.picture_color_53575e));
                    }
                    list = this.config.style.pictureUnPreviewTextColor;
                    if (list != null) {
                        this.mTvPicturePreview.setTextColor(list);
                    } else {
                        this.mTvPicturePreview.setTextColor(ContextCompat.getColor(getContext(), R.color.picture_color_9b));
                    }
                    if (TextUtils.isEmpty(this.config.style.pictureUnCompleteText) == null) {
                        this.mPictureSendView.setText(this.config.style.pictureUnCompleteText);
                    } else {
                        this.mPictureSendView.setText(getString(R.string.picture_send));
                    }
                    if (TextUtils.isEmpty(this.config.style.pictureUnPreviewText) == null) {
                        this.mTvPicturePreview.setText(this.config.style.pictureUnPreviewText);
                    } else {
                        this.mTvPicturePreview.setText(getString(R.string.picture_preview));
                    }
                } else {
                    this.mPictureSendView.setBackgroundResource(R.drawable.picture_send_button_default_bg);
                    this.mPictureSendView.setTextColor(ContextCompat.getColor(getContext(), R.color.picture_color_53575e));
                    this.mTvPicturePreview.setTextColor(ContextCompat.getColor(getContext(), R.color.picture_color_9b));
                    this.mTvPicturePreview.setText(getString(R.string.picture_preview));
                    this.mPictureSendView.setText(getString(R.string.picture_send));
                }
            }
        }
    }

    public void onClick(View view) {
        super.onClick(view);
        if (view.getId() == R.id.picture_send) {
            view = this.folderWindow;
            if (view == null || view.isShowing() == null) {
                this.mTvPictureOk.performClick();
            } else {
                this.folderWindow.dismiss();
            }
        }
    }

    protected void onChangeData(List<LocalMedia> list) {
        super.onChangeData(list);
        initCompleteText(list);
    }

    protected void initCompleteText(List<LocalMedia> list) {
        int size = list.size();
        PictureParameterStyle pictureParameterStyle = this.config.style;
        Integer valueOf = Integer.valueOf(1);
        Object obj = pictureParameterStyle != null ? 1 : null;
        PictureSelectionConfig pictureSelectionConfig = this.config;
        CharSequence string;
        if (!pictureSelectionConfig.isWithVideoImage) {
            Object obj2;
            TextView textView;
            if (PictureMimeType.isHasVideo(((LocalMedia) list.get(0)).getMimeType()) != null) {
                list = this.config.maxVideoSelectNum;
                if (list > null) {
                    pictureSelectionConfig = this.config;
                    if (pictureSelectionConfig.selectionMode != 1) {
                        list = (obj != null || pictureSelectionConfig.style.isCompleteReplaceNum == null) ? null : true;
                        if (list == null && TextUtils.isEmpty(this.config.style.pictureCompleteText) == null) {
                            this.mPictureSendView.setText(String.format(this.config.style.pictureCompleteText, new Object[]{Integer.valueOf(size), valueOf}));
                            return;
                        }
                        list = this.mPictureSendView;
                        if (obj != null || TextUtils.isEmpty(this.config.style.pictureCompleteText)) {
                            string = getString(R.string.picture_send);
                        } else {
                            string = this.config.style.pictureCompleteText;
                        }
                        list.setText(string);
                    }
                    obj2 = (obj == null && pictureSelectionConfig.style.isCompleteReplaceNum) ? 1 : null;
                    if (obj2 != null || TextUtils.isEmpty(this.config.style.pictureCompleteText)) {
                        textView = this.mPictureSendView;
                        if (obj != null || TextUtils.isEmpty(this.config.style.pictureUnCompleteText)) {
                            list = getString(R.string.picture_send_num, new Object[]{Integer.valueOf(size), Integer.valueOf(list)});
                        } else {
                            list = this.config.style.pictureUnCompleteText;
                        }
                        textView.setText(list);
                        return;
                    }
                    this.mPictureSendView.setText(String.format(this.config.style.pictureCompleteText, new Object[]{Integer.valueOf(size), Integer.valueOf(list)}));
                    return;
                }
            }
            list = this.config.maxSelectNum;
            pictureSelectionConfig = this.config;
            if (pictureSelectionConfig.selectionMode != 1) {
                if (obj == null) {
                }
                if (obj2 != null) {
                }
                textView = this.mPictureSendView;
                if (obj != null) {
                }
                list = getString(R.string.picture_send_num, new Object[]{Integer.valueOf(size), Integer.valueOf(list)});
                textView.setText(list);
                return;
            }
            if (obj != null) {
            }
            if (list == null) {
            }
            list = this.mPictureSendView;
            if (obj != null) {
            }
            string = getString(R.string.picture_send);
            list.setText(string);
        } else if (pictureSelectionConfig.selectionMode != 1) {
            list = (obj == null || pictureSelectionConfig.style.isCompleteReplaceNum == null) ? null : true;
            if (list == null || TextUtils.isEmpty(this.config.style.pictureCompleteText) != null) {
                list = this.mPictureSendView;
                if (obj == null || TextUtils.isEmpty(this.config.style.pictureUnCompleteText)) {
                    string = getString(R.string.picture_send_num, new Object[]{Integer.valueOf(size), Integer.valueOf(this.config.maxSelectNum)});
                } else {
                    string = this.config.style.pictureUnCompleteText;
                }
                list.setText(string);
                return;
            }
            this.mPictureSendView.setText(String.format(this.config.style.pictureCompleteText, new Object[]{Integer.valueOf(size), Integer.valueOf(this.config.maxSelectNum)}));
        } else if (size <= 0) {
            list = this.mPictureSendView;
            if (obj == null || TextUtils.isEmpty(pictureSelectionConfig.style.pictureUnCompleteText)) {
                string = getString(R.string.picture_send);
            } else {
                string = this.config.style.pictureUnCompleteText;
            }
            list.setText(string);
        } else {
            list = (obj == null || pictureSelectionConfig.style.isCompleteReplaceNum == null) ? null : true;
            if (list == null || TextUtils.isEmpty(this.config.style.pictureCompleteText) != null) {
                list = this.mPictureSendView;
                if (obj == null || TextUtils.isEmpty(this.config.style.pictureCompleteText)) {
                    string = getString(R.string.picture_send);
                } else {
                    string = this.config.style.pictureCompleteText;
                }
                list.setText(string);
                return;
            }
            this.mPictureSendView.setText(String.format(this.config.style.pictureCompleteText, new Object[]{Integer.valueOf(size), valueOf}));
        }
    }
}
