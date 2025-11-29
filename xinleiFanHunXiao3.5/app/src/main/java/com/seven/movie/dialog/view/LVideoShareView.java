package com.seven.movie.dialog.view;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.common.use.delayclick.HOnClickListener;
import com.common.use.util.StringUtils;
import com.common.use.util.ToastUtils;
import com.lxj.xpopup.core.BottomPopupView;
import com.seven.movie.common.utils.SaveVideoUtils;
import com.seven.movie.commonservice.api.ResultCode;
import com.seven.movie.commonservice.content.bean.LVideoAddr;
import com.seven.movie.commonservice.content.bean.LVideoPage;
import com.seven.movie.commonservice.lvideo.service.OnLVideoShareCallBack;
import com.seven.movie.dialog.C4417R;

/* loaded from: classes11.dex */
public class LVideoShareView extends BottomPopupView {
    private int cacheState;
    private OnLVideoShareCallBack callBack;
    private String code;
    private LVideoAddr downData;
    private boolean isSaveAlbum = false;
    private ImageView ivDownAlbum;
    private ImageView ivDownApp;
    private LinearLayout llChangeUserLine;
    private LinearLayout llChangeUserPost;
    private LinearLayout llCopy;
    private LinearLayout llDownAlbum;
    private LinearLayout llDownApp;
    private LinearLayout llReport;
    private TextView tvCancel;
    private TextView tvDownAlbum;
    private TextView tvDownApp;
    private String vName;
    private LVideoPage videoData;

    public LVideoShareView(@NonNull Context context) {
        super(context);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.BottomPopupView, com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return C4417R.C4424layout.m_bottom_share;
    }

    public LVideoShareView setVName(String str) {
        this.vName = str;
        return this;
    }

    public LVideoShareView setCacheState(int i) {
        this.cacheState = i;
        return this;
    }

    public LVideoShareView setShareCallBack(OnLVideoShareCallBack onLVideoShareCallBack) {
        this.callBack = onLVideoShareCallBack;
        return this;
    }

    public LVideoShareView setVideoData(LVideoPage lVideoPage) {
        this.videoData = lVideoPage;
        return this;
    }

    public LVideoShareView setDownData(LVideoAddr lVideoAddr) {
        this.downData = lVideoAddr;
        return this;
    }

