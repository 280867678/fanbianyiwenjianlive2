package com.niming.weipa.ui.profile.widget;

import android.content.Context;
import android.text.TextUtils;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.blankj.utilcode.util.LogUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.niming.framework.b.g;
import com.niming.framework.basedb.h;
import com.niming.framework.net.Result;
import com.niming.framework.widget.dialog.AlertSheetDialogFragment3;
import com.niming.weipa.db.PostWorkUtil;
import com.niming.weipa.model.PostWork;
import com.niming.weipa.model.VideoDetails;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.model.WordManagerModel;
import com.niming.weipa.notice.AlterDialogFragment;
import com.niming.weipa.ui.focus_on.activity.VideoDetailActivity;
import com.niming.weipa.ui.record_video.activity.PlayVideoActivity;
import com.niming.weipa.ui.record_video.activity.PostVideoActivity;
import com.niming.weipa.utils.a0;
import com.niming.weipa.utils.b0;
import com.wechat.zeroone_twenty_five_0125.R;
import java.io.File;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;

/* compiled from: WorkManagerChildBinderView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\u000e\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020\u0002J\u000e\u0010.\u001a\u00020,2\u0006\u0010-\u001a\u00020\u0002J\u0018\u0010/\u001a\u00020,2\u0006\u00100\u001a\u0002012\u0006\u0010-\u001a\u00020\u0002H\u0016J\u000e\u00102\u001a\u00020,2\u0006\u0010-\u001a\u00020\u0002J\b\u00103\u001a\u000204H\u0016J\u000e\u00105\u001a\u00020,2\u0006\u0010-\u001a\u00020\u0002J(\u00106\u001a\u00020,2\u0006\u00100\u001a\u0002012\u0006\u00107\u001a\u0002082\u0006\u0010-\u001a\u00020\u00022\u0006\u00109\u001a\u000204H\u0016J\u0016\u0010:\u001a\u00020,2\u0006\u0010;\u001a\u0002042\u0006\u0010-\u001a\u00020\u0002J\u000e\u0010<\u001a\u00020,2\u0006\u0010-\u001a\u00020\u0002J\u0018\u0010=\u001a\u00020,2\u0006\u0010>\u001a\u00020?2\u0006\u0010-\u001a\u00020\u0002H\u0002J\u000e\u0010@\u001a\u00020,2\u0006\u0010-\u001a\u00020\u0002R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u0005X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001a\u0010\r\u001a\u00020\u000eX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0013\u001a\u00020\u0014X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0019\u001a\u00020\u0014X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0016\"\u0004\b\u001b\u0010\u0018R\u001a\u0010\u001c\u001a\u00020\u0014X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0016\"\u0004\b\u001e\u0010\u0018R\u001a\u0010\u001f\u001a\u00020\u0014X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0016\"\u0004\b!\u0010\u0018R\u001a\u0010\"\u001a\u00020\u0014X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0016\"\u0004\b$\u0010\u0018R\u001a\u0010%\u001a\u00020\u0014X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u0016\"\u0004\b'\u0010\u0018R\u001a\u0010(\u001a\u00020\u0014X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u0016\"\u0004\b*\u0010\u0018¨\u0006A"}, d2 = {"Lcom/niming/weipa/ui/profile/widget/WorkManagerChildBinderView;", "Lcom/chad/library/adapter/base/binder/QuickItemBinder;", "Lcom/niming/weipa/model/WordManagerModel;", "()V", "ivCover", "Landroid/widget/ImageView;", "getIvCover", "()Landroid/widget/ImageView;", "setIvCover", "(Landroid/widget/ImageView;)V", "ivMenu", "getIvMenu", "setIvMenu", "progressBar", "Landroid/widget/ProgressBar;", "getProgressBar", "()Landroid/widget/ProgressBar;", "setProgressBar", "(Landroid/widget/ProgressBar;)V", "tvDuration", "Landroid/widget/TextView;", "getTvDuration", "()Landroid/widget/TextView;", "setTvDuration", "(Landroid/widget/TextView;)V", "tvLikeNum", "getTvLikeNum", "setTvLikeNum", "tvPlayNum", "getTvPlayNum", "setTvPlayNum", "tvProgressState", "getTvProgressState", "setTvProgressState", "tvState", "getTvState", "setTvState", "tvTime", "getTvTime", "setTvTime", "tvTitle", "getTvTitle", "setTvTitle", "clickAvatar", "", "data", "clickDialogDelete", "convert", "holder", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "deleteRemoteWork", "getLayoutId", "", "localState", "onChildClick", "view", "Landroid/view/View;", "position", "playRemoteVideoById", "videoId", "renderRemoteUI", "showCheckOptionAlterDialog", FirebaseAnalytics.b.N, "", "uploadState", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public final class k extends com.chad.library.adapter.base.v.c<WordManagerModel> {
    @NotNull
    public TextView e;
    @NotNull
    public TextView f;
    @NotNull
    public ProgressBar g;
    @NotNull
    public TextView h;
    @NotNull
    public TextView i;
    @NotNull
    public TextView j;
    @NotNull
    public TextView k;
    @NotNull
    public TextView l;
    @NotNull
    public ImageView m;
    @NotNull
    public ImageView n;

    /* compiled from: WorkManagerChildBinderView.kt */
    /* loaded from: classes2.dex */
    public static final class a extends com.niming.weipa.e.a {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ WordManagerModel f9043b;

        a(WordManagerModel wordManagerModel) {
            this.f9043b = wordManagerModel;
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                ToastUtils.c("操作成功", new Object[0]);
                k.this.a().remove((com.chad.library.adapter.base.a) this.f9043b);
                k.this.a().notifyDataSetChanged();
                return;
            }
            ToastUtils.c(result.getMessage(), new Object[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: WorkManagerChildBinderView.kt */
    /* loaded from: classes2.dex */
    public static final class b implements AlertSheetDialogFragment3.d {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ ArrayList f9045b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ WordManagerModel f9046c;

        b(ArrayList arrayList, WordManagerModel wordManagerModel) {
            this.f9045b = arrayList;
            this.f9046c = wordManagerModel;
        }

        @Override // com.niming.framework.widget.dialog.AlertSheetDialogFragment3.d
        public final void clickCell(int i) {
            Object obj = this.f9045b.get(i);
            Intrinsics.checkExpressionValueIsNotNull(obj, "temp[position]");
            String str = (String) obj;
            int hashCode = str.hashCode();
            if (hashCode != 690244) {
                if (hashCode != 747247201) {
                    if (hashCode == 1095861701 && str.equals("编辑与发布")) {
                        String string = h.a().c(com.niming.weipa.b.a.t);
                        PostVideoActivity.a aVar = PostVideoActivity.E0;
                        Context d2 = k.this.d();
                        PostWork postWork = this.f9046c.getPostWork();
                        Intrinsics.checkExpressionValueIsNotNull(string, "string");
                        aVar.a(d2, postWork, Integer.parseInt(string));
                    }
                } else if (str.equals("开始上传")) {
                    PostWorkUtil.reStartWork(this.f9046c.getPostWork());
                }
            } else if (str.equals("删除")) {
                k.this.a("确定要删除吗", this.f9046c);
            }
        }
    }

    /* compiled from: WorkManagerChildBinderView.kt */
    /* loaded from: classes2.dex */
    public static final class c extends com.niming.weipa.e.a {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ WordManagerModel f9048b;

        c(WordManagerModel wordManagerModel) {
            this.f9048b = wordManagerModel;
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                VideoDetails videoDetails = (VideoDetails) g.b(result.getData(), VideoDetails.class);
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
                if (this.f9048b.getIs_long() == 1) {
                    VideoDetailActivity.a.a(VideoDetailActivity.C0, k.this.d(), videoInfo2, 0, 4, null);
                } else {
                    com.niming.weipa.utils.b.f9284a.a(k.this.d(), arrayList, 0, true);
                }
            } else {
                ToastUtils.c(result.getMessage(), new Object[0]);
            }
        }
    }

    /* compiled from: WorkManagerChildBinderView.kt */
    /* loaded from: classes2.dex */
    public static final class d implements AlterDialogFragment.b {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ WordManagerModel f9050b;

        d(WordManagerModel wordManagerModel) {
            this.f9050b = wordManagerModel;
        }

        @Override // com.niming.weipa.notice.AlterDialogFragment.b
        public void a() {
        }

        @Override // com.niming.weipa.notice.AlterDialogFragment.b
        public void b() {
            k.this.b(this.f9050b);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: WorkManagerChildBinderView.kt */
    /* loaded from: classes2.dex */
    public static final class e implements Runnable {
        final /* synthetic */ Ref.ObjectRef o0;

        e(Ref.ObjectRef objectRef) {
            this.o0 = objectRef;
        }

        @Override // java.lang.Runnable
        public final void run() {
            PostWorkUtil.deleteWork((PostWork) this.o0.element);
        }
    }

    public k() {
        a(R.id.ivMenu);
        a(R.id.ivCover);
    }

    public final void b(@NotNull TextView textView) {
        Intrinsics.checkParameterIsNotNull(textView, "<set-?>");
        this.k = textView;
    }

    public final void c(@NotNull TextView textView) {
        Intrinsics.checkParameterIsNotNull(textView, "<set-?>");
        this.f = textView;
    }

    public final void d(@NotNull TextView textView) {
        Intrinsics.checkParameterIsNotNull(textView, "<set-?>");
        this.h = textView;
    }

    public final void e(@NotNull TextView textView) {
        Intrinsics.checkParameterIsNotNull(textView, "<set-?>");
        this.i = textView;
    }

    public final void f(@NotNull TextView textView) {
        Intrinsics.checkParameterIsNotNull(textView, "<set-?>");
        this.e = textView;
    }

    public final void g(@NotNull TextView textView) {
        Intrinsics.checkParameterIsNotNull(textView, "<set-?>");
        this.j = textView;
    }

    @Override // com.chad.library.adapter.base.v.c
    public int h() {
        return R.layout.item_view_work_manager_child;
    }

    @NotNull
    public final ImageView i() {
        ImageView imageView = this.n;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivCover");
        }
        return imageView;
    }

    @NotNull
    public final ImageView j() {
        ImageView imageView = this.m;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivMenu");
        }
        return imageView;
    }

    @NotNull
    public final ProgressBar k() {
        ProgressBar progressBar = this.g;
        if (progressBar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressBar");
        }
        return progressBar;
    }

    @NotNull
    public final TextView l() {
        TextView textView = this.l;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvDuration");
        }
        return textView;
    }

    @NotNull
    public final TextView m() {
        TextView textView = this.k;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvLikeNum");
        }
        return textView;
    }

    @NotNull
    public final TextView n() {
        TextView textView = this.f;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvPlayNum");
        }
        return textView;
    }

    @NotNull
    public final TextView o() {
        TextView textView = this.h;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvProgressState");
        }
        return textView;
    }

    @NotNull
    public final TextView p() {
        TextView textView = this.i;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvState");
        }
        return textView;
    }

    @NotNull
    public final TextView q() {
        TextView textView = this.e;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvTime");
        }
        return textView;
    }

    @NotNull
    public final TextView r() {
        TextView textView = this.j;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvTitle");
        }
        return textView;
    }

    public final void b(@NotNull ImageView imageView) {
        Intrinsics.checkParameterIsNotNull(imageView, "<set-?>");
        this.m = imageView;
    }

    public final void c(@NotNull WordManagerModel data) {
        Intrinsics.checkParameterIsNotNull(data, "data");
        com.niming.weipa.e.c.b().F(data.getId(), new a(data));
    }

    public final void d(@NotNull WordManagerModel data) {
        Intrinsics.checkParameterIsNotNull(data, "data");
        PostWork postWork = data.getPostWork();
        if (postWork != null) {
            if (postWork == null) {
                Intrinsics.throwNpe();
            }
            ProgressBar progressBar = this.g;
            if (progressBar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("progressBar");
            }
            progressBar.setVisibility(8);
            TextView textView = this.f;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvPlayNum");
            }
            textView.setVisibility(4);
            TextView textView2 = this.k;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvLikeNum");
            }
            textView2.setVisibility(4);
            TextView textView3 = this.h;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvProgressState");
            }
            textView3.setVisibility(8);
            TextView textView4 = this.i;
            if (textView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvState");
            }
            textView4.setVisibility(0);
            TextView textView5 = this.j;
            if (textView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvTitle");
            }
            textView5.setVisibility(0);
            ImageView imageView = this.n;
            if (imageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivCover");
            }
            imageView.setVisibility(0);
            TextView textView6 = this.l;
            if (textView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvDuration");
            }
            textView6.setVisibility(0);
            TextView textView7 = this.j;
            if (textView7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvTitle");
            }
            textView7.setText(postWork.getContent());
            Context d2 = d();
            String localCover = postWork.getLocalCover();
            ImageView imageView2 = this.n;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivCover");
            }
            com.niming.weipa.c.a.f(d2, localCover, imageView2);
            TextView textView8 = this.l;
            if (textView8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvDuration");
            }
            textView8.setText(b0.c(postWork.getDuration()));
            PostWork postWork2 = data.getPostWork();
            Intrinsics.checkExpressionValueIsNotNull(postWork2, "data.postWork");
            int status = postWork2.getStatus();
            if (status == -2) {
                TextView textView9 = this.i;
                if (textView9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvState");
                }
                textView9.setTextColor(d().getResources().getColor(R.color.clearBlue2));
                TextView textView10 = this.i;
                if (textView10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvState");
                }
                textView10.setText("草稿");
            } else if (status == -1) {
                TextView textView11 = this.i;
                if (textView11 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvState");
                }
                textView11.setTextColor(d().getResources().getColor(R.color.clearBlue2));
                TextView textView12 = this.i;
                if (textView12 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvState");
                }
                textView12.setText("等待上传");
            } else if (status == 2) {
                TextView textView13 = this.i;
                if (textView13 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvState");
                }
                textView13.setTextColor(d().getResources().getColor(R.color.color_red));
                TextView textView14 = this.i;
                if (textView14 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvState");
                }
                textView14.setText("上传成功");
            } else if (status == 3) {
                TextView textView15 = this.i;
                if (textView15 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvState");
                }
                textView15.setTextColor(d().getResources().getColor(R.color.color_red));
                TextView textView16 = this.i;
                if (textView16 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvState");
                }
                textView16.setText("上传失败");
            }
        }
    }

    public final void e(@NotNull WordManagerModel data) {
        Intrinsics.checkParameterIsNotNull(data, "data");
        Context d2 = d();
        String cover = data.getCover();
        ImageView imageView = this.n;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivCover");
        }
        com.niming.weipa.c.a.f(d2, cover, imageView);
        TextView textView = this.j;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvTitle");
        }
        textView.setText(data.getTitle());
        TextView textView2 = this.e;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvTime");
        }
        textView2.setText(data.getCreated_at());
        TextView textView3 = this.l;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvDuration");
        }
        textView3.setText(b0.c(data.getDuration()));
    }

    /* JADX WARN: Type inference failed for: r8v1, types: [com.niming.weipa.model.PostWork, T] */
    /* JADX WARN: Unknown variable types count: 1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void f(@org.jetbrains.annotations.NotNull com.niming.weipa.model.WordManagerModel r8) {
        /*
            Method dump skipped, instructions count: 352
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.niming.weipa.ui.profile.widget.k.f(com.niming.weipa.model.WordManagerModel):void");
    }

    public final void b(@NotNull WordManagerModel data) {
        Intrinsics.checkParameterIsNotNull(data, "data");
        if (data.getCheck() != 3) {
            c(data);
            return;
        }
        PostWork postWork = data.getPostWork();
        if (postWork != null) {
            PostWorkUtil.deleteWork(postWork);
        } else {
            ToastUtils.c("操作失败，稍后重试呢", new Object[0]);
        }
    }

    public final void a(@NotNull ProgressBar progressBar) {
        Intrinsics.checkParameterIsNotNull(progressBar, "<set-?>");
        this.g = progressBar;
    }

    public final void a(@NotNull TextView textView) {
        Intrinsics.checkParameterIsNotNull(textView, "<set-?>");
        this.l = textView;
    }

    public final void a(@NotNull ImageView imageView) {
        Intrinsics.checkParameterIsNotNull(imageView, "<set-?>");
        this.n = imageView;
    }

    public void a(@NotNull BaseViewHolder holder, @NotNull WordManagerModel data) {
        Intrinsics.checkParameterIsNotNull(holder, "holder");
        Intrinsics.checkParameterIsNotNull(data, "data");
        this.e = (TextView) holder.getView(R.id.tvTime);
        this.f = (TextView) holder.getView(R.id.tvPlayNum);
        this.g = (ProgressBar) holder.getView(R.id.progressBar);
        this.h = (TextView) holder.getView(R.id.tvProgressState);
        this.i = (TextView) holder.getView(R.id.tvState);
        this.k = (TextView) holder.getView(R.id.tvLikeNum);
        this.j = (TextView) holder.getView(R.id.tvTitle);
        this.l = (TextView) holder.getView(R.id.tvDuration);
        this.m = (ImageView) holder.getView(R.id.ivMenu);
        this.n = (ImageView) holder.getView(R.id.ivCover);
        int check = data.getCheck();
        if (check == 0) {
            e(data);
            ProgressBar progressBar = this.g;
            if (progressBar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("progressBar");
            }
            progressBar.setVisibility(8);
            TextView textView = this.f;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvPlayNum");
            }
            textView.setVisibility(4);
            TextView textView2 = this.k;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvLikeNum");
            }
            textView2.setVisibility(4);
            TextView textView3 = this.h;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvProgressState");
            }
            textView3.setVisibility(8);
            TextView textView4 = this.i;
            if (textView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvState");
            }
            textView4.setVisibility(0);
            TextView textView5 = this.i;
            if (textView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvState");
            }
            textView5.setText("审核中");
            TextView textView6 = this.i;
            if (textView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvState");
            }
            textView6.setTextColor(d().getResources().getColor(R.color.clearBlue2));
        } else if (check == 1) {
            e(data);
            ProgressBar progressBar2 = this.g;
            if (progressBar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("progressBar");
            }
            progressBar2.setVisibility(8);
            TextView textView7 = this.f;
            if (textView7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvPlayNum");
            }
            textView7.setVisibility(0);
            TextView textView8 = this.k;
            if (textView8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvLikeNum");
            }
            textView8.setVisibility(0);
            TextView textView9 = this.i;
            if (textView9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvState");
            }
            textView9.setVisibility(4);
            TextView textView10 = this.h;
            if (textView10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvProgressState");
            }
            textView10.setVisibility(8);
            TextView textView11 = this.f;
            if (textView11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvPlayNum");
            }
            textView11.setText("播放量：" + data.getPlay());
            TextView textView12 = this.k;
            if (textView12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvLikeNum");
            }
            textView12.setText("收藏：" + data.getLike());
        } else if (check == 2) {
            e(data);
            ProgressBar progressBar3 = this.g;
            if (progressBar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("progressBar");
            }
            progressBar3.setVisibility(8);
            TextView textView13 = this.f;
            if (textView13 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvPlayNum");
            }
            textView13.setVisibility(4);
            TextView textView14 = this.k;
            if (textView14 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvLikeNum");
            }
            textView14.setVisibility(4);
            TextView textView15 = this.h;
            if (textView15 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvProgressState");
            }
            textView15.setVisibility(8);
            TextView textView16 = this.i;
            if (textView16 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvState");
            }
            textView16.setVisibility(0);
            TextView textView17 = this.i;
            if (textView17 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvState");
            }
            textView17.setText("未通过");
            TextView textView18 = this.i;
            if (textView18 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvState");
            }
            textView18.setTextColor(d().getResources().getColor(R.color.color_red));
        } else if (check == 3) {
            PostWork postWork = data.getPostWork();
            Intrinsics.checkExpressionValueIsNotNull(postWork, "postWork");
            int status = postWork.getStatus();
            if (status == -2) {
                d(data);
            } else if (status == -1) {
                d(data);
            } else if (status == 1) {
                f(data);
            } else if (status == 2) {
                d(data);
            } else if (status == 3) {
                d(data);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x005c, code lost:
        if (r3.getStatus() == 3) goto L_0x005e;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(@org.jetbrains.annotations.NotNull com.chad.library.adapter.base.viewholder.BaseViewHolder r2, @org.jetbrains.annotations.NotNull android.view.View r3, @org.jetbrains.annotations.NotNull com.niming.weipa.model.WordManagerModel r4, int r5) {
        /*
            r1 = this;
            java.lang.String r0 = "holder"
            kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(r2, r0)
            java.lang.String r0 = "view"
            kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(r3, r0)
            java.lang.String r0 = "data"
            kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(r4, r0)
            super.a(r2, r3, r4, r5)
            int r2 = r3.getId()
            r3 = 2131296713(0x7f0901c9, float:1.821135E38)
            if (r2 == r3) goto L_0x0096
            r3 = 2131296745(0x7f0901e9, float:1.8211415E38)
            if (r2 == r3) goto L_0x0022
            goto L_0x0099
        L_0x0022:
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            com.niming.weipa.model.PostWork r3 = r4.getPostWork()
            if (r3 == 0) goto L_0x0063
            com.niming.weipa.model.PostWork r3 = r4.getPostWork()
            java.lang.String r5 = "data.postWork"
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r3, r5)
            int r3 = r3.getStatus()
            r0 = -2
            if (r3 != r0) goto L_0x0042
            java.lang.String r3 = "编辑与发布"
            r2.add(r3)
        L_0x0042:
            com.niming.weipa.model.PostWork r3 = r4.getPostWork()
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r3, r5)
            int r3 = r3.getStatus()
            r0 = -1
            if (r3 == r0) goto L_0x005e
            com.niming.weipa.model.PostWork r3 = r4.getPostWork()
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r3, r5)
            int r3 = r3.getStatus()
            r5 = 3
            if (r3 != r5) goto L_0x0063
        L_0x005e:
            java.lang.String r3 = "开始上传"
            r2.add(r3)
        L_0x0063:
            java.lang.String r3 = "删除"
            r2.add(r3)
            java.lang.String r3 = "取消"
            r2.add(r3)
            com.niming.framework.widget.dialog.AlertSheetDialogFragment3$b r3 = new com.niming.framework.widget.dialog.AlertSheetDialogFragment3$b
            r3.<init>()
            r5 = 1
            com.niming.framework.widget.dialog.AlertSheetDialogFragment3$b r3 = r3.a(r5)
            com.niming.framework.widget.dialog.AlertSheetDialogFragment3$b r3 = r3.b(r5)
            com.niming.framework.widget.dialog.AlertSheetDialogFragment3$b r3 = r3.a(r2)
            com.niming.framework.widget.dialog.AlertSheetDialogFragment3 r3 = r3.a()
            com.niming.weipa.ui.profile.widget.k$b r5 = new com.niming.weipa.ui.profile.widget.k$b
            r5.<init>(r2, r4)
            com.niming.framework.widget.dialog.AlertSheetDialogFragment3 r2 = r3.a(r5)
            android.content.Context r3 = r1.d()
            android.app.Activity r3 = (android.app.Activity) r3
            r2.c(r3)
            goto L_0x0099
        L_0x0096:
            r1.a(r4)
        L_0x0099:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.niming.weipa.ui.profile.widget.k.a(com.chad.library.adapter.base.viewholder.BaseViewHolder, android.view.View, com.niming.weipa.model.WordManagerModel, int):void");
    }

    public final void a(@NotNull WordManagerModel data) {
        Intrinsics.checkParameterIsNotNull(data, "data");
        int check = data.getCheck();
        if (check == 1) {
            a(data.getId(), data);
        } else if (check != 3) {
            ToastUtils.c("审核通过才可播放", new Object[0]);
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
                File a2 = a0.a(d());
                Intrinsics.checkExpressionValueIsNotNull(a2, "StorageUtils.getCacheDirectory(context)");
                sb.append(a2.getPath());
                sb.append("/item/aas.mp4");
                String sb2 = sb.toString();
                LogUtils.b("savePath = " + sb2);
                PostWork postWork4 = data.getPostWork();
                Intrinsics.checkExpressionValueIsNotNull(postWork4, "data.postWork");
                if (com.blankj.utilcode.util.a0.a(postWork4.getLocalVideo(), sb2)) {
                    PlayVideoActivity.s0.a(d(), videoInfo2);
                    return;
                }
                return;
            }
            ToastUtils.c("播放失败", new Object[0]);
        }
    }

    public final void a(int i, @NotNull WordManagerModel data) {
        Intrinsics.checkParameterIsNotNull(data, "data");
        com.niming.weipa.e.c.b().G(i, new c(data));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(String str, WordManagerModel wordManagerModel) {
        AlterDialogFragment b2 = AlterDialogFragment.z0.a(str, "删除", "取消").b(new d(wordManagerModel));
        Context d2 = d();
        if (d2 != null) {
            b2.show(((FragmentActivity) d2).getSupportFragmentManager(), "AlterDialogFragment");
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
    }
}
