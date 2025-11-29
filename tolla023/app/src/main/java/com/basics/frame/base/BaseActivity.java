package com.basics.frame.base;

import android.view.View;
import android.widget.TextView;
import com.blankj.utilcode.util.C3463n;
import com.gyf.immersionbar.C5160h;
import com.trello.rxlifecycle2.components.support.RxAppCompatActivity;
import p063c.p089d.p090a.C1445c;
import p063c.p089d.p090a.C1447e;
import p063c.p089d.p090a.p093l.C1498z;

/* loaded from: classes.dex */
public class BaseActivity extends RxAppCompatActivity {
    /* renamed from: N0 */
    public /* synthetic */ void m15549O0(View view) {
        finish();
    }

    /* renamed from: J0 */
    public TextView m15554J0() {
        return (TextView) findViewById(C1447e.f6629n);
    }

    /* renamed from: K0 */
    public TextView m15553K0() {
        return (TextView) findViewById(C1447e.f6630o);
    }

    /* renamed from: L0 */
    public void m15552L0(View view) {
        try {
            C5160h.m9301q0(this).m9315j0(true).m9311l0(view).m9345O(C1445c.f6612b).m9343Q(true).m9355E();
        } catch (Exception e) {
            C3463n.m15257i(e.toString());
        }
    }

    /* renamed from: M0 */
    public void m15551M0() {
        m15552L0(findViewById(C1447e.f6626k));
    }

    /* renamed from: P0 */
    public void m15548P0(String str) {
        TextView textView = (TextView) findViewById(C1447e.f6630o);
        if (textView != null) {
            textView.setText(str);
        }
    }

    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        C1498z.f6887a.m21617d(this);
    }

    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        C1498z.f6887a.m21616e(this);
    }

    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        View findViewById = findViewById(C1447e.f6616a);
        if (findViewById != null) {
            findViewById.setOnClickListener(new View.OnClickListener() { // from class: com.basics.frame.base.a
                {
                    BaseActivity.this = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    BaseActivity.this.m15549O0(view);
                }
            });
        }
    }
}
