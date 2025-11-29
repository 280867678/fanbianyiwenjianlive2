package com.niming.weipa.share;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import butterknife.OnClick;
import com.blankj.utilcode.util.SpanUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.niming.framework.basedb.ConfigUtil;
import com.niming.framework.net.Result;
import com.niming.framework.p291a.JSONUtil;
import com.niming.framework.widget.TitleView;
import com.niming.weipa.base.BaseActivity;
import com.niming.weipa.model.AuthLoginDeviceModel;
import com.niming.weipa.model.ShareIndexModel;
import com.niming.weipa.model.UserInfo2;
import com.niming.weipa.p292a.AbstractC5211a;
import com.niming.weipa.p296d.AbsHttpCallback;
import com.niming.weipa.p296d.HttpHelper2;
import com.niming.weipa.share.ShareItemView;
import com.niming.weipa.share.ShareViewAdapter;
import com.niming.weipa.share.ShareViewModel;
import com.niming.weipa.utils.ActivityJumpUtil;
import com.niming.weipa.utils.L;
import com.niming.weipa.utils.XslPathUtils;
import com.wechat.gogogo_0423.R;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public class ShareActivity extends BaseActivity {
    private static final int TYPE_IMAGE = 1;
    private static final int TYPE_TEXT = 0;
    private ShareAdapter adapter;
    @BindView(R.id.recycler_view)
    RecyclerView recyclerView;
    @BindView(R.id.recyclerViewShare)
    RecyclerView recyclerViewShare;
    private ShareViewModel.ShareText shareText;
    private ShareV2Util shareUtil;
    @BindView(R.id.titleView)
    TitleView titleView;
    @BindView(R.id.tvEarnScore)
    TextView tvEarnScore;
    @BindView(R.id.tvText1)
    TextView tvText1;
    @BindView(R.id.tvText2)
    TextView tvText2;
    @BindView(R.id.tvText3)
    TextView tvText3;
    @BindView(R.id.tvText4)
    TextView tvText4;
    @BindView(R.id.tvText5)
    TextView tvText5;
    @BindView(R.id.tvTuiGuanScore)
    TextView tvTuiGuanScore;
    private int type = 0;
    private UserInfo2 userInfo;

    @Override // com.niming.framework.base.IActivity
    public int getViewRes() {
        return R.layout.activity_share;
    }

    public static void newInstance(Context context, ShareViewModel.ShareText shareText) {
        Intent intent = new Intent(context, ShareActivity.class);
        if (shareText != null) {
            intent.putExtra("shareText", shareText);
        }
        context.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
    }

    @Override // com.niming.weipa.base.BaseActivity
    public String getShareText() {
        return ((AuthLoginDeviceModel) ConfigUtil.m12047a().m12045a(AbstractC5211a.f29091i, (Class<Object>) AuthLoginDeviceModel.class)).getConfig().getSys().getShare_text();
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.IActivity
    public void initView(Bundle bundle) {
        super.initView(bundle);
        this.shareText = (ShareViewModel.ShareText) getIntent().getSerializableExtra("shareText");
        initTitle(this.titleView, "邀请贏福利");
        this.shareUtil = new ShareV2Util(this);
        this.userInfo = getUserInfo2();
        TextView textView = this.tvTuiGuanScore;
        textView.setText("推广业绩:" + this.userInfo.getBill());
        TextView textView2 = this.tvEarnScore;
        textView2.setText("收益余额:" + this.userInfo.getBalance());
        initSharePlatform();
        shareIndex();
    }

    @OnClick({R.id.clGetMoneyContainer})
    public void onMyClick(View view) {
        if (view.getId() == R.id.clGetMoneyContainer) {
            ActivityJumpUtil.m6609a(this.activity);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initText(ShareIndexModel shareIndexModel) {
        new SpanUtils().m31160a((CharSequence) "每邀請").m31158a(new ForegroundColorSpan(getResources().getColor(R.color.color_text_white))).m31160a((CharSequence) shareIndexModel.getIni_people()).m31158a(new ForegroundColorSpan(getResources().getColor(R.color.color_bright_blue))).m31160a((CharSequence) "送").m31158a(new ForegroundColorSpan(getResources().getColor(R.color.color_text_white))).m31160a((CharSequence) shareIndexModel.getIni()).m31158a(new ForegroundColorSpan(getResources().getColor(R.color.color_bright_blue))).m31160a((CharSequence) "會員").m31158a(new ForegroundColorSpan(getResources().getColor(R.color.color_text_white))).m31160a((CharSequence) shareIndexModel.getIni_content()).m31158a(new ForegroundColorSpan(getResources().getColor(R.color.color_bright_blue))).m31160a((CharSequence) "無限觀看").m31158a(new ForegroundColorSpan(getResources().getColor(R.color.color_text_white))).m31134j();
        this.tvText1.setVisibility(8);
        this.tvText2.setText(new SpanUtils().m31160a((CharSequence) "邀请好友注册，TA充值,").m31158a(new ForegroundColorSpan(getResources().getColor(R.color.color_text_white))).m31160a((CharSequence) "你赚钱").m31158a(new ForegroundColorSpan(getResources().getColor(R.color.color_bright_blue))).m31134j());
        this.tvText3.setText(new SpanUtils().m31160a((CharSequence) "最高可获得").m31158a(new ForegroundColorSpan(getResources().getColor(R.color.color_text_white))).m31160a((CharSequence) shareIndexModel.getIni_cash_back()).m31158a(new ForegroundColorSpan(getResources().getColor(R.color.color_bright_blue))).m31160a((CharSequence) "收益").m31158a(new ForegroundColorSpan(getResources().getColor(R.color.color_text_white))).m31134j());
        String str = "";
        if (!this.userInfo.getIs_vip().equals("y")) {
            str = "你还没有开通会员";
        } else if (!TextUtils.isEmpty(this.userInfo.getPlay_num_notice())) {
            str = this.userInfo.getPlay_num_notice();
        }
        this.tvText4.setText(new SpanUtils().m31160a((CharSequence) str).m31158a(new ForegroundColorSpan(getResources().getColor(R.color.color_text_white))).m31134j());
        this.tvText5.setText(new SpanUtils().m31160a((CharSequence) "我的邀请码：").m31158a(new ForegroundColorSpan(getResources().getColor(R.color.color_text_white))).m31160a((CharSequence) getUserInfo2().getCode()).m31158a(new ForegroundColorSpan(getResources().getColor(R.color.color_bright_blue))).m31134j());
    }

    private void shareIndex() {
        HttpHelper2.m11293a().m11165r(new AbsHttpCallback() { // from class: com.niming.weipa.share.ShareActivity.1
            @Override // com.niming.weipa.p296d.AbsHttpCallback
            protected void onSuccess(Result result) {
                if (result.isOk()) {
                    ShareIndexModel shareIndexModel = (ShareIndexModel) JSONUtil.m12169a(result.getData(), ShareIndexModel.class);
                    ShareActivity.this.initText(shareIndexModel);
                    ShareActivity.this.initShareRecycler(shareIndexModel);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initShareRecycler(ShareIndexModel shareIndexModel) {
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        linearLayoutManager.setOrientation(0);
        this.recyclerViewShare.setLayoutManager(linearLayoutManager);
        ShareViewAdapter shareViewAdapter = new ShareViewAdapter(this);
        this.recyclerViewShare.setAdapter(shareViewAdapter);
        shareViewAdapter.setOnClickCell(new ShareViewAdapter.OnClickCell() { // from class: com.niming.weipa.share.ShareActivity.2
            @Override // com.niming.weipa.share.ShareViewAdapter.OnClickCell
            public void clickCell(int i) {
                if (i == 0) {
                    ShareActivity.this.type = 0;
                } else if (i == 1) {
                    ShareActivity.this.type = 1;
                }
            }
        });
        ShareViewModel shareViewModel = new ShareViewModel(0, true, this.userInfo.getCode());
        ShareViewModel shareViewModel2 = new ShareViewModel(1, false, this.userInfo.getCode());
        ShareViewModel.ShareText shareText = new ShareViewModel.ShareText(getShareText());
        ShareViewModel.ShareText shareText2 = this.shareText;
        if (shareText2 != null) {
            shareText.setText(shareText2.getText());
        }
        shareViewModel.setTextShare(shareText);
        this.shareText = shareText;
        shareViewModel2.setTextShare(shareText);
        ShareViewModel.ShareImage shareImage = new ShareViewModel.ShareImage();
        shareImage.setShareVideoIntro(shareIndexModel.getContent());
        shareImage.setTopBg(shareIndexModel.getCover());
        shareViewModel2.setShareImage(shareImage);
        shareViewAdapter.add(shareViewModel);
        shareViewAdapter.add(shareViewModel2);
    }

    private void initSharePlatform() {
        ArrayList arrayList = new ArrayList();
        int i = this.type;
        if (i == 0) {
            arrayList.add(SHARE_MEDIA.WEIXIN);
            arrayList.add(SHARE_MEDIA.SINA);
            arrayList.add(SHARE_MEDIA.QQ);
            arrayList.add(SHARE_MEDIA.OTHER);
            this.recyclerView.setLayoutManager(new GridLayoutManager((Context) this, 5, 1, false));
        } else if (i == 1) {
            arrayList.add(SHARE_MEDIA.WEIXIN);
            arrayList.add(SHARE_MEDIA.SINA);
            arrayList.add(SHARE_MEDIA.QQ);
            arrayList.add(SHARE_MEDIA.OTHER);
            this.recyclerView.setLayoutManager(new GridLayoutManager((Context) this, 3, 1, false));
        }
        this.adapter = new ShareAdapter(this);
        this.adapter.setShareItemViewListener(new ShareItemView.ShareItemViewListener() { // from class: com.niming.weipa.share.ShareActivity.3
            @Override // com.niming.weipa.share.ShareItemView.ShareItemViewListener
            public void clickCell(View view, SHARE_MEDIA share_media) {
                ShareActivity.this.handlerClick(share_media);
            }
        });
        this.recyclerView.setAdapter(this.adapter);
        this.adapter.replaceAll(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handlerClick(SHARE_MEDIA share_media) {
        L.m6439a("ShareDialogFragment2", "shareIconPath = " + (XslPathUtils.m6615a() + "/shareIcon.png"));
        if (!isInstallApp(share_media)) {
            ToastUtils.m30055a(getString(R.string.please_install_other_app));
            return;
        }
        int i = this.type;
        if (i == 0) {
            AndroidShare androidShare = new AndroidShare(this);
            if (share_media == SHARE_MEDIA.QQ) {
                androidShare.shareQQFriend(getString(R.string.app_name), this.shareText.getText(), AndroidShare.TEXT, null);
            } else if (share_media == SHARE_MEDIA.WEIXIN) {
                androidShare.shareWeChatFriend(getString(R.string.app_name), this.shareText.getText(), AndroidShare.TEXT, null);
            } else if (share_media == SHARE_MEDIA.OTHER) {
                ShareUtil.shareTextToAll(this, this.shareText.getText());
            } else if (share_media == SHARE_MEDIA.SINA) {
                androidShare.shareWeiBo(getString(R.string.app_name), this.shareText.getText(), AndroidShare.TEXT, null);
            }
        } else if (i == 1) {
            String str = XslPathUtils.m6615a() + "/shareIcon.png";
            L.m6439a("ShareDialogFragment2", "shareIconPath = " + str);
            ShareUtil.shareSingleImageToAll(this, str);
        }
    }

    private boolean isInstallApp(SHARE_MEDIA share_media) {
        if (share_media == SHARE_MEDIA.QZONE) {
            share_media = SHARE_MEDIA.QQ;
        }
        if (share_media == SHARE_MEDIA.WEIXIN_CIRCLE || share_media == SHARE_MEDIA.WEIXIN_FAVORITE) {
            share_media = SHARE_MEDIA.WEIXIN;
        }
        if (share_media == SHARE_MEDIA.OTHER) {
            return true;
        }
        return ShareUtil.isInstallApp(this, getPackName(share_media));
    }

    private String getPackName(SHARE_MEDIA share_media) {
        return share_media == SHARE_MEDIA.QQ ? "com.tencent.mobileqq" : share_media == SHARE_MEDIA.WEIXIN ? "com.tencent.mm" : share_media == SHARE_MEDIA.SINA ? "com.sina.weibo" : "";
    }
}
