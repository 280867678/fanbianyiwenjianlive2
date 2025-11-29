package com.one.cucumber.utils.p299b;

import android.view.View;
import com.one.cucumber.utils.C10630ak;

/* renamed from: com.one.cucumber.utils.b.b */
/* loaded from: classes4.dex */
public abstract class AbstractView$OnClickListenerC10675b implements View.OnClickListener {
    private final C10630ak timer;

    public abstract void onSafeClick(View view);

    public AbstractView$OnClickListenerC10675b(long j) {
        this.timer = new C10630ak(j);
    }

    public AbstractView$OnClickListenerC10675b() {
        this(500L);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (this.timer.m36599c()) {
            onSafeClick(view);
        }
    }
}