    public LVideoShareView setCode(String str) {
        this.code = str;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.BasePopupView
    public void init() {
        super.init();
        this.llCopy = (LinearLayout) findViewById(C4417R.C4422id.ll_copy);
        this.llReport = (LinearLayout) findViewById(C4417R.C4422id.ll_report);
        this.llDownApp = (LinearLayout) findViewById(C4417R.C4422id.ll_down_app);
        this.llDownAlbum = (LinearLayout) findViewById(C4417R.C4422id.ll_down_album);
        this.llChangeUserLine = (LinearLayout) findViewById(C4417R.C4422id.ll_change_user_line);
        this.llChangeUserPost = (LinearLayout) findViewById(C4417R.C4422id.ll_change_user_post);
        this.ivDownApp = (ImageView) findViewById(C4417R.C4422id.iv_down_app);
        this.ivDownAlbum = (ImageView) findViewById(C4417R.C4422id.iv_down_album);
        this.tvDownApp = (TextView) findViewById(C4417R.C4422id.tv_down_app);
        this.tvDownAlbum = (TextView) findViewById(C4417R.C4422id.tv_down_album);
        this.tvCancel = (TextView) findViewById(C4417R.C4422id.tv_cancel);
        setDownAppState();
        setDownAlbumState();
        initClick();
    }

    private void initClick() {
        this.llCopy.setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.dialog.view.LVideoShareView.1
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(View view) {
                LVideoShareView.this.callBack.copyCallBack();
                LVideoShareView.this.dismiss();
            }
        });
        this.llReport.setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.dialog.view.LVideoShareView.2
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(View view) {
                LVideoShareView.this.callBack.reportCallBack();
                LVideoShareView.this.dismiss();
            }
        });
        this.llDownApp.setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.dialog.view.LVideoShareView.3
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(View view) {
                if (LVideoShareView.this.cacheState == -1) {
                    if (LVideoShareView.this.downData != null && LVideoShareView.this.videoData != null && LVideoShareView.this.downData.isBuy() && !LVideoShareView.this.videoData.isUploadByYourself()) {
                        LVideoShareView.this.callBack.buyVideoCallBack();
                        LVideoShareView.this.dismiss();
                    } else if (StringUtils.isNotEmpty(LVideoShareView.this.code)) {
                        if (ResultCode.VOA_SHORT_DOWN_UNSUPPORTED.equals(LVideoShareView.this.code)) {
                            ToastUtils.showShort("应版权方要求，暂不支持缓存");
                        } else if (ResultCode.VOD_SHORT_DOWN_CLOSED.equals(LVideoShareView.this.code)) {
                            ToastUtils.showShort("此片不开放缓存");
                        } else if (ResultCode.VOD_SHORT_DOWN_VIP.equals(LVideoShareView.this.code)) {
                            LVideoShareView.this.callBack.buyVipCallBack();
                        } else if (ResultCode.VOD_SHORT_DOWN_BALANCE.equals(LVideoShareView.this.code)) {
                            ToastUtils.showShort("此片有用户上传，暂不开放缓存");
                        } else {
                            ToastUtils.showShort("数据异常");
                        }
                    } else if (LVideoShareView.this.downData == null) {
                        ToastUtils.showShort("数据异常");
                    } else {
                        LVideoShareView.this.callBack.downCallBack(true);
                        LVideoShareView.this.dismiss();
                    }
                }
            }
        });
        this.llDownAlbum.setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.dialog.view.LVideoShareView.4
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(View view) {
                if (LVideoShareView.this.isSaveAlbum) {
                    ToastUtils.showShort("视频已保存至系统相册");
                } else if (LVideoShareView.this.downData != null && LVideoShareView.this.videoData != null && LVideoShareView.this.downData.isBuy() && !LVideoShareView.this.videoData.isUploadByYourself()) {
                    LVideoShareView.this.callBack.buyVideoCallBack();
                    LVideoShareView.this.dismiss();
                } else if (StringUtils.isNotEmpty(LVideoShareView.this.code)) {
                    if (ResultCode.VOA_SHORT_DOWN_UNSUPPORTED.equals(LVideoShareView.this.code)) {
                        ToastUtils.showShort("应版权方要求，暂不支持缓存");
                    } else if (ResultCode.VOD_SHORT_DOWN_CLOSED.equals(LVideoShareView.this.code)) {
                        ToastUtils.showShort("此片不开放缓存");
                    } else if (ResultCode.VOD_SHORT_DOWN_VIP.equals(LVideoShareView.this.code)) {
                        LVideoShareView.this.callBack.buyVipCallBack();
                    } else if (ResultCode.VOD_SHORT_DOWN_BALANCE.equals(LVideoShareView.this.code)) {
                        ToastUtils.showShort("此片有用户上传，暂不开放缓存");
                    } else {
                        ToastUtils.showShort("数据异常");
                    }
                } else if (LVideoShareView.this.downData == null) {
                    ToastUtils.showShort("数据异常");
                } else {
                    LVideoShareView.this.callBack.downCallBack(false);
                    LVideoShareView.this.dismiss();
                }
            }
        });
        this.llChangeUserLine.setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.dialog.view.LVideoShareView.5
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(View view) {
                LVideoShareView.this.dismiss();
                LVideoShareView.this.callBack.showChangeUserLine();
            }
        });
        this.llChangeUserPost.setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.dialog.view.LVideoShareView.6
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(View view) {
                LVideoShareView.this.dismiss();
                LVideoShareView.this.callBack.showPost();
            }
        });
        this.tvCancel.setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.dialog.view.LVideoShareView.7
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(View view) {
                LVideoShareView.this.dismiss();
            }
        });
    }

    private void setDownAppState() {
        if (this.cacheState != -1) {
            this.tvDownApp.setSelected(true);
            this.ivDownApp.setImageResource(C4417R.mipmap.iv_share_dl_app_pre);
            return;
        }
        this.tvDownApp.setSelected(true);
        this.ivDownApp.setImageResource(C4417R.mipmap.iv_share_dl_app_nor);
        if (this.videoData.getCanDownload() == 0 || ResultCode.VOA_SHORT_DOWN_UNSUPPORTED.equals(this.code) || ResultCode.VOD_SHORT_DOWN_CLOSED.equals(this.code)) {
            this.tvDownApp.setSelected(false);
            this.ivDownApp.setImageResource(C4417R.mipmap.iv_share_dl_app_dis);
        }
    }

    private void setDownAlbumState() {
        this.isSaveAlbum = checkLoadVideo(this.vName);
        if (this.isSaveAlbum) {
            this.tvDownAlbum.setSelected(true);
            this.ivDownAlbum.setImageResource(C4417R.mipmap.iv_share_dl_local_pre);
            return;
        }
        this.tvDownAlbum.setSelected(true);
        this.ivDownAlbum.setImageResource(C4417R.mipmap.iv_share_dl_local_nor);
        if (this.videoData.getCanDownload() == 0 || ResultCode.VOA_SHORT_DOWN_UNSUPPORTED.equals(this.code) || ResultCode.VOD_SHORT_DOWN_CLOSED.equals(this.code)) {
            this.tvDownAlbum.setSelected(false);
            this.ivDownAlbum.setImageResource(C4417R.mipmap.iv_share_dl_local_dis);
        }
    }

    private boolean checkLoadVideo(String str) {
        return SaveVideoUtils.getAlbumMp4File().containsKey(str + ".mp4");
    }
}
