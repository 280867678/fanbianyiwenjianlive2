package com.seven.movie.lvideo.mvp.ui.activity;

import android.view.View;
import android.widget.TextView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.jess.arms.di.component.AppComponent;
import com.seven.movie.common.base.HLWBaseActivity;
import com.seven.movie.commonres.utils.data.UploadInfoUtils;
import com.seven.movie.commonservice.cache.entity.ISessionBrand;
import com.seven.movie.commonservice.cache.entity.SessionBrand;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.lvideo.bean.UploadInfoConfig;
import com.seven.movie.lvideo.R;
import com.seven.movie.lvideo.di.component.DaggerUploadExplanationComponent;
import com.seven.movie.lvideo.di.module.UploadExplanationModule;
import com.seven.movie.lvideo.mvp.contract.UploadExplanationContract$View;
import com.seven.movie.lvideo.mvp.presenter.UploadExplanationPresenter;
import java.util.Arrays;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H\u0014J\b\u0010\u0007\u001a\u00020\bH\u0014J\b\u0010\t\u001a\u00020\bH\u0014J\b\u0010\n\u001a\u00020\bH\u0016J\u0010\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\rH\u0016¨\u0006\u000e"}, d2 = {"Lcom/seven/movie/lvideo/mvp/ui/activity/UploadExplanationActivity;", "Lcom/seven/movie/common/base/HLWBaseActivity;", "Lcom/seven/movie/lvideo/mvp/presenter/UploadExplanationPresenter;", "Lcom/seven/movie/lvideo/mvp/contract/UploadExplanationContract$View;", "()V", "getLayoutId", "", "initTitleBarView", "", "initWidget", "killMyself", "setupActivityComponent", "appComponent", "Lcom/jess/arms/di/component/AppComponent;", "module_little_video_hlwRelease"}, k = 1, mv = {1, 4, 0})
@Route(path = "/little_video/UploadExplanationActivity")
public final class UploadExplanationActivity extends HLWBaseActivity<UploadExplanationPresenter> implements UploadExplanationContract$View {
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
        view = findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), view);
        return view;
    }

    public void setupActivityComponent(@NotNull AppComponent appComponent) {
        Intrinsics.checkNotNullParameter(appComponent, "appComponent");
        DaggerUploadExplanationComponent.builder().appComponent(appComponent).uploadExplanationModule(new UploadExplanationModule(this)).build().inject(this);
    }

    protected int getLayoutId() {
        return R.layout.activity_upload_explanation;
    }

    protected void initTitleBarView() {
        this.mTitleBarView.hasBackAndTitle("上传须知");
        this.mTitleBarView.isLine(true);
        this.mTitleBarView.chooseWhiteTheme();
    }

    protected void initWidget() {
        Integer[] paidVodUpload;
        TextView textView;
        StringCompanionObject stringCompanionObject;
        String string;
        Object[] objArr;
        ISessionBrand iSessionBrand;
        SessionBrand sessionBrand;
        CharSequence format;
        super.initWidget();
        ((TextView) _$_findCachedViewById(R.id.tvAgree)).setOnClickListener(new UploadExplanationActivity$initWidget$1(this));
        int intExtra = getIntent().getIntExtra("type", 2);
        String str = intExtra == 2 ? "短" : "长";
        UploadInfoConfig uploadConfig = UploadInfoUtils.getUploadConfig();
        String str2 = "data";
        if (intExtra == 2) {
            Intrinsics.checkNotNullExpressionValue(uploadConfig, str2);
            paidVodUpload = uploadConfig.getPaidVodUpload();
        } else {
            Intrinsics.checkNotNullExpressionValue(uploadConfig, str2);
            paidVodUpload = uploadConfig.getLongPaidVodUpload();
        }
        String str3 = null;
        Integer valueOf = paidVodUpload != null ? Integer.valueOf(paidVodUpload.length) : null;
        Intrinsics.checkNotNull(valueOf);
        String str4 = "tvTipsOne";
        String str5 = "java.lang.String.format(format, *args)";
        String str6 = "MMKVSessionManager.getDefault()";
        if (valueOf.intValue() >= 6) {
            TextView textView2 = (TextView) _$_findCachedViewById(R.id.tvTipsOne);
            Intrinsics.checkNotNullExpressionValue(textView2, str4);
            StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
            str4 = getResources().getString(R.string.upload_tips_one);
            Intrinsics.checkNotNullExpressionValue(str4, "resources.getString(R.string.upload_tips_one)");
            Object[] objArr2 = new Object[15];
            objArr2[0] = str;
            objArr2[1] = paidVodUpload[0];
            objArr2[2] = paidVodUpload[1];
            objArr2[3] = paidVodUpload[0];
            objArr2[4] = str;
            objArr2[5] = paidVodUpload[1];
            objArr2[6] = str;
            objArr2[7] = str;
            objArr2[8] = paidVodUpload[2];
            objArr2[9] = paidVodUpload[3];
            objArr2[10] = paidVodUpload[2];
            objArr2[11] = str;
            objArr2[12] = paidVodUpload[3];
            objArr2[13] = str;
            ISessionBrand iSessionBrand2 = SessionManager.getDefault();
            Intrinsics.checkNotNullExpressionValue(iSessionBrand2, str6);
            SessionBrand sessionBrand2 = iSessionBrand2.getSessionBrand();
            objArr2[14] = sessionBrand2 != null ? sessionBrand2.getName() : null;
            CharSequence format2 = String.format(str4, Arrays.copyOf(objArr2, objArr2.length));
            Intrinsics.checkNotNullExpressionValue(format2, str5);
            textView2.setText(format2);
        } else {
            textView = (TextView) _$_findCachedViewById(R.id.tvTipsOne);
            Intrinsics.checkNotNullExpressionValue(textView, str4);
            stringCompanionObject = StringCompanionObject.INSTANCE;
            string = getResources().getString(R.string.upload_tips_disable_one);
            Intrinsics.checkNotNullExpressionValue(string, "resources.getString(R.st….upload_tips_disable_one)");
            objArr = new Object[1];
            iSessionBrand = SessionManager.getDefault();
            Intrinsics.checkNotNullExpressionValue(iSessionBrand, str6);
            sessionBrand = iSessionBrand.getSessionBrand();
            objArr[0] = sessionBrand != null ? sessionBrand.getName() : null;
            format = String.format(string, Arrays.copyOf(objArr, objArr.length));
            Intrinsics.checkNotNullExpressionValue(format, str5);
            textView.setText(format);
        }
        textView = (TextView) _$_findCachedViewById(R.id.tvTipsTwo);
        Intrinsics.checkNotNullExpressionValue(textView, "tvTipsTwo");
        stringCompanionObject = StringCompanionObject.INSTANCE;
        string = getResources().getString(R.string.upload_tips_two);
        Intrinsics.checkNotNullExpressionValue(string, "resources.getString(R.string.upload_tips_two)");
        objArr = new Object[1];
        iSessionBrand = SessionManager.getDefault();
        Intrinsics.checkNotNullExpressionValue(iSessionBrand, str6);
        sessionBrand = iSessionBrand.getSessionBrand();
        if (sessionBrand != null) {
            str3 = sessionBrand.getName();
        }
        objArr[0] = str3;
        format = String.format(string, Arrays.copyOf(objArr, objArr.length));
        Intrinsics.checkNotNullExpressionValue(format, str5);
        textView.setText(format);
    }

    public void killMyself() {
        finish();
    }
}
