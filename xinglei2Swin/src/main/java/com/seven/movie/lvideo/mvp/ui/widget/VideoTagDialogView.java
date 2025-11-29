package com.seven.movie.lvideo.mvp.ui.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.LinearLayout;
import android.widget.LinearLayout.LayoutParams;
import androidx.annotation.Nullable;
import com.jess.arms.integration.AppManager;
import com.seven.movie.commonres.widget.dialog.TagInputDialog;
import com.seven.movie.commonsdk.core.RouterHub.DialogComponent;
import com.seven.movie.commonservice.dialog.service.PopupWindowService;
import com.seven.movie.commonservice.dialog.service.TagInputListener;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.lvideo.R;
import com.seven.movie.lvideo.mvp.model.entity.TagBean;
import com.seven.movie.lvideo.mvp.ui.widget.VideoTagView.SelectTagsListener;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;

public class VideoTagDialogView extends LinearLayout implements TagInputListener {
    PopupWindowService mPopupWindowService;
    private VideoTagView mVideoTagView;
    private OnClickListener onClickListener;
    private OnClickListener onMoreListener;
    private TagInputDialog tagInputView;

    public VideoTagDialogView(Context context) {
        this(context, null);
    }

    public VideoTagDialogView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public VideoTagDialogView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        initView();
        this.mPopupWindowService = (PopupWindowService) ARouterUtils.convertServiceForUri(DialogComponent.POPUP_WINDOW_SERVICE);
    }

    public void initView() {
        View inflate = LayoutInflater.from(getContext()).inflate(R.layout.widget_tag_dialog_view, null, false);
        inflate.setLayoutParams(new LayoutParams(-1, -2));
        addView(inflate);
        this.mVideoTagView = (VideoTagView) inflate.findViewById(R.id.video_tag_view);
        initListener();
        this.tagInputView = new TagInputDialog(AppManager.getAppManager().getTopActivity());
        this.tagInputView.setTagInputListener(this);
    }

    public void initListener() {
        this.mVideoTagView.setOnClickListener(new -$$Lambda$VideoTagDialogView$_feFkl0ABSbVcDdhkEBb-IhxosE(this));
        this.mVideoTagView.setOnMoreClickListener(new VideoTagDialogView$1(this));
    }

    public /* synthetic */ void lambda$initListener$0$VideoTagDialogView(View view) {
        this.mPopupWindowService.tagInputView(AppManager.getAppManager().getTopActivity(), this);
    }

    public void setOnMoreListener(OnClickListener onClickListener) {
        this.onMoreListener = onClickListener;
    }

    public void setSelectTagsListener(SelectTagsListener selectTagsListener) {
        this.mVideoTagView.setSelectTagsListener(selectTagsListener);
    }

    public void addViewListener(OnClickListener onClickListener) {
        this.onClickListener = onClickListener;
    }

    public void getInputData(@NotNull String str) {
        this.mVideoTagView.setNewData(str);
    }

    public ArrayList<TagBean> getSelectTagBean() {
        return this.mVideoTagView.getSelectTags();
    }

    public void setType(int i, boolean z) {
        this.mVideoTagView.setType(i, z);
    }

    public void setDatas(List<TagBean> list) {
        this.mVideoTagView.setDatas(list);
    }

    public void addDatas(List<TagBean> list) {
        this.mVideoTagView.addData(list);
    }
}
