package com.yanzhenjie.recyclerview;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.support.p019v4.view.ViewCompat;
import android.support.p019v4.widget.TextViewCompat;
import android.support.p022v7.widget.RecyclerView;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.List;

/* loaded from: classes5.dex */
public class SwipeMenuView extends LinearLayout implements View.OnClickListener {

    /* renamed from: a */
    private RecyclerView.ViewHolder f54889a;

    /* renamed from: b */
    private AbstractC17291h f54890b;

    public SwipeMenuView(Context context) {
        this(context, null);
    }

    public SwipeMenuView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SwipeMenuView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        setGravity(16);
    }

    /* renamed from: a */
    public void m19000a(RecyclerView.ViewHolder viewHolder, C17293j jVar, AbstractC17285c cVar, int i, AbstractC17291h hVar) {
        removeAllViews();
        this.f54889a = viewHolder;
        this.f54890b = hVar;
        List<C17297m> b = jVar.m18917b();
        for (int i2 = 0; i2 < b.size(); i2++) {
            C17297m mVar = b.get(i2);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(mVar.m18892h(), mVar.m18890i());
            layoutParams.weight = mVar.m18888j();
            LinearLayout linearLayout = new LinearLayout(getContext());
            linearLayout.setId(i2);
            linearLayout.setGravity(17);
            linearLayout.setOrientation(1);
            linearLayout.setLayoutParams(layoutParams);
            ViewCompat.setBackground(linearLayout, mVar.m18910a());
            linearLayout.setOnClickListener(this);
            addView(linearLayout);
            linearLayout.setTag(new C17295k(cVar, i, i2));
            if (mVar.m18905b() != null) {
                linearLayout.addView(m18999a(mVar));
            }
            if (!TextUtils.isEmpty(mVar.m18902c())) {
                linearLayout.addView(m18998b(mVar));
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        AbstractC17291h hVar = this.f54890b;
        if (hVar != null) {
            hVar.onItemClick((C17295k) view.getTag(), this.f54889a.getAdapterPosition());
        }
    }

    /* renamed from: a */
    private ImageView m18999a(C17297m mVar) {
        ImageView imageView = new ImageView(getContext());
        imageView.setImageDrawable(mVar.m18905b());
        return imageView;
    }

    /* renamed from: b */
    private TextView m18998b(C17297m mVar) {
        TextView textView = new TextView(getContext());
        textView.setText(mVar.m18902c());
        textView.setGravity(17);
        int e = mVar.m18898e();
        if (e > 0) {
            textView.setTextSize(2, e);
        }
        ColorStateList d = mVar.m18900d();
        if (d != null) {
            textView.setTextColor(d);
        }
        int f = mVar.m18896f();
        if (f != 0) {
            TextViewCompat.setTextAppearance(textView, f);
        }
        Typeface g = mVar.m18894g();
        if (g != null) {
            textView.setTypeface(g);
        }
        return textView;
    }
}
