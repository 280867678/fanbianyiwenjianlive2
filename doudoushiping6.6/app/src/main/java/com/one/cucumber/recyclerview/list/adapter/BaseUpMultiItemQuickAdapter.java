package com.one.cucumber.recyclerview.list.adapter;

import android.support.annotation.AbstractC0209ag;
import android.view.View;
import com.chad.library.adapter.base.BaseMultiItemQuickAdapter;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.chad.library.adapter.base.entity.MultiItemEntity;
import java.util.List;

/* loaded from: classes4.dex */
public abstract class BaseUpMultiItemQuickAdapter<T extends MultiItemEntity, K extends BaseViewHolder> extends BaseMultiItemQuickAdapter<T, K> {

    /* renamed from: a */
    private BaseUpMultiItemQuickAdapter<T, K>.C9288a f30896a;

    /* renamed from: com.one.cucumber.recyclerview.list.adapter.BaseUpMultiItemQuickAdapter$b */
    /* loaded from: classes4.dex */
    public interface AbstractC9289b<T extends MultiItemEntity, K extends BaseViewHolder> {
        /* renamed from: a */
        void mo40528a(BaseUpMultiItemQuickAdapter<T, K> baseUpMultiItemQuickAdapter, View view, int i);
    }

    /* renamed from: com.one.cucumber.recyclerview.list.adapter.BaseUpMultiItemQuickAdapter$c */
    /* loaded from: classes4.dex */
    public interface AbstractC9290c<T extends MultiItemEntity, K extends BaseViewHolder> {
        /* renamed from: b */
        boolean mo40527b(BaseUpMultiItemQuickAdapter<T, K> baseUpMultiItemQuickAdapter, View view, int i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static /* synthetic */ boolean m40530a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static /* synthetic */ void m40529b(BaseQuickAdapter baseQuickAdapter, View view, int i) {
    }

    public BaseUpMultiItemQuickAdapter(List<T> list) {
        super(list);
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public void setOnItemClick(View view, int i) {
        if (m40531a().f30897a != null) {
            m40531a().f30897a.mo40528a(this, view, i);
        }
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public boolean setOnItemLongClick(View view, int i) {
        if (m40531a().f30898b != null) {
            return m40531a().f30898b.mo40527b(this, view, i);
        }
        return true;
    }

    public void setOnUpItemClickListener(@AbstractC0209ag AbstractC9289b<T, K> bVar) {
        setOnItemClickListener(C9286x84b8c7fd.INSTANCE);
        m40531a().f30897a = bVar;
    }

    public void setOnUpItemLongClickListener(AbstractC9290c<T, K> cVar) {
        setOnItemLongClickListener(C9285x7ceeb39c.INSTANCE);
        m40531a().f30898b = cVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.one.cucumber.recyclerview.list.adapter.BaseUpMultiItemQuickAdapter$a */
    /* loaded from: classes4.dex */
    public class C9288a {

        /* renamed from: a */
        AbstractC9289b<T, K> f30897a;

        /* renamed from: b */
        AbstractC9290c<T, K> f30898b;

        private C9288a() {
        }
    }

    /* renamed from: a */
    private BaseUpMultiItemQuickAdapter<T, K>.C9288a m40531a() {
        BaseUpMultiItemQuickAdapter<T, K>.C9288a aVar = this.f30896a;
        if (aVar != null) {
            return aVar;
        }
        this.f30896a = new C9288a();
        return this.f30896a;
    }
}
