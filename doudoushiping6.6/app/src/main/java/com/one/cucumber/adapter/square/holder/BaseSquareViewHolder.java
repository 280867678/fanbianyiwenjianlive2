package com.one.cucumber.adapter.square.holder;

import android.support.annotation.AbstractC0208af;
import android.support.p022v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.ViewGroup;
import com.one.cucumber.C8607R;
import com.one.cucumber.adapter.square.SquareAdapter;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.SquareBean;
import com.one.cucumber.net.net2.BaseModel2;
import com.one.cucumber.net.net2.RequestCallback;
import com.one.cucumber.p282e.C8940b;
import com.one.cucumber.p287g.C8967c;
import com.one.cucumber.p290i.C8987b;
import com.one.cucumber.p292ui.video.C10537c;
import com.one.cucumber.p292ui.video.WonderfulAreaDetailActivity;
import com.one.cucumber.recycler.RecyclerViewHolder;
import com.one.cucumber.utils.C10650ay;

/* loaded from: classes4.dex */
public abstract class BaseSquareViewHolder extends RecyclerViewHolder {

    /* renamed from: a */
    private RecyclerView.Adapter<?> f28625a;

    /* renamed from: a */
    public abstract void mo41580a(SquareBean squareBean, int i);

    /* renamed from: a */
    public abstract boolean mo41579a(SquareBean squareBean, Object obj, int i);

    public BaseSquareViewHolder(RecyclerView.Adapter<?> adapter, @AbstractC0208af ViewGroup viewGroup, int i) {
        super(viewGroup, i);
        this.f28625a = adapter;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void m41598a(int i, Object obj) {
        this.f28625a.notifyItemChanged(i, obj);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: d */
    public void m41597d(final SquareBean squareBean, final int i) {
        C8967c.m41225a(C8987b.C9017f.C9018a.f29721g);
        if (C10537c.m36867b(m40605b())) {
            squareBean.setHasFavo(true);
            m41598a(i, SquareAdapter.C8783a.f28569b);
            C8940b.m41306a(C8915i.f29252cO, String.class).m41250a(WonderfulAreaDetailActivity.f35705a, Integer.valueOf(squareBean.getId())).m41253a(new RequestCallback<String>() { // from class: com.one.cucumber.adapter.square.holder.BaseSquareViewHolder.1
                @Override // com.one.cucumber.net.net2.RequestCallback
                public void onSuccess(BaseModel2<String> baseModel2, boolean z) {
                }

                @Override // com.one.cucumber.net.net2.RequestCallback
                public void onFail(BaseModel2<String> baseModel2, Throwable th) {
                    if (!TextUtils.equals("不能重复操作", baseModel2.msg)) {
                        C10650ay.m36464b(TextUtils.isEmpty(baseModel2.msg) ? BaseSquareViewHolder.this.m40603e(C8607R.string.favorite_failed) : baseModel2.msg, 1);
                        squareBean.setHasFavo(false);
                        SquareBean squareBean2 = squareBean;
                        squareBean2.setFavoCnt(squareBean2.getFavoCnt() - 1);
                        BaseSquareViewHolder.this.m41598a(i, SquareAdapter.C8783a.f28569b);
                    }
                }
            });
        }
    }
}
