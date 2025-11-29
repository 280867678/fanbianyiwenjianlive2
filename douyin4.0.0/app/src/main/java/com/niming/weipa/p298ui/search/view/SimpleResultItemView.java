package com.niming.weipa.p298ui.search.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.niming.weipa.model.HotWord;
import com.wechat.gogogo_0423.R;

/* renamed from: com.niming.weipa.ui.search.view.SimpleResultItemView */
/* loaded from: classes2.dex */
public class SimpleResultItemView extends RelativeLayout {

    /* renamed from: a */
    AbstractC6363a f32104a;

    /* renamed from: b */
    private Context f32105b;

    /* renamed from: c */
    private TextView f32106c;

    /* renamed from: d */
    private HotWord f32107d;

    /* renamed from: com.niming.weipa.ui.search.view.SimpleResultItemView$a */
    /* loaded from: classes2.dex */
    public interface AbstractC6363a {
        /* renamed from: a */
        void m7164a(HotWord hotWord);
    }

    public SimpleResultItemView(Context context) {
        this(context, null);
    }

    public SimpleResultItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SimpleResultItemView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f32105b = context;
        m7167a();
    }

    /* renamed from: a */
    private void m7167a() {
        LayoutInflater.from(this.f32105b).inflate(R.layout.view_item_simple_search_result, this);
        this.f32106c = (TextView) findViewById(R.id.tv_content);
        setOnClickListener(new View.OnClickListener() { // from class: com.niming.weipa.ui.search.view.SimpleResultItemView.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (SimpleResultItemView.this.f32104a != null) {
                    SimpleResultItemView.this.f32104a.m7164a(SimpleResultItemView.this.f32107d);
                }
            }
        });
    }

    public void setData(HotWord hotWord) {
        this.f32107d = hotWord;
        m7165b();
    }

    /* renamed from: b */
    private void m7165b() {
        this.f32106c.setText(this.f32107d.getTitle());
    }

    public void setSimpleResultItemViewListener(AbstractC6363a aVar) {
        this.f32104a = aVar;
    }
}
