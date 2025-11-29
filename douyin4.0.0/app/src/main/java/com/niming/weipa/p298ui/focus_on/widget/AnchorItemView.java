package com.niming.weipa.p298ui.focus_on.widget;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.SizeUtils;
import com.lzy.okgo.model.Progress;
import com.niming.baseadapter.BaseAdapter;
import com.niming.framework.base.BaseView;
import com.niming.framework.p291a.C5132b;
import com.niming.weipa.C5205R;
import com.niming.weipa.model.AnchorHotModel;
import com.niming.weipa.model.RelationListBean;
import com.niming.weipa.p298ui.focus_on.activity.AnchorMoreActivity;
import com.niming.weipa.p298ui.profile.profile_home.PersonalHomePageActivity;
import com.niming.weipa.p298ui.search.adapter.FindAnchorResultAdapter;
import com.niming.weipa.utils.C6545i;
import com.niming.weipa.widget.SpaceViewItemLine;
import com.wechat.gogogo_0423.R;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: AnchorItemView.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\b\u0010\f\u001a\u00020\rH\u0014J\b\u0010\u000e\u001a\u00020\u000fH\u0002J\b\u0010\u0010\u001a\u00020\u000fH\u0014J\b\u0010\u0011\u001a\u00020\u000fH\u0014R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006\u0012"}, m3940d2 = {"Lcom/niming/weipa/ui/focus_on/widget/AnchorItemView;", "Lcom/niming/framework/base/BaseView;", "Lcom/niming/weipa/model/AnchorHotModel;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "adapter", "Lcom/niming/weipa/ui/search/adapter/FindAnchorResultAdapter;", "getAdapter", "()Lcom/niming/weipa/ui/search/adapter/FindAnchorResultAdapter;", "setAdapter", "(Lcom/niming/weipa/ui/search/adapter/FindAnchorResultAdapter;)V", "getViewRes", "", "initRecyclerView", "", "initView", "update", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.focus_on.widget.AnchorItemView */
/* loaded from: classes2.dex */
public final class AnchorItemView extends BaseView<AnchorHotModel> {
    @Nullable

    /* renamed from: a */
    private FindAnchorResultAdapter f30308a;

    /* renamed from: b */
    private HashMap f30309b;

