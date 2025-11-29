package com.lxj.xpopup.impl;

import android.content.Context;
import android.support.annotation.NonNull;
import android.support.p004v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.lxj.easyadapter.EasyAdapter;
import com.lxj.easyadapter.MultiItemTypeAdapter;
import com.lxj.easyadapter.ViewHolder;
import com.lxj.xpopup.R$color;
import com.lxj.xpopup.R$id;
import com.lxj.xpopup.R$layout;
import com.lxj.xpopup.core.BottomPopupView;
import com.lxj.xpopup.widget.CheckView;
import java.util.Arrays;
import java.util.List;
import p067e.p273q.p276c.XPopup;
import p067e.p273q.p276c.p279d.OnSelectListener;

/* loaded from: classes.dex */
public class BottomListPopupView extends BottomPopupView {

    /* renamed from: p */
    public RecyclerView f4140p;

    /* renamed from: q */
    public TextView f4141q;

    /* renamed from: r */
    public String f4142r;

    /* renamed from: s */
    public String[] f4143s;

    /* renamed from: t */
    public int[] f4144t;

    /* renamed from: u */
    public OnSelectListener f4145u;

    /* renamed from: v */
    public int f4146v = -1;

    /* renamed from: com.lxj.xpopup.impl.BottomListPopupView$a */
    /* loaded from: classes.dex */
    public class C1758a extends EasyAdapter<String> {
        public C1758a(List list, int i) {
            super(list, i);
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo18596a(@NonNull ViewHolder viewHolder, @NonNull String str, int i) {
            viewHolder.setText(R$id.tv_text, str);
            int[] iArr = BottomListPopupView.this.f4144t;
            int i2 = 0;
            if (iArr == null || iArr.length <= i) {
                viewHolder.getView(R$id.iv_image).setVisibility(8);
            } else {
                viewHolder.getView(R$id.iv_image).setVisibility(0);
                viewHolder.getView(R$id.iv_image).setBackgroundResource(BottomListPopupView.this.f4144t[i]);
            }
            if (BottomListPopupView.this.f4146v != -1) {
                View view = viewHolder.getView(R$id.check_view);
                if (i != BottomListPopupView.this.f4146v) {
                    i2 = 8;
                }
                view.setVisibility(i2);
                ((CheckView) viewHolder.getView(R$id.check_view)).setColor(XPopup.m4897b());
                TextView textView = (TextView) viewHolder.getView(R$id.tv_text);
                BottomListPopupView bottomListPopupView = BottomListPopupView.this;
                textView.setTextColor(i == bottomListPopupView.f4146v ? XPopup.m4897b() : bottomListPopupView.getResources().getColor(R$color._xpopup_title_color));
            }
        }
    }

    /* renamed from: com.lxj.xpopup.impl.BottomListPopupView$b */
    /* loaded from: classes.dex */
    public class C1759b extends MultiItemTypeAdapter.C1722c {

        /* renamed from: a */
        public final /* synthetic */ EasyAdapter f4148a;

        /* renamed from: com.lxj.xpopup.impl.BottomListPopupView$b$a */
        /* loaded from: classes.dex */
        public class RunnableC1760a implements Runnable {
            public RunnableC1760a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (BottomListPopupView.this.f4068b.f17253d.booleanValue()) {
                    BottomListPopupView.this.mo18613c();
                }
            }
        }

        public C1759b(EasyAdapter easyAdapter) {
            this.f4148a = easyAdapter;
        }

        @Override // com.lxj.easyadapter.MultiItemTypeAdapter.AbstractC1721b
        /* renamed from: a */
        public void mo18594a(View view, RecyclerView.ViewHolder viewHolder, int i) {
            if (BottomListPopupView.this.f4145u != null) {
                BottomListPopupView.this.f4145u.m4871a(i, (String) this.f4148a.getData().get(i));
            }
            BottomListPopupView bottomListPopupView = BottomListPopupView.this;
            if (bottomListPopupView.f4146v != -1) {
                bottomListPopupView.f4146v = i;
                this.f4148a.notifyDataSetChanged();
            }
            BottomListPopupView.this.postDelayed(new RunnableC1760a(), 100L);
        }
    }

    public BottomListPopupView(@NonNull Context context) {
        super(context);
    }

    @Override // com.lxj.xpopup.core.BottomPopupView, com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return R$layout._xpopup_center_impl_list;
    }

    @Override // com.lxj.xpopup.core.BottomPopupView, com.lxj.xpopup.core.BasePopupView
    /* renamed from: k */
    public void mo18592k() {
        super.mo18592k();
        this.f4140p = (RecyclerView) findViewById(R$id.recyclerView);
        this.f4141q = (TextView) findViewById(R$id.tv_title);
        if (TextUtils.isEmpty(this.f4142r)) {
            this.f4141q.setVisibility(8);
        } else {
            this.f4141q.setText(this.f4142r);
        }
        C1758a aVar = new C1758a(Arrays.asList(this.f4143s), R$layout._xpopup_adapter_text);
        aVar.setOnItemClickListener(new C1759b(aVar));
        this.f4140p.setHasFixedSize(true);
        this.f4140p.setAdapter(aVar);
    }
}
