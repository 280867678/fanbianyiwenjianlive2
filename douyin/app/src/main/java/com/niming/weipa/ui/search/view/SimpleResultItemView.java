package com.niming.weipa.ui.search.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.niming.weipa.model.HotWord;
import com.wechat.zeroone_twenty_five_0125.R;

/* loaded from: classes2.dex */
public class SimpleResultItemView extends RelativeLayout {
    private Context o0;
    private TextView p0;
    private HotWord q0;
    b r0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            SimpleResultItemView simpleResultItemView = SimpleResultItemView.this;
            b bVar = simpleResultItemView.r0;
            if (bVar != null) {
                bVar.a(simpleResultItemView.q0);
            }
        }
    }

    /* loaded from: classes2.dex */
    public interface b {
        void a(HotWord hotWord);
    }

    public SimpleResultItemView(Context context) {
        this(context, null);
    }

    private void b() {
        this.p0.setText(this.q0.getTitle());
    }

    public void setData(HotWord hotWord) {
        this.q0 = hotWord;
        b();
    }

    public void setSimpleResultItemViewListener(b bVar) {
        this.r0 = bVar;
    }

    public SimpleResultItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void a() {
        LayoutInflater.from(this.o0).inflate(R.layout.view_item_simple_search_result, this);
        this.p0 = (TextView) findViewById(R.id.tv_content);
        setOnClickListener(new a());
    }

    public SimpleResultItemView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.o0 = context;
        a();
    }
}
