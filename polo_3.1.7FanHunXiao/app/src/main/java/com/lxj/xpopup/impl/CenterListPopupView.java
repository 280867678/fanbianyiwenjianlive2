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
import com.lxj.xpopup.core.CenterPopupView;
import com.lxj.xpopup.widget.CheckView;
import java.util.Arrays;
import java.util.List;
import p067e.p273q.p276c.XPopup;
import p067e.p273q.p276c.p279d.OnSelectListener;

/* loaded from: classes.dex */
public class CenterListPopupView extends CenterPopupView {

    /* renamed from: p */
    public RecyclerView f4151p;

    /* renamed from: q */
    public TextView f4152q;

    /* renamed from: r */
    public String f4153r;

    /* renamed from: s */
    public String[] f4154s;

    /* renamed from: t */
    public int[] f4155t;

    /* renamed from: u */
    public OnSelectListener f4156u;

    /* renamed from: v */
    public int f4157v = -1;

    /* renamed from: com.lxj.xpopup.impl.CenterListPopupView$a */
    /* loaded from: classes.dex */
    public class C1761a extends EasyAdapter<String> {
        public C1761a(List list, int i) {
            super(list, i);
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo18596a(@NonNull ViewHolder viewHolder, @NonNull String str, int i) {
            viewHolder.setText(R$id.tv_text, str);
            int[] iArr = CenterListPopupView.this.f4155t;
            int i2 = 0;
            if (iArr == null || iArr.length <= i) {
                viewHolder.getView(R$id.iv_image).setVisibility(8);
            } else {
                viewHolder.getView(R$id.iv_image).setVisibility(0);
                viewHolder.getView(R$id.iv_image).setBackgroundResource(CenterListPopupView.this.f4155t[i]);
            }
            if (CenterListPopupView.this.f4157v != -1) {
                View view = viewHolder.getView(R$id.check_view);
                if (i != CenterListPopupView.this.f4157v) {
                    i2 = 8;
                }
                view.setVisibility(i2);
                ((CheckView) viewHolder.getView(R$id.check_view)).setColor(XPopup.m4897b());
                TextView textView = (TextView) viewHolder.getView(R$id.tv_text);
                CenterListPopupView centerListPopupView = CenterListPopupView.this;
                textView.setTextColor(i == centerListPopupView.f4157v ? XPopup.m4897b() : centerListPopupView.getResources().getColor(R$color._xpopup_title_color));
            }
        }
    }

    /* renamed from: com.lxj.xpopup.impl.CenterListPopupView$b */
    /* loaded from: classes.dex */
    public class C1762b extends MultiItemTypeAdapter.C1722c {

        /* renamed from: a */
        public final /* synthetic */ EasyAdapter f4159a;

        public C1762b(EasyAdapter easyAdapter) {
            this.f4159a = easyAdapter;
        }

        @Override // com.lxj.easyadapter.MultiItemTypeAdapter.AbstractC1721b
        /* renamed from: a */
        public void mo18594a(View view, RecyclerView.ViewHolder viewHolder, int i) {
            if (CenterListPopupView.this.f4156u != null && i >= 0 && i < this.f4159a.getData().size()) {
                CenterListPopupView.this.f4156u.m4871a(i, (String) this.f4159a.getData().get(i));
            }
            CenterListPopupView centerListPopupView = CenterListPopupView.this;
            if (centerListPopupView.f4157v != -1) {
                centerListPopupView.f4157v = i;
                this.f4159a.notifyDataSetChanged();
            }
            if (CenterListPopupView.this.f4068b.f17253d.booleanValue()) {
                CenterListPopupView.this.mo18613c();
            }
        }
    }

    public CenterListPopupView(@NonNull Context context) {
        super(context);
    }

    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return R$layout._xpopup_center_impl_list;
    }

    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public int getMaxWidth() {
        int i = this.f4068b.f17259j;
        return i == 0 ? (int) (super.getMaxWidth() * 0.8f) : i;
    }

    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    /* renamed from: k */
    public void mo18592k() {
        super.mo18592k();
        this.f4151p = (RecyclerView) findViewById(R$id.recyclerView);
        this.f4152q = (TextView) findViewById(R$id.tv_title);
        if (TextUtils.isEmpty(this.f4153r)) {
            this.f4152q.setVisibility(8);
        } else {
            this.f4152q.setText(this.f4153r);
        }
        C1761a aVar = new C1761a(Arrays.asList(this.f4154s), R$layout._xpopup_adapter_text);
        aVar.setOnItemClickListener(new C1762b(aVar));
        this.f4151p.setAdapter(aVar);
    }
}
