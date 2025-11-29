package com.niming.weipa.p298ui.profile.activity;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alipay.sdk.util.C1708j;
import com.alipay.sdk.widget.C1721d;
import com.blankj.utilcode.util.SizeUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.lzy.okgo.model.Progress;
import com.niming.baseadapter.BaseAdapter;
import com.niming.framework.net.Result;
import com.niming.framework.p291a.C5132b;
import com.niming.framework.p291a.JSONUtil;
import com.niming.framework.widget.TitleView;
import com.niming.framework.widget.XRefreshLayout;
import com.niming.framework.widget.XTextView;
import com.niming.weipa.C5205R;
import com.niming.weipa.base.BaseActivity;
import com.niming.weipa.model.VideoHistoryListModel;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.notice.AlterDialogFragment;
import com.niming.weipa.p296d.AbsHttpCallback;
import com.niming.weipa.p296d.HttpHelper2;
import com.niming.weipa.p298ui.focus_on.activity.VideoDetailActivity;
import com.niming.weipa.p298ui.profile.adapter.HistoryAdapter;
import com.niming.weipa.p298ui.profile.widget.CheckVideoTypeMenu;
import com.niming.weipa.utils.ActivityJumpUtil;
import com.niming.weipa.utils.C6545i;
import com.niming.weipa.utils.CommonExt;
import com.niming.weipa.widget.SpaceViewItemLine;
import com.scwang.smartrefresh.layout.p317a.RefreshLayout;
import com.scwang.smartrefresh.layout.p318b.AbstractC6691b;
import com.scwang.smartrefresh.layout.p318b.OnRefreshListener;
import com.wechat.gogogo_0423.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: HistoryActivity.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\b\u001a\u00020\tH\u0002J\u0016\u0010\n\u001a\u00020\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0002J\b\u0010\u000f\u001a\u00020\tH\u0016J\b\u0010\u0010\u001a\u00020\u000bH\u0002J\b\u0010\u0011\u001a\u00020\u000bH\u0002J\b\u0010\u0012\u001a\u00020\u000bH\u0002J\b\u0010\u0013\u001a\u00020\u000bH\u0002J\u0012\u0010\u0014\u001a\u00020\u000b2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0016J\b\u0010\u0017\u001a\u00020\u000bH\u0002J\u0010\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u001aH\u0002J\b\u0010\u001b\u001a\u00020\u000bH\u0002J\u0010\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u0006H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001f"}, m3940d2 = {"Lcom/niming/weipa/ui/profile/activity/HistoryActivity;", "Lcom/niming/weipa/base/BaseActivity;", "()V", "adapter", "Lcom/niming/weipa/ui/profile/adapter/HistoryAdapter;", "currentTitle", "", "is_long", "countChooseItem", "", "filterData", "", "datas", "", "Lcom/niming/weipa/model/VideoHistoryListModel;", "getViewRes", "initMean", "initRecyclerView", "initRefreshView", "initTitle", "initView", "savedInstanceState", "Landroid/os/Bundle;", "renderDeleteUI", "switchEditUI", "isEdit", "", "videoHistoryList", "videoHistoryRemove", "video_ids", "Companion", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.profile.activity.HistoryActivity */
/* loaded from: classes2.dex */
public final class HistoryActivity extends BaseActivity {

    /* renamed from: a */
    public static final C5987a f31236a = new C5987a(null);

    /* renamed from: c */
    private HistoryAdapter f31238c;

    /* renamed from: e */
    private HashMap f31240e;

    /* renamed from: b */
    private String f31237b = "";

    /* renamed from: d */
    private String f31239d = "";

    @JvmStatic
    /* renamed from: a */
    public static final void m8508a(@NotNull Context context) {
        f31236a.m8481a(context);
    }

