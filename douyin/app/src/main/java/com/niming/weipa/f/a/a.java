package com.niming.weipa.f.a;

import android.app.Activity;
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
import com.niming.weipa.model.MessageIndexModel;
import com.niming.weipa.model.MessageListItem;
import com.niming.weipa.ui.profile.widget.i;
import com.niming.weipa.widget.OnlyOneTextEmptyView;
import com.niming.weipa.widget.TipView;
import com.scwang.smartrefresh.layout.b.j;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: MessageFragment.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\t\u001a\u00020\nH\u0016J\b\u0010\u000b\u001a\u00020\fH\u0002J\b\u0010\r\u001a\u00020\fH\u0002J\b\u0010\u000e\u001a\u00020\fH\u0002J\u0012\u0010\u000f\u001a\u00020\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J\b\u0010\u0012\u001a\u00020\fH\u0002J\b\u0010\u0013\u001a\u00020\fH\u0002J\"\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\n2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0016J\u0012\u0010\u0019\u001a\u00020\f2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0011H\u0016R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\u001c"}, d2 = {"Lcom/niming/weipa/ui/message/MessageFragment;", "Lcom/niming/weipa/base/BaseFragment;", "()V", "adapter", "Lcom/chad/library/adapter/base/BaseBinderAdapter;", "getAdapter", "()Lcom/chad/library/adapter/base/BaseBinderAdapter;", "setAdapter", "(Lcom/chad/library/adapter/base/BaseBinderAdapter;)V", "getViewRes", "", "initData", "", "initRecyclerView", "initRefreshLayout", "initView", "view", "Landroid/view/View;", "messageIndex", "msgList", "onActivityResult", "requestCode", "resultCode", "data", "Landroid/content/Intent;", "onClick", "v", "Companion", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public final class a extends com.niming.weipa.base.a {
    public static final C0292a D0 = new C0292a(null);
    @NotNull
    private com.chad.library.adapter.base.a B0 = new com.chad.library.adapter.base.a(null, 1, null);
    private HashMap C0;

    /* compiled from: MessageFragment.kt */
    /* renamed from: com.niming.weipa.f.a.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0292a {
        private C0292a() {
        }

        @NotNull
        public final a a() {
            Bundle bundle = new Bundle();
            a aVar = new a();
            aVar.setArguments(bundle);
            return aVar;
        }

        public /* synthetic */ C0292a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MessageFragment.kt */
    /* loaded from: classes2.dex */
    public static final class b implements com.scwang.smartrefresh.layout.c.b {
        b() {
        }

        @Override // com.scwang.smartrefresh.layout.c.b
        public final void b(@NotNull j it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            ((com.niming.weipa.base.a) a.this).w0++;
            a.this.z();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MessageFragment.kt */
    /* loaded from: classes2.dex */
    public static final class c implements com.scwang.smartrefresh.layout.c.d {
        c() {
        }

        @Override // com.scwang.smartrefresh.layout.c.d
        public final void a(@NotNull j it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            ((com.niming.weipa.base.a) a.this).w0 = 1;
            a.this.y();
        }
    }

    /* compiled from: MessageFragment.kt */
    /* loaded from: classes2.dex */
    public static final class d extends com.niming.weipa.e.a {
        d() {
        }

        @Override // com.niming.weipa.e.a, c.f.a.e.a, c.f.a.e.c
        public void onFinish() {
            super.onFinish();
            a.this.setStatusComplete();
            ((XRefreshLayout) a.this.a(R.id.refreshLayout)).b();
            ((XRefreshLayout) a.this.a(R.id.refreshLayout)).g();
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                MessageIndexModel messageIndexModel = (MessageIndexModel) g.b(result.getData(), MessageIndexModel.class);
                if (messageIndexModel == null) {
                    Activity activity = ((com.niming.framework.base.a) a.this).q0;
                    Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
                    OnlyOneTextEmptyView onlyOneTextEmptyView = new OnlyOneTextEmptyView(activity, null, 0, 6, null);
                    onlyOneTextEmptyView.setContent("暂无私信消息");
                    a.this.u().d(onlyOneTextEmptyView);
                    return;
                }
                MessageListItem feedback = messageIndexModel.getFeedback();
                MessageListItem notice = messageIndexModel.getNotice();
                List<MessageListItem> msg = messageIndexModel.getMsg();
                if (feedback == null) {
                    feedback = new MessageListItem();
                }
                if (notice == null) {
                    notice = new MessageListItem();
                }
                feedback.setUser_nick("客服中心");
                notice.setUser_nick("平台通知");
                feedback.setTalk_id(MessageListItem.FEEDBACK);
                notice.setTalk_id(MessageListItem.NOTICE);
                msg.add(0, feedback);
                msg.add(1, notice);
                a.this.u().getData().clear();
                com.chad.library.adapter.base.a u = a.this.u();
                Intrinsics.checkExpressionValueIsNotNull(msg, "msg");
                u.a((Collection) msg);
                return;
            }
            ToastUtils.c(result.getMessage(), new Object[0]);
        }
    }

    /* compiled from: MessageFragment.kt */
    /* loaded from: classes2.dex */
    public static final class e extends com.niming.weipa.e.a {
        e() {
        }

        @Override // com.niming.weipa.e.a, c.f.a.e.a, c.f.a.e.c
        public void onFinish() {
            super.onFinish();
            a.this.setStatusComplete();
            ((XRefreshLayout) a.this.a(R.id.refreshLayout)).g();
            ((XRefreshLayout) a.this.a(R.id.refreshLayout)).b();
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            boolean z = false;
            if (result.isOk()) {
                List parseArray = g.a(result.getData(), MessageListItem.class);
                XRefreshLayout xRefreshLayout = (XRefreshLayout) a.this.a(R.id.refreshLayout);
                if (parseArray.size() >= 15) {
                    z = true;
                }
                xRefreshLayout.s(z);
                if (((com.niming.weipa.base.a) a.this).w0 == 1) {
                    if (parseArray.isEmpty()) {
                        Activity activity = ((com.niming.framework.base.a) a.this).q0;
                        Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
                        OnlyOneTextEmptyView onlyOneTextEmptyView = new OnlyOneTextEmptyView(activity, null, 0, 6, null);
                        onlyOneTextEmptyView.setContent("暂无私信消息");
                        a.this.u().d(onlyOneTextEmptyView);
                        return;
                    }
                    a.this.u().getData().clear();
                    com.chad.library.adapter.base.a u = a.this.u();
                    Intrinsics.checkExpressionValueIsNotNull(parseArray, "parseArray");
                    u.a((Collection) parseArray);
                } else if (parseArray.isEmpty()) {
                    a aVar = a.this;
                    ((com.niming.weipa.base.a) aVar).w0--;
                } else {
                    com.chad.library.adapter.base.a u2 = a.this.u();
                    Intrinsics.checkExpressionValueIsNotNull(parseArray, "parseArray");
                    u2.a((Collection) parseArray);
                }
            } else {
                ToastUtils.c(result.getMessage(), new Object[0]);
            }
        }
    }

    private final void v() {
        y();
    }

    private final void w() {
        RecyclerView recyclerView = (RecyclerView) a(R.id.recyclerView);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView, "recyclerView");
        recyclerView.setAdapter(this.B0);
        RecyclerView recyclerView2 = (RecyclerView) a(R.id.recyclerView);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView2, "recyclerView");
        recyclerView2.setLayoutManager(new LinearLayoutManager(this.q0));
        this.B0.a(MessageListItem.class, new i(), (i.f) null);
    }

    private final void x() {
        ((XRefreshLayout) a(R.id.refreshLayout)).a((com.scwang.smartrefresh.layout.c.b) new b());
        ((XRefreshLayout) a(R.id.refreshLayout)).a((com.scwang.smartrefresh.layout.c.d) new c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void y() {
        com.niming.weipa.e.c.b().n(this.w0, new d());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void z() {
        com.niming.weipa.e.c.b().p(this.w0, new e());
    }

    public View a(int i) {
        if (this.C0 == null) {
            this.C0 = new HashMap();
        }
        View view = (View) this.C0.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this.C0.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // com.niming.framework.base.f
    public int getViewRes() {
        return com.wechat.zeroone_twenty_five_0125.R.layout.fragment_message;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i, int i2, @Nullable Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == 111 && i2 == 222) {
            this.w0 = 1;
            y();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@Nullable View view) {
    }

    @Override // com.niming.weipa.base.a, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        t();
    }

    public void t() {
        HashMap hashMap = this.C0;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @NotNull
    public final com.chad.library.adapter.base.a u() {
        return this.B0;
    }

    public final void a(@NotNull com.chad.library.adapter.base.a aVar) {
        Intrinsics.checkParameterIsNotNull(aVar, "<set-?>");
        this.B0 = aVar;
    }

    @Override // com.niming.weipa.base.a, com.niming.framework.base.f
    public void a(@Nullable View view) {
        super.a(view);
        ((TipView) a(R.id.topView)).setTip("私信消息非及时通讯，接收新消息，请下拉刷新");
        setStatusLoading((XRefreshLayout) a(R.id.refreshLayout));
        a((TitleView) a(R.id.titleView), "我的消息");
        x();
        w();
        v();
    }
}
