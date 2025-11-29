package com.one.cucumber.widget;

import android.app.Activity;
import android.graphics.drawable.ColorDrawable;
import android.support.p019v4.content.ContextCompat;
import android.support.p022v7.widget.LinearLayoutManager;
import android.support.p022v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.one.cucumber.C8607R;
import com.one.cucumber.widget.GridItemDecoration;
import java.util.Arrays;
import java.util.List;

/* renamed from: com.one.cucumber.widget.m */
/* loaded from: classes4.dex */
public class C11066m<T> extends PopupWindow {

    /* renamed from: a */
    private View f37871a;

    /* renamed from: b */
    private Activity f37872b;

    /* renamed from: c */
    private LayoutInflater f37873c;

    /* renamed from: d */
    private AbstractC11068a<T> f37874d;

    /* renamed from: e */
    private AbstractC11070c<T> f37875e;

    /* renamed from: f */
    private boolean f37876f = true;

    /* renamed from: g */
    private TextView f37877g;

    /* renamed from: h */
    private BaseQuickAdapter<T, BaseViewHolder> f37878h;

    /* renamed from: i */
    private AbstractC11069b f37879i;

    /* renamed from: com.one.cucumber.widget.m$a */
    /* loaded from: classes4.dex */
    public interface AbstractC11068a<T> {
        void onBind(T t, TextView textView);
    }

    /* renamed from: com.one.cucumber.widget.m$b */
    /* loaded from: classes4.dex */
    public interface AbstractC11069b {
        void dismiss();
    }

    /* renamed from: com.one.cucumber.widget.m$c */
    /* loaded from: classes4.dex */
    public interface AbstractC11070c<T> {
        void onItemClick(T t, int i);
    }

    public C11066m(final Activity activity) {
        this.f37872b = activity;
        this.f37873c = LayoutInflater.from(activity);
        this.f37871a = this.f37873c.inflate(C8607R.C8611layout.pop_list, (ViewGroup) null);
        setContentView(this.f37871a);
        setWidth(-1);
        setHeight(-2);
        setFocusable(true);
        setBackgroundDrawable(new ColorDrawable(0));
        setAnimationStyle(C8607R.style.AnimBottom);
        setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: com.one.cucumber.widget.-$$Lambda$m$Od43zwG7wELYfahmVuFEtZlaZG4
            @Override // android.widget.PopupWindow.OnDismissListener
            public final void onDismiss() {
                C11066m.this.m34815a();
            }
        });
        this.f37877g = (TextView) this.f37871a.findViewById(C8607R.C8610id.tv_cancel);
        this.f37877g.setVisibility(this.f37876f ? 0 : 8);
        this.f37877g.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.widget.-$$Lambda$m$KjezStDncJOMFoH7ml4uLa63rDY
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C11066m.this.m34802b(view);
            }
        });
        RecyclerView recyclerView = (RecyclerView) this.f37871a.findViewById(C8607R.C8610id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(activity, 1, false));
        recyclerView.addItemDecoration(new GridItemDecoration.C10933a(activity).m35328d(C8607R.dimen.dimen_1).m35329c(C8607R.dimen.dp_0).m35333a(C8607R.color.dd_line_gray).m35332a(true).m35335a());
        this.f37878h = new BaseQuickAdapter<T, BaseViewHolder>(17367043) { // from class: com.one.cucumber.widget.m.1
            @Override // com.chad.library.adapter.base.BaseQuickAdapter
            protected void convert(BaseViewHolder baseViewHolder, T t) {
                TextView textView = (TextView) baseViewHolder.getView(16908308);
                textView.setGravity(17);
                textView.setTextColor(ContextCompat.getColor(baseViewHolder.itemView.getContext(), C8607R.color.dd_black_title));
                textView.setBackgroundColor(activity.getResources().getColor(C8607R.color.transparent));
                if (C11066m.this.f37874d == null) {
                    textView.setText(t.toString());
                } else {
                    C11066m.this.f37874d.onBind(t, (TextView) baseViewHolder.getView(16908308));
                }
            }
        };
        this.f37878h.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.one.cucumber.widget.-$$Lambda$m$JSYRKrrUof0WCe96u30R_a6ARbA
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                C11066m.this.m34810a(baseQuickAdapter, view, i);
            }
        });
        recyclerView.setAdapter(this.f37878h);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m34815a() {
        m34814a(1.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public /* synthetic */ void m34802b(View view) {
        AbstractC11069b bVar = this.f37879i;
        if (bVar != null) {
            bVar.dismiss();
        }
        dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m34810a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        if (this.f37875e != null) {
            this.f37875e.onItemClick(baseQuickAdapter.getData().get(i), i);
            dismiss();
        }
    }

    /* renamed from: a */
    public C11066m<T> m34808a(AbstractC11069b bVar) {
        this.f37879i = bVar;
        return this;
    }

    /* renamed from: a */
    public static <E> C11066m<E> m34813a(Activity activity, Class<E> cls) {
        return new C11066m<>(activity);
    }

    /* renamed from: a */
    public C11066m<T> m34811a(BaseQuickAdapter<T, BaseViewHolder> baseQuickAdapter) {
        this.f37878h = baseQuickAdapter;
        return this;
    }

    /* renamed from: a */
    public C11066m<T> m34805a(List<T> list) {
        this.f37878h.setNewData(list);
        return this;
    }

    /* renamed from: a */
    public C11066m<T> m34803a(T... tArr) {
        this.f37878h.setNewData(Arrays.asList(tArr));
        return this;
    }

    /* renamed from: a */
    public C11066m<T> m34809a(AbstractC11068a<T> aVar) {
        this.f37874d = aVar;
        return this;
    }

    /* renamed from: a */
    public C11066m<T> m34807a(AbstractC11070c<T> cVar) {
        this.f37875e = cVar;
        return this;
    }

    /* renamed from: a */
    public C11066m<T> m34804a(boolean z) {
        this.f37876f = z;
        this.f37877g.setVisibility(this.f37876f ? 0 : 8);
        return this;
    }

    /* renamed from: a */
    public void m34812a(View view) {
        showAtLocation(view, 80, 0, 0);
    }

    @Override // android.widget.PopupWindow
    public void showAtLocation(View view, int i, int i2, int i3) {
        m34814a(0.618f);
        super.showAtLocation(view, i, i2, i3);
    }

    /* renamed from: a */
    private void m34814a(float f) {
        WindowManager.LayoutParams attributes = this.f37872b.getWindow().getAttributes();
        attributes.alpha = f;
        this.f37872b.getWindow().setAttributes(attributes);
    }
}
