package com.niming.weipa.p298ui.profile.widget;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.alipay.sdk.util.C1708j;
import com.blankj.utilcode.util.ToastUtils;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.niming.baseadapter.BaseAdapter;
import com.niming.framework.base.BaseAdapterView;
import com.niming.framework.basedb.ConfigUtil;
import com.niming.framework.net.Result;
import com.niming.framework.p291a.JSONUtil;
import com.niming.framework.widget.dialog.AlertSheetDialogFragment3;
import com.niming.weipa.C5205R;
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
import com.niming.weipa.utils.NumericFormatUtils;
import com.niming.weipa.utils.TimeUtil;
import com.wechat.gogogo_0423.R;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;

/* compiled from: WorkManagerItemView.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0002J\u000e\u0010\t\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0002J\u000e\u0010\n\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0002J\b\u0010\u000b\u001a\u00020\fH\u0014J\b\u0010\r\u001a\u00020\u0007H\u0014J\u000e\u0010\u000e\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0002J\u0012\u0010\u000f\u001a\u00020\u00072\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J\u000e\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\fJ\u000e\u0010\u0014\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0002J\u0018\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\b\u001a\u00020\u0002H\u0002J\b\u0010\u0018\u001a\u00020\u0007H\u0014J\u000e\u0010\u0019\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0002¨\u0006\u001a"}, m3940d2 = {"Lcom/niming/weipa/ui/profile/widget/WorkManagerItemView;", "Lcom/niming/framework/base/BaseAdapterView;", "Lcom/niming/weipa/model/WordManagerModel;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "clickAvatar", "", "data", "clickDialogDelete", "deleteRemoteWork", "getViewRes", "", "initView", "localState", "onClick", "v", "Landroid/view/View;", "playRemoteVideoById", "videoId", "renderRemoteUI", "showCheckOptionAlterDialog", FirebaseAnalytics.C4375b.f24926N, "", "update", "uploadState", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.profile.widget.WorkManagerItemView */
/* loaded from: classes2.dex */
public final class WorkManagerItemView extends BaseAdapterView<WordManagerModel> {

    /* renamed from: a */
    private HashMap f31616a;

