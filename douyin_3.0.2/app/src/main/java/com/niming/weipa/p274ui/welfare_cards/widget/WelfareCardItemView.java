package com.niming.weipa.p274ui.welfare_cards.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import com.lili.dwalulu.R;
import com.niming.weipa.C4800R;
import com.niming.weipa.model.WelfareCard;

/* renamed from: com.niming.weipa.ui.welfare_cards.widget.WelfareCardItemView */
/* loaded from: classes2.dex */
public class WelfareCardItemView extends RelativeLayout implements View.OnClickListener {

    /* renamed from: a */
    public static final int f28978a = 1;

    /* renamed from: b */
    public static final int f28979b = 2;

    /* renamed from: c */
    public static final int f28980c = 3;

    /* renamed from: d */
    TextView f28981d;

    /* renamed from: e */
    TextView f28982e;

    /* renamed from: f */
    TextView f28983f;

    /* renamed from: g */
    TextView f28984g;

    /* renamed from: h */
    ConstraintLayout f28985h;

    /* renamed from: i */
    AbstractC5463a f28986i;

    /* renamed from: j */
    private Context f28987j;

    /* renamed from: k */
    private int f28988k;

    /* renamed from: l */
    private WelfareCard f28989l;

    /* renamed from: com.niming.weipa.ui.welfare_cards.widget.WelfareCardItemView$a */
    /* loaded from: classes2.dex */
    public interface AbstractC5463a {
        /* renamed from: a */
        void m6595a(int i, WelfareCard welfareCard);
    }

    public WelfareCardItemView(Context context) {
        this(context, null);
    }

    public WelfareCardItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public WelfareCardItemView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f28987j = context;
        m6597a(context, attributeSet);
        m6598a();
    }

    public void setCardType(int i) {
        this.f28988k = i;
    }

    /* renamed from: a */
    private void m6597a(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C4800R.styleable.WelfareCardItemView);
        this.f28988k = obtainStyledAttributes.getInt(0, 1);
        obtainStyledAttributes.recycle();
    }

    /* renamed from: a */
    private void m6598a() {
        LayoutInflater.from(this.f28987j).inflate(R.layout.view_item_welfare_card, this);
        this.f28985h = (ConstraintLayout) findViewById(R.id.cl_root);
        this.f28981d = (TextView) findViewById(R.id.tv_zhe_value);
        this.f28982e = (TextView) findViewById(R.id.tv_title);
        this.f28983f = (TextView) findViewById(R.id.tv_desc);
        this.f28984g = (TextView) findViewById(R.id.tv_use);
        this.f28984g.setOnClickListener(this);
    }

    public void setData(WelfareCard welfareCard) {
        this.f28989l = welfareCard;
        m6596b();
    }

    /* renamed from: b */
    private void m6596b() {
        switch (this.f28988k) {
            case 1:
                this.f28985h.setBackground(ContextCompat.m35941a(this.f28987j, (int) R.drawable.icon_welfare_bg));
                this.f28984g.setText("去推广");
                this.f28984g.setVisibility(0);
                this.f28983f.setText(this.f28989l.getRemark());
                break;
            case 2:
                this.f28985h.setBackground(ContextCompat.m35941a(this.f28987j, (int) R.drawable.icon_welfare_bg));
                this.f28984g.setText("去使用");
                this.f28984g.setVisibility(0);
                this.f28983f.setText(String.format("有效期至%1$s", this.f28989l.getExpire()));
                break;
            case 3:
                if (this.f28989l.getStatus() == 2) {
                    this.f28985h.setBackground(ContextCompat.m35941a(this.f28987j, (int) R.drawable.icon_welfare_bg_had_used));
                    this.f28984g.setVisibility(8);
                } else {
                    this.f28985h.setBackground(ContextCompat.m35941a(this.f28987j, (int) R.drawable.icon_welfare_bg_expiration));
                    this.f28984g.setVisibility(8);
                }
                this.f28983f.setText(String.format("有效期至%1$s", this.f28989l.getExpire()));
                break;
        }
        this.f28981d.setText(this.f28989l.getDiscount());
        this.f28982e.setText(this.f28989l.getTitle());
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        AbstractC5463a aVar;
        if (view.getId() == R.id.tv_use && (aVar = this.f28986i) != null) {
            aVar.m6595a(this.f28988k, this.f28989l);
        }
    }

    public void setWelfareCardItemViewListener(AbstractC5463a aVar) {
        this.f28986i = aVar;
    }
}
