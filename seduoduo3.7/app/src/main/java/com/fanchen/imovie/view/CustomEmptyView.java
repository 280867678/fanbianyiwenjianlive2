package com.fanchen.imovie.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.aiyouni.sdd67.R;

/* loaded from: classes.dex */
public class CustomEmptyView extends FrameLayout {

    /* renamed from: a */
    public ImageView f12891a;

    /* renamed from: b */
    public TextView f12892b;

    /* renamed from: c */
    public int f12893c;

    public CustomEmptyView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f12893c = 1;
        m31499a();
    }

    public void setEmptyImage(int i) {
        this.f12891a.setImageResource(i);
    }

    public void setEmptyText(String str) {
        this.f12892b.setText(str);
    }

    public void setEmptyType(int i) {
        if (this.f12893c != 2 || i != 1) {
            this.f12893c = i;
            int i2 = this.f12893c;
            if (1 != i2) {
                if (2 == i2) {
                    this.f12891a.setImageResource(R.drawable.ic_load_error);
                    this.f12892b.setText(R.string.load_hit_error);
                    setVisibility(0);
                    return;
                }
                setVisibility(8);
            }
        }
    }

    @Override // android.view.View
    public void setOnClickListener(final View.OnClickListener onClickListener) {
        super.setOnClickListener(new View.OnClickListener() { // from class: com.fanchen.imovie.view.CustomEmptyView.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                View.OnClickListener onClickListener2;
                if ((CustomEmptyView.this.f12893c == 2 || CustomEmptyView.this.f12893c == 1) && (onClickListener2 = onClickListener) != null) {
                    onClickListener2.onClick(view);
                }
            }
        });
    }

    /* renamed from: a */
    public void m31499a() {
        View inflate = LayoutInflater.from(getContext()).inflate(R.layout.view_custom_empty, this);
        this.f12891a = (ImageView) inflate.findViewById(R.id.empty_img);
        this.f12892b = (TextView) inflate.findViewById(R.id.empty_text);
        setVisibility(8);
    }

    public CustomEmptyView(Context context) {
        this(context, null);
    }

    public CustomEmptyView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }
}
