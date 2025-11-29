package com.seven.movie.dialog.view;

import android.app.Activity;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.jess.arms.utils.DeviceUtils;
import com.lxj.xpopup.core.CenterPopupView;
import com.lxj.xpopup.util.XPopupUtils;
import com.seven.movie.commonres.utils.QRCode;
import com.seven.movie.commonservice.cache.entity.ISessionBrand;
import com.seven.movie.commonservice.cache.entity.ISessionUser;
import com.seven.movie.commonservice.cache.entity.SessionBrand;
import com.seven.movie.commonservice.cache.entity.SessionUser;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.dialog.R;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0017\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J\b\u0010\u000f\u001a\u00020\u0010H\u0014J\b\u0010\u0011\u001a\u00020\u0010H\u0014J\b\u0010\u0012\u001a\u00020\u0013H\u0014J\u0006\u0010\u0014\u001a\u00020\u0013R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u0007R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0015"}, d2 = {"Lcom/seven/movie/dialog/view/IdentifyCardView;", "Lcom/lxj/xpopup/core/CenterPopupView;", "context", "Landroid/app/Activity;", "url", "", "(Landroid/app/Activity;Ljava/lang/String;)V", "(Landroid/app/Activity;)V", "getContext", "()Landroid/app/Activity;", "setContext", "getUrl", "()Ljava/lang/String;", "setUrl", "(Ljava/lang/String;)V", "getImplLayoutId", "", "getMaxWidth", "init", "", "initView", "module_dialog_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class IdentifyCardView extends CenterPopupView {
    private HashMap _$_findViewCache;
    @Nullable
    private Activity context;
    @Nullable
    private String url;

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

    public IdentifyCardView(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "context");
        super(activity);
    }

    @Nullable
    public final String getUrl() {
        return this.url;
    }

    public final void setUrl(@Nullable String str) {
        this.url = str;
    }

    @Nullable
    public final Activity getContext() {
        return this.context;
    }

    public final void setContext(@Nullable Activity activity) {
        this.context = activity;
    }

    public IdentifyCardView(@NotNull Activity activity, @NotNull String str) {
        Intrinsics.checkNotNullParameter(activity, "context");
        Intrinsics.checkNotNullParameter(str, "url");
        this(activity);
        this.url = str;
        this.context = activity;
    }

    protected int getImplLayoutId() {
        return R.layout.m_identify_card_view;
    }

    protected void init() {
        super.init();
        initView();
    }

    public final void initView() {
        ISessionUser iSessionUser = SessionManager.getDefault();
        String str = "MMKVSessionManager.getDefault()";
        Intrinsics.checkNotNullExpressionValue(iSessionUser, str);
        SessionUser sessionUser = iSessionUser.getSessionUser();
        ISessionBrand iSessionBrand = SessionManager.getDefault();
        Intrinsics.checkNotNullExpressionValue(iSessionBrand, str);
        SessionBrand sessionBrand = iSessionBrand.getSessionBrand();
        TextView textView = (TextView) _$_findCachedViewById(R.id.tv_title);
        Intrinsics.checkNotNullExpressionValue(textView, "tv_title");
        String str2 = null;
        textView.setText(Intrinsics.stringPlus(sessionBrand != null ? sessionBrand.getName() : null, "身份卡"));
        textView = (TextView) _$_findCachedViewById(R.id.tv_invitation_code);
        Intrinsics.checkNotNullExpressionValue(textView, "tv_invitation_code");
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("邀请码：");
        if (sessionUser != null) {
            str2 = sessionUser.getInvitationCode();
        }
        stringBuilder.append(str2);
        textView.setText(stringBuilder.toString());
        TextView textView2 = (TextView) _$_findCachedViewById(R.id.tv_websize);
        Intrinsics.checkNotNullExpressionValue(textView2, "tv_websize");
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append("官网：");
        Intrinsics.checkNotNull(sessionBrand);
        stringBuilder2.append(sessionBrand.getH5Url());
        textView2.setText(stringBuilder2.toString());
        ((ImageView) _$_findCachedViewById(R.id.iv_qr)).setImageBitmap(QRCode.createQRWhiteBgCode(this.url, (int) DeviceUtils.dpToPixel(this.context, 180.0f)));
        ((TextView) _$_findCachedViewById(R.id.tv_save_pic)).setOnClickListener(new IdentifyCardView$initView$1(this));
    }

    protected int getMaxWidth() {
        int i = this.popupInfo.maxWidth;
        return i == 0 ? XPopupUtils.getWindowWidth(getContext()) : i;
    }
}
