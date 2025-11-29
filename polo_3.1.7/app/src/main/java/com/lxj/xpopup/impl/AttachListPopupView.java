package com.lxj.xpopup.impl;

import android.content.Context;
import android.support.annotation.NonNull;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import com.lxj.easyadapter.EasyAdapter;
import com.lxj.easyadapter.MultiItemTypeAdapter;
import com.lxj.easyadapter.ViewHolder;
import com.lxj.xpopup.R$id;
import com.lxj.xpopup.R$layout;
import com.lxj.xpopup.core.AttachPopupView;
import e.q.c.d.f;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes.dex */
public class AttachListPopupView extends AttachPopupView {
    public int[] A;
    public f B;
    public RecyclerView y;
    public String[] z;

    /* loaded from: classes.dex */
    public class a extends EasyAdapter<String> {
        public a(List list, int i2) {
            super(list, i2);
        }

        public void a(@NonNull ViewHolder viewHolder, @NonNull String str, int i2) {
            viewHolder.setText(R$id.tv_text, str);
            int[] iArr = AttachListPopupView.this.A;
            if (iArr == null || iArr.length <= i2) {
                viewHolder.getView(R$id.iv_image).setVisibility(8);
                return;
            }
            viewHolder.getView(R$id.iv_image).setVisibility(0);
            viewHolder.getView(R$id.iv_image).setBackgroundResource(AttachListPopupView.this.A[i2]);
        }
    }

    /* loaded from: classes.dex */
    public class b extends MultiItemTypeAdapter.c {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ EasyAdapter f2884a;

        public b(EasyAdapter easyAdapter) {
            this.f2884a = easyAdapter;
        }

        @Override // com.lxj.easyadapter.MultiItemTypeAdapter.b
        public void a(View view, RecyclerView.ViewHolder viewHolder, int i2) {
            if (AttachListPopupView.this.B != null) {
                AttachListPopupView.this.B.a(i2, (String) this.f2884a.getData().get(i2));
            }
            if (AttachListPopupView.this.f2849b.f11556d.booleanValue()) {
                AttachListPopupView.this.c();
            }
        }
    }

    public AttachListPopupView(@NonNull Context context) {
        super(context);
    }

    @Override // com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return R$layout._xpopup_attach_impl_list;
    }

    @Override // com.lxj.xpopup.core.AttachPopupView, com.lxj.xpopup.core.BasePopupView
    public void k() {
        super.k();
        this.y = (RecyclerView) findViewById(R$id.recyclerView);
        a aVar = new a(Arrays.asList(this.z), R$layout._xpopup_adapter_text);
        aVar.setOnItemClickListener(new b(aVar));
        this.y.setAdapter(aVar);
    }
}
