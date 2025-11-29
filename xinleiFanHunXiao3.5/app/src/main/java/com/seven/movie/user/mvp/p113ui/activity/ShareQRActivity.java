package com.seven.movie.user.mvp.p113ui.activity;

import android.graphics.Bitmap;
import android.os.Handler;
import android.text.Html;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import butterknife.BindView;
import butterknife.OnClick;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.utils.DeviceUtils;
import com.jess.arms.utils.PermissionUtil;
import com.seven.movie.common.base.HLWBaseActivity;
import com.seven.movie.commonres.utils.BitmapUtil;
import com.seven.movie.commonres.utils.HLWurlUtils;
import com.seven.movie.commonres.utils.TextStyleUtils;
import com.seven.movie.commonres.widget.StatusBar;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.cache.entity.SessionBrand;
import com.seven.movie.commonservice.cache.entity.SessionUser;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.utils.MoneyUtils;
import com.seven.movie.user.C5753R;
import com.seven.movie.user.mvp.contract.ShareQRContract;
import com.seven.movie.user.mvp.presenter.ShareQRPresenter;
import com.seven.movie.user.p112di.component.DaggerShareQRComponent;
import com.seven.movie.user.p112di.module.ShareQRModule;
import java.util.List;

@Route(path = RouterHub.USER_SHARE_QR)
/* renamed from: com.seven.movie.user.mvp.ui.activity.ShareQRActivity */
/* loaded from: classes6.dex */
public class ShareQRActivity extends HLWBaseActivity<ShareQRPresenter> implements ShareQRContract.View {
    private Bitmap bitmap;
    @BindView(2131427884)
    ImageView ivUserQr;
    @BindView(2131428064)
    LinearLayout mLlUserQr;
    @BindView(2131428363)
    StatusBar mSbUserTitle;
    private SessionBrand mSessionBrand;
    private SessionUser mSessionUser;
    @BindView(2131428667)
    TextView mTvMoney;
    @BindView(2131428675)
    TextView mTvName;
    @BindView(2131428821)
    TextView tvUserDownload;
    @BindView(2131428833)
    TextView tvUserLink;
    @BindView(2131428844)
    TextView tvUserPromotionLink;
    @BindView(2131428851)
    TextView tvUserSaveQr;
    private String url = "";

