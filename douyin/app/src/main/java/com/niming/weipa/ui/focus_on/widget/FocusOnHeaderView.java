package com.niming.weipa.ui.focus_on.widget;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.t;
import com.niming.baseadapter.a;
import com.niming.framework.base.BaseView;
import com.niming.framework.net.Result;
import com.niming.weipa.model.RelationListBean;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.ui.focus_on.adapter.l;
import com.niming.weipa.ui.profile.profile_home.PersonalHomePageActivity;
import com.niming.weipa.widget.f;
import com.wechat.zeroone_twenty_five_0125.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: FocusOnHeaderView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\u0018\u00002\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00030\u0002j\b\u0012\u0004\u0012\u00020\u0003`\u00040\u0001:\u0001\u001eB\r\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0003H\u0002J\b\u0010\u0017\u001a\u00020\u0018H\u0014J\b\u0010\u0019\u001a\u00020\u0015H\u0002J\b\u0010\u001a\u001a\u00020\u0015H\u0014J\u000e\u0010\u001b\u001a\u00020\u00152\u0006\u0010\u001c\u001a\u00020\u000fJ\b\u0010\u001d\u001a\u00020\u0015H\u0014R\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\u001f"}, d2 = {"Lcom/niming/weipa/ui/focus_on/widget/FocusOnHeaderView;", "Lcom/niming/framework/base/BaseView;", "Ljava/util/ArrayList;", "Lcom/niming/weipa/model/RelationListBean;", "Lkotlin/collections/ArrayList;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "adapter", "Lcom/niming/weipa/ui/focus_on/adapter/FocusPlayerAdapter;", "getAdapter", "()Lcom/niming/weipa/ui/focus_on/adapter/FocusPlayerAdapter;", "setAdapter", "(Lcom/niming/weipa/ui/focus_on/adapter/FocusPlayerAdapter;)V", "onClickItem", "Lcom/niming/weipa/ui/focus_on/widget/FocusOnHeaderView$OnClickItemListener;", "getOnClickItem", "()Lcom/niming/weipa/ui/focus_on/widget/FocusOnHeaderView$OnClickItemListener;", "setOnClickItem", "(Lcom/niming/weipa/ui/focus_on/widget/FocusOnHeaderView$OnClickItemListener;)V", "getUserFollow", "", "relationListBean", "getViewRes", "", "initRecyclerView", "initView", "setOnClickItemListener", "onClickItemListener", "update", "OnClickItemListener", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public final class FocusOnHeaderView extends BaseView<ArrayList<RelationListBean>> {
    @Nullable
    private l o0;
    @Nullable
    private a p0;
    private HashMap q0;

    /* compiled from: FocusOnHeaderView.kt */
    /* loaded from: classes2.dex */
    public interface a {
        void a();
    }

    /* compiled from: FocusOnHeaderView.kt */
    /* loaded from: classes2.dex */
    public static final class b extends com.niming.weipa.e.a {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ RelationListBean f8669b;

        b(RelationListBean relationListBean) {
            this.f8669b = relationListBean;
        }

        @Override // com.niming.weipa.e.a
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                FocusOnHeaderView.b(FocusOnHeaderView.this).remove(this.f8669b);
                l adapter = FocusOnHeaderView.this.getAdapter();
                if (adapter != null) {
                    adapter.replaceAll(FocusOnHeaderView.b(FocusOnHeaderView.this));
                }
                a onClickItem = FocusOnHeaderView.this.getOnClickItem();
                if (onClickItem != null) {
                    onClickItem.a();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FocusOnHeaderView.kt */
    /* loaded from: classes2.dex */
    public static final class c implements a.b {
        c() {
        }

        @Override // com.niming.baseadapter.a.b
        public final void a(int i, int i2, int i3) {
            com.niming.framework.b.b b2 = com.niming.framework.b.b.b();
            Intrinsics.checkExpressionValueIsNotNull(b2, "ClickUtils.getInstance()");
            if (!b2.a()) {
                if (i3 == R.id.ivAvatar) {
                    VideoInfo2 videoInfo2 = new VideoInfo2();
                    VideoInfo2.UserBean userBean = new VideoInfo2.UserBean();
                    Object obj = FocusOnHeaderView.b(FocusOnHeaderView.this).get(i);
                    Intrinsics.checkExpressionValueIsNotNull(obj, "data[position]");
                    userBean.setAvatar(((RelationListBean) obj).getAvatar());
                    Object obj2 = FocusOnHeaderView.b(FocusOnHeaderView.this).get(i);
                    Intrinsics.checkExpressionValueIsNotNull(obj2, "data[position]");
                    userBean.setCode(((RelationListBean) obj2).getCode());
                    Object obj3 = FocusOnHeaderView.b(FocusOnHeaderView.this).get(i);
                    Intrinsics.checkExpressionValueIsNotNull(obj3, "data[position]");
                    userBean.setNick(((RelationListBean) obj3).getNick());
                    videoInfo2.setUser(userBean);
                    PersonalHomePageActivity.a aVar = PersonalHomePageActivity.s0;
                    Context context = ((BaseView) FocusOnHeaderView.this).context;
                    Intrinsics.checkExpressionValueIsNotNull(context, "context");
                    aVar.a(context, videoInfo2);
                } else if (i3 == R.id.ivBlueAdd) {
                    FocusOnHeaderView focusOnHeaderView = FocusOnHeaderView.this;
                    Object obj4 = FocusOnHeaderView.b(focusOnHeaderView).get(i);
                    Intrinsics.checkExpressionValueIsNotNull(obj4, "data[position]");
                    focusOnHeaderView.a((RelationListBean) obj4);
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FocusOnHeaderView(@NotNull Context context) {
        super(context);
        Intrinsics.checkParameterIsNotNull(context, "context");
    }

    public static final /* synthetic */ ArrayList b(FocusOnHeaderView focusOnHeaderView) {
        return (ArrayList) focusOnHeaderView.data;
    }

    public View a(int i) {
        if (this.q0 == null) {
            this.q0 = new HashMap();
        }
        View view = (View) this.q0.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.q0.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    public void a() {
        HashMap hashMap = this.q0;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Nullable
    public final l getAdapter() {
        return this.o0;
    }

    @Nullable
    public final a getOnClickItem() {
        return this.p0;
    }

    @Override // com.niming.framework.base.BaseView
    protected int getViewRes() {
        return R.layout.view_header_focus_on;
    }

    @Override // com.niming.framework.base.BaseView
    protected void initView() {
        b();
    }

    public final void setAdapter(@Nullable l lVar) {
        this.o0 = lVar;
    }

    public final void setOnClickItem(@Nullable a aVar) {
        this.p0 = aVar;
    }

    public final void setOnClickItemListener(@NotNull a onClickItemListener) {
        Intrinsics.checkParameterIsNotNull(onClickItemListener, "onClickItemListener");
        this.p0 = onClickItemListener;
    }

    @Override // com.niming.framework.base.BaseView
    protected void update() {
        l lVar = this.o0;
        if (lVar != null) {
            lVar.replaceAll((List) this.data);
        }
    }

    private final void b() {
        f fVar = new f(t.a(17.0f));
        fVar.b(true);
        fVar.d(true);
        Context context = this.context;
        Intrinsics.checkExpressionValueIsNotNull(context, "context");
        this.o0 = new l(context);
        RecyclerView rvFocusOn = (RecyclerView) a(com.niming.weipa.R.id.rvFocusOn);
        Intrinsics.checkExpressionValueIsNotNull(rvFocusOn, "rvFocusOn");
        rvFocusOn.setAdapter(this.o0);
        RecyclerView rvFocusOn2 = (RecyclerView) a(com.niming.weipa.R.id.rvFocusOn);
        Intrinsics.checkExpressionValueIsNotNull(rvFocusOn2, "rvFocusOn");
        rvFocusOn2.setLayoutManager(new LinearLayoutManager(this.context, 0, false));
        ((RecyclerView) a(com.niming.weipa.R.id.rvFocusOn)).addItemDecoration(fVar);
        l lVar = this.o0;
        if (lVar != null) {
            lVar.setOnItemClickListener(new c());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(RelationListBean relationListBean) {
        com.niming.weipa.e.c.b().k(relationListBean.getCode(), new b(relationListBean));
    }
}
