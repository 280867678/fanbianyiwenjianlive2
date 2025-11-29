package com.niming.weipa.p274ui.search.view;

import android.content.Context;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.lili.dwalulu.R;
import com.niming.framework.widget.RedDotView;
import com.niming.weipa.model.SeriesType;

/* renamed from: com.niming.weipa.ui.search.view.EmptyResultItemView */
/* loaded from: classes2.dex */
public class EmptyResultItemView extends RelativeLayout {

    /* renamed from: a */
    AbstractC5340a f28600a;

    /* renamed from: b */
    private Context f28601b;

    /* renamed from: c */
    private TextView f28602c;

    /* renamed from: d */
    private RedDotView f28603d;

    /* renamed from: e */
    private ImageView f28604e;

    /* renamed from: f */
    private TextView f28605f;

    /* renamed from: g */
    private SeriesType f28606g;

    /* renamed from: h */
    private int f28607h;

    /* renamed from: com.niming.weipa.ui.search.view.EmptyResultItemView$a */
    /* loaded from: classes2.dex */
    public interface AbstractC5340a {
        /* renamed from: a */
        void m6926a(SeriesType seriesType);
    }

    public EmptyResultItemView(Context context) {
        this(context, null);
    }

    public EmptyResultItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public EmptyResultItemView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f28601b = context;
        m6929a();
    }

    /* renamed from: a */
    private void m6929a() {
        LayoutInflater.from(this.f28601b).inflate(R.layout.view_item_empty_search_result, this);
        this.f28602c = (TextView) findViewById(R.id.tv_content);
        this.f28603d = (RedDotView) findViewById(R.id.tv_index);
        this.f28604e = (ImageView) findViewById(R.id.iv_tag);
        this.f28605f = (TextView) findViewById(R.id.tv_tag);
        setOnClickListener(new View.OnClickListener() { // from class: com.niming.weipa.ui.search.view.EmptyResultItemView.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (EmptyResultItemView.this.f28600a != null) {
                    EmptyResultItemView.this.f28600a.m6926a(EmptyResultItemView.this.f28606g);
                }
            }
        });
    }

    public void setPosition(int i) {
        this.f28607h = i;
    }

    public void setData(SeriesType seriesType) {
        this.f28606g = seriesType;
        m6927b();
    }

    /* renamed from: b */
    private void m6927b() {
        this.f28602c.setText(this.f28606g.getKeysTitle());
        RedDotView redDotView = this.f28603d;
        redDotView.setText((this.f28607h + 1) + "");
        int i = this.f28607h;
        if (i == 0) {
            this.f28603d.setBackgroundColor(Color.rgb(255, 0, 48));
            this.f28603d.setStrokeColor(Color.argb(0, 255, 255, 255));
            this.f28603d.setStrokeWidth(0);
            this.f28603d.setTextColor(Color.rgb(255, 255, 255));
        } else if (i == 1) {
            this.f28603d.setBackgroundColor(Color.rgb(255, 205, 10));
            this.f28603d.setStrokeColor(Color.argb(0, 255, 255, 255));
            this.f28603d.setStrokeWidth(0);
            this.f28603d.setTextColor(Color.rgb(255, 255, 255));
        } else if (i == 2) {
            this.f28603d.setBackgroundColor(Color.rgb(73, 114, 255));
            this.f28603d.setStrokeColor(Color.argb(0, 255, 255, 255));
            this.f28603d.setStrokeWidth(0);
            this.f28603d.setTextColor(Color.rgb(255, 255, 255));
        } else {
            this.f28603d.setBackgroundColor(Color.rgb(255, 255, 255));
            this.f28603d.setStrokeColor(Color.rgb(73, 114, 255));
            this.f28603d.setStrokeWidth(1);
            this.f28603d.setTextColor(Color.rgb(73, 114, 255));
        }
    }

    public void setEmptyResultItemViewListener(AbstractC5340a aVar) {
        this.f28600a = aVar;
    }
}
