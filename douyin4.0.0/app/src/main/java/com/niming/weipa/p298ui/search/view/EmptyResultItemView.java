package com.niming.weipa.p298ui.search.view;

import android.content.Context;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.niming.framework.widget.RedDotView;
import com.niming.weipa.model.SeriesType;
import com.wechat.gogogo_0423.R;

/* renamed from: com.niming.weipa.ui.search.view.EmptyResultItemView */
/* loaded from: classes2.dex */
public class EmptyResultItemView extends RelativeLayout {

    /* renamed from: a */
    AbstractC6346a f32037a;

    /* renamed from: b */
    private Context f32038b;

    /* renamed from: c */
    private TextView f32039c;

    /* renamed from: d */
    private RedDotView f32040d;

    /* renamed from: e */
    private ImageView f32041e;

    /* renamed from: f */
    private TextView f32042f;

    /* renamed from: g */
    private SeriesType f32043g;

    /* renamed from: h */
    private int f32044h;

    /* renamed from: com.niming.weipa.ui.search.view.EmptyResultItemView$a */
    /* loaded from: classes2.dex */
    public interface AbstractC6346a {
        /* renamed from: a */
        void m7214a(SeriesType seriesType);
    }

    public EmptyResultItemView(Context context) {
        this(context, null);
    }

    public EmptyResultItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public EmptyResultItemView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f32038b = context;
        m7217a();
    }

    /* renamed from: a */
    private void m7217a() {
        LayoutInflater.from(this.f32038b).inflate(R.layout.view_item_empty_search_result, this);
        this.f32039c = (TextView) findViewById(R.id.tv_content);
        this.f32040d = (RedDotView) findViewById(R.id.tv_index);
        this.f32041e = (ImageView) findViewById(R.id.iv_tag);
        this.f32042f = (TextView) findViewById(R.id.tv_tag);
        setOnClickListener(new View.OnClickListener() { // from class: com.niming.weipa.ui.search.view.EmptyResultItemView.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (EmptyResultItemView.this.f32037a != null) {
                    EmptyResultItemView.this.f32037a.m7214a(EmptyResultItemView.this.f32043g);
                }
            }
        });
    }

    public void setPosition(int i) {
        this.f32044h = i;
    }

    public void setData(SeriesType seriesType) {
        this.f32043g = seriesType;
        m7215b();
    }

    /* renamed from: b */
    private void m7215b() {
        this.f32039c.setText(this.f32043g.getKeysTitle());
        RedDotView redDotView = this.f32040d;
        redDotView.setText((this.f32044h + 1) + "");
        int i = this.f32044h;
        if (i == 0) {
            this.f32040d.setBackgroundColor(Color.rgb(255, 0, 48));
            this.f32040d.setStrokeColor(Color.argb(0, 255, 255, 255));
            this.f32040d.setStrokeWidth(0);
            this.f32040d.setTextColor(Color.rgb(255, 255, 255));
        } else if (i == 1) {
            this.f32040d.setBackgroundColor(Color.rgb(255, 205, 10));
            this.f32040d.setStrokeColor(Color.argb(0, 255, 255, 255));
            this.f32040d.setStrokeWidth(0);
            this.f32040d.setTextColor(Color.rgb(255, 255, 255));
        } else if (i == 2) {
            this.f32040d.setBackgroundColor(Color.rgb(73, 114, 255));
            this.f32040d.setStrokeColor(Color.argb(0, 255, 255, 255));
            this.f32040d.setStrokeWidth(0);
            this.f32040d.setTextColor(Color.rgb(255, 255, 255));
        } else {
            this.f32040d.setBackgroundColor(Color.rgb(255, 255, 255));
            this.f32040d.setStrokeColor(Color.rgb(73, 114, 255));
            this.f32040d.setStrokeWidth(1);
            this.f32040d.setTextColor(Color.rgb(73, 114, 255));
        }
    }

    public void setEmptyResultItemViewListener(AbstractC6346a aVar) {
        this.f32037a = aVar;
    }
}
