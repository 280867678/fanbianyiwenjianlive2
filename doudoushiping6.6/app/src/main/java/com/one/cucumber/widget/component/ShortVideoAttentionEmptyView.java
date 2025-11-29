package com.one.cucumber.widget.component;

import android.content.Context;
import android.support.annotation.AbstractC0209ag;
import android.support.p022v7.widget.GridLayoutManager;
import android.support.p022v7.widget.RecyclerView;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.one.cucumber.C8607R;
import com.one.cucumber.adapter.ShortVideoRecommendUserAdapter;
import com.one.cucumber.entity.AttentionRecommendBean;
import com.one.cucumber.widget.ShortVideoAttentionUserItemDecoration;
import java.util.List;

/* loaded from: classes4.dex */
public class ShortVideoAttentionEmptyView extends RelativeLayout implements View.OnClickListener {

    /* renamed from: a */
    private ChangeRefreshView f37736a;

    /* renamed from: b */
    private ShortVideoRecommendUserAdapter f37737b;

    /* renamed from: c */
    private AbstractC11024a f37738c;

    /* renamed from: com.one.cucumber.widget.component.ShortVideoAttentionEmptyView$a */
    /* loaded from: classes4.dex */
    public interface AbstractC11024a {
        /* renamed from: n */
        void mo34982n();
    }

    public ShortVideoAttentionEmptyView(Context context) {
        super(context);
        m34983b();
    }

    public ShortVideoAttentionEmptyView(Context context, @AbstractC0209ag AttributeSet attributeSet) {
        super(context, attributeSet);
        m34983b();
    }

    /* renamed from: b */
    private void m34983b() {
        LayoutInflater.from(getContext()).inflate(C8607R.C8611layout.component_short_video_attention_empty_view, (ViewGroup) this, true);
        this.f37736a = (ChangeRefreshView) findViewById(C8607R.C8610id.change_refresh_view);
        this.f37736a.setDarkModeStyle();
        this.f37736a.setOnClickListener(this);
        RecyclerView recyclerView = (RecyclerView) findViewById(C8607R.C8610id.rv_recommend_users);
        recyclerView.setLayoutManager(new GridLayoutManager(getContext(), 3));
        recyclerView.addItemDecoration(new ShortVideoAttentionUserItemDecoration(4.0f));
        this.f37737b = new ShortVideoRecommendUserAdapter(getContext());
        recyclerView.setAdapter(this.f37737b);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ChangeRefreshView changeRefreshView;
        if (view.getId() == C8607R.C8610id.change_refresh_view && (changeRefreshView = this.f37736a) != null) {
            changeRefreshView.m34993a();
            AbstractC11024a aVar = this.f37738c;
            if (aVar != null) {
                aVar.mo34982n();
            }
        }
    }

    public void setRecommendUsers(List<AttentionRecommendBean> list) {
        ShortVideoRecommendUserAdapter shortVideoRecommendUserAdapter = this.f37737b;
        if (shortVideoRecommendUserAdapter != null) {
            shortVideoRecommendUserAdapter.m41768a(list);
        }
    }

    /* renamed from: a */
    public void m34984a() {
        ShortVideoRecommendUserAdapter shortVideoRecommendUserAdapter = this.f37737b;
        if (shortVideoRecommendUserAdapter != null) {
            shortVideoRecommendUserAdapter.m41776a();
        }
    }

    public void setOnChangeRefreshListener(AbstractC11024a aVar) {
        this.f37738c = aVar;
    }
}
