package com.lxj.xpopup.impl;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.lxj.easyadapter.e;
import com.lxj.easyadapter.f;
import com.lxj.xpopup.R;
import com.lxj.xpopup.core.BottomPopupView;
import com.lxj.xpopup.d.g;
import com.lxj.xpopup.widget.CheckView;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes2.dex */
public class BottomListPopupView extends BottomPopupView {
    RecyclerView D0;
    TextView E0;
    protected int F0;
    protected int G0;
    String H0;
    String[] I0;
    int[] J0;
    private g K0;
    int L0 = -1;

    /* loaded from: classes2.dex */
    class a extends com.lxj.easyadapter.b<String> {
        a(List list, int i) {
            super(list, i);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        public void a(@NonNull f fVar, @NonNull String str, int i) {
            fVar.setText(R.id.tv_text, str);
            int[] iArr = BottomListPopupView.this.J0;
            int i2 = 0;
            if (iArr == null || iArr.length <= i) {
                fVar.getView(R.id.iv_image).setVisibility(8);
            } else {
                fVar.getView(R.id.iv_image).setVisibility(0);
                fVar.getView(R.id.iv_image).setBackgroundResource(BottomListPopupView.this.J0[i]);
            }
            if (BottomListPopupView.this.L0 != -1) {
                if (fVar.getView(R.id.check_view) != null) {
                    View view = fVar.getView(R.id.check_view);
                    if (i != BottomListPopupView.this.L0) {
                        i2 = 8;
                    }
                    view.setVisibility(i2);
                    ((CheckView) fVar.getView(R.id.check_view)).setColor(com.lxj.xpopup.b.b());
                }
                TextView textView = (TextView) fVar.getView(R.id.tv_text);
                BottomListPopupView bottomListPopupView = BottomListPopupView.this;
                textView.setTextColor(i == bottomListPopupView.L0 ? com.lxj.xpopup.b.b() : bottomListPopupView.getResources().getColor(R.color._xpopup_title_color));
            }
            if (i == BottomListPopupView.this.I0.length - 1) {
                fVar.getView(R.id.xpopup_divider).setVisibility(4);
            }
        }
    }

    /* loaded from: classes2.dex */
    class b extends e.c {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ com.lxj.easyadapter.b f8107a;

        /* loaded from: classes2.dex */
        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (BottomListPopupView.this.o0.f8084d.booleanValue()) {
                    BottomListPopupView.this.c();
                }
            }
        }

        b(com.lxj.easyadapter.b bVar) {
            this.f8107a = bVar;
        }

        @Override // com.lxj.easyadapter.e.c, com.lxj.easyadapter.e.b
        public void a(View view, RecyclerView.a0 a0Var, int i) {
            if (BottomListPopupView.this.K0 != null) {
                BottomListPopupView.this.K0.a(i, (String) this.f8107a.getData().get(i));
            }
            BottomListPopupView bottomListPopupView = BottomListPopupView.this;
            if (bottomListPopupView.L0 != -1) {
                bottomListPopupView.L0 = i;
                this.f8107a.notifyDataSetChanged();
            }
            BottomListPopupView.this.postDelayed(new a(), 100L);
        }
    }

    public BottomListPopupView(@NonNull Context context) {
        super(context);
    }

    public BottomListPopupView b(int i) {
        this.F0 = i;
        return this;
    }

    public BottomListPopupView c(int i) {
        this.L0 = i;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.BottomPopupView, com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        int i = this.F0;
        return i == 0 ? R.layout._xpopup_center_impl_list : i;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.BottomPopupView, com.lxj.xpopup.core.BasePopupView
    public void l() {
        super.l();
        this.D0 = (RecyclerView) findViewById(R.id.recyclerView);
        this.E0 = (TextView) findViewById(R.id.tv_title);
        if (this.E0 != null) {
            if (TextUtils.isEmpty(this.H0)) {
                this.E0.setVisibility(8);
                findViewById(R.id.xpopup_divider).setVisibility(8);
            } else {
                this.E0.setText(this.H0);
            }
        }
        List asList = Arrays.asList(this.I0);
        int i = this.G0;
        if (i == 0) {
            i = R.layout._xpopup_adapter_text;
        }
        a aVar = new a(asList, i);
        aVar.b(new b(aVar));
        this.D0.setAdapter(aVar);
    }

    public BottomListPopupView a(int i) {
        this.G0 = i;
        return this;
    }

    public BottomListPopupView a(String str, String[] strArr, int[] iArr) {
        this.H0 = str;
        this.I0 = strArr;
        this.J0 = iArr;
        return this;
    }

    public BottomListPopupView a(g gVar) {
        this.K0 = gVar;
        return this;
    }
}