    @Override // com.jess.arms.base.delegate.IActivity
    public void setupActivityComponent(@NonNull AppComponent appComponent) {
        DaggerShareQRComponent.builder().appComponent(appComponent).shareQRModule(new ShareQRModule(this)).build().inject(this);
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected int getLayoutId() {
        return C5753R.C5760layout.activity_share_qr;
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected void initTitleBarView() {
        this.mTitleBarView.hasNoTitle();
    }

    public void initTitle() {
        this.mSbUserTitle.setImmersive(this);
        this.mSbUserTitle.setLeftOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.user.mvp.ui.activity.-$$Lambda$ShareQRActivity$RyQGhiNVse4SsY8yTGLvcpt3KD0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ShareQRActivity.this.lambda$initTitle$0$ShareQRActivity(view);
            }
        });
    }

    public /* synthetic */ void lambda$initTitle$0$ShareQRActivity(View view) {
        onBackPressed();
    }

    public void initData() {
        this.mSessionUser = SessionManager.getDefault().getSessionUser();
        this.mSessionBrand = SessionManager.getDefault().getSessionBrand();
        setLinkText(this.mSessionBrand.getH5Url());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseActivity
    public void initWidget() {
        super.initWidget();
        initData();
        initTitle();
        setPromotionMoney();
        this.mTvName.setText(String.format(getResources().getString(C5753R.string.user_download_app), getResources().getString(C5753R.string.public_app_name)));
    }

    public void setDownloadText(int i) {
        this.tvUserDownload.setText(Html.fromHtml("好友下载APP并注册成功，你与好友都可<font color='#E45E11'>获得观影次数</font>"));
    }

    public void setPromotionMoney() {
        TextView textView = this.mTvMoney;
        textView.setText("好友成为代理,立即返佣" + MoneyUtils.getIntegerMoney(SessionManager.getDefault().getSessionSysConfig().getLevelRateOne()) + "元");
    }

    public void setLinkText(String str) {
        this.tvUserLink.setText(TextStyleUtils.setVipStyleText(this, "官网: " + str, str, C5753R.C5756color.share_promotion_websize));
    }

    @OnClick({2131428851, 2131428844})
    public void onClick(View view) {
        int id = view.getId();
        if (id == C5753R.C5758id.tv_user_save_qr) {
            permissionRequest();
        } else if (id != C5753R.C5758id.tv_user_promotion_link) {
        } else {
            if (TextUtils.isEmpty(this.url)) {
                ((ShareQRPresenter) this.mPresenter).queryShareAddr(HLWurlUtils.getWebSiteUrl(), 2);
                return;
            }
            ((ShareQRPresenter) this.mPresenter).copyText(this.url);
        }
    }

    public void permissionRequest() {
        PermissionUtil.externalStorage(this, new PermissionUtil.RequestPermission() { // from class: com.seven.movie.user.mvp.ui.activity.ShareQRActivity.1
            @Override // com.jess.arms.utils.PermissionUtil.RequestPermission
            public void onRequestPermissionSuccess() {
                ShareQRActivity.this.setSaveQr();
            }

            @Override // com.jess.arms.utils.PermissionUtil.RequestPermission
            public void onRequestPermissionFailure(List<String> list) {
                DeviceUtils.startAppSetting(ShareQRActivity.this);
            }
        });
    }

    public void setSaveQr() {
        this.tvUserSaveQr.setVisibility(8);
        this.tvUserPromotionLink.setVisibility(8);
        new Handler().postDelayed(new Runnable() { // from class: com.seven.movie.user.mvp.ui.activity.-$$Lambda$ShareQRActivity$VA2Mpp43RmkUFv1oEmA5WlHSSPU
            @Override // java.lang.Runnable
            public final void run() {
                ShareQRActivity.this.lambda$setSaveQr$1$ShareQRActivity();
            }
        }, 10L);
    }

    public /* synthetic */ void lambda$setSaveQr$1$ShareQRActivity() {
        LinearLayout linearLayout = this.mLlUserQr;
        linearLayout.setDrawingCacheEnabled(true);
        linearLayout.buildDrawingCache();
        this.bitmap = Bitmap.createBitmap(linearLayout.getDrawingCache());
        this.tvUserSaveQr.setVisibility(0);
        this.tvUserPromotionLink.setVisibility(0);
        BitmapUtil.save2Album(this, this.bitmap);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseActivity, com.jess.arms.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        Bitmap bitmap = this.bitmap;
        if (bitmap != null) {
            bitmap.recycle();
            this.bitmap = null;
        }
    }

    @Override // com.seven.movie.user.mvp.contract.ShareQRContract.View
    public void copyUrl(String str) {
        this.url = str;
    }

    @Override // com.seven.movie.user.mvp.contract.ShareQRContract.View
    public void showQRBitmap(Bitmap bitmap) {
        this.ivUserQr.setImageBitmap(bitmap);
    }

    @Override // com.seven.movie.user.mvp.contract.ShareQRContract.View
    public void showPromotinInfo() {
        this.mSbUserTitle.setTitle("邀请好友成为代理员");
        this.tvUserDownload.setText("邀请好友下载APP并成为代理员,轻松月入万元");
        this.mTvMoney.setVisibility(0);
        ((ShareQRPresenter) this.mPresenter).queryShareAddr(HLWurlUtils.getWebSiteUrl(), 1);
    }

    @Override // com.seven.movie.user.mvp.contract.ShareQRContract.View
    public void showNormalInfo() {
        this.mSbUserTitle.setTitle("推广分享获取免费APP");
        setDownloadText(1);
        this.mTvMoney.setVisibility(8);
        ((ShareQRPresenter) this.mPresenter).queryShareAddr(HLWurlUtils.getWebSiteUrl(), 1);
    }
}
