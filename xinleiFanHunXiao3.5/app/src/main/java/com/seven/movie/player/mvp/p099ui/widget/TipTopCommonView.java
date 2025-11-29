package com.seven.movie.player.mvp.p099ui.widget;

import android.content.Context;
import android.os.Handler;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.common.use.util.RandomUtils;
import com.jess.arms.utils.ArmsUtils;
import com.seven.movie.player.C5255R;
import com.seven.movie.player.mvp.p099ui.widget.listener.IChangeUserLine;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0010\u0018\u0000 32\u00020\u0001:\u00013B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007B\u0017\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u0006\u0010!\u001a\u00020\"J\u0006\u0010#\u001a\u00020$J\u0006\u0010%\u001a\u00020$J\u0006\u0010&\u001a\u00020$J\u0006\u0010'\u001a\u00020$J\u0006\u0010(\u001a\u00020$J\u0006\u0010)\u001a\u00020$J\u000e\u0010*\u001a\u00020\"2\u0006\u0010+\u001a\u00020$J\b\u0010,\u001a\u00020\"H\u0002J\u000e\u0010-\u001a\u00020\"2\u0006\u0010\b\u001a\u00020\tJ\b\u0010.\u001a\u00020\"H\u0002J\b\u0010/\u001a\u00020\"H\u0002J\b\u00100\u001a\u00020\"H\u0002J\u000e\u00101\u001a\u00020\"2\u0006\u0010\u000b\u001a\u00020\fJ\b\u00102\u001a\u00020\"H\u0002R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001b\u001a\u00020\u001cX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 ¨\u00064"}, m104d2 = {"Lcom/seven/movie/player/mvp/ui/widget/TipTopCommonView;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "commonType", "", "(Landroid/content/Context;I)V", "changeUserLine", "Lcom/seven/movie/player/mvp/ui/widget/listener/IChangeUserLine;", "getChangeUserLine", "()Lcom/seven/movie/player/mvp/ui/widget/listener/IChangeUserLine;", "setChangeUserLine", "(Lcom/seven/movie/player/mvp/ui/widget/listener/IChangeUserLine;)V", "getCommonType", "()I", "setCommonType", "(I)V", "tvTipTopCommon", "Landroid/widget/TextView;", "getTvTipTopCommon", "()Landroid/widget/TextView;", "setTvTipTopCommon", "(Landroid/widget/TextView;)V", "viewHandler", "Landroid/os/Handler;", "getViewHandler", "()Landroid/os/Handler;", "setViewHandler", "(Landroid/os/Handler;)V", "initView", "", "providerCdnChangeSuccess", "", "providerIPFSChangeSuccess", "providerNormalUserChangeSuccess", "providerNormalUserLoading", "providerVipUserChangeSuccess", "providerVipUserLoading", "setTip", "msg", "showCdn", "showCommonType", "showIpfs", "showNormalUser", "showSVipUser", "showTip", "showVipUser", "Companion", "module_player_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.player.mvp.ui.widget.TipTopCommonView */
/* loaded from: classes3.dex */
public final class TipTopCommonView extends FrameLayout {
    public static final Companion Companion = new Companion(null);
    public static final int TYPE_USER_CDN = 4;
    public static final int TYPE_USER_IPFS = 3;
    public static final int TYPE_USER_NORMAL = 0;
    public static final int TYPE_USER_SVIP = 2;
    public static final int TYPE_USER_VIP = 1;
    private HashMap _$_findViewCache;
    @Nullable
    private IChangeUserLine changeUserLine;
    private int commonType;
    @Nullable
    private TextView tvTipTopCommon;
    @NotNull
    private Handler viewHandler = new Handler();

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

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, m104d2 = {"Lcom/seven/movie/player/mvp/ui/widget/TipTopCommonView$Companion;", "", "()V", "TYPE_USER_CDN", "", "TYPE_USER_IPFS", "TYPE_USER_NORMAL", "TYPE_USER_SVIP", "TYPE_USER_VIP", "module_player_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
    /* renamed from: com.seven.movie.player.mvp.ui.widget.TipTopCommonView$Companion */
    /* loaded from: classes3.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Nullable
    public final TextView getTvTipTopCommon() {
        return this.tvTipTopCommon;
    }

    public final void setTvTipTopCommon(@Nullable TextView textView) {
        this.tvTipTopCommon = textView;
    }

    public final int getCommonType() {
        return this.commonType;
    }

    public final void setCommonType(int i) {
        this.commonType = i;
    }

    @NotNull
    public final Handler getViewHandler() {
        return this.viewHandler;
    }

    public final void setViewHandler(@NotNull Handler handler) {
        Intrinsics.checkNotNullParameter(handler, "<set-?>");
        this.viewHandler = handler;
    }

    @Nullable
    public final IChangeUserLine getChangeUserLine() {
        return this.changeUserLine;
    }

    public final void setChangeUserLine(@Nullable IChangeUserLine iChangeUserLine) {
        this.changeUserLine = iChangeUserLine;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TipTopCommonView(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        initView();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TipTopCommonView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        initView();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TipTopCommonView(@NotNull Context context, int i) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.commonType = i;
        initView();
    }

    public final void initView() {
        if (this.commonType != 2) {
            LayoutInflater.from(getContext()).inflate(C5255R.C5262layout.view_tip_top_common, (ViewGroup) this, true);
        } else {
            LayoutInflater.from(getContext()).inflate(C5255R.C5262layout.view_tip_change_svip_line, (ViewGroup) this, true);
        }
        this.tvTipTopCommon = (TextView) findViewById(C5255R.C5260id.tvTipTopCommon);
    }

    public final void showTip(@NotNull IChangeUserLine changeUserLine) {
        Intrinsics.checkNotNullParameter(changeUserLine, "changeUserLine");
        this.changeUserLine = changeUserLine;
        showCommonType(this.commonType);
    }

    public final void setTip(@NotNull CharSequence msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        TextView textView = this.tvTipTopCommon;
        if (textView != null) {
            textView.setText(msg);
        }
    }

    public final void showCommonType(int i) {
        if (i == 0) {
            showNormalUser();
        } else if (i == 1) {
            showVipUser();
        } else if (i == 2) {
            showSVipUser();
        } else if (i == 3) {
            showIpfs();
        } else if (i == 4) {
            showCdn();
        }
    }

    private final void showNormalUser() {
        TextView textView = this.tvTipTopCommon;
        if (textView != null) {
            textView.setText(providerNormalUserLoading());
        }
        IChangeUserLine iChangeUserLine = this.changeUserLine;
        if (iChangeUserLine != null) {
            iChangeUserLine.loadUserLine();
        }
        this.viewHandler.postDelayed(new Runnable() { // from class: com.seven.movie.player.mvp.ui.widget.TipTopCommonView$showNormalUser$1
            @Override // java.lang.Runnable
            public final void run() {
                TextView tvTipTopCommon = TipTopCommonView.this.getTvTipTopCommon();
                if (tvTipTopCommon != null) {
                    tvTipTopCommon.setText(TipTopCommonView.this.providerNormalUserChangeSuccess());
                }
                TipTopCommonView.this.getViewHandler().postDelayed(new Runnable() { // from class: com.seven.movie.player.mvp.ui.widget.TipTopCommonView$showNormalUser$1.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        TipTopCommonView.this.setVisibility(8);
                    }
                }, 1000L);
                TipTopCommonView.this.getViewHandler().postDelayed(new Runnable() { // from class: com.seven.movie.player.mvp.ui.widget.TipTopCommonView$showNormalUser$1.2
                    @Override // java.lang.Runnable
                    public final void run() {
                        IChangeUserLine changeUserLine = TipTopCommonView.this.getChangeUserLine();
                        if (changeUserLine != null) {
                            changeUserLine.useUserLine();
                        }
                    }
                }, RandomUtils.nextInt(2, 5) * 1000);
            }
        }, 1300L);
    }

    private final void showVipUser() {
        TextView textView = this.tvTipTopCommon;
        if (textView != null) {
            textView.setText(providerVipUserLoading());
        }
        IChangeUserLine iChangeUserLine = this.changeUserLine;
        if (iChangeUserLine != null) {
            iChangeUserLine.loadUserLine();
        }
        this.viewHandler.postDelayed(new Runnable() { // from class: com.seven.movie.player.mvp.ui.widget.TipTopCommonView$showVipUser$1
            @Override // java.lang.Runnable
            public final void run() {
                TextView tvTipTopCommon = TipTopCommonView.this.getTvTipTopCommon();
                if (tvTipTopCommon != null) {
                    tvTipTopCommon.setText(TipTopCommonView.this.providerVipUserChangeSuccess());
                }
                TipTopCommonView.this.getViewHandler().postDelayed(new Runnable() { // from class: com.seven.movie.player.mvp.ui.widget.TipTopCommonView$showVipUser$1.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        TipTopCommonView.this.setVisibility(8);
                    }
                }, 1000L);
                TipTopCommonView.this.getViewHandler().postDelayed(new Runnable() { // from class: com.seven.movie.player.mvp.ui.widget.TipTopCommonView$showVipUser$1.2
                    @Override // java.lang.Runnable
                    public final void run() {
                        IChangeUserLine changeUserLine = TipTopCommonView.this.getChangeUserLine();
                        if (changeUserLine != null) {
                            changeUserLine.useUserLine();
                        }
                    }
                }, RandomUtils.nextInt(1, 3) * 1000);
            }
        }, 1300L);
    }

    private final void showSVipUser() {
        TextView textView = this.tvTipTopCommon;
        if (textView != null) {
            textView.setText("正在切换SVIP高速线路…");
        }
        IChangeUserLine iChangeUserLine = this.changeUserLine;
        if (iChangeUserLine != null) {
            iChangeUserLine.loadUserLine();
        }
        this.viewHandler.postDelayed(new Runnable() { // from class: com.seven.movie.player.mvp.ui.widget.TipTopCommonView$showSVipUser$1
            @Override // java.lang.Runnable
            public final void run() {
                TextView tvTipTopCommon = TipTopCommonView.this.getTvTipTopCommon();
                if (tvTipTopCommon != null) {
                    tvTipTopCommon.setText("SVIP高速线路切换成功");
                }
                TipTopCommonView.this.getViewHandler().postDelayed(new Runnable() { // from class: com.seven.movie.player.mvp.ui.widget.TipTopCommonView$showSVipUser$1.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        TipTopCommonView.this.setVisibility(8);
                    }
                }, 1000L);
                TipTopCommonView.this.getViewHandler().postDelayed(new Runnable() { // from class: com.seven.movie.player.mvp.ui.widget.TipTopCommonView$showSVipUser$1.2
                    @Override // java.lang.Runnable
                    public final void run() {
                        IChangeUserLine changeUserLine = TipTopCommonView.this.getChangeUserLine();
                        if (changeUserLine != null) {
                            changeUserLine.useUserLine();
                        }
                    }
                }, RandomUtils.nextInt(0, 1) * 1000);
            }
        }, 1300L);
    }

    private final void showCdn() {
        TextView textView = this.tvTipTopCommon;
        if (textView != null) {
            textView.setText("正在切换线路一高速线路…");
        }
        IChangeUserLine iChangeUserLine = this.changeUserLine;
        if (iChangeUserLine != null) {
            iChangeUserLine.loadUserLine();
        }
        this.viewHandler.postDelayed(new Runnable() { // from class: com.seven.movie.player.mvp.ui.widget.TipTopCommonView$showCdn$1
            @Override // java.lang.Runnable
            public final void run() {
                TextView tvTipTopCommon = TipTopCommonView.this.getTvTipTopCommon();
                if (tvTipTopCommon != null) {
                    tvTipTopCommon.setText("线路一高速线路切换成功");
                }
                TipTopCommonView.this.getViewHandler().postDelayed(new Runnable() { // from class: com.seven.movie.player.mvp.ui.widget.TipTopCommonView$showCdn$1.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        TipTopCommonView.this.setVisibility(8);
                    }
                }, 1000L);
                TipTopCommonView.this.getViewHandler().postDelayed(new Runnable() { // from class: com.seven.movie.player.mvp.ui.widget.TipTopCommonView$showCdn$1.2
                    @Override // java.lang.Runnable
                    public final void run() {
                        IChangeUserLine changeUserLine = TipTopCommonView.this.getChangeUserLine();
                        if (changeUserLine != null) {
                            changeUserLine.useUserLine();
                        }
                    }
                }, RandomUtils.nextInt(0, 1) * 1000);
            }
        }, 1300L);
    }

    private final void showIpfs() {
        TextView textView = this.tvTipTopCommon;
        if (textView != null) {
            textView.setText("正在切换线路二高速线路…");
        }
        IChangeUserLine iChangeUserLine = this.changeUserLine;
        if (iChangeUserLine != null) {
            iChangeUserLine.loadUserLine();
        }
        this.viewHandler.postDelayed(new Runnable() { // from class: com.seven.movie.player.mvp.ui.widget.TipTopCommonView$showIpfs$1
            @Override // java.lang.Runnable
            public final void run() {
                TextView tvTipTopCommon = TipTopCommonView.this.getTvTipTopCommon();
                if (tvTipTopCommon != null) {
                    tvTipTopCommon.setText("线路二高速线路切换成功");
                }
                TipTopCommonView.this.getViewHandler().postDelayed(new Runnable() { // from class: com.seven.movie.player.mvp.ui.widget.TipTopCommonView$showIpfs$1.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        TipTopCommonView.this.setVisibility(8);
                    }
                }, 1000L);
                TipTopCommonView.this.getViewHandler().postDelayed(new Runnable() { // from class: com.seven.movie.player.mvp.ui.widget.TipTopCommonView$showIpfs$1.2
                    @Override // java.lang.Runnable
                    public final void run() {
                        IChangeUserLine changeUserLine = TipTopCommonView.this.getChangeUserLine();
                        if (changeUserLine != null) {
                            changeUserLine.useUserLine();
                        }
                    }
                }, RandomUtils.nextInt(0, 1) * 1000);
            }
        }, 1300L);
    }

    @NotNull
    public final CharSequence providerNormalUserLoading() {
        SpannableString spannableString = new SpannableString("正在切换到普通线路...");
        spannableString.setSpan(new ForegroundColorSpan(ArmsUtils.getColor(getContext(), C5255R.C5258color.color_theme2)), 5, 9, 34);
        spannableString.setSpan(new StyleSpan(1), 5, 9, 33);
        return spannableString;
    }

    @NotNull
    public final CharSequence providerNormalUserChangeSuccess() {
        SpannableString spannableString = new SpannableString("普通线路切换成功");
        spannableString.setSpan(new ForegroundColorSpan(ArmsUtils.getColor(getContext(), C5255R.C5258color.color_theme2)), 0, 4, 34);
        spannableString.setSpan(new StyleSpan(1), 0, 4, 33);
        return spannableString;
    }

    @NotNull
    public final CharSequence providerVipUserLoading() {
        SpannableString spannableString = new SpannableString("正在切换到VIP线路...");
        spannableString.setSpan(new ForegroundColorSpan(ArmsUtils.getColor(getContext(), C5255R.C5258color.color_theme2)), 5, 10, 34);
        spannableString.setSpan(new StyleSpan(1), 5, 10, 33);
        return spannableString;
    }

    @NotNull
    public final CharSequence providerVipUserChangeSuccess() {
        SpannableString spannableString = new SpannableString("VIP线路切换成功");
        spannableString.setSpan(new ForegroundColorSpan(ArmsUtils.getColor(getContext(), C5255R.C5258color.color_theme2)), 0, 5, 34);
        spannableString.setSpan(new StyleSpan(1), 0, 5, 33);
        return spannableString;
    }

    @NotNull
    public final CharSequence providerCdnChangeSuccess() {
        SpannableString spannableString = new SpannableString("线路一线路切换成功");
        spannableString.setSpan(new ForegroundColorSpan(ArmsUtils.getColor(getContext(), C5255R.C5258color.color_theme2)), 0, 5, 34);
        spannableString.setSpan(new StyleSpan(1), 0, 5, 33);
        return spannableString;
    }

    @NotNull
    public final CharSequence providerIPFSChangeSuccess() {
        SpannableString spannableString = new SpannableString("线路二线路切换成功");
        spannableString.setSpan(new ForegroundColorSpan(ArmsUtils.getColor(getContext(), C5255R.C5258color.color_theme2)), 0, 5, 34);
        spannableString.setSpan(new StyleSpan(1), 0, 5, 33);
        return spannableString;
    }
}
