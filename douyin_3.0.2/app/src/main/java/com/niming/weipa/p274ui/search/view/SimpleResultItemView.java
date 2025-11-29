package com.niming.weipa.p274ui.search.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.lili.dwalulu.R;
import com.niming.weipa.model.HotWord;

/* renamed from: com.niming.weipa.ui.search.view.SimpleResultItemView */
/* loaded from: classes2.dex */
public class SimpleResultItemView extends RelativeLayout {

    /* renamed from: a */
    AbstractC5353a f28657a;

    /* renamed from: b */
    private Context f28658b;

    /* renamed from: c */
    private TextView f28659c;

    /* renamed from: d */
    private HotWord f28660d;

    /* renamed from: com.niming.weipa.ui.search.view.SimpleResultItemView$a */
    /* loaded from: classes2.dex */
    public interface AbstractC5353a {
        /* renamed from: a */
        void m6884a(HotWord hotWord);
    }

    public SimpleResultItemView(Context context) {
        this(context, null);
    }

    public SimpleResultItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SimpleResultItemView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f28658b = context;
        m6887a();
    }

    /* renamed from: a */
    private void m6887a() {
        LayoutInflater.from(this.f28658b).inflate(R.layout.view_item_simple_search_result, this);
        this.f28659c = (TextView) findViewById(R.id.tv_content);
        setOnClickListener(new View.OnClickListener() { // from class: com.niming.weipa.ui.search.view.SimpleResultItemView.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (SimpleResultItemView.this.f28657a != null) {
                    SimpleResultItemView.this.f28657a.m6884a(SimpleResultItemView.this.f28660d);
                }
            }
        });
    }

    public void setData(HotWord hotWord) {
        this.f28660d = hotWord;
        m6885b();
    }

    /* renamed from: b */
    private void m6885b() {
        this.f28659c.setText(this.f28660d.getTitle());
    }

    public void setSimpleResultItemViewListener(AbstractC5353a aVar) {
        this.f28657a = aVar;
    }
}
