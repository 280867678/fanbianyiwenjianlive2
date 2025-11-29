package com.niming.weipa.p298ui.profile.activity;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alipay.sdk.util.C1708j;
import com.alipay.sdk.widget.C1721d;
import com.blankj.utilcode.util.ToastUtils;
import com.chad.library.adapter.base.BaseBinderAdapter;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.niming.framework.net.Result;
import com.niming.framework.p291a.JSONUtil;
import com.niming.framework.widget.TitleView;
import com.niming.framework.widget.XRefreshLayout;
import com.niming.weipa.C5205R;
import com.niming.weipa.base.BaseActivity;
import com.niming.weipa.model.MessageListItem;
import com.niming.weipa.p296d.AbsHttpCallback;
import com.niming.weipa.p296d.HttpHelper2;
import com.niming.weipa.p298ui.profile.widget.MyMessageViewBinder;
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
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: MyMessageActivity.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\t\u001a\u00020\nH\u0016J\b\u0010\u000b\u001a\u00020\fH\u0002J\b\u0010\r\u001a\u00020\fH\u0002J\u0012\u0010\u000e\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016J\b\u0010\u0011\u001a\u00020\fH\u0002J\b\u0010\u0012\u001a\u00020\fH\u0014R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\u0014"}, m3940d2 = {"Lcom/niming/weipa/ui/profile/activity/MyMessageActivity;", "Lcom/niming/weipa/base/BaseActivity;", "()V", "adapter", "Lcom/chad/library/adapter/base/BaseBinderAdapter;", "getAdapter", "()Lcom/chad/library/adapter/base/BaseBinderAdapter;", "setAdapter", "(Lcom/chad/library/adapter/base/BaseBinderAdapter;)V", "getViewRes", "", "initRecyclerView", "", "initRefreshLayout", "initView", "savedInstanceState", "Landroid/os/Bundle;", "msgList", "onResume", "Companion", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.profile.activity.MyMessageActivity */
/* loaded from: classes2.dex */
public final class MyMessageActivity extends BaseActivity {

    /* renamed from: a */
    public static final C6013a f31273a = new C6013a(null);
    @NotNull

    /* renamed from: b */
    private BaseBinderAdapter f31274b = new BaseBinderAdapter(null, 1, null);

    /* renamed from: c */
    private HashMap f31275c;

    @JvmStatic
    /* renamed from: a */
    public static final void m8430a(@NotNull Context context) {
        f31273a.m8419a(context);
    }

