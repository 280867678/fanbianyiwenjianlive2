package com.seven.movie.player.mvp.ui.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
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

    public interface OnPlayerBottomListener {
        void onCollect();

        void onDownload();

        void onFeedback();

        void onPost();

        void onShare();

        void showInput(String str);
    }

    /* renamed from: com.seven.movie.player.mvp.ui.widget.PlayerBottomView$7 */
    static /* synthetic */ class AnonymousClass7 {
        static final /* synthetic */ int[] $SwitchMap$com$seven$movie$player$mvp$ui$widget$PlayerBottomView$DownloadStatus = new int[DownloadStatus.values().length];

        static {
            /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:14)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
            /*
            r0 = com.seven.movie.player.mvp.ui.widget.PlayerBottomView.DownloadStatus.values();
            r0 = r0.length;
            r0 = new int[r0];
            $SwitchMap$com$seven$movie$player$mvp$ui$widget$PlayerBottomView$DownloadStatus = r0;
            r0 = $SwitchMap$com$seven$movie$player$mvp$ui$widget$PlayerBottomView$DownloadStatus;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r1 = com.seven.movie.player.mvp.ui.widget.PlayerBottomView.DownloadStatus.NORMAL;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0014 }
            r2 = 1;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0014 }
        L_0x0014:
            r0 = $SwitchMap$com$seven$movie$player$mvp$ui$widget$PlayerBottomView$DownloadStatus;	 Catch:{ NoSuchFieldError -> 0x001f }
            r1 = com.seven.movie.player.mvp.ui.widget.PlayerBottomView.DownloadStatus.DOWNLOADED;	 Catch:{ NoSuchFieldError -> 0x001f }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x001f }
            r2 = 2;	 Catch:{ NoSuchFieldError -> 0x001f }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x001f }
        L_0x001f:
            r0 = $SwitchMap$com$seven$movie$player$mvp$ui$widget$PlayerBottomView$DownloadStatus;	 Catch:{ NoSuchFieldError -> 0x002a }
            r1 = com.seven.movie.player.mvp.ui.widget.PlayerBottomView.DownloadStatus.DOWNLOADING;	 Catch:{ NoSuchFieldError -> 0x002a }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x002a }
            r2 = 3;	 Catch:{ NoSuchFieldError -> 0x002a }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x002a }
        L_0x002a:
            r0 = $SwitchMap$com$seven$movie$player$mvp$ui$widget$PlayerBottomView$DownloadStatus;	 Catch:{ NoSuchFieldError -> 0x0035 }
            r1 = com.seven.movie.player.mvp.ui.widget.PlayerBottomView.DownloadStatus.DISABLED;	 Catch:{ NoSuchFieldError -> 0x0035 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0035 }
            r2 = 4;	 Catch:{ NoSuchFieldError -> 0x0035 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0035 }
        L_0x0035:
            return;
            */
            throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.player.mvp.ui.widget.PlayerBottomView.7.<clinit>():void");
        }
    }

    public enum DownloadStatus {
        NORMAL,
        DOWNLOADED,
        DOWNLOADING,
        DISABLED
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
        LayoutInflater.from(getContext()).inflate(R.layout.view_player_bottom, this, true);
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
        this.llInput.setOnClickListener(new HOnClickListener() {
            public void onMultiClick(View view) {
                if (PlayerBottomView.this.mOnPlayerBottomListener != null) {
                    PlayerBottomView.this.mOnPlayerBottomListener.showInput(PlayerBottomView.this.getContext().getString(R.string.comment_guide_tip));
                }
            }
        });
        this.llCollect.setOnClickListener(new HOnClickListener() {
            public void onMultiClick(View view) {
                if (PlayerBottomView.this.mOnPlayerBottomListener != null) {
                    PlayerBottomView.this.mOnPlayerBottomListener.onCollect();
                }
            }
        });
        this.llDownload.setOnClickListener(new HOnClickListener() {
            public void onMultiClick(View view) {
                if (PlayerBottomView.this.mOnPlayerBottomListener != null) {
                    PlayerBottomView.this.mOnPlayerBottomListener.onDownload();
                }
            }
        });
        this.llShare.setOnClickListener(new HOnClickListener() {
            public void onMultiClick(View view) {
                if (PlayerBottomView.this.mOnPlayerBottomListener != null) {
                    PlayerBottomView.this.mOnPlayerBottomListener.onShare();
                }
            }
        });
        this.llFeedback.setOnClickListener(new HOnClickListener() {
            public void onMultiClick(View view) {
                if (PlayerBottomView.this.mOnPlayerBottomListener != null) {
                    PlayerBottomView.this.mOnPlayerBottomListener.onFeedback();
                }
            }
        });
        this.llPost.setOnClickListener(new HOnClickListener() {
            public void onMultiClick(View view) {
                if (PlayerBottomView.this.mOnPlayerBottomListener != null) {
                    PlayerBottomView.this.mOnPlayerBottomListener.onPost();
                }
            }
        });
    }

    public void showDownloadStatus(DownloadStatus downloadStatus) {
        downloadStatus = AnonymousClass7.$SwitchMap$com$seven$movie$player$mvp$ui$widget$PlayerBottomView$DownloadStatus[downloadStatus.ordinal()];
        if (downloadStatus == 1) {
            this.ivDownload.setImageResource(R.mipmap.dtl_tool_download_nor);
            TextViewCompat.setTextAppearance(this.tvDownload, R.style.text_66_8_regular);
        } else if (downloadStatus == 2) {
            this.ivDownload.setImageResource(R.mipmap.dtl_tool_download_down);
            TextViewCompat.setTextAppearance(this.tvDownload, R.style.text_66_8_regular);
        } else if (downloadStatus == 3) {
            this.ivDownload.setImageResource(R.mipmap.dtl_tool_download_doing);
            TextViewCompat.setTextAppearance(this.tvDownload, R.style.text_66_8_regular);
        } else if (downloadStatus == 4) {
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
