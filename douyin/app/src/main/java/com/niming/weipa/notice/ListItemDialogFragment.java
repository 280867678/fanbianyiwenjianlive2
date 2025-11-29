package com.niming.weipa.notice;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.i;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.a0.g;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.niming.framework.base.BaseDialogFragment;
import com.niming.weipa.utils.j;
import com.wechat.zeroone_twenty_five_0125.R;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: ListItemDialogFragment.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 -2\u00020\u0001:\u0003-./B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u001d\u001a\u00020\u001eH\u0016J\b\u0010\u001f\u001a\u00020 H\u0016J\b\u0010!\u001a\u00020 H\u0014J\u0010\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%H\u0014J\b\u0010&\u001a\u00020#H\u0002J\u0010\u0010'\u001a\u00020#2\u0006\u0010(\u001a\u00020)H\u0014J\u0010\u0010*\u001a\u00020#2\u0006\u0010+\u001a\u00020)H\u0016J\u000e\u0010,\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u0012R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR*\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\u000b0\nj\b\u0012\u0004\u0012\u00020\u000b`\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u00060"}, d2 = {"Lcom/niming/weipa/notice/ListItemDialogFragment;", "Lcom/niming/framework/base/BaseDialogFragment;", "()V", "adapter", "Lcom/chad/library/adapter/base/BaseBinderAdapter;", "getAdapter", "()Lcom/chad/library/adapter/base/BaseBinderAdapter;", "setAdapter", "(Lcom/chad/library/adapter/base/BaseBinderAdapter;)V", "itemList", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "getItemList", "()Ljava/util/ArrayList;", "setItemList", "(Ljava/util/ArrayList;)V", "onAlterClickListener", "Lcom/niming/weipa/notice/ListItemDialogFragment$OnAlterClickListener;", "getOnAlterClickListener", "()Lcom/niming/weipa/notice/ListItemDialogFragment$OnAlterClickListener;", "setOnAlterClickListener", "(Lcom/niming/weipa/notice/ListItemDialogFragment$OnAlterClickListener;)V", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "getRecyclerView", "()Landroidx/recyclerview/widget/RecyclerView;", "setRecyclerView", "(Landroidx/recyclerview/widget/RecyclerView;)V", "getDimAmount", "", "getGravity", "", "getViewRes", "initBundle", "", "bundle", "Landroid/os/Bundle;", "initRecyclerView", "initView", "view", "Landroid/view/View;", "onClick", "v", "setOnClickListener", "Companion", "DialogViewBinder", "OnAlterClickListener", "app_wuqudaoRelease"}, k = 1, mv = {1, 1, 15})
/* loaded from: classes2.dex */
public final class ListItemDialogFragment extends BaseDialogFragment {
    public static final a v0 = new a(null);
    @Nullable
    private RecyclerView q0;
    @NotNull
    private com.chad.library.adapter.base.a r0 = new com.chad.library.adapter.base.a(null, 1, null);
    @NotNull
    private ArrayList<String> s0 = j.a(new String[0]);
    @Nullable
    private c t0;
    private HashMap u0;

    /* compiled from: ListItemDialogFragment.kt */
    /* loaded from: classes2.dex */
    public static final class a {
        private a() {
        }

