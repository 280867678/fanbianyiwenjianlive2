package com.lxj.xpopup.impl;

import android.content.Context;
import android.support.annotation.NonNull;
import android.support.p004v7.widget.RecyclerView;
import android.view.View;
import com.lxj.easyadapter.EasyAdapter;
import com.lxj.easyadapter.MultiItemTypeAdapter;
import com.lxj.easyadapter.ViewHolder;
import com.lxj.xpopup.R$id;
import com.lxj.xpopup.R$layout;
import com.lxj.xpopup.core.AttachPopupView;
import java.util.Arrays;
import java.util.List;
import p067e.p273q.p276c.p279d.OnSelectListener;

/* loaded from: classes.dex */
public class AttachListPopupView extends AttachPopupView {

    /* renamed from: A */
    public int[] f4133A;

    /* renamed from: B */
    public OnSelectListener f4134B;

    /* renamed from: y */
    public RecyclerView f4135y;

    /* renamed from: z */
    public String[] f4136z;

    /* renamed from: com.lxj.xpopup.impl.AttachListPopupView$a */
    /* loaded from: classes.dex */
    public class C1756a extends EasyAdapter<String> {
        public C1756a(List list, int i) {
            super(list, i);
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo18596a(@NonNull ViewHolder viewHolder, @NonNull String str, int i) {
            viewHolder.setText(R$id.tv_text, str);
            int[] iArr = AttachListPopupView.this.f4133A;
            if (iArr == null || iArr.length <= i) {
                viewHolder.getView(R$id.iv_image).setVisibility(8);
                return;
            }
            viewHolder.getView(R$id.iv_image).setVisibility(0);
            viewHolder.getView(R$id.iv_image).setBackgroundResource(AttachListPopupView.this.f4133A[i]);
        }
    }

    /* renamed from: com.lxj.xpopup.impl.AttachListPopupView$b */
    /* loaded from: classes.dex */
    public class C1757b extends MultiItemTypeAdapter.C1722c {

        /* renamed from: a */
        public final /* synthetic */ EasyAdapter f4138a;

        public C1757b(EasyAdapter easyAdapter) {
            this.f4138a = easyAdapter;
        }

        @Override // com.lxj.easyadapter.MultiItemTypeAdapter.AbstractC1721b
        /* renamed from: a */
        public void mo18594a(View view, RecyclerView.ViewHolder viewHolder, int i) {
            if (AttachListPopupView.this.f4134B != null) {
                AttachListPopupView.this.f4134B.m4871a(i, (String) this.f4138a.getData().get(i));
            }
            if (AttachListPopupView.this.f4068b.f17253d.booleanValue()) {
                AttachListPopupView.this.mo18613c();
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
    /* renamed from: k */
    public void mo18592k() {
        super.mo18592k();
        this.f4135y = (RecyclerView) findViewById(R$id.recyclerView);
        C1756a aVar = new C1756a(Arrays.asList(this.f4136z), R$layout._xpopup_adapter_text);
        aVar.setOnItemClickListener(new C1757b(aVar));
        this.f4135y.setAdapter(aVar);
    }
}
