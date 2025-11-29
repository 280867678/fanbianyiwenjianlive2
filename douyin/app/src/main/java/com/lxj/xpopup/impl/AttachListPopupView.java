package com.lxj.xpopup.impl;

import android.content.Context;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.lxj.easyadapter.e;
import com.lxj.easyadapter.f;
import com.lxj.xpopup.R;
import com.lxj.xpopup.core.AttachPopupView;
import com.lxj.xpopup.d.g;
import com.lxj.xpopup.widget.VerticalRecyclerView;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes2.dex */
public class AttachListPopupView extends AttachPopupView {
    VerticalRecyclerView M0;
    protected int N0;
    protected int O0;
    String[] P0;
    int[] Q0;
    private g R0;

    /* loaded from: classes2.dex */
    class a extends com.lxj.easyadapter.b<String> {
        a(List list, int i) {
            super(list, i);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        public void a(@NonNull f fVar, @NonNull String str, int i) {
            fVar.setText(R.id.tv_text, str);
            int[] iArr = AttachListPopupView.this.Q0;
            if (iArr == null || iArr.length <= i) {
                fVar.getView(R.id.iv_image).setVisibility(8);
            } else {
                fVar.getView(R.id.iv_image).setVisibility(0);
                fVar.getView(R.id.iv_image).setBackgroundResource(AttachListPopupView.this.Q0[i]);
            }
            fVar.getView(R.id.xpopup_divider).setVisibility(8);
        }
    }

    /* loaded from: classes2.dex */
    class b extends e.c {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ com.lxj.easyadapter.b f8105a;

        b(com.lxj.easyadapter.b bVar) {
            this.f8105a = bVar;
        }

        @Override // com.lxj.easyadapter.e.c, com.lxj.easyadapter.e.b
        public void a(View view, RecyclerView.a0 a0Var, int i) {
            if (AttachListPopupView.this.R0 != null) {
                AttachListPopupView.this.R0.a(i, (String) this.f8105a.getData().get(i));
            }
            if (AttachListPopupView.this.o0.f8084d.booleanValue()) {
                AttachListPopupView.this.c();
            }
        }
    }

    public AttachListPopupView(@NonNull Context context) {
        super(context);
    }

    public AttachListPopupView b(int i) {
        this.N0 = i;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        int i = this.N0;
        return i == 0 ? R.layout._xpopup_attach_impl_list : i;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.AttachPopupView, com.lxj.xpopup.core.BasePopupView
    public void l() {
        super.l();
        this.M0 = (VerticalRecyclerView) findViewById(R.id.recyclerView);
        this.M0.a();
        List asList = Arrays.asList(this.P0);
        int i = this.O0;
        if (i == 0) {
            i = R.layout._xpopup_adapter_text;
        }
        a aVar = new a(asList, i);
        aVar.b(new b(aVar));
        this.M0.setAdapter(aVar);
    }

    public AttachListPopupView a(int i) {
        this.O0 = i;
        return this;
    }

    public AttachListPopupView a(String[] strArr, int[] iArr) {
        this.P0 = strArr;
        this.Q0 = iArr;
        return this;
    }

    public AttachListPopupView a(int i, int i2) {
        this.D0 += i;
        this.C0 += i2;
        return this;
    }

    public AttachListPopupView a(g gVar) {
        this.R0 = gVar;
        return this;
    }
}
