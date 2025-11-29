package com.lxj.xpopup.impl;

import android.content.Context;
import android.support.annotation.NonNull;
import android.support.v7.widget.RecyclerView;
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
import e.q.c.d.f;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes.dex */
public class CenterListPopupView extends CenterPopupView {
    public RecyclerView p;
    public TextView q;
    public String r;
    public String[] s;
    public int[] t;
    public f u;
    public int v = -1;

    /* loaded from: classes.dex */
    public class a extends EasyAdapter<String> {
        public a(List list, int i2) {
            super(list, i2);
        }

        public void a(@NonNull ViewHolder viewHolder, @NonNull String str, int i2) {
            viewHolder.setText(R$id.tv_text, str);
            int[] iArr = CenterListPopupView.this.t;
            int i3 = 0;
            if (iArr == null || iArr.length <= i2) {
                viewHolder.getView(R$id.iv_image).setVisibility(8);
            } else {
                viewHolder.getView(R$id.iv_image).setVisibility(0);
                viewHolder.getView(R$id.iv_image).setBackgroundResource(CenterListPopupView.this.t[i2]);
            }
            if (CenterListPopupView.this.v != -1) {
                View view = viewHolder.getView(R$id.check_view);
                if (i2 != CenterListPopupView.this.v) {
                    i3 = 8;
                }
                view.setVisibility(i3);
                ((CheckView) viewHolder.getView(R$id.check_view)).setColor(e.q.c.a.b());
                TextView textView = (TextView) viewHolder.getView(R$id.tv_text);
                CenterListPopupView centerListPopupView = CenterListPopupView.this;
                textView.setTextColor(i2 == centerListPopupView.v ? e.q.c.a.b() : centerListPopupView.getResources().getColor(R$color._xpopup_title_color));
            }
        }
    }

    /* loaded from: classes.dex */
    public class b extends MultiItemTypeAdapter.c {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ EasyAdapter f2891a;

        public b(EasyAdapter easyAdapter) {
            this.f2891a = easyAdapter;
        }

        @Override // com.lxj.easyadapter.MultiItemTypeAdapter.b
        public void a(View view, RecyclerView.ViewHolder viewHolder, int i2) {
            if (CenterListPopupView.this.u != null && i2 >= 0 && i2 < this.f2891a.getData().size()) {
                CenterListPopupView.this.u.a(i2, (String) this.f2891a.getData().get(i2));
            }
            CenterListPopupView centerListPopupView = CenterListPopupView.this;
            if (centerListPopupView.v != -1) {
                centerListPopupView.v = i2;
                this.f2891a.notifyDataSetChanged();
            }
            if (CenterListPopupView.this.f2849b.f11556d.booleanValue()) {
                CenterListPopupView.this.c();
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
        int i2 = this.f2849b.j;
        return i2 == 0 ? (int) (super.getMaxWidth() * 0.8f) : i2;
    }

    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public void k() {
        super.k();
        this.p = (RecyclerView) findViewById(R$id.recyclerView);
        this.q = (TextView) findViewById(R$id.tv_title);
        if (TextUtils.isEmpty(this.r)) {
            this.q.setVisibility(8);
        } else {
            this.q.setText(this.r);
        }
        a aVar = new a(Arrays.asList(this.s), R$layout._xpopup_adapter_text);
        aVar.setOnItemClickListener(new b(aVar));
        this.p.setAdapter(aVar);
    }
}
