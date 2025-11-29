package com.niming.weipa.ui.focus_on.activity;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.i;
import com.blankj.utilcode.util.ToastUtils;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.niming.framework.net.Result;
import com.niming.framework.widget.TitleView;
import com.niming.framework.widget.XRefreshLayout;
import com.niming.weipa.R;
import com.niming.weipa.base.BaseActivity;
import com.niming.weipa.model.CommentsDataBean;
import com.niming.weipa.model.UserInfo2;
import com.niming.weipa.notice.AlterDialogFragment;
import com.niming.weipa.ui.vip.VipDetailActivity4;
import com.niming.weipa.widget.OnlyOneTextEmptyView;
import com.niming.weipa.widget.TipView;
import com.scwang.smartrefresh.layout.b.j;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: DiscussZoneActivity.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 $2\u00020\u0001:\u0001$B\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0010J\u0006\u0010\u0018\u001a\u00020\u0016J\b\u0010\u0019\u001a\u00020\nH\u0016J\b\u0010\u001a\u001a\u00020\u0016H\u0002J\b\u0010\u001b\u001a\u00020\u0016H\u0002J\b\u0010\u001c\u001a\u00020\u0016H\u0002J\b\u0010\u001d\u001a\u00020\u0016H\u0002J\u0012\u0010\u001e\u001a\u00020\u00162\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u0016J\b\u0010!\u001a\u00020\u0016H\u0002J\u000e\u0010\"\u001a\u00020\u00162\u0006\u0010#\u001a\u00020\u0010R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006%"}, d2 = {"Lcom/niming/weipa/ui/focus_on/activity/DiscussZoneActivity;", "Lcom/niming/weipa/base/BaseActivity;", "()V", "adapter", "Lcom/chad/library/adapter/base/BaseBinderAdapter;", "getAdapter", "()Lcom/chad/library/adapter/base/BaseBinderAdapter;", "setAdapter", "(Lcom/chad/library/adapter/base/BaseBinderAdapter;)V", "comment_count", "", "getComment_count", "()I", "setComment_count", "(I)V", "floor_post_id", "", "getFloor_post_id", "()Ljava/lang/String;", "setFloor_post_id", "(Ljava/lang/String;)V", "commentsCreate", "", "comment_msg", "commentsList", "getViewRes", "initListener", "initRecyclerView", "initRefreshLayout", "initTitleView", "initView", "savedInstanceState", "Landroid/os/Bundle;", "loadData", "showCheckVipAlter", FirebaseAnalytics.b.N, "Companion", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public final class DiscussZoneActivity extends BaseActivity {
    public static final a s0 = new a(null);
    private int p0;
    private HashMap r0;
    @NotNull
    private String o0 = "";
    @NotNull
    private com.chad.library.adapter.base.a q0 = new com.chad.library.adapter.base.a(null, 1, null);

    /* compiled from: DiscussZoneActivity.kt */
    /* loaded from: classes2.dex */
    public static final class a {
        private a() {
        }

        @JvmStatic
        public final void a(@NotNull Context context, @NotNull String floor_post_id, int i) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            Intrinsics.checkParameterIsNotNull(floor_post_id, "floor_post_id");
            context.startActivity(new Intent(context, DiscussZoneActivity.class).putExtra("floor_post_id", floor_post_id).putExtra("comment_count", i));
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* compiled from: DiscussZoneActivity.kt */
    /* loaded from: classes2.dex */
    public static final class b extends com.niming.weipa.e.a {
        b() {
        }

        @Override // com.niming.weipa.e.a, c.f.a.e.a, c.f.a.e.c
        public void onFinish() {
            super.onFinish();
            TextView tvSender = (TextView) DiscussZoneActivity.this.a(R.id.tvSender);
            Intrinsics.checkExpressionValueIsNotNull(tvSender, "tvSender");
            tvSender.setEnabled(true);
            TextView tvSender2 = (TextView) DiscussZoneActivity.this.a(R.id.tvSender);
            Intrinsics.checkExpressionValueIsNotNull(tvSender2, "tvSender");
            tvSender2.setText("发送");
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                EditText etContent = (EditText) DiscussZoneActivity.this.a(R.id.etContent);
                Intrinsics.checkExpressionValueIsNotNull(etContent, "etContent");
                etContent.getText().clear();
                DiscussZoneActivity.this.c();
                DiscussZoneActivity discussZoneActivity = DiscussZoneActivity.this;
                discussZoneActivity.b(discussZoneActivity.g() + 1);
                ((TipView) DiscussZoneActivity.this.a(R.id.topView)).setTip(DiscussZoneActivity.this.g() + " 条评论");
                return;
            }
            ToastUtils.c(result.getMessage(), new Object[0]);
        }
    }

    /* compiled from: DiscussZoneActivity.kt */
    /* loaded from: classes2.dex */
    public static final class c extends com.niming.weipa.e.a {
        c() {
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                List parseArray = com.niming.framework.b.g.a(result.getData(), CommentsDataBean.class);
                if (parseArray.isEmpty()) {
                    if (((BaseActivity) DiscussZoneActivity.this).currentPage == 1) {
                        DiscussZoneActivity.this.d().getData().clear();
                        Activity activity = ((com.niming.framework.base.BaseActivity) DiscussZoneActivity.this).activity;
                        Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
                        OnlyOneTextEmptyView onlyOneTextEmptyView = new OnlyOneTextEmptyView(activity, null, 0, 6, null);
                        onlyOneTextEmptyView.setContent("空空乳液");
                        DiscussZoneActivity.this.d().d(onlyOneTextEmptyView);
                    } else {
                        DiscussZoneActivity discussZoneActivity = DiscussZoneActivity.this;
                        ((BaseActivity) discussZoneActivity).currentPage--;
                    }
                } else if (((BaseActivity) DiscussZoneActivity.this).currentPage == 1) {
                    DiscussZoneActivity.this.d().getData().clear();
                    com.chad.library.adapter.base.a d2 = DiscussZoneActivity.this.d();
                    Intrinsics.checkExpressionValueIsNotNull(parseArray, "parseArray");
                    d2.a((Collection) parseArray);
                } else {
                    com.chad.library.adapter.base.a d3 = DiscussZoneActivity.this.d();
                    Intrinsics.checkExpressionValueIsNotNull(parseArray, "parseArray");
                    d3.a((Collection) parseArray);
                }
            } else {
                ToastUtils.c(result.getMessage(), new Object[0]);
            }
            DiscussZoneActivity.this.setStatusComplete();
            ((XRefreshLayout) DiscussZoneActivity.this.a(R.id.refreshLayout)).b();
            ((XRefreshLayout) DiscussZoneActivity.this.a(R.id.refreshLayout)).g();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DiscussZoneActivity.kt */
    /* loaded from: classes2.dex */
    public static final class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            CharSequence trim;
            UserInfo2 userInfo2 = DiscussZoneActivity.this.getUserInfo2();
            Intrinsics.checkExpressionValueIsNotNull(userInfo2, "userInfo2");
            if (Intrinsics.areEqual(userInfo2.getIs_vip(), "y")) {
                TextView tvSender = (TextView) DiscussZoneActivity.this.a(R.id.tvSender);
                Intrinsics.checkExpressionValueIsNotNull(tvSender, "tvSender");
                tvSender.setEnabled(false);
                TextView tvSender2 = (TextView) DiscussZoneActivity.this.a(R.id.tvSender);
                Intrinsics.checkExpressionValueIsNotNull(tvSender2, "tvSender");
                tvSender2.setText("发送中");
                DiscussZoneActivity discussZoneActivity = DiscussZoneActivity.this;
                EditText etContent = (EditText) discussZoneActivity.a(R.id.etContent);
                Intrinsics.checkExpressionValueIsNotNull(etContent, "etContent");
                String obj = etContent.getText().toString();
                if (obj != null) {
                    trim = StringsKt__StringsKt.trim((CharSequence) obj);
                    discussZoneActivity.b(trim.toString());
                    return;
                }
                throw new TypeCastException("null cannot be cast to non-null type kotlin.CharSequence");
            }
            DiscussZoneActivity.this.d("购买会员后才可发表评论");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DiscussZoneActivity.kt */
    /* loaded from: classes2.dex */
    public static final class e implements com.scwang.smartrefresh.layout.c.b {
        e() {
        }

        @Override // com.scwang.smartrefresh.layout.c.b
        public final void b(@NotNull j it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            ((BaseActivity) DiscussZoneActivity.this).currentPage++;
            DiscussZoneActivity.this.c();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DiscussZoneActivity.kt */
    /* loaded from: classes2.dex */
    public static final class f implements com.scwang.smartrefresh.layout.c.d {
        f() {
        }

        @Override // com.scwang.smartrefresh.layout.c.d
        public final void a(@NotNull j it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            ((BaseActivity) DiscussZoneActivity.this).currentPage = 1;
            DiscussZoneActivity.this.c();
        }
    }

    /* compiled from: DiscussZoneActivity.kt */
    /* loaded from: classes2.dex */
    public static final class g implements AlterDialogFragment.b {
        g() {
        }

        @Override // com.niming.weipa.notice.AlterDialogFragment.b
        public void a() {
        }

        @Override // com.niming.weipa.notice.AlterDialogFragment.b
        public void b() {
            VipDetailActivity4.a aVar = VipDetailActivity4.t0;
            Activity activity = ((com.niming.framework.base.BaseActivity) DiscussZoneActivity.this).activity;
            Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
            aVar.a(activity);
        }
    }

    @JvmStatic
    public static final void a(@NotNull Context context, @NotNull String str, int i) {
        s0.a(context, str, i);
    }

    private final void i() {
        ((TextView) a(R.id.tvSender)).setOnClickListener(new d());
    }

    private final void j() {
        RecyclerView recyclerView = (RecyclerView) a(R.id.recyclerView);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView, "recyclerView");
        recyclerView.setAdapter(this.q0);
        RecyclerView recyclerView2 = (RecyclerView) a(R.id.recyclerView);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView2, "recyclerView");
        recyclerView2.setLayoutManager(new LinearLayoutManager(this.activity));
        com.niming.framework.widget.dialog.a aVar = new com.niming.framework.widget.dialog.a(this.activity, 1);
        aVar.a(getResources().getDrawable(com.wechat.zeroone_twenty_five_0125.R.drawable.shape_line_36_37_52));
        ((RecyclerView) a(R.id.recyclerView)).addItemDecoration(aVar);
        this.q0.a(CommentsDataBean.class, new com.niming.weipa.ui.focus_on.widget.g(), (i.f) null);
    }

    private final void k() {
        ((XRefreshLayout) a(R.id.refreshLayout)).a((com.scwang.smartrefresh.layout.c.b) new e());
        ((XRefreshLayout) a(R.id.refreshLayout)).a((com.scwang.smartrefresh.layout.c.d) new f());
    }

    private final void l() {
        initTitle((TitleView) a(R.id.titleView), "讨论区");
    }

    private final void m() {
        c();
    }

    public View a(int i) {
        if (this.r0 == null) {
            this.r0 = new HashMap();
        }
        View view = (View) this.r0.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.r0.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    public void b() {
        HashMap hashMap = this.r0;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    public final void c(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.o0 = str;
    }

    @NotNull
    public final com.chad.library.adapter.base.a d() {
        return this.q0;
    }

    public final int g() {
        return this.p0;
    }

    @Override // com.niming.framework.base.e
    public int getViewRes() {
        return com.wechat.zeroone_twenty_five_0125.R.layout.activity_discuss_zone;
    }

    @NotNull
    public final String h() {
        return this.o0;
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.e
    public void initView(@Nullable Bundle bundle) {
        super.initView(bundle);
        String stringExtra = getIntent().getStringExtra("floor_post_id");
        Intrinsics.checkExpressionValueIsNotNull(stringExtra, "intent.getStringExtra(\"floor_post_id\")");
        this.o0 = stringExtra;
        this.p0 = getIntent().getIntExtra("comment_count", 0);
        ((TipView) a(R.id.topView)).setTip(this.p0 + " 条评论");
        setStatusLoading((XRefreshLayout) a(R.id.refreshLayout));
        l();
        k();
        j();
        m();
        i();
    }

    public final void b(int i) {
        this.p0 = i;
    }

    public final void c() {
        com.niming.weipa.e.c.b().b(((BaseActivity) this).currentPage, this.o0, new c());
    }

    public final void d(@NotNull String content) {
        Intrinsics.checkParameterIsNotNull(content, "content");
        AlterDialogFragment b2 = AlterDialogFragment.z0.a(content, "开通VIP", "取消").b(new g());
        androidx.fragment.app.g supportFragmentManager = getSupportFragmentManager();
        if (supportFragmentManager == null) {
            Intrinsics.throwNpe();
        }
        b2.show(supportFragmentManager, "AlterDialogFragment");
    }

    public final void b(@NotNull String comment_msg) {
        Intrinsics.checkParameterIsNotNull(comment_msg, "comment_msg");
        com.niming.weipa.e.c.b().a(comment_msg, this.o0, new b());
    }

    public final void a(@NotNull com.chad.library.adapter.base.a aVar) {
        Intrinsics.checkParameterIsNotNull(aVar, "<set-?>");
        this.q0 = aVar;
    }
}
