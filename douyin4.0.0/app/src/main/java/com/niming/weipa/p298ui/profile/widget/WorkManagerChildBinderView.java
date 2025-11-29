package com.niming.weipa.p298ui.profile.widget;

import android.content.Context;
import android.text.TextUtils;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.alipay.sdk.util.C1708j;
import com.blankj.utilcode.util.FileUtils;
import com.blankj.utilcode.util.LogUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.chad.library.adapter.base.BaseBinderAdapter;
import com.chad.library.adapter.base.binder.QuickItemBinder;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.niming.framework.basedb.ConfigUtil;
import com.niming.framework.net.Result;
import com.niming.framework.p291a.JSONUtil;
import com.niming.framework.widget.dialog.AlertSheetDialogFragment3;
import com.niming.weipa.model.PostWork;
import com.niming.weipa.model.VideoDetails;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.model.WordManagerModel;
import com.niming.weipa.notice.AlterDialogFragment;
import com.niming.weipa.p292a.AbstractC5211a;
import com.niming.weipa.p294b.ImageLoaderUtils;
import com.niming.weipa.p296d.AbsHttpCallback;
import com.niming.weipa.p296d.HttpHelper2;
import com.niming.weipa.p297db.PostWorkUtil;
import com.niming.weipa.p298ui.focus_on.activity.VideoDetailActivity;
import com.niming.weipa.p298ui.record_video.activity.PlayVideoActivity;
import com.niming.weipa.p298ui.record_video.activity.PostVideoActivity;
import com.niming.weipa.utils.ActivityJumpUtil;
import com.niming.weipa.utils.C6540ab;
import com.niming.weipa.utils.TimeUtil;
import com.wechat.gogogo_0423.R;
import java.io.File;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;

