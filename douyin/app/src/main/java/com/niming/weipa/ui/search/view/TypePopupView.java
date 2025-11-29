package com.niming.weipa.ui.search.view;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.core.content.c;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.lxj.xpopup.impl.PartShadowPopupView;
import com.niming.baseadapter.a;
import com.niming.weipa.R;
import com.niming.weipa.f.b.b.j;
import com.niming.weipa.model.TypePopupModel;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: TypePopupView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0018B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\u0010\u0007J\b\u0010\u0012\u001a\u00020\u0013H\u0014J\b\u0010\u0014\u001a\u00020\u0015H\u0002J\b\u0010\u0016\u001a\u00020\u0015H\u0014J\u0015\u0010\u0010\u001a\u00020\u00152\u0006\u0010\f\u001a\u00020\rH\u0007¢\u0006\u0002\b\u0017R \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001c\u0010\f\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u0019"}, d2 = {"Lcom/niming/weipa/ui/search/view/TypePopupView;", "Lcom/lxj/xpopup/impl/PartShadowPopupView;", "context", "Landroid/content/Context;", "datas", "", "Lcom/niming/weipa/model/TypePopupModel;", "(Landroid/content/Context;Ljava/util/List;)V", "getDatas", "()Ljava/util/List;", "setDatas", "(Ljava/util/List;)V", "onItemClickListener", "Lcom/niming/weipa/ui/search/view/TypePopupView$OnItemClickListener;", "getOnItemClickListener", "()Lcom/niming/weipa/ui/search/view/TypePopupView$OnItemClickListener;", "setOnItemClickListener", "(Lcom/niming/weipa/ui/search/view/TypePopupView$OnItemClickListener;)V", "getImplLayoutId", "", "initRecyclerView", "", "onCreate", "setOnItemClickListener1", "OnItemClickListener", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public final class TypePopupView extends PartShadowPopupView {
    @Nullable
    private a M0;
    @NotNull
    private List<? extends TypePopupModel> N0;
    private HashMap O0;

    /* compiled from: TypePopupView.kt */
    /* loaded from: classes2.dex */
    public interface a {
        void a(int i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: TypePopupView.kt */
    /* loaded from: classes2.dex */
    public static final class b implements a.b {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Ref.ObjectRef f9151b;

        b(Ref.ObjectRef objectRef) {
            this.f9151b = objectRef;
        }

        @Override // com.niming.baseadapter.a.b
        public final void a(int i, int i2, int i3) {
            com.niming.framework.b.b b2 = com.niming.framework.b.b.b();
            Intrinsics.checkExpressionValueIsNotNull(b2, "ClickUtils.getInstance()");
            if (!b2.a()) {
                List<TypePopupModel> data = ((j) this.f9151b.element).getData();
                Intrinsics.checkExpressionValueIsNotNull(data, "adapter.data");
                for (TypePopupModel it : data) {
                    Intrinsics.checkExpressionValueIsNotNull(it, "it");
                    String content = it.getContent();
                    TypePopupModel typePopupModel = ((j) this.f9151b.element).getData().get(i);
                    Intrinsics.checkExpressionValueIsNotNull(typePopupModel, "adapter.data[position]");
                    it.setSelected(Intrinsics.areEqual(content, typePopupModel.getContent()));
                }
                ((j) this.f9151b.element).notifyDataSetHasChanged();
                a onItemClickListener = TypePopupView.this.getOnItemClickListener();
                if (onItemClickListener != null) {
                    onItemClickListener.a(i);
                }
                TypePopupView.this.c();
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TypePopupView(@NotNull Context context, @NotNull List<? extends TypePopupModel> datas) {
        super(context);
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(datas, "datas");
        this.N0 = datas;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [com.niming.weipa.f.b.b.j, T] */
    private final void x() {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Context context = getContext();
        Intrinsics.checkExpressionValueIsNotNull(context, "context");
        objectRef.element = new j(context);
        RecyclerView recyclerView = (RecyclerView) a(R.id.recyclerView);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView, "recyclerView");
        recyclerView.setAdapter((j) objectRef.element);
        RecyclerView recyclerView2 = (RecyclerView) a(R.id.recyclerView);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView2, "recyclerView");
        recyclerView2.setLayoutManager(new LinearLayoutManager(getContext()));
        com.niming.framework.widget.dialog.a aVar = new com.niming.framework.widget.dialog.a(getContext(), 1);
        Drawable c2 = c.c(getContext(), com.wechat.zeroone_twenty_five_0125.R.drawable.white240_diveder);
        if (c2 == null) {
            Intrinsics.throwNpe();
        }
        aVar.a(c2);
        ((RecyclerView) a(R.id.recyclerView)).addItemDecoration(aVar);
        ((j) objectRef.element).setOnItemClickListener(new b(objectRef));
        ((j) objectRef.element).replaceAll(this.N0);
    }

    public View a(int i) {
        if (this.O0 == null) {
            this.O0 = new HashMap();
        }
        View view = (View) this.O0.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.O0.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @NotNull
    public final List<TypePopupModel> getDatas() {
        return this.N0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return com.wechat.zeroone_twenty_five_0125.R.layout.popup_view_video_type;
    }

    @Nullable
    public final a getOnItemClickListener() {
        return this.M0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.BasePopupView
    public void o() {
        super.o();
        x();
    }

    public final void setDatas(@NotNull List<? extends TypePopupModel> list) {
        Intrinsics.checkParameterIsNotNull(list, "<set-?>");
        this.N0 = list;
    }

    public final void setOnItemClickListener(@Nullable a aVar) {
        this.M0 = aVar;
    }

    @JvmName(name = "setOnItemClickListener1")
    public final void setOnItemClickListener1(@NotNull a onItemClickListener) {
        Intrinsics.checkParameterIsNotNull(onItemClickListener, "onItemClickListener");
        this.M0 = onItemClickListener;
    }

    public void w() {
        HashMap hashMap = this.O0;
        if (hashMap != null) {
            hashMap.clear();
        }
    }
}
