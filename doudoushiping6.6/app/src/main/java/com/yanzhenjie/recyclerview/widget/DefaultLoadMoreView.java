package com.yanzhenjie.recyclerview.widget;

import android.content.Context;
import android.support.annotation.AbstractC0209ag;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.yanzhenjie.recyclerview.C17267R;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;

/* loaded from: classes5.dex */
public class DefaultLoadMoreView extends LinearLayout implements View.OnClickListener, SwipeRecyclerView.AbstractC17278f {

    /* renamed from: a */
    private ProgressBar f54999a;

    /* renamed from: b */
    private TextView f55000b;

    /* renamed from: c */
    private SwipeRecyclerView.AbstractC17277e f55001c;

    public DefaultLoadMoreView(Context context) {
        this(context, null);
    }

    public DefaultLoadMoreView(Context context, @AbstractC0209ag AttributeSet attributeSet) {
        super(context, attributeSet);
        setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        setGravity(17);
        setVisibility(8);
        double d = getResources().getDisplayMetrics().density * 60.0f;
        Double.isNaN(d);
        setMinimumHeight((int) (d + 0.5d));
        inflate(getContext(), C17267R.C17270layout.support_recycler_view_load_more, this);
        this.f54999a = (ProgressBar) findViewById(C17267R.C17269id.progress_bar);
        this.f55000b = (TextView) findViewById(C17267R.C17269id.tv_load_more_message);
        setOnClickListener(this);
    }

    @Override // com.yanzhenjie.recyclerview.SwipeRecyclerView.AbstractC17278f
    /* renamed from: a */
    public void mo18857a() {
        setVisibility(0);
        this.f54999a.setVisibility(0);
        this.f55000b.setVisibility(0);
        this.f55000b.setText(C17267R.string.support_recycler_load_more_message);
    }

    @Override // com.yanzhenjie.recyclerview.SwipeRecyclerView.AbstractC17278f
    /* renamed from: a */
    public void mo18854a(boolean z, boolean z2) {
        if (!z2) {
            setVisibility(0);
            if (z) {
                this.f54999a.setVisibility(8);
                this.f55000b.setVisibility(0);
                this.f55000b.setText(C17267R.string.support_recycler_data_empty);
                return;
            }
            this.f54999a.setVisibility(8);
            this.f55000b.setVisibility(0);
            this.f55000b.setText(C17267R.string.support_recycler_more_not);
            return;
        }
        setVisibility(4);
    }

    @Override // com.yanzhenjie.recyclerview.SwipeRecyclerView.AbstractC17278f
    /* renamed from: a */
    public void mo18855a(SwipeRecyclerView.AbstractC17277e eVar) {
        this.f55001c = eVar;
        setVisibility(0);
        this.f54999a.setVisibility(8);
        this.f55000b.setVisibility(0);
        this.f55000b.setText(C17267R.string.support_recycler_click_load_more);
    }

    @Override // com.yanzhenjie.recyclerview.SwipeRecyclerView.AbstractC17278f
    /* renamed from: a */
    public void mo18856a(int i, String str) {
        setVisibility(0);
        this.f54999a.setVisibility(8);
        this.f55000b.setVisibility(0);
        TextView textView = this.f55000b;
        if (TextUtils.isEmpty(str)) {
            str = getContext().getString(C17267R.string.support_recycler_load_error);
        }
        textView.setText(str);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        SwipeRecyclerView.AbstractC17277e eVar = this.f55001c;
        if (eVar != null) {
            eVar.m18971a();
        }
    }
}
