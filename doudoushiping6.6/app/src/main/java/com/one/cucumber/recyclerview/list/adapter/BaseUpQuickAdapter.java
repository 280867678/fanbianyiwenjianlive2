package com.one.cucumber.recyclerview.list.adapter;

import android.support.annotation.AbstractC0209ag;
import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import java.util.List;

/* loaded from: classes4.dex */
public abstract class BaseUpQuickAdapter<T, K extends BaseViewHolder> extends BaseQuickAdapter<T, K> {

    /* renamed from: a */
    private BaseUpQuickAdapter<T, K>.C9293a f30900a;

    /* renamed from: com.one.cucumber.recyclerview.list.adapter.BaseUpQuickAdapter$b */
    /* loaded from: classes4.dex */
    public interface AbstractC9294b<T, K extends BaseViewHolder> {
        /* renamed from: a */
        void mo40525a(BaseUpQuickAdapter<T, K> baseUpQuickAdapter, View view, int i);
    }

    /* renamed from: com.one.cucumber.recyclerview.list.adapter.BaseUpQuickAdapter$c */
    /* loaded from: classes4.dex */
    public interface AbstractC9295c<T, K extends BaseViewHolder> {
        /* renamed from: b */
        boolean mo40524b(BaseUpQuickAdapter<T, K> baseUpQuickAdapter, View view, int i);
    }

    public BaseUpQuickAdapter(int i, @AbstractC0209ag List<T> list) {
        super(i, list);
    }

    public BaseUpQuickAdapter(@AbstractC0209ag List<T> list) {
        super(list);
    }

    public BaseUpQuickAdapter(int i) {
        super(i);
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public void setOnItemClick(View view, int i) {
        m40526a().f30903a.mo40525a(this, view, i);
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public boolean setOnItemLongClick(View view, int i) {
        return m40526a().f30904b.mo40524b(this, view, i);
    }

    public void setOnUpItemClickListener(@AbstractC0209ag AbstractC9294b<T, K> bVar) {
        setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.one.cucumber.recyclerview.list.adapter.BaseUpQuickAdapter.1
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
            }
        });
        m40526a().f30903a = bVar;
    }

    public void setOnUpItemLongClickListener(AbstractC9295c<T, K> cVar) {
        setOnItemLongClickListener(new BaseQuickAdapter.OnItemLongClickListener() { // from class: com.one.cucumber.recyclerview.list.adapter.BaseUpQuickAdapter.2
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemLongClickListener
            public boolean onItemLongClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                return false;
            }
        });
        m40526a().f30904b = cVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.one.cucumber.recyclerview.list.adapter.BaseUpQuickAdapter$a */
    /* loaded from: classes4.dex */
    public class C9293a {

        /* renamed from: a */
        AbstractC9294b<T, K> f30903a;

        /* renamed from: b */
        AbstractC9295c<T, K> f30904b;

        private C9293a() {
        }
    }

    /* renamed from: a */
    private BaseUpQuickAdapter<T, K>.C9293a m40526a() {
        BaseUpQuickAdapter<T, K>.C9293a aVar = this.f30900a;
        if (aVar != null) {
            return aVar;
        }
        this.f30900a = new C9293a();
        return this.f30900a;
    }
}
