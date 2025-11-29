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
import com.lxj.xpopup.core.BottomPopupView;
import com.lxj.xpopup.widget.CheckView;
import e.q.c.d.f;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes.dex */
public class BottomListPopupView extends BottomPopupView {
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
            int[] iArr = BottomListPopupView.this.t;
            int i3 = 0;
            if (iArr == null || iArr.length <= i2) {
                viewHolder.getView(R$id.iv_image).setVisibility(8);
            } else {
                viewHolder.getView(R$id.iv_image).setVisibility(0);
                viewHolder.getView(R$id.iv_image).setBackgroundResource(BottomListPopupView.this.t[i2]);
            }
            if (BottomListPopupView.this.v != -1) {
                View view = viewHolder.getView(R$id.check_view);
                if (i2 != BottomListPopupView.this.v) {
                    i3 = 8;
                }
                view.setVisibility(i3);
                ((CheckView) viewHolder.getView(R$id.check_view)).setColor(e.q.c.a.b());
                TextView textView = (TextView) viewHolder.getView(R$id.tv_text);
                BottomListPopupView bottomListPopupView = BottomListPopupView.this;
                textView.setTextColor(i2 == bottomListPopupView.v ? e.q.c.a.b() : bottomListPopupView.getResources().getColor(R$color._xpopup_title_color));
            }
        }
    }

    /* loaded from: classes.dex */
    public class b extends MultiItemTypeAdapter.c {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ EasyAdapter f2887a;

        /* loaded from: classes.dex */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (BottomListPopupView.this.f2849b.f11556d.booleanValue()) {
                    BottomListPopupView.this.c();
                }
            }
        }

        public b(EasyAdapter easyAdapter) {
            this.f2887a = easyAdapter;
        }

        @Override // com.lxj.easyadapter.MultiItemTypeAdapter.b
        public void a(View view, RecyclerView.ViewHolder viewHolder, int i2) {
            if (BottomListPopupView.this.u != null) {
                BottomListPopupView.this.u.a(i2, (String) this.f2887a.getData().get(i2));
            }
            BottomListPopupView bottomListPopupView = BottomListPopupView.this;
            if (bottomListPopupView.v != -1) {
                bottomListPopupView.v = i2;
                this.f2887a.notifyDataSetChanged();
            }
            BottomListPopupView.this.postDelayed(new a(), 100L);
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
        this.p.setHasFixedSize(true);
        this.p.setAdapter(aVar);
    }
}