    /* renamed from: a */
    public void m7913a() {
        HashMap hashMap = this.f31616a;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    /* renamed from: b */
    public View m7904b(int i) {
        if (this.f31616a == null) {
            this.f31616a = new HashMap();
        }
        View view = (View) this.f31616a.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.f31616a.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // com.niming.framework.base.BaseView
    protected int getViewRes() {
        return R.layout.item_view_work_manager_child;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WorkManagerItemView(@NotNull Context context) {
        super(context);
        Intrinsics.checkParameterIsNotNull(context, "context");
    }

    /* renamed from: a */
    public static final /* synthetic */ WordManagerModel m7910a(WorkManagerItemView workManagerItemView) {
        return (WordManagerModel) workManagerItemView.data;
    }

    @Override // com.niming.framework.base.BaseView
    protected void initView() {
        WorkManagerItemView workManagerItemView = this;
        ((ImageView) m7904b(C5205R.C5207id.ivMenu)).setOnClickListener(workManagerItemView);
        ((ImageView) m7904b(C5205R.C5207id.ivCover)).setOnClickListener(workManagerItemView);
    }

    @Override // com.niming.framework.base.BaseView
    protected void update() {
        T data = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data, "data");
        if (((WordManagerModel) data).getIs_long() == 1) {
            TextView tvVideoType = (TextView) m7904b(C5205R.C5207id.tvVideoType);
            Intrinsics.checkExpressionValueIsNotNull(tvVideoType, "tvVideoType");
            tvVideoType.setText("长视频");
        } else {
            TextView tvVideoType2 = (TextView) m7904b(C5205R.C5207id.tvVideoType);
            Intrinsics.checkExpressionValueIsNotNull(tvVideoType2, "tvVideoType");
            tvVideoType2.setText("短视频");
        }
        T data2 = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data2, "data");
        switch (((WordManagerModel) data2).getCheck()) {
            case 0:
                T data3 = this.data;
                Intrinsics.checkExpressionValueIsNotNull(data3, "data");
                m7911a((WordManagerModel) data3);
                ProgressBar progressBar = (ProgressBar) m7904b(C5205R.C5207id.progressBar);
                Intrinsics.checkExpressionValueIsNotNull(progressBar, "progressBar");
                progressBar.setVisibility(8);
                TextView tvPlayNum = (TextView) m7904b(C5205R.C5207id.tvPlayNum);
                Intrinsics.checkExpressionValueIsNotNull(tvPlayNum, "tvPlayNum");
                tvPlayNum.setVisibility(4);
                TextView tvLikeNum = (TextView) m7904b(C5205R.C5207id.tvLikeNum);
                Intrinsics.checkExpressionValueIsNotNull(tvLikeNum, "tvLikeNum");
                tvLikeNum.setVisibility(4);
                TextView tvProgressState = (TextView) m7904b(C5205R.C5207id.tvProgressState);
                Intrinsics.checkExpressionValueIsNotNull(tvProgressState, "tvProgressState");
                tvProgressState.setVisibility(8);
                TextView tvState = (TextView) m7904b(C5205R.C5207id.tvState);
                Intrinsics.checkExpressionValueIsNotNull(tvState, "tvState");
                tvState.setVisibility(0);
                TextView tvState2 = (TextView) m7904b(C5205R.C5207id.tvState);
                Intrinsics.checkExpressionValueIsNotNull(tvState2, "tvState");
                tvState2.setText("审核中");
                Context context = this.context;
                Intrinsics.checkExpressionValueIsNotNull(context, "context");
                ((TextView) m7904b(C5205R.C5207id.tvState)).setTextColor(context.getResources().getColor(R.color.clearBlue2));
                return;
            case 1:
                T data4 = this.data;
                Intrinsics.checkExpressionValueIsNotNull(data4, "data");
                m7911a((WordManagerModel) data4);
                ProgressBar progressBar2 = (ProgressBar) m7904b(C5205R.C5207id.progressBar);
                Intrinsics.checkExpressionValueIsNotNull(progressBar2, "progressBar");
                progressBar2.setVisibility(8);
                TextView tvPlayNum2 = (TextView) m7904b(C5205R.C5207id.tvPlayNum);
                Intrinsics.checkExpressionValueIsNotNull(tvPlayNum2, "tvPlayNum");
                tvPlayNum2.setVisibility(0);
                TextView tvLikeNum2 = (TextView) m7904b(C5205R.C5207id.tvLikeNum);
                Intrinsics.checkExpressionValueIsNotNull(tvLikeNum2, "tvLikeNum");
                tvLikeNum2.setVisibility(0);
                TextView tvIncomeNum = (TextView) m7904b(C5205R.C5207id.tvIncomeNum);
                Intrinsics.checkExpressionValueIsNotNull(tvIncomeNum, "tvIncomeNum");
                tvIncomeNum.setVisibility(0);
                TextView tvState3 = (TextView) m7904b(C5205R.C5207id.tvState);
                Intrinsics.checkExpressionValueIsNotNull(tvState3, "tvState");
                tvState3.setVisibility(4);
                TextView tvProgressState2 = (TextView) m7904b(C5205R.C5207id.tvProgressState);
                Intrinsics.checkExpressionValueIsNotNull(tvProgressState2, "tvProgressState");
                tvProgressState2.setVisibility(8);
                TextView tvPlayNum3 = (TextView) m7904b(C5205R.C5207id.tvPlayNum);
                Intrinsics.checkExpressionValueIsNotNull(tvPlayNum3, "tvPlayNum");
                StringBuilder sb = new StringBuilder();
                sb.append("播放量：");
                T data5 = this.data;
                Intrinsics.checkExpressionValueIsNotNull(data5, "data");
                sb.append(((WordManagerModel) data5).getPlay());
                tvPlayNum3.setText(sb.toString());
                TextView tvLikeNum3 = (TextView) m7904b(C5205R.C5207id.tvLikeNum);
                Intrinsics.checkExpressionValueIsNotNull(tvLikeNum3, "tvLikeNum");
                StringBuilder sb2 = new StringBuilder();
                sb2.append("点赞：");
                T data6 = this.data;
                Intrinsics.checkExpressionValueIsNotNull(data6, "data");
                sb2.append(((WordManagerModel) data6).getLike());
                tvLikeNum3.setText(sb2.toString());
                TextView tvIncomeNum2 = (TextView) m7904b(C5205R.C5207id.tvIncomeNum);
                Intrinsics.checkExpressionValueIsNotNull(tvIncomeNum2, "tvIncomeNum");
                StringBuilder sb3 = new StringBuilder();
                sb3.append("销量：");
                T data7 = this.data;
                Intrinsics.checkExpressionValueIsNotNull(data7, "data");
                sb3.append(NumericFormatUtils.m6673a(String.valueOf(((WordManagerModel) data7).getBuy_video_count())));
                tvIncomeNum2.setText(sb3.toString());
                return;
            case 2:
                T data8 = this.data;
                Intrinsics.checkExpressionValueIsNotNull(data8, "data");
                m7911a((WordManagerModel) data8);
                ProgressBar progressBar3 = (ProgressBar) m7904b(C5205R.C5207id.progressBar);
                Intrinsics.checkExpressionValueIsNotNull(progressBar3, "progressBar");
                progressBar3.setVisibility(8);
                TextView tvPlayNum4 = (TextView) m7904b(C5205R.C5207id.tvPlayNum);
                Intrinsics.checkExpressionValueIsNotNull(tvPlayNum4, "tvPlayNum");
                tvPlayNum4.setVisibility(4);
                TextView tvLikeNum4 = (TextView) m7904b(C5205R.C5207id.tvLikeNum);
                Intrinsics.checkExpressionValueIsNotNull(tvLikeNum4, "tvLikeNum");
                tvLikeNum4.setVisibility(4);
                TextView tvProgressState3 = (TextView) m7904b(C5205R.C5207id.tvProgressState);
                Intrinsics.checkExpressionValueIsNotNull(tvProgressState3, "tvProgressState");
                tvProgressState3.setVisibility(8);
                TextView tvState4 = (TextView) m7904b(C5205R.C5207id.tvState);
                Intrinsics.checkExpressionValueIsNotNull(tvState4, "tvState");
                tvState4.setVisibility(0);
                TextView tvState5 = (TextView) m7904b(C5205R.C5207id.tvState);
                Intrinsics.checkExpressionValueIsNotNull(tvState5, "tvState");
                tvState5.setText("未通过");
                Context context2 = this.context;
                Intrinsics.checkExpressionValueIsNotNull(context2, "context");
                ((TextView) m7904b(C5205R.C5207id.tvState)).setTextColor(context2.getResources().getColor(R.color.color_red));
                return;
            case 3:
                T data9 = this.data;
                Intrinsics.checkExpressionValueIsNotNull(data9, "data");
                PostWork postWork = ((WordManagerModel) data9).getPostWork();
                Intrinsics.checkExpressionValueIsNotNull(postWork, "postWork");
                switch (postWork.getStatus()) {
                    case -2:
                        T data10 = this.data;
                        Intrinsics.checkExpressionValueIsNotNull(data10, "data");
                        m7901c((WordManagerModel) data10);
                        return;
                    case -1:
                        T data11 = this.data;
                        Intrinsics.checkExpressionValueIsNotNull(data11, "data");
                        m7901c((WordManagerModel) data11);
                        return;
                    case 0:
                    default:
                        return;
                    case 1:
                        T data12 = this.data;
                        Intrinsics.checkExpressionValueIsNotNull(data12, "data");
                        m7903b((WordManagerModel) data12);
                        return;
                    case 2:
                        T data13 = this.data;
                        Intrinsics.checkExpressionValueIsNotNull(data13, "data");
                        m7901c((WordManagerModel) data13);
                        return;
                    case 3:
                        T data14 = this.data;
                        Intrinsics.checkExpressionValueIsNotNull(data14, "data");
                        m7901c((WordManagerModel) data14);
                        return;
                }
            default:
                return;
        }
    }

    /* renamed from: a */
    public final void m7911a(@NotNull WordManagerModel data) {
        Intrinsics.checkParameterIsNotNull(data, "data");
        ImageLoaderUtils.m11497g(this.context, data.getCover(), (ImageView) m7904b(C5205R.C5207id.ivCover));
        TextView tvTitle = (TextView) m7904b(C5205R.C5207id.tvTitle);
        Intrinsics.checkExpressionValueIsNotNull(tvTitle, "tvTitle");
        tvTitle.setText(data.getTitle());
        TextView tvTime = (TextView) m7904b(C5205R.C5207id.tvTime);
        Intrinsics.checkExpressionValueIsNotNull(tvTime, "tvTime");
        tvTime.setText(data.getCreated_at());
        TextView tvDuration = (TextView) m7904b(C5205R.C5207id.tvDuration);
        Intrinsics.checkExpressionValueIsNotNull(tvDuration, "tvDuration");
        tvDuration.setText(TimeUtil.m6624b(data.getDuration()));
    }

    /* JADX WARN: Type inference failed for: r5v1, types: [com.niming.weipa.model.PostWork, T] */
    /* JADX WARN: Unknown variable types count: 1 */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m7903b(@org.jetbrains.annotations.NotNull com.niming.weipa.model.WordManagerModel r5) {
        /*
            Method dump skipped, instructions count: 432
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.niming.weipa.p298ui.profile.widget.WorkManagerItemView.m7903b(com.niming.weipa.model.WordManagerModel):void");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: WorkManagerItemView.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m3940d2 = {"<anonymous>", "", "run"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.widget.WorkManagerItemView$e */
    /* loaded from: classes2.dex */
    public static final class RunnableC6156e implements Runnable {

        /* renamed from: a */
        final /* synthetic */ Ref.ObjectRef f31624a;

        RunnableC6156e(Ref.ObjectRef objectRef) {
            this.f31624a = objectRef;
        }

        @Override // java.lang.Runnable
        public final void run() {
            PostWorkUtil.deleteWork((PostWork) this.f31624a.element);
        }
    }

    /* renamed from: c */
    public final void m7901c(@NotNull WordManagerModel data) {
        Intrinsics.checkParameterIsNotNull(data, "data");
        PostWork postWork = data.getPostWork();
        if (postWork != null) {
            if (postWork == null) {
                Intrinsics.throwNpe();
            }
            ProgressBar progressBar = (ProgressBar) m7904b(C5205R.C5207id.progressBar);
            Intrinsics.checkExpressionValueIsNotNull(progressBar, "progressBar");
            progressBar.setVisibility(8);
            TextView tvPlayNum = (TextView) m7904b(C5205R.C5207id.tvPlayNum);
            Intrinsics.checkExpressionValueIsNotNull(tvPlayNum, "tvPlayNum");
            tvPlayNum.setVisibility(4);
            TextView tvLikeNum = (TextView) m7904b(C5205R.C5207id.tvLikeNum);
            Intrinsics.checkExpressionValueIsNotNull(tvLikeNum, "tvLikeNum");
            tvLikeNum.setVisibility(4);
            TextView tvProgressState = (TextView) m7904b(C5205R.C5207id.tvProgressState);
            Intrinsics.checkExpressionValueIsNotNull(tvProgressState, "tvProgressState");
            tvProgressState.setVisibility(8);
            TextView tvState = (TextView) m7904b(C5205R.C5207id.tvState);
            Intrinsics.checkExpressionValueIsNotNull(tvState, "tvState");
            tvState.setVisibility(0);
            TextView tvTitle = (TextView) m7904b(C5205R.C5207id.tvTitle);
            Intrinsics.checkExpressionValueIsNotNull(tvTitle, "tvTitle");
            tvTitle.setVisibility(0);
            ImageView ivCover = (ImageView) m7904b(C5205R.C5207id.ivCover);
            Intrinsics.checkExpressionValueIsNotNull(ivCover, "ivCover");
            ivCover.setVisibility(0);
            TextView tvDuration = (TextView) m7904b(C5205R.C5207id.tvDuration);
            Intrinsics.checkExpressionValueIsNotNull(tvDuration, "tvDuration");
            tvDuration.setVisibility(0);
            TextView tvTitle2 = (TextView) m7904b(C5205R.C5207id.tvTitle);
            Intrinsics.checkExpressionValueIsNotNull(tvTitle2, "tvTitle");
            tvTitle2.setText(postWork.getContent());
            ImageLoaderUtils.m11497g(this.context, postWork.getLocalCover(), (ImageView) m7904b(C5205R.C5207id.ivCover));
            TextView tvDuration2 = (TextView) m7904b(C5205R.C5207id.tvDuration);
            Intrinsics.checkExpressionValueIsNotNull(tvDuration2, "tvDuration");
            tvDuration2.setText(TimeUtil.m6624b(postWork.getDuration()));
            PostWork postWork2 = data.getPostWork();
            Intrinsics.checkExpressionValueIsNotNull(postWork2, "data.postWork");
            switch (postWork2.getStatus()) {
                case -2:
                    Context context = this.context;
                    Intrinsics.checkExpressionValueIsNotNull(context, "context");
                    ((TextView) m7904b(C5205R.C5207id.tvState)).setTextColor(context.getResources().getColor(R.color.clearBlue2));
                    TextView tvState2 = (TextView) m7904b(C5205R.C5207id.tvState);
                    Intrinsics.checkExpressionValueIsNotNull(tvState2, "tvState");
                    tvState2.setText("草稿");
                    return;
                case -1:
                    Context context2 = this.context;
                    Intrinsics.checkExpressionValueIsNotNull(context2, "context");
                    ((TextView) m7904b(C5205R.C5207id.tvState)).setTextColor(context2.getResources().getColor(R.color.clearBlue2));
                    TextView tvState3 = (TextView) m7904b(C5205R.C5207id.tvState);
                    Intrinsics.checkExpressionValueIsNotNull(tvState3, "tvState");
                    tvState3.setText("等待上传");
                    return;
                case 0:
                case 1:
                default:
                    return;
                case 2:
                    Context context3 = this.context;
                    Intrinsics.checkExpressionValueIsNotNull(context3, "context");
                    ((TextView) m7904b(C5205R.C5207id.tvState)).setTextColor(context3.getResources().getColor(R.color.color_red));
                    TextView tvState4 = (TextView) m7904b(C5205R.C5207id.tvState);
                    Intrinsics.checkExpressionValueIsNotNull(tvState4, "tvState");
                    tvState4.setText("上传成功");
                    return;
                case 3:
                    Context context4 = this.context;
                    Intrinsics.checkExpressionValueIsNotNull(context4, "context");
                    ((TextView) m7904b(C5205R.C5207id.tvState)).setTextColor(context4.getResources().getColor(R.color.color_red));
                    TextView tvState5 = (TextView) m7904b(C5205R.C5207id.tvState);
                    Intrinsics.checkExpressionValueIsNotNull(tvState5, "tvState");
                    tvState5.setText("上传失败");
                    return;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0098, code lost:
        if (r0.getStatus() == 3) goto L_0x009a;
     */
    @Override // com.niming.framework.base.BaseView, android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onClick(@org.jetbrains.annotations.Nullable android.view.View r3) {
        /*
            r2 = this;
            super.onClick(r3)
            if (r3 == 0) goto L_0x000e
            int r3 = r3.getId()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            goto L_0x000f
        L_0x000e:
            r3 = 0
        L_0x000f:
            r0 = 2131296711(0x7f0901c7, float:1.8211346E38)
            if (r3 != 0) goto L_0x0015
            goto L_0x0029
        L_0x0015:
            int r1 = r3.intValue()
            if (r1 != r0) goto L_0x0029
            T r3 = r2.data
            java.lang.String r0 = "data"
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r3, r0)
            com.niming.weipa.model.WordManagerModel r3 = (com.niming.weipa.model.WordManagerModel) r3
            r2.m7899d(r3)
            goto L_0x00d1
        L_0x0029:
            r0 = 2131296742(0x7f0901e6, float:1.821141E38)
            if (r3 != 0) goto L_0x0030
            goto L_0x00d1
        L_0x0030:
            int r3 = r3.intValue()
            if (r3 != r0) goto L_0x00d1
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            T r0 = r2.data
            java.lang.String r1 = "data"
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r0, r1)
            com.niming.weipa.model.WordManagerModel r0 = (com.niming.weipa.model.WordManagerModel) r0
            com.niming.weipa.model.PostWork r0 = r0.getPostWork()
            if (r0 == 0) goto L_0x009f
            T r0 = r2.data
            java.lang.String r1 = "data"
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r0, r1)
            com.niming.weipa.model.WordManagerModel r0 = (com.niming.weipa.model.WordManagerModel) r0
            com.niming.weipa.model.PostWork r0 = r0.getPostWork()
            java.lang.String r1 = "data.postWork"
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r0, r1)
            int r0 = r0.getStatus()
            r1 = -2
            if (r0 != r1) goto L_0x0068
            java.lang.String r0 = "编辑与发布"
            r3.add(r0)
        L_0x0068:
            T r0 = r2.data
            java.lang.String r1 = "data"
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r0, r1)
            com.niming.weipa.model.WordManagerModel r0 = (com.niming.weipa.model.WordManagerModel) r0
            com.niming.weipa.model.PostWork r0 = r0.getPostWork()
            java.lang.String r1 = "data.postWork"
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r0, r1)
            int r0 = r0.getStatus()
            r1 = -1
            if (r0 == r1) goto L_0x009a
            T r0 = r2.data
            java.lang.String r1 = "data"
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r0, r1)
            com.niming.weipa.model.WordManagerModel r0 = (com.niming.weipa.model.WordManagerModel) r0
            com.niming.weipa.model.PostWork r0 = r0.getPostWork()
            java.lang.String r1 = "data.postWork"
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r0, r1)
            int r0 = r0.getStatus()
            r1 = 3
            if (r0 != r1) goto L_0x009f
        L_0x009a:
            java.lang.String r0 = "开始上传"
            r3.add(r0)
        L_0x009f:
            java.lang.String r0 = "删除"
            r3.add(r0)
            java.lang.String r0 = "取消"
            r3.add(r0)
            com.niming.framework.widget.dialog.AlertSheetDialogFragment3$a r0 = new com.niming.framework.widget.dialog.AlertSheetDialogFragment3$a
            r0.<init>()
            r1 = 1
            com.niming.framework.widget.dialog.AlertSheetDialogFragment3$a r0 = r0.m11597b(r1)
            com.niming.framework.widget.dialog.AlertSheetDialogFragment3$a r0 = r0.m11595c(r1)
            com.niming.framework.widget.dialog.AlertSheetDialogFragment3$a r0 = r0.m11601a(r3)
            com.niming.framework.widget.dialog.AlertSheetDialogFragment3 r0 = r0.m11605a()
            com.niming.weipa.ui.profile.widget.WorkManagerItemView$b r1 = new com.niming.weipa.ui.profile.widget.WorkManagerItemView$b
            r1.<init>(r3)
            com.niming.framework.widget.dialog.AlertSheetDialogFragment3$c r1 = (com.niming.framework.widget.dialog.AlertSheetDialogFragment3.AbstractC5193c) r1
            com.niming.framework.widget.dialog.AlertSheetDialogFragment3 r3 = r0.m11609a(r1)
            android.content.Context r0 = r2.context
            android.app.Activity r0 = (android.app.Activity) r0
            r3.m11611a(r0)
        L_0x00d1:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.niming.weipa.p298ui.profile.widget.WorkManagerItemView.onClick(android.view.View):void");
    }

    /* compiled from: WorkManagerItemView.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m3940d2 = {"<anonymous>", "", "position", "", "clickCell"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.widget.WorkManagerItemView$b */
    /* loaded from: classes2.dex */
    static final class C6153b implements AlertSheetDialogFragment3.AbstractC5193c {

        /* renamed from: b */
        final /* synthetic */ ArrayList f31620b;

        C6153b(ArrayList arrayList) {
            this.f31620b = arrayList;
        }

        @Override // com.niming.framework.widget.dialog.AlertSheetDialogFragment3.AbstractC5193c
        /* renamed from: a */
        public final void mo7594a(int i) {
            Object obj = this.f31620b.get(i);
            Intrinsics.checkExpressionValueIsNotNull(obj, "temp[position]");
            String str = (String) obj;
            int hashCode = str.hashCode();
            if (hashCode != 690244) {
                if (hashCode != 747247201) {
                    if (hashCode == 1095861701 && str.equals("编辑与发布")) {
                        String string = ConfigUtil.m12047a().m12039d(AbstractC5211a.f29102t);
                        PostVideoActivity.C6265a aVar = PostVideoActivity.f31853a;
                        Context context = WorkManagerItemView.this.context;
                        Intrinsics.checkExpressionValueIsNotNull(context, "context");
                        WordManagerModel data = WorkManagerItemView.m7910a(WorkManagerItemView.this);
                        Intrinsics.checkExpressionValueIsNotNull(data, "data");
                        PostWork postWork = data.getPostWork();
                        Intrinsics.checkExpressionValueIsNotNull(string, "string");
                        aVar.m7512a(context, postWork, Integer.parseInt(string));
                    }
                } else if (str.equals("开始上传")) {
                    WordManagerModel data2 = WorkManagerItemView.m7910a(WorkManagerItemView.this);
                    Intrinsics.checkExpressionValueIsNotNull(data2, "data");
                    PostWorkUtil.reStartWork(data2.getPostWork());
                }
            } else if (str.equals("删除")) {
                WorkManagerItemView workManagerItemView = WorkManagerItemView.this;
                WordManagerModel data3 = WorkManagerItemView.m7910a(workManagerItemView);
                Intrinsics.checkExpressionValueIsNotNull(data3, "data");
                workManagerItemView.m7905a("确定要删除吗", data3);
            }
        }
    }

    /* renamed from: d */
    public final void m7899d(@NotNull WordManagerModel data) {
        Intrinsics.checkParameterIsNotNull(data, "data");
        int check = data.getCheck();
        boolean z = true;
        if (check == 1) {
            m7912a(data.getId());
        } else if (check != 3) {
            ToastUtils.m30052a("审核通过才可播放", new Object[0]);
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
                PlayVideoActivity.C6264a aVar = PlayVideoActivity.f31851c;
                Context context = this.context;
                Intrinsics.checkExpressionValueIsNotNull(context, "context");
                aVar.m7533a(context, videoInfo2);
                return;
            }
            ToastUtils.m30052a("播放失败", new Object[0]);
        }
    }

    /* compiled from: WorkManagerItemView.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006"}, m3940d2 = {"com/niming/weipa/ui/profile/widget/WorkManagerItemView$playRemoteVideoById$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onSuccess", "", C1708j.f11548c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.widget.WorkManagerItemView$c */
    /* loaded from: classes2.dex */
    public static final class C6154c extends AbsHttpCallback {
        C6154c() {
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
                WordManagerModel data = WorkManagerItemView.m7910a(WorkManagerItemView.this);
                Intrinsics.checkExpressionValueIsNotNull(data, "data");
                videoInfo2.setIs_long(data.getIs_long());
                videoInfo2.setUser(videoDetails.getUser());
                videoInfo2.setDuration(videoDetails.getDuration() / 1000);
                videoInfo2.setPlay(videoDetails.getPlay());
                videoInfo2.setHot(videoDetails.getHot());
                ArrayList<VideoInfo2> arrayList = new ArrayList<>();
                arrayList.add(videoInfo2);
                WordManagerModel data2 = WorkManagerItemView.m7910a(WorkManagerItemView.this);
                Intrinsics.checkExpressionValueIsNotNull(data2, "data");
                if (data2.getIs_long() == 1) {
                    VideoDetailActivity.C5539a aVar = VideoDetailActivity.f29995c;
                    Context context = WorkManagerItemView.this.context;
                    Intrinsics.checkExpressionValueIsNotNull(context, "context");
                    VideoDetailActivity.C5539a.m10228a(aVar, context, videoInfo2, 0, 4, null);
                    return;
                }
                ActivityJumpUtil bVar = ActivityJumpUtil.f32629a;
                Context context2 = WorkManagerItemView.this.context;
                Intrinsics.checkExpressionValueIsNotNull(context2, "context");
                bVar.m6606a(context2, arrayList, 0, true);
                return;
            }
            ToastUtils.m30052a(result.getMessage(), new Object[0]);
        }
    }

    /* renamed from: a */
    public final void m7912a(int i) {
        HttpHelper2.m11293a().m11195i(i, new C6154c());
    }

    /* renamed from: e */
    public final void m7898e(@NotNull WordManagerModel data) {
        Intrinsics.checkParameterIsNotNull(data, "data");
        if (data.getCheck() != 3) {
            m7897f(data);
            return;
        }
        PostWork postWork = data.getPostWork();
        if (postWork != null) {
            PostWorkUtil.deleteWork(postWork);
        } else {
            ToastUtils.m30052a("操作失败，稍后重试呢", new Object[0]);
        }
    }

    /* compiled from: WorkManagerItemView.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006"}, m3940d2 = {"com/niming/weipa/ui/profile/widget/WorkManagerItemView$deleteRemoteWork$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onSuccess", "", C1708j.f11548c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.widget.WorkManagerItemView$a */
    /* loaded from: classes2.dex */
    public static final class C6152a extends AbsHttpCallback {

        /* renamed from: b */
        final /* synthetic */ WordManagerModel f31618b;

        C6152a(WordManagerModel wordManagerModel) {
            this.f31618b = wordManagerModel;
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                ToastUtils.m30052a("操作成功", new Object[0]);
                WorkManagerItemView.this.adapter.remove((BaseAdapter) this.f31618b);
                WorkManagerItemView.this.adapter.notifyDataSetChanged();
                return;
            }
            ToastUtils.m30052a(result.getMessage(), new Object[0]);
        }
    }

    /* renamed from: f */
    public final void m7897f(@NotNull WordManagerModel data) {
        Intrinsics.checkParameterIsNotNull(data, "data");
        HttpHelper2.m11293a().m11297M(data.getId(), new C6152a(data));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public final void m7905a(String str, WordManagerModel wordManagerModel) {
        AlterDialogFragment b = AlterDialogFragment.f29350e.m11122a(str, "删除", "取消").m11137b(new C6155d(wordManagerModel));
        Context context = this.context;
        if (context != null) {
            b.show(((FragmentActivity) context).getSupportFragmentManager(), "AlterDialogFragment");
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
    }

    /* compiled from: WorkManagerItemView.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\b\u0010\u0004\u001a\u00020\u0003H\u0016¨\u0006\u0005"}, m3940d2 = {"com/niming/weipa/ui/profile/widget/WorkManagerItemView$showCheckOptionAlterDialog$1", "Lcom/niming/weipa/notice/AlterDialogFragment$OnAlterClickListener;", "onCancelClick", "", "onMakeSureClick", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.widget.WorkManagerItemView$d */
    /* loaded from: classes2.dex */
    public static final class C6155d implements AlterDialogFragment.AbstractC5261b {

        /* renamed from: b */
        final /* synthetic */ WordManagerModel f31623b;

        @Override // com.niming.weipa.notice.AlterDialogFragment.AbstractC5261b
        /* renamed from: b */
        public void mo6424b() {
        }

        C6155d(WordManagerModel wordManagerModel) {
            this.f31623b = wordManagerModel;
        }

        @Override // com.niming.weipa.notice.AlterDialogFragment.AbstractC5261b
        /* renamed from: a */
        public void mo6425a() {
            WorkManagerItemView.this.m7898e(this.f31623b);
        }
    }
}
