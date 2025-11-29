package com.seven.movie.player.mvp.ui.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.TextViewCompat;
import com.common.use.delayclick.HOnClickListener;
import com.seven.movie.commonres.utils.NumberUtils;
import com.seven.movie.player.R;

/* loaded from: classes2.dex */
public class PlayerBottomView extends FrameLayout {
    private int collectNum;
    private boolean isCollect;
    private ImageView ivCollect;
    private ImageView ivDownload;
    private ImageView ivShare;
    private LinearLayout llCollect;
    private LinearLayout llDownload;
    private LinearLayout llFeedback;
    private LinearLayout llInput;
    private LinearLayout llPost;
    private LinearLayout llShare;
    private OnPlayerBottomListener mOnPlayerBottomListener;
    private TextView tvCollect;
    private TextView tvDownload;
    private TextView tvInput;
    private TextView tvShare;

    /* loaded from: classes2.dex */
    public enum DownloadStatus {
        NORMAL,
        DOWNLOADED,
        DOWNLOADING,
        DISABLED
    }

    /* loaded from: classes2.dex */
    public interface OnPlayerBottomListener {
        void onCollect();

        void onDownload();

        void onFeedback();

        void onPost();

        void onShare();

        void showInput(String str);
    }

    public PlayerBottomView(@NonNull Context context) {
        super(context);
        initView();
    }

