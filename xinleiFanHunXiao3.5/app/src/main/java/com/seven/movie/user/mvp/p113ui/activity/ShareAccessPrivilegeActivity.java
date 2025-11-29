package com.seven.movie.user.mvp.p113ui.activity;

import android.graphics.Bitmap;
import android.os.Handler;
import android.text.ClipboardManager;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import butterknife.BindView;
import butterknife.OnClick;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.alibaba.android.arouter.launcher.ARouter;
import com.jess.arms.integration.AppManager;
import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.utils.DeviceUtils;
import com.jess.arms.utils.PermissionUtil;
import com.seven.movie.common.base.HLWBaseActivity;
import com.seven.movie.commonres.utils.BitmapUtil;
import com.seven.movie.commonres.utils.HLWurlUtils;
import com.seven.movie.commonres.utils.QRCode;
import com.seven.movie.commonres.utils.RegisterUtils;
import com.seven.movie.commonres.utils.ShareUtils;
import com.seven.movie.commonres.utils.TextStyleUtils;
import com.seven.movie.commonres.utils.WebViewUtils;
import com.seven.movie.commonres.widget.StatusBar;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.cache.entity.SessionBrand;
import com.seven.movie.commonservice.cache.entity.SessionUser;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.operation.RecordConstant;
import com.seven.movie.commonservice.operation.RecordOperation;
import com.seven.movie.commonservice.operation.aspect.OperationAspect;
import com.seven.movie.user.C5753R;
import com.seven.movie.user.mvp.contract.ShareAccessPrivilegeContract;
import com.seven.movie.user.mvp.presenter.ShareAccessPrivilegePresenter;
import com.seven.movie.user.p112di.component.DaggerShareAccessPrivilegeComponent;
import com.slzhibo.library.p115ui.view.widget.pop.basepopup.BasePopupFlag;
import java.lang.annotation.Annotation;
import java.util.List;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.runtime.internal.AroundClosure;
import org.aspectj.runtime.reflect.Factory;

@Route(path = RouterHub.USER_SHARE_ACCESS_PRIVILEGE)
/* renamed from: com.seven.movie.user.mvp.ui.activity.ShareAccessPrivilegeActivity */
/* loaded from: classes6.dex */
public class ShareAccessPrivilegeActivity extends HLWBaseActivity<ShareAccessPrivilegePresenter> implements ShareAccessPrivilegeContract.View {
    private static /* synthetic */ Annotation ajc$anno$0;
    private static final /* synthetic */ JoinPoint.StaticPart ajc$tjp_0 = null;
    private Bitmap bitmap;
    @BindView(2131427883)
    ImageView ivUserPromotionLink;
    @BindView(2131427885)
    ImageView ivUserSaveQr;
    private String linkUrl;
    @BindView(2131428064)
    LinearLayout llUserQr;
    private SessionBrand mSessionBrand;
    private SessionUser mSessionUser;
    @BindView(2131428252)
    ImageView rivQr;
    @BindView(2131428363)
    StatusBar sbUserTitle;
    @BindView(2131428784)
    TextView tvTipsInfo;
    @BindView(2131428785)
    TextView tvTipsInfoThree;
    @BindView(2131428833)
    TextView tvUserLink;
    private String url;

    /* renamed from: com.seven.movie.user.mvp.ui.activity.ShareAccessPrivilegeActivity$AjcClosure1 */
    /* loaded from: classes6.dex */
    public class AjcClosure1 extends AroundClosure {
        public AjcClosure1(Object[] objArr) {
            super(objArr);
        }

        @Override // org.aspectj.runtime.internal.AroundClosure
        public Object run(Object[] objArr) {
            Object[] objArr2 = this.state;
            ShareAccessPrivilegeActivity.initTitle_aroundBody0((ShareAccessPrivilegeActivity) objArr2[0], (JoinPoint) objArr2[1]);
            return null;
        }
    }

    static {
        ajc$preClinit();
    }

    private static /* synthetic */ void ajc$preClinit() {
        Factory factory = new Factory("ShareAccessPrivilegeActivity.java", ShareAccessPrivilegeActivity.class);
        ajc$tjp_0 = factory.makeSJP(JoinPoint.METHOD_EXECUTION, factory.makeMethodSig("1", "initTitle", "com.seven.movie.user.mvp.ui.activity.ShareAccessPrivilegeActivity", "", "", "", "void"), 126);
    }

    @Override // com.jess.arms.base.delegate.IActivity
    public void setupActivityComponent(@NonNull AppComponent appComponent) {
        DaggerShareAccessPrivilegeComponent.builder().appComponent(appComponent).view(this).build().inject(this);
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected int getLayoutId() {
        return C5753R.C5760layout.activity_share_access_privilege;
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected void initTitleBarView() {
        this.mTitleBarView.hasNoTitle();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseActivity
    public void initWidget() {
        super.initWidget();
        initTitle();
        initData();
    }

    @Override // com.seven.movie.user.mvp.contract.ShareAccessPrivilegeContract.View
    public void shareUrl(String str, int i) {
        if (i == 1) {
            setQRPic(str);
        } else if (i == 2) {
            this.url = str;
            copyText(ShareUtils.getShareContent(str));
        }
    }

    static final /* synthetic */ void initTitle_aroundBody0(final ShareAccessPrivilegeActivity shareAccessPrivilegeActivity, JoinPoint joinPoint) {
        shareAccessPrivilegeActivity.sbUserTitle.setImmersive(shareAccessPrivilegeActivity);
        shareAccessPrivilegeActivity.sbUserTitle.setLeftOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.user.mvp.ui.activity.-$$Lambda$ShareAccessPrivilegeActivity$ZSafxUNpUGWWp3h8auSz7Uu0MKc
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ShareAccessPrivilegeActivity.this.lambda$initTitle$0$ShareAccessPrivilegeActivity(view);
            }
        });
    }

