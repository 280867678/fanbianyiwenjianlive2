package com.luck.picture.lib.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.PopupWindow;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.luck.picture.lib.C3201R;
import com.luck.picture.lib.adapter.PictureAlbumDirectoryAdapter;
import com.luck.picture.lib.config.PictureSelectionConfig;
import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.entity.LocalMediaFolder;
import com.luck.picture.lib.listener.OnAlbumItemClickListener;
import com.luck.picture.lib.style.PictureParameterStyle;
import com.luck.picture.lib.tools.AnimUtils;
import com.luck.picture.lib.tools.AttrsUtils;
import com.luck.picture.lib.tools.ScreenUtils;
import java.util.List;

/* loaded from: classes7.dex */
public class FolderPopWindow extends PopupWindow {
    private PictureAlbumDirectoryAdapter adapter;
    private int chooseMode;
    private PictureSelectionConfig config;
    private Context context;
    private Drawable drawableDown;
    private Drawable drawableUp;
    private boolean isDismiss = false;
    private ImageView ivArrowView;
    private RecyclerView mRecyclerView;
    private int maxHeight;
    private View rootView;
    private View rootViewBg;
    private View window;

    public FolderPopWindow(Context context, PictureSelectionConfig pictureSelectionConfig) {
        this.context = context;
        this.config = pictureSelectionConfig;
        this.chooseMode = pictureSelectionConfig.chooseMode;
        this.window = LayoutInflater.from(context).inflate(C3201R.C3207layout.picture_window_folder, (ViewGroup) null);
        setContentView(this.window);
        setWidth(-1);
        setHeight(-2);
        setAnimationStyle(C3201R.C3209style.PictureThemeWindowStyle);
        setFocusable(true);
        setOutsideTouchable(true);
        update();
        PictureParameterStyle pictureParameterStyle = pictureSelectionConfig.style;
        if (pictureParameterStyle != null) {
            int i = pictureParameterStyle.pictureTitleUpResId;
            if (i != 0) {
                this.drawableUp = ContextCompat.getDrawable(context, i);
            }
            int i2 = pictureSelectionConfig.style.pictureTitleDownResId;
            if (i2 != 0) {
                this.drawableDown = ContextCompat.getDrawable(context, i2);
            }
        } else if (pictureSelectionConfig.isWeChatStyle) {
            this.drawableUp = ContextCompat.getDrawable(context, C3201R.C3204drawable.picture_icon_wechat_up);
            this.drawableDown = ContextCompat.getDrawable(context, C3201R.C3204drawable.picture_icon_wechat_down);
        } else {
            int i3 = pictureSelectionConfig.upResId;
            if (i3 != 0) {
                this.drawableUp = ContextCompat.getDrawable(context, i3);
            } else {
                this.drawableUp = AttrsUtils.getTypeValueDrawable(context, C3201R.attr.picture_arrow_up_icon);
            }
            int i4 = pictureSelectionConfig.downResId;
            if (i4 != 0) {
                this.drawableDown = ContextCompat.getDrawable(context, i4);
            } else {
                this.drawableDown = AttrsUtils.getTypeValueDrawable(context, C3201R.attr.picture_arrow_down_icon);
            }
        }
        double screenHeight = ScreenUtils.getScreenHeight(context);
        Double.isNaN(screenHeight);
        this.maxHeight = (int) (screenHeight * 0.6d);
        initView();
    }

    public void initView() {
        this.rootViewBg = this.window.findViewById(C3201R.C3205id.rootViewBg);
        this.adapter = new PictureAlbumDirectoryAdapter(this.config);
        this.mRecyclerView = (RecyclerView) this.window.findViewById(C3201R.C3205id.folder_list);
        this.mRecyclerView.setLayoutManager(new LinearLayoutManager(this.context));
        this.mRecyclerView.setAdapter(this.adapter);
        this.rootView = this.window.findViewById(C3201R.C3205id.rootView);
        this.rootViewBg.setOnClickListener(new View.OnClickListener() { // from class: com.luck.picture.lib.widget.-$$Lambda$FolderPopWindow$fAawcR6IyRSaOKtDL1Gr6XZmPzA
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FolderPopWindow.this.lambda$initView$0$FolderPopWindow(view);
            }
        });
        if (Build.VERSION.SDK_INT < 21) {
            this.rootView.setOnClickListener(new View.OnClickListener() { // from class: com.luck.picture.lib.widget.-$$Lambda$FolderPopWindow$JfIt2u0SzY7s5fGYi42ZJ5bYzNA
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    FolderPopWindow.this.lambda$initView$1$FolderPopWindow(view);
                }
            });
        }
    }

    public /* synthetic */ void lambda$initView$0$FolderPopWindow(View view) {
        dismiss();
    }

    public /* synthetic */ void lambda$initView$1$FolderPopWindow(View view) {
        dismiss();
    }

    public void bindFolder(List<LocalMediaFolder> list) {
        this.adapter.setChooseMode(this.chooseMode);
        this.adapter.bindFolderData(list);
        this.mRecyclerView.getLayoutParams().height = (list == null || list.size() <= 8) ? -2 : this.maxHeight;
    }

    public List<LocalMediaFolder> getFolderData() {
        return this.adapter.getFolderData();
    }

    public boolean isEmpty() {
        return this.adapter.getFolderData().size() == 0;
    }

    public LocalMediaFolder getFolder(int i) {
        if (this.adapter.getFolderData().size() <= 0 || i >= this.adapter.getFolderData().size()) {
            return null;
        }
        return this.adapter.getFolderData().get(i);
    }

    public void setArrowImageView(ImageView imageView) {
        this.ivArrowView = imageView;
    }

    @Override // android.widget.PopupWindow
    public void showAsDropDown(View view) {
        try {
            if (Build.VERSION.SDK_INT == 24) {
                int[] iArr = new int[2];
                view.getLocationInWindow(iArr);
                showAtLocation(view, 0, 0, iArr[1] + view.getHeight());
            } else {
                super.showAsDropDown(view);
            }
            this.isDismiss = false;
            this.ivArrowView.setImageDrawable(this.drawableUp);
            AnimUtils.rotateArrow(this.ivArrowView, true);
            this.rootViewBg.animate().alpha(1.0f).setDuration(250L).setStartDelay(250L).start();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void setOnAlbumItemClickListener(OnAlbumItemClickListener onAlbumItemClickListener) {
        this.adapter.setOnAlbumItemClickListener(onAlbumItemClickListener);
    }

    @Override // android.widget.PopupWindow
    public void dismiss() {
        if (!this.isDismiss) {
            this.rootViewBg.animate().alpha(0.0f).setDuration(50L).start();
            this.ivArrowView.setImageDrawable(this.drawableDown);
            AnimUtils.rotateArrow(this.ivArrowView, false);
            this.isDismiss = true;
            super.dismiss();
            this.isDismiss = false;
        }
    }

    public void updateFolderCheckStatus(List<LocalMedia> list) {
        try {
            List<LocalMediaFolder> folderData = this.adapter.getFolderData();
            int size = folderData.size();
            int size2 = list.size();
            for (int i = 0; i < size; i++) {
                LocalMediaFolder localMediaFolder = folderData.get(i);
                localMediaFolder.setCheckedNum(0);
                for (int i2 = 0; i2 < size2; i2++) {
                    if (!localMediaFolder.getName().equals(list.get(i2).getParentFolderName()) && localMediaFolder.getBucketId() != -1) {
                    }
                    localMediaFolder.setCheckedNum(1);
                    break;
                }
            }
            this.adapter.bindFolderData(folderData);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
