package com.one.tomato.mvp.p080ui.cinema.view;

import android.content.Context;
import android.support.p005v7.widget.GridLayoutManager;
import android.support.p005v7.widget.LinearLayoutManager;
import android.support.p005v7.widget.RecyclerView;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.one.tomato.R$id;
import com.one.tomato.entity.CinemaBean;
import com.one.tomato.mvp.p080ui.cinema.adapter.CinemaHotAdapter;
import com.one.tomato.thirdpart.recyclerview.GridItemDecoration;
import com.slzhibo.library.utils.ConstantUtils;
import com.totfq.liverr.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.one.tomato.mvp.ui.cinema.view.CinemaHotCompilationItem */
/* compiled from: CinemaHotCompilationItem.kt */
public final class CinemaHotCompilationItem extends RelativeLayout {
    private HashMap _$_findViewCache;
    private CinemaHotAdapter adapter;
    private String currentType = "";

    static {
        new Companion(null);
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

    /* renamed from: com.one.tomato.mvp.ui.cinema.view.CinemaHotCompilationItem$Companion */
    /* compiled from: CinemaHotCompilationItem.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public CinemaHotCompilationItem(Context context) {
        super(context);
        LayoutInflater.from(getContext()).inflate(R.layout.item_hot_compilation, this);
    }

    public CinemaHotCompilationItem(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        LayoutInflater.from(getContext()).inflate(R.layout.item_hot_compilation, this);
    }

    public CinemaHotCompilationItem(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        LayoutInflater.from(getContext()).inflate(R.layout.item_hot_compilation, this);
    }

    public final void setTextTitle(String str) {
        Intrinsics.checkParameterIsNotNull(str, ConstantUtils.WEB_VIEW_TITLE);
        TextView textView = (TextView) _$_findCachedViewById(R$id.text_title);
        if (textView != null) {
            textView.setText(str);
        }
    }

    public final void setCurrentType(String str) {
        RecyclerView recyclerView;
        Intrinsics.checkParameterIsNotNull(str, "currentType");
        this.currentType = str;
        this.adapter = new CinemaHotAdapter(getContext(), (RecyclerView) _$_findCachedViewById(R$id.recycler_view_hot));
        CinemaHotAdapter cinemaHotAdapter = this.adapter;
        if (cinemaHotAdapter != null) {
            cinemaHotAdapter.setCurrentType(str);
        }
        CinemaHotAdapter cinemaHotAdapter2 = this.adapter;
        if (cinemaHotAdapter2 != null) {
            cinemaHotAdapter2.setType(1);
        }
        RecyclerView recyclerView2 = (RecyclerView) _$_findCachedViewById(R$id.recycler_view_hot);
        if (recyclerView2 != null) {
            recyclerView2.setAdapter(this.adapter);
        }
        CinemaHotAdapter cinemaHotAdapter3 = this.adapter;
        if (cinemaHotAdapter3 != null) {
            cinemaHotAdapter3.setOnItemClickListener(new CinemaHotCompilationItem$setCurrentType$1(this));
        }
        TextView textView = (TextView) _$_findCachedViewById(R$id.text_more);
        if (textView != null) {
            textView.setOnClickListener(new CinemaHotCompilationItem$setCurrentType$2(this));
        }
        int hashCode = str.hashCode();
        if (hashCode != -2141281128) {
            if (hashCode == -489691951 && str.equals("hot_compilation")) {
                GridItemDecoration.Builder builder = new GridItemDecoration.Builder(getContext());
                builder.setColorResource(R.color.transparent);
                builder.setVerticalSpan(R.dimen.dimen_8);
                builder.setHorizontalSpan(R.dimen.dimen_6);
                builder.setShowLastLine(false);
                GridItemDecoration build = builder.build();
                RecyclerView recyclerView3 = (RecyclerView) _$_findCachedViewById(R$id.recycler_view_hot);
                if (recyclerView3 != null) {
                    recyclerView3.addItemDecoration(build);
                }
                RecyclerView recyclerView4 = (RecyclerView) _$_findCachedViewById(R$id.recycler_view_hot);
                if (recyclerView4 != null) {
                    recyclerView4.setLayoutManager(new GridLayoutManager(getContext(), 3));
                }
            }
        } else if (str.equals("item_peri") && (recyclerView = (RecyclerView) _$_findCachedViewById(R$id.recycler_view_hot)) != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        }
    }

    public final void setListData(ArrayList<CinemaBean> arrayList) {
        LinearLayout linearLayout;
        List data;
        CinemaHotAdapter cinemaHotAdapter = this.adapter;
        if (!(cinemaHotAdapter == null || (data = cinemaHotAdapter.getData()) == null)) {
            data.clear();
        }
        CinemaHotAdapter cinemaHotAdapter2 = this.adapter;
        if (cinemaHotAdapter2 != null) {
            cinemaHotAdapter2.notifyDataSetChanged();
        }
        if ((arrayList == null || arrayList.isEmpty()) && (linearLayout = (LinearLayout) _$_findCachedViewById(R$id.linear_bg)) != null) {
            linearLayout.setVisibility(8);
        }
        CinemaHotAdapter cinemaHotAdapter3 = this.adapter;
        if (cinemaHotAdapter3 != null) {
            cinemaHotAdapter3.setNewData(arrayList);
        }
        CinemaHotAdapter cinemaHotAdapter4 = this.adapter;
        if (cinemaHotAdapter4 != null) {
            cinemaHotAdapter4.setEnableLoadMore(false);
        }
    }
}
