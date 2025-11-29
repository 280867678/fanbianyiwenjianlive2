package com.one.cucumber.p277b;

import android.content.Context;
import android.os.Bundle;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.support.annotation.AbstractC0220ap;
import android.support.p022v7.widget.LinearLayoutManager;
import android.support.p022v7.widget.RecyclerView;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.one.cucumber.C8607R;
import com.one.cucumber.recycler.ListRecyclerAdapter;
import com.one.cucumber.recycler.QuickListRecyclerAdapter;
import com.one.cucumber.recycler.RecyclerViewHolder;
import com.one.cucumber.utils.p299b.AbstractView$OnClickListenerC10675b;
import java.util.Collection;
import java.util.List;

/* renamed from: com.one.cucumber.b.c */
/* loaded from: classes4.dex */
public class DialogC8839c extends DialogC8838b {

    /* renamed from: c */
    private final ListRecyclerAdapter<?, ?> f28743c;

    /* renamed from: d */
    private CharSequence f28744d;

    /* renamed from: e */
    private int f28745e = 0;

    /* renamed from: f */
    private View.OnClickListener f28746f;

    /* renamed from: g */
    private LinearLayout f28747g;

    /* renamed from: h */
    private TextView f28748h;

    @Override // com.one.cucumber.p277b.DialogC8838b
    /* renamed from: a */
    protected int mo41554a() {
        return 80;
    }

    public DialogC8839c(@AbstractC0208af Context context, @AbstractC0208af ListRecyclerAdapter<?, ?> listRecyclerAdapter) {
        super(context, 0.2f, C8607R.style.Anim_Bottom);
        this.f28743c = listRecyclerAdapter;
        setCancelable(true);
        setCanceledOnTouchOutside(true);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.cucumber.p277b.DialogC8838b, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(C8607R.C8611layout.dialog_list);
        this.f28748h = (TextView) findViewById(C8607R.C8610id.btn_bottom);
        this.f28747g = (LinearLayout) findViewById(C8607R.C8610id.layout_cancel);
        RecyclerView recyclerView = (RecyclerView) findViewById(C8607R.C8610id.recycler_list);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext(), 1, false));
        recyclerView.setAdapter(this.f28743c);
        this.f28747g.setVisibility(this.f28745e);
        m41550a(this.f28744d, this.f28746f);
        this.f28748h.setOnClickListener(new AbstractView$OnClickListenerC10675b() { // from class: com.one.cucumber.b.c.1
            @Override // com.one.cucumber.utils.p299b.AbstractView$OnClickListenerC10675b
            public void onSafeClick(View view) {
                DialogC8839c.this.dismiss();
                if (DialogC8839c.this.f28746f != null) {
                    DialogC8839c.this.f28746f.onClick(view);
                }
            }
        });
    }

    /* renamed from: d */
    public boolean m41548d() {
        ListRecyclerAdapter<?, ?> listRecyclerAdapter = this.f28743c;
        return listRecyclerAdapter == null || listRecyclerAdapter.m40611d();
    }

    /* renamed from: a */
    public DialogC8839c m41549a(boolean z) {
        this.f28745e = z ? 0 : 8;
        LinearLayout linearLayout = this.f28747g;
        if (linearLayout != null) {
            linearLayout.setVisibility(this.f28745e);
        }
        return this;
    }

    /* renamed from: a */
    public DialogC8839c m41550a(CharSequence charSequence, View.OnClickListener onClickListener) {
        this.f28746f = onClickListener;
        this.f28744d = charSequence;
        TextView textView = this.f28748h;
        if (textView != null) {
            if (charSequence == null) {
                charSequence = "";
            }
            textView.setText(charSequence);
        }
        return this;
    }

    /* renamed from: a */
    public DialogC8839c m41553a(@AbstractC0220ap int i, View.OnClickListener onClickListener) {
        return m41550a(m41555d(i), onClickListener);
    }

    /* renamed from: a */
    public static DialogC8839c m41552a(@AbstractC0208af Context context, @AbstractC0208af List<CharSequence> list, @AbstractC0209ag ListRecyclerAdapter.AbstractC9262b bVar) {
        C8841a aVar = new C8841a();
        aVar.mo40618a((Collection) list);
        aVar.setOnItemClickListener(bVar);
        return new DialogC8839c(context, aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.one.cucumber.b.c$a */
    /* loaded from: classes4.dex */
    public static class C8841a extends QuickListRecyclerAdapter<CharSequence> {
        public C8841a() {
            super(C8607R.C8611layout.item_dialog_list_text);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public void mo38040a(@AbstractC0208af RecyclerViewHolder recyclerViewHolder, int i, CharSequence charSequence) {
            ((TextView) recyclerViewHolder.m40604d(C8607R.C8610id.tv_content)).setText(charSequence);
        }
    }
}