    @RecordOperation(RecordConstant.EFFECT_ID_S_A)
    public void initTitle() {
        JoinPoint makeJP = Factory.makeJP(ajc$tjp_0, this, this);
        OperationAspect aspectOf = OperationAspect.aspectOf();
        ProceedingJoinPoint linkClosureAndJoinPoint = new AjcClosure1(new Object[]{this, makeJP}).linkClosureAndJoinPoint(69648);
        Annotation annotation = ajc$anno$0;
        if (annotation == null) {
            annotation = ShareAccessPrivilegeActivity.class.getDeclaredMethod("initTitle", new Class[0]).getAnnotation(RecordOperation.class);
            ajc$anno$0 = annotation;
        }
        aspectOf.record(linkClosureAndJoinPoint, (RecordOperation) annotation);
    }

    public /* synthetic */ void lambda$initTitle$0$ShareAccessPrivilegeActivity(View view) {
        onBackPressed();
    }

    public void initData() {
        this.mSessionBrand = SessionManager.getDefault().getSessionBrand();
        this.mSessionUser = SessionManager.getDefault().getSessionUser();
        ((ShareAccessPrivilegePresenter) this.mPresenter).queryShareAddr(HLWurlUtils.getWebSiteUrl(), 1);
        setLinkText(this.mSessionBrand.getH5Url());
        TextStyleUtils.setQrSelectStyleText(this, getResources().getString(C5753R.string.share_qr_tips), "了解特权", ">", C5753R.C5756color.share_privileges_text, this.tvTipsInfo, new View.OnClickListener() { // from class: com.seven.movie.user.mvp.ui.activity.-$$Lambda$ShareAccessPrivilegeActivity$EjmtXVVknLdFDuZPeEc_Luf7BRk
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ShareAccessPrivilegeActivity.this.lambda$initData$1$ShareAccessPrivilegeActivity(view);
            }
        });
        if (this.mSessionUser.getSignUpRewardType() > 0 && this.mSessionUser.getSignUpRewardType() <= 3) {
            this.tvTipsInfoThree.setText(RegisterUtils.getShareTips(this.mSessionUser.getSignUpRewardType(), this.mSessionUser.getSignUpRewardNum()));
        }
    }

    public /* synthetic */ void lambda$initData$1$ShareAccessPrivilegeActivity(View view) {
        ARouter.getInstance().build(this.mSessionUser.isPromoteVipSwitch() ? RouterHub.USER_PROMOTION_VIP : RouterHub.USER_PROMOTION_SHARE).withFlags(BasePopupFlag.AS_HEIGHT_AS_ANCHOR).navigation(AppManager.getAppManager().getTopActivity());
    }

    public void setQRPic(String str) {
        this.rivQr.setImageBitmap(QRCode.createQRWhiteBgCode(str, (int) DeviceUtils.dpToPixel(this, 150.0f)));
    }

    public void setLinkText(String str) {
        this.linkUrl = this.url;
        TextView textView = this.tvUserLink;
        textView.setText("官网： " + str);
    }

    public void copyText(String str) {
        ((ClipboardManager) getSystemService("clipboard")).setText(str);
        showMessage("复制成功");
    }

    @OnClick({2131427885, 2131427883, 2131428833})
    public void onClick(View view) {
        int id = view.getId();
        if (id == C5753R.C5758id.iv_user_save_qr) {
            permissionRequest();
        } else if (id == C5753R.C5758id.iv_user_promotion_link) {
            if (!TextUtils.isEmpty(this.url)) {
                copyText(ShareUtils.getShareContent(this.url));
                return;
            }
            ((ShareAccessPrivilegePresenter) this.mPresenter).queryShareAddr(HLWurlUtils.getWebSiteUrl(), 2);
        } else if (id == C5753R.C5758id.tv_user_link) {
            WebViewUtils.startWebViewActivity(this, this.mSessionBrand.getH5DownUrl(), "官网地址错误或者不存在,请重进再试");
        }
    }

    public void permissionRequest() {
        PermissionUtil.externalStorage(this, new PermissionUtil.RequestPermission() { // from class: com.seven.movie.user.mvp.ui.activity.ShareAccessPrivilegeActivity.1
            @Override // com.jess.arms.utils.PermissionUtil.RequestPermission
            public void onRequestPermissionSuccess() {
                ShareAccessPrivilegeActivity.this.setSaveQr();
            }

            @Override // com.jess.arms.utils.PermissionUtil.RequestPermission
            public void onRequestPermissionFailure(List<String> list) {
                DeviceUtils.startAppSetting(ShareAccessPrivilegeActivity.this);
            }
        });
    }

    public void setSaveQr() {
        this.ivUserSaveQr.setVisibility(8);
        this.ivUserPromotionLink.setVisibility(8);
        new Handler().postDelayed(new Runnable() { // from class: com.seven.movie.user.mvp.ui.activity.-$$Lambda$ShareAccessPrivilegeActivity$arOzJ_txUWrCarme_1Xgsrz7fEw
            @Override // java.lang.Runnable
            public final void run() {
                ShareAccessPrivilegeActivity.this.lambda$setSaveQr$2$ShareAccessPrivilegeActivity();
            }
        }, 10L);
    }

    public /* synthetic */ void lambda$setSaveQr$2$ShareAccessPrivilegeActivity() {
        LinearLayout linearLayout = this.llUserQr;
        linearLayout.setDrawingCacheEnabled(true);
        linearLayout.buildDrawingCache();
        this.bitmap = Bitmap.createBitmap(linearLayout.getDrawingCache());
        this.ivUserSaveQr.setVisibility(0);
        this.ivUserPromotionLink.setVisibility(0);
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
}
