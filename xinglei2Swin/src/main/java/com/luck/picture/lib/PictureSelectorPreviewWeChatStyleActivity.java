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
import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.style.PictureParameterStyle;

public class PictureSelectorPreviewWeChatStyleActivity extends PicturePreviewActivity {
    private static final int ALPHA_DURATION = 300;
    private View bottomLine;
    private PictureWeChatPreviewGalleryAdapter mGalleryAdapter;
    private TextView mPictureSendView;
    private RecyclerView mRvGallery;
    private TextView tvSelected;

    public int getResourceId() {
        return R.layout.picture_wechat_style_preview;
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

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    protected void initWidgets() {
        /*
        r7 = this;
        super.initWidgets();
        r7.goneParent();
        r0 = com.luck.picture.lib.R.id.rv_gallery;
        r0 = r7.findViewById(r0);
        r0 = (androidx.recyclerview.widget.RecyclerView) r0;
        r7.mRvGallery = r0;
        r0 = com.luck.picture.lib.R.id.bottomLine;
        r0 = r7.findViewById(r0);
        r7.bottomLine = r0;
        r0 = com.luck.picture.lib.R.id.tv_selected;
        r0 = r7.findViewById(r0);
        r0 = (android.widget.TextView) r0;
        r7.tvSelected = r0;
        r0 = com.luck.picture.lib.R.id.picture_send;
        r0 = r7.findViewById(r0);
        r0 = (android.widget.TextView) r0;
        r7.mPictureSendView = r0;
        r0 = r7.mPictureSendView;
        r0.setOnClickListener(r7);
        r0 = r7.mPictureSendView;
        r1 = com.luck.picture.lib.R.string.picture_send;
        r1 = r7.getString(r1);
        r0.setText(r1);
        r0 = r7.mCbOriginal;
        r1 = 1098907648; // 0x41800000 float:16.0 double:5.42932517E-315;
        r0.setTextSize(r1);
        r0 = new com.luck.picture.lib.adapter.PictureWeChatPreviewGalleryAdapter;
        r1 = r7.config;
        r0.<init>(r1);
        r7.mGalleryAdapter = r0;
        r0 = new com.luck.picture.lib.decoration.WrapContentLinearLayoutManager;
        r1 = r7.getContext();
        r0.<init>(r1);
        r1 = 0;
        r0.setOrientation(r1);
        r2 = r7.mRvGallery;
        r2.setLayoutManager(r0);
        r0 = r7.mRvGallery;
        r2 = new com.luck.picture.lib.decoration.GridSpacingItemDecoration;
        r3 = 1090519040; // 0x41000000 float:8.0 double:5.38787994E-315;
        r3 = com.luck.picture.lib.tools.ScreenUtils.dip2px(r7, r3);
        r4 = 2147483647; // 0x7fffffff float:NaN double:1.060997895E-314;
        r2.<init>(r4, r3, r1);
        r0.addItemDecoration(r2);
        r0 = r7.mRvGallery;
        r2 = r7.mGalleryAdapter;
        r0.setAdapter(r2);
        r0 = r7.mGalleryAdapter;
        r2 = new com.luck.picture.lib.-$$Lambda$PictureSelectorPreviewWeChatStyleActivity$97r5QCu-IyU6ssyaPnvNBU2xzfw;
        r2.<init>(r7);
        r0.setItemClickListener(r2);
        r0 = r7.isBottomPreview;
        r2 = 1;
        if (r0 == 0) goto L_0x00b8;
    L_0x0087:
        r0 = r7.selectData;
        if (r0 == 0) goto L_0x00f4;
    L_0x008b:
        r0 = r0.size();
        r3 = r7.position;
        if (r0 <= r3) goto L_0x00f4;
    L_0x0093:
        r0 = r7.selectData;
        r0 = r0.size();
        r3 = 0;
    L_0x009a:
        if (r3 >= r0) goto L_0x00aa;
    L_0x009c:
        r4 = r7.selectData;
        r4 = r4.get(r3);
        r4 = (com.luck.picture.lib.entity.LocalMedia) r4;
        r4.setChecked(r1);
        r3 = r3 + 1;
        goto L_0x009a;
    L_0x00aa:
        r0 = r7.selectData;
        r1 = r7.position;
        r0 = r0.get(r1);
        r0 = (com.luck.picture.lib.entity.LocalMedia) r0;
        r0.setChecked(r2);
        goto L_0x00f4;
    L_0x00b8:
        r0 = r7.selectData;
        if (r0 == 0) goto L_0x00c1;
    L_0x00bc:
        r0 = r0.size();
        goto L_0x00c2;
    L_0x00c1:
        r0 = 0;
    L_0x00c2:
        r3 = 0;
    L_0x00c3:
        if (r3 >= r0) goto L_0x00f4;
    L_0x00c5:
        r4 = r7.selectData;
        r4 = r4.get(r3);
        r4 = (com.luck.picture.lib.entity.LocalMedia) r4;
        r5 = r4.getParentFolderName();
        r6 = r7.currentDirectory;
        r5 = r7.isEqualsDirectory(r5, r6);
        if (r5 == 0) goto L_0x00f1;
    L_0x00d9:
        r5 = r7.isShowCamera;
        if (r5 == 0) goto L_0x00e5;
    L_0x00dd:
        r5 = r4.position;
        r5 = r5 - r2;
        r6 = r7.position;
        if (r5 != r6) goto L_0x00ed;
    L_0x00e4:
        goto L_0x00eb;
    L_0x00e5:
        r5 = r4.position;
        r6 = r7.position;
        if (r5 != r6) goto L_0x00ed;
    L_0x00eb:
        r5 = 1;
        goto L_0x00ee;
    L_0x00ed:
        r5 = 0;
    L_0x00ee:
        r4.setChecked(r5);
    L_0x00f1:
        r3 = r3 + 1;
        goto L_0x00c3;
    L_0x00f4:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.luck.picture.lib.PictureSelectorPreviewWeChatStyleActivity.initWidgets():void");
    }

    public /* synthetic */ void lambda$initWidgets$0$PictureSelectorPreviewWeChatStyleActivity(int i, LocalMedia localMedia, View view) {
        if (this.viewPager != null && localMedia != null && isEqualsDirectory(localMedia.getParentFolderName(), this.currentDirectory) != null) {
            if (this.isBottomPreview == null) {
                i = this.isShowCamera != 0 ? localMedia.position - 1 : localMedia.position;
            }
            this.viewPager.setCurrentItem(i);
        }
    }

    private boolean isEqualsDirectory(String str, String str2) {
        if (!(this.isBottomPreview || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || str2.equals(getString(R.string.picture_camera_roll)))) {
            if (str.equals(str2) == null) {
                return null;
            }
        }
        return true;
    }

    public void initPictureSelectorStyle() {
        super.initPictureSelectorStyle();
        PictureParameterStyle pictureParameterStyle = this.config.style;
        if (pictureParameterStyle != null) {
            int i = pictureParameterStyle.pictureCompleteBackgroundStyle;
            if (i != 0) {
                this.mPictureSendView.setBackgroundResource(i);
            } else {
                this.mPictureSendView.setBackgroundResource(R.drawable.picture_send_button_bg);
            }
            i = this.config.style.pictureRightTextSize;
            if (i != 0) {
                this.mPictureSendView.setTextSize((float) i);
            }
            if (!TextUtils.isEmpty(this.config.style.pictureWeChatPreviewSelectedText)) {
                this.tvSelected.setText(this.config.style.pictureWeChatPreviewSelectedText);
            }
            i = this.config.style.pictureWeChatPreviewSelectedTextSize;
            if (i != 0) {
                this.tvSelected.setTextSize((float) i);
            }
            i = this.config.style.picturePreviewBottomBgColor;
            if (i != 0) {
                this.selectBarLayout.setBackgroundColor(i);
            } else {
                this.selectBarLayout.setBackgroundColor(ContextCompat.getColor(getContext(), R.color.picture_color_half_grey));
            }
            pictureParameterStyle = this.config.style;
            int i2 = pictureParameterStyle.pictureCompleteTextColor;
            if (i2 != 0) {
                this.mPictureSendView.setTextColor(i2);
            } else {
                i = pictureParameterStyle.pictureCancelTextColor;
                if (i != 0) {
                    this.mPictureSendView.setTextColor(i);
                } else {
                    this.mPictureSendView.setTextColor(ContextCompat.getColor(getContext(), R.color.picture_color_white));
                }
            }
            if (this.config.style.pictureOriginalFontColor == 0) {
                this.mCbOriginal.setTextColor(ContextCompat.getColor(this, R.color.picture_color_white));
            }
            i = this.config.style.pictureWeChatChooseStyle;
            if (i != 0) {
                this.check.setBackgroundResource(i);
            } else {
                this.check.setBackgroundResource(R.drawable.picture_wechat_select_cb);
            }
            PictureSelectionConfig pictureSelectionConfig = this.config;
            if (pictureSelectionConfig.isOriginalControl && pictureSelectionConfig.style.pictureOriginalControlStyle == 0) {
                this.mCbOriginal.setButtonDrawable(ContextCompat.getDrawable(this, R.drawable.picture_original_wechat_checkbox));
            }
            i = this.config.style.pictureWeChatLeftBackStyle;
            if (i != 0) {
                this.pictureLeftBack.setImageResource(i);
            } else {
                this.pictureLeftBack.setImageResource(R.drawable.picture_icon_back);
            }
            if (!TextUtils.isEmpty(this.config.style.pictureUnCompleteText)) {
                this.mPictureSendView.setText(this.config.style.pictureUnCompleteText);
            }
        } else {
            this.mPictureSendView.setBackgroundResource(R.drawable.picture_send_button_bg);
            this.mPictureSendView.setTextColor(ContextCompat.getColor(getContext(), R.color.picture_color_white));
            this.selectBarLayout.setBackgroundColor(ContextCompat.getColor(getContext(), R.color.picture_color_half_grey));
            this.check.setBackgroundResource(R.drawable.picture_wechat_select_cb);
            this.pictureLeftBack.setImageResource(R.drawable.picture_icon_back);
            this.mCbOriginal.setTextColor(ContextCompat.getColor(this, R.color.picture_color_white));
            if (this.config.isOriginalControl) {
                this.mCbOriginal.setButtonDrawable(ContextCompat.getDrawable(this, R.drawable.picture_original_wechat_checkbox));
            }
        }
        onSelectNumChange(false);
    }

    public void onClick(View view) {
        super.onClick(view);
        if (view.getId() == R.id.picture_send) {
            Object obj = 1;
            if ((this.selectData.size() != null ? true : null) != null) {
                this.mTvPictureOk.performClick();
                return;
            }
            this.btnCheck.performClick();
            if (this.selectData.size() == null) {
                obj = null;
            }
            if (obj != null) {
                this.mTvPictureOk.performClick();
            }
        }
    }

    protected void onUpdateSelectedChange(LocalMedia localMedia) {
        onChangeMediaStatus(localMedia);
    }

    protected void onSelectedChange(boolean z, LocalMedia localMedia) {
        if (z) {
            localMedia.setChecked(true);
            if (this.config.selectionMode) {
                this.mGalleryAdapter.addSingleMediaToData(localMedia);
            }
        } else {
            localMedia.setChecked(false);
            this.mGalleryAdapter.removeMediaToData(localMedia);
            if (this.isBottomPreview != null) {
                localMedia = this.selectData;
                if (localMedia != null) {
                    localMedia = localMedia.size();
                    int i = this.position;
                    if (localMedia > i) {
                        ((LocalMedia) this.selectData.get(i)).setChecked(true);
                    }
                }
                if (this.mGalleryAdapter.isDataEmpty() != null) {
                    onActivityBackPressed();
                } else {
                    localMedia = this.viewPager.getCurrentItem();
                    this.adapter.remove(localMedia);
                    this.adapter.removeCacheView(localMedia);
                    this.position = localMedia;
                    this.tvTitle.setText(getString(R.string.picture_preview_image_num, new Object[]{Integer.valueOf(this.position + 1), Integer.valueOf(this.adapter.getSize())}));
                    this.check.setSelected(true);
                    this.adapter.notifyDataSetChanged();
                }
            }
        }
        z = this.mGalleryAdapter.getItemCount();
        if (z > true) {
            this.mRvGallery.smoothScrollToPosition(z - true);
        }
    }

    protected void onPageSelectedChange(LocalMedia localMedia) {
        super.onPageSelectedChange(localMedia);
        goneParent();
        if (!this.config.previewEggs) {
            onChangeMediaStatus(localMedia);
        }
    }

    private void onChangeMediaStatus(LocalMedia localMedia) {
        PictureWeChatPreviewGalleryAdapter pictureWeChatPreviewGalleryAdapter = this.mGalleryAdapter;
        if (pictureWeChatPreviewGalleryAdapter != null) {
            int itemCount = pictureWeChatPreviewGalleryAdapter.getItemCount();
            if (itemCount > 0) {
                Object obj = null;
                for (int i = 0; i < itemCount; i++) {
                    LocalMedia item = this.mGalleryAdapter.getItem(i);
                    if (item != null) {
                        if (!TextUtils.isEmpty(item.getPath())) {
                            boolean z;
                            boolean isChecked = item.isChecked();
                            if (!item.getPath().equals(localMedia.getPath())) {
                                if (item.getId() != localMedia.getId()) {
                                    z = false;
                                    if (obj == null) {
                                        obj = ((isChecked || z) && (isChecked || !z)) ? null : 1;
                                    }
                                    item.setChecked(z);
                                }
                            }
                            z = true;
                            if (obj == null) {
                                if (isChecked) {
                                }
                            }
                            item.setChecked(z);
                        }
                    }
                }
                if (obj != null) {
                    this.mGalleryAdapter.notifyDataSetChanged();
                }
            }
        }
    }

    protected void onSelectNumChange(boolean z) {
        if (this.mPictureSendView) {
            goneParent();
            if (this.selectData.size()) {
                initCompleteText(this.selectData.size());
                if (this.mRvGallery.getVisibility()) {
                    this.mRvGallery.animate().alpha(1.0f).setDuration(300).setInterpolator(new AccelerateInterpolator());
                    this.mRvGallery.setVisibility(0);
                    this.bottomLine.animate().alpha(1.0f).setDuration(300).setInterpolator(new AccelerateInterpolator());
                    this.bottomLine.setVisibility(0);
                    this.mGalleryAdapter.setNewData(this.selectData);
                }
                z = this.config.style;
                if (z) {
                    z = z.pictureCompleteTextColor;
                    if (z) {
                        this.mPictureSendView.setTextColor(z);
                    }
                    z = this.config.style.pictureCompleteBackgroundStyle;
                    if (z) {
                        this.mPictureSendView.setBackgroundResource(z);
                    }
                } else {
                    this.mPictureSendView.setTextColor(ContextCompat.getColor(getContext(), R.color.picture_color_white));
                    this.mPictureSendView.setBackgroundResource(R.drawable.picture_send_button_bg);
                }
            } else {
                z = this.config.style;
                if (!z || TextUtils.isEmpty(z.pictureUnCompleteText)) {
                    this.mPictureSendView.setText(getString(R.string.picture_send));
                } else {
                    this.mPictureSendView.setText(this.config.style.pictureUnCompleteText);
                }
                this.mRvGallery.animate().alpha(0.0f).setDuration(300).setInterpolator(new AccelerateInterpolator());
                this.mRvGallery.setVisibility(8);
                this.bottomLine.animate().alpha(0.0f).setDuration(300).setInterpolator(new AccelerateInterpolator());
                this.bottomLine.setVisibility(8);
            }
        }
    }

    protected void initCompleteText(int i) {
        PictureParameterStyle pictureParameterStyle = this.config.style;
        Integer valueOf = Integer.valueOf(1);
        Object obj = pictureParameterStyle != null ? 1 : null;
        PictureSelectionConfig pictureSelectionConfig = this.config;
        CharSequence string;
        if (!pictureSelectionConfig.isWithVideoImage) {
            int i2;
            PictureSelectionConfig pictureSelectionConfig2;
            if (PictureMimeType.isHasVideo(((LocalMedia) this.selectData.get(0)).getMimeType())) {
                i2 = this.config.maxVideoSelectNum;
                if (i2 > 0) {
                    pictureSelectionConfig2 = this.config;
                    if (pictureSelectionConfig2.selectionMode == 1) {
                        i = (obj != null || pictureSelectionConfig2.style.isCompleteReplaceNum == 0) ? 0 : 1;
                        if (i == 0 && TextUtils.isEmpty(this.config.style.pictureCompleteText) == 0) {
                            this.mPictureSendView.setText(String.format(this.config.style.pictureCompleteText, new Object[]{Integer.valueOf(this.selectData.size()), Integer.valueOf(i2)}));
                            return;
                        }
                        i = this.mPictureSendView;
                        if (obj != null || TextUtils.isEmpty(this.config.style.pictureUnCompleteText)) {
                            string = getString(R.string.picture_send_num, new Object[]{Integer.valueOf(this.selectData.size()), Integer.valueOf(i2)});
                        } else {
                            string = this.config.style.pictureUnCompleteText;
                        }
                        i.setText(string);
                    } else if (i > 0) {
                        i = this.mPictureSendView;
                        if (obj != null || TextUtils.isEmpty(pictureSelectionConfig2.style.pictureUnCompleteText)) {
                            string = getString(R.string.picture_send);
                        } else {
                            string = this.config.style.pictureUnCompleteText;
                        }
                        i.setText(string);
                    } else {
                        i = (obj != null || pictureSelectionConfig2.style.isCompleteReplaceNum == 0) ? 0 : 1;
                        if (i == 0 && TextUtils.isEmpty(this.config.style.pictureCompleteText) == 0) {
                            this.mPictureSendView.setText(String.format(this.config.style.pictureCompleteText, new Object[]{Integer.valueOf(this.selectData.size()), valueOf}));
                            return;
                        }
                        i = this.mPictureSendView;
                        if (obj != null || TextUtils.isEmpty(this.config.style.pictureCompleteText)) {
                            string = getString(R.string.picture_send);
                        } else {
                            string = this.config.style.pictureCompleteText;
                        }
                        i.setText(string);
                    }
                }
            }
            i2 = this.config.maxSelectNum;
            pictureSelectionConfig2 = this.config;
            if (pictureSelectionConfig2.selectionMode == 1) {
                if (obj != null) {
                }
                if (i == 0) {
                }
                i = this.mPictureSendView;
                if (obj != null) {
                }
                string = getString(R.string.picture_send_num, new Object[]{Integer.valueOf(this.selectData.size()), Integer.valueOf(i2)});
                i.setText(string);
            } else if (i > 0) {
                if (obj != null) {
                }
                if (i == 0) {
                }
                i = this.mPictureSendView;
                if (obj != null) {
                }
                string = getString(R.string.picture_send);
                i.setText(string);
            } else {
                i = this.mPictureSendView;
                if (obj != null) {
                }
                string = getString(R.string.picture_send);
                i.setText(string);
            }
        } else if (pictureSelectionConfig.selectionMode != 1) {
            i = (obj == null || pictureSelectionConfig.style.isCompleteReplaceNum == 0) ? 0 : 1;
            if (i == 0 || TextUtils.isEmpty(this.config.style.pictureCompleteText) != 0) {
                i = this.mPictureSendView;
                if (obj == null || TextUtils.isEmpty(this.config.style.pictureUnCompleteText)) {
                    string = getString(R.string.picture_send_num, new Object[]{Integer.valueOf(this.selectData.size()), Integer.valueOf(this.config.maxSelectNum)});
                } else {
                    string = this.config.style.pictureUnCompleteText;
                }
                i.setText(string);
                return;
            }
            this.mPictureSendView.setText(String.format(this.config.style.pictureCompleteText, new Object[]{Integer.valueOf(this.selectData.size()), Integer.valueOf(this.config.maxSelectNum)}));
        } else if (i <= 0) {
            i = this.mPictureSendView;
            if (obj == null || TextUtils.isEmpty(pictureSelectionConfig.style.pictureUnCompleteText)) {
                string = getString(R.string.picture_send);
            } else {
                string = this.config.style.pictureUnCompleteText;
            }
            i.setText(string);
        } else {
            i = (obj == null || pictureSelectionConfig.style.isCompleteReplaceNum == 0) ? 0 : 1;
            if (i == 0 || TextUtils.isEmpty(this.config.style.pictureCompleteText) != 0) {
                i = this.mPictureSendView;
                if (obj == null || TextUtils.isEmpty(this.config.style.pictureCompleteText)) {
                    string = getString(R.string.picture_send);
                } else {
                    string = this.config.style.pictureCompleteText;
                }
                i.setText(string);
                return;
            }
            this.mPictureSendView.setText(String.format(this.config.style.pictureCompleteText, new Object[]{Integer.valueOf(this.selectData.size()), valueOf}));
        }
    }
}