    /* renamed from: a */
    public View m8509a(int i) {
        if (this.f31240e == null) {
            this.f31240e = new HashMap();
        }
        View view = (View) this.f31240e.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.f31240e.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* renamed from: a */
    public void m8510a() {
        HashMap hashMap = this.f31240e;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.niming.framework.base.IActivity
    public int getViewRes() {
        return R.layout.activity_history;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: HistoryActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m3940d2 = {"<anonymous>", "", "it", "", "invoke"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.activity.HistoryActivity$b */
    /* loaded from: classes2.dex */
    public static final class C5988b extends Lambda implements Function1<String, Unit> {
        final /* synthetic */ Ref.ObjectRef $menuData;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5988b(Ref.ObjectRef objectRef) {
            super(1);
            this.$menuData = objectRef;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Unit invoke(String str) {
            m8480a(str);
            return Unit.INSTANCE;
        }

        /* renamed from: a */
        public final void m8480a(@NotNull String it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            HistoryActivity.this.f31239d = "";
            HistoryActivity.this.currentPage = 1;
            if (Intrinsics.areEqual(it, (String) ((ArrayList) this.$menuData.element).get(0))) {
                HistoryActivity.this.f31237b = "";
                HistoryActivity.this.m8483h();
            } else if (Intrinsics.areEqual(it, (String) ((ArrayList) this.$menuData.element).get(1))) {
                HistoryActivity.this.f31237b = "1";
                HistoryActivity.this.m8483h();
            } else if (Intrinsics.areEqual(it, (String) ((ArrayList) this.$menuData.element).get(2))) {
                HistoryActivity.this.f31237b = "0";
                HistoryActivity.this.m8483h();
            }
        }
    }

    /* compiled from: HistoryActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/widget/TextView;", "kotlin.jvm.PlatformType", "invoke"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.activity.HistoryActivity$g */
    /* loaded from: classes2.dex */
    static final class C5993g extends Lambda implements Function1<TextView, Unit> {
        C5993g() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Unit invoke(TextView textView) {
            m8479a(textView);
            return Unit.INSTANCE;
        }

        /* renamed from: a */
        public final void m8479a(TextView textView) {
            if (HistoryActivity.this.m8489e() == HistoryActivity.m8496b(HistoryActivity.this).getData().size()) {
                List<VideoHistoryListModel> data = HistoryActivity.m8496b(HistoryActivity.this).getData();
                Intrinsics.checkExpressionValueIsNotNull(data, "adapter.data");
                for (VideoHistoryListModel it : data) {
                    Intrinsics.checkExpressionValueIsNotNull(it, "it");
                    it.setSelected(false);
                }
            } else {
                List<VideoHistoryListModel> data2 = HistoryActivity.m8496b(HistoryActivity.this).getData();
                Intrinsics.checkExpressionValueIsNotNull(data2, "adapter.data");
                for (VideoHistoryListModel it2 : data2) {
                    Intrinsics.checkExpressionValueIsNotNull(it2, "it");
                    it2.setSelected(true);
                }
            }
            HistoryActivity.this.m8491d();
            HistoryActivity.m8496b(HistoryActivity.this).notifyDataSetHasChanged();
        }
    }

    /* compiled from: HistoryActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/widget/TextView;", "kotlin.jvm.PlatformType", "invoke"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.activity.HistoryActivity$h */
    /* loaded from: classes2.dex */
    static final class C5994h extends Lambda implements Function1<TextView, Unit> {
        C5994h() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Unit invoke(TextView textView) {
            m8478a(textView);
            return Unit.INSTANCE;
        }

        /* renamed from: a */
        public final void m8478a(TextView textView) {
            if (HistoryActivity.this.m8489e() == 0) {
                ToastUtils.m30052a("没有选择需要删除的记录呢", new Object[0]);
            } else {
                AlterDialogFragment.f29350e.m11122a("确定要删除吗", "删除", "取消").m11137b(new AlterDialogFragment.AbstractC5261b() { // from class: com.niming.weipa.ui.profile.activity.HistoryActivity.h.1
                    @Override // com.niming.weipa.notice.AlterDialogFragment.AbstractC5261b
                    /* renamed from: b */
                    public void mo6424b() {
                    }

                    @Override // com.niming.weipa.notice.AlterDialogFragment.AbstractC5261b
                    /* renamed from: a */
                    public void mo6425a() {
                        StringBuilder sb = new StringBuilder();
                        List<VideoHistoryListModel> data = HistoryActivity.m8496b(HistoryActivity.this).getData();
                        Intrinsics.checkExpressionValueIsNotNull(data, "adapter.data");
                        for (VideoHistoryListModel it : data) {
                            Intrinsics.checkExpressionValueIsNotNull(it, "it");
                            if (it.isSelected()) {
                                sb.append(String.valueOf(it.getVid()));
                                sb.append(",");
                            }
                        }
                        if (!TextUtils.isEmpty(sb)) {
                            String substring = sb.substring(0, sb.length() - 1);
                            HistoryActivity historyActivity = HistoryActivity.this;
                            Intrinsics.checkExpressionValueIsNotNull(substring, "substring");
                            historyActivity.m8500a(substring);
                        }
                    }
                }).show(HistoryActivity.this.getSupportFragmentManager(), "AlterDialogFragment");
            }
        }
    }

    /* renamed from: b */
    public static final /* synthetic */ HistoryAdapter m8496b(HistoryActivity historyActivity) {
        HistoryAdapter eVar = historyActivity.f31238c;
        if (eVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        return eVar;
    }

    /* compiled from: HistoryActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007¨\u0006\u0007"}, m3940d2 = {"Lcom/niming/weipa/ui/profile/activity/HistoryActivity$Companion;", "", "()V", TtmlNode.f19458L, "", "context", "Landroid/content/Context;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.activity.HistoryActivity$a */
    /* loaded from: classes2.dex */
    public static final class C5987a {
        private C5987a() {
        }

        public /* synthetic */ C5987a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        /* renamed from: a */
        public final void m8481a(@NotNull Context context) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            context.startActivity(new Intent(context, HistoryActivity.class));
        }
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.IActivity
    public void initView(@Nullable Bundle bundle) {
        super.initView(bundle);
        m8487f();
        m8485g();
        m8494c();
        m8497b();
        setStatusLoading((XRefreshLayout) m8509a(C5205R.C5207id.refreshLayout));
        m8483h();
        m8498a(false);
        C6545i.m6557a((TextView) m8509a(C5205R.C5207id.tvChooseAll), 0L, new C5993g(), 1, null);
        C6545i.m6557a((TextView) m8509a(C5205R.C5207id.tvDelete), 0L, new C5994h(), 1, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: HistoryActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m3940d2 = {"<anonymous>", "", "it", "Lcom/scwang/smartrefresh/layout/api/RefreshLayout;", C1721d.f11583g}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.activity.HistoryActivity$d */
    /* loaded from: classes2.dex */
    public static final class C5990d implements OnRefreshListener {
        C5990d() {
        }

        @Override // com.scwang.smartrefresh.layout.p318b.OnRefreshListener
        /* renamed from: a_ */
        public final void mo5809a_(@NotNull RefreshLayout it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            HistoryActivity.this.currentPage = 1;
            HistoryActivity.this.f31239d = "";
            HistoryActivity.this.m8483h();
        }
    }

    /* renamed from: b */
    private final void m8497b() {
        ((XRefreshLayout) m8509a(C5205R.C5207id.refreshLayout)).mo5849b(new C5990d());
        ((XRefreshLayout) m8509a(C5205R.C5207id.refreshLayout)).mo5851b(new C5991e());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: HistoryActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m3940d2 = {"<anonymous>", "", "it", "Lcom/scwang/smartrefresh/layout/api/RefreshLayout;", "onLoadMore"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.activity.HistoryActivity$e */
    /* loaded from: classes2.dex */
    public static final class C5991e implements AbstractC6691b {
        C5991e() {
        }

        @Override // com.scwang.smartrefresh.layout.p318b.AbstractC6691b
        /* renamed from: a */
        public final void mo5810a(@NotNull RefreshLayout it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            HistoryActivity.this.currentPage++;
            HistoryActivity.this.m8483h();
        }
    }

    /* renamed from: c */
    private final void m8494c() {
        Activity activity = this.activity;
        Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
        this.f31238c = new HistoryAdapter(activity);
        RecyclerView recyclerView = (RecyclerView) m8509a(C5205R.C5207id.recyclerView);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView, "recyclerView");
        HistoryAdapter eVar = this.f31238c;
        if (eVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        recyclerView.setAdapter(eVar);
        RecyclerView recyclerView2 = (RecyclerView) m8509a(C5205R.C5207id.recyclerView);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView2, "recyclerView");
        recyclerView2.setLayoutManager(new LinearLayoutManager(this.activity));
        SpaceViewItemLine fVar = new SpaceViewItemLine(SizeUtils.m30309a(15.0f));
        fVar.m6066a(false);
        fVar.m6065b(true);
        ((RecyclerView) m8509a(C5205R.C5207id.recyclerView)).addItemDecoration(fVar);
        HistoryAdapter eVar2 = this.f31238c;
        if (eVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        eVar2.setOnItemClickListener(new C5989c());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: HistoryActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0006"}, m3940d2 = {"<anonymous>", "", "position", "", Progress.TAG, "id", "onItemClick"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.activity.HistoryActivity$c */
    /* loaded from: classes2.dex */
    public static final class C5989c implements BaseAdapter.AbstractC5107a {
        C5989c() {
        }

        @Override // com.niming.baseadapter.BaseAdapter.AbstractC5107a
        /* renamed from: a */
        public final void mo6818a(int i, int i2, int i3) {
            C5132b b = C5132b.m12191b();
            Intrinsics.checkExpressionValueIsNotNull(b, "ClickUtils.getInstance()");
            if (!b.m12190c()) {
                VideoHistoryListModel videoHistoryListModel = HistoryActivity.m8496b(HistoryActivity.this).getData().get(i);
                Intrinsics.checkExpressionValueIsNotNull(videoHistoryListModel, "adapter.data[position]");
                if (videoHistoryListModel.isEditState()) {
                    VideoHistoryListModel videoHistoryListModel2 = HistoryActivity.m8496b(HistoryActivity.this).getData().get(i);
                    Intrinsics.checkExpressionValueIsNotNull(videoHistoryListModel2, "adapter.data[position]");
                    VideoHistoryListModel videoHistoryListModel3 = HistoryActivity.m8496b(HistoryActivity.this).getData().get(i);
                    Intrinsics.checkExpressionValueIsNotNull(videoHistoryListModel3, "adapter.data[position]");
                    videoHistoryListModel2.setSelected(true ^ videoHistoryListModel3.isSelected());
                    HistoryActivity.this.m8491d();
                    HistoryActivity.m8496b(HistoryActivity.this).notifyItemChanged(i);
                    return;
                }
                VideoHistoryListModel videoHistoryListModel4 = HistoryActivity.m8496b(HistoryActivity.this).getData().get(i);
                Intrinsics.checkExpressionValueIsNotNull(videoHistoryListModel4, "adapter.data[position]");
                if (videoHistoryListModel4.getIs_long() == 1) {
                    VideoDetailActivity.C5539a aVar = VideoDetailActivity.f29995c;
                    Activity activity = HistoryActivity.this.activity;
                    Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
                    VideoHistoryListModel videoHistoryListModel5 = HistoryActivity.m8496b(HistoryActivity.this).getData().get(i);
                    Intrinsics.checkExpressionValueIsNotNull(videoHistoryListModel5, "adapter.data[position]");
                    VideoInfo2 video = videoHistoryListModel5.getVideo();
                    Intrinsics.checkExpressionValueIsNotNull(video, "adapter.data[position].video");
                    VideoHistoryListModel videoHistoryListModel6 = HistoryActivity.m8496b(HistoryActivity.this).getData().get(i);
                    Intrinsics.checkExpressionValueIsNotNull(videoHistoryListModel6, "adapter.data[position]");
                    aVar.m10230a(activity, video, videoHistoryListModel6.getDuration());
                    return;
                }
                ArrayList a = CommonExt.m6539a(new VideoInfo2[0]);
                List<VideoHistoryListModel> data = HistoryActivity.m8496b(HistoryActivity.this).getData();
                Intrinsics.checkExpressionValueIsNotNull(data, "adapter.data");
                for (VideoHistoryListModel it : data) {
                    Intrinsics.checkExpressionValueIsNotNull(it, "it");
                    if (it.getIs_long() == 0) {
                        a.add(it.getVideo());
                    }
                }
                VideoHistoryListModel videoHistoryListModel7 = HistoryActivity.m8496b(HistoryActivity.this).getData().get(i);
                Intrinsics.checkExpressionValueIsNotNull(videoHistoryListModel7, "adapter.data[position]");
                int indexOf = a.indexOf(videoHistoryListModel7.getVideo());
                ActivityJumpUtil bVar = ActivityJumpUtil.f32629a;
                Activity activity2 = HistoryActivity.this.activity;
                Intrinsics.checkExpressionValueIsNotNull(activity2, "activity");
                ActivityJumpUtil.m6605a(bVar, activity2, a, indexOf, false, 8, null);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public final void m8491d() {
        int e = m8489e();
        if (e == 0) {
            TextView tvDelete = (TextView) m8509a(C5205R.C5207id.tvDelete);
            Intrinsics.checkExpressionValueIsNotNull(tvDelete, "tvDelete");
            tvDelete.setText("删除");
            return;
        }
        TextView tvDelete2 = (TextView) m8509a(C5205R.C5207id.tvDelete);
        Intrinsics.checkExpressionValueIsNotNull(tvDelete2, "tvDelete");
        tvDelete2.setText("删除(" + e + ')');
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public final int m8489e() {
        HistoryAdapter eVar = this.f31238c;
        if (eVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        List<VideoHistoryListModel> data = eVar.getData();
        Intrinsics.checkExpressionValueIsNotNull(data, "adapter.data");
        int i = 0;
        for (VideoHistoryListModel it : data) {
            Intrinsics.checkExpressionValueIsNotNull(it, "it");
            if (it.isSelected()) {
                i++;
            }
        }
        return i;
    }

    /* renamed from: f */
    private final void m8487f() {
        initTitle((TitleView) m8509a(C5205R.C5207id.titleView), "观看历史");
        ((TitleView) m8509a(C5205R.C5207id.titleView)).m11733a("编辑", new View$OnClickListenerC5992f());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: HistoryActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.activity.HistoryActivity$f */
    /* loaded from: classes2.dex */
    public static final class View$OnClickListenerC5992f implements View.OnClickListener {
        View$OnClickListenerC5992f() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            TitleView titleView = (TitleView) HistoryActivity.this.m8509a(C5205R.C5207id.titleView);
            Intrinsics.checkExpressionValueIsNotNull(titleView, "titleView");
            XTextView rightText = titleView.getRightText();
            Intrinsics.checkExpressionValueIsNotNull(rightText, "titleView.rightText");
            if (Intrinsics.areEqual(rightText.getText(), "取消")) {
                HistoryActivity.this.m8498a(false);
            } else {
                TitleView titleView2 = (TitleView) HistoryActivity.this.m8509a(C5205R.C5207id.titleView);
                Intrinsics.checkExpressionValueIsNotNull(titleView2, "titleView");
                XTextView rightText2 = titleView2.getRightText();
                Intrinsics.checkExpressionValueIsNotNull(rightText2, "titleView.rightText");
                if (Intrinsics.areEqual(rightText2.getText(), "编辑")) {
                    HistoryActivity.this.m8498a(true);
                }
            }
            HistoryActivity.m8496b(HistoryActivity.this).notifyDataSetHasChanged();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public final void m8498a(boolean z) {
        if (z) {
            TitleView titleView = (TitleView) m8509a(C5205R.C5207id.titleView);
            Intrinsics.checkExpressionValueIsNotNull(titleView, "titleView");
            XTextView rightText = titleView.getRightText();
            Intrinsics.checkExpressionValueIsNotNull(rightText, "titleView.rightText");
            rightText.setText("取消");
        } else {
            TitleView titleView2 = (TitleView) m8509a(C5205R.C5207id.titleView);
            Intrinsics.checkExpressionValueIsNotNull(titleView2, "titleView");
            XTextView rightText2 = titleView2.getRightText();
            Intrinsics.checkExpressionValueIsNotNull(rightText2, "titleView.rightText");
            rightText2.setText("编辑");
        }
        HistoryAdapter eVar = this.f31238c;
        if (eVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        List<VideoHistoryListModel> data = eVar.getData();
        Intrinsics.checkExpressionValueIsNotNull(data, "adapter.data");
        for (VideoHistoryListModel it : data) {
            Intrinsics.checkExpressionValueIsNotNull(it, "it");
            it.setEditState(z);
        }
        if (z) {
            View viewLine1 = m8509a(C5205R.C5207id.viewLine1);
            Intrinsics.checkExpressionValueIsNotNull(viewLine1, "viewLine1");
            viewLine1.setVisibility(0);
            View viewLine2 = m8509a(C5205R.C5207id.viewLine2);
            Intrinsics.checkExpressionValueIsNotNull(viewLine2, "viewLine2");
            viewLine2.setVisibility(0);
            TextView tvChooseAll = (TextView) m8509a(C5205R.C5207id.tvChooseAll);
            Intrinsics.checkExpressionValueIsNotNull(tvChooseAll, "tvChooseAll");
            tvChooseAll.setVisibility(0);
            TextView tvDelete = (TextView) m8509a(C5205R.C5207id.tvDelete);
            Intrinsics.checkExpressionValueIsNotNull(tvDelete, "tvDelete");
            tvDelete.setVisibility(0);
            return;
        }
        View viewLine12 = m8509a(C5205R.C5207id.viewLine1);
        Intrinsics.checkExpressionValueIsNotNull(viewLine12, "viewLine1");
        viewLine12.setVisibility(8);
        View viewLine22 = m8509a(C5205R.C5207id.viewLine2);
        Intrinsics.checkExpressionValueIsNotNull(viewLine22, "viewLine2");
        viewLine22.setVisibility(8);
        TextView tvChooseAll2 = (TextView) m8509a(C5205R.C5207id.tvChooseAll);
        Intrinsics.checkExpressionValueIsNotNull(tvChooseAll2, "tvChooseAll");
        tvChooseAll2.setVisibility(8);
        TextView tvDelete2 = (TextView) m8509a(C5205R.C5207id.tvDelete);
        Intrinsics.checkExpressionValueIsNotNull(tvDelete2, "tvDelete");
        tvDelete2.setVisibility(8);
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [T, java.util.ArrayList] */
    /* renamed from: g */
    private final void m8485g() {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = CommonExt.m6539a("全部", "只看长视频", "只看短视频");
        ((CheckVideoTypeMenu) m8509a(C5205R.C5207id.checkVideoTypeMenu)).m8008a("", (ArrayList) objectRef.element, new C5988b(objectRef));
    }

    /* compiled from: HistoryActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0014¨\u0006\u0007"}, m3940d2 = {"com/niming/weipa/ui/profile/activity/HistoryActivity$videoHistoryList$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onFinish", "", "onSuccess", C1708j.f11548c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.activity.HistoryActivity$i */
    /* loaded from: classes2.dex */
    public static final class C5996i extends AbsHttpCallback {
        C5996i() {
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback, com.lzy.okgo.p280b.AbsCallback, com.lzy.okgo.p280b.Callback
        public void onFinish() {
            super.onFinish();
            ((XRefreshLayout) HistoryActivity.this.m8509a(C5205R.C5207id.refreshLayout)).mo5826q();
            ((XRefreshLayout) HistoryActivity.this.m8509a(C5205R.C5207id.refreshLayout)).mo5828p();
            HistoryActivity.this.setStatusComplete();
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                List parseArray = JSONUtil.m12168b(result.getData(), VideoHistoryListModel.class);
                HistoryActivity historyActivity = HistoryActivity.this;
                Intrinsics.checkExpressionValueIsNotNull(parseArray, "parseArray");
                historyActivity.m8499a(parseArray);
                if (HistoryActivity.this.currentPage == 1) {
                    HistoryActivity.m8496b(HistoryActivity.this).replaceAll(parseArray);
                } else if (parseArray.size() == 0) {
                    HistoryActivity historyActivity2 = HistoryActivity.this;
                    historyActivity2.currentPage--;
                } else {
                    HistoryActivity.m8496b(HistoryActivity.this).replaceAll(parseArray);
                }
            } else {
                ToastUtils.m30052a(result.getMessage(), new Object[0]);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h */
    public final void m8483h() {
        HttpHelper2.m11293a().m11218e(this.f31237b, this.currentPage, new C5996i());
    }

    /* compiled from: HistoryActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0014¨\u0006\u0007"}, m3940d2 = {"com/niming/weipa/ui/profile/activity/HistoryActivity$videoHistoryRemove$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onFinish", "", "onSuccess", C1708j.f11548c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.activity.HistoryActivity$j */
    /* loaded from: classes2.dex */
    public static final class C5997j extends AbsHttpCallback {
        C5997j() {
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback, com.lzy.okgo.p280b.AbsCallback, com.lzy.okgo.p280b.Callback
        public void onFinish() {
            super.onFinish();
            TextView tvDelete = (TextView) HistoryActivity.this.m8509a(C5205R.C5207id.tvDelete);
            Intrinsics.checkExpressionValueIsNotNull(tvDelete, "tvDelete");
            tvDelete.setEnabled(true);
            HistoryActivity.this.m8498a(false);
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                for (VideoHistoryListModel next : HistoryActivity.m8496b(HistoryActivity.this).getData()) {
                    Intrinsics.checkExpressionValueIsNotNull(next, "next");
                    if (next.isSelected()) {
                        HistoryActivity.m8496b(HistoryActivity.this).getData().remove(next);
                    }
                }
                HistoryActivity.m8496b(HistoryActivity.this).notifyDataSetHasChanged();
                return;
            }
            ToastUtils.m30052a(result.getMessage(), new Object[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public final void m8500a(String str) {
        TextView tvDelete = (TextView) m8509a(C5205R.C5207id.tvDelete);
        Intrinsics.checkExpressionValueIsNotNull(tvDelete, "tvDelete");
        tvDelete.setEnabled(false);
        HttpHelper2.m11293a().m11167q(str, new C5997j());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public final void m8499a(List<? extends VideoHistoryListModel> list) {
        for (VideoHistoryListModel videoHistoryListModel : list) {
            if (TextUtils.isEmpty(this.f31239d)) {
                String time_diff_key = videoHistoryListModel.getTime_diff_key();
                Intrinsics.checkExpressionValueIsNotNull(time_diff_key, "it.time_diff_key");
                this.f31239d = time_diff_key;
            } else if (Intrinsics.areEqual(videoHistoryListModel.getTime_diff_key(), this.f31239d)) {
                videoHistoryListModel.setTime_diff_key("");
            } else {
                String time_diff_key2 = videoHistoryListModel.getTime_diff_key();
                Intrinsics.checkExpressionValueIsNotNull(time_diff_key2, "it.time_diff_key");
                this.f31239d = time_diff_key2;
            }
        }
    }
}
