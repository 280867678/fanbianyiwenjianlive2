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
import com.lxj.xpopup.C4885R;
import com.lxj.xpopup.XPopup;
import com.lxj.xpopup.core.CenterPopupView;
import com.lxj.xpopup.p276b.OnSelectListener;
import com.lxj.xpopup.widget.CheckView;
import java.util.Arrays;

/* loaded from: classes2.dex */
public class CenterListPopupView extends CenterPopupView {

    /* renamed from: d */
    RecyclerView f28019d;

    /* renamed from: e */
    TextView f28020e;

    /* renamed from: f */
    String f28021f;

    /* renamed from: g */
    String[] f28022g;

    /* renamed from: h */
    int[] f28023h;

    /* renamed from: i */
    int f28024i = -1;

    /* renamed from: j */
    private OnSelectListener f28025j;

    public CenterListPopupView(@NonNull Context context) {
        super(context);
    }

    /* renamed from: a */
    public CenterListPopupView m12975a(int i) {
        this.f27871b = i;
        return this;
    }

    /* renamed from: b */
    public CenterListPopupView m12971b(int i) {
        this.f27872c = i;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return this.f27871b == 0 ? C4885R.C4888layout._xpopup_center_impl_list : this.f27871b;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    /* renamed from: a */
    public void mo6314a() {
        super.mo6314a();
        this.f28019d = (RecyclerView) findViewById(C4885R.C4887id.recyclerView);
        this.f28020e = (TextView) findViewById(C4885R.C4887id.tv_title);
        if (this.f28020e != null) {
            if (TextUtils.isEmpty(this.f28021f)) {
                this.f28020e.setVisibility(8);
                findViewById(C4885R.C4887id.xpopup_divider).setVisibility(8);
            } else {
                this.f28020e.setText(this.f28021f);
            }
        }
        final EasyAdapter<String> bVar = new EasyAdapter<String>(Arrays.asList(this.f28022g), this.f27872c == 0 ? C4885R.C4888layout._xpopup_adapter_text : this.f27872c) { // from class: com.lxj.xpopup.impl.CenterListPopupView.1
            /* JADX INFO: Access modifiers changed from: protected */
            /* renamed from: a  reason: avoid collision after fix types in other method */
            public void mo12969a(@NonNull ViewHolder fVar, @NonNull String str, int i) {
                fVar.m13255a(C4885R.C4887id.tv_text, str);
                int i2 = 0;
                if (CenterListPopupView.this.f28023h == null || CenterListPopupView.this.f28023h.length <= i) {
                    fVar.m13257a(C4885R.C4887id.iv_image).setVisibility(8);
                } else {
                    fVar.m13257a(C4885R.C4887id.iv_image).setVisibility(0);
                    fVar.m13257a(C4885R.C4887id.iv_image).setBackgroundResource(CenterListPopupView.this.f28023h[i]);
                }
                if (CenterListPopupView.this.f28024i != -1) {
                    if (fVar.m13257a(C4885R.C4887id.check_view) != null) {
                        View a = fVar.m13257a(C4885R.C4887id.check_view);
                        if (i != CenterListPopupView.this.f28024i) {
                            i2 = 8;
                        }
                        a.setVisibility(i2);
                        ((CheckView) fVar.m13257a(C4885R.C4887id.check_view)).setColor(XPopup.m13186b());
                    }
                    ((TextView) fVar.m13257a(C4885R.C4887id.tv_text)).setTextColor(i == CenterListPopupView.this.f28024i ? XPopup.m13186b() : CenterListPopupView.this.getResources().getColor(C4885R.color._xpopup_title_color));
                }
                if (i == CenterListPopupView.this.f28022g.length - 1) {
                    fVar.m13257a(C4885R.C4887id.xpopup_divider).setVisibility(4);
                }
            }
        };
        bVar.m13268b(new MultiItemTypeAdapter.C4868c() { // from class: com.lxj.xpopup.impl.CenterListPopupView.2
            @Override // com.lxj.easyadapter.MultiItemTypeAdapter.C4868c, com.lxj.easyadapter.MultiItemTypeAdapter.AbstractC4867b
            /* renamed from: a */
            public void mo12967a(View view, RecyclerView.AbstractC0959t tVar, int i) {
                if (CenterListPopupView.this.f28025j != null && i >= 0 && i < bVar.m13261g().size()) {
                    CenterListPopupView.this.f28025j.m13130a(i, (String) bVar.m13261g().get(i));
                }
                if (CenterListPopupView.this.f28024i != -1) {
                    CenterListPopupView.this.f28024i = i;
                    bVar.notifyDataSetChanged();
                }
                if (CenterListPopupView.this.f27851k.f27970d.booleanValue()) {
                    CenterListPopupView.this.mo6285n();
                }
            }
        });
        this.f28019d.setAdapter(bVar);
    }

    /* renamed from: a */
    public CenterListPopupView m12972a(String str, String[] strArr, int[] iArr) {
        this.f28021f = str;
        this.f28022g = strArr;
        this.f28023h = iArr;
        return this;
    }

    /* renamed from: a */
    public CenterListPopupView m12974a(OnSelectListener gVar) {
        this.f28025j = gVar;
        return this;
    }

    /* renamed from: c */
    public CenterListPopupView m12970c(int i) {
        this.f28024i = i;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.CenterPopupView, com.lxj.xpopup.core.BasePopupView
    public int getMaxWidth() {
        return this.f27851k.f27977k == 0 ? (int) (super.getMaxWidth() * 0.8f) : this.f27851k.f27977k;
    }
}
