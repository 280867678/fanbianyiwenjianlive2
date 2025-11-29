package com.seven.movie.lvideo.mvp.p093ui.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.Nullable;
import com.jess.arms.integration.AppManager;
import com.seven.movie.commonres.widget.dialog.TagInputDialog;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.dialog.service.PopupWindowService;
import com.seven.movie.commonservice.dialog.service.TagInputListener;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.lvideo.C4717R;
import com.seven.movie.lvideo.mvp.model.entity.TagBean;
import com.seven.movie.lvideo.mvp.p093ui.widget.VideoTagView;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* renamed from: com.seven.movie.lvideo.mvp.ui.widget.VideoTagDialogView */
/* loaded from: classes14.dex */
public class VideoTagDialogView extends LinearLayout implements TagInputListener {
    PopupWindowService mPopupWindowService;
    private VideoTagView mVideoTagView;
    private View.OnClickListener onClickListener;
    private View.OnClickListener onMoreListener;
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
        this.mPopupWindowService = (PopupWindowService) ARouterUtils.convertServiceForUri(RouterHub.DialogComponent.POPUP_WINDOW_SERVICE);
    }

    public void initView() {
        View inflate = LayoutInflater.from(getContext()).inflate(C4717R.C4724layout.widget_tag_dialog_view, (ViewGroup) null, false);
        inflate.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        addView(inflate);
        this.mVideoTagView = (VideoTagView) inflate.findViewById(C4717R.C4722id.video_tag_view);
        initListener();
        this.tagInputView = new TagInputDialog(AppManager.getAppManager().getTopActivity());
        this.tagInputView.setTagInputListener(this);
    }

    public void initListener() {
        this.mVideoTagView.setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.lvideo.mvp.ui.widget.-$$Lambda$VideoTagDialogView$_feFkl0ABSbVcDdhkEBb-IhxosE
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VideoTagDialogView.this.lambda$initListener$0$VideoTagDialogView(view);
            }
        });
        this.mVideoTagView.setOnMoreClickListener(new View.OnClickListener() { // from class: com.seven.movie.lvideo.mvp.ui.widget.VideoTagDialogView.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (VideoTagDialogView.this.onMoreListener != null) {
                    VideoTagDialogView.this.onMoreListener.onClick(view);
                }
            }
        });
    }

    public /* synthetic */ void lambda$initListener$0$VideoTagDialogView(View view) {
        this.mPopupWindowService.tagInputView(AppManager.getAppManager().getTopActivity(), this);
    }

    public void setOnMoreListener(View.OnClickListener onClickListener) {
        this.onMoreListener = onClickListener;
    }

    public void setSelectTagsListener(VideoTagView.SelectTagsListener selectTagsListener) {
        this.mVideoTagView.setSelectTagsListener(selectTagsListener);
    }

    public void addViewListener(View.OnClickListener onClickListener) {
        this.onClickListener = onClickListener;
    }

    @Override // com.seven.movie.commonservice.dialog.service.TagInputListener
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
