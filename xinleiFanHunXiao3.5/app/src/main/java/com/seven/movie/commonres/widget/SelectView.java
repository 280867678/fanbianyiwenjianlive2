package com.seven.movie.commonres.widget;

import android.content.Context;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.seven.movie.commonres.C4053R;
import com.seven.movie.commonres.adapter.SelectAdapter;
import com.seven.movie.commonres.entity.SelectData;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J,\u0010\r\u001a\u0012\u0012\u0004\u0012\u00020\u000f0\u000ej\b\u0012\u0004\u0012\u00020\u000f`\u00102\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\u0014\u001a\u00020\u0015J\u0006\u0010\u0016\u001a\u00020\u0015J\u0006\u0010\u0017\u001a\u00020\u0018J\u0006\u0010\u0019\u001a\u00020\u0018J\u000e\u0010\u001a\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u0015J\u001c\u0010\u001c\u001a\u00020\u00182\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\u0014\u001a\u00020\u0015R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001d"}, m104d2 = {"Lcom/seven/movie/commonres/widget/SelectView;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attributeSet", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "adapter", "Lcom/seven/movie/commonres/adapter/SelectAdapter;", "layoutManager", "Landroidx/recyclerview/widget/GridLayoutManager;", "rv_list", "Landroidx/recyclerview/widget/RecyclerView;", "getData", "Ljava/util/ArrayList;", "Lcom/seven/movie/commonres/entity/SelectData;", "Lkotlin/collections/ArrayList;", "datas", "", "", "select", "", "getSelectData", "initRecyclerView", "", "initView", "selectData", "position", "setData", "CommonRes_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes10.dex */
public final class SelectView extends LinearLayout {
    private HashMap _$_findViewCache;
    private SelectAdapter adapter;
    private GridLayoutManager layoutManager;
    private RecyclerView rv_list;

    public void _$_clearFindViewByIdCache() {
        HashMap hashMap = this._$_findViewCache;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new HashMap();
        }
        View view = (View) this._$_findViewCache.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SelectView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        initView();
    }

    public /* synthetic */ SelectView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    public final void initView() {
        View inflate = LayoutInflater.from(getContext()).inflate(C4053R.C4060layout.widget_select_view, (ViewGroup) null, false);
        addView(inflate);
        this.rv_list = (RecyclerView) inflate.findViewById(C4053R.C4058id.rv_list);
        initRecyclerView();
    }

    public final void initRecyclerView() {
        final Context context = getContext();
        this.layoutManager = new GridLayoutManager(context, 4) { // from class: com.seven.movie.commonres.widget.SelectView$initRecyclerView$1
            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public boolean canScrollHorizontally() {
                return false;
            }

            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public boolean canScrollVertically() {
                return false;
            }
        };
        this.adapter = new SelectAdapter();
        RecyclerView recyclerView = this.rv_list;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(this.layoutManager);
        }
        RecyclerView recyclerView2 = this.rv_list;
        if (recyclerView2 != null) {
            recyclerView2.setAdapter(this.adapter);
        }
        SelectAdapter selectAdapter = this.adapter;
        if (selectAdapter != null) {
            selectAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.seven.movie.commonres.widget.SelectView$initRecyclerView$2
                @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
                public final void onItemClick(BaseQuickAdapter<Object, BaseViewHolder> baseQuickAdapter, View view, int i) {
                    SelectAdapter selectAdapter2;
                    SelectView.this.selectData(i);
                    selectAdapter2 = SelectView.this.adapter;
                    if (selectAdapter2 != null) {
                        selectAdapter2.notifyDataSetChanged();
                    }
                }
            });
        }
    }

    public final void selectData(int i) {
        SelectAdapter selectAdapter = this.adapter;
        List<SelectData> data = selectAdapter != null ? selectAdapter.getData() : null;
        if (data != null) {
            int size = data.size();
            for (int i2 = 0; i2 < size; i2++) {
                if (i2 == i) {
                    if (!data.get(i2).getSelect()) {
                        data.get(i2).setSelect(true);
                    }
                } else if (data.get(i2).getSelect()) {
                    data.get(i2).setSelect(false);
                }
            }
        }
    }

    public final int getSelectData() {
        SelectAdapter selectAdapter = this.adapter;
        List<SelectData> data = selectAdapter != null ? selectAdapter.getData() : null;
        if (data == null || data.isEmpty()) {
            return 0;
        }
        int size = data.size();
        for (int i = 0; i < size; i++) {
            if (data.get(i).getSelect()) {
                return i;
            }
        }
        return 0;
    }

    public final void setData(@NotNull final List<String> datas, final int i) {
        Intrinsics.checkNotNullParameter(datas, "datas");
        new Handler().postDelayed(new Runnable() { // from class: com.seven.movie.commonres.widget.SelectView$setData$1
            @Override // java.lang.Runnable
            public final void run() {
                SelectAdapter selectAdapter;
                selectAdapter = SelectView.this.adapter;
                if (selectAdapter != null) {
                    selectAdapter.setNewData(SelectView.this.getData(datas, i));
                }
            }
        }, 100L);
    }

    @NotNull
    public final ArrayList<SelectData> getData(@NotNull List<String> datas, int i) {
        Intrinsics.checkNotNullParameter(datas, "datas");
        ArrayList<SelectData> arrayList = new ArrayList<>();
        int size = datas.size();
        int i2 = 0;
        while (i2 < size) {
            SelectData selectData = new SelectData();
            selectData.setSelect(i2 == i);
            selectData.setContent(datas.get(i2));
            arrayList.add(selectData);
            i2++;
        }
        return arrayList;
    }
}
