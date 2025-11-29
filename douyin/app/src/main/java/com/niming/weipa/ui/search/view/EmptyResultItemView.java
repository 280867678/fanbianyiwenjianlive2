package com.niming.weipa.ui.search.view;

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
import com.wechat.zeroone_twenty_five_0125.R;

/* loaded from: classes2.dex */
public class EmptyResultItemView extends RelativeLayout {
    private Context o0;
    private TextView p0;
    private RedDotView q0;
    private ImageView r0;
    private TextView s0;
    private SeriesType t0;
    private int u0;
    b v0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            EmptyResultItemView emptyResultItemView = EmptyResultItemView.this;
            b bVar = emptyResultItemView.v0;
            if (bVar != null) {
                bVar.a(emptyResultItemView.t0);
            }
        }
    }

    /* loaded from: classes2.dex */
    public interface b {
        void a(SeriesType seriesType);
    }

    public EmptyResultItemView(Context context) {
        this(context, null);
    }

    private void b() {
        this.p0.setText(this.t0.getKeysTitle());
        RedDotView redDotView = this.q0;
        redDotView.setText((this.u0 + 1) + "");
        int i = this.u0;
        if (i == 0) {
            this.q0.setBackgroundColor(Color.rgb(255, 0, 48));
            this.q0.setStrokeColor(Color.argb(0, 255, 255, 255));
            this.q0.setStrokeWidth(0);
            this.q0.setTextColor(Color.rgb(255, 255, 255));
        } else if (i == 1) {
            this.q0.setBackgroundColor(Color.rgb(255, 205, 10));
            this.q0.setStrokeColor(Color.argb(0, 255, 255, 255));
            this.q0.setStrokeWidth(0);
            this.q0.setTextColor(Color.rgb(255, 255, 255));
        } else if (i == 2) {
            this.q0.setBackgroundColor(Color.rgb(73, 114, 255));
            this.q0.setStrokeColor(Color.argb(0, 255, 255, 255));
            this.q0.setStrokeWidth(0);
            this.q0.setTextColor(Color.rgb(255, 255, 255));
        } else {
            this.q0.setBackgroundColor(Color.rgb(255, 255, 255));
            this.q0.setStrokeColor(Color.rgb(73, 114, 255));
            this.q0.setStrokeWidth(1);
            this.q0.setTextColor(Color.rgb(73, 114, 255));
        }
    }

    public void setData(SeriesType seriesType) {
        this.t0 = seriesType;
        b();
    }

    public void setEmptyResultItemViewListener(b bVar) {
        this.v0 = bVar;
    }

    public void setPosition(int i) {
        this.u0 = i;
    }

    public EmptyResultItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void a() {
        LayoutInflater.from(this.o0).inflate(R.layout.view_item_empty_search_result, this);
        this.p0 = (TextView) findViewById(R.id.tv_content);
        this.q0 = (RedDotView) findViewById(R.id.tv_index);
        this.r0 = (ImageView) findViewById(R.id.iv_tag);
        this.s0 = (TextView) findViewById(R.id.tv_tag);
        setOnClickListener(new a());
    }

    public EmptyResultItemView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.o0 = context;
        a();
    }
}
