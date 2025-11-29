package com.niming.weipa.ui.profile.activity;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.i;
import com.blankj.utilcode.util.ToastUtils;
import com.niming.framework.b.g;
import com.niming.framework.net.Result;
import com.niming.framework.widget.TitleView;
import com.niming.framework.widget.XRefreshLayout;
import com.niming.weipa.R;
import com.niming.weipa.base.BaseActivity;
import com.niming.weipa.model.MessageListItem;
import com.niming.weipa.ui.profile.widget.i;
import com.niming.weipa.widget.OnlyOneTextEmptyView;
import com.niming.weipa.widget.TipView;
import com.scwang.smartrefresh.layout.b.j;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: MyMessageActivity.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\t\u001a\u00020\nH\u0016J\b\u0010\u000b\u001a\u00020\fH\u0002J\b\u0010\r\u001a\u00020\fH\u0002J\u0012\u0010\u000e\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016J\b\u0010\u0011\u001a\u00020\fH\u0002J\b\u0010\u0012\u001a\u00020\fH\u0014R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/niming/weipa/ui/profile/activity/MyMessageActivity;", "Lcom/niming/weipa/base/BaseActivity;", "()V", "adapter", "Lcom/chad/library/adapter/base/BaseBinderAdapter;", "getAdapter", "()Lcom/chad/library/adapter/base/BaseBinderAdapter;", "setAdapter", "(Lcom/chad/library/adapter/base/BaseBinderAdapter;)V", "getViewRes", "", "initRecyclerView", "", "initRefreshLayout", "initView", "savedInstanceState", "Landroid/os/Bundle;", "msgList", "onResume", "Companion", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public final class MyMessageActivity extends BaseActivity {
    public static final a q0 = new a(null);
    @NotNull
    private com.chad.library.adapter.base.a o0 = new com.chad.library.adapter.base.a(null, 1, null);
    private HashMap p0;

    /* compiled from: MyMessageActivity.kt */
    /* loaded from: classes2.dex */
    public static final class a {
        private a() {
        }

        @JvmStatic
        public final void a(@NotNull Context context) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            context.startActivity(new Intent(context, MyMessageActivity.class));
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MyMessageActivity.kt */
    /* loaded from: classes2.dex */
    public static final class b implements com.scwang.smartrefresh.layout.c.b {
        b() {
        }

        @Override // com.scwang.smartrefresh.layout.c.b
        public final void b(@NotNull j it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            ((BaseActivity) MyMessageActivity.this).currentPage++;
            MyMessageActivity.this.h();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MyMessageActivity.kt */
    /* loaded from: classes2.dex */
    public static final class c implements com.scwang.smartrefresh.layout.c.d {
        c() {
        }

        @Override // com.scwang.smartrefresh.layout.c.d
        public final void a(@NotNull j it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            ((BaseActivity) MyMessageActivity.this).currentPage = 1;
            MyMessageActivity.this.h();
        }
    }

    /* compiled from: MyMessageActivity.kt */
    /* loaded from: classes2.dex */
    public static final class d extends com.niming.weipa.e.a {
        d() {
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            boolean z = false;
            if (result.isOk()) {
                List parseArray = g.a(result.getData(), MessageListItem.class);
                XRefreshLayout xRefreshLayout = (XRefreshLayout) MyMessageActivity.this.a(R.id.refreshLayout);
                if (parseArray.size() >= 15) {
                    z = true;
                }
                xRefreshLayout.s(z);
                if (((BaseActivity) MyMessageActivity.this).currentPage == 1) {
                    if (parseArray.isEmpty()) {
                        Activity activity = ((com.niming.framework.base.BaseActivity) MyMessageActivity.this).activity;
                        Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
                        OnlyOneTextEmptyView onlyOneTextEmptyView = new OnlyOneTextEmptyView(activity, null, 0, 6, null);
                        onlyOneTextEmptyView.setContent("暂无私信消息");
                        MyMessageActivity.this.c().d(onlyOneTextEmptyView);
                    } else {
                        MyMessageActivity.this.c().getData().clear();
                        com.chad.library.adapter.base.a c2 = MyMessageActivity.this.c();
                        Intrinsics.checkExpressionValueIsNotNull(parseArray, "parseArray");
                        c2.a((Collection) parseArray);
                    }
                } else if (parseArray.isEmpty()) {
                    MyMessageActivity myMessageActivity = MyMessageActivity.this;
                    ((BaseActivity) myMessageActivity).currentPage--;
                } else {
                    com.chad.library.adapter.base.a c3 = MyMessageActivity.this.c();
                    Intrinsics.checkExpressionValueIsNotNull(parseArray, "parseArray");
                    c3.a((Collection) parseArray);
                }
            } else {
                ToastUtils.c(result.getMessage(), new Object[0]);
            }
            MyMessageActivity.this.setStatusComplete();
            ((XRefreshLayout) MyMessageActivity.this.a(R.id.refreshLayout)).g();
            ((XRefreshLayout) MyMessageActivity.this.a(R.id.refreshLayout)).b();
        }
    }

    @JvmStatic
    public static final void a(@NotNull Context context) {
        q0.a(context);
    }

    private final void d() {
        RecyclerView recyclerView = (RecyclerView) a(R.id.recyclerView);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView, "recyclerView");
        recyclerView.setAdapter(this.o0);
        RecyclerView recyclerView2 = (RecyclerView) a(R.id.recyclerView);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView2, "recyclerView");
        recyclerView2.setLayoutManager(new LinearLayoutManager(this.activity));
        this.o0.a(MessageListItem.class, new i(), (i.f) null);
    }

    private final void g() {
        ((XRefreshLayout) a(R.id.refreshLayout)).a((com.scwang.smartrefresh.layout.c.b) new b());
        ((XRefreshLayout) a(R.id.refreshLayout)).a((com.scwang.smartrefresh.layout.c.d) new c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void h() {
        com.niming.weipa.e.c.b().p(((BaseActivity) this).currentPage, new d());
    }

    public View a(int i) {
        if (this.p0 == null) {
            this.p0 = new HashMap();
        }
        View view = (View) this.p0.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.p0.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    public void b() {
        HashMap hashMap = this.p0;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.niming.framework.base.e
    public int getViewRes() {
        return com.wechat.zeroone_twenty_five_0125.R.layout.activity_my_message;
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.e
    public void initView(@Nullable Bundle bundle) {
        super.initView(bundle);
        ((TipView) a(R.id.topView)).setTip("私信消息非及时通讯，接收新消息，请下拉刷新");
        setStatusLoading((XRefreshLayout) a(R.id.refreshLayout));
        initTitle((TitleView) a(R.id.titleView), "我的消息");
        g();
        d();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.weipa.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        h();
    }

    @NotNull
    public final com.chad.library.adapter.base.a c() {
        return this.o0;
    }

    public final void a(@NotNull com.chad.library.adapter.base.a aVar) {
        Intrinsics.checkParameterIsNotNull(aVar, "<set-?>");
        this.o0 = aVar;
    }
}
