package com.niming.weipa.p298ui.search.view;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.lxj.xpopup.impl.PartShadowPopupView;
import com.lzy.okgo.model.Progress;
import com.niming.baseadapter.BaseAdapter;
import com.niming.framework.p291a.C5132b;
import com.niming.framework.widget.dialog.C5203a;
import com.niming.weipa.C5205R;
import com.niming.weipa.model.TypePopupModel;
import com.niming.weipa.p298ui.search.adapter.TypePopupAdapter;
import com.wechat.gogogo_0423.R;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: TypePopupView.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0018B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\u0010\u0007J\b\u0010\u0012\u001a\u00020\u0013H\u0014J\b\u0010\u0014\u001a\u00020\u0015H\u0002J\b\u0010\u0016\u001a\u00020\u0015H\u0014J\u0015\u0010\u0010\u001a\u00020\u00152\u0006\u0010\f\u001a\u00020\rH\u0007¢\u0006\u0002\b\u0017R \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001c\u0010\f\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u0019"}, m3940d2 = {"Lcom/niming/weipa/ui/search/view/TypePopupView;", "Lcom/lxj/xpopup/impl/PartShadowPopupView;", "context", "Landroid/content/Context;", "datas", "", "Lcom/niming/weipa/model/TypePopupModel;", "(Landroid/content/Context;Ljava/util/List;)V", "getDatas", "()Ljava/util/List;", "setDatas", "(Ljava/util/List;)V", "onItemClickListener", "Lcom/niming/weipa/ui/search/view/TypePopupView$OnItemClickListener;", "getOnItemClickListener", "()Lcom/niming/weipa/ui/search/view/TypePopupView$OnItemClickListener;", "setOnItemClickListener", "(Lcom/niming/weipa/ui/search/view/TypePopupView$OnItemClickListener;)V", "getImplLayoutId", "", "initRecyclerView", "", "onCreate", "setOnItemClickListener1", "OnItemClickListener", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* renamed from: com.niming.weipa.ui.search.view.TypePopupView */
/* loaded from: classes2.dex */
public final class TypePopupView extends PartShadowPopupView {
    @Nullable

    /* renamed from: p */
    private AbstractC6364a f32110p;
    @NotNull

    /* renamed from: q */
    private List<? extends TypePopupModel> f32111q;

    /* renamed from: r */
    private HashMap f32112r;

    /* compiled from: TypePopupView.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, m3940d2 = {"Lcom/niming/weipa/ui/search/view/TypePopupView$OnItemClickListener;", "", "onClickListener", "", "position", "", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.search.view.TypePopupView$a */
    /* loaded from: classes2.dex */
    public interface AbstractC6364a {
        /* renamed from: a */
        void mo7157a(int i);
    }

    /* renamed from: a */
    public View m7161a(int i) {
        if (this.f32112r == null) {
            this.f32112r = new HashMap();
        }
        View view = (View) this.f32112r.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.f32112r.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return R.layout.popup_view_video_type;
    }

    /* renamed from: v */
    public void m7159v() {
        HashMap hashMap = this.f32112r;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TypePopupView(@NotNull Context context, @NotNull List<? extends TypePopupModel> datas) {
        super(context);
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(datas, "datas");
        this.f32111q = datas;
    }

    @NotNull
    public final List<TypePopupModel> getDatas() {
        return this.f32111q;
    }

    public final void setDatas(@NotNull List<? extends TypePopupModel> list) {
        Intrinsics.checkParameterIsNotNull(list, "<set-?>");
        this.f32111q = list;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.BasePopupView
    /* renamed from: k */
    public void mo7160k() {
        super.mo7160k();
        m7158w();
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [com.niming.weipa.ui.search.a.j, T] */
    /* renamed from: w */
    private final void m7158w() {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Context context = getContext();
        Intrinsics.checkExpressionValueIsNotNull(context, "context");
        objectRef.element = new TypePopupAdapter(context);
        RecyclerView recyclerView = (RecyclerView) m7161a(C5205R.C5207id.recyclerView);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView, "recyclerView");
        recyclerView.setAdapter((TypePopupAdapter) objectRef.element);
        RecyclerView recyclerView2 = (RecyclerView) m7161a(C5205R.C5207id.recyclerView);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView2, "recyclerView");
        recyclerView2.setLayoutManager(new LinearLayoutManager(getContext()));
        C5203a aVar = new C5203a(getContext(), 1);
        Drawable a = ContextCompat.m39737a(getContext(), (int) R.drawable.white240_diveder);
        if (a == null) {
            Intrinsics.throwNpe();
        }
        aVar.m11542a(a);
        ((RecyclerView) m7161a(C5205R.C5207id.recyclerView)).addItemDecoration(aVar);
        ((TypePopupAdapter) objectRef.element).setOnItemClickListener(new C6365b(objectRef));
        ((TypePopupAdapter) objectRef.element).replaceAll(this.f32111q);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: TypePopupView.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0006"}, m3940d2 = {"<anonymous>", "", "position", "", Progress.TAG, "id", "onItemClick"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.ui.search.view.TypePopupView$b */
    /* loaded from: classes2.dex */
    public static final class C6365b implements BaseAdapter.AbstractC5107a {

        /* renamed from: b */
        final /* synthetic */ Ref.ObjectRef f32114b;

        C6365b(Ref.ObjectRef objectRef) {
            this.f32114b = objectRef;
        }

        @Override // com.niming.baseadapter.BaseAdapter.AbstractC5107a
        /* renamed from: a */
        public final void mo6818a(int i, int i2, int i3) {
            C5132b b = C5132b.m12191b();
            Intrinsics.checkExpressionValueIsNotNull(b, "ClickUtils.getInstance()");
            if (!b.m12190c()) {
                List<TypePopupModel> data = ((TypePopupAdapter) this.f32114b.element).getData();
                Intrinsics.checkExpressionValueIsNotNull(data, "adapter.data");
                for (TypePopupModel it : data) {
                    Intrinsics.checkExpressionValueIsNotNull(it, "it");
                    String content = it.getContent();
                    TypePopupModel typePopupModel = ((TypePopupAdapter) this.f32114b.element).getData().get(i);
                    Intrinsics.checkExpressionValueIsNotNull(typePopupModel, "adapter.data[position]");
                    it.setSelected(Intrinsics.areEqual(content, typePopupModel.getContent()));
                }
                ((TypePopupAdapter) this.f32114b.element).notifyDataSetHasChanged();
                AbstractC6364a onItemClickListener = TypePopupView.this.getOnItemClickListener();
                if (onItemClickListener != null) {
                    onItemClickListener.mo7157a(i);
                }
                TypePopupView.this.mo6285n();
            }
        }
    }

    @Nullable
    public final AbstractC6364a getOnItemClickListener() {
        return this.f32110p;
    }

    public final void setOnItemClickListener(@Nullable AbstractC6364a aVar) {
        this.f32110p = aVar;
    }

    @JvmName(name = "setOnItemClickListener1")
    public final void setOnItemClickListener1(@NotNull AbstractC6364a onItemClickListener) {
        Intrinsics.checkParameterIsNotNull(onItemClickListener, "onItemClickListener");
        this.f32110p = onItemClickListener;
    }
}
