package com.niming.weipa.p298ui.focus_on.widget;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alipay.sdk.util.C1708j;
import com.blankj.utilcode.util.ConvertUtils;
import com.lzy.okgo.model.Progress;
import com.niming.baseadapter.BaseAdapter;
import com.niming.framework.base.BaseView;
import com.niming.framework.net.Result;
import com.niming.framework.p291a.C5132b;
import com.niming.weipa.C5205R;
import com.niming.weipa.model.RelationListBean;
import com.niming.weipa.model.VideoInfo2;
import com.niming.weipa.p296d.AbsHttpCallback;
import com.niming.weipa.p296d.HttpHelper2;
import com.niming.weipa.p298ui.focus_on.adapter.FocusPlayerAdapter;
import com.niming.weipa.p298ui.profile.profile_home.PersonalHomePageActivity;
import com.niming.weipa.widget.SpaceViewItemLine;
import com.wechat.gogogo_0423.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: FocusOnHeaderView.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\u0018\u00002\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00030\u0002j\b\u0012\u0004\u0012\u00020\u0003`\u00040\u0001:\u0001\u001eB\r\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0003H\u0002J\b\u0010\u0017\u001a\u00020\u0018H\u0014J\b\u0010\u0019\u001a\u00020\u0015H\u0002J\b\u0010\u001a\u001a\u00020\u0015H\u0014J\u000e\u0010\u001b\u001a\u00020\u00152\u0006\u0010\u001c\u001a\u00020\u000fJ\b\u0010\u001d\u001a\u00020\u0015H\u0014R\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\u001f"}, m3940d2 = {"Lcom/niming/weipa/ui/focus_on/widget/FocusOnHeaderView;", "Lcom/niming/framework/base/BaseView;", "Ljava/util/ArrayList;", "Lcom/niming/weipa/model/RelationListBean;", "Lkotlin/collections/ArrayList;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "adapter", "Lcom/niming/weipa/ui/focus_on/adapter/FocusPlayerAdapter;", "getAdapter", "()Lcom/niming/weipa/ui/focus_on/adapter/FocusPlayerAdapter;", "setAdapter", "(Lcom/niming/weipa/ui/focus_on/adapter/FocusPlayerAdapter;)V", "onClickItem", "Lcom/niming/weipa/ui/focus_on/widget/FocusOnHeaderView$OnClickItemListener;", "getOnClickItem", "()Lcom/niming/weipa/ui/focus_on/widget/FocusOnHeaderView$OnClickItemListener;", "setOnClickItem", "(Lcom/niming/weipa/ui/focus_on/widget/FocusOnHeaderView$OnClickItemListener;)V", "getUserFollow", "", "relationListBean", "getViewRes", "", "initRecyclerView", "initView", "setOnClickItemListener", "onClickItemListener", "update", "OnClickItemListener", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.focus_on.widget.FocusOnHeaderView */
/* loaded from: classes2.dex */
public final class FocusOnHeaderView extends BaseView<ArrayList<RelationListBean>> {
    @Nullable

    /* renamed from: a */
    private FocusPlayerAdapter f30330a;
    @Nullable

    /* renamed from: b */
    private AbstractC5680a f30331b;

    /* renamed from: c */
    private HashMap f30332c;

    /* compiled from: FocusOnHeaderView.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004"}, m3940d2 = {"Lcom/niming/weipa/ui/focus_on/widget/FocusOnHeaderView$OnClickItemListener;", "", "onClickItem", "", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.widget.FocusOnHeaderView$a */
    /* loaded from: classes2.dex */
    public interface AbstractC5680a {
        /* renamed from: a */
        void mo9279a();
    }

    /* renamed from: a */
    public View m9661a(int i) {
        if (this.f30332c == null) {
            this.f30332c = new HashMap();
        }
        View view = (View) this.f30332c.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.f30332c.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* renamed from: a */
    public void m9662a() {
        HashMap hashMap = this.f30332c;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.niming.framework.base.BaseView
    protected int getViewRes() {
        return R.layout.view_header_focus_on;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FocusOnHeaderView(@NotNull Context context) {
        super(context);
        Intrinsics.checkParameterIsNotNull(context, "context");
    }

    /* renamed from: a */
    public static final /* synthetic */ ArrayList m9659a(FocusOnHeaderView focusOnHeaderView) {
        return (ArrayList) focusOnHeaderView.data;
    }

    @Nullable
    public final FocusPlayerAdapter getAdapter() {
        return this.f30330a;
    }

    public final void setAdapter(@Nullable FocusPlayerAdapter lVar) {
        this.f30330a = lVar;
    }

    @Override // com.niming.framework.base.BaseView
    protected void initView() {
        m9655b();
    }

    @Override // com.niming.framework.base.BaseView
    protected void update() {
        FocusPlayerAdapter lVar = this.f30330a;
        if (lVar != null) {
            lVar.replaceAll((List) this.data);
        }
    }

    /* renamed from: b */
    private final void m9655b() {
        SpaceViewItemLine fVar = new SpaceViewItemLine(ConvertUtils.m29091a(17.0f));
        fVar.m6066a(true);
        fVar.m6065b(true);
        Context context = this.context;
        Intrinsics.checkExpressionValueIsNotNull(context, "context");
        this.f30330a = new FocusPlayerAdapter(context);
        RecyclerView rvFocusOn = (RecyclerView) m9661a(C5205R.C5207id.rvFocusOn);
        Intrinsics.checkExpressionValueIsNotNull(rvFocusOn, "rvFocusOn");
        rvFocusOn.setAdapter(this.f30330a);
        RecyclerView rvFocusOn2 = (RecyclerView) m9661a(C5205R.C5207id.rvFocusOn);
        Intrinsics.checkExpressionValueIsNotNull(rvFocusOn2, "rvFocusOn");
        rvFocusOn2.setLayoutManager(new LinearLayoutManager(this.context, 0, false));
        ((RecyclerView) m9661a(C5205R.C5207id.rvFocusOn)).addItemDecoration(fVar);
        FocusPlayerAdapter lVar = this.f30330a;
        if (lVar != null) {
            lVar.setOnItemClickListener(new C5682c());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FocusOnHeaderView.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0006"}, m3940d2 = {"<anonymous>", "", "position", "", Progress.TAG, "id", "onItemClick"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.widget.FocusOnHeaderView$c */
    /* loaded from: classes2.dex */
    public static final class C5682c implements BaseAdapter.AbstractC5107a {
        C5682c() {
        }

        @Override // com.niming.baseadapter.BaseAdapter.AbstractC5107a
        /* renamed from: a */
        public final void mo6818a(int i, int i2, int i3) {
            C5132b b = C5132b.m12191b();
            Intrinsics.checkExpressionValueIsNotNull(b, "ClickUtils.getInstance()");
            if (!b.m12190c()) {
                if (i3 == R.id.ivAvatar) {
                    VideoInfo2 videoInfo2 = new VideoInfo2();
                    VideoInfo2.UserBean userBean = new VideoInfo2.UserBean();
                    Object obj = FocusOnHeaderView.m9659a(FocusOnHeaderView.this).get(i);
                    Intrinsics.checkExpressionValueIsNotNull(obj, "data[position]");
                    userBean.setAvatar(((RelationListBean) obj).getAvatar());
                    Object obj2 = FocusOnHeaderView.m9659a(FocusOnHeaderView.this).get(i);
                    Intrinsics.checkExpressionValueIsNotNull(obj2, "data[position]");
                    userBean.setCode(((RelationListBean) obj2).getCode());
                    Object obj3 = FocusOnHeaderView.m9659a(FocusOnHeaderView.this).get(i);
                    Intrinsics.checkExpressionValueIsNotNull(obj3, "data[position]");
                    userBean.setNick(((RelationListBean) obj3).getNick());
                    videoInfo2.setUser(userBean);
                    PersonalHomePageActivity.C6097a aVar = PersonalHomePageActivity.f31430a;
                    Context context = FocusOnHeaderView.this.context;
                    Intrinsics.checkExpressionValueIsNotNull(context, "context");
                    aVar.m8153a(context, videoInfo2);
                } else if (i3 == R.id.ivBlueAdd) {
                    FocusOnHeaderView focusOnHeaderView = FocusOnHeaderView.this;
                    Object obj4 = FocusOnHeaderView.m9659a(focusOnHeaderView).get(i);
                    Intrinsics.checkExpressionValueIsNotNull(obj4, "data[position]");
                    focusOnHeaderView.m9660a((RelationListBean) obj4);
                }
            }
        }
    }

    /* compiled from: FocusOnHeaderView.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0014¨\u0006\u0006"}, m3940d2 = {"com/niming/weipa/ui/focus_on/widget/FocusOnHeaderView$getUserFollow$1", "Lcom/niming/weipa/net/AbsHttpCallback;", "onSuccess", "", C1708j.f11548c, "Lcom/niming/framework/net/Result;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.widget.FocusOnHeaderView$b */
    /* loaded from: classes2.dex */
    public static final class C5681b extends AbsHttpCallback {

        /* renamed from: b */
        final /* synthetic */ RelationListBean f30334b;

        C5681b(RelationListBean relationListBean) {
            this.f30334b = relationListBean;
        }

        @Override // com.niming.weipa.p296d.AbsHttpCallback
        protected void onSuccess(@NotNull Result result) {
            Intrinsics.checkParameterIsNotNull(result, "result");
            if (result.isOk()) {
                FocusOnHeaderView.m9659a(FocusOnHeaderView.this).remove(this.f30334b);
                FocusPlayerAdapter adapter = FocusOnHeaderView.this.getAdapter();
                if (adapter != null) {
                    adapter.replaceAll(FocusOnHeaderView.m9659a(FocusOnHeaderView.this));
                }
                AbstractC5680a onClickItem = FocusOnHeaderView.this.getOnClickItem();
                if (onClickItem != null) {
                    onClickItem.mo9279a();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public final void m9660a(RelationListBean relationListBean) {
        HttpHelper2.m11293a().m11179m(relationListBean.getCode(), new C5681b(relationListBean));
    }

    @Nullable
    public final AbstractC5680a getOnClickItem() {
        return this.f30331b;
    }

    public final void setOnClickItem(@Nullable AbstractC5680a aVar) {
        this.f30331b = aVar;
    }

    public final void setOnClickItemListener(@NotNull AbstractC5680a onClickItemListener) {
        Intrinsics.checkParameterIsNotNull(onClickItemListener, "onClickItemListener");
        this.f30331b = onClickItemListener;
    }
}
