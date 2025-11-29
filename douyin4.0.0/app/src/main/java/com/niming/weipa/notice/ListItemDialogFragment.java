package com.niming.weipa.notice;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseBinderAdapter;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.binder.QuickItemBinder;
import com.chad.library.adapter.base.p166g.OnItemClickListener;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.niming.framework.base.BaseDialogFragment;
import com.niming.framework.widget.dialog.C5203a;
import com.niming.weipa.utils.CommonExt;
import com.wechat.gogogo_0423.R;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: ListItemDialogFragment.kt */
@Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 -2\u00020\u0001:\u0003-./B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u001d\u001a\u00020\u001eH\u0016J\b\u0010\u001f\u001a\u00020 H\u0016J\b\u0010!\u001a\u00020 H\u0014J\u0010\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%H\u0014J\b\u0010&\u001a\u00020#H\u0002J\u0010\u0010'\u001a\u00020#2\u0006\u0010(\u001a\u00020)H\u0014J\u0010\u0010*\u001a\u00020#2\u0006\u0010+\u001a\u00020)H\u0016J\u000e\u0010,\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u0012R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR*\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\u000b0\nj\b\u0012\u0004\u0012\u00020\u000b`\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u00060"}, m3940d2 = {"Lcom/niming/weipa/notice/ListItemDialogFragment;", "Lcom/niming/framework/base/BaseDialogFragment;", "()V", "adapter", "Lcom/chad/library/adapter/base/BaseBinderAdapter;", "getAdapter", "()Lcom/chad/library/adapter/base/BaseBinderAdapter;", "setAdapter", "(Lcom/chad/library/adapter/base/BaseBinderAdapter;)V", "itemList", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "getItemList", "()Ljava/util/ArrayList;", "setItemList", "(Ljava/util/ArrayList;)V", "onAlterClickListener", "Lcom/niming/weipa/notice/ListItemDialogFragment$OnAlterClickListener;", "getOnAlterClickListener", "()Lcom/niming/weipa/notice/ListItemDialogFragment$OnAlterClickListener;", "setOnAlterClickListener", "(Lcom/niming/weipa/notice/ListItemDialogFragment$OnAlterClickListener;)V", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "getRecyclerView", "()Landroidx/recyclerview/widget/RecyclerView;", "setRecyclerView", "(Landroidx/recyclerview/widget/RecyclerView;)V", "getDimAmount", "", "getGravity", "", "getViewRes", "initBundle", "", "bundle", "Landroid/os/Bundle;", "initRecyclerView", "initView", "view", "Landroid/view/View;", "onClick", "v", "setOnClickListener", "Companion", "DialogViewBinder", "OnAlterClickListener", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
/* loaded from: classes2.dex */
public final class ListItemDialogFragment extends BaseDialogFragment {

    /* renamed from: a */
    public static final C5265a f29365a = new C5265a(null);
    @Nullable

    /* renamed from: b */
    private RecyclerView f29366b;
    @NotNull

    /* renamed from: d */
    private BaseBinderAdapter f29367d = new BaseBinderAdapter(null, 1, null);
    @NotNull

    /* renamed from: e */
    private ArrayList<String> f29368e = CommonExt.m6539a(new String[0]);
    @Nullable

    /* renamed from: f */
    private AbstractC5267c f29369f;

    /* renamed from: g */
    private HashMap f29370g;

    /* compiled from: ListItemDialogFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, m3940d2 = {"Lcom/niming/weipa/notice/ListItemDialogFragment$OnAlterClickListener;", "", "onMakeSureClick", "", "position", "", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.notice.ListItemDialogFragment$c */
    /* loaded from: classes2.dex */
    public interface AbstractC5267c {
        /* renamed from: a */
        void mo7627a(int i);
    }

