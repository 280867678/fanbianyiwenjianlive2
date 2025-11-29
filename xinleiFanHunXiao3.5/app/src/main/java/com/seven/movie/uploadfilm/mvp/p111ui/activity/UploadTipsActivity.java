package com.seven.movie.uploadfilm.mvp.p111ui.activity;

import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.flyco.roundview.RoundTextView;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.common.base.HLWBaseActivity;
import com.seven.movie.common.utils.IOUtils;
import com.seven.movie.commonres.utils.TextStyleUtils;
import com.seven.movie.commonres.widget.dialog.JumpDialog;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonsdk.utils.Utils;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.lvideo.bean.UpLevelLimit;
import com.seven.movie.uploadfilm.C5724R;
import com.seven.movie.uploadfilm.mvp.contract.UploadTipsContract;
import com.seven.movie.uploadfilm.mvp.presenter.UploadTipsPresenter;
import com.seven.movie.uploadfilm.p110di.component.DaggerUploadTipsComponent;
import com.seven.movie.uploadfilm.p110di.module.UploadTipsModule;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Route(path = RouterHub.UploadComponent.UPLOAD_TIPS_SERVICE)
@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H\u0014J\b\u0010\u0007\u001a\u00020\bH\u0014J\b\u0010\t\u001a\u00020\bH\u0014J\b\u0010\n\u001a\u00020\bH\u0016J\b\u0010\u000b\u001a\u00020\u0006H\u0014J\u0010\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u0010\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u0006\u0010\u0012\u001a\u00020\b¨\u0006\u0013"}, m104d2 = {"Lcom/seven/movie/uploadfilm/mvp/ui/activity/UploadTipsActivity;", "Lcom/seven/movie/common/base/HLWBaseActivity;", "Lcom/seven/movie/uploadfilm/mvp/presenter/UploadTipsPresenter;", "Lcom/seven/movie/uploadfilm/mvp/contract/UploadTipsContract$View;", "()V", "getLayoutId", "", "initTitleBarView", "", "initWidget", "killMyself", "providerPageId", "setUpLevelLimit", "upLevelLimit", "Lcom/seven/movie/commonservice/lvideo/bean/UpLevelLimit;", "setupActivityComponent", "appComponent", "Lcom/jess/arms/di/component/AppComponent;", "showSystemDialog", "module_upload_film_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.uploadfilm.mvp.ui.activity.UploadTipsActivity */
/* loaded from: classes5.dex */
public final class UploadTipsActivity extends HLWBaseActivity<UploadTipsPresenter> implements UploadTipsContract.View {
    private HashMap _$_findViewCache;

    public void _$_clearFindViewByIdCache() {
        HashMap hashMap = this._$_findViewCache;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new HashMap();
        }
        View view = (View) this._$_findViewCache.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected int providerPageId() {
        return 8;
    }

    public static final /* synthetic */ UploadTipsPresenter access$getMPresenter$p(UploadTipsActivity uploadTipsActivity) {
        return (UploadTipsPresenter) uploadTipsActivity.mPresenter;
    }

