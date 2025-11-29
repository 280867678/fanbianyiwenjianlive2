package com.seven.movie.dialog.view;

import android.app.Activity;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.jess.arms.utils.DeviceUtils;
import com.lxj.xpopup.core.CenterPopupView;
import com.lxj.xpopup.util.XPopupUtils;
import com.seven.movie.commonres.utils.BitmapUtil;
import com.seven.movie.commonres.utils.LayoutToBitmapUtils;
import com.seven.movie.commonres.utils.QRCode;
import com.seven.movie.commonservice.cache.entity.SessionBrand;
import com.seven.movie.commonservice.cache.entity.SessionUser;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.dialog.C4417R;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0017\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J\b\u0010\u000f\u001a\u00020\u0010H\u0014J\b\u0010\u0011\u001a\u00020\u0010H\u0014J\b\u0010\u0012\u001a\u00020\u0013H\u0014J\u0006\u0010\u0014\u001a\u00020\u0013R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u0007R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0015"}, m104d2 = {"Lcom/seven/movie/dialog/view/IdentifyCardView;", "Lcom/lxj/xpopup/core/CenterPopupView;", "context", "Landroid/app/Activity;", "url", "", "(Landroid/app/Activity;Ljava/lang/String;)V", "(Landroid/app/Activity;)V", "getContext", "()Landroid/app/Activity;", "setContext", "getUrl", "()Ljava/lang/String;", "setUrl", "(Ljava/lang/String;)V", "getImplLayoutId", "", "getMaxWidth", "init", "", "initView", "module_dialog_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes11.dex */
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
        View findViewById = findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IdentifyCardView(@NotNull Activity context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Nullable
    public final String getUrl() {
        return this.url;
    }

    public final void setUrl(@Nullable String str) {
        this.url = str;
    }

    @Override // android.view.View
    @Nullable
    public final Activity getContext() {
        return this.context;
    }

    public final void setContext(@Nullable Activity activity) {
        this.context = activity;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IdentifyCardView(@NotNull Activity context, @NotNull String url) {
        this(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        this.url = url;
        this.context = context;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return C4417R.C4424layout.m_identify_card_view;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.BasePopupView
    public void init() {
        super.init();
        initView();
    }

    public final void initView() {
        SessionManager sessionManager = SessionManager.getDefault();
        Intrinsics.checkNotNullExpressionValue(sessionManager, "MMKVSessionManager.getDefault()");
        SessionUser sessionUser = sessionManager.getSessionUser();
        SessionManager sessionManager2 = SessionManager.getDefault();
        Intrinsics.checkNotNullExpressionValue(sessionManager2, "MMKVSessionManager.getDefault()");
        SessionBrand sessionBrand = sessionManager2.getSessionBrand();
        TextView tv_title = (TextView) _$_findCachedViewById(C4417R.C4422id.tv_title);
        Intrinsics.checkNotNullExpressionValue(tv_title, "tv_title");
        String str = null;
        tv_title.setText(Intrinsics.stringPlus(sessionBrand != null ? sessionBrand.getName() : null, "身份卡"));
        TextView tv_invitation_code = (TextView) _$_findCachedViewById(C4417R.C4422id.tv_invitation_code);
        Intrinsics.checkNotNullExpressionValue(tv_invitation_code, "tv_invitation_code");
        StringBuilder sb = new StringBuilder();
        sb.append("邀请码：");
        if (sessionUser != null) {
            str = sessionUser.getInvitationCode();
        }
        sb.append(str);
        tv_invitation_code.setText(sb.toString());
        TextView tv_websize = (TextView) _$_findCachedViewById(C4417R.C4422id.tv_websize);
        Intrinsics.checkNotNullExpressionValue(tv_websize, "tv_websize");
        StringBuilder sb2 = new StringBuilder();
        sb2.append("官网：");
        Intrinsics.checkNotNull(sessionBrand);
        sb2.append(sessionBrand.getH5Url());
        tv_websize.setText(sb2.toString());
        ((ImageView) _$_findCachedViewById(C4417R.C4422id.iv_qr)).setImageBitmap(QRCode.createQRWhiteBgCode(this.url, (int) DeviceUtils.dpToPixel(this.context, 180.0f)));
        ((TextView) _$_findCachedViewById(C4417R.C4422id.tv_save_pic)).setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.dialog.view.IdentifyCardView$initView$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Activity context = IdentifyCardView.this.getContext();
                LayoutToBitmapUtils layoutToBitmapUtils = LayoutToBitmapUtils.INSTANCE;
                LinearLayout ll_layout = (LinearLayout) IdentifyCardView.this._$_findCachedViewById(C4417R.C4422id.ll_layout);
                Intrinsics.checkNotNullExpressionValue(ll_layout, "ll_layout");
                BitmapUtil.save2Album(context, layoutToBitmapUtils.getViewBitmap(ll_layout));
                IdentifyCardView.this.dismiss();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public int getMaxWidth() {
        int i = this.popupInfo.maxWidth;
        return i == 0 ? XPopupUtils.getWindowWidth(getContext()) : i;
    }
}
