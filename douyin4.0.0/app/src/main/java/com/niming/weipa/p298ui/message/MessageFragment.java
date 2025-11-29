package com.niming.weipa.p298ui.message;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alipay.sdk.util.C1708j;
import com.alipay.sdk.widget.C1721d;
import com.blankj.utilcode.util.ToastUtils;
import com.chad.library.adapter.base.BaseBinderAdapter;
import com.niming.framework.net.Result;
import com.niming.framework.p291a.JSONUtil;
import com.niming.framework.widget.TitleView;
import com.niming.framework.widget.XRefreshLayout;
import com.niming.weipa.C5205R;
import com.niming.weipa.base.AbstractC5212a;
import com.niming.weipa.model.MessageIndexModel;
import com.niming.weipa.model.MessageListItem;
import com.niming.weipa.model.NoticeEvent;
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
import kotlin.TypeCastException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: MessageFragment.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\t\u001a\u00020\nH\u0016J\b\u0010\u000b\u001a\u00020\fH\u0002J\b\u0010\r\u001a\u00020\fH\u0002J\b\u0010\u000e\u001a\u00020\fH\u0002J\u0012\u0010\u000f\u001a\u00020\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J\b\u0010\u0012\u001a\u00020\fH\u0002J\b\u0010\u0013\u001a\u00020\fH\u0002J\"\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\n2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0016J\u0012\u0010\u0019\u001a\u00020\f2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0011H\u0016J\u0010\u0010\u001b\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\u001dH\u0007R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\u001f"}, m3940d2 = {"Lcom/niming/weipa/ui/message/MessageFragment;", "Lcom/niming/weipa/base/BaseFragment;", "()V", "adapter", "Lcom/chad/library/adapter/base/BaseBinderAdapter;", "getAdapter", "()Lcom/chad/library/adapter/base/BaseBinderAdapter;", "setAdapter", "(Lcom/chad/library/adapter/base/BaseBinderAdapter;)V", "getViewRes", "", "initData", "", "initRecyclerView", "initRefreshLayout", "initView", "view", "Landroid/view/View;", "messageIndex", "msgList", "onActivityResult", "requestCode", "resultCode", "data", "Landroid/content/Intent;", "onClick", "v", "onNoticeEvent", "notice", "Lcom/niming/weipa/model/NoticeEvent;", "Companion", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.a.a  reason: from Kotlin metadata */
/* loaded from: classes2.dex */
public final class MessageFragment extends AbstractC5212a {

    /* renamed from: j */
    public static final C5292a f29419j = new C5292a(null);
    @NotNull

    /* renamed from: k */
    private BaseBinderAdapter f29420k = new BaseBinderAdapter(null, 1, null);

    /* renamed from: l */
    private HashMap f29421l;

    /* renamed from: a */
    public View m11057a(int i) {
        if (this.f29421l == null) {
            this.f29421l = new HashMap();
        }
        View view = (View) this.f29421l.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this.f29421l.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // com.niming.framework.base.IFragment
    /* renamed from: i */
    public int mo6927i() {
        return R.layout.fragment_message;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@Nullable View view) {
    }

    @Override // com.niming.weipa.base.AbstractC5212a, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        m11047s();
    }

    /* renamed from: s */
    public void m11047s() {
        HashMap hashMap = this.f29421l;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    /* renamed from: a */
    public final void m11056a(@NotNull BaseBinderAdapter aVar) {
        Intrinsics.checkParameterIsNotNull(aVar, "<set-?>");
        this.f29420k = aVar;
    }

    @NotNull
    /* renamed from: r */
    public final BaseBinderAdapter m11048r() {
        return this.f29420k;
    }

    /* compiled from: MessageFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, m3940d2 = {"Lcom/niming/weipa/ui/message/MessageFragment$Companion;", "", "()V", "newInstance", "Lcom/niming/weipa/ui/message/MessageFragment;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.a.a$a */
    /* loaded from: classes2.dex */
    public static final class C5292a {
        private C5292a() {
        }

        public /* synthetic */ C5292a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final MessageFragment m11041a() {
            Bundle bundle = new Bundle();
            MessageFragment aVar = new MessageFragment();
            aVar.setArguments(bundle);
            return aVar;
        }
    }

    @Override // com.niming.weipa.base.AbstractC5212a, com.niming.framework.base.IFragment
    /* renamed from: a */
    public void mo6934a(@Nullable View view) {
        super.mo6934a(view);
        ((TipView) m11057a(C5205R.C5207id.topView)).setTip("私信消息非及时通讯，接收新消息，请下拉刷新");
        setStatusLoading((XRefreshLayout) m11057a(C5205R.C5207id.refreshLayout));
        m11492a((TitleView) m11057a(C5205R.C5207id.titleView), "我的消息");
        TitleView titleView = (TitleView) m11057a(C5205R.C5207id.titleView);
        Intrinsics.checkExpressionValueIsNotNull(titleView, "titleView");
        ImageView leftButton = titleView.getLeftButton();
        Intrinsics.checkExpressionValueIsNotNull(leftButton, "titleView.leftButton");
        leftButton.setVisibility(8);
        m11044v();
        m11045u();
        m11046t();
    }

    /* renamed from: t */
    private final void m11046t() {
        m11043w();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    /* renamed from: a */
    public final void m11055a(@NotNull NoticeEvent notice) {
        Intrinsics.checkParameterIsNotNull(notice, "notice");
        if (notice.isCode(1)) {
            Object data = notice.getData();
            if (data == null) {
                throw new TypeCastException("null cannot be cast to non-null type kotlin.Int");
            } else if (((Integer) data).intValue() == 3) {
                m11046t();
            }
        }
    }

    /* renamed from: u */
    private final void m11045u() {
        RecyclerView recyclerView = (RecyclerView) m11057a(C5205R.C5207id.recyclerView);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView, "recyclerView");
        recyclerView.setAdapter(this.f29420k);
        RecyclerView recyclerView2 = (RecyclerView) m11057a(C5205R.C5207id.recyclerView);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView2, "recyclerView");
        recyclerView2.setLayoutManager(new LinearLayoutManager(this.f28719c));
        this.f29420k.m27167a(MessageListItem.class, new MyMessageViewBinder(), (DiffUtil.AbstractC1018e) null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MessageFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m3940d2 = {"<anonymous>", "", "it", "Lcom/scwang/smartrefresh/layout/api/RefreshLayout;", "onLoadMore"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.a.a$b */
    /* loaded from: classes2.dex */
    public static final class C5293b implements AbstractC6691b {
        C5293b() {
        }

        @Override // com.scwang.smartrefresh.layout.p318b.AbstractC6691b
        /* renamed from: a */
        public final void mo5810a(@NotNull RefreshLayout it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            MessageFragment.this.f29122h++;
            MessageFragment.this.m11042x();
        }
    }

    /* renamed from: v */
    private final void m11044v() {
        ((XRefreshLayout) m11057a(C5205R.C5207id.refreshLayout)).mo5851b(new C5293b());
        ((XRefreshLayout) m11057a(C5205R.C5207id.refreshLayout)).mo5849b(new C5294c());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MessageFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m3940d2 = {"<anonymous>", "", "it", "Lcom/scwang/smartrefresh/layout/api/RefreshLayout;", C1721d.f11583g}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.a.a$c */
    /* loaded from: classes2.dex */
    public static final class C5294c implements OnRefreshListener {
        C5294c() {
        }

        @Override // com.scwang.smartrefresh.layout.p318b.OnRefreshListener
        /* renamed from: a_ */
        public final void mo5809a_(@NotNull RefreshLayout it) {
            Intrinsics.checkParameterIsNotNull(it, "it");
            MessageFragment.this.f29122h = 1;
            MessageFragment.this.m11043w();
        }
    }

    /* compiled from: MessageFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0014¨\u0006\u0007"}, m3940d2 = {"com/niming/weipa/ui/message/MessageFragment$messageIndex$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onFinish", "", "onSuccess", C1708j.f11548c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.a.a$d */
    /* loaded from: classes2.dex */
    public static final class C5295d extends AbsHttpCallback {
        C5295d() {
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback, com.lzy.okgo.p280b.AbsCallback, com.lzy.okgo.p280b.Callback
        public void onFinish() {
            super.onFinish();
            MessageFragment.this.setStatusComplete();
            ((XRefreshLayout) MessageFragment.this.m11057a(C5205R.C5207id.refreshLayout)).mo5828p();
            ((XRefreshLayout) MessageFragment.this.m11057a(C5205R.C5207id.refreshLayout)).mo5826q();
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                MessageIndexModel messageIndexModel = (MessageIndexModel) JSONUtil.m12169a(result.getData(), MessageIndexModel.class);
                if (messageIndexModel == null) {
                    Activity activity = MessageFragment.this.f28719c;
                    Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
                    OnlyOneTextEmptyView onlyOneTextEmptyView = new OnlyOneTextEmptyView(activity, null, 0, 6, null);
                    onlyOneTextEmptyView.setContent("暂无私信消息");
                    MessageFragment.this.m11048r().m27199h(onlyOneTextEmptyView);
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
                MessageFragment.this.m11048r().m27247b().clear();
                BaseBinderAdapter r = MessageFragment.this.m11048r();
                Intrinsics.checkExpressionValueIsNotNull(msg, "msg");
                r.mo27079b((Collection) msg);
                return;
            }
            ToastUtils.m30052a(result.getMessage(), new Object[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: w */
    public final void m11043w() {
        HttpHelper2.m11293a().m11255b(this.f29122h, new C5295d());
    }

    /* compiled from: MessageFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0014¨\u0006\u0007"}, m3940d2 = {"com/niming/weipa/ui/message/MessageFragment$msgList$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onFinish", "", "onSuccess", C1708j.f11548c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.a.a$e */
    /* loaded from: classes2.dex */
    public static final class C5296e extends AbsHttpCallback {
        C5296e() {
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback, com.lzy.okgo.p280b.AbsCallback, com.lzy.okgo.p280b.Callback
        public void onFinish() {
            super.onFinish();
            MessageFragment.this.setStatusComplete();
            ((XRefreshLayout) MessageFragment.this.m11057a(C5205R.C5207id.refreshLayout)).mo5826q();
            ((XRefreshLayout) MessageFragment.this.m11057a(C5205R.C5207id.refreshLayout)).mo5828p();
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            boolean z = false;
            if (result.isOk()) {
                List parseArray = JSONUtil.m12168b(result.getData(), MessageListItem.class);
                XRefreshLayout xRefreshLayout = (XRefreshLayout) MessageFragment.this.m11057a(C5205R.C5207id.refreshLayout);
                if (parseArray.size() >= 15) {
                    z = true;
                }
                xRefreshLayout.mo5865N(z);
                if (MessageFragment.this.f29122h == 1) {
                    if (parseArray.isEmpty()) {
                        Activity activity = MessageFragment.this.f28719c;
                        Intrinsics.checkExpressionValueIsNotNull(activity, "activity");
                        OnlyOneTextEmptyView onlyOneTextEmptyView = new OnlyOneTextEmptyView(activity, null, 0, 6, null);
                        onlyOneTextEmptyView.setContent("暂无私信消息");
                        MessageFragment.this.m11048r().m27199h(onlyOneTextEmptyView);
                        return;
                    }
                    MessageFragment.this.m11048r().m27247b().clear();
                    BaseBinderAdapter r = MessageFragment.this.m11048r();
                    Intrinsics.checkExpressionValueIsNotNull(parseArray, "parseArray");
                    r.mo27079b((Collection) parseArray);
                } else if (parseArray.isEmpty()) {
                    MessageFragment aVar = MessageFragment.this;
                    aVar.f29122h--;
                } else {
                    BaseBinderAdapter r2 = MessageFragment.this.m11048r();
                    Intrinsics.checkExpressionValueIsNotNull(parseArray, "parseArray");
                    r2.mo27079b((Collection) parseArray);
                }
            } else {
                ToastUtils.m30052a(result.getMessage(), new Object[0]);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: x */
    public final void m11042x() {
        HttpHelper2.m11293a().m11288a(this.f29122h, new C5296e());
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i, int i2, @Nullable Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == 111 && i2 == 222) {
            this.f29122h = 1;
            m11043w();
        }
    }
}
