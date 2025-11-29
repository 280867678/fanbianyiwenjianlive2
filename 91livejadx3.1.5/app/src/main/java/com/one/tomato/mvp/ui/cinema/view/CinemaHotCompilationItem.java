package com.one.tomato.mvp.ui.cinema.view;

import android.content.Context;
import android.content.Intent;
import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.one.tomato.R$id;
import com.one.tomato.entity.CinemaBean;
import com.one.tomato.mvp.ui.cinema.adapter.CinemaHotAdapter;
import com.one.tomato.mvp.ui.cinema.view.CinemaHotCompilationDetailActivity;
import com.one.tomato.mvp.ui.peripheral.view.PeripheralActivity;
import com.one.tomato.mvp.ui.peripheral.view.PeripheralDetailActivity;
import com.one.tomato.thirdpart.recyclerview.GridItemDecoration;
import com.totfq.liverr.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.TypeCastException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CinemaHotCompilationItem.kt */
/* loaded from: classes3.dex */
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

    /* compiled from: CinemaHotCompilationItem.kt */
    /* loaded from: classes3.dex */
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

    public final void setTextTitle(String title) {
        Intrinsics.checkParameterIsNotNull(title, "title");
        TextView textView = (TextView) _$_findCachedViewById(R$id.text_title);
        if (textView != null) {
            textView.setText(title);
        }
    }

    public final void setCurrentType(String currentType) {
        RecyclerView recyclerView;
        Intrinsics.checkParameterIsNotNull(currentType, "currentType");
        this.currentType = currentType;
        this.adapter = new CinemaHotAdapter(getContext(), (RecyclerView) _$_findCachedViewById(R$id.recycler_view_hot));
        CinemaHotAdapter cinemaHotAdapter = this.adapter;
        if (cinemaHotAdapter != null) {
            cinemaHotAdapter.setCurrentType(currentType);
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
            cinemaHotAdapter3.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.one.tomato.mvp.ui.cinema.view.CinemaHotCompilationItem$setCurrentType$1
                @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
                public final void onItemClick(BaseQuickAdapter<Object, BaseViewHolder> baseQuickAdapter, View view, int i) {
                    String str;
                    Object item = baseQuickAdapter.getItem(i);
                    if (item != null) {
                        CinemaBean cinemaBean = (CinemaBean) item;
                        str = CinemaHotCompilationItem.this.currentType;
                        int hashCode = str.hashCode();
                        if (hashCode != -2141281128) {
                            if (hashCode == -489691951 && str.equals("hot_compilation")) {
                                CinemaHotCompilationDetailActivity.Companion companion = CinemaHotCompilationDetailActivity.Companion;
                                Context context = CinemaHotCompilationItem.this.getContext();
                                int id = cinemaBean.getId();
                                String albumName = cinemaBean.getAlbumName();
                                if (albumName == null) {
                                    albumName = "";
                                }
                                companion.startAct(context, id, albumName);
                            }
                        } else if (str.equals("item_peri")) {
                            PeripheralDetailActivity.Companion.startAct(CinemaHotCompilationItem.this.getContext(), cinemaBean.getUid());
                        }
                    } else {
                        throw new TypeCastException("null cannot be cast to non-null type com.one.tomato.entity.CinemaBean");
                    }
                }
            });
        }
        TextView textView = (TextView) _$_findCachedViewById(R$id.text_more);
        if (textView != null) {
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.one.tomato.mvp.ui.cinema.view.CinemaHotCompilationItem$setCurrentType$2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    String str;
                    str = CinemaHotCompilationItem.this.currentType;
                    int hashCode = str.hashCode();
                    if (hashCode != -2141281128) {
                        if (hashCode == -489691951 && str.equals("hot_compilation")) {
                            CinemaHotCompilationItem.this.getContext().startActivity(new Intent(CinemaHotCompilationItem.this.getContext(), CinemaHotCompilationActivity.class));
                        }
                    } else if (str.equals("item_peri")) {
                        CinemaHotCompilationItem.this.getContext().startActivity(new Intent(CinemaHotCompilationItem.this.getContext(), PeripheralActivity.class));
                    }
                }
            });
        }
        int hashCode = currentType.hashCode();
        if (hashCode != -2141281128) {
            if (hashCode == -489691951 && currentType.equals("hot_compilation")) {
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
        } else if (currentType.equals("item_peri") && (recyclerView = (RecyclerView) _$_findCachedViewById(R$id.recycler_view_hot)) != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        }
    }

    public final void setListData(ArrayList<CinemaBean> arrayList) {
        LinearLayout linearLayout;
        List<CinemaBean> data;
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
