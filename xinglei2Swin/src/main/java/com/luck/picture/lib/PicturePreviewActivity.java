package com.luck.picture.lib;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.View;
import android.view.View.OnClickListener;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.viewpager.widget.ViewPager.OnPageChangeListener;
import com.luck.picture.lib.adapter.PictureSimpleFragmentAdapter;
import com.luck.picture.lib.adapter.PictureSimpleFragmentAdapter$OnCallBackActivity;
import com.luck.picture.lib.config.PictureConfig;
import com.luck.picture.lib.config.PictureMimeType;
import com.luck.picture.lib.config.PictureSelectionConfig;
import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.model.LocalMediaPageLoader;
import com.luck.picture.lib.observable.ImagesObservable;
import com.luck.picture.lib.style.PictureParameterStyle;
import com.luck.picture.lib.style.PictureWindowAnimationStyle;
import com.luck.picture.lib.tools.MediaUtils;
import com.luck.picture.lib.tools.ScreenUtils;
import com.luck.picture.lib.tools.StringUtils;
import com.luck.picture.lib.tools.ToastUtils;
import com.luck.picture.lib.tools.ValueOf;
import com.luck.picture.lib.tools.VoiceUtils;
import com.luck.picture.lib.widget.PreviewViewPager;
import com.yalantis1.ucrop1.UCrop;
import com.yalantis1.ucrop1.UCrop.Options;
import com.yalantis1.ucrop1.model.CutInfo;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class PicturePreviewActivity extends PictureBaseActivity implements OnClickListener, PictureSimpleFragmentAdapter$OnCallBackActivity {
    private static final String TAG = PicturePreviewActivity.class.getSimpleName();
    protected PictureSimpleFragmentAdapter adapter;
    protected Animation animation;
    protected View btnCheck;
    protected TextView check;
    protected String currentDirectory;
    protected int index;
    protected boolean isBottomPreview;
    protected boolean isChangeSelectedData;
    protected boolean isCompleteOrSelected;
    protected boolean isShowCamera;
    protected CheckBox mCbOriginal;
    protected Handler mHandler;
    private int mPage = 0;
    protected TextView mTvPictureOk;
    protected ImageView pictureLeftBack;
    protected int position;
    protected boolean refresh;
    protected int screenWidth;
    protected RelativeLayout selectBarLayout;
    protected List<LocalMedia> selectData = new ArrayList();
    protected View titleViewBg;
    private int totalNumber;
    protected TextView tvMediaNum;
    protected TextView tvTitle;
    protected PreviewViewPager viewPager;

    protected void onPageSelectedChange(LocalMedia localMedia) {
    }

    protected void onSelectedChange(boolean z, LocalMedia localMedia) {
    }

    protected void onUpdateSelectedChange(LocalMedia localMedia) {
    }

    public int getResourceId() {
        return R.layout.picture_preview;
    }

    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle != null) {
            this.selectData = PictureSelector.obtainSelectorList(bundle);
            this.isCompleteOrSelected = bundle.getBoolean(PictureConfig.EXTRA_COMPLETE_SELECTED, false);
            this.isChangeSelectedData = bundle.getBoolean(PictureConfig.EXTRA_CHANGE_SELECTED_DATA, false);
            onImageChecked(this.position);
            onSelectNumChange(false);
        }
    }

    protected void initWidgets() {
        super.initWidgets();
        this.mHandler = new Handler();
        this.titleViewBg = findViewById(R.id.titleViewBg);
        this.screenWidth = ScreenUtils.getScreenWidth(this);
        this.animation = AnimationUtils.loadAnimation(this, R.anim.picture_anim_modal_in);
        this.pictureLeftBack = (ImageView) findViewById(R.id.pictureLeftBack);
        this.viewPager = (PreviewViewPager) findViewById(R.id.preview_pager);
        this.btnCheck = findViewById(R.id.btnCheck);
        this.check = (TextView) findViewById(R.id.check);
        this.pictureLeftBack.setOnClickListener(this);
        this.mTvPictureOk = (TextView) findViewById(R.id.tv_ok);
        this.mCbOriginal = (CheckBox) findViewById(R.id.cb_original);
        this.tvMediaNum = (TextView) findViewById(R.id.tvMediaNum);
        this.selectBarLayout = (RelativeLayout) findViewById(R.id.select_bar_layout);
        this.mTvPictureOk.setOnClickListener(this);
        this.tvMediaNum.setOnClickListener(this);
        this.tvTitle = (TextView) findViewById(R.id.picture_title);
        this.position = getIntent().getIntExtra("position", 0);
        if (this.numComplete) {
            initCompleteText(0);
        }
        this.tvMediaNum.setSelected(this.config.checkNumMode);
        this.btnCheck.setOnClickListener(this);
        this.selectData = getIntent().getParcelableArrayListExtra(PictureConfig.EXTRA_SELECT_LIST);
        this.isBottomPreview = getIntent().getBooleanExtra(PictureConfig.EXTRA_BOTTOM_PREVIEW, false);
        this.isShowCamera = getIntent().getBooleanExtra(PictureConfig.EXTRA_SHOW_CAMERA, this.config.isCamera);
        this.currentDirectory = getIntent().getStringExtra(PictureConfig.EXTRA_IS_CURRENT_DIRECTORY);
        if (this.isBottomPreview) {
            initViewPageAdapterData(getIntent().getParcelableArrayListExtra(PictureConfig.EXTRA_PREVIEW_SELECT_LIST));
        } else {
            List readPreviewMediaData = ImagesObservable.getInstance().readPreviewMediaData();
            Object obj = readPreviewMediaData.size() == 0 ? 1 : null;
            this.totalNumber = getIntent().getIntExtra("count", 0);
            if (this.config.isPageStrategy) {
                if (obj != null) {
                    setNewTitle();
                } else {
                    this.mPage = getIntent().getIntExtra(PictureConfig.EXTRA_PAGE, 0);
                }
                initViewPageAdapterData(readPreviewMediaData);
                loadData();
                setTitle();
            } else {
                initViewPageAdapterData(readPreviewMediaData);
                if (obj != null) {
                    this.config.isPageStrategy = true;
                    setNewTitle();
                    loadData();
                }
            }
        }
        this.viewPager.addOnPageChangeListener(new OnPageChangeListener() {
            public void onPageScrollStateChanged(int i) {
            }

            public void onPageScrolled(int i, float f, int i2) {
                f = PicturePreviewActivity.this;
                f.isPreviewEggs(f.config.previewEggs, i, i2);
            }

            /* JADX WARNING: inconsistent code. */
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public void onPageSelected(int r4) {
                /*
                r3 = this;
                r0 = com.luck.picture.lib.PicturePreviewActivity.this;
                r0.position = r4;
                r0.setTitle();
                r4 = com.luck.picture.lib.PicturePreviewActivity.this;
                r0 = r4.adapter;
                r4 = r4.position;
                r4 = r0.getItem(r4);
                if (r4 != 0) goto L_0x0014;
            L_0x0013:
                return;
            L_0x0014:
                r0 = com.luck.picture.lib.PicturePreviewActivity.this;
                r1 = r4.getPosition();
                r0.index = r1;
                r0 = com.luck.picture.lib.PicturePreviewActivity.this;
                r1 = r0.config;
                r2 = r1.previewEggs;
                if (r2 != 0) goto L_0x0045;
            L_0x0024:
                r1 = r1.checkNumMode;
                if (r1 == 0) goto L_0x003e;
            L_0x0028:
                r0 = r0.check;
                r1 = r4.getNum();
                r1 = java.lang.Integer.valueOf(r1);
                r1 = com.luck.picture.lib.tools.ValueOf.toString(r1);
                r0.setText(r1);
                r0 = com.luck.picture.lib.PicturePreviewActivity.this;
                r0.notifyCheckChanged(r4);
            L_0x003e:
                r0 = com.luck.picture.lib.PicturePreviewActivity.this;
                r1 = r0.position;
                r0.onImageChecked(r1);
            L_0x0045:
                r0 = com.luck.picture.lib.PicturePreviewActivity.this;
                r0 = r0.config;
                r0 = r0.isOriginalControl;
                if (r0 == 0) goto L_0x006d;
            L_0x004d:
                r0 = r4.getMimeType();
                r0 = com.luck.picture.lib.config.PictureMimeType.isHasVideo(r0);
                r1 = com.luck.picture.lib.PicturePreviewActivity.this;
                r1 = r1.mCbOriginal;
                if (r0 == 0) goto L_0x005e;
            L_0x005b:
                r0 = 8;
                goto L_0x005f;
            L_0x005e:
                r0 = 0;
            L_0x005f:
                r1.setVisibility(r0);
                r0 = com.luck.picture.lib.PicturePreviewActivity.this;
                r1 = r0.mCbOriginal;
                r0 = r0.config;
                r0 = r0.isCheckOriginalImage;
                r1.setChecked(r0);
            L_0x006d:
                r0 = com.luck.picture.lib.PicturePreviewActivity.this;
                r0.onPageSelectedChange(r4);
                r4 = com.luck.picture.lib.PicturePreviewActivity.this;
                r0 = r4.config;
                r0 = r0.isPageStrategy;
                if (r0 == 0) goto L_0x00a3;
            L_0x007a:
                r0 = r4.isBottomPreview;
                if (r0 != 0) goto L_0x00a3;
            L_0x007e:
                r0 = r4.isHasMore;
                if (r0 == 0) goto L_0x00a3;
            L_0x0082:
                r0 = r4.position;
                r4 = r4.adapter;
                r4 = r4.getSize();
                r4 = r4 + -1;
                r4 = r4 + -10;
                if (r0 == r4) goto L_0x009e;
            L_0x0090:
                r4 = com.luck.picture.lib.PicturePreviewActivity.this;
                r0 = r4.position;
                r4 = r4.adapter;
                r4 = r4.getSize();
                r4 = r4 + -1;
                if (r0 != r4) goto L_0x00a3;
            L_0x009e:
                r4 = com.luck.picture.lib.PicturePreviewActivity.this;
                r4.loadMoreData();
            L_0x00a3:
                return;
                */
                throw new UnsupportedOperationException("Method not decompiled: com.luck.picture.lib.PicturePreviewActivity.1.onPageSelected(int):void");
            }
        });
        if (this.config.isOriginalControl) {
            boolean booleanExtra = getIntent().getBooleanExtra(PictureConfig.EXTRA_CHANGE_ORIGINAL, this.config.isCheckOriginalImage);
            this.mCbOriginal.setVisibility(0);
            PictureSelectionConfig pictureSelectionConfig = this.config;
            pictureSelectionConfig.isCheckOriginalImage = booleanExtra;
            this.mCbOriginal.setChecked(pictureSelectionConfig.isCheckOriginalImage);
            this.mCbOriginal.setOnCheckedChangeListener(new -$$Lambda$PicturePreviewActivity$3_jAuvOj7JQFdqpUoQW_lDGW-pk(this));
        }
    }

    public /* synthetic */ void lambda$initWidgets$0$PicturePreviewActivity(CompoundButton compoundButton, boolean z) {
        this.config.isCheckOriginalImage = z;
    }

    private void loadData() {
        long longExtra = getIntent().getLongExtra(PictureConfig.EXTRA_BUCKET_ID, -1);
        this.mPage++;
        LocalMediaPageLoader.getInstance(getContext(), this.config).loadPageMediaData(longExtra, this.mPage, this.config.pageSize, new -$$Lambda$PicturePreviewActivity$HLaLkMj8zYGZQPr53YXN8Zf36Fo());
    }

    public /* synthetic */ void lambda$loadData$1$PicturePreviewActivity(List list, int i, boolean z) {
        if (isFinishing() == 0) {
            this.isHasMore = z;
            if (z) {
                if (list.size() > 0) {
                    i = this.adapter;
                    if (i != 0) {
                        i.getData().addAll(list);
                        this.adapter.notifyDataSetChanged();
                        return;
                    }
                }
                loadMoreData();
            }
        }
    }

    private void loadMoreData() {
        long longExtra = getIntent().getLongExtra(PictureConfig.EXTRA_BUCKET_ID, -1);
        this.mPage++;
        LocalMediaPageLoader.getInstance(getContext(), this.config).loadPageMediaData(longExtra, this.mPage, this.config.pageSize, new -$$Lambda$PicturePreviewActivity$a5nLn2iN4Zdw1HgJtil8LcrnM5k());
    }

    public /* synthetic */ void lambda$loadMoreData$2$PicturePreviewActivity(List list, int i, boolean z) {
        if (isFinishing() == 0) {
            this.isHasMore = z;
            if (z) {
                if (list.size() > 0) {
                    i = this.adapter;
                    if (i != 0) {
                        i.getData().addAll(list);
                        this.adapter.notifyDataSetChanged();
                        return;
                    }
                }
                loadMoreData();
            }
        }
    }

    protected void initCompleteText(int i) {
        Object obj = this.config.style != null ? 1 : null;
        PictureSelectionConfig pictureSelectionConfig = this.config;
        Object obj2;
        if (pictureSelectionConfig.selectionMode != 1) {
            obj2 = (obj == null || !pictureSelectionConfig.style.isCompleteReplaceNum) ? null : 1;
            if (i <= 0) {
                TextView textView = this.mTvPictureOk;
                if (obj == null || TextUtils.isEmpty(this.config.style.pictureUnCompleteText)) {
                    i = getString(R.string.picture_done_front_num, new Object[]{Integer.valueOf(i), Integer.valueOf(this.config.maxSelectNum)});
                } else {
                    i = this.config.style.pictureUnCompleteText;
                }
                textView.setText(i);
            } else if (obj2 == null || TextUtils.isEmpty(this.config.style.pictureCompleteText)) {
                this.mTvPictureOk.setText(getString(R.string.picture_done_front_num, new Object[]{Integer.valueOf(i), Integer.valueOf(this.config.maxSelectNum)}));
            } else {
                this.mTvPictureOk.setText(String.format(this.config.style.pictureCompleteText, new Object[]{Integer.valueOf(i), Integer.valueOf(this.config.maxSelectNum)}));
            }
        } else if (i <= 0) {
            i = this.mTvPictureOk;
            if (obj == null || TextUtils.isEmpty(pictureSelectionConfig.style.pictureUnCompleteText)) {
                r0 = getString(R.string.picture_please_select);
            } else {
                r0 = this.config.style.pictureUnCompleteText;
            }
            i.setText(r0);
        } else {
            obj2 = (obj == null || !pictureSelectionConfig.style.isCompleteReplaceNum) ? null : 1;
            if (obj2 == null || TextUtils.isEmpty(this.config.style.pictureCompleteText)) {
                i = this.mTvPictureOk;
                if (obj == null || TextUtils.isEmpty(this.config.style.pictureCompleteText)) {
                    r0 = getString(R.string.picture_done);
                } else {
                    r0 = this.config.style.pictureCompleteText;
                }
                i.setText(r0);
                return;
            }
            this.mTvPictureOk.setText(String.format(this.config.style.pictureCompleteText, new Object[]{Integer.valueOf(i), Integer.valueOf(1)}));
        }
    }

    public void initPictureSelectorStyle() {
        int i;
        PictureParameterStyle pictureParameterStyle = this.config.style;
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
                this.pictureLeftBack.setImageResource(i);
            }
            i = this.config.style.picturePreviewBottomBgColor;
            if (i != 0) {
                this.selectBarLayout.setBackgroundColor(i);
            }
            i = this.config.style.pictureCheckNumBgStyle;
            if (i != 0) {
                this.tvMediaNum.setBackgroundResource(i);
            }
            i = this.config.style.pictureCheckedStyle;
            if (i != 0) {
                this.check.setBackgroundResource(i);
            }
            i = this.config.style.pictureUnCompleteTextColor;
            if (i != 0) {
                this.mTvPictureOk.setTextColor(i);
            }
            if (!TextUtils.isEmpty(this.config.style.pictureUnCompleteText)) {
                this.mTvPictureOk.setText(this.config.style.pictureUnCompleteText);
            }
        }
        this.titleViewBg.setBackgroundColor(this.colorPrimary);
        PictureSelectionConfig pictureSelectionConfig = this.config;
        if (pictureSelectionConfig.isOriginalControl) {
            pictureParameterStyle = pictureSelectionConfig.style;
            if (pictureParameterStyle != null) {
                i = pictureParameterStyle.pictureOriginalControlStyle;
                if (i != 0) {
                    this.mCbOriginal.setButtonDrawable(i);
                } else {
                    this.mCbOriginal.setButtonDrawable(ContextCompat.getDrawable(this, R.drawable.picture_original_checkbox));
                }
                i = this.config.style.pictureOriginalFontColor;
                if (i != 0) {
                    this.mCbOriginal.setTextColor(i);
                } else {
                    this.mCbOriginal.setTextColor(ContextCompat.getColor(this, R.color.picture_color_53575e));
                }
                i = this.config.style.pictureOriginalTextSize;
                if (i != 0) {
                    this.mCbOriginal.setTextSize((float) i);
                }
            } else {
                this.mCbOriginal.setButtonDrawable(ContextCompat.getDrawable(this, R.drawable.picture_original_checkbox));
                this.mCbOriginal.setTextColor(ContextCompat.getColor(this, R.color.picture_color_53575e));
            }
        }
        onSelectNumChange(false);
    }

    private void isPreviewEggs(boolean z, int i, int i2) {
        if (z && this.adapter.getSize() <= false) {
            if (i2 < this.screenWidth / 2) {
                z = this.adapter.getItem(i);
                if (z) {
                    this.check.setSelected(isSelected(z));
                    i2 = this.config;
                    if (i2.isWeChatStyle) {
                        onUpdateSelectedChange(z);
                        return;
                    } else if (i2.checkNumMode != 0) {
                        this.check.setText(ValueOf.toString(Integer.valueOf(z.getNum())));
                        notifyCheckChanged(z);
                        onImageChecked(i);
                        return;
                    } else {
                        return;
                    }
                }
                return;
            }
            i++;
            z = this.adapter.getItem(i);
            if (z) {
                this.check.setSelected(isSelected(z));
                i2 = this.config;
                if (i2.isWeChatStyle) {
                    onUpdateSelectedChange(z);
                } else if (i2.checkNumMode != 0) {
                    this.check.setText(ValueOf.toString(Integer.valueOf(z.getNum())));
                    notifyCheckChanged(z);
                    onImageChecked(i);
                }
            }
        }
    }

    private void initViewPageAdapterData(List<LocalMedia> list) {
        this.adapter = new PictureSimpleFragmentAdapter(this.config, this);
        this.adapter.bindData(list);
        this.viewPager.setAdapter(this.adapter);
        this.viewPager.setCurrentItem(this.position);
        setTitle();
        onImageChecked(this.position);
        list = this.adapter.getItem(this.position);
        if (list != null) {
            this.index = list.getPosition();
            if (this.config.checkNumMode) {
                this.tvMediaNum.setSelected(true);
                this.check.setText(ValueOf.toString(Integer.valueOf(list.getNum())));
                notifyCheckChanged(list);
            }
        }
    }

    private void setNewTitle() {
        this.mPage = 0;
        this.position = 0;
        setTitle();
    }

    private void setTitle() {
        if (!this.config.isPageStrategy || this.isBottomPreview) {
            this.tvTitle.setText(getString(R.string.picture_preview_image_num, new Object[]{Integer.valueOf(this.position + 1), Integer.valueOf(this.adapter.getSize())}));
            return;
        }
        this.tvTitle.setText(getString(R.string.picture_preview_image_num, new Object[]{Integer.valueOf(this.position + 1), Integer.valueOf(this.totalNumber)}));
    }

    private void notifyCheckChanged(LocalMedia localMedia) {
        if (this.config.checkNumMode) {
            this.check.setText("");
            int size = this.selectData.size();
            for (int i = 0; i < size; i++) {
                LocalMedia localMedia2 = (LocalMedia) this.selectData.get(i);
                if (localMedia2.getPath().equals(localMedia.getPath()) || localMedia2.getId() == localMedia.getId()) {
                    localMedia.setNum(localMedia2.getNum());
                    this.check.setText(String.valueOf(localMedia.getNum()));
                }
            }
        }
    }

    private void subSelectPosition() {
        int size = this.selectData.size();
        int i = 0;
        while (i < size) {
            i++;
            ((LocalMedia) this.selectData.get(i)).setNum(i);
        }
    }

    public void onImageChecked(int i) {
        if (this.adapter.getSize() > 0) {
            i = this.adapter.getItem(i);
            if (i != 0) {
                this.check.setSelected(isSelected(i));
                return;
            }
            return;
        }
        this.check.setSelected(false);
    }

    protected boolean isSelected(LocalMedia localMedia) {
        int size = this.selectData.size();
        int i = 0;
        while (i < size) {
            LocalMedia localMedia2 = (LocalMedia) this.selectData.get(i);
            if (!localMedia2.getPath().equals(localMedia.getPath())) {
                if (localMedia2.getId() != localMedia.getId()) {
                    i++;
                }
            }
            return true;
        }
        return false;
    }

    protected void onSelectNumChange(boolean z) {
        this.refresh = z;
        if (this.selectData.size()) {
            this.mTvPictureOk.setEnabled(true);
            this.mTvPictureOk.setSelected(true);
            z = this.config.style;
            if (z) {
                z = z.pictureCompleteTextColor;
                if (z) {
                    this.mTvPictureOk.setTextColor(z);
                } else {
                    this.mTvPictureOk.setTextColor(ContextCompat.getColor(getContext(), R.color.picture_color_fa632d));
                }
            }
            if (this.numComplete) {
                initCompleteText(this.selectData.size());
                return;
            }
            if (this.refresh) {
                this.tvMediaNum.startAnimation(this.animation);
            }
            this.tvMediaNum.setVisibility(0);
            this.tvMediaNum.setText(String.valueOf(this.selectData.size()));
            z = this.config.style;
            if (!z || TextUtils.isEmpty(z.pictureCompleteText)) {
                this.mTvPictureOk.setText(getString(R.string.picture_completed));
                return;
            } else {
                this.mTvPictureOk.setText(this.config.style.pictureCompleteText);
                return;
            }
        }
        this.mTvPictureOk.setEnabled(false);
        this.mTvPictureOk.setSelected(false);
        z = this.config.style;
        if (z) {
            z = z.pictureUnCompleteTextColor;
            if (z) {
                this.mTvPictureOk.setTextColor(z);
            } else {
                this.mTvPictureOk.setTextColor(ContextCompat.getColor(getContext(), R.color.picture_color_9b));
            }
        }
        if (this.numComplete) {
            initCompleteText(0);
            return;
        }
        this.tvMediaNum.setVisibility(4);
        z = this.config.style;
        if (!z || TextUtils.isEmpty(z.pictureUnCompleteText)) {
            this.mTvPictureOk.setText(getString(R.string.picture_please_select));
        } else {
            this.mTvPictureOk.setText(this.config.style.pictureUnCompleteText);
        }
    }

    public void onClick(View view) {
        view = view.getId();
        if (view == R.id.pictureLeftBack) {
            onBackPressed();
            return;
        }
        if (view != R.id.tv_ok) {
            if (view != R.id.tvMediaNum) {
                if (view == R.id.btnCheck) {
                    onCheckedComplete();
                    return;
                }
                return;
            }
        }
        onComplete();
    }

    protected void onCheckedComplete() {
        if (this.adapter.getSize() > 0) {
            LocalMedia item = this.adapter.getItem(this.viewPager.getCurrentItem());
            Object realPath = item.getRealPath();
            if (TextUtils.isEmpty(realPath) || new File(realPath).exists()) {
                int i;
                int i2 = 0;
                String mimeType = this.selectData.size() > 0 ? ((LocalMedia) this.selectData.get(0)).getMimeType() : "";
                int size = this.selectData.size();
                int i3;
                if (this.config.isWithVideoImage) {
                    i3 = 0;
                    for (i = 0; i < size; i++) {
                        if (PictureMimeType.isHasVideo(((LocalMedia) this.selectData.get(i)).getMimeType())) {
                            i3++;
                        }
                    }
                    if (item != null && PictureMimeType.isHasVideo(item.getMimeType())) {
                        if (this.config.maxVideoSelectNum <= 0) {
                            showPromptDialog(getString(R.string.picture_rule));
                            return;
                        } else if (this.selectData.size() >= this.config.maxSelectNum && !this.check.isSelected()) {
                            showPromptDialog(getString(R.string.picture_message_max_num, new Object[]{Integer.valueOf(this.config.maxSelectNum)}));
                            return;
                        } else if (i3 >= this.config.maxVideoSelectNum && !this.check.isSelected()) {
                            showPromptDialog(StringUtils.getMsg(getContext(), item.getMimeType(), this.config.maxVideoSelectNum));
                            return;
                        } else if (!this.check.isSelected() && this.config.videoMinSecond > 0 && item.getDuration() < ((long) this.config.videoMinSecond)) {
                            showPromptDialog(getContext().getString(R.string.picture_choose_min_seconds, new Object[]{Integer.valueOf(this.config.videoMinSecond / 1000)}));
                            return;
                        } else if (!this.check.isSelected() && this.config.videoMaxSecond > 0 && item.getDuration() > ((long) this.config.videoMaxSecond)) {
                            showPromptDialog(getContext().getString(R.string.picture_choose_max_seconds, new Object[]{Integer.valueOf(this.config.videoMaxSecond / 1000)}));
                            return;
                        }
                    }
                    if (item != null && PictureMimeType.isHasImage(item.getMimeType()) && this.selectData.size() >= this.config.maxSelectNum && !this.check.isSelected()) {
                        showPromptDialog(getString(R.string.picture_message_max_num, new Object[]{Integer.valueOf(this.config.maxSelectNum)}));
                        return;
                    }
                } else if (TextUtils.isEmpty(mimeType) || PictureMimeType.isMimeTypeSame(mimeType, item.getMimeType())) {
                    if (PictureMimeType.isHasVideo(mimeType)) {
                        i3 = this.config.maxVideoSelectNum;
                        if (i3 > 0) {
                            if (size >= i3 && !this.check.isSelected()) {
                                showPromptDialog(StringUtils.getMsg(getContext(), mimeType, this.config.maxVideoSelectNum));
                                return;
                            } else if (!this.check.isSelected() && this.config.videoMinSecond > 0 && item.getDuration() < ((long) this.config.videoMinSecond)) {
                                showPromptDialog(getContext().getString(R.string.picture_choose_min_seconds, new Object[]{Integer.valueOf(this.config.videoMinSecond / 1000)}));
                                return;
                            } else if (!this.check.isSelected() && this.config.videoMaxSecond > 0 && item.getDuration() > ((long) this.config.videoMaxSecond)) {
                                showPromptDialog(getContext().getString(R.string.picture_choose_max_seconds, new Object[]{Integer.valueOf(this.config.videoMaxSecond / 1000)}));
                                return;
                            }
                        }
                    }
                    if (size >= this.config.maxSelectNum && !this.check.isSelected()) {
                        showPromptDialog(StringUtils.getMsg(getContext(), mimeType, this.config.maxSelectNum));
                        return;
                    } else if (PictureMimeType.isHasVideo(item.getMimeType())) {
                        if (!this.check.isSelected() && this.config.videoMinSecond > 0 && item.getDuration() < ((long) this.config.videoMinSecond)) {
                            showPromptDialog(getContext().getString(R.string.picture_choose_min_seconds, new Object[]{Integer.valueOf(this.config.videoMinSecond / 1000)}));
                            return;
                        } else if (!this.check.isSelected() && this.config.videoMaxSecond > 0 && item.getDuration() > ((long) this.config.videoMaxSecond)) {
                            showPromptDialog(getContext().getString(R.string.picture_choose_max_seconds, new Object[]{Integer.valueOf(this.config.videoMaxSecond / 1000)}));
                            return;
                        }
                    }
                } else {
                    showPromptDialog(getString(R.string.picture_rule));
                    return;
                }
                if (this.check.isSelected()) {
                    this.check.setSelected(false);
                    realPath = null;
                } else {
                    this.check.setSelected(true);
                    this.check.startAnimation(this.animation);
                    realPath = 1;
                }
                this.isChangeSelectedData = true;
                if (realPath == null) {
                    i = this.selectData.size();
                    size = 0;
                    while (size < i) {
                        LocalMedia localMedia = (LocalMedia) this.selectData.get(size);
                        if (!localMedia.getPath().equals(item.getPath())) {
                            if (localMedia.getId() != item.getId()) {
                                size++;
                            }
                        }
                        this.selectData.remove(localMedia);
                        onSelectedChange(false, item);
                        subSelectPosition();
                        notifyCheckChanged(localMedia);
                        break;
                    }
                }
                VoiceUtils.getInstance().play();
                if (this.config.selectionMode == 1) {
                    this.selectData.clear();
                }
                if (item.getWidth() == 0 || item.getHeight() == 0) {
                    item.setOrientation(-1);
                    int[] videoSizeForUri;
                    if (PictureMimeType.isContent(item.getPath())) {
                        if (PictureMimeType.isHasVideo(item.getMimeType())) {
                            videoSizeForUri = MediaUtils.getVideoSizeForUri(getContext(), Uri.parse(item.getPath()));
                            i2 = videoSizeForUri[0];
                            i = videoSizeForUri[1];
                        } else if (PictureMimeType.isHasImage(item.getMimeType())) {
                            videoSizeForUri = MediaUtils.getImageSizeForUri(getContext(), Uri.parse(item.getPath()));
                            i2 = videoSizeForUri[0];
                            i = videoSizeForUri[1];
                        }
                        item.setWidth(i2);
                        item.setHeight(i);
                    } else {
                        if (PictureMimeType.isHasVideo(item.getMimeType())) {
                            videoSizeForUri = MediaUtils.getVideoSizeForUrl(item.getPath());
                            i2 = videoSizeForUri[0];
                            i = videoSizeForUri[1];
                        } else if (PictureMimeType.isHasImage(item.getMimeType())) {
                            videoSizeForUri = MediaUtils.getImageSizeForUrl(item.getPath());
                            i2 = videoSizeForUri[0];
                            i = videoSizeForUri[1];
                        }
                        item.setWidth(i2);
                        item.setHeight(i);
                    }
                    i = 0;
                    item.setWidth(i2);
                    item.setHeight(i);
                }
                Context context = getContext();
                PictureSelectionConfig pictureSelectionConfig = this.config;
                MediaUtils.setOrientationAsynchronous(context, item, pictureSelectionConfig.isAndroidQChangeWH, pictureSelectionConfig.isAndroidQChangeVideoWH, null);
                this.selectData.add(item);
                onSelectedChange(true, item);
                item.setNum(this.selectData.size());
                if (this.config.checkNumMode) {
                    this.check.setText(String.valueOf(item.getNum()));
                }
                onSelectNumChange(true);
            } else {
                ToastUtils.s(getContext(), PictureMimeType.s(getContext(), item.getMimeType()));
            }
        }
    }

    protected void onComplete() {
        PictureSelectionConfig pictureSelectionConfig;
        int size = this.selectData.size();
        LocalMedia localMedia = this.selectData.size() > 0 ? (LocalMedia) this.selectData.get(0) : null;
        String mimeType = localMedia != null ? localMedia.getMimeType() : "";
        PictureSelectionConfig pictureSelectionConfig2 = this.config;
        int i;
        if (pictureSelectionConfig2.isWithVideoImage) {
            size = this.selectData.size();
            int i2 = 0;
            int i3 = 0;
            for (i = 0; i < size; i++) {
                if (PictureMimeType.isHasVideo(((LocalMedia) this.selectData.get(i)).getMimeType())) {
                    i3++;
                } else {
                    i2++;
                }
            }
            pictureSelectionConfig = this.config;
            if (pictureSelectionConfig.selectionMode == 2) {
                size = pictureSelectionConfig.minSelectNum;
                if (size <= 0 || i2 >= size) {
                    size = this.config.minVideoSelectNum;
                    if (size > 0 && i3 < size) {
                        showPromptDialog(getString(R.string.picture_min_video_num, new Object[]{Integer.valueOf(size)}));
                        return;
                    }
                }
                showPromptDialog(getString(R.string.picture_min_img_num, new Object[]{Integer.valueOf(size)}));
                return;
            }
        } else if (pictureSelectionConfig2.selectionMode == 2) {
            if (PictureMimeType.isHasImage(mimeType)) {
                i = this.config.minSelectNum;
                if (i > 0 && size < i) {
                    showPromptDialog(getString(R.string.picture_min_img_num, new Object[]{Integer.valueOf(i)}));
                    return;
                }
            }
            if (PictureMimeType.isHasVideo(mimeType)) {
                i = this.config.minVideoSelectNum;
                if (i > 0 && size < i) {
                    showPromptDialog(getString(R.string.picture_min_video_num, new Object[]{Integer.valueOf(i)}));
                    return;
                }
            }
        }
        this.isCompleteOrSelected = true;
        this.isChangeSelectedData = true;
        pictureSelectionConfig = this.config;
        if (pictureSelectionConfig.isCheckOriginalImage) {
            onBackPressed();
            return;
        }
        if (pictureSelectionConfig.chooseMode == PictureMimeType.ofAll() && this.config.isWithVideoImage) {
            bothMimeTypeWith(mimeType, localMedia);
        } else {
            separateMimeTypeWith(mimeType, localMedia);
        }
    }

    private void bothMimeTypeWith(String str, LocalMedia localMedia) {
        if (this.config.enableCrop) {
            int i = 0;
            this.isCompleteOrSelected = false;
            str = PictureMimeType.isHasImage(str);
            PictureSelectionConfig pictureSelectionConfig = this.config;
            if (pictureSelectionConfig.selectionMode != 1 || str == null) {
                str = new ArrayList();
                localMedia = this.selectData.size();
                int i2 = 0;
                while (i < localMedia) {
                    LocalMedia localMedia2 = (LocalMedia) this.selectData.get(i);
                    if (localMedia2 != null) {
                        if (!TextUtils.isEmpty(localMedia2.getPath())) {
                            if (PictureMimeType.isHasImage(localMedia2.getMimeType())) {
                                i2++;
                            }
                            CutInfo cutInfo = new CutInfo();
                            cutInfo.setId(localMedia2.getId());
                            cutInfo.setPath(localMedia2.getPath());
                            cutInfo.setImageWidth(localMedia2.getWidth());
                            cutInfo.setImageHeight(localMedia2.getHeight());
                            cutInfo.setMimeType(localMedia2.getMimeType());
                            cutInfo.setAndroidQToPath(localMedia2.getAndroidQToPath());
                            cutInfo.setId(localMedia2.getId());
                            cutInfo.setDuration(localMedia2.getDuration());
                            cutInfo.setRealPath(localMedia2.getRealPath());
                            str.add(cutInfo);
                        }
                    }
                    i++;
                }
                if (i2 <= 0) {
                    this.isCompleteOrSelected = true;
                    onBackPressed();
                    return;
                }
                startCrop(str);
                return;
            }
            pictureSelectionConfig.originalPath = localMedia.getPath();
            startCrop(this.config.originalPath, localMedia.getMimeType());
            return;
        }
        onBackPressed();
    }

    private void separateMimeTypeWith(String str, LocalMedia localMedia) {
        if (!this.config.enableCrop || PictureMimeType.isHasImage(str) == null) {
            onBackPressed();
            return;
        }
        str = null;
        this.isCompleteOrSelected = false;
        PictureSelectionConfig pictureSelectionConfig = this.config;
        if (pictureSelectionConfig.selectionMode == 1) {
            pictureSelectionConfig.originalPath = localMedia.getPath();
            startCrop(this.config.originalPath, localMedia.getMimeType());
            return;
        }
        localMedia = new ArrayList();
        int size = this.selectData.size();
        while (str < size) {
            LocalMedia localMedia2 = (LocalMedia) this.selectData.get(str);
            if (localMedia2 != null) {
                if (!TextUtils.isEmpty(localMedia2.getPath())) {
                    CutInfo cutInfo = new CutInfo();
                    cutInfo.setId(localMedia2.getId());
                    cutInfo.setPath(localMedia2.getPath());
                    cutInfo.setImageWidth(localMedia2.getWidth());
                    cutInfo.setImageHeight(localMedia2.getHeight());
                    cutInfo.setMimeType(localMedia2.getMimeType());
                    cutInfo.setAndroidQToPath(localMedia2.getAndroidQToPath());
                    cutInfo.setId(localMedia2.getId());
                    cutInfo.setDuration(localMedia2.getDuration());
                    cutInfo.setRealPath(localMedia2.getRealPath());
                    localMedia.add(cutInfo);
                }
            }
            str++;
        }
        startCrop(localMedia);
    }

    protected void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i2 == -1) {
            String str = PictureConfig.EXTRA_SELECT_LIST;
            if (i == 69) {
                if (intent != null) {
                    intent.putParcelableArrayListExtra(str, (ArrayList) this.selectData);
                    setResult(-1, intent);
                }
                finish();
            } else if (i == UCrop.REQUEST_MULTI_CROP) {
                intent.putParcelableArrayListExtra(Options.EXTRA_OUTPUT_URI_LIST, (ArrayList) UCrop.getMultipleOutput(intent));
                intent.putParcelableArrayListExtra(str, (ArrayList) this.selectData);
                setResult(-1, intent);
                finish();
            }
        } else if (i2 == 96) {
            ToastUtils.s(getContext(), ((Throwable) intent.getSerializableExtra(UCrop.EXTRA_ERROR)).getMessage());
        }
    }

    public void onBackPressed() {
        updateResult();
        PictureWindowAnimationStyle pictureWindowAnimationStyle = this.config.windowAnimationStyle;
        if (pictureWindowAnimationStyle == null || pictureWindowAnimationStyle.activityPreviewExitAnimation == 0) {
            closeActivity();
            return;
        }
        int i;
        finish();
        PictureWindowAnimationStyle pictureWindowAnimationStyle2 = this.config.windowAnimationStyle;
        if (pictureWindowAnimationStyle2 != null) {
            i = pictureWindowAnimationStyle2.activityPreviewExitAnimation;
            if (i != 0) {
                overridePendingTransition(0, i);
            }
        }
        i = R.anim.picture_anim_exit;
        overridePendingTransition(0, i);
    }

    private void updateResult() {
        Intent intent = new Intent();
        if (this.isChangeSelectedData) {
            intent.putExtra(PictureConfig.EXTRA_COMPLETE_SELECTED, this.isCompleteOrSelected);
            intent.putParcelableArrayListExtra(PictureConfig.EXTRA_SELECT_LIST, (ArrayList) this.selectData);
        }
        PictureSelectionConfig pictureSelectionConfig = this.config;
        if (pictureSelectionConfig.isOriginalControl) {
            intent.putExtra(PictureConfig.EXTRA_CHANGE_ORIGINAL, pictureSelectionConfig.isCheckOriginalImage);
        }
        setResult(0, intent);
    }

    protected void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putBoolean(PictureConfig.EXTRA_COMPLETE_SELECTED, this.isCompleteOrSelected);
        bundle.putBoolean(PictureConfig.EXTRA_CHANGE_SELECTED_DATA, this.isChangeSelectedData);
        PictureSelector.saveSelectorList(bundle, this.selectData);
    }

    protected void onDestroy() {
        super.onDestroy();
        if (!this.isOnSaveInstanceState) {
            ImagesObservable.getInstance().clearPreviewMediaData();
        }
        Handler handler = this.mHandler;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.mHandler = null;
        }
        Animation animation = this.animation;
        if (animation != null) {
            animation.cancel();
            this.animation = null;
        }
        PictureSimpleFragmentAdapter pictureSimpleFragmentAdapter = this.adapter;
        if (pictureSimpleFragmentAdapter != null) {
            pictureSimpleFragmentAdapter.clear();
        }
    }

    public void onActivityBackPressed() {
        onBackPressed();
    }
}
