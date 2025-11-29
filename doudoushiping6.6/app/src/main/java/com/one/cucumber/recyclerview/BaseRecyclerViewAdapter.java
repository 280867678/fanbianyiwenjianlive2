package com.one.cucumber.recyclerview;

import android.content.Context;
import android.support.p022v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.one.cucumber.C8607R;
import com.one.cucumber.widget.EmptyViewLayout;
import com.scwang.smartrefresh.layout.p316a.AbstractC11536j;
import java.util.List;

/* loaded from: classes4.dex */
public abstract class BaseRecyclerViewAdapter<T> extends BaseQuickAdapter<T, BaseViewHolder> {

    /* renamed from: a */
    private Context f30805a;

    /* renamed from: e */
    protected View f30806e;

    /* renamed from: f */
    protected EmptyViewLayout f30807f;

    /* renamed from: a */
    public void mo36967a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
    }

    /* renamed from: b */
    public abstract void mo35595b(int i);

    /* renamed from: b */
    public void mo38185b(BaseQuickAdapter baseQuickAdapter, View view, int i) {
    }

    /* renamed from: c */
    public void m40592c(BaseQuickAdapter baseQuickAdapter, View view, int i) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public void convert(BaseViewHolder baseViewHolder, T t) {
    }

    /* renamed from: d */
    public void m40591d(BaseQuickAdapter baseQuickAdapter, View view, int i) {
    }

    public BaseRecyclerViewAdapter(Context context, int i) {
        super(i);
        this.f30805a = context;
        m40594a();
    }

    public BaseRecyclerViewAdapter(Context context, int i, List<T> list) {
        super(i, list);
        this.f30805a = context;
        m40594a();
    }

    /* renamed from: a */
    private void m40594a() {
        openLoadAnimation(1);
        setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.one.cucumber.recyclerview.BaseRecyclerViewAdapter.1
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                BaseRecyclerViewAdapter.this.mo36967a(baseQuickAdapter, view, i);
            }
        });
        setOnItemLongClickListener(new BaseQuickAdapter.OnItemLongClickListener() { // from class: com.one.cucumber.recyclerview.BaseRecyclerViewAdapter.2
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemLongClickListener
            public boolean onItemLongClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                BaseRecyclerViewAdapter.this.m40592c(baseQuickAdapter, view, i);
                return true;
            }
        });
        setOnItemChildClickListener(new BaseQuickAdapter.OnItemChildClickListener() { // from class: com.one.cucumber.recyclerview.BaseRecyclerViewAdapter.3
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemChildClickListener
            public void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                BaseRecyclerViewAdapter.this.mo38185b(baseQuickAdapter, view, i);
            }
        });
        setOnItemChildLongClickListener(new BaseQuickAdapter.OnItemChildLongClickListener() { // from class: com.one.cucumber.recyclerview.BaseRecyclerViewAdapter.4
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemChildLongClickListener
            public boolean onItemChildLongClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                BaseRecyclerViewAdapter.this.m40591d(baseQuickAdapter, view, i);
                return true;
            }
        });
    }

    /* renamed from: a */
    public void m40593a(int i, AbstractC11536j jVar, RecyclerView recyclerView) {
        if (this.f30806e == null) {
            this.f30806e = LayoutInflater.from(this.f30805a).inflate(C8607R.C8611layout.recyclerview_empty_layout, (ViewGroup) recyclerView.getParent(), false);
            this.f30807f = (EmptyViewLayout) this.f30806e.findViewById(C8607R.C8610id.list_empty);
            this.f30807f.setButtonClickListener(new EmptyViewLayout.AbstractC10916a() { // from class: com.one.cucumber.recyclerview.BaseRecyclerViewAdapter.5
                @Override // com.one.cucumber.widget.EmptyViewLayout.AbstractC10916a
                /* renamed from: a */
                public void mo35450a(View view, int i2) {
                    BaseRecyclerViewAdapter.this.mo35595b(i2);
                }
            });
        }
        this.f30807f.setState(i);
        setEmptyView(this.f30806e);
        this.mData.clear();
        notifyDataSetChanged();
        jVar.mo33368b(false);
    }
}
