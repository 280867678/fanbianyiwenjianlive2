package com.lxj.xpopup.impl;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.lxj.easyadapter.EasyAdapter;
import com.lxj.easyadapter.MultiItemTypeAdapter;
import com.lxj.easyadapter.ViewHolder;
import com.lxj.xpopup.C4496R;
import com.lxj.xpopup.XPopup;
import com.lxj.xpopup.core.CenterPopupView;
import com.lxj.xpopup.p252b.OnSelectListener;
import com.lxj.xpopup.widget.CheckView;
import java.util.Arrays;

/* loaded from: classes2.dex */
public class CenterListPopupView extends CenterPopupView {

    /* renamed from: d */
    RecyclerView f25835d;

    /* renamed from: e */
    TextView f25836e;

    /* renamed from: f */
    String f25837f;

    /* renamed from: g */
    String[] f25838g;

    /* renamed from: h */
    int[] f25839h;

    /* renamed from: i */
    int f25840i = -1;

    /* renamed from: j */
    private OnSelectListener f25841j;

    public CenterListPopupView(@NonNull Context context) {
        super(context);
    }

    /* renamed from: a */
    public CenterListPopupView m10563a(int i) {
        this.f25687b = i;
        return this;
    }

    /* renamed from: b */
    public CenterListPopupView m10559b(int i) {
        this.f25688c = i;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return this.f25687b == 0 ? C4496R.C4499layout._xpopup_center_impl_list : this.f25687b;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    /* renamed from: a */
    public void mo10540a() {
        super.mo10540a();
        this.f25835d = (RecyclerView) findViewById(C4496R.C4498id.recyclerView);
        this.f25836e = (TextView) findViewById(C4496R.C4498id.tv_title);
        if (this.f25836e != null) {
            if (TextUtils.isEmpty(this.f25837f)) {
                this.f25836e.setVisibility(8);
                findViewById(C4496R.C4498id.xpopup_divider).setVisibility(8);
            } else {
                this.f25836e.setText(this.f25837f);
            }
        }
        final EasyAdapter<String> bVar = new EasyAdapter<String>(Arrays.asList(this.f25838g), this.f25688c == 0 ? C4496R.C4499layout._xpopup_adapter_text : this.f25688c) { // from class: com.lxj.xpopup.impl.CenterListPopupView.1
            /* JADX INFO: Access modifiers changed from: protected */
            /* renamed from: a  reason: avoid collision after fix types in other method */
            public void mo10557a(@NonNull ViewHolder fVar, @NonNull String str, int i) {
                fVar.m10855a(C4496R.C4498id.tv_text, str);
                int i2 = 0;
                if (CenterListPopupView.this.f25839h == null || CenterListPopupView.this.f25839h.length <= i) {
                    fVar.m10853c(C4496R.C4498id.iv_image).setVisibility(8);
                } else {
                    fVar.m10853c(C4496R.C4498id.iv_image).setVisibility(0);
                    fVar.m10853c(C4496R.C4498id.iv_image).setBackgroundResource(CenterListPopupView.this.f25839h[i]);
                }
                if (CenterListPopupView.this.f25840i != -1) {
                    if (fVar.m10853c(C4496R.C4498id.check_view) != null) {
                        View c = fVar.m10853c(C4496R.C4498id.check_view);
                        if (i != CenterListPopupView.this.f25840i) {
                            i2 = 8;
                        }
                        c.setVisibility(i2);
                        ((CheckView) fVar.m10853c(C4496R.C4498id.check_view)).setColor(XPopup.m10784b());
                    }
                    ((TextView) fVar.m10853c(C4496R.C4498id.tv_text)).setTextColor(i == CenterListPopupView.this.f25840i ? XPopup.m10784b() : CenterListPopupView.this.getResources().getColor(C4496R.color._xpopup_title_color));
                }
                if (i == CenterListPopupView.this.f25838g.length - 1) {
                    fVar.m10853c(C4496R.C4498id.xpopup_divider).setVisibility(4);
                }
            }
        };
        bVar.m10866b(new MultiItemTypeAdapter.C4479c() { // from class: com.lxj.xpopup.impl.CenterListPopupView.2
            @Override // com.lxj.easyadapter.MultiItemTypeAdapter.C4479c, com.lxj.easyadapter.MultiItemTypeAdapter.AbstractC4478b
            /* renamed from: a */
            public void mo10555a(View view, RecyclerView.AbstractC0832u uVar, int i) {
                if (CenterListPopupView.this.f25841j != null && i >= 0 && i < bVar.m10859g().size()) {
                    CenterListPopupView.this.f25841j.m10728a(i, (String) bVar.m10859g().get(i));
                }
                if (CenterListPopupView.this.f25840i != -1) {
                    CenterListPopupView.this.f25840i = i;
                    bVar.notifyDataSetChanged();
                }
                if (CenterListPopupView.this.f25667k.f25786d.booleanValue()) {
                    CenterListPopupView.this.mo10588n();
                }
            }
        });
        this.f25835d.setAdapter(bVar);
    }

    /* renamed from: a */
    public CenterListPopupView m10560a(String str, String[] strArr, int[] iArr) {
        this.f25837f = str;
        this.f25838g = strArr;
        this.f25839h = iArr;
        return this;
    }

    /* renamed from: a */
    public CenterListPopupView m10562a(OnSelectListener gVar) {
        this.f25841j = gVar;
        return this;
    }

    /* renamed from: c */
    public CenterListPopupView m10558c(int i) {
        this.f25840i = i;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public int getMaxWidth() {
        return this.f25667k.f25793k == 0 ? (int) (super.getMaxWidth() * 0.8f) : this.f25667k.f25793k;
    }
}
