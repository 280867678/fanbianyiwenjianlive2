package com.niming.weipa.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.i;
import com.niming.weipa.R;
import com.niming.weipa.model.TabClickItemModel;
import com.niming.weipa.utils.j;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: TabClickOnlyLayout.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u00010B%\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0006\u0010\u001e\u001a\u00020\u001fJ\u0010\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u0007H\u0002J\b\u0010\"\u001a\u00020\u001fH\u0002J\u0014\u0010#\u001a\u00020\u001f2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001cJ\b\u0010$\u001a\u00020\u001fH\u0002J\b\u0010%\u001a\u00020\u001fH\u0014J\u0018\u0010&\u001a\u00020\u001f2\u0006\u0010'\u001a\u00020\u00072\u0006\u0010(\u001a\u00020\u0007H\u0014J\u0012\u0010)\u001a\u00020\u001f2\b\u0010*\u001a\u0004\u0018\u00010+H\u0016J\u0010\u0010,\u001a\u00020\u001f2\u0006\u0010-\u001a\u00020+H\u0002J\u000e\u0010.\u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u0007J\u000e\u0010/\u001a\u00020\u001f2\u0006\u0010\u0015\u001a\u00020\u0016R\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u000e\u0010\u000f\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u0011\u001a\u0012\u0012\u0004\u0012\u00020\u00130\u0012j\b\u0012\u0004\u0012\u00020\u0013`\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001cX\u0082.¢\u0006\u0002\n\u0000¨\u00061"}, d2 = {"Lcom/niming/weipa/widget/TabClickOnlyLayout;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "adapter", "Lcom/chad/library/adapter/base/BaseBinderAdapter;", "getAdapter", "()Lcom/chad/library/adapter/base/BaseBinderAdapter;", "setAdapter", "(Lcom/chad/library/adapter/base/BaseBinderAdapter;)V", "customTabTextLayoutId", "customTabTextViewId", "modelList", "Ljava/util/ArrayList;", "Lcom/niming/weipa/model/TabClickItemModel;", "Lkotlin/collections/ArrayList;", "onTabClickListener", "Lcom/niming/weipa/widget/TabClickOnlyLayout$OnTabClickListener;", "getOnTabClickListener", "()Lcom/niming/weipa/widget/TabClickOnlyLayout$OnTabClickListener;", "setOnTabClickListener", "(Lcom/niming/weipa/widget/TabClickOnlyLayout$OnTabClickListener;)V", "titleList", "", "", "addCustomView", "", "changeTab", "position", "initData", "initLayout", "initRecycler", "onAttachedToWindow", "onMeasure", "widthMeasureSpec", "heightMeasureSpec", "onViewAdded", "child", "Landroid/view/View;", "renderViewChooseUI", "view", "setCurrentSelected", "setOnClickListener", "OnTabClickListener", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public final class TabClickOnlyLayout extends FrameLayout {
    private int o0;
    private int p0;
    private List<String> q0;
    private ArrayList<TabClickItemModel> r0;
    @NotNull
    private com.chad.library.adapter.base.a s0;
    @Nullable
    private a t0;
    private HashMap u0;

    /* compiled from: TabClickOnlyLayout.kt */
    /* loaded from: classes2.dex */
    public interface a {
        void a(int i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: TabClickOnlyLayout.kt */
    /* loaded from: classes2.dex */
    public static final class b extends Lambda implements Function1<Integer, Unit> {
        b() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            invoke(num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(int i) {
            TabClickOnlyLayout.this.b(i);
        }
    }

    @JvmOverloads
    public TabClickOnlyLayout(@NotNull Context context) {
        this(context, null, 0, 6, null);
    }

    @JvmOverloads
    public TabClickOnlyLayout(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
    }

    public /* synthetic */ TabClickOnlyLayout(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    private final void c() {
        List<String> list = this.q0;
        if (list == null) {
            Intrinsics.throwUninitializedPropertyAccessException("titleList");
        }
        int i = 0;
        for (String str : list) {
            this.r0.add(new TabClickItemModel(str, i == 0));
            i++;
        }
    }

    private final void d() {
        RecyclerView recyclerView = new RecyclerView(getContext());
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        recyclerView.setAdapter(this.s0);
        int i = this.o0;
        if (i != -1) {
            com.niming.weipa.widget.adapter_view.a aVar = new com.niming.weipa.widget.adapter_view.a(i, this.p0);
            aVar.b(new b());
            this.s0.a(TabClickItemModel.class, aVar, (i.f) null);
        }
        addView(recyclerView);
    }

    public View a(int i) {
        if (this.u0 == null) {
            this.u0 = new HashMap();
        }
        View view = (View) this.u0.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.u0.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    public void a() {
        HashMap hashMap = this.u0;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    public final void b() {
        if (this.o0 != -1) {
            this.s0.a((Collection) this.r0);
        }
    }

    @NotNull
    public final com.chad.library.adapter.base.a getAdapter() {
        return this.s0;
    }

    @Nullable
    public final a getOnTabClickListener() {
        return this.t0;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
    }

    @Override // android.view.ViewGroup
    public void onViewAdded(@Nullable View view) {
        super.onViewAdded(view);
        b(0);
    }

    public final void setAdapter(@NotNull com.chad.library.adapter.base.a aVar) {
        Intrinsics.checkParameterIsNotNull(aVar, "<set-?>");
        this.s0 = aVar;
    }

    public final void setCurrentSelected(int i) {
        View childAt = getChildAt(i);
        Intrinsics.checkExpressionValueIsNotNull(childAt, "getChildAt(position)");
        a(childAt);
    }

    public final void setOnClickListener(@NotNull a onTabClickListener) {
        Intrinsics.checkParameterIsNotNull(onTabClickListener, "onTabClickListener");
        this.t0 = onTabClickListener;
    }

    public final void setOnTabClickListener(@Nullable a aVar) {
        this.t0 = aVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TabClickOnlyLayout(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkParameterIsNotNull(context, "context");
        this.o0 = -1;
        this.p0 = -1;
        this.r0 = j.a(new TabClickItemModel[0]);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.TabClickOnlyLayout, i, 0);
        this.o0 = obtainStyledAttributes.getResourceId(0, -1);
        this.p0 = obtainStyledAttributes.getResourceId(1, -1);
        obtainStyledAttributes.recycle();
        this.s0 = new com.chad.library.adapter.base.a(null, 1, null);
    }

    public final void a(@NotNull List<String> titleList) {
        Intrinsics.checkParameterIsNotNull(titleList, "titleList");
        this.q0 = titleList;
        c();
        d();
        b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(int i) {
        a aVar = this.t0;
        if (aVar != null) {
            aVar.a(i);
        }
    }

    private final void a(View view) {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            Intrinsics.checkExpressionValueIsNotNull(childAt, "childAt");
            childAt.setSelected(childAt.getId() == view.getId());
        }
    }
}