    @Override // com.jess.arms.base.delegate.IActivity
    public void setupActivityComponent(@NotNull AppComponent appComponent) {
        Intrinsics.checkNotNullParameter(appComponent, "appComponent");
        DaggerUploadTipsComponent.builder().appComponent(appComponent).uploadTipsModule(new UploadTipsModule(this)).build().inject(this);
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected int getLayoutId() {
        return C5724R.C5731layout.activity_upload_tips;
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected void initTitleBarView() {
        this.mTitleBarView.hasBackAndTitle("上传视频");
        this.mTitleBarView.chooseWhiteTheme();
        this.mTitleBarView.isLine(true);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseActivity
    public void initWidget() {
        super.initWidget();
        ((RelativeLayout) _$_findCachedViewById(C5724R.C5729id.rlPc)).setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.uploadfilm.mvp.ui.activity.UploadTipsActivity$initWidget$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Utils.navigation(UploadTipsActivity.this, RouterHub.UploadComponent.UPLOAD_TIPS_PC_SERVICE);
            }
        });
        ((RelativeLayout) _$_findCachedViewById(C5724R.C5729id.rlPhone)).setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.uploadfilm.mvp.ui.activity.UploadTipsActivity$initWidget$2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UploadTipsPresenter access$getMPresenter$p = UploadTipsActivity.access$getMPresenter$p(UploadTipsActivity.this);
                Intrinsics.checkNotNull(access$getMPresenter$p);
                if (access$getMPresenter$p.isCanUploadVideo()) {
                    SessionManager sessionManager = SessionManager.getDefault();
                    Intrinsics.checkNotNullExpressionValue(sessionManager, "MMKVSessionManager.getDefault()");
                    if (sessionManager.isFreePlayPermissions()) {
                        UploadTipsPresenter access$getMPresenter$p2 = UploadTipsActivity.access$getMPresenter$p(UploadTipsActivity.this);
                        if (access$getMPresenter$p2 != null) {
                            access$getMPresenter$p2.getUploadConfig();
                            return;
                        }
                        return;
                    }
                    UploadTipsActivity.this.showSystemDialog();
                }
            }
        });
    }

    public final void showSystemDialog() {
        JumpDialog jumpDialog = new JumpDialog(this);
        jumpDialog.setTtitle("系统通知");
        jumpDialog.setContentSpannable(TextStyleUtils.getSelectStyleText(this, "上传视频功能仅提供VIP会员\n现在就去升级VIP会员", "升级VIP会员", C5724R.C5727color.red));
        jumpDialog.setLeftText("取消");
        jumpDialog.setRightText("立即购买");
        jumpDialog.setGravCenter(true);
        jumpDialog.onConfirmClickListener(UploadTipsActivity$showSystemDialog$1.INSTANCE);
        jumpDialog.show();
    }

    @Override // com.seven.movie.uploadfilm.mvp.contract.UploadTipsContract.View
    public void setUpLevelLimit(@NotNull UpLevelLimit upLevelLimit) {
        String str;
        Intrinsics.checkNotNullParameter(upLevelLimit, "upLevelLimit");
        RoundTextView rtv_level = (RoundTextView) _$_findCachedViewById(C5724R.C5729id.rtv_level);
        Intrinsics.checkNotNullExpressionValue(rtv_level, "rtv_level");
        if (upLevelLimit.getUpLevel() == 0) {
            str = "未认证";
        } else {
            str = "创作者Lv " + upLevelLimit.getUpLevel();
        }
        rtv_level.setText(str);
        TextView tv_long_num = (TextView) _$_findCachedViewById(C5724R.C5729id.tv_long_num);
        Intrinsics.checkNotNullExpressionValue(tv_long_num, "tv_long_num");
        tv_long_num.setText("");
        ((TextView) _$_findCachedViewById(C5724R.C5729id.tv_long_num)).append(TextStyleUtils.specifyColorAndBoldAndSizeStyle(this, String.valueOf(upLevelLimit.getLongNum()), C5724R.C5727color.color_main, 18));
        StringBuilder sb = new StringBuilder();
        sb.append(IOUtils.DIR_SEPARATOR_UNIX);
        sb.append(upLevelLimit.getLongLimitNum());
        ((TextView) _$_findCachedViewById(C5724R.C5729id.tv_long_num)).append(TextStyleUtils.specifyColorAndSizeStyle(this, sb.toString(), C5724R.C5727color.color_666, 14));
        TextView tv_short_num = (TextView) _$_findCachedViewById(C5724R.C5729id.tv_short_num);
        Intrinsics.checkNotNullExpressionValue(tv_short_num, "tv_short_num");
        tv_short_num.setText("");
        ((TextView) _$_findCachedViewById(C5724R.C5729id.tv_short_num)).append(TextStyleUtils.specifyColorAndBoldAndSizeStyle(this, String.valueOf(upLevelLimit.getShortNum()), C5724R.C5727color.color_main, 18));
        StringBuilder sb2 = new StringBuilder();
        sb2.append(IOUtils.DIR_SEPARATOR_UNIX);
        sb2.append(upLevelLimit.getShortLimitNum());
        ((TextView) _$_findCachedViewById(C5724R.C5729id.tv_short_num)).append(TextStyleUtils.specifyColorAndSizeStyle(this, sb2.toString(), C5724R.C5727color.color_666, 14));
        if (upLevelLimit.getUpLevel() == 0) {
            ((RoundTextView) _$_findCachedViewById(C5724R.C5729id.rtv_level)).setOnClickListener(UploadTipsActivity$setUpLevelLimit$1.INSTANCE);
        }
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity, com.jess.arms.mvp.IView
    public void killMyself() {
        finish();
    }
}
