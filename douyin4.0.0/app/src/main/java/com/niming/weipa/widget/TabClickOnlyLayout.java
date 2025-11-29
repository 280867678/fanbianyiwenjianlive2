package com.niming.weipa.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseBinderAdapter;
import com.niming.weipa.C5205R;
import com.niming.weipa.model.TabClickItemModel;
import com.niming.weipa.utils.CommonExt;
import com.niming.weipa.widget.adapter_view.TabClickOnlyItemView;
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
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u00010B%\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0006\u0010\u001e\u001a\u00020\u001fJ\u0010\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u0007H\u0002J\b\u0010\"\u001a\u00020\u001fH\u0002J\u0014\u0010#\u001a\u00020\u001f2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001cJ\b\u0010$\u001a\u00020\u001fH\u0002J\b\u0010%\u001a\u00020\u001fH\u0014J\u0018\u0010&\u001a\u00020\u001f2\u0006\u0010'\u001a\u00020\u00072\u0006\u0010(\u001a\u00020\u0007H\u0014J\u0012\u0010)\u001a\u00020\u001f2\b\u0010*\u001a\u0004\u0018\u00010+H\u0016J\u0010\u0010,\u001a\u00020\u001f2\u0006\u0010-\u001a\u00020+H\u0002J\u000e\u0010.\u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u0007J\u000e\u0010/\u001a\u00020\u001f2\u0006\u0010\u0015\u001a\u00020\u0016R\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u000e\u0010\u000f\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u0011\u001a\u0012\u0012\u0004\u0012\u00020\u00130\u0012j\b\u0012\u0004\u0012\u00020\u0013`\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001cX\u0082.¢\u0006\u0002\n\u0000¨\u00061"}, m3940d2 = {"Lcom/niming/weipa/widget/TabClickOnlyLayout;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "adapter", "Lcom/chad/library/adapter/base/BaseBinderAdapter;", "getAdapter", "()Lcom/chad/library/adapter/base/BaseBinderAdapter;", "setAdapter", "(Lcom/chad/library/adapter/base/BaseBinderAdapter;)V", "customTabTextLayoutId", "customTabTextViewId", "modelList", "Ljava/util/ArrayList;", "Lcom/niming/weipa/model/TabClickItemModel;", "Lkotlin/collections/ArrayList;", "onTabClickListener", "Lcom/niming/weipa/widget/TabClickOnlyLayout$OnTabClickListener;", "getOnTabClickListener", "()Lcom/niming/weipa/widget/TabClickOnlyLayout$OnTabClickListener;", "setOnTabClickListener", "(Lcom/niming/weipa/widget/TabClickOnlyLayout$OnTabClickListener;)V", "titleList", "", "", "addCustomView", "", "changeTab", "position", "initData", "initLayout", "initRecycler", "onAttachedToWindow", "onMeasure", "widthMeasureSpec", "heightMeasureSpec", "onViewAdded", "child", "Landroid/view/View;", "renderViewChooseUI", "view", "setCurrentSelected", "setOnClickListener", "OnTabClickListener", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* loaded from: classes2.dex */
public final class TabClickOnlyLayout extends FrameLayout {

    /* renamed from: a */
    private int f32906a;

    /* renamed from: b */
    private int f32907b;

    /* renamed from: c */
    private List<String> f32908c;

    /* renamed from: d */
    private ArrayList<TabClickItemModel> f32909d;
    @NotNull

    /* renamed from: e */
    private BaseBinderAdapter f32910e;
    @Nullable

    /* renamed from: f */
    private AbstractC6597a f32911f;

    /* renamed from: g */
    private HashMap f32912g;

    /* compiled from: TabClickOnlyLayout.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, m3940d2 = {"Lcom/niming/weipa/widget/TabClickOnlyLayout$OnTabClickListener;", "", "onTabClick", "", "position", "", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.widget.TabClickOnlyLayout$a */
    /* loaded from: classes2.dex */
    public interface AbstractC6597a {
        /* renamed from: a */
        void mo6241a(int i);
    }

    @JvmOverloads
    public TabClickOnlyLayout(@NotNull Context context) {
        this(context, null, 0, 6, null);
    }

    @JvmOverloads
    public TabClickOnlyLayout(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
    }

    /* renamed from: a */
    public View m6249a(int i) {
        if (this.f32912g == null) {
            this.f32912g = new HashMap();
        }
        View view = (View) this.f32912g.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this.f32912g.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* renamed from: b */
    public void m6245b() {
        HashMap hashMap = this.f32912g;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: TabClickOnlyLayout.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m3940d2 = {"<anonymous>", "", "it", "", "invoke"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.widget.TabClickOnlyLayout$b */
    /* loaded from: classes2.dex */
    public static final class C6598b extends Lambda implements Function1<Integer, Unit> {
        C6598b() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* synthetic */ Unit invoke(Integer num) {
            m6240a(num.intValue());
            return Unit.INSTANCE;
        }

        /* renamed from: a */
        public final void m6240a(int i) {
            TabClickOnlyLayout.this.m6244b(i);
        }
    }

    @JvmOverloads
    public /* synthetic */ TabClickOnlyLayout(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TabClickOnlyLayout(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkParameterIsNotNull(context, "context");
        this.f32906a = -1;
        this.f32907b = -1;
        this.f32909d = CommonExt.m6539a(new TabClickItemModel[0]);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C5205R.styleable.TabClickOnlyLayout, i, 0);
        this.f32906a = obtainStyledAttributes.getResourceId(0, -1);
        this.f32907b = obtainStyledAttributes.getResourceId(1, -1);
        obtainStyledAttributes.recycle();
        this.f32910e = new BaseBinderAdapter(null, 1, null);
    }

    /* renamed from: a */
    public final void m6246a(@NotNull List<String> titleList) {
        Intrinsics.checkParameterIsNotNull(titleList, "titleList");
        this.f32908c = titleList;
        m6243c();
        m6242d();
        m6250a();
    }

    /* renamed from: c */
    private final void m6243c() {
        List<String> list = this.f32908c;
        if (list == null) {
            Intrinsics.throwUninitializedPropertyAccessException("titleList");
        }
        int i = 0;
        for (String str : list) {
            this.f32909d.add(new TabClickItemModel(str, i == 0));
            i++;
        }
    }

    @NotNull
    public final BaseBinderAdapter getAdapter() {
        return this.f32910e;
    }

    public final void setAdapter(@NotNull BaseBinderAdapter aVar) {
        Intrinsics.checkParameterIsNotNull(aVar, "<set-?>");
        this.f32910e = aVar;
    }

    /* renamed from: d */
    private final void m6242d() {
        RecyclerView recyclerView = new RecyclerView(getContext());
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        recyclerView.setAdapter(this.f32910e);
        int i = this.f32906a;
        if (i != -1) {
            TabClickOnlyItemView aVar = new TabClickOnlyItemView(i, this.f32907b);
            aVar.m6122b(new C6598b());
            this.f32910e.m27167a(TabClickItemModel.class, aVar, (DiffUtil.AbstractC1018e) null);
        }
        addView(recyclerView);
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // android.view.ViewGroup
    public void onViewAdded(@Nullable View view) {
        super.onViewAdded(view);
        m6244b(0);
    }

    /* renamed from: a */
    public final void m6250a() {
        if (this.f32906a != -1) {
            this.f32910e.mo27079b((Collection) this.f32909d);
        }
    }

    public final void setCurrentSelected(int i) {
        View childAt = getChildAt(i);
        Intrinsics.checkExpressionValueIsNotNull(childAt, "getChildAt(position)");
        m6248a(childAt);
    }

    /* renamed from: a */
    private final void m6248a(View view) {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            Intrinsics.checkExpressionValueIsNotNull(childAt, "childAt");
            childAt.setSelected(childAt.getId() == view.getId());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public final void m6244b(int i) {
        AbstractC6597a aVar = this.f32911f;
        if (aVar != null) {
            aVar.mo6241a(i);
        }
    }

    @Nullable
    public final AbstractC6597a getOnTabClickListener() {
        return this.f32911f;
    }

    public final void setOnTabClickListener(@Nullable AbstractC6597a aVar) {
        this.f32911f = aVar;
    }

    public final void setOnClickListener(@NotNull AbstractC6597a onTabClickListener) {
        Intrinsics.checkParameterIsNotNull(onTabClickListener, "onTabClickListener");
        this.f32911f = onTabClickListener;
    }
}
