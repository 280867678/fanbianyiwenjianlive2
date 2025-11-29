package com.niming.weipa.p298ui.focus_on.activity;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alipay.sdk.util.C1708j;
import com.alipay.sdk.widget.C1721d;
import com.blankj.utilcode.util.ToastUtils;
import com.chad.library.adapter.base.BaseBinderAdapter;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.niming.framework.net.Result;
import com.niming.framework.p291a.JSONUtil;
import com.niming.framework.widget.TitleView;
import com.niming.framework.widget.XRefreshLayout;
import com.niming.framework.widget.dialog.C5203a;
import com.niming.weipa.C5205R;
import com.niming.weipa.base.BaseActivity;
import com.niming.weipa.model.CommentsDataBean;
import com.niming.weipa.model.UserInfo2;
import com.niming.weipa.notice.AlterDialogFragment;
import com.niming.weipa.p296d.AbsHttpCallback;
import com.niming.weipa.p296d.HttpHelper2;
import com.niming.weipa.p298ui.focus_on.widget.CommentsBindView;
import com.niming.weipa.p298ui.vip.VipDetailActivity4;
import com.niming.weipa.widget.OnlyOneTextEmptyView;
import com.niming.weipa.widget.TipView;
import com.scwang.smartrefresh.layout.p317a.RefreshLayout;
import com.scwang.smartrefresh.layout.p318b.AbstractC6691b;
import com.scwang.smartrefresh.layout.p318b.OnRefreshListener;
import com.wechat.gogogo_0423.R;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: DiscussZoneActivity.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 $2\u00020\u0001:\u0001$B\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0010J\u0006\u0010\u0018\u001a\u00020\u0016J\b\u0010\u0019\u001a\u00020\nH\u0016J\b\u0010\u001a\u001a\u00020\u0016H\u0002J\b\u0010\u001b\u001a\u00020\u0016H\u0002J\b\u0010\u001c\u001a\u00020\u0016H\u0002J\b\u0010\u001d\u001a\u00020\u0016H\u0002J\u0012\u0010\u001e\u001a\u00020\u00162\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u0016J\b\u0010!\u001a\u00020\u0016H\u0002J\u000e\u0010\"\u001a\u00020\u00162\u0006\u0010#\u001a\u00020\u0010R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006%"}, m3940d2 = {"Lcom/niming/weipa/ui/focus_on/activity/DiscussZoneActivity;", "Lcom/niming/weipa/base/BaseActivity;", "()V", "adapter", "Lcom/chad/library/adapter/base/BaseBinderAdapter;", "getAdapter", "()Lcom/chad/library/adapter/base/BaseBinderAdapter;", "setAdapter", "(Lcom/chad/library/adapter/base/BaseBinderAdapter;)V", "comment_count", "", "getComment_count", "()I", "setComment_count", "(I)V", "floor_post_id", "", "getFloor_post_id", "()Ljava/lang/String;", "setFloor_post_id", "(Ljava/lang/String;)V", "commentsCreate", "", "comment_msg", "commentsList", "getViewRes", "initListener", "initRecyclerView", "initRefreshLayout", "initTitleView", "initView", "savedInstanceState", "Landroid/os/Bundle;", "loadData", "showCheckVipAlter", FirebaseAnalytics.C4375b.f24926N, "Companion", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.focus_on.activity.DiscussZoneActivity */
/* loaded from: classes2.dex */
public final class DiscussZoneActivity extends BaseActivity {

    /* renamed from: a */
    public static final C5507a f29938a = new C5507a(null);

    /* renamed from: c */
    private int f29940c;

    /* renamed from: e */
    private HashMap f29942e;
    @NotNull

    /* renamed from: b */
    private String f29939b = "";
    @NotNull

    /* renamed from: d */
    private BaseBinderAdapter f29941d = new BaseBinderAdapter(null, 1, null);

    @JvmStatic
    /* renamed from: a */
    public static final void m10392a(@NotNull Context context, @NotNull String str, int i) {
        f29938a.m10373a(context, str, i);
    }

    /* renamed from: b */
    public View m10385b(int i) {
        if (this.f29942e == null) {
            this.f29942e = new HashMap();
        }
        View view = (View) this.f29942e.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.f29942e.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* renamed from: e */
    public void m10379e() {
        HashMap hashMap = this.f29942e;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.niming.framework.base.IActivity
    public int getViewRes() {
        return R.layout.activity_discuss_zone;
    }

    @NotNull
    /* renamed from: a */
    public final String m10394a() {
        return this.f29939b;
    }

    /* renamed from: a */
    public final void m10387a(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.f29939b = str;
    }

    /* renamed from: a */
    public final void m10393a(int i) {
        this.f29940c = i;
    }

    /* renamed from: b */
    public final int m10386b() {
        return this.f29940c;
    }

    /* compiled from: DiscussZoneActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J \u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0007¨\u0006\u000b"}, m3940d2 = {"Lcom/niming/weipa/ui/focus_on/activity/DiscussZoneActivity$Companion;", "", "()V", TtmlNode.f19458L, "", "context", "Landroid/content/Context;", "floor_post_id", "", "comment_count", "", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.activity.DiscussZoneActivity$a */
    /* loaded from: classes2.dex */
    public static final class C5507a {
        private C5507a() {
        }

        public /* synthetic */ C5507a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        /* renamed from: a */
        public final void m10373a(@NotNull Context context, @NotNull String floor_post_id, int i) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            Intrinsics.checkParameterIsNotNull(floor_post_id, "floor_post_id");
            context.startActivity(new Intent(context, DiscussZoneActivity.class).putExtra("floor_post_id", floor_post_id).putExtra("comment_count", i));
        }
    }

    /* renamed from: a */
    public final void m10391a(@NotNull BaseBinderAdapter aVar) {
        Intrinsics.checkParameterIsNotNull(aVar, "<set-?>");
        this.f29941d = aVar;
    }

    @NotNull
    /* renamed from: c */
    public final BaseBinderAdapter m10382c() {
        return this.f29941d;
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.IActivity
    public void initView(@Nullable Bundle bundle) {
        super.initView(bundle);
        String stringExtra = getIntent().getStringExtra("floor_post_id");
        Intrinsics.checkExpressionValueIsNotNull(stringExtra, "intent.getStringExtra(\"floor_post_id\")");
        this.f29939b = stringExtra;
        this.f29940c = getIntent().getIntExtra("comment_count", 0);
        ((TipView) m10385b(C5205R.C5207id.topView)).setTip(this.f29940c + " 条评论");
        setStatusLoading((XRefreshLayout) m10385b(C5205R.C5207id.refreshLayout));
        m10374j();
        m10375i();
        m10376h();
        m10377g();
        m10378f();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DiscussZoneActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.activity.DiscussZoneActivity$d */
    /* loaded from: classes2.dex */
    public static final class View$OnClickListenerC5510d implements View.OnClickListener {
        View$OnClickListenerC5510d() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            UserInfo2 userInfo2 = DiscussZoneActivity.this.getUserInfo2();
            Intrinsics.checkExpressionValueIsNotNull(userInfo2, "userInfo2");
            if (Intrinsics.areEqual(userInfo2.getIs_vip(), "y")) {
                TextView tvSender = (TextView) DiscussZoneActivity.this.m10385b(C5205R.C5207id.tvSender);
                Intrinsics.checkExpressionValueIsNotNull(tvSender, "tvSender");
                tvSender.setEnabled(false);
                TextView tvSender2 = (TextView) DiscussZoneActivity.this.m10385b(C5205R.C5207id.tvSender);
                Intrinsics.checkExpressionValueIsNotNull(tvSender2, "tvSender");
                tvSender2.setText("发送中");
                DiscussZoneActivity discussZoneActivity = DiscussZoneActivity.this;
                EditText etContent = (EditText) discussZoneActivity.m10385b(C5205R.C5207id.etContent);
                Intrinsics.checkExpressionValueIsNotNull(etContent, "etContent");
                String obj = etContent.getText().toString();
                if (obj != null) {
                    discussZoneActivity.m10381c(StringsKt.trim((CharSequence) obj).toString());
                    return;
                }
                throw new TypeCastException("null cannot be cast to non-null type kotlin.CharSequence");
            }
            DiscussZoneActivity.this.m10383b("购买会员后才可发表评论");
        }
    }

    /* renamed from: f */
    private final void m10378f() {
        ((TextView) m10385b(C5205R.C5207id.tvSender)).setOnClickListener(new View$OnClickListenerC5510d());
    }

    /* renamed from: g */
    private final void m10377g() {
        m10380d();
    }

    /* renamed from: h */
    private final void m10376h() {
        RecyclerView recyclerView = (RecyclerView) m10385b(C5205R.C5207id.recyclerView);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView, "recyclerView");
        recyclerView.setAdapter(this.f29941d);
        RecyclerView recyclerView2 = (RecyclerView) m10385b(C5205R.C5207id.recyclerView);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView2, "recyclerView");
        recyclerView2.setLayoutManager(new LinearLayoutManager(this.activity));
        C5203a aVar = new C5203a(this.activity, 1);
        aVar.m11542a(getResources().getDrawable(R.drawable.shape_line_36_37_52));
        ((RecyclerView) m10385b(C5205R.C5207id.recyclerView)).addItemDecoration(aVar);
        this.f29941d.m27167a(CommentsDataBean.class, new CommentsBindView(), (DiffUtil.AbstractC1018e) null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DiscussZoneActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m3940d2 = {"<anonymous>", "", "it", "Lcom/scwang/smartrefresh/layout/api/RefreshLayout;", "onLoadMore"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.activity.DiscussZoneActivity$e */
    /* loaded from: classes2.dex */
    public static final class C5511e implements AbstractC6691b {
        C5511e() {
        }

        @Override // com.scwang.smartrefresh.layout.p318b.AbstractC6691b
        /* renamed from: a */
        public final void mo5810a(@NotNull RefreshLayout it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            DiscussZoneActivity.this.currentPage++;
            DiscussZoneActivity.this.m10380d();
        }
    }

    /* renamed from: i */
    private final void m10375i() {
        ((XRefreshLayout) m10385b(C5205R.C5207id.refreshLayout)).mo5851b(new C5511e());
        ((XRefreshLayout) m10385b(C5205R.C5207id.refreshLayout)).mo5849b(new C5512f());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DiscussZoneActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m3940d2 = {"<anonymous>", "", "it", "Lcom/scwang/smartrefresh/layout/api/RefreshLayout;", C1721d.f11583g}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.activity.DiscussZoneActivity$f */
    /* loaded from: classes2.dex */
    public static final class C5512f implements OnRefreshListener {
        C5512f() {
        }

        @Override // com.scwang.smartrefresh.layout.p318b.OnRefreshListener
        /* renamed from: a_ */
        public final void mo5809a_(@NotNull RefreshLayout it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            DiscussZoneActivity.this.currentPage = 1;
            DiscussZoneActivity.this.m10380d();
        }
    }

    /* renamed from: j */
    private final void m10374j() {
        initTitle((TitleView) m10385b(C5205R.C5207id.titleView), "讨论区");
    }

    /* renamed from: b */
    public final void m10383b(@NotNull String content) {
        Intrinsics.checkParameterIsNotNull(content, "content");
        AlterDialogFragment b = AlterDialogFragment.f29350e.m11122a(content, "开通VIP", "取消").m11137b(new C5513g());
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        if (supportFragmentManager == null) {
            Intrinsics.throwNpe();
        }
        b.show(supportFragmentManager, "AlterDialogFragment");
    }

    /* compiled from: DiscussZoneActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\b\u0010\u0004\u001a\u00020\u0003H\u0016¨\u0006\u0005"}, m3940d2 = {"com/niming/weipa/ui/focus_on/activity/DiscussZoneActivity$showCheckVipAlter$1", "Lcom/niming/weipa/notice/AlterDialogFragment$OnAlterClickListener;", "onCancelClick", "", "onMakeSureClick", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.activity.DiscussZoneActivity$g */
    /* loaded from: classes2.dex */
    public static final class C5513g implements AlterDialogFragment.AbstractC5261b {
        @Override // com.niming.weipa.notice.AlterDialogFragment.AbstractC5261b
        /* renamed from: b */
        public void mo6424b() {
        }

        C5513g() {
        }

        @Override // com.niming.weipa.notice.AlterDialogFragment.AbstractC5261b
        /* renamed from: a */
        public void mo6425a() {
            VipDetailActivity4.C6440a aVar = VipDetailActivity4.f32256b;
            Activity activity = DiscussZoneActivity.this.activity;
            Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
            aVar.m6939a(activity);
        }
    }

    /* compiled from: DiscussZoneActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0014¨\u0006\u0007"}, m3940d2 = {"com/niming/weipa/ui/focus_on/activity/DiscussZoneActivity$commentsCreate$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onFinish", "", "onSuccess", C1708j.f11548c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.activity.DiscussZoneActivity$b */
    /* loaded from: classes2.dex */
    public static final class C5508b extends AbsHttpCallback {
        C5508b() {
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                EditText etContent = (EditText) DiscussZoneActivity.this.m10385b(C5205R.C5207id.etContent);
                Intrinsics.checkExpressionValueIsNotNull(etContent, "etContent");
                etContent.getText().clear();
                DiscussZoneActivity.this.m10380d();
                DiscussZoneActivity discussZoneActivity = DiscussZoneActivity.this;
                discussZoneActivity.m10393a(discussZoneActivity.m10386b() + 1);
                ((TipView) DiscussZoneActivity.this.m10385b(C5205R.C5207id.topView)).setTip(DiscussZoneActivity.this.m10386b() + " 条评论");
                return;
            }
            ToastUtils.m30052a(result.getMessage(), new Object[0]);
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback, com.lzy.okgo.p280b.AbsCallback, com.lzy.okgo.p280b.Callback
        public void onFinish() {
            super.onFinish();
            TextView tvSender = (TextView) DiscussZoneActivity.this.m10385b(C5205R.C5207id.tvSender);
            Intrinsics.checkExpressionValueIsNotNull(tvSender, "tvSender");
            tvSender.setEnabled(true);
            TextView tvSender2 = (TextView) DiscussZoneActivity.this.m10385b(C5205R.C5207id.tvSender);
            Intrinsics.checkExpressionValueIsNotNull(tvSender2, "tvSender");
            tvSender2.setText("发送");
        }
    }

    /* renamed from: c */
    public final void m10381c(@NotNull String comment_msg) {
        Intrinsics.checkParameterIsNotNull(comment_msg, "comment_msg");
        HttpHelper2.m11293a().m11224d(comment_msg, this.f29939b, new C5508b());
    }

    /* compiled from: DiscussZoneActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006"}, m3940d2 = {"com/niming/weipa/ui/focus_on/activity/DiscussZoneActivity$commentsList$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onSuccess", "", C1708j.f11548c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.activity.DiscussZoneActivity$c */
    /* loaded from: classes2.dex */
    public static final class C5509c extends AbsHttpCallback {
        C5509c() {
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                List parseArray = JSONUtil.m12168b(result.getData(), CommentsDataBean.class);
                if (parseArray.isEmpty()) {
                    if (DiscussZoneActivity.this.currentPage == 1) {
                        DiscussZoneActivity.this.m10382c().m27247b().clear();
                        Activity activity = DiscussZoneActivity.this.activity;
                        Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
                        OnlyOneTextEmptyView onlyOneTextEmptyView = new OnlyOneTextEmptyView(activity, null, 0, 6, null);
                        onlyOneTextEmptyView.setContent("空空乳液");
                        DiscussZoneActivity.this.m10382c().m27199h(onlyOneTextEmptyView);
                    } else {
                        DiscussZoneActivity discussZoneActivity = DiscussZoneActivity.this;
                        discussZoneActivity.currentPage--;
                    }
                } else if (DiscussZoneActivity.this.currentPage == 1) {
                    DiscussZoneActivity.this.m10382c().m27247b().clear();
                    BaseBinderAdapter c = DiscussZoneActivity.this.m10382c();
                    Intrinsics.checkExpressionValueIsNotNull(parseArray, "parseArray");
                    c.mo27079b((Collection) parseArray);
                } else {
                    BaseBinderAdapter c2 = DiscussZoneActivity.this.m10382c();
                    Intrinsics.checkExpressionValueIsNotNull(parseArray, "parseArray");
                    c2.mo27079b((Collection) parseArray);
                }
            } else {
                ToastUtils.m30052a(result.getMessage(), new Object[0]);
            }
            DiscussZoneActivity.this.setStatusComplete();
            ((XRefreshLayout) DiscussZoneActivity.this.m10385b(C5205R.C5207id.refreshLayout)).mo5828p();
            ((XRefreshLayout) DiscussZoneActivity.this.m10385b(C5205R.C5207id.refreshLayout)).mo5826q();
        }
    }

    /* renamed from: d */
    public final void m10380d() {
        HttpHelper2.m11293a().m11194i(this.currentPage, this.f29939b, new C5509c());
    }
}
