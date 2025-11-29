package com.pedaily.p308yc.ycdialoglib.p309a;

import android.app.Dialog;
import android.content.Context;
import android.support.p022v7.view.SupportMenuInflater;
import android.support.p022v7.view.menu.MenuBuilder;
import android.support.p022v7.widget.GridLayoutManager;
import android.support.p022v7.widget.LinearLayoutManager;
import android.support.p022v7.widget.RecyclerView;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.pedaily.p308yc.ycdialoglib.C11235R;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.pedaily.yc.ycdialoglib.a.b */
/* loaded from: classes4.dex */
public class DialogC11242b extends Dialog {

    /* renamed from: a */
    public static final int f38436a = 0;

    /* renamed from: b */
    public static final int f38437b = 1;

    /* renamed from: c */
    private LinearLayout f38438c;

    /* renamed from: d */
    private LinearLayout f38439d;

    /* renamed from: e */
    private TextView f38440e;

    /* renamed from: f */
    private TextView f38441f;

    /* renamed from: g */
    private C11245d f38442g;

    /* renamed from: h */
    private int f38443h;

    /* renamed from: i */
    private int f38444i;

    /* JADX INFO: Access modifiers changed from: package-private */
    public DialogC11242b(Context context) {
        super(context, C11235R.style.CustomBottomDialog);
        m34192a();
    }

    /* renamed from: a */
    private void m34192a() {
        setContentView(C11235R.C11239layout.bottom_dialog);
        setCancelable(true);
        setCanceledOnTouchOutside(true);
        getWindow().setGravity(80);
        getWindow().setLayout(-1, -2);
        this.f38438c = (LinearLayout) findViewById(C11235R.C11238id.background);
        this.f38440e = (TextView) findViewById(C11235R.C11238id.title);
        this.f38439d = (LinearLayout) findViewById(C11235R.C11238id.container);
        this.f38441f = (TextView) findViewById(C11235R.C11238id.cancel);
        this.f38441f.setOnClickListener(new View.OnClickListener() { // from class: com.pedaily.yc.ycdialoglib.a.b.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                DialogC11242b.this.dismiss();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m34188a(List<C11244c> list, AbstractC11251e eVar) {
        RecyclerView.LayoutManager layoutManager;
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -2);
        this.f38442g = new C11245d(getContext(), list, this.f38444i, this.f38443h);
        this.f38442g.setItemClick(eVar);
        int i = this.f38444i;
        if (i == 0) {
            layoutManager = new LinearLayoutManager(getContext(), this.f38443h, false);
        } else if (i == 1) {
            layoutManager = new GridLayoutManager(getContext(), 5, this.f38443h, false);
        } else {
            layoutManager = new LinearLayoutManager(getContext(), this.f38443h, false);
        }
        RecyclerView recyclerView = new RecyclerView(getContext());
        recyclerView.setLayoutParams(layoutParams);
        recyclerView.setLayoutManager(layoutManager);
        recyclerView.setAdapter(this.f38442g);
        this.f38439d.addView(recyclerView);
    }

    /* renamed from: a */
    public void m34191a(int i) {
        m34189a(getContext().getString(i));
    }

    /* renamed from: a */
    public void m34189a(String str) {
        this.f38440e.setText(str);
        this.f38440e.setVisibility(0);
    }

    /* renamed from: a */
    public void m34187a(boolean z, String str) {
        if (z) {
            this.f38441f.setVisibility(0);
            this.f38441f.setText(str);
            return;
        }
        this.f38441f.setVisibility(8);
    }

    /* renamed from: b */
    public void m34186b(int i) {
        this.f38444i = i;
        C11245d dVar = this.f38442g;
        if (dVar != null) {
            dVar.m34172b(i);
        }
    }

    /* renamed from: c */
    public void m34185c(int i) {
        this.f38443h = i;
        C11245d dVar = this.f38442g;
        if (dVar != null) {
            dVar.m34177a(i);
        }
    }

    /* renamed from: d */
    public void m34184d(int i) {
        this.f38438c.setBackgroundResource(i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m34190a(int i, AbstractC11251e eVar) {
        SupportMenuInflater supportMenuInflater = new SupportMenuInflater(getContext());
        MenuBuilder menuBuilder = new MenuBuilder(getContext());
        supportMenuInflater.inflate(i, menuBuilder);
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < menuBuilder.size(); i2++) {
            MenuItem item = menuBuilder.getItem(i2);
            arrayList.add(new C11244c(item.getItemId(), item.getTitle().toString(), item.getIcon()));
        }
        m34188a(arrayList, eVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setItemClick(AbstractC11251e eVar) {
        this.f38442g.setItemClick(eVar);
    }
}