        @NotNull
        public final ListItemDialogFragment a(@NotNull ArrayList<String> itemList) {
            Intrinsics.checkParameterIsNotNull(itemList, "itemList");
            ListItemDialogFragment listItemDialogFragment = new ListItemDialogFragment();
            Bundle bundle = new Bundle();
            bundle.putStringArrayList("itemList", itemList);
            listItemDialogFragment.setArguments(bundle);
            return listItemDialogFragment;
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* compiled from: ListItemDialogFragment.kt */
    /* loaded from: classes2.dex */
    public static final class b extends com.chad.library.adapter.base.v.c<String> {
        @Override // com.chad.library.adapter.base.v.c
        public int h() {
            return R.layout.item_view_dialog_list_item;
        }

        public void a(@NotNull BaseViewHolder holder, @NotNull String data) {
            Intrinsics.checkParameterIsNotNull(holder, "holder");
            Intrinsics.checkParameterIsNotNull(data, "data");
            ((TextView) holder.getView(R.id.tvContent)).setText(data);
        }
    }

    /* compiled from: ListItemDialogFragment.kt */
    /* loaded from: classes2.dex */
    public interface c {
        void a(int i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ListItemDialogFragment.kt */
    /* loaded from: classes2.dex */
    public static final class d implements g {
        d() {
        }

        @Override // com.chad.library.adapter.base.a0.g
        public final void a(@NotNull BaseQuickAdapter<?, ?> adapter, @NotNull View view, int i) {
            Intrinsics.checkParameterIsNotNull(adapter, "adapter");
            Intrinsics.checkParameterIsNotNull(view, "view");
            ListItemDialogFragment.this.dismissAllowingStateLoss();
            c r = ListItemDialogFragment.this.r();
            if (r != null) {
                r.a(i);
            }
        }
    }

    private final void t() {
        RecyclerView recyclerView = this.q0;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(getActivity()));
        }
        RecyclerView recyclerView2 = this.q0;
        if (recyclerView2 != null) {
            recyclerView2.setAdapter(this.r0);
        }
        com.niming.framework.widget.dialog.a aVar = new com.niming.framework.widget.dialog.a(getContext(), 1);
        aVar.a(getResources().getDrawable(R.drawable.shape_line_white250));
        RecyclerView recyclerView3 = this.q0;
        if (recyclerView3 != null) {
            recyclerView3.addItemDecoration(aVar);
        }
        this.r0.a(String.class, new b(), (i.f) null);
        this.r0.a((Collection) this.s0);
        this.r0.a((g) new d());
    }

    public View a(int i) {
        if (this.u0 == null) {
            this.u0 = new HashMap();
        }
        View view = (View) this.u0.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this.u0.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    public final void a(@Nullable RecyclerView recyclerView) {
        this.q0 = recyclerView;
    }

    @NotNull
    public final ListItemDialogFragment b(@NotNull c onAlterClickListener) {
        Intrinsics.checkParameterIsNotNull(onAlterClickListener, "onAlterClickListener");
        this.t0 = onAlterClickListener;
        return this;
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    protected int getViewRes() {
        return R.layout.dialog_fragment_item_list;
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    public float j() {
        return 0.7f;
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    public int k() {
        return 17;
    }

    public void o() {
        HashMap hashMap = this.u0;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.niming.framework.base.BaseDialogFragment, android.view.View.OnClickListener
    public void onClick(@NotNull View v) {
        Intrinsics.checkParameterIsNotNull(v, "v");
        super.onClick(v);
    }

    @Override // com.niming.framework.base.BaseDialogFragment, androidx.fragment.app.b, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        o();
    }

    @NotNull
    public final com.chad.library.adapter.base.a p() {
        return this.r0;
    }

    @NotNull
    public final ArrayList<String> q() {
        return this.s0;
    }

    @Nullable
    public final c r() {
        return this.t0;
    }

    @Nullable
    public final RecyclerView s() {
        return this.q0;
    }

    public final void a(@NotNull com.chad.library.adapter.base.a aVar) {
        Intrinsics.checkParameterIsNotNull(aVar, "<set-?>");
        this.r0 = aVar;
    }

    public final void a(@NotNull ArrayList<String> arrayList) {
        Intrinsics.checkParameterIsNotNull(arrayList, "<set-?>");
        this.s0 = arrayList;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    public void a(@NotNull Bundle bundle) {
        Intrinsics.checkParameterIsNotNull(bundle, "bundle");
        super.a(bundle);
        ArrayList<String> stringArrayList = bundle.getStringArrayList("itemList");
        Intrinsics.checkExpressionValueIsNotNull(stringArrayList, "bundle.getStringArrayList(\"itemList\")");
        this.s0 = stringArrayList;
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    protected void a(@NotNull View view) {
        Intrinsics.checkParameterIsNotNull(view, "view");
        this.q0 = (RecyclerView) view.findViewById(R.id.recyclerView);
        t();
    }

    public final void a(@Nullable c cVar) {
        this.t0 = cVar;
    }
}
