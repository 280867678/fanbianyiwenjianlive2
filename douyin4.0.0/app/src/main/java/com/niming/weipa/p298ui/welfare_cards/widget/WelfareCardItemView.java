package com.niming.weipa.p298ui.welfare_cards.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import com.niming.weipa.C5205R;
import com.niming.weipa.model.WelfareCard;
import com.wechat.gogogo_0423.R;

/* renamed from: com.niming.weipa.ui.welfare_cards.widget.WelfareCardItemView */
/* loaded from: classes2.dex */
public class WelfareCardItemView extends RelativeLayout implements View.OnClickListener {

    /* renamed from: a */
    public static final int f32465a = 1;

    /* renamed from: b */
    public static final int f32466b = 2;

    /* renamed from: c */
    public static final int f32467c = 3;

    /* renamed from: d */
    TextView f32468d;

    /* renamed from: e */
    TextView f32469e;

    /* renamed from: f */
    TextView f32470f;

    /* renamed from: g */
    TextView f32471g;

    /* renamed from: h */
    ConstraintLayout f32472h;

    /* renamed from: i */
    AbstractC6500a f32473i;

    /* renamed from: j */
    private Context f32474j;

    /* renamed from: k */
    private int f32475k;

    /* renamed from: l */
    private WelfareCard f32476l;

    /* renamed from: com.niming.weipa.ui.welfare_cards.widget.WelfareCardItemView$a */
    /* loaded from: classes2.dex */
    public interface AbstractC6500a {
        /* renamed from: a */
        void m6770a(int i, WelfareCard welfareCard);
    }

    public WelfareCardItemView(Context context) {
        this(context, null);
    }

    public WelfareCardItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public WelfareCardItemView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f32474j = context;
        m6772a(context, attributeSet);
        m6773a();
    }

    public void setCardType(int i) {
        this.f32475k = i;
    }

    /* renamed from: a */
    private void m6772a(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C5205R.styleable.WelfareCardItemView);
        this.f32475k = obtainStyledAttributes.getInt(0, 1);
        obtainStyledAttributes.recycle();
    }

    /* renamed from: a */
    private void m6773a() {
        LayoutInflater.from(this.f32474j).inflate(R.layout.view_item_welfare_card, this);
        this.f32472h = (ConstraintLayout) findViewById(R.id.cl_root);
        this.f32468d = (TextView) findViewById(R.id.tv_zhe_value);
        this.f32469e = (TextView) findViewById(R.id.tv_title);
        this.f32470f = (TextView) findViewById(R.id.tv_desc);
        this.f32471g = (TextView) findViewById(R.id.tv_use);
        this.f32471g.setOnClickListener(this);
    }

    public void setData(WelfareCard welfareCard) {
        this.f32476l = welfareCard;
        m6771b();
    }

    /* renamed from: b */
    private void m6771b() {
        switch (this.f32475k) {
            case 1:
                this.f32472h.setBackground(ContextCompat.m39737a(this.f32474j, (int) R.drawable.icon_welfare_bg));
                this.f32471g.setText("去推广");
                this.f32471g.setVisibility(0);
                this.f32470f.setText(this.f32476l.getRemark());
                break;
            case 2:
                this.f32472h.setBackground(ContextCompat.m39737a(this.f32474j, (int) R.drawable.icon_welfare_bg));
                this.f32471g.setText("去使用");
                this.f32471g.setVisibility(0);
                this.f32470f.setText(String.format("有效期至%1$s", this.f32476l.getExpire()));
                break;
            case 3:
                if (this.f32476l.getStatus() == 2) {
                    this.f32472h.setBackground(ContextCompat.m39737a(this.f32474j, (int) R.drawable.icon_welfare_bg_had_used));
                    this.f32471g.setVisibility(8);
                } else {
                    this.f32472h.setBackground(ContextCompat.m39737a(this.f32474j, (int) R.drawable.icon_welfare_bg_expiration));
                    this.f32471g.setVisibility(8);
                }
                this.f32470f.setText(String.format("有效期至%1$s", this.f32476l.getExpire()));
                break;
        }
        this.f32468d.setText(this.f32476l.getDiscount());
        this.f32469e.setText(this.f32476l.getTitle());
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        AbstractC6500a aVar;
        if (view.getId() == R.id.tv_use && (aVar = this.f32473i) != null) {
            aVar.m6770a(this.f32475k, this.f32476l);
        }
    }

    public void setWelfareCardItemViewListener(AbstractC6500a aVar) {
        this.f32473i = aVar;
    }
}
