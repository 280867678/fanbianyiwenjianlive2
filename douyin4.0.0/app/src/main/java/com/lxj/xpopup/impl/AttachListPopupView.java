package com.lxj.xpopup.impl;

import android.content.Context;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.lxj.easyadapter.EasyAdapter;
import com.lxj.easyadapter.MultiItemTypeAdapter;
import com.lxj.easyadapter.ViewHolder;
import com.lxj.xpopup.C4885R;
import com.lxj.xpopup.core.AttachPopupView;
import com.lxj.xpopup.p276b.OnSelectListener;
import com.lxj.xpopup.widget.VerticalRecyclerView;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes2.dex */
public class AttachListPopupView extends AttachPopupView {

    /* renamed from: p */
    VerticalRecyclerView f27997p;

    /* renamed from: q */
    protected int f27998q;

    /* renamed from: r */
    protected int f27999r;

    /* renamed from: s */
    String[] f28000s;

    /* renamed from: t */
    int[] f28001t;

    /* renamed from: u */
    private OnSelectListener f28002u;

    public AttachListPopupView(@NonNull Context context) {
        super(context);
    }

    /* renamed from: a */
    public AttachListPopupView m12989a(int i) {
        this.f27998q = i;
        return this;
    }

    /* renamed from: b */
    public AttachListPopupView m12984b(int i) {
        this.f27999r = i;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        int i = this.f27998q;
        return i == 0 ? C4885R.C4888layout._xpopup_attach_impl_list : i;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.AttachPopupView, com.lxj.xpopup.core.BasePopupView
    /* renamed from: a */
    public void mo6314a() {
        super.mo6314a();
        this.f27997p = (VerticalRecyclerView) findViewById(C4885R.C4887id.recyclerView);
        this.f27997p.m12800a();
        List asList = Arrays.asList(this.f28000s);
        int i = this.f27999r;
        if (i == 0) {
            i = C4885R.C4888layout._xpopup_adapter_text;
        }
        final EasyAdapter<String> bVar = new EasyAdapter<String>(asList, i) { // from class: com.lxj.xpopup.impl.AttachListPopupView.1
            /* JADX INFO: Access modifiers changed from: protected */
            /* renamed from: a  reason: avoid collision after fix types in other method */
            public void mo12969a(@NonNull ViewHolder fVar, @NonNull String str, int i2) {
                fVar.m13255a(C4885R.C4887id.tv_text, str);
                if (AttachListPopupView.this.f28001t == null || AttachListPopupView.this.f28001t.length <= i2) {
                    fVar.m13257a(C4885R.C4887id.iv_image).setVisibility(8);
                } else {
                    fVar.m13257a(C4885R.C4887id.iv_image).setVisibility(0);
                    fVar.m13257a(C4885R.C4887id.iv_image).setBackgroundResource(AttachListPopupView.this.f28001t[i2]);
                }
                fVar.m13257a(C4885R.C4887id.xpopup_divider).setVisibility(8);
            }
        };
        bVar.m13268b(new MultiItemTypeAdapter.C4868c() { // from class: com.lxj.xpopup.impl.AttachListPopupView.2
            @Override // com.lxj.easyadapter.MultiItemTypeAdapter.C4868c, com.lxj.easyadapter.MultiItemTypeAdapter.AbstractC4867b
            /* renamed from: a */
            public void mo12967a(View view, RecyclerView.AbstractC0959t tVar, int i2) {
                if (AttachListPopupView.this.f28002u != null) {
                    AttachListPopupView.this.f28002u.m13130a(i2, (String) bVar.m13261g().get(i2));
                }
                if (AttachListPopupView.this.f27851k.f27970d.booleanValue()) {
                    AttachListPopupView.this.mo6285n();
                }
            }
        });
        this.f27997p.setAdapter(bVar);
    }

    /* renamed from: a */
    public AttachListPopupView m12985a(String[] strArr, int[] iArr) {
        this.f28000s = strArr;
        this.f28001t = iArr;
        return this;
    }

    /* renamed from: a */
    public AttachListPopupView m12988a(int i, int i2) {
        this.f27829b += i;
        this.f27828a += i2;
        return this;
    }

    /* renamed from: a */
    public AttachListPopupView m12987a(OnSelectListener gVar) {
        this.f28002u = gVar;
        return this;
    }
}
