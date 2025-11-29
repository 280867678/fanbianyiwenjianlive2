package com.seven.movie.share.mvp.presenter;

import android.content.Intent;
import android.text.TextUtils;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.commonres.utils.CommonUtils;
import com.seven.movie.commonres.utils.WebViewUtils;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.share.mvp.contract.PayHelperContract;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@FragmentScope
@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\u0012\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016J\u0006\u0010\u0011\u001a\u00020\u000eR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\f¨\u0006\u0012"}, m104d2 = {"Lcom/seven/movie/share/mvp/presenter/PayHelperPresenter;", "Lcom/seven/movie/common/base/HLWBasePresenter;", "Lcom/seven/movie/share/mvp/contract/PayHelperContract$Model;", "Lcom/seven/movie/share/mvp/contract/PayHelperContract$View;", "model", "rootView", "(Lcom/seven/movie/share/mvp/contract/PayHelperContract$Model;Lcom/seven/movie/share/mvp/contract/PayHelperContract$View;)V", "link", "", "getLink", "()Ljava/lang/String;", "setLink", "(Ljava/lang/String;)V", "init", "", "intent", "Landroid/content/Intent;", "onClick", "module_share_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes3.dex */
public final class PayHelperPresenter extends HLWBasePresenter<PayHelperContract.Model, PayHelperContract.View> {
    @Nullable
    private String link = "";

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public PayHelperPresenter(@NotNull PayHelperContract.Model model, @NotNull PayHelperContract.View rootView) {
        super(model, rootView);
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
    }

    @Nullable
    public final String getLink() {
        return this.link;
    }

    public final void setLink(@Nullable String str) {
        this.link = str;
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void init(@Nullable Intent intent) {
        String str;
        String stringExtra;
        super.init(intent);
        String str2 = "";
        if (intent == null || (str = intent.getStringExtra(ApiConstant.DATA)) == null) {
            str = str2;
        }
        if (!(intent == null || (stringExtra = intent.getStringExtra("title")) == null)) {
            str2 = stringExtra;
        }
        String str3 = null;
        String stringExtra2 = intent != null ? intent.getStringExtra(ApiConstant.IAMGE_PATH) : null;
        if (intent != null) {
            str3 = intent.getStringExtra(ApiConstant.WEB_URL);
        }
        this.link = str3;
        if (!TextUtils.isEmpty(str)) {
            ((PayHelperContract.View) this.mRootView).setText(str);
        }
        if (!TextUtils.isEmpty(str2)) {
            ((PayHelperContract.View) this.mRootView).setTitle(str2);
        }
        List<String> imgs = CommonUtils.getListByCommaSplit(stringExtra2);
        if (imgs.size() > 0) {
            Intrinsics.checkNotNullExpressionValue(imgs, "imgs");
            ((PayHelperContract.View) this.mRootView).setUrls(imgs);
        }
        if (!TextUtils.isEmpty(this.link)) {
            ((PayHelperContract.View) this.mRootView).showDownLine();
        }
    }

    public final void onClick() {
        if (!TextUtils.isEmpty(this.link)) {
            V mRootView = this.mRootView;
            Intrinsics.checkNotNullExpressionValue(mRootView, "mRootView");
            WebViewUtils.startWebViewActivity(((PayHelperContract.View) mRootView).getHActivity(), this.link, "");
        }
    }
}
