package com.lxj.xpopup.impl;

import android.content.Context;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.lxj.easyadapter.EasyAdapter;
import com.lxj.easyadapter.MultiItemTypeAdapter;
import com.lxj.easyadapter.ViewHolder;
import com.lxj.xpopup.C4496R;
import com.lxj.xpopup.core.AttachPopupView;
import com.lxj.xpopup.p252b.OnSelectListener;
import com.lxj.xpopup.widget.VerticalRecyclerView;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes2.dex */
public class AttachListPopupView extends AttachPopupView {

    /* renamed from: p */
    VerticalRecyclerView f25813p;

    /* renamed from: q */
    protected int f25814q;

    /* renamed from: r */
    protected int f25815r;

    /* renamed from: s */
    String[] f25816s;

    /* renamed from: t */
    int[] f25817t;

    /* renamed from: u */
    private OnSelectListener f25818u;

    public AttachListPopupView(@NonNull Context context) {
        super(context);
    }

    /* renamed from: a */
    public AttachListPopupView m10577a(int i) {
        this.f25814q = i;
        return this;
    }

    /* renamed from: b */
    public AttachListPopupView m10572b(int i) {
        this.f25815r = i;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        int i = this.f25814q;
        return i == 0 ? C4496R.C4499layout._xpopup_attach_impl_list : i;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.AttachPopupView, com.lxj.xpopup.core.BasePopupView
    /* renamed from: a */
    public void mo10540a() {
        super.mo10540a();
        this.f25813p = (VerticalRecyclerView) findViewById(C4496R.C4498id.recyclerView);
        this.f25813p.m10387E();
        List asList = Arrays.asList(this.f25816s);
        int i = this.f25815r;
        if (i == 0) {
            i = C4496R.C4499layout._xpopup_adapter_text;
        }
        final EasyAdapter<String> bVar = new EasyAdapter<String>(asList, i) { // from class: com.lxj.xpopup.impl.AttachListPopupView.1
            /* JADX INFO: Access modifiers changed from: protected */
            /* renamed from: a  reason: avoid collision after fix types in other method */
            public void mo10557a(@NonNull ViewHolder fVar, @NonNull String str, int i2) {
                fVar.m10855a(C4496R.C4498id.tv_text, str);
                if (AttachListPopupView.this.f25817t == null || AttachListPopupView.this.f25817t.length <= i2) {
                    fVar.m10853c(C4496R.C4498id.iv_image).setVisibility(8);
                } else {
                    fVar.m10853c(C4496R.C4498id.iv_image).setVisibility(0);
                    fVar.m10853c(C4496R.C4498id.iv_image).setBackgroundResource(AttachListPopupView.this.f25817t[i2]);
                }
                fVar.m10853c(C4496R.C4498id.xpopup_divider).setVisibility(8);
            }
        };
        bVar.m10866b(new MultiItemTypeAdapter.C4479c() { // from class: com.lxj.xpopup.impl.AttachListPopupView.2
            @Override // com.lxj.easyadapter.MultiItemTypeAdapter.C4479c, com.lxj.easyadapter.MultiItemTypeAdapter.AbstractC4478b
            /* renamed from: a */
            public void mo10555a(View view, RecyclerView.AbstractC0832u uVar, int i2) {
                if (AttachListPopupView.this.f25818u != null) {
                    AttachListPopupView.this.f25818u.m10728a(i2, (String) bVar.m10859g().get(i2));
                }
                if (AttachListPopupView.this.f25667k.f25786d.booleanValue()) {
                    AttachListPopupView.this.mo10588n();
                }
            }
        });
        this.f25813p.setAdapter(bVar);
    }

    /* renamed from: a */
    public AttachListPopupView m10573a(String[] strArr, int[] iArr) {
        this.f25816s = strArr;
        this.f25817t = iArr;
        return this;
    }

    /* renamed from: a */
    public AttachListPopupView m10576a(int i, int i2) {
        this.f25645b += i;
        this.f25644a += i2;
        return this;
    }

    /* renamed from: a */
    public AttachListPopupView m10575a(OnSelectListener gVar) {
        this.f25818u = gVar;
        return this;
    }
}
