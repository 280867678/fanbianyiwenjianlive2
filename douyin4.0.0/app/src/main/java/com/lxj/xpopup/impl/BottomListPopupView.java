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
import com.lxj.xpopup.core.BottomPopupView;
import com.lxj.xpopup.p276b.OnSelectListener;
import com.lxj.xpopup.widget.CheckView;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes2.dex */
public class BottomListPopupView extends BottomPopupView {

    /* renamed from: b */
    RecyclerView f28006b;

    /* renamed from: c */
    TextView f28007c;

    /* renamed from: d */
    protected int f28008d;

    /* renamed from: e */
    protected int f28009e;

    /* renamed from: f */
    String f28010f;

    /* renamed from: g */
    String[] f28011g;

    /* renamed from: h */
    int[] f28012h;

    /* renamed from: i */
    int f28013i = -1;

    /* renamed from: j */
    private OnSelectListener f28014j;

    public BottomListPopupView(@NonNull Context context) {
        super(context);
    }

    /* renamed from: a */
    public BottomListPopupView m12982a(int i) {
        this.f28008d = i;
        return this;
    }

    /* renamed from: b */
    public BottomListPopupView m12978b(int i) {
        this.f28009e = i;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.BottomPopupView, com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        int i = this.f28008d;
        return i == 0 ? C4885R.C4888layout._xpopup_center_impl_list : i;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.BottomPopupView, com.lxj.xpopup.core.BasePopupView
    /* renamed from: a */
    public void mo6314a() {
        super.mo6314a();
        this.f28006b = (RecyclerView) findViewById(C4885R.C4887id.recyclerView);
        this.f28007c = (TextView) findViewById(C4885R.C4887id.tv_title);
        if (this.f28007c != null) {
            if (TextUtils.isEmpty(this.f28010f)) {
                this.f28007c.setVisibility(8);
                findViewById(C4885R.C4887id.xpopup_divider).setVisibility(8);
            } else {
                this.f28007c.setText(this.f28010f);
            }
        }
        List asList = Arrays.asList(this.f28011g);
        int i = this.f28009e;
        if (i == 0) {
            i = C4885R.C4888layout._xpopup_adapter_text;
        }
        final EasyAdapter<String> bVar = new EasyAdapter<String>(asList, i) { // from class: com.lxj.xpopup.impl.BottomListPopupView.1
            /* JADX INFO: Access modifiers changed from: protected */
            /* renamed from: a  reason: avoid collision after fix types in other method */
            public void mo12969a(@NonNull ViewHolder fVar, @NonNull String str, int i2) {
                fVar.m13255a(C4885R.C4887id.tv_text, str);
                int i3 = 0;
                if (BottomListPopupView.this.f28012h == null || BottomListPopupView.this.f28012h.length <= i2) {
                    fVar.m13257a(C4885R.C4887id.iv_image).setVisibility(8);
                } else {
                    fVar.m13257a(C4885R.C4887id.iv_image).setVisibility(0);
                    fVar.m13257a(C4885R.C4887id.iv_image).setBackgroundResource(BottomListPopupView.this.f28012h[i2]);
                }
                if (BottomListPopupView.this.f28013i != -1) {
                    if (fVar.m13257a(C4885R.C4887id.check_view) != null) {
                        View a = fVar.m13257a(C4885R.C4887id.check_view);
                        if (i2 != BottomListPopupView.this.f28013i) {
                            i3 = 8;
                        }
                        a.setVisibility(i3);
                        ((CheckView) fVar.m13257a(C4885R.C4887id.check_view)).setColor(XPopup.m13186b());
                    }
                    ((TextView) fVar.m13257a(C4885R.C4887id.tv_text)).setTextColor(i2 == BottomListPopupView.this.f28013i ? XPopup.m13186b() : BottomListPopupView.this.getResources().getColor(C4885R.color._xpopup_title_color));
                }
                if (i2 == BottomListPopupView.this.f28011g.length - 1) {
                    fVar.m13257a(C4885R.C4887id.xpopup_divider).setVisibility(4);
                }
            }
        };
        bVar.m13268b(new MultiItemTypeAdapter.C4868c() { // from class: com.lxj.xpopup.impl.BottomListPopupView.2
            @Override // com.lxj.easyadapter.MultiItemTypeAdapter.C4868c, com.lxj.easyadapter.MultiItemTypeAdapter.AbstractC4867b
            /* renamed from: a */
            public void mo12967a(View view, RecyclerView.AbstractC0959t tVar, int i2) {
                if (BottomListPopupView.this.f28014j != null) {
                    BottomListPopupView.this.f28014j.m13130a(i2, (String) bVar.m13261g().get(i2));
                }
                if (BottomListPopupView.this.f28013i != -1) {
                    BottomListPopupView.this.f28013i = i2;
                    bVar.notifyDataSetChanged();
                }
                BottomListPopupView.this.postDelayed(new Runnable() { // from class: com.lxj.xpopup.impl.BottomListPopupView.2.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (BottomListPopupView.this.f27851k.f27970d.booleanValue()) {
                            BottomListPopupView.this.mo6285n();
                        }
                    }
                }, 100L);
            }
        });
        this.f28006b.setAdapter(bVar);
    }

    /* renamed from: a */
    public BottomListPopupView m12979a(String str, String[] strArr, int[] iArr) {
        this.f28010f = str;
        this.f28011g = strArr;
        this.f28012h = iArr;
        return this;
    }

    /* renamed from: a */
    public BottomListPopupView m12981a(OnSelectListener gVar) {
        this.f28014j = gVar;
        return this;
    }

    /* renamed from: c */
    public BottomListPopupView m12977c(int i) {
        this.f28013i = i;
        return this;
    }
}
