package com.niming.weipa.ui.profile.widget;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.blankj.utilcode.util.ToastUtils;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.niming.framework.b.g;
import com.niming.framework.base.BaseAdapterView;
import com.niming.framework.base.BaseView;
import com.niming.framework.basedb.h;
import com.niming.framework.net.Result;
import com.niming.framework.widget.dialog.AlertSheetDialogFragment3;
import com.niming.weipa.R;
import com.niming.weipa.db.PostWorkUtil;
import com.niming.weipa.model.PostWork;
import com.niming.weipa.model.VideoDetails;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.model.WordManagerModel;
import com.niming.weipa.notice.AlterDialogFragment;
import com.niming.weipa.ui.focus_on.activity.VideoDetailActivity;
import com.niming.weipa.ui.record_video.activity.PlayVideoActivity;
import com.niming.weipa.ui.record_video.activity.PostVideoActivity;
import com.niming.weipa.utils.NumericFormatUtils;
import com.niming.weipa.utils.b0;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;

/* compiled from: WorkManagerItemView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0002J\u000e\u0010\t\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0002J\u000e\u0010\n\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0002J\b\u0010\u000b\u001a\u00020\fH\u0014J\b\u0010\r\u001a\u00020\u0007H\u0014J\u000e\u0010\u000e\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0002J\u0012\u0010\u000f\u001a\u00020\u00072\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J\u000e\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\fJ\u000e\u0010\u0014\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0002J\u0018\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\b\u001a\u00020\u0002H\u0002J\b\u0010\u0018\u001a\u00020\u0007H\u0014J\u000e\u0010\u0019\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0002¨\u0006\u001a"}, d2 = {"Lcom/niming/weipa/ui/profile/widget/WorkManagerItemView;", "Lcom/niming/framework/base/BaseAdapterView;", "Lcom/niming/weipa/model/WordManagerModel;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "clickAvatar", "", "data", "clickDialogDelete", "deleteRemoteWork", "getViewRes", "", "initView", "localState", "onClick", "v", "Landroid/view/View;", "playRemoteVideoById", "videoId", "renderRemoteUI", "showCheckOptionAlterDialog", FirebaseAnalytics.b.N, "", "update", "uploadState", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public final class WorkManagerItemView extends BaseAdapterView<WordManagerModel> {
    private HashMap o0;

    /* compiled from: WorkManagerItemView.kt */
    /* loaded from: classes2.dex */
    public static final class a extends com.niming.weipa.e.a {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ WordManagerModel f9028b;

        a(WordManagerModel wordManagerModel) {
            this.f9028b = wordManagerModel;
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                ToastUtils.c("操作成功", new Object[0]);
                ((BaseAdapterView) WorkManagerItemView.this).adapter.remove((com.niming.baseadapter.a) this.f9028b);
                ((BaseAdapterView) WorkManagerItemView.this).adapter.notifyDataSetChanged();
                return;
            }
            ToastUtils.c(result.getMessage(), new Object[0]);
        }
    }

    /* compiled from: WorkManagerItemView.kt */
    /* loaded from: classes2.dex */
    static final class b implements AlertSheetDialogFragment3.d {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ ArrayList f9030b;

        b(ArrayList arrayList) {
            this.f9030b = arrayList;
        }

        @Override // com.niming.framework.widget.dialog.AlertSheetDialogFragment3.d
        public final void clickCell(int i) {
            Object obj = this.f9030b.get(i);
            Intrinsics.checkExpressionValueIsNotNull(obj, "temp[position]");
            String str = (String) obj;
            int hashCode = str.hashCode();
            if (hashCode != 747247201) {
                if (hashCode == 1095861701 && str.equals("编辑与发布")) {
                    String string = h.a().c(com.niming.weipa.b.a.t);
                    PostVideoActivity.a aVar = PostVideoActivity.E0;
                    Context context = ((BaseView) WorkManagerItemView.this).context;
                    Intrinsics.checkExpressionValueIsNotNull(context, "context");
                    WordManagerModel data = WorkManagerItemView.c(WorkManagerItemView.this);
                    Intrinsics.checkExpressionValueIsNotNull(data, "data");
                    PostWork postWork = data.getPostWork();
                    Intrinsics.checkExpressionValueIsNotNull(string, "string");
                    aVar.a(context, postWork, Integer.parseInt(string));
                }
            } else if (str.equals("开始上传")) {
                WordManagerModel data2 = WorkManagerItemView.c(WorkManagerItemView.this);
                Intrinsics.checkExpressionValueIsNotNull(data2, "data");
                PostWorkUtil.reStartWork(data2.getPostWork());
            }
        }
    }

    /* compiled from: WorkManagerItemView.kt */
    /* loaded from: classes2.dex */
    public static final class c extends com.niming.weipa.e.a {
        c() {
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
                WordManagerModel data = WorkManagerItemView.c(WorkManagerItemView.this);
                Intrinsics.checkExpressionValueIsNotNull(data, "data");
                videoInfo2.setIs_long(data.getIs_long());
                videoInfo2.setUser(videoDetails.getUser());
                videoInfo2.setDuration(videoDetails.getDuration() / 1000);
                videoInfo2.setPlay(videoDetails.getPlay());
                videoInfo2.setHot(videoDetails.getHot());
                ArrayList<VideoInfo2> arrayList = new ArrayList<>();
                arrayList.add(videoInfo2);
                WordManagerModel data2 = WorkManagerItemView.c(WorkManagerItemView.this);
                Intrinsics.checkExpressionValueIsNotNull(data2, "data");
                if (data2.getIs_long() == 1) {
                    VideoDetailActivity.a aVar = VideoDetailActivity.C0;
                    Context context = ((BaseView) WorkManagerItemView.this).context;
                    Intrinsics.checkExpressionValueIsNotNull(context, "context");
                    VideoDetailActivity.a.a(aVar, context, videoInfo2, 0, 4, null);
                    return;
                }
                com.niming.weipa.utils.b bVar = com.niming.weipa.utils.b.f9284a;
                Context context2 = ((BaseView) WorkManagerItemView.this).context;
                Intrinsics.checkExpressionValueIsNotNull(context2, "context");
                bVar.a(context2, arrayList, 0, true);
                return;
            }
            ToastUtils.c(result.getMessage(), new Object[0]);
        }
    }

    /* compiled from: WorkManagerItemView.kt */
    /* loaded from: classes2.dex */
    public static final class d implements AlterDialogFragment.b {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ WordManagerModel f9033b;

        d(WordManagerModel wordManagerModel) {
            this.f9033b = wordManagerModel;
        }

        @Override // com.niming.weipa.notice.AlterDialogFragment.b
        public void a() {
        }

        @Override // com.niming.weipa.notice.AlterDialogFragment.b
        public void b() {
            WorkManagerItemView.this.b(this.f9033b);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: WorkManagerItemView.kt */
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WorkManagerItemView(@NotNull Context context) {
        super(context);
        Intrinsics.checkParameterIsNotNull(context, "context");
    }

    public static final /* synthetic */ WordManagerModel c(WorkManagerItemView workManagerItemView) {
        return (WordManagerModel) workManagerItemView.data;
    }

    public View a(int i) {
        if (this.o0 == null) {
            this.o0 = new HashMap();
        }
        View view = (View) this.o0.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.o0.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    public void a() {
        HashMap hashMap = this.o0;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    public final void d(@NotNull WordManagerModel data) {
        Intrinsics.checkParameterIsNotNull(data, "data");
        PostWork postWork = data.getPostWork();
        if (postWork != null) {
            if (postWork == null) {
                Intrinsics.throwNpe();
            }
            ProgressBar progressBar = (ProgressBar) a(R.id.progressBar);
            Intrinsics.checkExpressionValueIsNotNull(progressBar, "progressBar");
            progressBar.setVisibility(8);
            TextView tvPlayNum = (TextView) a(R.id.tvPlayNum);
            Intrinsics.checkExpressionValueIsNotNull(tvPlayNum, "tvPlayNum");
            tvPlayNum.setVisibility(4);
            TextView tvLikeNum = (TextView) a(R.id.tvLikeNum);
            Intrinsics.checkExpressionValueIsNotNull(tvLikeNum, "tvLikeNum");
            tvLikeNum.setVisibility(4);
            TextView tvProgressState = (TextView) a(R.id.tvProgressState);
            Intrinsics.checkExpressionValueIsNotNull(tvProgressState, "tvProgressState");
            tvProgressState.setVisibility(8);
            TextView tvState = (TextView) a(R.id.tvState);
            Intrinsics.checkExpressionValueIsNotNull(tvState, "tvState");
            tvState.setVisibility(0);
            TextView tvTitle = (TextView) a(R.id.tvTitle);
            Intrinsics.checkExpressionValueIsNotNull(tvTitle, "tvTitle");
            tvTitle.setVisibility(0);
            ImageView ivCover = (ImageView) a(R.id.ivCover);
            Intrinsics.checkExpressionValueIsNotNull(ivCover, "ivCover");
            ivCover.setVisibility(0);
            TextView tvDuration = (TextView) a(R.id.tvDuration);
            Intrinsics.checkExpressionValueIsNotNull(tvDuration, "tvDuration");
            tvDuration.setVisibility(0);
            TextView tvTitle2 = (TextView) a(R.id.tvTitle);
            Intrinsics.checkExpressionValueIsNotNull(tvTitle2, "tvTitle");
            tvTitle2.setText(postWork.getContent());
            com.niming.weipa.c.a.e(this.context, postWork.getLocalCover(), (ImageView) a(R.id.ivCover));
            TextView tvDuration2 = (TextView) a(R.id.tvDuration);
            Intrinsics.checkExpressionValueIsNotNull(tvDuration2, "tvDuration");
            tvDuration2.setText(b0.c(postWork.getDuration()));
            PostWork postWork2 = data.getPostWork();
            Intrinsics.checkExpressionValueIsNotNull(postWork2, "data.postWork");
            int status = postWork2.getStatus();
            if (status == -2) {
                Context context = this.context;
                Intrinsics.checkExpressionValueIsNotNull(context, "context");
                ((TextView) a(R.id.tvState)).setTextColor(context.getResources().getColor(com.wechat.zeroone_twenty_five_0125.R.color.clearBlue2));
                TextView tvState2 = (TextView) a(R.id.tvState);
                Intrinsics.checkExpressionValueIsNotNull(tvState2, "tvState");
                tvState2.setText("草稿");
            } else if (status == -1) {
                Context context2 = this.context;
                Intrinsics.checkExpressionValueIsNotNull(context2, "context");
                ((TextView) a(R.id.tvState)).setTextColor(context2.getResources().getColor(com.wechat.zeroone_twenty_five_0125.R.color.clearBlue2));
                TextView tvState3 = (TextView) a(R.id.tvState);
                Intrinsics.checkExpressionValueIsNotNull(tvState3, "tvState");
                tvState3.setText("等待上传");
            } else if (status == 2) {
                Context context3 = this.context;
                Intrinsics.checkExpressionValueIsNotNull(context3, "context");
                ((TextView) a(R.id.tvState)).setTextColor(context3.getResources().getColor(com.wechat.zeroone_twenty_five_0125.R.color.color_red));
                TextView tvState4 = (TextView) a(R.id.tvState);
                Intrinsics.checkExpressionValueIsNotNull(tvState4, "tvState");
                tvState4.setText("上传成功");
            } else if (status == 3) {
                Context context4 = this.context;
                Intrinsics.checkExpressionValueIsNotNull(context4, "context");
                ((TextView) a(R.id.tvState)).setTextColor(context4.getResources().getColor(com.wechat.zeroone_twenty_five_0125.R.color.color_red));
                TextView tvState5 = (TextView) a(R.id.tvState);
                Intrinsics.checkExpressionValueIsNotNull(tvState5, "tvState");
                tvState5.setText("上传失败");
            }
        }
    }

    public final void e(@NotNull WordManagerModel data) {
        Intrinsics.checkParameterIsNotNull(data, "data");
        com.niming.weipa.c.a.e(this.context, data.getCover(), (ImageView) a(R.id.ivCover));
        TextView tvTitle = (TextView) a(R.id.tvTitle);
        Intrinsics.checkExpressionValueIsNotNull(tvTitle, "tvTitle");
        tvTitle.setText(data.getTitle());
        TextView tvTime = (TextView) a(R.id.tvTime);
        Intrinsics.checkExpressionValueIsNotNull(tvTime, "tvTime");
        tvTime.setText(data.getCreated_at());
        TextView tvDuration = (TextView) a(R.id.tvDuration);
        Intrinsics.checkExpressionValueIsNotNull(tvDuration, "tvDuration");
        tvDuration.setText(b0.c(data.getDuration()));
    }

    /* JADX WARN: Type inference failed for: r7v1, types: [com.niming.weipa.model.PostWork, T] */
    /* JADX WARN: Unknown variable types count: 1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void f(@org.jetbrains.annotations.NotNull com.niming.weipa.model.WordManagerModel r7) {
        /*
            Method dump skipped, instructions count: 406
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.niming.weipa.ui.profile.widget.WorkManagerItemView.f(com.niming.weipa.model.WordManagerModel):void");
    }

    @Override // com.niming.framework.base.BaseView
    protected int getViewRes() {
        return com.wechat.zeroone_twenty_five_0125.R.layout.item_view_work_manager_child;
    }

    @Override // com.niming.framework.base.BaseView
    protected void initView() {
        ((ImageView) a(R.id.ivMenu)).setOnClickListener(this);
        ((ImageView) a(R.id.ivCover)).setOnClickListener(this);
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x008c, code lost:
        if (r0.getStatus() == 3) goto L_0x008e;
     */
    @Override // com.niming.framework.base.BaseView, android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onClick(@org.jetbrains.annotations.Nullable android.view.View r5) {
        /*
            r4 = this;
            super.onClick(r5)
            if (r5 == 0) goto L_0x000e
            int r5 = r5.getId()
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            goto L_0x000f
        L_0x000e:
            r5 = 0
        L_0x000f:
            r0 = 2131296713(0x7f0901c9, float:1.821135E38)
            java.lang.String r1 = "data"
            if (r5 != 0) goto L_0x0017
            goto L_0x0029
        L_0x0017:
            int r2 = r5.intValue()
            if (r2 != r0) goto L_0x0029
            T r5 = r4.data
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r5, r1)
            com.niming.weipa.model.WordManagerModel r5 = (com.niming.weipa.model.WordManagerModel) r5
            r4.a(r5)
            goto L_0x00be
        L_0x0029:
            r0 = 2131296745(0x7f0901e9, float:1.8211415E38)
            if (r5 != 0) goto L_0x0030
            goto L_0x00be
        L_0x0030:
            int r5 = r5.intValue()
            if (r5 != r0) goto L_0x00be
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            T r0 = r4.data
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r0, r1)
            com.niming.weipa.model.WordManagerModel r0 = (com.niming.weipa.model.WordManagerModel) r0
            com.niming.weipa.model.PostWork r0 = r0.getPostWork()
            if (r0 == 0) goto L_0x0093
            T r0 = r4.data
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r0, r1)
            com.niming.weipa.model.WordManagerModel r0 = (com.niming.weipa.model.WordManagerModel) r0
            com.niming.weipa.model.PostWork r0 = r0.getPostWork()
            java.lang.String r2 = "data.postWork"
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r0, r2)
            int r0 = r0.getStatus()
            r3 = -2
            if (r0 != r3) goto L_0x0064
            java.lang.String r0 = "编辑与发布"
            r5.add(r0)
        L_0x0064:
            T r0 = r4.data
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r0, r1)
            com.niming.weipa.model.WordManagerModel r0 = (com.niming.weipa.model.WordManagerModel) r0
            com.niming.weipa.model.PostWork r0 = r0.getPostWork()
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r0, r2)
            int r0 = r0.getStatus()
            r3 = -1
            if (r0 == r3) goto L_0x008e
            T r0 = r4.data
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r0, r1)
            com.niming.weipa.model.WordManagerModel r0 = (com.niming.weipa.model.WordManagerModel) r0
            com.niming.weipa.model.PostWork r0 = r0.getPostWork()
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r0, r2)
            int r0 = r0.getStatus()
            r1 = 3
            if (r0 != r1) goto L_0x0093
        L_0x008e:
            java.lang.String r0 = "开始上传"
            r5.add(r0)
        L_0x0093:
            java.lang.String r0 = "取消"
            r5.add(r0)
            com.niming.framework.widget.dialog.AlertSheetDialogFragment3$b r0 = new com.niming.framework.widget.dialog.AlertSheetDialogFragment3$b
            r0.<init>()
            r1 = 1
            com.niming.framework.widget.dialog.AlertSheetDialogFragment3$b r0 = r0.a(r1)
            com.niming.framework.widget.dialog.AlertSheetDialogFragment3$b r0 = r0.b(r1)
            com.niming.framework.widget.dialog.AlertSheetDialogFragment3$b r0 = r0.a(r5)
            com.niming.framework.widget.dialog.AlertSheetDialogFragment3 r0 = r0.a()
            com.niming.weipa.ui.profile.widget.WorkManagerItemView$b r1 = new com.niming.weipa.ui.profile.widget.WorkManagerItemView$b
            r1.<init>(r5)
            com.niming.framework.widget.dialog.AlertSheetDialogFragment3 r5 = r0.a(r1)
            android.content.Context r0 = r4.context
            android.app.Activity r0 = (android.app.Activity) r0
            r5.c(r0)
        L_0x00be:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.niming.weipa.ui.profile.widget.WorkManagerItemView.onClick(android.view.View):void");
    }

    @Override // com.niming.framework.base.BaseView
    protected void update() {
        T data = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data, "data");
        if (((WordManagerModel) data).getIs_long() == 1) {
            TextView tvVideoType = (TextView) a(R.id.tvVideoType);
            Intrinsics.checkExpressionValueIsNotNull(tvVideoType, "tvVideoType");
            tvVideoType.setText("长视频");
        } else {
            TextView tvVideoType2 = (TextView) a(R.id.tvVideoType);
            Intrinsics.checkExpressionValueIsNotNull(tvVideoType2, "tvVideoType");
            tvVideoType2.setText("短视频");
        }
        ImageView ivMenu = (ImageView) a(R.id.ivMenu);
        Intrinsics.checkExpressionValueIsNotNull(ivMenu, "ivMenu");
        ivMenu.setVisibility(4);
        T data2 = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data2, "data");
        int check = ((WordManagerModel) data2).getCheck();
        if (check == 0) {
            T data3 = this.data;
            Intrinsics.checkExpressionValueIsNotNull(data3, "data");
            e((WordManagerModel) data3);
            ProgressBar progressBar = (ProgressBar) a(R.id.progressBar);
            Intrinsics.checkExpressionValueIsNotNull(progressBar, "progressBar");
            progressBar.setVisibility(8);
            TextView tvPlayNum = (TextView) a(R.id.tvPlayNum);
            Intrinsics.checkExpressionValueIsNotNull(tvPlayNum, "tvPlayNum");
            tvPlayNum.setVisibility(4);
            TextView tvLikeNum = (TextView) a(R.id.tvLikeNum);
            Intrinsics.checkExpressionValueIsNotNull(tvLikeNum, "tvLikeNum");
            tvLikeNum.setVisibility(4);
            TextView tvProgressState = (TextView) a(R.id.tvProgressState);
            Intrinsics.checkExpressionValueIsNotNull(tvProgressState, "tvProgressState");
            tvProgressState.setVisibility(8);
            TextView tvState = (TextView) a(R.id.tvState);
            Intrinsics.checkExpressionValueIsNotNull(tvState, "tvState");
            tvState.setVisibility(0);
            TextView tvState2 = (TextView) a(R.id.tvState);
            Intrinsics.checkExpressionValueIsNotNull(tvState2, "tvState");
            tvState2.setText("审核中");
            Context context = this.context;
            Intrinsics.checkExpressionValueIsNotNull(context, "context");
            ((TextView) a(R.id.tvState)).setTextColor(context.getResources().getColor(com.wechat.zeroone_twenty_five_0125.R.color.clearBlue2));
        } else if (check == 1) {
            T data4 = this.data;
            Intrinsics.checkExpressionValueIsNotNull(data4, "data");
            e((WordManagerModel) data4);
            ProgressBar progressBar2 = (ProgressBar) a(R.id.progressBar);
            Intrinsics.checkExpressionValueIsNotNull(progressBar2, "progressBar");
            progressBar2.setVisibility(8);
            TextView tvPlayNum2 = (TextView) a(R.id.tvPlayNum);
            Intrinsics.checkExpressionValueIsNotNull(tvPlayNum2, "tvPlayNum");
            tvPlayNum2.setVisibility(0);
            TextView tvLikeNum2 = (TextView) a(R.id.tvLikeNum);
            Intrinsics.checkExpressionValueIsNotNull(tvLikeNum2, "tvLikeNum");
            tvLikeNum2.setVisibility(0);
            TextView tvIncomeNum = (TextView) a(R.id.tvIncomeNum);
            Intrinsics.checkExpressionValueIsNotNull(tvIncomeNum, "tvIncomeNum");
            tvIncomeNum.setVisibility(0);
            TextView tvState3 = (TextView) a(R.id.tvState);
            Intrinsics.checkExpressionValueIsNotNull(tvState3, "tvState");
            tvState3.setVisibility(4);
            TextView tvProgressState2 = (TextView) a(R.id.tvProgressState);
            Intrinsics.checkExpressionValueIsNotNull(tvProgressState2, "tvProgressState");
            tvProgressState2.setVisibility(8);
            TextView tvPlayNum3 = (TextView) a(R.id.tvPlayNum);
            Intrinsics.checkExpressionValueIsNotNull(tvPlayNum3, "tvPlayNum");
            StringBuilder sb = new StringBuilder();
            sb.append("播放量：");
            T data5 = this.data;
            Intrinsics.checkExpressionValueIsNotNull(data5, "data");
            sb.append(((WordManagerModel) data5).getPlay());
            tvPlayNum3.setText(sb.toString());
            TextView tvLikeNum3 = (TextView) a(R.id.tvLikeNum);
            Intrinsics.checkExpressionValueIsNotNull(tvLikeNum3, "tvLikeNum");
            StringBuilder sb2 = new StringBuilder();
            sb2.append("点赞：");
            T data6 = this.data;
            Intrinsics.checkExpressionValueIsNotNull(data6, "data");
            sb2.append(((WordManagerModel) data6).getLike());
            tvLikeNum3.setText(sb2.toString());
            TextView tvIncomeNum2 = (TextView) a(R.id.tvIncomeNum);
            Intrinsics.checkExpressionValueIsNotNull(tvIncomeNum2, "tvIncomeNum");
            StringBuilder sb3 = new StringBuilder();
            sb3.append("销量：");
            T data7 = this.data;
            Intrinsics.checkExpressionValueIsNotNull(data7, "data");
            sb3.append(NumericFormatUtils.a(String.valueOf(((WordManagerModel) data7).getBuy_video_count())));
            tvIncomeNum2.setText(sb3.toString());
        } else if (check == 2) {
            T data8 = this.data;
            Intrinsics.checkExpressionValueIsNotNull(data8, "data");
            e((WordManagerModel) data8);
            ProgressBar progressBar3 = (ProgressBar) a(R.id.progressBar);
            Intrinsics.checkExpressionValueIsNotNull(progressBar3, "progressBar");
            progressBar3.setVisibility(8);
            TextView tvPlayNum4 = (TextView) a(R.id.tvPlayNum);
            Intrinsics.checkExpressionValueIsNotNull(tvPlayNum4, "tvPlayNum");
            tvPlayNum4.setVisibility(4);
            TextView tvLikeNum4 = (TextView) a(R.id.tvLikeNum);
            Intrinsics.checkExpressionValueIsNotNull(tvLikeNum4, "tvLikeNum");
            tvLikeNum4.setVisibility(4);
            TextView tvProgressState3 = (TextView) a(R.id.tvProgressState);
            Intrinsics.checkExpressionValueIsNotNull(tvProgressState3, "tvProgressState");
            tvProgressState3.setVisibility(8);
            TextView tvState4 = (TextView) a(R.id.tvState);
            Intrinsics.checkExpressionValueIsNotNull(tvState4, "tvState");
            tvState4.setVisibility(0);
            TextView tvState5 = (TextView) a(R.id.tvState);
            Intrinsics.checkExpressionValueIsNotNull(tvState5, "tvState");
            tvState5.setText("未通过");
            Context context2 = this.context;
            Intrinsics.checkExpressionValueIsNotNull(context2, "context");
            ((TextView) a(R.id.tvState)).setTextColor(context2.getResources().getColor(com.wechat.zeroone_twenty_five_0125.R.color.color_red));
        } else if (check == 3) {
            T data9 = this.data;
            Intrinsics.checkExpressionValueIsNotNull(data9, "data");
            PostWork postWork = ((WordManagerModel) data9).getPostWork();
            Intrinsics.checkExpressionValueIsNotNull(postWork, "postWork");
            int status = postWork.getStatus();
            if (status == -2) {
                T data10 = this.data;
                Intrinsics.checkExpressionValueIsNotNull(data10, "data");
                d((WordManagerModel) data10);
            } else if (status == -1) {
                T data11 = this.data;
                Intrinsics.checkExpressionValueIsNotNull(data11, "data");
                d((WordManagerModel) data11);
            } else if (status == 1) {
                T data12 = this.data;
                Intrinsics.checkExpressionValueIsNotNull(data12, "data");
                f((WordManagerModel) data12);
            } else if (status == 2) {
                T data13 = this.data;
                Intrinsics.checkExpressionValueIsNotNull(data13, "data");
                d((WordManagerModel) data13);
            } else if (status == 3) {
                T data14 = this.data;
                Intrinsics.checkExpressionValueIsNotNull(data14, "data");
                d((WordManagerModel) data14);
            }
        }
    }

    public final void b(int i) {
        com.niming.weipa.e.c.b().G(i, new c());
    }

    public final void c(@NotNull WordManagerModel data) {
        Intrinsics.checkParameterIsNotNull(data, "data");
        com.niming.weipa.e.c.b().F(data.getId(), new a(data));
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

    public final void a(@NotNull WordManagerModel data) {
        Intrinsics.checkParameterIsNotNull(data, "data");
        int check = data.getCheck();
        boolean z = true;
        if (check == 1) {
            b(data.getId());
        } else if (check != 3) {
            ToastUtils.c("审核通过才可播放", new Object[0]);
        } else {
            PostWork postWork = data.getPostWork();
            Intrinsics.checkExpressionValueIsNotNull(postWork, "data.postWork");
            String localVideo = postWork.getLocalVideo();
            Intrinsics.checkExpressionValueIsNotNull(localVideo, "data.postWork.localVideo");
            if (localVideo.length() <= 0) {
                z = false;
            }
            if (z) {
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
                PlayVideoActivity.a aVar = PlayVideoActivity.s0;
                Context context = this.context;
                Intrinsics.checkExpressionValueIsNotNull(context, "context");
                aVar.a(context, videoInfo2);
                return;
            }
            ToastUtils.c("播放失败", new Object[0]);
        }
    }

    private final void a(String str, WordManagerModel wordManagerModel) {
        AlterDialogFragment b2 = AlterDialogFragment.z0.a(str, "删除", "取消").b(new d(wordManagerModel));
        Context context = this.context;
        if (context != null) {
            b2.show(((FragmentActivity) context).getSupportFragmentManager(), "AlterDialogFragment");
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
    }
}
