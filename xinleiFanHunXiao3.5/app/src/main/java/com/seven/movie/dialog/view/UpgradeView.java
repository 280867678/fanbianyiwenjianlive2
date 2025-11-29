package com.seven.movie.dialog.view;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.jess.arms.integration.AppManager;
import com.lxj.xpopup.core.CenterPopupView;
import com.lxj.xpopup.util.XPopupUtils;
import com.seven.movie.commonres.utils.BitmapUtil;
import com.seven.movie.commonres.utils.LayoutToBitmapUtils;
import com.seven.movie.commonres.utils.WebViewUtils;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.dialog.service.OnUpdateListener;
import com.seven.movie.dialog.C4417R;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u0002\n\u0002\b\u0010\u0018\u00002\u00020\u0001BC\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0002\u0010\rBU\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\u000f\u001a\u00020\u0005\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0002\u0010\u0010B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0011J\b\u0010\u001d\u001a\u00020\u0013H\u0014J\b\u0010\u001e\u001a\u00020\u0013H\u0014J\b\u0010\u001f\u001a\u00020 H\u0014J\b\u0010!\u001a\u00020 H\u0002J\u000e\u0010\"\u001a\u00020 2\u0006\u0010#\u001a\u00020\u0013J\b\u0010$\u001a\u00020 H\u0002J\u000e\u0010%\u001a\u00020 2\u0006\u0010&\u001a\u00020\u0005J\u0010\u0010'\u001a\u00020 2\u0006\u0010(\u001a\u00020\u0005H\u0002J\u0010\u0010)\u001a\u00020 2\u0006\u0010(\u001a\u00020\u0005H\u0002J\u000e\u0010*\u001a\u00020 2\u0006\u0010+\u001a\u00020\u0013J\u0010\u0010,\u001a\u00020 2\u0006\u0010(\u001a\u00020\u0005H\u0002J\u0010\u0010-\u001a\u00020 2\u0006\u0010(\u001a\u00020\u0005H\u0002J\u0010\u0010.\u001a\u00020 2\u0006\u0010&\u001a\u00020\u0005H\u0002J\u0010\u0010/\u001a\u00020 2\u0006\u0010&\u001a\u00020\u0005H\u0002R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0013X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0013X\u0082D¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0013X\u0082D¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u000e\u0010\u000f\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\t\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0018\"\u0004\b\u001c\u0010\u001a¨\u00060"}, m104d2 = {"Lcom/seven/movie/dialog/view/UpgradeView;", "Lcom/lxj/xpopup/core/CenterPopupView;", "context", "Landroid/content/Context;", "isUpdateQ", "", "link", "", "h5DownUrl", "version", "updateInfo", "updateListener", "Lcom/seven/movie/commonservice/dialog/service/OnUpdateListener;", "(Landroid/content/Context;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/seven/movie/commonservice/dialog/service/OnUpdateListener;)V", "downloadUrl", "showRegister", "(Landroid/content/Context;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLcom/seven/movie/commonservice/dialog/service/OnUpdateListener;)V", "(Landroid/content/Context;)V", "downloadBefore", "", "downloadComplete", "downloadError", "downloading", "getLink", "()Ljava/lang/String;", "setLink", "(Ljava/lang/String;)V", "getVersion", "setVersion", "getImplLayoutId", "getMaxWidth", "init", "", "initView", "setProgress", "progressNum", "setUpdataInfo", "showCloseBtn", "show", "showDownLoadComplete", "isForceUpdate", "showDownLoadError", "showDownlaodStatus", "status", "showDownloadBefore", "showDownloading", "showProgress", "showUpdateBtn", "module_dialog_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes11.dex */
public final class UpgradeView extends CenterPopupView {
    private HashMap _$_findViewCache;
    private final int downloadBefore;
    private final int downloadComplete;
    private final int downloadError;
    private String downloadUrl;
    private final int downloading;
    private String h5DownUrl;
    private boolean isUpdateQ;
    @Nullable
    private String link;
    private boolean showRegister;
    private String updateInfo;
    private OnUpdateListener updateListener;
    @Nullable
    private String version;

    private final void setUpdataInfo() {
    }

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
    public UpgradeView(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.downloadBefore = 1;
        this.downloading = 2;
        this.downloadComplete = 3;
        this.downloadError = 4;
        this.showRegister = true;
    }

    @Nullable
    public final String getLink() {
        return this.link;
    }

    public final void setLink(@Nullable String str) {
        this.link = str;
    }

    @Nullable
    public final String getVersion() {
        return this.version;
    }

    public final void setVersion(@Nullable String str) {
        this.version = str;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return C4417R.C4424layout.m_upgrade;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public UpgradeView(@NotNull Context context, boolean z, @NotNull String link, @Nullable String str, @NotNull String version, @Nullable String str2, @NotNull OnUpdateListener updateListener) {
        this(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(link, "link");
        Intrinsics.checkNotNullParameter(version, "version");
        Intrinsics.checkNotNullParameter(updateListener, "updateListener");
        this.isUpdateQ = z;
        this.link = link;
        this.version = version;
        this.updateInfo = str2;
        this.updateListener = updateListener;
        this.h5DownUrl = str;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public UpgradeView(@NotNull Context context, boolean z, @NotNull String link, @Nullable String str, @NotNull String version, @Nullable String str2, @Nullable String str3, boolean z2, @NotNull OnUpdateListener updateListener) {
        this(context, z, link, str, version, str2, updateListener);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(link, "link");
        Intrinsics.checkNotNullParameter(version, "version");
        Intrinsics.checkNotNullParameter(updateListener, "updateListener");
        this.showRegister = z2;
        this.downloadUrl = str3;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.BasePopupView
    public void init() {
        super.init();
        initView();
    }

    private final void initView() {
        ((TextView) _$_findCachedViewById(C4417R.C4422id.tvVersion)).setTextColor(ContextCompat.getColor(getContext(), C4417R.C4420color.theme));
        ProgressBar progress = (ProgressBar) _$_findCachedViewById(C4417R.C4422id.progress);
        Intrinsics.checkNotNullExpressionValue(progress, "progress");
        progress.setProgressDrawable(ContextCompat.getDrawable(getContext(), C4417R.C4421drawable.progress_bar_bg_new));
        ((TextView) _$_findCachedViewById(C4417R.C4422id.tvNetworkLink)).setTextColor(ContextCompat.getColor(getContext(), C4417R.C4420color.theme));
        ((LinearLayout) _$_findCachedViewById(C4417R.C4422id.llBg)).setBackgroundResource(C4417R.mipmap.pop_update_bg);
        ((TextView) _$_findCachedViewById(C4417R.C4422id.tvUpdataQ)).setBackgroundResource(C4417R.C4421drawable.btn_update_pressed_new);
        TextView tvVersion = (TextView) _$_findCachedViewById(C4417R.C4422id.tvVersion);
        Intrinsics.checkNotNullExpressionValue(tvVersion, "tvVersion");
        tvVersion.setText(this.version);
        showDownloadBefore(this.isUpdateQ);
        setUpdataInfo();
        TextView tvUpdataQ = (TextView) _$_findCachedViewById(C4417R.C4422id.tvUpdataQ);
        Intrinsics.checkNotNullExpressionValue(tvUpdataQ, "tvUpdataQ");
        tvUpdataQ.setText("立即更新");
        ((ImageView) _$_findCachedViewById(C4417R.C4422id.ivClose)).setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.dialog.view.UpgradeView$initView$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                OnUpdateListener onUpdateListener;
                onUpdateListener = UpgradeView.this.updateListener;
                if (onUpdateListener != null) {
                    onUpdateListener.onCloseDialogClick();
                }
                UpgradeView.this.dismiss();
            }
        });
        SessionManager sessionManager = SessionManager.getDefault();
        Intrinsics.checkNotNullExpressionValue(sessionManager, "MMKVSessionManager.getDefault()");
        int i = (sessionManager.isLogin() || !this.showRegister) ? 8 : 0;
        TextView tvRegister = (TextView) _$_findCachedViewById(C4417R.C4422id.tvRegister);
        Intrinsics.checkNotNullExpressionValue(tvRegister, "tvRegister");
        tvRegister.setVisibility(i);
        TextView tvTips = (TextView) _$_findCachedViewById(C4417R.C4422id.tvTips);
        Intrinsics.checkNotNullExpressionValue(tvTips, "tvTips");
        tvTips.setVisibility(i);
        TextView tvIdentifyCard = (TextView) _$_findCachedViewById(C4417R.C4422id.tvIdentifyCard);
        Intrinsics.checkNotNullExpressionValue(tvIdentifyCard, "tvIdentifyCard");
        tvIdentifyCard.setVisibility(i);
        ((TextView) _$_findCachedViewById(C4417R.C4422id.tvRegister)).setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.dialog.view.UpgradeView$initView$2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                OnUpdateListener onUpdateListener;
                UpgradeView.this.dismiss();
                onUpdateListener = UpgradeView.this.updateListener;
                if (onUpdateListener != null) {
                    onUpdateListener.onRegisterClick();
                }
            }
        });
        ((TextView) _$_findCachedViewById(C4417R.C4422id.tvIdentifyCard)).setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.dialog.view.UpgradeView$initView$3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AppManager appManager = AppManager.getAppManager();
                Intrinsics.checkNotNullExpressionValue(appManager, "AppManager.getAppManager()");
                Activity topActivity = appManager.getTopActivity();
                LayoutToBitmapUtils layoutToBitmapUtils = LayoutToBitmapUtils.INSTANCE;
                Context context = UpgradeView.this.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "context");
                BitmapUtil.save2Album(topActivity, layoutToBitmapUtils.identifyCardViewToBitmap(context));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public int getMaxWidth() {
        return XPopupUtils.getWindowWidth(getContext());
    }

    public final void setProgress(int i) {
        ProgressBar progress = (ProgressBar) _$_findCachedViewById(C4417R.C4422id.progress);
        Intrinsics.checkNotNullExpressionValue(progress, "progress");
        progress.setProgress(i);
        TextView tvProgress = (TextView) _$_findCachedViewById(C4417R.C4422id.tvProgress);
        Intrinsics.checkNotNullExpressionValue(tvProgress, "tvProgress");
        tvProgress.setText("下载中 " + i + '%');
    }

    private final void showProgress(boolean z) {
        LinearLayout llProgress = (LinearLayout) _$_findCachedViewById(C4417R.C4422id.llProgress);
        Intrinsics.checkNotNullExpressionValue(llProgress, "llProgress");
        llProgress.setVisibility(z ? 0 : 8);
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [T, java.lang.String] */
    public final void showCloseBtn(boolean z) {
        ImageView ivClose = (ImageView) _$_findCachedViewById(C4417R.C4422id.ivClose);
        Intrinsics.checkNotNullExpressionValue(ivClose, "ivClose");
        int i = 0;
        ivClose.setVisibility(z ? 0 : 8);
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = this.h5DownUrl;
        TextView tvNetworkLink = (TextView) _$_findCachedViewById(C4417R.C4422id.tvNetworkLink);
        Intrinsics.checkNotNullExpressionValue(tvNetworkLink, "tvNetworkLink");
        tvNetworkLink.setText((String) objectRef.element);
        TextView tvNetworkLink2 = (TextView) _$_findCachedViewById(C4417R.C4422id.tvNetworkLink);
        Intrinsics.checkNotNullExpressionValue(tvNetworkLink2, "tvNetworkLink");
        if (!this.showRegister) {
            i = 8;
        }
        tvNetworkLink2.setVisibility(i);
        ((TextView) _$_findCachedViewById(C4417R.C4422id.tvNetworkLink)).setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.dialog.view.UpgradeView$showCloseBtn$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WebViewUtils.startNoInvitationCodeWebViewActivity(UpgradeView.this.getContext(), (String) objectRef.element, "官网地址错误");
            }
        });
    }

    private final void showUpdateBtn(boolean z) {
        LinearLayout llUpdate = (LinearLayout) _$_findCachedViewById(C4417R.C4422id.llUpdate);
        Intrinsics.checkNotNullExpressionValue(llUpdate, "llUpdate");
        llUpdate.setVisibility(z ? 0 : 8);
    }

    public final void showDownlaodStatus(int i) {
        if (i == this.downloadBefore) {
            showDownloadBefore(this.isUpdateQ);
        } else if (i == this.downloading) {
            showDownloading(this.isUpdateQ);
        } else if (i == this.downloadComplete) {
            showDownLoadComplete(this.isUpdateQ);
        } else if (i == this.downloadError) {
            showDownLoadError(this.isUpdateQ);
        }
    }

    private final void showDownloadBefore(boolean z) {
        showUpdateBtn(true);
        showProgress(false);
        showCloseBtn(!z);
        TextView tvUpdataQ = (TextView) _$_findCachedViewById(C4417R.C4422id.tvUpdataQ);
        Intrinsics.checkNotNullExpressionValue(tvUpdataQ, "tvUpdataQ");
        tvUpdataQ.setText("立即更新");
        ((TextView) _$_findCachedViewById(C4417R.C4422id.tvUpdataQ)).setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.dialog.view.UpgradeView$showDownloadBefore$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                OnUpdateListener onUpdateListener;
                onUpdateListener = UpgradeView.this.updateListener;
                if (onUpdateListener != null) {
                    onUpdateListener.onUpdateDownloadClick();
                }
            }
        });
    }

    private final void showDownloading(boolean z) {
        showUpdateBtn(false);
        showProgress(true);
    }

    private final void showDownLoadComplete(boolean z) {
        showUpdateBtn(true);
        showProgress(false);
        TextView tvUpdataQ = (TextView) _$_findCachedViewById(C4417R.C4422id.tvUpdataQ);
        Intrinsics.checkNotNullExpressionValue(tvUpdataQ, "tvUpdataQ");
        tvUpdataQ.setText("立即安装");
        ((TextView) _$_findCachedViewById(C4417R.C4422id.tvUpdataQ)).setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.dialog.view.UpgradeView$showDownLoadComplete$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                OnUpdateListener onUpdateListener;
                onUpdateListener = UpgradeView.this.updateListener;
                if (onUpdateListener != null) {
                    onUpdateListener.onUpdateCompleteClick();
                }
            }
        });
    }

    private final void showDownLoadError(boolean z) {
        showDownloadBefore(z);
        TextView tvUpdataQ = (TextView) _$_findCachedViewById(C4417R.C4422id.tvUpdataQ);
        Intrinsics.checkNotNullExpressionValue(tvUpdataQ, "tvUpdataQ");
        tvUpdataQ.setText("点击重试");
    }
}
