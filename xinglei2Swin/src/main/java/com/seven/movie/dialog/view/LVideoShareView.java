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
import com.seven.movie.dialog.R;

public class LVideoShareView extends BottomPopupView {
    private int cacheState;
    private OnLVideoShareCallBack callBack;
    private String code;
    private LVideoAddr downData;
    private boolean isSaveAlbum = null;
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

    protected int getImplLayoutId() {
        return R.layout.m_bottom_share;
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

    protected void init() {
        super.init();
        this.llCopy = (LinearLayout) findViewById(R.id.ll_copy);
        this.llReport = (LinearLayout) findViewById(R.id.ll_report);
        this.llDownApp = (LinearLayout) findViewById(R.id.ll_down_app);
        this.llDownAlbum = (LinearLayout) findViewById(R.id.ll_down_album);
        this.llChangeUserLine = (LinearLayout) findViewById(R.id.ll_change_user_line);
        this.llChangeUserPost = (LinearLayout) findViewById(R.id.ll_change_user_post);
        this.ivDownApp = (ImageView) findViewById(R.id.iv_down_app);
        this.ivDownAlbum = (ImageView) findViewById(R.id.iv_down_album);
        this.tvDownApp = (TextView) findViewById(R.id.tv_down_app);
        this.tvDownAlbum = (TextView) findViewById(R.id.tv_down_album);
        this.tvCancel = (TextView) findViewById(R.id.tv_cancel);
        setDownAppState();
        setDownAlbumState();
        initClick();
    }

    private void initClick() {
        this.llCopy.setOnClickListener(new HOnClickListener() {
            public void onMultiClick(View view) {
                LVideoShareView.this.callBack.copyCallBack();
                LVideoShareView.this.dismiss();
            }
        });
        this.llReport.setOnClickListener(new HOnClickListener() {
            public void onMultiClick(View view) {
                LVideoShareView.this.callBack.reportCallBack();
                LVideoShareView.this.dismiss();
            }
        });
        this.llDownApp.setOnClickListener(new HOnClickListener() {
            public void onMultiClick(View view) {
                if (LVideoShareView.this.cacheState == -1) {
                    if (LVideoShareView.this.downData == null || LVideoShareView.this.videoData == null || LVideoShareView.this.downData.isBuy() == null || LVideoShareView.this.videoData.isUploadByYourself() != null) {
                        String str = "数据异常";
                        if (StringUtils.isNotEmpty(LVideoShareView.this.code) != null) {
                            if (ResultCode.VOA_SHORT_DOWN_UNSUPPORTED.equals(LVideoShareView.this.code) != null) {
                                ToastUtils.showShort("应版权方要求，暂不支持缓存");
                                return;
                            }
                            if (ResultCode.VOD_SHORT_DOWN_CLOSED.equals(LVideoShareView.this.code) != null) {
                                ToastUtils.showShort("此片不开放缓存");
                                return;
                            }
                            if (ResultCode.VOD_SHORT_DOWN_VIP.equals(LVideoShareView.this.code) != null) {
                                LVideoShareView.this.callBack.buyVipCallBack();
                                return;
                            }
                            if (ResultCode.VOD_SHORT_DOWN_BALANCE.equals(LVideoShareView.this.code) != null) {
                                ToastUtils.showShort("此片有用户上传，暂不开放缓存");
                                return;
                            } else {
                                ToastUtils.showShort(str);
                                return;
                            }
                        } else if (LVideoShareView.this.downData == null) {
                            ToastUtils.showShort(str);
                            return;
                        } else {
                            LVideoShareView.this.callBack.downCallBack(true);
                            LVideoShareView.this.dismiss();
                            return;
                        }
                    }
                    LVideoShareView.this.callBack.buyVideoCallBack();
                    LVideoShareView.this.dismiss();
                }
            }
        });
        this.llDownAlbum.setOnClickListener(new HOnClickListener() {
            public void onMultiClick(View view) {
                if (LVideoShareView.this.isSaveAlbum != null) {
                    ToastUtils.showShort("视频已保存至系统相册");
                } else if (LVideoShareView.this.downData == null || LVideoShareView.this.videoData == null || LVideoShareView.this.downData.isBuy() == null || LVideoShareView.this.videoData.isUploadByYourself() != null) {
                    String str = "数据异常";
                    if (StringUtils.isNotEmpty(LVideoShareView.this.code) != null) {
                        if (ResultCode.VOA_SHORT_DOWN_UNSUPPORTED.equals(LVideoShareView.this.code) != null) {
                            ToastUtils.showShort("应版权方要求，暂不支持缓存");
                            return;
                        }
                        if (ResultCode.VOD_SHORT_DOWN_CLOSED.equals(LVideoShareView.this.code) != null) {
                            ToastUtils.showShort("此片不开放缓存");
                            return;
                        }
                        if (ResultCode.VOD_SHORT_DOWN_VIP.equals(LVideoShareView.this.code) != null) {
                            LVideoShareView.this.callBack.buyVipCallBack();
                            return;
                        }
                        if (ResultCode.VOD_SHORT_DOWN_BALANCE.equals(LVideoShareView.this.code) != null) {
                            ToastUtils.showShort("此片有用户上传，暂不开放缓存");
                        } else {
                            ToastUtils.showShort(str);
                        }
                    } else if (LVideoShareView.this.downData == null) {
                        ToastUtils.showShort(str);
                    } else {
                        LVideoShareView.this.callBack.downCallBack(false);
                        LVideoShareView.this.dismiss();
                    }
                } else {
                    LVideoShareView.this.callBack.buyVideoCallBack();
                    LVideoShareView.this.dismiss();
                }
            }
        });
        this.llChangeUserLine.setOnClickListener(new HOnClickListener() {
            public void onMultiClick(View view) {
                LVideoShareView.this.dismiss();
                LVideoShareView.this.callBack.showChangeUserLine();
            }
        });
        this.llChangeUserPost.setOnClickListener(new HOnClickListener() {
            public void onMultiClick(View view) {
                LVideoShareView.this.dismiss();
                LVideoShareView.this.callBack.showPost();
            }
        });
        this.tvCancel.setOnClickListener(new HOnClickListener() {
            public void onMultiClick(View view) {
                LVideoShareView.this.dismiss();
            }
        });
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void setDownAppState() {
        /*
        r3 = this;
        r0 = r3.cacheState;
        r1 = 1;
        r2 = -1;
        if (r0 == r2) goto L_0x0013;
    L_0x0006:
        r0 = r3.tvDownApp;
        r0.setSelected(r1);
        r0 = r3.ivDownApp;
        r1 = com.seven.movie.dialog.R.mipmap.iv_share_dl_app_pre;
        r0.setImageResource(r1);
        return;
    L_0x0013:
        r0 = r3.tvDownApp;
        r0.setSelected(r1);
        r0 = r3.ivDownApp;
        r1 = com.seven.movie.dialog.R.mipmap.iv_share_dl_app_nor;
        r0.setImageResource(r1);
        r0 = r3.videoData;
        r0 = r0.getCanDownload();
        if (r0 == 0) goto L_0x003b;
    L_0x0027:
        r0 = r3.code;
        r1 = "3123";
        r0 = r1.equals(r0);
        if (r0 != 0) goto L_0x003b;
    L_0x0031:
        r0 = r3.code;
        r1 = "3124";
        r0 = r1.equals(r0);
        if (r0 == 0) goto L_0x0048;
    L_0x003b:
        r0 = r3.tvDownApp;
        r1 = 0;
        r0.setSelected(r1);
        r0 = r3.ivDownApp;
        r1 = com.seven.movie.dialog.R.mipmap.iv_share_dl_app_dis;
        r0.setImageResource(r1);
    L_0x0048:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.dialog.view.LVideoShareView.setDownAppState():void");
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void setDownAlbumState() {
        /*
        r2 = this;
        r0 = r2.vName;
        r0 = r2.checkLoadVideo(r0);
        r2.isSaveAlbum = r0;
        r0 = r2.isSaveAlbum;
        r1 = 1;
        if (r0 == 0) goto L_0x001a;
    L_0x000d:
        r0 = r2.tvDownAlbum;
        r0.setSelected(r1);
        r0 = r2.ivDownAlbum;
        r1 = com.seven.movie.dialog.R.mipmap.iv_share_dl_local_pre;
        r0.setImageResource(r1);
        return;
    L_0x001a:
        r0 = r2.tvDownAlbum;
        r0.setSelected(r1);
        r0 = r2.ivDownAlbum;
        r1 = com.seven.movie.dialog.R.mipmap.iv_share_dl_local_nor;
        r0.setImageResource(r1);
        r0 = r2.videoData;
        r0 = r0.getCanDownload();
        if (r0 == 0) goto L_0x0042;
    L_0x002e:
        r0 = r2.code;
        r1 = "3123";
        r0 = r1.equals(r0);
        if (r0 != 0) goto L_0x0042;
    L_0x0038:
        r0 = r2.code;
        r1 = "3124";
        r0 = r1.equals(r0);
        if (r0 == 0) goto L_0x004f;
    L_0x0042:
        r0 = r2.tvDownAlbum;
        r1 = 0;
        r0.setSelected(r1);
        r0 = r2.ivDownAlbum;
        r1 = com.seven.movie.dialog.R.mipmap.iv_share_dl_local_dis;
        r0.setImageResource(r1);
    L_0x004f:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.seven.movie.dialog.view.LVideoShareView.setDownAlbumState():void");
    }

    private boolean checkLoadVideo(String str) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(str);
        stringBuilder.append(".mp4");
        return SaveVideoUtils.getAlbumMp4File().containsKey(stringBuilder.toString());
    }
}
