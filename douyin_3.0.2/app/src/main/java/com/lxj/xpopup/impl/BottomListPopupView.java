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
import com.lxj.xpopup.core.BottomPopupView;
import com.lxj.xpopup.p252b.OnSelectListener;
import com.lxj.xpopup.widget.CheckView;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes2.dex */
public class BottomListPopupView extends BottomPopupView {

    /* renamed from: b */
    RecyclerView f25822b;

    /* renamed from: c */
    TextView f25823c;

    /* renamed from: d */
    protected int f25824d;

    /* renamed from: e */
    protected int f25825e;

    /* renamed from: f */
    String f25826f;

    /* renamed from: g */
    String[] f25827g;

    /* renamed from: h */
    int[] f25828h;

    /* renamed from: i */
    int f25829i = -1;

    /* renamed from: j */
    private OnSelectListener f25830j;

    public BottomListPopupView(@NonNull Context context) {
        super(context);
    }

    /* renamed from: a */
    public BottomListPopupView m10570a(int i) {
        this.f25824d = i;
        return this;
    }

    /* renamed from: b */
    public BottomListPopupView m10566b(int i) {
        this.f25825e = i;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.BottomPopupView, com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        int i = this.f25824d;
        return i == 0 ? C4496R.C4499layout._xpopup_center_impl_list : i;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.BottomPopupView, com.lxj.xpopup.core.BasePopupView
    /* renamed from: a */
    public void mo10540a() {
        super.mo10540a();
        this.f25822b = (RecyclerView) findViewById(C4496R.C4498id.recyclerView);
        this.f25823c = (TextView) findViewById(C4496R.C4498id.tv_title);
        if (this.f25823c != null) {
            if (TextUtils.isEmpty(this.f25826f)) {
                this.f25823c.setVisibility(8);
                findViewById(C4496R.C4498id.xpopup_divider).setVisibility(8);
            } else {
                this.f25823c.setText(this.f25826f);
            }
        }
        List asList = Arrays.asList(this.f25827g);
        int i = this.f25825e;
        if (i == 0) {
            i = C4496R.C4499layout._xpopup_adapter_text;
        }
        final EasyAdapter<String> bVar = new EasyAdapter<String>(asList, i) { // from class: com.lxj.xpopup.impl.BottomListPopupView.1
            /* JADX INFO: Access modifiers changed from: protected */
            /* renamed from: a  reason: avoid collision after fix types in other method */
            public void mo10557a(@NonNull ViewHolder fVar, @NonNull String str, int i2) {
                fVar.m10855a(C4496R.C4498id.tv_text, str);
                int i3 = 0;
                if (BottomListPopupView.this.f25828h == null || BottomListPopupView.this.f25828h.length <= i2) {
                    fVar.m10853c(C4496R.C4498id.iv_image).setVisibility(8);
                } else {
                    fVar.m10853c(C4496R.C4498id.iv_image).setVisibility(0);
                    fVar.m10853c(C4496R.C4498id.iv_image).setBackgroundResource(BottomListPopupView.this.f25828h[i2]);
                }
                if (BottomListPopupView.this.f25829i != -1) {
                    if (fVar.m10853c(C4496R.C4498id.check_view) != null) {
                        View c = fVar.m10853c(C4496R.C4498id.check_view);
                        if (i2 != BottomListPopupView.this.f25829i) {
                            i3 = 8;
                        }
                        c.setVisibility(i3);
                        ((CheckView) fVar.m10853c(C4496R.C4498id.check_view)).setColor(XPopup.m10784b());
                    }
                    ((TextView) fVar.m10853c(C4496R.C4498id.tv_text)).setTextColor(i2 == BottomListPopupView.this.f25829i ? XPopup.m10784b() : BottomListPopupView.this.getResources().getColor(C4496R.color._xpopup_title_color));
                }
                if (i2 == BottomListPopupView.this.f25827g.length - 1) {
                    fVar.m10853c(C4496R.C4498id.xpopup_divider).setVisibility(4);
                }
            }
        };
        bVar.m10866b(new MultiItemTypeAdapter.C4479c() { // from class: com.lxj.xpopup.impl.BottomListPopupView.2
            @Override // com.lxj.easyadapter.MultiItemTypeAdapter.C4479c, com.lxj.easyadapter.MultiItemTypeAdapter.AbstractC4478b
            /* renamed from: a */
            public void mo10555a(View view, RecyclerView.AbstractC0832u uVar, int i2) {
                if (BottomListPopupView.this.f25830j != null) {
                    BottomListPopupView.this.f25830j.m10728a(i2, (String) bVar.m10859g().get(i2));
                }
                if (BottomListPopupView.this.f25829i != -1) {
                    BottomListPopupView.this.f25829i = i2;
                    bVar.notifyDataSetChanged();
                }
                BottomListPopupView.this.postDelayed(new Runnable() { // from class: com.lxj.xpopup.impl.BottomListPopupView.2.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (BottomListPopupView.this.f25667k.f25786d.booleanValue()) {
                            BottomListPopupView.this.mo10588n();
                        }
                    }
                }, 100L);
            }
        });
        this.f25822b.setAdapter(bVar);
    }

    /* renamed from: a */
    public BottomListPopupView m10567a(String str, String[] strArr, int[] iArr) {
        this.f25826f = str;
        this.f25827g = strArr;
        this.f25828h = iArr;
        return this;
    }

    /* renamed from: a */
    public BottomListPopupView m10569a(OnSelectListener gVar) {
        this.f25830j = gVar;
        return this;
    }

    /* renamed from: c */
    public BottomListPopupView m10565c(int i) {
        this.f25829i = i;
        return this;
    }
}