    /* renamed from: a */
    public View m8431a(int i) {
        if (this.f31275c == null) {
            this.f31275c = new HashMap();
        }
        View view = (View) this.f31275c.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.f31275c.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* renamed from: b */
    public void m8425b() {
        HashMap hashMap = this.f31275c;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.niming.framework.base.IActivity
    public int getViewRes() {
        return R.layout.activity_my_message;
    }

    @NotNull
    /* renamed from: a */
    public final BaseBinderAdapter m8432a() {
        return this.f31274b;
    }

    /* renamed from: a */
    public final void m8429a(@NotNull BaseBinderAdapter aVar) {
        Intrinsics.checkParameterIsNotNull(aVar, "<set-?>");
        this.f31274b = aVar;
    }

    /* compiled from: MyMessageActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007¨\u0006\u0007"}, m3940d2 = {"Lcom/niming/weipa/ui/profile/activity/MyMessageActivity$Companion;", "", "()V", TtmlNode.f19458L, "", "context", "Landroid/content/Context;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.activity.MyMessageActivity$a */
    /* loaded from: classes2.dex */
    public static final class C6013a {
        private C6013a() {
        }

        public /* synthetic */ C6013a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        /* renamed from: a */
        public final void m8419a(@NotNull Context context) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            context.startActivity(new Intent(context, MyMessageActivity.class));
        }
    }

    @Override // com.niming.weipa.base.BaseActivity, com.niming.framework.base.IActivity
    public void initView(@Nullable Bundle bundle) {
        super.initView(bundle);
        ((TipView) m8431a(C5205R.C5207id.topView)).setTip("私信消息非及时通讯，接收新消息，请下拉刷新");
        setStatusLoading((XRefreshLayout) m8431a(C5205R.C5207id.refreshLayout));
        initTitle((TitleView) m8431a(C5205R.C5207id.titleView), "我的消息");
        m8421d();
        m8423c();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.weipa.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        m8420e();
    }

    /* renamed from: c */
    private final void m8423c() {
        RecyclerView recyclerView = (RecyclerView) m8431a(C5205R.C5207id.recyclerView);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView, "recyclerView");
        recyclerView.setAdapter(this.f31274b);
        RecyclerView recyclerView2 = (RecyclerView) m8431a(C5205R.C5207id.recyclerView);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView2, "recyclerView");
        recyclerView2.setLayoutManager(new LinearLayoutManager(this.activity));
        this.f31274b.m27167a(MessageListItem.class, new MyMessageViewBinder(), (DiffUtil.AbstractC1018e) null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MyMessageActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m3940d2 = {"<anonymous>", "", "it", "Lcom/scwang/smartrefresh/layout/api/RefreshLayout;", "onLoadMore"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.activity.MyMessageActivity$b */
    /* loaded from: classes2.dex */
    public static final class C6014b implements AbstractC6691b {
        C6014b() {
        }

        @Override // com.scwang.smartrefresh.layout.p318b.AbstractC6691b
        /* renamed from: a */
        public final void mo5810a(@NotNull RefreshLayout it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            MyMessageActivity.this.currentPage++;
            MyMessageActivity.this.m8420e();
        }
    }

    /* renamed from: d */
    private final void m8421d() {
        ((XRefreshLayout) m8431a(C5205R.C5207id.refreshLayout)).mo5851b(new C6014b());
        ((XRefreshLayout) m8431a(C5205R.C5207id.refreshLayout)).mo5849b(new C6015c());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MyMessageActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m3940d2 = {"<anonymous>", "", "it", "Lcom/scwang/smartrefresh/layout/api/RefreshLayout;", C1721d.f11583g}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.activity.MyMessageActivity$c */
    /* loaded from: classes2.dex */
    public static final class C6015c implements OnRefreshListener {
        C6015c() {
        }

        @Override // com.scwang.smartrefresh.layout.p318b.OnRefreshListener
        /* renamed from: a_ */
        public final void mo5809a_(@NotNull RefreshLayout it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            MyMessageActivity.this.currentPage = 1;
            MyMessageActivity.this.m8420e();
        }
    }

    /* compiled from: MyMessageActivity.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006"}, m3940d2 = {"com/niming/weipa/ui/profile/activity/MyMessageActivity$msgList$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onSuccess", "", C1708j.f11548c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.profile.activity.MyMessageActivity$d */
    /* loaded from: classes2.dex */
    public static final class C6016d extends AbsHttpCallback {
        C6016d() {
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            boolean z = false;
            if (result.isOk()) {
                List parseArray = JSONUtil.m12168b(result.getData(), MessageListItem.class);
                XRefreshLayout xRefreshLayout = (XRefreshLayout) MyMessageActivity.this.m8431a(C5205R.C5207id.refreshLayout);
                if (parseArray.size() >= 15) {
                    z = true;
                }
                xRefreshLayout.mo5865N(z);
                if (MyMessageActivity.this.currentPage == 1) {
                    if (parseArray.isEmpty()) {
                        Activity activity = MyMessageActivity.this.activity;
                        Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
                        OnlyOneTextEmptyView onlyOneTextEmptyView = new OnlyOneTextEmptyView(activity, null, 0, 6, null);
                        onlyOneTextEmptyView.setContent("暂无私信消息");
                        MyMessageActivity.this.m8432a().m27199h(onlyOneTextEmptyView);
                    } else {
                        MyMessageActivity.this.m8432a().m27247b().clear();
                        BaseBinderAdapter a = MyMessageActivity.this.m8432a();
                        Intrinsics.checkExpressionValueIsNotNull(parseArray, "parseArray");
                        a.mo27079b((Collection) parseArray);
                    }
                } else if (parseArray.isEmpty()) {
                    MyMessageActivity myMessageActivity = MyMessageActivity.this;
                    myMessageActivity.currentPage--;
                } else {
                    BaseBinderAdapter a2 = MyMessageActivity.this.m8432a();
                    Intrinsics.checkExpressionValueIsNotNull(parseArray, "parseArray");
                    a2.mo27079b((Collection) parseArray);
                }
            } else {
                ToastUtils.m30052a(result.getMessage(), new Object[0]);
            }
            MyMessageActivity.this.setStatusComplete();
            ((XRefreshLayout) MyMessageActivity.this.m8431a(C5205R.C5207id.refreshLayout)).mo5826q();
            ((XRefreshLayout) MyMessageActivity.this.m8431a(C5205R.C5207id.refreshLayout)).mo5828p();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public final void m8420e() {
        HttpHelper2.m11293a().m11288a(this.currentPage, new C6016d());
    }
}