    public PlayerBottomView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        initView();
    }

    private void initView() {
        LayoutInflater.from(getContext()).inflate(R.layout.view_player_bottom, (ViewGroup) this, true);
        this.llInput = (LinearLayout) findViewById(R.id.ll_player_bottom_input);
        this.tvInput = (TextView) findViewById(R.id.tv_player_bottom_input);
        this.llCollect = (LinearLayout) findViewById(R.id.ll_player_bottom_collect);
        this.ivCollect = (ImageView) findViewById(R.id.iv_player_bottom_collect);
        this.tvCollect = (TextView) findViewById(R.id.tv_player_bottom_collect);
        this.llDownload = (LinearLayout) findViewById(R.id.ll_player_bottom_download);
        this.ivDownload = (ImageView) findViewById(R.id.iv_player_bottom_download);
        this.tvDownload = (TextView) findViewById(R.id.tv_player_bottom_download);
        this.llShare = (LinearLayout) findViewById(R.id.ll_player_bottom_share);
        this.ivShare = (ImageView) findViewById(R.id.iv_player_bottom_share);
        this.tvShare = (TextView) findViewById(R.id.tv_player_bottom_share);
        this.llFeedback = (LinearLayout) findViewById(R.id.ll_player_bottom_feedback);
        this.llPost = (LinearLayout) findViewById(R.id.ll_player_bottom_post);
        addListener();
    }

    private void addListener() {
        this.llInput.setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.player.mvp.ui.widget.PlayerBottomView.1
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(View view) {
                if (PlayerBottomView.this.mOnPlayerBottomListener != null) {
                    PlayerBottomView.this.mOnPlayerBottomListener.showInput(PlayerBottomView.this.getContext().getString(R.string.comment_guide_tip));
                }
            }
        });
        this.llCollect.setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.player.mvp.ui.widget.PlayerBottomView.2
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(View view) {
                if (PlayerBottomView.this.mOnPlayerBottomListener != null) {
                    PlayerBottomView.this.mOnPlayerBottomListener.onCollect();
                }
            }
        });
        this.llDownload.setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.player.mvp.ui.widget.PlayerBottomView.3
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(View view) {
                if (PlayerBottomView.this.mOnPlayerBottomListener != null) {
                    PlayerBottomView.this.mOnPlayerBottomListener.onDownload();
                }
            }
        });
        this.llShare.setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.player.mvp.ui.widget.PlayerBottomView.4
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(View view) {
                if (PlayerBottomView.this.mOnPlayerBottomListener != null) {
                    PlayerBottomView.this.mOnPlayerBottomListener.onShare();
                }
            }
        });
        this.llFeedback.setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.player.mvp.ui.widget.PlayerBottomView.5
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(View view) {
                if (PlayerBottomView.this.mOnPlayerBottomListener != null) {
                    PlayerBottomView.this.mOnPlayerBottomListener.onFeedback();
                }
            }
        });
        this.llPost.setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.player.mvp.ui.widget.PlayerBottomView.6
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(View view) {
                if (PlayerBottomView.this.mOnPlayerBottomListener != null) {
                    PlayerBottomView.this.mOnPlayerBottomListener.onPost();
                }
            }
        });
    }

    /* renamed from: com.seven.movie.player.mvp.ui.widget.PlayerBottomView$7  reason: invalid class name */
    /* loaded from: classes2.dex */
    static /* synthetic */ class AnonymousClass7 {
        static final /* synthetic */ int[] $SwitchMap$com$seven$movie$player$mvp$ui$widget$PlayerBottomView$DownloadStatus = new int[DownloadStatus.values().length];

        static {
            try {
                $SwitchMap$com$seven$movie$player$mvp$ui$widget$PlayerBottomView$DownloadStatus[DownloadStatus.NORMAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$seven$movie$player$mvp$ui$widget$PlayerBottomView$DownloadStatus[DownloadStatus.DOWNLOADED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$seven$movie$player$mvp$ui$widget$PlayerBottomView$DownloadStatus[DownloadStatus.DOWNLOADING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$seven$movie$player$mvp$ui$widget$PlayerBottomView$DownloadStatus[DownloadStatus.DISABLED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public void showDownloadStatus(DownloadStatus downloadStatus) {
        int i = AnonymousClass7.$SwitchMap$com$seven$movie$player$mvp$ui$widget$PlayerBottomView$DownloadStatus[downloadStatus.ordinal()];
        if (i == 1) {
            this.ivDownload.setImageResource(R.mipmap.dtl_tool_download_nor);
            TextViewCompat.setTextAppearance(this.tvDownload, R.style.text_66_8_regular);
        } else if (i == 2) {
            this.ivDownload.setImageResource(R.mipmap.dtl_tool_download_down);
            TextViewCompat.setTextAppearance(this.tvDownload, R.style.text_66_8_regular);
        } else if (i == 3) {
            this.ivDownload.setImageResource(R.mipmap.dtl_tool_download_doing);
            TextViewCompat.setTextAppearance(this.tvDownload, R.style.text_66_8_regular);
        } else if (i == 4) {
            this.ivDownload.setImageResource(R.mipmap.dtl_tool_download_dis);
            TextViewCompat.setTextAppearance(this.tvDownload, R.style.text_cc_8_regular);
        }
    }

    public boolean isCollect() {
        return this.isCollect;
    }

    public void setCollect(boolean z, int i) {
        this.isCollect = z;
        this.collectNum = i;
        notifyCollectView();
    }

    public void notifyCollectView() {
        if (this.isCollect) {
            this.ivCollect.setImageResource(R.mipmap.dtl_tool_like_sel);
        } else {
            this.ivCollect.setImageResource(R.mipmap.dtl_tool_like_nor);
        }
        if (this.collectNum <= 0) {
            this.collectNum = 0;
        }
        if (this.isCollect && this.collectNum == 0) {
            this.collectNum = 1;
        }
        this.tvCollect.setText(NumberUtils.formatNumberToWan(this.collectNum));
    }

    public void addCollect() {
        this.isCollect = true;
        this.collectNum++;
        notifyCollectView();
    }

    public void cancelCollect() {
        this.isCollect = false;
        this.collectNum--;
        notifyCollectView();
    }

    public void setmOnPlayerBottomListener(OnPlayerBottomListener onPlayerBottomListener) {
        this.mOnPlayerBottomListener = onPlayerBottomListener;
    }
}