/* compiled from: WorkManagerChildBinderView.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\u000e\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020\u0002J\u000e\u0010.\u001a\u00020,2\u0006\u0010-\u001a\u00020\u0002J\u0018\u0010/\u001a\u00020,2\u0006\u00100\u001a\u0002012\u0006\u0010-\u001a\u00020\u0002H\u0016J\u000e\u00102\u001a\u00020,2\u0006\u0010-\u001a\u00020\u0002J\b\u00103\u001a\u000204H\u0016J\u000e\u00105\u001a\u00020,2\u0006\u0010-\u001a\u00020\u0002J(\u00106\u001a\u00020,2\u0006\u00100\u001a\u0002012\u0006\u00107\u001a\u0002082\u0006\u0010-\u001a\u00020\u00022\u0006\u00109\u001a\u000204H\u0016J\u0016\u0010:\u001a\u00020,2\u0006\u0010;\u001a\u0002042\u0006\u0010-\u001a\u00020\u0002J\u000e\u0010<\u001a\u00020,2\u0006\u0010-\u001a\u00020\u0002J\u0018\u0010=\u001a\u00020,2\u0006\u0010>\u001a\u00020?2\u0006\u0010-\u001a\u00020\u0002H\u0002J\u000e\u0010@\u001a\u00020,2\u0006\u0010-\u001a\u00020\u0002R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u0005X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001a\u0010\r\u001a\u00020\u000eX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0013\u001a\u00020\u0014X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0019\u001a\u00020\u0014X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0016\"\u0004\b\u001b\u0010\u0018R\u001a\u0010\u001c\u001a\u00020\u0014X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0016\"\u0004\b\u001e\u0010\u0018R\u001a\u0010\u001f\u001a\u00020\u0014X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0016\"\u0004\b!\u0010\u0018R\u001a\u0010\"\u001a\u00020\u0014X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0016\"\u0004\b$\u0010\u0018R\u001a\u0010%\u001a\u00020\u0014X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u0016\"\u0004\b'\u0010\u0018R\u001a\u0010(\u001a\u00020\u0014X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u0016\"\u0004\b*\u0010\u0018¨\u0006A"}, m3940d2 = {"Lcom/niming/weipa/ui/profile/widget/WorkManagerChildBinderView;", "Lcom/chad/library/adapter/base/binder/QuickItemBinder;", "Lcom/niming/weipa/model/WordManagerModel;", "()V", "ivCover", "Landroid/widget/ImageView;", "getIvCover", "()Landroid/widget/ImageView;", "setIvCover", "(Landroid/widget/ImageView;)V", "ivMenu", "getIvMenu", "setIvMenu", "progressBar", "Landroid/widget/ProgressBar;", "getProgressBar", "()Landroid/widget/ProgressBar;", "setProgressBar", "(Landroid/widget/ProgressBar;)V", "tvDuration", "Landroid/widget/TextView;", "getTvDuration", "()Landroid/widget/TextView;", "setTvDuration", "(Landroid/widget/TextView;)V", "tvLikeNum", "getTvLikeNum", "setTvLikeNum", "tvPlayNum", "getTvPlayNum", "setTvPlayNum", "tvProgressState", "getTvProgressState", "setTvProgressState", "tvState", "getTvState", "setTvState", "tvTime", "getTvTime", "setTvTime", "tvTitle", "getTvTitle", "setTvTitle", "clickAvatar", "", "data", "clickDialogDelete", "convert", "holder", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "deleteRemoteWork", "getLayoutId", "", "localState", "onChildClick", "view", "Landroid/view/View;", "position", "playRemoteVideoById", "videoId", "renderRemoteUI", "showCheckOptionAlterDialog", FirebaseAnalytics.C4375b.f24926N, "", "uploadState", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.profile.widget.k  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class WorkManagerChildBinderView extends QuickItemBinder<WordManagerModel> {
    @NotNull

    /* renamed from: a */
    public TextView f31636a;
    @NotNull

    /* renamed from: b */
    public TextView f31637b;
    @NotNull

    /* renamed from: c */
    public ProgressBar f31638c;
    @NotNull

    /* renamed from: d */
    public TextView f31639d;
    @NotNull

    /* renamed from: e */
    public TextView f31640e;
    @NotNull

    /* renamed from: f */
    public TextView f31641f;
    @NotNull

    /* renamed from: g */
    public TextView f31642g;
    @NotNull

    /* renamed from: h */
    public TextView f31643h;
    @NotNull

    /* renamed from: i */
    public ImageView f31644i;
    @NotNull

    /* renamed from: j */
    public ImageView f31645j;

    @Override // com.chad.library.adapter.base.binder.QuickItemBinder
    /* renamed from: h */
    public int mo6120h() {
        return R.layout.item_view_work_manager_child;
    }

    public WorkManagerChildBinderView() {
        m27150a(R.id.ivMenu);
        m27150a(R.id.ivCover);
    }

    /* renamed from: a */
    public final void m7847a(@NotNull TextView textView) {
        Intrinsics.checkParameterIsNotNull(textView, "<set-?>");
        this.f31636a = textView;
    }

    @NotNull
    /* renamed from: i */
    public final TextView m7829i() {
        TextView textView = this.f31636a;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvTime");
        }
        return textView;
    }

    /* renamed from: b */
    public final void m7840b(@NotNull TextView textView) {
        Intrinsics.checkParameterIsNotNull(textView, "<set-?>");
        this.f31637b = textView;
    }

    @NotNull
    /* renamed from: j */
    public final TextView m7828j() {
        TextView textView = this.f31637b;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvPlayNum");
        }
        return textView;
    }

    /* renamed from: a */
    public final void m7848a(@NotNull ProgressBar progressBar) {
        Intrinsics.checkParameterIsNotNull(progressBar, "<set-?>");
        this.f31638c = progressBar;
    }

    @NotNull
    /* renamed from: k */
    public final ProgressBar m7827k() {
        ProgressBar progressBar = this.f31638c;
        if (progressBar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressBar");
        }
        return progressBar;
    }

    /* renamed from: c */
    public final void m7838c(@NotNull TextView textView) {
        Intrinsics.checkParameterIsNotNull(textView, "<set-?>");
        this.f31639d = textView;
    }

    @NotNull
    /* renamed from: l */
    public final TextView m7826l() {
        TextView textView = this.f31639d;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvProgressState");
        }
        return textView;
    }

    /* renamed from: d */
    public final void m7836d(@NotNull TextView textView) {
        Intrinsics.checkParameterIsNotNull(textView, "<set-?>");
        this.f31640e = textView;
    }

    @NotNull
    /* renamed from: m */
    public final TextView m7825m() {
        TextView textView = this.f31640e;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvState");
        }
        return textView;
    }

    /* renamed from: e */
    public final void m7834e(@NotNull TextView textView) {
        Intrinsics.checkParameterIsNotNull(textView, "<set-?>");
        this.f31641f = textView;
    }

    @NotNull
    /* renamed from: n */
    public final TextView m7824n() {
        TextView textView = this.f31641f;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvTitle");
        }
        return textView;
    }

    /* renamed from: f */
    public final void m7832f(@NotNull TextView textView) {
        Intrinsics.checkParameterIsNotNull(textView, "<set-?>");
        this.f31642g = textView;
    }

    @NotNull
    /* renamed from: o */
    public final TextView m7823o() {
        TextView textView = this.f31642g;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvLikeNum");
        }
        return textView;
    }

    /* renamed from: g */
    public final void m7830g(@NotNull TextView textView) {
        Intrinsics.checkParameterIsNotNull(textView, "<set-?>");
        this.f31643h = textView;
    }

    @NotNull
    /* renamed from: p */
    public final TextView m7822p() {
        TextView textView = this.f31643h;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvDuration");
        }
        return textView;
    }

    /* renamed from: a */
    public final void m7849a(@NotNull ImageView imageView) {
        Intrinsics.checkParameterIsNotNull(imageView, "<set-?>");
        this.f31644i = imageView;
    }

    @NotNull
    /* renamed from: q */
    public final ImageView m7821q() {
        ImageView imageView = this.f31644i;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivMenu");
        }
        return imageView;
    }

    /* renamed from: b */
    public final void m7841b(@NotNull ImageView imageView) {
        Intrinsics.checkParameterIsNotNull(imageView, "<set-?>");
        this.f31645j = imageView;
    }

    @NotNull
    /* renamed from: r */
    public final ImageView m7820r() {
        ImageView imageView = this.f31645j;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivCover");
        }
        return imageView;
    }

    /* renamed from: a */
    public void mo6125a(@NotNull BaseViewHolder holder, @NotNull WordManagerModel data) {
        Intrinsics.checkParameterIsNotNull(holder, "holder");
        Intrinsics.checkParameterIsNotNull(data, "data");
        this.f31636a = (TextView) holder.getView(R.id.tvTime);
        this.f31637b = (TextView) holder.getView(R.id.tvPlayNum);
        this.f31638c = (ProgressBar) holder.getView(R.id.progressBar);
        this.f31639d = (TextView) holder.getView(R.id.tvProgressState);
        this.f31640e = (TextView) holder.getView(R.id.tvState);
        this.f31642g = (TextView) holder.getView(R.id.tvLikeNum);
        this.f31641f = (TextView) holder.getView(R.id.tvTitle);
        this.f31643h = (TextView) holder.getView(R.id.tvDuration);
        this.f31644i = (ImageView) holder.getView(R.id.ivMenu);
        this.f31645j = (ImageView) holder.getView(R.id.ivCover);
        switch (data.getCheck()) {
            case 0:
                m7837c(data);
                ProgressBar progressBar = this.f31638c;
                if (progressBar == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("progressBar");
                }
                progressBar.setVisibility(8);
                TextView textView = this.f31637b;
                if (textView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvPlayNum");
                }
                textView.setVisibility(4);
                TextView textView2 = this.f31642g;
                if (textView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvLikeNum");
                }
                textView2.setVisibility(4);
                TextView textView3 = this.f31639d;
                if (textView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvProgressState");
                }
                textView3.setVisibility(8);
                TextView textView4 = this.f31640e;
                if (textView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvState");
                }
                textView4.setVisibility(0);
                TextView textView5 = this.f31640e;
                if (textView5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvState");
                }
                textView5.setText("审核中");
                TextView textView6 = this.f31640e;
                if (textView6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvState");
                }
                textView6.setTextColor(m27143d().getResources().getColor(R.color.clearBlue2));
                return;
            case 1:
                m7837c(data);
                ProgressBar progressBar2 = this.f31638c;
                if (progressBar2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("progressBar");
                }
                progressBar2.setVisibility(8);
                TextView textView7 = this.f31637b;
                if (textView7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvPlayNum");
                }
                textView7.setVisibility(0);
                TextView textView8 = this.f31642g;
                if (textView8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvLikeNum");
                }
                textView8.setVisibility(0);
                TextView textView9 = this.f31640e;
                if (textView9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvState");
                }
                textView9.setVisibility(4);
                TextView textView10 = this.f31639d;
                if (textView10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvProgressState");
                }
                textView10.setVisibility(8);
                TextView textView11 = this.f31637b;
                if (textView11 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvPlayNum");
                }
                textView11.setText("播放量：" + data.getPlay());
                TextView textView12 = this.f31642g;
                if (textView12 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvLikeNum");
                }
                textView12.setText("收藏：" + data.getLike());
                return;
            case 2:
                m7837c(data);
                ProgressBar progressBar3 = this.f31638c;
                if (progressBar3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("progressBar");
                }
                progressBar3.setVisibility(8);
                TextView textView13 = this.f31637b;
                if (textView13 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvPlayNum");
                }
                textView13.setVisibility(4);
                TextView textView14 = this.f31642g;
                if (textView14 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvLikeNum");
                }
                textView14.setVisibility(4);
                TextView textView15 = this.f31639d;
                if (textView15 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvProgressState");
                }
                textView15.setVisibility(8);
                TextView textView16 = this.f31640e;
                if (textView16 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvState");
                }
                textView16.setVisibility(0);
                TextView textView17 = this.f31640e;
                if (textView17 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvState");
                }
                textView17.setText("未通过");
                TextView textView18 = this.f31640e;
                if (textView18 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvState");
                }
                textView18.setTextColor(m27143d().getResources().getColor(R.color.color_red));
                return;
            case 3:
                PostWork postWork = data.getPostWork();
                Intrinsics.checkExpressionValueIsNotNull(postWork, "postWork");
                switch (postWork.getStatus()) {
                    case -2:
                        m7839b(data);
                        return;
                    case -1:
                        m7839b(data);
                        return;
                    case 0:
                    default:
                        return;
                    case 1:
                        m7844a(data);
                        return;
                    case 2:
                        m7839b(data);
                        return;
                    case 3:
                        m7839b(data);
                        return;
                }
            default:
                return;
        }
    }

    /* JADX WARN: Type inference failed for: r5v1, types: [com.niming.weipa.model.PostWork, T] */
    /* JADX WARN: Unknown variable types count: 1 */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m7844a(@org.jetbrains.annotations.NotNull com.niming.weipa.model.WordManagerModel r5) {
        /*
            Method dump skipped, instructions count: 379
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.niming.weipa.p298ui.profile.widget.WorkManagerChildBinderView.m7844a(com.niming.weipa.model.WordManagerModel):void");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: WorkManagerChildBinderView.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m3940d2 = {"<anonymous>", "", "run"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.widget.k$e */
    /* loaded from: classes2.dex */
    public static final class RunnableC6165e implements Runnable {

        /* renamed from: a */
        final /* synthetic */ Ref.ObjectRef f31655a;

        RunnableC6165e(Ref.ObjectRef objectRef) {
            this.f31655a = objectRef;
        }

        @Override // java.lang.Runnable
        public final void run() {
            PostWorkUtil.deleteWork((PostWork) this.f31655a.element);
        }
    }

    /* renamed from: b */
    public final void m7839b(@NotNull WordManagerModel data) {
        Intrinsics.checkParameterIsNotNull(data, "data");
        PostWork postWork = data.getPostWork();
        if (postWork != null) {
            if (postWork == null) {
                Intrinsics.throwNpe();
            }
            ProgressBar progressBar = this.f31638c;
            if (progressBar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("progressBar");
            }
            progressBar.setVisibility(8);
            TextView textView = this.f31637b;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvPlayNum");
            }
            textView.setVisibility(4);
            TextView textView2 = this.f31642g;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvLikeNum");
            }
            textView2.setVisibility(4);
            TextView textView3 = this.f31639d;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvProgressState");
            }
            textView3.setVisibility(8);
            TextView textView4 = this.f31640e;
            if (textView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvState");
            }
            textView4.setVisibility(0);
            TextView textView5 = this.f31641f;
            if (textView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvTitle");
            }
            textView5.setVisibility(0);
            ImageView imageView = this.f31645j;
            if (imageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivCover");
            }
            imageView.setVisibility(0);
            TextView textView6 = this.f31643h;
            if (textView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvDuration");
            }
            textView6.setVisibility(0);
            TextView textView7 = this.f31641f;
            if (textView7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvTitle");
            }
            textView7.setText(postWork.getContent());
            Context d = m27143d();
            String localCover = postWork.getLocalCover();
            ImageView imageView2 = this.f31645j;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivCover");
            }
            ImageLoaderUtils.m11495i(d, localCover, imageView2);
            TextView textView8 = this.f31643h;
            if (textView8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvDuration");
            }
            textView8.setText(TimeUtil.m6624b(postWork.getDuration()));
            PostWork postWork2 = data.getPostWork();
            Intrinsics.checkExpressionValueIsNotNull(postWork2, "data.postWork");
            switch (postWork2.getStatus()) {
                case -2:
                    TextView textView9 = this.f31640e;
                    if (textView9 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("tvState");
                    }
                    textView9.setTextColor(m27143d().getResources().getColor(R.color.clearBlue2));
                    TextView textView10 = this.f31640e;
                    if (textView10 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("tvState");
                    }
                    textView10.setText("草稿");
                    return;
                case -1:
                    TextView textView11 = this.f31640e;
                    if (textView11 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("tvState");
                    }
                    textView11.setTextColor(m27143d().getResources().getColor(R.color.clearBlue2));
                    TextView textView12 = this.f31640e;
                    if (textView12 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("tvState");
                    }
                    textView12.setText("等待上传");
                    return;
                case 0:
                case 1:
                default:
                    return;
                case 2:
                    TextView textView13 = this.f31640e;
                    if (textView13 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("tvState");
                    }
                    textView13.setTextColor(m27143d().getResources().getColor(R.color.color_red));
                    TextView textView14 = this.f31640e;
                    if (textView14 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("tvState");
                    }
                    textView14.setText("上传成功");
                    return;
                case 3:
                    TextView textView15 = this.f31640e;
                    if (textView15 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("tvState");
                    }
                    textView15.setTextColor(m27143d().getResources().getColor(R.color.color_red));
                    TextView textView16 = this.f31640e;
                    if (textView16 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("tvState");
                    }
                    textView16.setText("上传失败");
                    return;
            }
        }
    }

    /* renamed from: c */
    public final void m7837c(@NotNull WordManagerModel data) {
        Intrinsics.checkParameterIsNotNull(data, "data");
        Context d = m27143d();
        String cover = data.getCover();
        ImageView imageView = this.f31645j;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivCover");
        }
        ImageLoaderUtils.m11495i(d, cover, imageView);
        TextView textView = this.f31641f;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvTitle");
        }
        textView.setText(data.getTitle());
        TextView textView2 = this.f31636a;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvTime");
        }
        textView2.setText(data.getCreated_at());
        TextView textView3 = this.f31643h;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvDuration");
        }
        textView3.setText(TimeUtil.m6624b(data.getDuration()));
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0060, code lost:
        if (r3.getStatus() == 3) goto L_0x0062;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void mo6121c(@org.jetbrains.annotations.NotNull com.chad.library.adapter.base.viewholder.BaseViewHolder r2, @org.jetbrains.annotations.NotNull android.view.View r3, @org.jetbrains.annotations.NotNull com.niming.weipa.model.WordManagerModel r4, int r5) {
        /*
            r1 = this;
            java.lang.String r0 = "holder"
            kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(r2, r0)
            java.lang.String r0 = "view"
            kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(r3, r0)
            java.lang.String r0 = "data"
            kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(r4, r0)
            super.mo6121c(r2, r3, r4, r5)
            int r2 = r3.getId()
            r3 = 2131296711(0x7f0901c7, float:1.8211346E38)
            if (r2 == r3) goto L_0x009c
            r3 = 2131296742(0x7f0901e6, float:1.821141E38)
            if (r2 == r3) goto L_0x0022
            goto L_0x009f
        L_0x0022:
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            com.niming.weipa.model.PostWork r3 = r4.getPostWork()
            if (r3 == 0) goto L_0x0067
            com.niming.weipa.model.PostWork r3 = r4.getPostWork()
            java.lang.String r5 = "data.postWork"
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r3, r5)
            int r3 = r3.getStatus()
            r5 = -2
            if (r3 != r5) goto L_0x0042
            java.lang.String r3 = "编辑与发布"
            r2.add(r3)
        L_0x0042:
            com.niming.weipa.model.PostWork r3 = r4.getPostWork()
            java.lang.String r5 = "data.postWork"
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r3, r5)
            int r3 = r3.getStatus()
            r5 = -1
            if (r3 == r5) goto L_0x0062
            com.niming.weipa.model.PostWork r3 = r4.getPostWork()
            java.lang.String r5 = "data.postWork"
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r3, r5)
            int r3 = r3.getStatus()
            r5 = 3
            if (r3 != r5) goto L_0x0067
        L_0x0062:
            java.lang.String r3 = "开始上传"
            r2.add(r3)
        L_0x0067:
            java.lang.String r3 = "删除"
            r2.add(r3)
            java.lang.String r3 = "取消"
            r2.add(r3)
            com.niming.framework.widget.dialog.AlertSheetDialogFragment3$a r3 = new com.niming.framework.widget.dialog.AlertSheetDialogFragment3$a
            r3.<init>()
            r5 = 1
            com.niming.framework.widget.dialog.AlertSheetDialogFragment3$a r3 = r3.m11597b(r5)
            com.niming.framework.widget.dialog.AlertSheetDialogFragment3$a r3 = r3.m11595c(r5)
            com.niming.framework.widget.dialog.AlertSheetDialogFragment3$a r3 = r3.m11601a(r2)
            com.niming.framework.widget.dialog.AlertSheetDialogFragment3 r3 = r3.m11605a()
            com.niming.weipa.ui.profile.widget.k$b r5 = new com.niming.weipa.ui.profile.widget.k$b
            r5.<init>(r2, r4)
            com.niming.framework.widget.dialog.AlertSheetDialogFragment3$c r5 = (com.niming.framework.widget.dialog.AlertSheetDialogFragment3.AbstractC5193c) r5
            com.niming.framework.widget.dialog.AlertSheetDialogFragment3 r2 = r3.m11609a(r5)
            android.content.Context r3 = r1.m27143d()
            android.app.Activity r3 = (android.app.Activity) r3
            r2.m11611a(r3)
            goto L_0x009f
        L_0x009c:
            r1.m7835d(r4)
        L_0x009f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.niming.weipa.p298ui.profile.widget.WorkManagerChildBinderView.mo6121c(com.chad.library.adapter.base.viewholder.BaseViewHolder, android.view.View, com.niming.weipa.model.WordManagerModel, int):void");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: WorkManagerChildBinderView.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m3940d2 = {"<anonymous>", "", "position", "", "clickCell"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.widget.k$b */
    /* loaded from: classes2.dex */
    public static final class C6162b implements AlertSheetDialogFragment3.AbstractC5193c {

        /* renamed from: b */
        final /* synthetic */ ArrayList f31649b;

        /* renamed from: c */
        final /* synthetic */ WordManagerModel f31650c;

        C6162b(ArrayList arrayList, WordManagerModel wordManagerModel) {
            this.f31649b = arrayList;
            this.f31650c = wordManagerModel;
        }

        @Override // com.niming.framework.widget.dialog.AlertSheetDialogFragment3.AbstractC5193c
        /* renamed from: a */
        public final void mo7594a(int i) {
            Object obj = this.f31649b.get(i);
            Intrinsics.checkExpressionValueIsNotNull(obj, "temp[position]");
            String str = (String) obj;
            int hashCode = str.hashCode();
            if (hashCode != 690244) {
                if (hashCode != 747247201) {
                    if (hashCode == 1095861701 && str.equals("编辑与发布")) {
                        String string = ConfigUtil.m12047a().m12039d(AbstractC5211a.f29102t);
                        PostVideoActivity.C6265a aVar = PostVideoActivity.f31853a;
                        Context d = WorkManagerChildBinderView.this.m27143d();
                        PostWork postWork = this.f31650c.getPostWork();
                        Intrinsics.checkExpressionValueIsNotNull(string, "string");
                        aVar.m7512a(d, postWork, Integer.parseInt(string));
                    }
                } else if (str.equals("开始上传")) {
                    PostWorkUtil.reStartWork(this.f31650c.getPostWork());
                }
            } else if (str.equals("删除")) {
                WorkManagerChildBinderView.this.m7842a("确定要删除吗", this.f31650c);
            }
        }
    }

    /* renamed from: d */
    public final void m7835d(@NotNull WordManagerModel data) {
        Intrinsics.checkParameterIsNotNull(data, "data");
        int check = data.getCheck();
        if (check == 1) {
            m7850a(data.getId(), data);
        } else if (check != 3) {
            ToastUtils.m30052a("审核通过才可播放", new Object[0]);
        } else {
            PostWork postWork = data.getPostWork();
            Intrinsics.checkExpressionValueIsNotNull(postWork, "data.postWork");
            String localVideo = postWork.getLocalVideo();
            Intrinsics.checkExpressionValueIsNotNull(localVideo, "data.postWork.localVideo");
            if (localVideo.length() > 0) {
                VideoInfo2 videoInfo2 = new VideoInfo2();
                videoInfo2.setId(0);
                videoInfo2.setTitle("");
                PostWork postWork2 = data.getPostWork();
                Intrinsics.checkExpressionValueIsNotNull(postWork2, "data.postWork");
                videoInfo2.setMu(postWork2.getLocalVideo());
                PostWork postWork3 = data.getPostWork();
                Intrinsics.checkExpressionValueIsNotNull(postWork3, "data.postWork");
                videoInfo2.setSmu(postWork3.getLocalVideo());
                videoInfo2.setDuration(0);
                videoInfo2.setCover("");
                StringBuilder sb = new StringBuilder();
                File a = C6540ab.m6633a(m27143d());
                Intrinsics.checkExpressionValueIsNotNull(a, "StorageUtils.getCacheDirectory(context)");
                sb.append(a.getPath());
                sb.append("/item/aas.mp4");
                String sb2 = sb.toString();
                LogUtils.m31413b("savePath = " + sb2);
                PostWork postWork4 = data.getPostWork();
                Intrinsics.checkExpressionValueIsNotNull(postWork4, "data.postWork");
                if (FileUtils.m28826b(postWork4.getLocalVideo(), sb2)) {
                    PlayVideoActivity.f31851c.m7533a(m27143d(), videoInfo2);
                    return;
                }
                return;
            }
            ToastUtils.m30052a("播放失败", new Object[0]);
        }
    }

    /* compiled from: WorkManagerChildBinderView.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006"}, m3940d2 = {"com/niming/weipa/ui/profile/widget/WorkManagerChildBinderView$playRemoteVideoById$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onSuccess", "", C1708j.f11548c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.widget.k$c */
    /* loaded from: classes2.dex */
    public static final class C6163c extends AbsHttpCallback {

        /* renamed from: b */
        final /* synthetic */ WordManagerModel f31652b;

        C6163c(WordManagerModel wordManagerModel) {
            this.f31652b = wordManagerModel;
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                VideoDetails videoDetails = (VideoDetails) JSONUtil.m12169a(result.getData(), VideoDetails.class);
                VideoInfo2 videoInfo2 = new VideoInfo2();
                Intrinsics.checkExpressionValueIsNotNull(videoDetails, "videoDetails");
                videoInfo2.setMu(videoDetails.getMu());
                videoInfo2.setId(videoDetails.getId());
                videoInfo2.setTitle(videoDetails.getTitle());
                videoInfo2.setCover(videoDetails.getCover());
                videoInfo2.setStatus(videoDetails.getStatus());
                videoInfo2.setCoins(videoDetails.getCoins());
                if (TextUtils.isEmpty(videoDetails.getMu())) {
                    videoInfo2.setSmu(videoDetails.getSmu());
                } else {
                    videoInfo2.setSmu(videoDetails.getMu());
                }
                videoInfo2.setLike(videoDetails.getLike());
                videoInfo2.setComment(videoDetails.getComment());
                videoInfo2.setIs_free(videoDetails.getIs_free());
                videoInfo2.setFrom(videoDetails.getFrom());
                videoInfo2.setIs_long(videoDetails.getIs_long() ? 1 : 0);
                videoInfo2.setUser(videoDetails.getUser());
                videoInfo2.setDuration(videoDetails.getDuration() / 1000);
                videoInfo2.setPlay(videoDetails.getPlay());
                videoInfo2.setHot(videoDetails.getHot());
                ArrayList<VideoInfo2> arrayList = new ArrayList<>();
                arrayList.add(videoInfo2);
                if (this.f31652b.getIs_long() == 1) {
                    VideoDetailActivity.C5539a.m10228a(VideoDetailActivity.f29995c, WorkManagerChildBinderView.this.m27143d(), videoInfo2, 0, 4, null);
                } else {
                    ActivityJumpUtil.f32629a.m6606a(WorkManagerChildBinderView.this.m27143d(), arrayList, 0, true);
                }
            } else {
                ToastUtils.m30052a(result.getMessage(), new Object[0]);
            }
        }
    }

    /* renamed from: a */
    public final void m7850a(int i, @NotNull WordManagerModel data) {
        Intrinsics.checkParameterIsNotNull(data, "data");
        HttpHelper2.m11293a().m11195i(i, new C6163c(data));
    }

    /* renamed from: e */
    public final void m7833e(@NotNull WordManagerModel data) {
        Intrinsics.checkParameterIsNotNull(data, "data");
        if (data.getCheck() != 3) {
            m7831f(data);
            return;
        }
        PostWork postWork = data.getPostWork();
        if (postWork != null) {
            PostWorkUtil.deleteWork(postWork);
        } else {
            ToastUtils.m30052a("操作失败，稍后重试呢", new Object[0]);
        }
    }

    /* compiled from: WorkManagerChildBinderView.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006"}, m3940d2 = {"com/niming/weipa/ui/profile/widget/WorkManagerChildBinderView$deleteRemoteWork$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onSuccess", "", C1708j.f11548c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.widget.k$a */
    /* loaded from: classes2.dex */
    public static final class C6161a extends AbsHttpCallback {

        /* renamed from: b */
        final /* synthetic */ WordManagerModel f31647b;

        C6161a(WordManagerModel wordManagerModel) {
            this.f31647b = wordManagerModel;
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                ToastUtils.m30052a("操作成功", new Object[0]);
                WorkManagerChildBinderView.this.m27145c().m27228c((BaseBinderAdapter) this.f31647b);
                WorkManagerChildBinderView.this.m27145c().notifyDataSetChanged();
                return;
            }
            ToastUtils.m30052a(result.getMessage(), new Object[0]);
        }
    }

    /* renamed from: f */
    public final void m7831f(@NotNull WordManagerModel data) {
        Intrinsics.checkParameterIsNotNull(data, "data");
        HttpHelper2.m11293a().m11297M(data.getId(), new C6161a(data));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public final void m7842a(String str, WordManagerModel wordManagerModel) {
        AlterDialogFragment b = AlterDialogFragment.f29350e.m11122a(str, "删除", "取消").m11137b(new C6164d(wordManagerModel));
        Context d = m27143d();
        if (d != null) {
            b.show(((FragmentActivity) d).getSupportFragmentManager(), "AlterDialogFragment");
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
    }

    /* compiled from: WorkManagerChildBinderView.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\b\u0010\u0004\u001a\u00020\u0003H\u0016¨\u0006\u0005"}, m3940d2 = {"com/niming/weipa/ui/profile/widget/WorkManagerChildBinderView$showCheckOptionAlterDialog$1", "Lcom/niming/weipa/notice/AlterDialogFragment$OnAlterClickListener;", "onCancelClick", "", "onMakeSureClick", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.widget.k$d */
    /* loaded from: classes2.dex */
    public static final class C6164d implements AlterDialogFragment.AbstractC5261b {

        /* renamed from: b */
        final /* synthetic */ WordManagerModel f31654b;

        @Override // com.niming.weipa.notice.AlterDialogFragment.AbstractC5261b
        /* renamed from: b */
        public void mo6424b() {
        }

        C6164d(WordManagerModel wordManagerModel) {
            this.f31654b = wordManagerModel;
        }

        @Override // com.niming.weipa.notice.AlterDialogFragment.AbstractC5261b
        /* renamed from: a */
        public void mo6425a() {
            WorkManagerChildBinderView.this.m7833e(this.f31654b);
        }
    }
}
