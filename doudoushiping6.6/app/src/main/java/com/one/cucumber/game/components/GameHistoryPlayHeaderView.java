package com.one.cucumber.game.components;

import android.app.Activity;
import android.content.Context;
import android.support.annotation.AbstractC0209ag;
import android.support.p022v7.widget.GridLayoutManager;
import android.support.p022v7.widget.RecyclerView;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.one.cucumber.C8607R;
import com.one.cucumber.entity.GameBean;
import com.one.cucumber.p280d.C8930b;
import com.one.cucumber.utils.C10650ay;
import com.one.cucumber.utils.C10680c;
import java.util.List;

/* loaded from: classes4.dex */
public class GameHistoryPlayHeaderView extends LinearLayout {

    /* renamed from: a */
    private RecyclerView f29607a;

    /* renamed from: b */
    private BaseQuickAdapter<GameBean, BaseViewHolder> f29608b;

    public GameHistoryPlayHeaderView(Context context) {
        super(context);
        m41219a();
    }

    public GameHistoryPlayHeaderView(Context context, @AbstractC0209ag AttributeSet attributeSet) {
        super(context, attributeSet);
        m41219a();
    }

    public GameHistoryPlayHeaderView(Context context, @AbstractC0209ag AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m41219a();
    }

    /* renamed from: a */
    private void m41219a() {
        LayoutInflater.from(getContext()).inflate(C8607R.C8611layout.component_game_history_play_header_view, (ViewGroup) this, true);
        this.f29607a = (RecyclerView) findViewById(C8607R.C8610id.recyclerview_last_play);
        this.f29608b = new BaseQuickAdapter<GameBean, BaseViewHolder>(C8607R.C8611layout.item_tab_game) { // from class: com.one.cucumber.game.components.GameHistoryPlayHeaderView.1
            /* JADX INFO: Access modifiers changed from: protected */
            /* renamed from: a */
            public void convert(BaseViewHolder baseViewHolder, final GameBean gameBean) {
                C8930b.m41340a((ImageView) baseViewHolder.getView(C8607R.C8610id.iv_game_cover), gameBean.getPicUrl(), C8930b.m41352a(10));
                baseViewHolder.setText(C8607R.C8610id.tv_game_name, gameBean.getGameName());
                baseViewHolder.setGone(C8607R.C8610id.iv_corp_wali, false);
                baseViewHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.game.components.GameHistoryPlayHeaderView.1.1
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        if (!gameBean.isWaliGame()) {
                            C10650ay.m36467a("不是瓦力游戏，请重新配置");
                        } else if (GameHistoryPlayHeaderView.this.getContext() instanceof Activity) {
                            C10680c.m36316b((Activity) GameHistoryPlayHeaderView.this.getContext(), gameBean);
                        }
                    }
                });
            }

            @Override // com.chad.library.adapter.base.BaseQuickAdapter, android.support.p022v7.widget.RecyclerView.Adapter
            public int getItemCount() {
                return Math.min(super.getItemCount(), 3);
            }
        };
        this.f29607a.setLayoutManager(new GridLayoutManager(getContext(), 3));
        this.f29607a.setAdapter(this.f29608b);
    }

    public void setNewData(List<GameBean> list) {
        if (list == null || list.size() <= 0) {
            setVisibility(8);
            return;
        }
        this.f29608b.setNewData(list);
        setVisibility(0);
    }
}
