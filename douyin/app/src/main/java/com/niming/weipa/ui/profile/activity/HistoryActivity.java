package com.niming.weipa.ui.profile.activity;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.ToastUtils;
import com.blankj.utilcode.util.z0;
import com.niming.baseadapter.a;
import com.niming.framework.net.Result;
import com.niming.framework.widget.TitleView;
import com.niming.framework.widget.XRefreshLayout;
import com.niming.framework.widget.XTextView;
import com.niming.weipa.R;
import com.niming.weipa.base.BaseActivity;
import com.niming.weipa.model.VideoHistoryListModel;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.notice.AlterDialogFragment;
import com.niming.weipa.ui.focus_on.activity.VideoDetailActivity;
import com.niming.weipa.ui.profile.widget.CheckVideoTypeMenu;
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
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\b\u001a\u00020\tH\u0002J\u0016\u0010\n\u001a\u00020\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0002J\b\u0010\u000f\u001a\u00020\tH\u0016J\b\u0010\u0010\u001a\u00020\u000bH\u0002J\b\u0010\u0011\u001a\u00020\u000bH\u0002J\b\u0010\u0012\u001a\u00020\u000bH\u0002J\b\u0010\u0013\u001a\u00020\u000bH\u0002J\u0012\u0010\u0014\u001a\u00020\u000b2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0016J\b\u0010\u0017\u001a\u00020\u000bH\u0002J\u0010\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u001aH\u0002J\b\u0010\u001b\u001a\u00020\u000bH\u0002J\u0010\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u0006H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/niming/weipa/ui/profile/activity/HistoryActivity;", "Lcom/niming/weipa/base/BaseActivity;", "()V", "adapter", "Lcom/niming/weipa/ui/profile/adapter/HistoryAdapter;", "currentTitle", "", "is_long", "countChooseItem", "", "filterData", "", "datas", "", "Lcom/niming/weipa/model/VideoHistoryListModel;", "getViewRes", "initMean", "initRecyclerView", "initRefreshView", "initTitle", "initView", "savedInstanceState", "Landroid/os/Bundle;", "renderDeleteUI", "switchEditUI", "isEdit", "", "videoHistoryList", "videoHistoryRemove", "video_ids", "Companion", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public final class HistoryActivity extends BaseActivity {
    public static final a s0 = new a(null);
    private com.niming.weipa.ui.profile.adapter.e p0;
    private HashMap r0;
    private String o0 = "";
    private String q0 = "";

    /* compiled from: HistoryActivity.kt */
    /* loaded from: classes2.dex */
    public static final class a {
        private a() {
        }

        @JvmStatic
        public final void a(@NotNull Context context) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            context.startActivity(new Intent(context, HistoryActivity.class));
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: HistoryActivity.kt */
    /* loaded from: classes2.dex */
    public static final class b extends Lambda implements Function1<String, Unit> {
        final /* synthetic */ Ref.ObjectRef $menuData;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Ref.ObjectRef objectRef) {
            super(1);
            this.$menuData = objectRef;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            invoke2(str);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke  reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull String it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            HistoryActivity.this.q0 = "";
            ((BaseActivity) HistoryActivity.this).currentPage = 1;
            if (Intrinsics.areEqual(it, (String) ((ArrayList) this.$menuData.element).get(0))) {
                HistoryActivity.this.o0 = "";
                HistoryActivity.this.k();
            } else if (Intrinsics.areEqual(it, (String) ((ArrayList) this.$menuData.element).get(1))) {
                HistoryActivity.this.o0 = "1";
                HistoryActivity.this.k();
            } else if (Intrinsics.areEqual(it, (String) ((ArrayList) this.$menuData.element).get(2))) {
                HistoryActivity.this.o0 = "0";
                HistoryActivity.this.k();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: HistoryActivity.kt */
    /* loaded from: classes2.dex */
    public static final class c implements a.b {
        c() {
        }

        @Override // com.niming.baseadapter.a.b
        public final void a(int i, int i2, int i3) {
            com.niming.framework.b.b b2 = com.niming.framework.b.b.b();
            Intrinsics.checkExpressionValueIsNotNull(b2, "ClickUtils.getInstance()");
            if (!b2.a()) {
                VideoHistoryListModel videoHistoryListModel = HistoryActivity.c(HistoryActivity.this).getData().get(i);
                Intrinsics.checkExpressionValueIsNotNull(videoHistoryListModel, "adapter.data[position]");
                if (videoHistoryListModel.isEditState()) {
                    VideoHistoryListModel videoHistoryListModel2 = HistoryActivity.c(HistoryActivity.this).getData().get(i);
                    Intrinsics.checkExpressionValueIsNotNull(videoHistoryListModel2, "adapter.data[position]");
                    VideoHistoryListModel videoHistoryListModel3 = HistoryActivity.c(HistoryActivity.this).getData().get(i);
                    Intrinsics.checkExpressionValueIsNotNull(videoHistoryListModel3, "adapter.data[position]");
                    videoHistoryListModel2.setSelected(!videoHistoryListModel3.isSelected());
                    HistoryActivity.this.j();
                    HistoryActivity.c(HistoryActivity.this).notifyItemChanged(i);
                    return;
                }
                VideoHistoryListModel videoHistoryListModel4 = HistoryActivity.c(HistoryActivity.this).getData().get(i);
                Intrinsics.checkExpressionValueIsNotNull(videoHistoryListModel4, "adapter.data[position]");
                if (videoHistoryListModel4.getIs_long() == 1) {
                    VideoDetailActivity.a aVar = VideoDetailActivity.C0;
                    Activity activity = ((com.niming.framework.base.BaseActivity) HistoryActivity.this).activity;
                    Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
                    VideoHistoryListModel videoHistoryListModel5 = HistoryActivity.c(HistoryActivity.this).getData().get(i);
                    Intrinsics.checkExpressionValueIsNotNull(videoHistoryListModel5, "adapter.data[position]");
                    VideoInfo2 video = videoHistoryListModel5.getVideo();
                    Intrinsics.checkExpressionValueIsNotNull(video, "adapter.data[position].video");
                    VideoHistoryListModel videoHistoryListModel6 = HistoryActivity.c(HistoryActivity.this).getData().get(i);
                    Intrinsics.checkExpressionValueIsNotNull(videoHistoryListModel6, "adapter.data[position]");
                    aVar.a(activity, video, videoHistoryListModel6.getDuration());
                    return;
                }
                ArrayList a2 = com.niming.weipa.utils.j.a(new VideoInfo2[0]);
                List<VideoHistoryListModel> data = HistoryActivity.c(HistoryActivity.this).getData();
                Intrinsics.checkExpressionValueIsNotNull(data, "adapter.data");
                for (VideoHistoryListModel it : data) {
                    Intrinsics.checkExpressionValueIsNotNull(it, "it");
                    if (it.getIs_long() == 0) {
                        a2.add(it.getVideo());
                    }
                }
                VideoHistoryListModel videoHistoryListModel7 = HistoryActivity.c(HistoryActivity.this).getData().get(i);
                Intrinsics.checkExpressionValueIsNotNull(videoHistoryListModel7, "adapter.data[position]");
                int indexOf = a2.indexOf(videoHistoryListModel7.getVideo());
                com.niming.weipa.utils.b bVar = com.niming.weipa.utils.b.f9284a;
                Activity activity2 = ((com.niming.framework.base.BaseActivity) HistoryActivity.this).activity;
                Intrinsics.checkExpressionValueIsNotNull(activity2, "activity");
                com.niming.weipa.utils.b.a(bVar, (Context) activity2, a2, indexOf, false, 8, (Object) null);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: HistoryActivity.kt */
    /* loaded from: classes2.dex */
    public static final class d implements com.scwang.smartrefresh.layout.c.d {
        d() {
        }

        @Override // com.scwang.smartrefresh.layout.c.d
        public final void a(@NotNull com.scwang.smartrefresh.layout.b.j it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            ((BaseActivity) HistoryActivity.this).currentPage = 1;
            HistoryActivity.this.q0 = "";
            HistoryActivity.this.k();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: HistoryActivity.kt */
    /* loaded from: classes2.dex */
    public static final class e implements com.scwang.smartrefresh.layout.c.b {
        e() {
        }

        @Override // com.scwang.smartrefresh.layout.c.b
        public final void b(@NotNull com.scwang.smartrefresh.layout.b.j it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            ((BaseActivity) HistoryActivity.this).currentPage++;
            HistoryActivity.this.k();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: HistoryActivity.kt */
    /* loaded from: classes2.dex */
    public static final class f implements View.OnClickListener {
        f() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            TitleView titleView = (TitleView) HistoryActivity.this.a(R.id.titleView);
            Intrinsics.checkExpressionValueIsNotNull(titleView, "titleView");
            XTextView rightText = titleView.getRightText();
            Intrinsics.checkExpressionValueIsNotNull(rightText, "titleView.rightText");
            if (Intrinsics.areEqual(rightText.getText(), "取消")) {
                HistoryActivity.this.b(false);
            } else {
                TitleView titleView2 = (TitleView) HistoryActivity.this.a(R.id.titleView);
                Intrinsics.checkExpressionValueIsNotNull(titleView2, "titleView");
                XTextView rightText2 = titleView2.getRightText();
                Intrinsics.checkExpressionValueIsNotNull(rightText2, "titleView.rightText");
                if (Intrinsics.areEqual(rightText2.getText(), "编辑")) {
                    HistoryActivity.this.b(true);
                }
            }
            HistoryActivity.c(HistoryActivity.this).notifyDataSetHasChanged();
        }
    }

    /* compiled from: HistoryActivity.kt */
    /* loaded from: classes2.dex */
    static final class g extends Lambda implements Function1<TextView, Unit> {
        g() {
            super(1);
        }

        public final void a(TextView textView) {
            if (HistoryActivity.this.c() == HistoryActivity.c(HistoryActivity.this).getData().size()) {
                List<VideoHistoryListModel> data = HistoryActivity.c(HistoryActivity.this).getData();
                Intrinsics.checkExpressionValueIsNotNull(data, "adapter.data");
                for (VideoHistoryListModel it : data) {
                    Intrinsics.checkExpressionValueIsNotNull(it, "it");
                    it.setSelected(false);
                }
            } else {
                List<VideoHistoryListModel> data2 = HistoryActivity.c(HistoryActivity.this).getData();
                Intrinsics.checkExpressionValueIsNotNull(data2, "adapter.data");
                for (VideoHistoryListModel it2 : data2) {
                    Intrinsics.checkExpressionValueIsNotNull(it2, "it");
                    it2.setSelected(true);
                }
            }
            HistoryActivity.this.j();
            HistoryActivity.c(HistoryActivity.this).notifyDataSetHasChanged();
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(TextView textView) {
            a(textView);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: HistoryActivity.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/widget/TextView;", "kotlin.jvm.PlatformType", "invoke"}, k = 3, mv = {1, 1, 15})
    /* loaded from: classes2.dex */
    static final class h extends Lambda implements Function1<TextView, Unit> {

        /* compiled from: HistoryActivity.kt */
        /* loaded from: classes2.dex */
        public static final class a implements AlterDialogFragment.b {
            a() {
            }

            @Override // com.niming.weipa.notice.AlterDialogFragment.b
            public void a() {
            }

            @Override // com.niming.weipa.notice.AlterDialogFragment.b
            public void b() {
                StringBuilder sb = new StringBuilder();
                List<VideoHistoryListModel> data = HistoryActivity.c(HistoryActivity.this).getData();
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
                    historyActivity.b(substring);
                }
            }
        }

        h() {
            super(1);
        }

        public final void a(TextView textView) {
            if (HistoryActivity.this.c() == 0) {
                ToastUtils.c("没有选择需要删除的记录呢", new Object[0]);
            } else {
                AlterDialogFragment.z0.a("确定要删除吗", "删除", "取消").b(new a()).show(HistoryActivity.this.getSupportFragmentManager(), "AlterDialogFragment");
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(TextView textView) {
            a(textView);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: HistoryActivity.kt */
    /* loaded from: classes2.dex */
    public static final class i extends com.niming.weipa.e.a {
        i() {
        }

        @Override // com.niming.weipa.e.a, c.f.a.e.a, c.f.a.e.c
        public void onFinish() {
            super.onFinish();
            ((XRefreshLayout) HistoryActivity.this.a(R.id.refreshLayout)).g();
            ((XRefreshLayout) HistoryActivity.this.a(R.id.refreshLayout)).b();
            HistoryActivity.this.setStatusComplete();
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                List parseArray = com.niming.framework.b.g.a(result.getData(), VideoHistoryListModel.class);
                HistoryActivity historyActivity = HistoryActivity.this;
                Intrinsics.checkExpressionValueIsNotNull(parseArray, "parseArray");
                historyActivity.c(parseArray);
                if (((BaseActivity) HistoryActivity.this).currentPage == 1) {
                    HistoryActivity.c(HistoryActivity.this).replaceAll(parseArray);
                } else if (parseArray.size() == 0) {
                    HistoryActivity historyActivity2 = HistoryActivity.this;
                    ((BaseActivity) historyActivity2).currentPage--;
                } else {
                    HistoryActivity.c(HistoryActivity.this).replaceAll(parseArray);
                }
            } else {
                ToastUtils.c(result.getMessage(), new Object[0]);
            }
        }
    }

    /* compiled from: HistoryActivity.kt */
    /* loaded from: classes2.dex */
    public static final class j extends com.niming.weipa.e.a {
        j() {
        }

        @Override // com.niming.weipa.e.a, c.f.a.e.a, c.f.a.e.c
        public void onFinish() {
            super.onFinish();
            TextView tvDelete = (TextView) HistoryActivity.this.a(R.id.tvDelete);
            Intrinsics.checkExpressionValueIsNotNull(tvDelete, "tvDelete");
            tvDelete.setEnabled(true);
            HistoryActivity.this.b(false);
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                for (VideoHistoryListModel next : HistoryActivity.c(HistoryActivity.this).getData()) {
                    Intrinsics.checkExpressionValueIsNotNull(next, "next");
                    if (next.isSelected()) {
                        HistoryActivity.c(HistoryActivity.this).getData().remove(next);
                    }
                }
                HistoryActivity.c(HistoryActivity.this).notifyDataSetHasChanged();
                return;
            }
            ToastUtils.c(result.getMessage(), new Object[0]);
        }
    }

    @JvmStatic
    public static final void a(@NotNull Context context) {
        s0.a(context);
    }

    public static final /* synthetic */ com.niming.weipa.ui.profile.adapter.e c(HistoryActivity historyActivity) {
        com.niming.weipa.ui.profile.adapter.e eVar = historyActivity.p0;
        if (eVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        return eVar;
    }

    private final void i() {
        initTitle((TitleView) a(R.id.titleView), "观看历史");
        ((TitleView) a(R.id.titleView)).b("编辑", new f());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void j() {
        int c2 = c();
        if (c2 == 0) {
            TextView tvDelete = (TextView) a(R.id.tvDelete);
            Intrinsics.checkExpressionValueIsNotNull(tvDelete, "tvDelete");
            tvDelete.setText("删除");
            return;
        }
        TextView tvDelete2 = (TextView) a(R.id.tvDelete);
        Intrinsics.checkExpressionValueIsNotNull(tvDelete2, "tvDelete");
        tvDelete2.setText("删除(" + c2 + ')');
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void k() {
        com.niming.weipa.e.c.b().g(this.o0, ((BaseActivity) this).currentPage, new i());
    }

    public View a(int i2) {
        if (this.r0 == null) {
            this.r0 = new HashMap();
        }
        View view = (View) this.r0.get(Integer.valueOf(i2));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i2);
        this.r0.put(Integer.valueOf(i2), findViewById);
        return findViewById;
    }

    public void b() {
        HashMap hashMap = this.r0;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.niming.framework.base.e
    public int getViewRes() {
        return com.wechat.zeroone_twenty_five_0125.R.layout.activity_history;
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.e
    public void initView(@Nullable Bundle bundle) {
        super.initView(bundle);
        i();
        d();
        g();
        h();
        setStatusLoading((XRefreshLayout) a(R.id.refreshLayout));
        k();
        b(false);
        com.niming.weipa.utils.i.a((TextView) a(R.id.tvChooseAll), 0L, new g(), 1, null);
        com.niming.weipa.utils.i.a((TextView) a(R.id.tvDelete), 0L, new h(), 1, null);
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [T, java.util.ArrayList] */
    private final void d() {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = com.niming.weipa.utils.j.a("全部", "只看长视频", "只看短视频");
        ((CheckVideoTypeMenu) a(R.id.checkVideoTypeMenu)).a("", (ArrayList) objectRef.element, new b(objectRef));
    }

    private final void g() {
        Activity activity = this.activity;
        Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
        this.p0 = new com.niming.weipa.ui.profile.adapter.e(activity);
        RecyclerView recyclerView = (RecyclerView) a(R.id.recyclerView);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView, "recyclerView");
        com.niming.weipa.ui.profile.adapter.e eVar = this.p0;
        if (eVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        recyclerView.setAdapter(eVar);
        RecyclerView recyclerView2 = (RecyclerView) a(R.id.recyclerView);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView2, "recyclerView");
        recyclerView2.setLayoutManager(new LinearLayoutManager(this.activity));
        com.niming.weipa.widget.f fVar = new com.niming.weipa.widget.f(z0.a(15.0f));
        fVar.b(false);
        fVar.d(true);
        ((RecyclerView) a(R.id.recyclerView)).addItemDecoration(fVar);
        com.niming.weipa.ui.profile.adapter.e eVar2 = this.p0;
        if (eVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        eVar2.setOnItemClickListener(new c());
    }

    private final void h() {
        ((XRefreshLayout) a(R.id.refreshLayout)).a((com.scwang.smartrefresh.layout.c.d) new d());
        ((XRefreshLayout) a(R.id.refreshLayout)).a((com.scwang.smartrefresh.layout.c.b) new e());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(boolean z) {
        if (z) {
            TitleView titleView = (TitleView) a(R.id.titleView);
            Intrinsics.checkExpressionValueIsNotNull(titleView, "titleView");
            XTextView rightText = titleView.getRightText();
            Intrinsics.checkExpressionValueIsNotNull(rightText, "titleView.rightText");
            rightText.setText("取消");
        } else {
            TitleView titleView2 = (TitleView) a(R.id.titleView);
            Intrinsics.checkExpressionValueIsNotNull(titleView2, "titleView");
            XTextView rightText2 = titleView2.getRightText();
            Intrinsics.checkExpressionValueIsNotNull(rightText2, "titleView.rightText");
            rightText2.setText("编辑");
        }
        com.niming.weipa.ui.profile.adapter.e eVar = this.p0;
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
            View viewLine1 = a(R.id.viewLine1);
            Intrinsics.checkExpressionValueIsNotNull(viewLine1, "viewLine1");
            viewLine1.setVisibility(0);
            View viewLine2 = a(R.id.viewLine2);
            Intrinsics.checkExpressionValueIsNotNull(viewLine2, "viewLine2");
            viewLine2.setVisibility(0);
            TextView tvChooseAll = (TextView) a(R.id.tvChooseAll);
            Intrinsics.checkExpressionValueIsNotNull(tvChooseAll, "tvChooseAll");
            tvChooseAll.setVisibility(0);
            TextView tvDelete = (TextView) a(R.id.tvDelete);
            Intrinsics.checkExpressionValueIsNotNull(tvDelete, "tvDelete");
            tvDelete.setVisibility(0);
            return;
        }
        View viewLine12 = a(R.id.viewLine1);
        Intrinsics.checkExpressionValueIsNotNull(viewLine12, "viewLine1");
        viewLine12.setVisibility(8);
        View viewLine22 = a(R.id.viewLine2);
        Intrinsics.checkExpressionValueIsNotNull(viewLine22, "viewLine2");
        viewLine22.setVisibility(8);
        TextView tvChooseAll2 = (TextView) a(R.id.tvChooseAll);
        Intrinsics.checkExpressionValueIsNotNull(tvChooseAll2, "tvChooseAll");
        tvChooseAll2.setVisibility(8);
        TextView tvDelete2 = (TextView) a(R.id.tvDelete);
        Intrinsics.checkExpressionValueIsNotNull(tvDelete2, "tvDelete");
        tvDelete2.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int c() {
        com.niming.weipa.ui.profile.adapter.e eVar = this.p0;
        if (eVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        }
        List<VideoHistoryListModel> data = eVar.getData();
        Intrinsics.checkExpressionValueIsNotNull(data, "adapter.data");
        int i2 = 0;
        for (VideoHistoryListModel it : data) {
            Intrinsics.checkExpressionValueIsNotNull(it, "it");
            if (it.isSelected()) {
                i2++;
            }
        }
        return i2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c(List<? extends VideoHistoryListModel> list) {
        for (VideoHistoryListModel videoHistoryListModel : list) {
            if (TextUtils.isEmpty(this.q0)) {
                String time_diff_key = videoHistoryListModel.getTime_diff_key();
                Intrinsics.checkExpressionValueIsNotNull(time_diff_key, "it.time_diff_key");
                this.q0 = time_diff_key;
            } else if (Intrinsics.areEqual(videoHistoryListModel.getTime_diff_key(), this.q0)) {
                videoHistoryListModel.setTime_diff_key("");
            } else {
                String time_diff_key2 = videoHistoryListModel.getTime_diff_key();
                Intrinsics.checkExpressionValueIsNotNull(time_diff_key2, "it.time_diff_key");
                this.q0 = time_diff_key2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(String str) {
        TextView tvDelete = (TextView) a(R.id.tvDelete);
        Intrinsics.checkExpressionValueIsNotNull(tvDelete, "tvDelete");
        tvDelete.setEnabled(false);
        com.niming.weipa.e.c.b().v(str, new j());
    }
}
