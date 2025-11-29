package com.seven.movie.lvideo.mvp.p093ui.activity;

import android.view.View;
import android.widget.TextView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.common.base.HLWBaseActivity;
import com.seven.movie.commonres.utils.data.UploadInfoUtils;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.cache.entity.SessionBrand;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.lvideo.bean.UploadInfoConfig;
import com.seven.movie.lvideo.C4717R;
import com.seven.movie.lvideo.mvp.contract.UploadExplanationContract;
import com.seven.movie.lvideo.mvp.presenter.UploadExplanationPresenter;
import com.seven.movie.lvideo.p092di.component.DaggerUploadExplanationComponent;
import com.seven.movie.lvideo.p092di.module.UploadExplanationModule;
import java.util.Arrays;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.simple.eventbus.EventBus;

@Route(path = RouterHub.LVideo.LVIDEO_EXPLANATION_ACTIVITY)
@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H\u0014J\b\u0010\u0007\u001a\u00020\bH\u0014J\b\u0010\t\u001a\u00020\bH\u0014J\b\u0010\n\u001a\u00020\bH\u0016J\u0010\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\rH\u0016¨\u0006\u000e"}, m104d2 = {"Lcom/seven/movie/lvideo/mvp/ui/activity/UploadExplanationActivity;", "Lcom/seven/movie/common/base/HLWBaseActivity;", "Lcom/seven/movie/lvideo/mvp/presenter/UploadExplanationPresenter;", "Lcom/seven/movie/lvideo/mvp/contract/UploadExplanationContract$View;", "()V", "getLayoutId", "", "initTitleBarView", "", "initWidget", "killMyself", "setupActivityComponent", "appComponent", "Lcom/jess/arms/di/component/AppComponent;", "module_little_video_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.lvideo.mvp.ui.activity.UploadExplanationActivity */
/* loaded from: classes14.dex */
public final class UploadExplanationActivity extends HLWBaseActivity<UploadExplanationPresenter> implements UploadExplanationContract.View {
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

    @Override // com.jess.arms.base.delegate.IActivity
    public void setupActivityComponent(@NotNull AppComponent appComponent) {
        Intrinsics.checkNotNullParameter(appComponent, "appComponent");
        DaggerUploadExplanationComponent.builder().appComponent(appComponent).uploadExplanationModule(new UploadExplanationModule(this)).build().inject(this);
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected int getLayoutId() {
        return C4717R.C4724layout.activity_upload_explanation;
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected void initTitleBarView() {
        this.mTitleBarView.hasBackAndTitle("上传须知");
        this.mTitleBarView.isLine(true);
        this.mTitleBarView.chooseWhiteTheme();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseActivity
    public void initWidget() {
        Integer[] numArr;
        super.initWidget();
        ((TextView) _$_findCachedViewById(C4717R.C4722id.tvAgree)).setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.lvideo.mvp.ui.activity.UploadExplanationActivity$initWidget$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                EventBus.getDefault().post(true, EventBusHub.UPLOAD_EXPLANATION);
                UploadExplanationActivity.this.killMyself();
            }
        });
        int intExtra = getIntent().getIntExtra("type", 2);
        String str = intExtra == 2 ? "短" : "长";
        UploadInfoConfig data = UploadInfoUtils.getUploadConfig();
        if (intExtra == 2) {
            Intrinsics.checkNotNullExpressionValue(data, "data");
            numArr = data.getPaidVodUpload();
        } else {
            Intrinsics.checkNotNullExpressionValue(data, "data");
            numArr = data.getLongPaidVodUpload();
        }
        String str2 = null;
        Integer valueOf = numArr != null ? Integer.valueOf(numArr.length) : null;
        Intrinsics.checkNotNull(valueOf);
        if (valueOf.intValue() >= 6) {
            TextView tvTipsOne = (TextView) _$_findCachedViewById(C4717R.C4722id.tvTipsOne);
            Intrinsics.checkNotNullExpressionValue(tvTipsOne, "tvTipsOne");
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String string = getResources().getString(C4717R.string.upload_tips_one);
            Intrinsics.checkNotNullExpressionValue(string, "resources.getString(R.string.upload_tips_one)");
            Object[] objArr = new Object[15];
            objArr[0] = str;
            objArr[1] = numArr[0];
            objArr[2] = numArr[1];
            objArr[3] = numArr[0];
            objArr[4] = str;
            objArr[5] = numArr[1];
            objArr[6] = str;
            objArr[7] = str;
            objArr[8] = numArr[2];
            objArr[9] = numArr[3];
            objArr[10] = numArr[2];
            objArr[11] = str;
            objArr[12] = numArr[3];
            objArr[13] = str;
            SessionManager sessionManager = SessionManager.getDefault();
            Intrinsics.checkNotNullExpressionValue(sessionManager, "MMKVSessionManager.getDefault()");
            SessionBrand sessionBrand = sessionManager.getSessionBrand();
            objArr[14] = sessionBrand != null ? sessionBrand.getName() : null;
            String format = String.format(string, Arrays.copyOf(objArr, objArr.length));
            Intrinsics.checkNotNullExpressionValue(format, "java.lang.String.format(format, *args)");
            tvTipsOne.setText(format);
        } else {
            TextView tvTipsOne2 = (TextView) _$_findCachedViewById(C4717R.C4722id.tvTipsOne);
            Intrinsics.checkNotNullExpressionValue(tvTipsOne2, "tvTipsOne");
            StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
            String string2 = getResources().getString(C4717R.string.upload_tips_disable_one);
            Intrinsics.checkNotNullExpressionValue(string2, "resources.getString(R.st….upload_tips_disable_one)");
            Object[] objArr2 = new Object[1];
            SessionManager sessionManager2 = SessionManager.getDefault();
            Intrinsics.checkNotNullExpressionValue(sessionManager2, "MMKVSessionManager.getDefault()");
            SessionBrand sessionBrand2 = sessionManager2.getSessionBrand();
            objArr2[0] = sessionBrand2 != null ? sessionBrand2.getName() : null;
            String format2 = String.format(string2, Arrays.copyOf(objArr2, objArr2.length));
            Intrinsics.checkNotNullExpressionValue(format2, "java.lang.String.format(format, *args)");
            tvTipsOne2.setText(format2);
        }
        TextView tvTipsTwo = (TextView) _$_findCachedViewById(C4717R.C4722id.tvTipsTwo);
        Intrinsics.checkNotNullExpressionValue(tvTipsTwo, "tvTipsTwo");
        StringCompanionObject stringCompanionObject3 = StringCompanionObject.INSTANCE;
        String string3 = getResources().getString(C4717R.string.upload_tips_two);
        Intrinsics.checkNotNullExpressionValue(string3, "resources.getString(R.string.upload_tips_two)");
        Object[] objArr3 = new Object[1];
        SessionManager sessionManager3 = SessionManager.getDefault();
        Intrinsics.checkNotNullExpressionValue(sessionManager3, "MMKVSessionManager.getDefault()");
        SessionBrand sessionBrand3 = sessionManager3.getSessionBrand();
        if (sessionBrand3 != null) {
            str2 = sessionBrand3.getName();
        }
        objArr3[0] = str2;
        String format3 = String.format(string3, Arrays.copyOf(objArr3, objArr3.length));
        Intrinsics.checkNotNullExpressionValue(format3, "java.lang.String.format(format, *args)");
        tvTipsTwo.setText(format3);
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity, com.jess.arms.mvp.IView
    public void killMyself() {
        finish();
    }
}