    /* renamed from: a */
    public View m9697a(int i) {
        if (this.f30309b == null) {
            this.f30309b = new HashMap();
        }
        View view = (View) this.f30309b.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.f30309b.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* renamed from: a */
    public void m9698a() {
        HashMap hashMap = this.f30309b;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.niming.framework.base.BaseView
    protected int getViewRes() {
        return R.layout.item_view_anchor;
    }

    /* compiled from: AnchorItemView.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/widget/TextView;", "kotlin.jvm.PlatformType", "invoke"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.widget.AnchorItemView$b */
    /* loaded from: classes2.dex */
    static final class C5673b extends Lambda implements Function1<TextView, Unit> {
        C5673b() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Unit invoke(TextView textView) {
            m9691a(textView);
            return Unit.INSTANCE;
        }

        /* renamed from: a */
        public final void m9691a(TextView textView) {
            AnchorMoreActivity.C5498a aVar = AnchorMoreActivity.f29920a;
            Context context = AnchorItemView.this.context;
            Intrinsics.checkExpressionValueIsNotNull(context, "context");
            AnchorHotModel data = AnchorItemView.m9692b(AnchorItemView.this);
            Intrinsics.checkExpressionValueIsNotNull(data, "data");
            int id = data.getId();
            AnchorHotModel data2 = AnchorItemView.m9692b(AnchorItemView.this);
            Intrinsics.checkExpressionValueIsNotNull(data2, "data");
            String title = data2.getTitle();
            Intrinsics.checkExpressionValueIsNotNull(title, "data.title");
            aVar.m10426a(context, id, title);
        }
    }

    /* compiled from: AnchorItemView.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, m3940d2 = {"<anonymous>", "", "it", "Landroid/widget/ImageView;", "kotlin.jvm.PlatformType", "invoke"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.widget.AnchorItemView$c */
    /* loaded from: classes2.dex */
    static final class C5674c extends Lambda implements Function1<ImageView, Unit> {
        C5674c() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Unit invoke(ImageView imageView) {
            m9690a(imageView);
            return Unit.INSTANCE;
        }

        /* renamed from: a */
        public final void m9690a(ImageView imageView) {
            AnchorMoreActivity.C5498a aVar = AnchorMoreActivity.f29920a;
            Context context = AnchorItemView.this.context;
            Intrinsics.checkExpressionValueIsNotNull(context, "context");
            AnchorHotModel data = AnchorItemView.m9692b(AnchorItemView.this);
            Intrinsics.checkExpressionValueIsNotNull(data, "data");
            int id = data.getId();
            AnchorHotModel data2 = AnchorItemView.m9692b(AnchorItemView.this);
            Intrinsics.checkExpressionValueIsNotNull(data2, "data");
            String title = data2.getTitle();
            Intrinsics.checkExpressionValueIsNotNull(title, "data.title");
            aVar.m10426a(context, id, title);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnchorItemView(@NotNull Context context) {
        super(context);
        Intrinsics.checkParameterIsNotNull(context, "context");
    }

    /* renamed from: b */
    public static final /* synthetic */ AnchorHotModel m9692b(AnchorItemView anchorItemView) {
        return (AnchorHotModel) anchorItemView.data;
    }

    @Nullable
    public final FindAnchorResultAdapter getAdapter() {
        return this.f30308a;
    }

    public final void setAdapter(@Nullable FindAnchorResultAdapter eVar) {
        this.f30308a = eVar;
    }

    @Override // com.niming.framework.base.BaseView
    protected void initView() {
        m9693b();
        C6545i.m6557a((TextView) m9697a(C5205R.C5207id.tvMore), 0L, new C5673b(), 1, null);
        C6545i.m6557a((ImageView) m9697a(C5205R.C5207id.ivArrowMore), 0L, new C5674c(), 1, null);
    }

    /* renamed from: b */
    private final void m9693b() {
        Context context = this.context;
        Intrinsics.checkExpressionValueIsNotNull(context, "context");
        this.f30308a = new FindAnchorResultAdapter(context);
        RecyclerView recyclerView = (RecyclerView) m9697a(C5205R.C5207id.recyclerView);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView, "recyclerView");
        recyclerView.setAdapter(this.f30308a);
        RecyclerView recyclerView2 = (RecyclerView) m9697a(C5205R.C5207id.recyclerView);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView2, "recyclerView");
        recyclerView2.setLayoutManager(new LinearLayoutManager(this.context));
        SpaceViewItemLine fVar = new SpaceViewItemLine(SizeUtils.m30309a(17.0f));
        fVar.m6065b(true);
        fVar.m6066a(false);
        ((RecyclerView) m9697a(C5205R.C5207id.recyclerView)).addItemDecoration(fVar);
        FindAnchorResultAdapter eVar = this.f30308a;
        if (eVar != null) {
            eVar.setOnItemClickListener(new C5672a());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AnchorItemView.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0006"}, m3940d2 = {"<anonymous>", "", "position", "", Progress.TAG, "id", "onItemClick"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.focus_on.widget.AnchorItemView$a */
    /* loaded from: classes2.dex */
    public static final class C5672a implements BaseAdapter.AbstractC5107a {
        C5672a() {
        }

        @Override // com.niming.baseadapter.BaseAdapter.AbstractC5107a
        /* renamed from: a */
        public final void mo6818a(int i, int i2, int i3) {
            List<RelationListBean> data;
            RelationListBean relationListBean;
            C5132b b = C5132b.m12191b();
            Intrinsics.checkExpressionValueIsNotNull(b, "ClickUtils.getInstance()");
            if (!b.m12190c()) {
                PersonalHomePageActivity.C6097a aVar = PersonalHomePageActivity.f31430a;
                Context context = AnchorItemView.this.context;
                Intrinsics.checkExpressionValueIsNotNull(context, "context");
                FindAnchorResultAdapter adapter = AnchorItemView.this.getAdapter();
                aVar.m8152a(context, (adapter == null || (data = adapter.getData()) == null || (relationListBean = data.get(i)) == null) ? null : relationListBean.getCode());
            }
        }
    }

    @Override // com.niming.framework.base.BaseView
    protected void update() {
        FindAnchorResultAdapter eVar = this.f30308a;
        if (eVar != null) {
            T data = this.data;
            Intrinsics.checkExpressionValueIsNotNull(data, "data");
            eVar.replaceAll(((AnchorHotModel) data).getMember());
        }
        TextView tvAnchorTitle = (TextView) m9697a(C5205R.C5207id.tvAnchorTitle);
        Intrinsics.checkExpressionValueIsNotNull(tvAnchorTitle, "tvAnchorTitle");
        T data2 = this.data;
        Intrinsics.checkExpressionValueIsNotNull(data2, "data");
        tvAnchorTitle.setText(((AnchorHotModel) data2).getTitle());
    }
}