    /* renamed from: a */
    public View m11110a(int i) {
        if (this.f29370g == null) {
            this.f29370g = new HashMap();
        }
        View view = (View) this.f29370g.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this.f29370g.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: c */
    public float mo6178c() {
        return 0.7f;
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: d */
    public int mo6177d() {
        return 17;
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: f */
    protected int mo6175f() {
        return R.layout.dialog_fragment_item_list;
    }

    /* renamed from: m */
    public void m11100m() {
        HashMap hashMap = this.f29370g;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    @Override // com.niming.framework.base.BaseDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        m11100m();
    }

    /* renamed from: a */
    public final void m11109a(@Nullable RecyclerView recyclerView) {
        this.f29366b = recyclerView;
    }

    @Nullable
    /* renamed from: e */
    public final RecyclerView m11104e() {
        return this.f29366b;
    }

    /* renamed from: a */
    public final void m11108a(@NotNull BaseBinderAdapter aVar) {
        Intrinsics.checkParameterIsNotNull(aVar, "<set-?>");
        this.f29367d = aVar;
    }

    @NotNull
    /* renamed from: g */
    public final BaseBinderAdapter m11103g() {
        return this.f29367d;
    }

    /* renamed from: a */
    public final void m11106a(@NotNull ArrayList<String> arrayList) {
        Intrinsics.checkParameterIsNotNull(arrayList, "<set-?>");
        this.f29368e = arrayList;
    }

    @NotNull
    /* renamed from: h */
    public final ArrayList<String> m11102h() {
        return this.f29368e;
    }

    /* compiled from: ListItemDialogFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001e\u0010\u0003\u001a\u00020\u00042\u0016\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0006j\b\u0012\u0004\u0012\u00020\u0007`\b¨\u0006\t"}, m3940d2 = {"Lcom/niming/weipa/notice/ListItemDialogFragment$Companion;", "", "()V", "instance", "Lcom/niming/weipa/notice/ListItemDialogFragment;", "itemList", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.notice.ListItemDialogFragment$a */
    /* loaded from: classes2.dex */
    public static final class C5265a {
        private C5265a() {
        }

        public /* synthetic */ C5265a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final ListItemDialogFragment m11098a(@NotNull ArrayList<String> itemList) {
            Intrinsics.checkParameterIsNotNull(itemList, "itemList");
            ListItemDialogFragment listItemDialogFragment = new ListItemDialogFragment();
            Bundle bundle = new Bundle();
            bundle.putStringArrayList("itemList", itemList);
            listItemDialogFragment.setArguments(bundle);
            return listItemDialogFragment;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: a */
    public void mo6184a(@NotNull Bundle bundle) {
        Intrinsics.checkParameterIsNotNull(bundle, "bundle");
        super.mo6184a(bundle);
        ArrayList<String> stringArrayList = bundle.getStringArrayList("itemList");
        Intrinsics.checkExpressionValueIsNotNull(stringArrayList, "bundle.getStringArrayList(\"itemList\")");
        this.f29368e = stringArrayList;
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: a */
    protected void mo6183a(@NotNull View view) {
        Intrinsics.checkParameterIsNotNull(view, "view");
        this.f29366b = (RecyclerView) view.findViewById(R.id.recyclerView);
        m11099n();
    }

    /* renamed from: n */
    private final void m11099n() {
        RecyclerView recyclerView = this.f29366b;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(getActivity()));
        }
        RecyclerView recyclerView2 = this.f29366b;
        if (recyclerView2 != null) {
            recyclerView2.setAdapter(this.f29367d);
        }
        C5203a aVar = new C5203a(getContext(), 1);
        aVar.m11542a(getResources().getDrawable(R.drawable.shape_line_white250));
        RecyclerView recyclerView3 = this.f29366b;
        if (recyclerView3 != null) {
            recyclerView3.addItemDecoration(aVar);
        }
        this.f29367d.m27167a(String.class, new C5266b(), (DiffUtil.AbstractC1018e) null);
        this.f29367d.mo27079b((Collection) this.f29368e);
        this.f29367d.mo26979a((OnItemClickListener) new C5268d());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ListItemDialogFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\n¢\u0006\u0002\b\b"}, m3940d2 = {"<anonymous>", "", "adapter", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "view", "Landroid/view/View;", "position", "", "onItemClick"}, m3939k = 3, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.notice.ListItemDialogFragment$d */
    /* loaded from: classes2.dex */
    public static final class C5268d implements OnItemClickListener {
        C5268d() {
        }

        @Override // com.chad.library.adapter.base.p166g.OnItemClickListener
        /* renamed from: a */
        public final void mo11096a(@NotNull BaseQuickAdapter<?, ?> adapter, @NotNull View view, int i) {
            Intrinsics.checkParameterIsNotNull(adapter, "adapter");
            Intrinsics.checkParameterIsNotNull(view, "view");
            ListItemDialogFragment.this.dismissAllowingStateLoss();
            AbstractC5267c l = ListItemDialogFragment.this.m11101l();
            if (l != null) {
                l.mo7627a(i);
            }
        }
    }

    @Override // com.niming.framework.base.BaseDialogFragment, android.view.View.OnClickListener
    public void onClick(@NotNull View v) {
        Intrinsics.checkParameterIsNotNull(v, "v");
        super.onClick(v);
    }

    /* renamed from: a */
    public final void m11107a(@Nullable AbstractC5267c cVar) {
        this.f29369f = cVar;
    }

    @Nullable
    /* renamed from: l */
    public final AbstractC5267c m11101l() {
        return this.f29369f;
    }

    @NotNull
    /* renamed from: b */
    public final ListItemDialogFragment m11105b(@NotNull AbstractC5267c onAlterClickListener) {
        Intrinsics.checkParameterIsNotNull(onAlterClickListener, "onAlterClickListener");
        this.f29369f = onAlterClickListener;
        return this;
    }

    /* compiled from: ListItemDialogFragment.kt */
    @Metadata(m3942bv = {1, 0, 3}, m3941d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0002H\u0016J\b\u0010\t\u001a\u00020\nH\u0016¨\u0006\u000b"}, m3940d2 = {"Lcom/niming/weipa/notice/ListItemDialogFragment$DialogViewBinder;", "Lcom/chad/library/adapter/base/binder/QuickItemBinder;", "", "()V", "convert", "", "holder", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "data", "getLayoutId", "", "app_wuqudaoRelease"}, m3939k = 1, m3938mv = {1, 1, 13})
    /* renamed from: com.niming.weipa.notice.ListItemDialogFragment$b */
    /* loaded from: classes2.dex */
    public static final class C5266b extends QuickItemBinder<String> {
        @Override // com.chad.library.adapter.base.binder.QuickItemBinder
        /* renamed from: h */
        public int mo6120h() {
            return R.layout.item_view_dialog_list_item;
        }

        /* renamed from: a */
        public void mo6125a(@NotNull BaseViewHolder holder, @NotNull String data) {
            Intrinsics.checkParameterIsNotNull(holder, "holder");
            Intrinsics.checkParameterIsNotNull(data, "data");
            ((TextView) holder.getView(R.id.tvContent)).setText(data);
        }
    }
}
