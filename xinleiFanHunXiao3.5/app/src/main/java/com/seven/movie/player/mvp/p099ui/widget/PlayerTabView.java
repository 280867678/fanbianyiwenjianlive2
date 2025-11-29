package com.seven.movie.player.mvp.p099ui.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.TextViewCompat;
import com.common.use.delayclick.HOnClickListener;
import com.seven.movie.player.C5255R;

/* renamed from: com.seven.movie.player.mvp.ui.widget.PlayerTabView */
/* loaded from: classes3.dex */
public class PlayerTabView extends FrameLayout {
    private boolean isLoadComment;
    private LinearLayout llTabComment;
    private LinearLayout llTabVideo;
    private OnSelectContent mOnSelectContent;
    private TextView tvCommentCount;
    private TextView tvTabComment;
    private TextView tvTabVideo;
    private View vTabComment;
    private View vTabVideo;

    /* renamed from: com.seven.movie.player.mvp.ui.widget.PlayerTabView$OnSelectContent */
    /* loaded from: classes3.dex */
    public interface OnSelectContent {
        void selectComment(boolean z);

        void selectVideo();
    }

    public PlayerTabView(@NonNull Context context) {
        super(context);
        initView();
    }

    public PlayerTabView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        initView();
    }

    private void initView() {
        LayoutInflater.from(getContext()).inflate(C5255R.C5262layout.view_player_tab, (ViewGroup) this, true);
        this.llTabVideo = (LinearLayout) findViewById(C5255R.C5260id.ll_player_tab_video);
        this.tvTabVideo = (TextView) findViewById(C5255R.C5260id.tv_player_tab_video);
        this.vTabVideo = findViewById(C5255R.C5260id.v_player_tab_video);
        this.llTabComment = (LinearLayout) findViewById(C5255R.C5260id.ll_player_tab_comment);
        this.tvTabComment = (TextView) findViewById(C5255R.C5260id.tv_player_tab_comment);
        this.vTabComment = findViewById(C5255R.C5260id.v_player_tab_comment);
        this.tvCommentCount = (TextView) findViewById(C5255R.C5260id.tv_player_tab_comment_count);
        showTabVideo();
        this.llTabVideo.setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.player.mvp.ui.widget.PlayerTabView.1
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(View view) {
                PlayerTabView.this.showTabVideo();
            }
        });
        this.llTabComment.setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.player.mvp.ui.widget.PlayerTabView.2
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(View view) {
                PlayerTabView.this.showTabComment();
            }
        });
    }

    public void initData() {
        showCommentCount(-1);
        this.isLoadComment = false;
    }

    public void showCommentCount(int i) {
        if (i == -1) {
            this.tvCommentCount.setText("");
            return;
        }
        TextView textView = this.tvCommentCount;
        textView.setText("(" + String.valueOf(i) + ")");
    }

    public void showTabVideo() {
        TextViewCompat.setTextAppearance(this.tvTabVideo, C5255R.C5263style.text_main_13_bold);
        TextViewCompat.setTextAppearance(this.tvTabComment, C5255R.C5263style.text_66_13_regular);
        this.vTabVideo.setVisibility(0);
        this.vTabComment.setVisibility(8);
        OnSelectContent onSelectContent = this.mOnSelectContent;
        if (onSelectContent != null) {
            onSelectContent.selectVideo();
        }
    }

    public void showTabComment() {
        TextViewCompat.setTextAppearance(this.tvTabVideo, C5255R.C5263style.text_66_13_regular);
        TextViewCompat.setTextAppearance(this.tvTabComment, C5255R.C5263style.text_main_13_bold);
        this.vTabVideo.setVisibility(8);
        this.vTabComment.setVisibility(0);
        OnSelectContent onSelectContent = this.mOnSelectContent;
        if (onSelectContent != null) {
            onSelectContent.selectComment(this.isLoadComment);
            this.isLoadComment = true;
        }
    }

    public void setmOnSelectContent(OnSelectContent onSelectContent) {
        this.mOnSelectContent = onSelectContent;
    }
}
