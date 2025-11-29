package com.seven.movie.dialog.view;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.core.app.NotificationCompat;
import androidx.core.content.ContextCompat;
import com.lxj.xpopup.core.CenterPopupView;
import com.lxj.xpopup.util.XPopupUtils;
import com.seven.movie.commonservice.cache.entity.ISessionUser;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.dialog.service.OnUpdateListener;
import com.seven.movie.dialog.R;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref.ObjectRef;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u0002\n\u0002\b\u0010\u0018\u00002\u00020\u0001BC\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0002\u0010\rBU\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\u000f\u001a\u00020\u0005\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0002\u0010\u0010B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0011J\b\u0010\u001d\u001a\u00020\u0013H\u0014J\b\u0010\u001e\u001a\u00020\u0013H\u0014J\b\u0010\u001f\u001a\u00020 H\u0014J\b\u0010!\u001a\u00020 H\u0002J\u000e\u0010\"\u001a\u00020 2\u0006\u0010#\u001a\u00020\u0013J\b\u0010$\u001a\u00020 H\u0002J\u000e\u0010%\u001a\u00020 2\u0006\u0010&\u001a\u00020\u0005J\u0010\u0010'\u001a\u00020 2\u0006\u0010(\u001a\u00020\u0005H\u0002J\u0010\u0010)\u001a\u00020 2\u0006\u0010(\u001a\u00020\u0005H\u0002J\u000e\u0010*\u001a\u00020 2\u0006\u0010+\u001a\u00020\u0013J\u0010\u0010,\u001a\u00020 2\u0006\u0010(\u001a\u00020\u0005H\u0002J\u0010\u0010-\u001a\u00020 2\u0006\u0010(\u001a\u00020\u0005H\u0002J\u0010\u0010.\u001a\u00020 2\u0006\u0010&\u001a\u00020\u0005H\u0002J\u0010\u0010/\u001a\u00020 2\u0006\u0010&\u001a\u00020\u0005H\u0002R\u000e\u0010\u0012\u001a\u00020\u0013XD¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0013XD¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0013XD¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0007X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0013XD¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\u0007X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u000e\u0010\u000f\u001a\u00020\u0005X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u0007X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\t\u001a\u0004\u0018\u00010\u0007X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0018\"\u0004\b\u001c\u0010\u001a¨\u00060"}, d2 = {"Lcom/seven/movie/dialog/view/UpgradeView;", "Lcom/lxj/xpopup/core/CenterPopupView;", "context", "Landroid/content/Context;", "isUpdateQ", "", "link", "", "h5DownUrl", "version", "updateInfo", "updateListener", "Lcom/seven/movie/commonservice/dialog/service/OnUpdateListener;", "(Landroid/content/Context;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/seven/movie/commonservice/dialog/service/OnUpdateListener;)V", "downloadUrl", "showRegister", "(Landroid/content/Context;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLcom/seven/movie/commonservice/dialog/service/OnUpdateListener;)V", "(Landroid/content/Context;)V", "downloadBefore", "", "downloadComplete", "downloadError", "downloading", "getLink", "()Ljava/lang/String;", "setLink", "(Ljava/lang/String;)V", "getVersion", "setVersion", "getImplLayoutId", "getMaxWidth", "init", "", "initView", "setProgress", "progressNum", "setUpdataInfo", "showCloseBtn", "show", "showDownLoadComplete", "isForceUpdate", "showDownLoadError", "showDownlaodStatus", "status", "showDownloadBefore", "showDownloading", "showProgress", "showUpdateBtn", "module_dialog_hlwRelease"}, k = 1, mv = {1, 4, 0})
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
        view = findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), view);
        return view;
    }

    public UpgradeView(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super(context);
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

    protected int getImplLayoutId() {
        return R.layout.m_upgrade;
    }

    public UpgradeView(@NotNull Context context, boolean z, @NotNull String str, @Nullable String str2, @NotNull String str3, @Nullable String str4, @NotNull OnUpdateListener onUpdateListener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "link");
        Intrinsics.checkNotNullParameter(str3, "version");
        Intrinsics.checkNotNullParameter(onUpdateListener, "updateListener");
        this(context);
        this.isUpdateQ = z;
        this.link = str;
        this.version = str3;
        this.updateInfo = str4;
        this.updateListener = onUpdateListener;
        this.h5DownUrl = str2;
    }

    public UpgradeView(@NotNull Context context, boolean z, @NotNull String str, @Nullable String str2, @NotNull String str3, @Nullable String str4, @Nullable String str5, boolean z2, @NotNull OnUpdateListener onUpdateListener) {
        Context context2 = context;
        Intrinsics.checkNotNullParameter(context, "context");
        String str6 = str;
        Intrinsics.checkNotNullParameter(str, "link");
        String str7 = str3;
        Intrinsics.checkNotNullParameter(str3, "version");
        OnUpdateListener onUpdateListener2 = onUpdateListener;
        Intrinsics.checkNotNullParameter(onUpdateListener2, "updateListener");
        this(context2, z, str6, str2, str7, str4, onUpdateListener2);
        this.showRegister = z2;
        this.downloadUrl = str5;
    }

    protected void init() {
        super.init();
        initView();
    }

    private final void initView() {
        ((TextView) _$_findCachedViewById(R.id.tvVersion)).setTextColor(ContextCompat.getColor(getContext(), R.color.theme));
        ProgressBar progressBar = (ProgressBar) _$_findCachedViewById(R.id.progress);
        Intrinsics.checkNotNullExpressionValue(progressBar, NotificationCompat.CATEGORY_PROGRESS);
        progressBar.setProgressDrawable(ContextCompat.getDrawable(getContext(), R.drawable.progress_bar_bg_new));
        ((TextView) _$_findCachedViewById(R.id.tvNetworkLink)).setTextColor(ContextCompat.getColor(getContext(), R.color.theme));
        ((LinearLayout) _$_findCachedViewById(R.id.llBg)).setBackgroundResource(R.mipmap.pop_update_bg);
        ((TextView) _$_findCachedViewById(R.id.tvUpdataQ)).setBackgroundResource(R.drawable.btn_update_pressed_new);
        TextView textView = (TextView) _$_findCachedViewById(R.id.tvVersion);
        Intrinsics.checkNotNullExpressionValue(textView, "tvVersion");
        textView.setText(this.version);
        showDownloadBefore(this.isUpdateQ);
        setUpdataInfo();
        textView = (TextView) _$_findCachedViewById(R.id.tvUpdataQ);
        Intrinsics.checkNotNullExpressionValue(textView, "tvUpdataQ");
        textView.setText("立即更新");
        ((ImageView) _$_findCachedViewById(R.id.ivClose)).setOnClickListener(new UpgradeView$initView$1(this));
        ISessionUser iSessionUser = SessionManager.getDefault();
        Intrinsics.checkNotNullExpressionValue(iSessionUser, "MMKVSessionManager.getDefault()");
        int i = (iSessionUser.isLogin() || !this.showRegister) ? 8 : 0;
        TextView textView2 = (TextView) _$_findCachedViewById(R.id.tvRegister);
        Intrinsics.checkNotNullExpressionValue(textView2, "tvRegister");
        textView2.setVisibility(i);
        textView2 = (TextView) _$_findCachedViewById(R.id.tvTips);
        Intrinsics.checkNotNullExpressionValue(textView2, "tvTips");
        textView2.setVisibility(i);
        textView2 = (TextView) _$_findCachedViewById(R.id.tvIdentifyCard);
        Intrinsics.checkNotNullExpressionValue(textView2, "tvIdentifyCard");
        textView2.setVisibility(i);
        ((TextView) _$_findCachedViewById(R.id.tvRegister)).setOnClickListener(new UpgradeView$initView$2(this));
        ((TextView) _$_findCachedViewById(R.id.tvIdentifyCard)).setOnClickListener(new UpgradeView$initView$3(this));
    }

    protected int getMaxWidth() {
        return XPopupUtils.getWindowWidth(getContext());
    }

    public final void setProgress(int i) {
        ProgressBar progressBar = (ProgressBar) _$_findCachedViewById(R.id.progress);
        Intrinsics.checkNotNullExpressionValue(progressBar, NotificationCompat.CATEGORY_PROGRESS);
        progressBar.setProgress(i);
        TextView textView = (TextView) _$_findCachedViewById(R.id.tvProgress);
        Intrinsics.checkNotNullExpressionValue(textView, "tvProgress");
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("下载中 ");
        stringBuilder.append(i);
        stringBuilder.append(37);
        textView.setText(stringBuilder.toString());
    }

    private final void showProgress(boolean z) {
        LinearLayout linearLayout = (LinearLayout) _$_findCachedViewById(R.id.llProgress);
        Intrinsics.checkNotNullExpressionValue(linearLayout, "llProgress");
        linearLayout.setVisibility(z ? false : true);
    }

    public final void showCloseBtn(boolean z) {
        ImageView imageView = (ImageView) _$_findCachedViewById(R.id.ivClose);
        Intrinsics.checkNotNullExpressionValue(imageView, "ivClose");
        int i = 0;
        imageView.setVisibility(z ? false : true);
        z = new ObjectRef();
        z.element = this.h5DownUrl;
        TextView textView = (TextView) _$_findCachedViewById(R.id.tvNetworkLink);
        String str = "tvNetworkLink";
        Intrinsics.checkNotNullExpressionValue(textView, str);
        textView.setText((String) z.element);
        textView = (TextView) _$_findCachedViewById(R.id.tvNetworkLink);
        Intrinsics.checkNotNullExpressionValue(textView, str);
        if (!this.showRegister) {
            i = 8;
        }
        textView.setVisibility(i);
        ((TextView) _$_findCachedViewById(R.id.tvNetworkLink)).setOnClickListener(new UpgradeView$showCloseBtn$1(this, z));
    }

    private final void showUpdateBtn(boolean z) {
        LinearLayout linearLayout = (LinearLayout) _$_findCachedViewById(R.id.llUpdate);
        Intrinsics.checkNotNullExpressionValue(linearLayout, "llUpdate");
        linearLayout.setVisibility(z ? false : true);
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
        showCloseBtn(z ^ true);
        TextView textView = (TextView) _$_findCachedViewById(R.id.tvUpdataQ);
        Intrinsics.checkNotNullExpressionValue(textView, "tvUpdataQ");
        textView.setText("立即更新");
        ((TextView) _$_findCachedViewById(R.id.tvUpdataQ)).setOnClickListener(new UpgradeView$showDownloadBefore$1(this));
    }

    private final void showDownloading(boolean z) {
        showUpdateBtn(false);
        showProgress(true);
    }

    private final void showDownLoadComplete(boolean z) {
        showUpdateBtn(true);
        showProgress(false);
        TextView textView = (TextView) _$_findCachedViewById(R.id.tvUpdataQ);
        Intrinsics.checkNotNullExpressionValue(textView, "tvUpdataQ");
        textView.setText("立即安装");
        ((TextView) _$_findCachedViewById(R.id.tvUpdataQ)).setOnClickListener(new UpgradeView$showDownLoadComplete$1(this));
    }

    private final void showDownLoadError(boolean z) {
        showDownloadBefore(z);
        TextView textView = (TextView) _$_findCachedViewById(R.id.tvUpdataQ);
        Intrinsics.checkNotNullExpressionValue(textView, "tvUpdataQ");
        textView.setText("点击重试");
    }
}
