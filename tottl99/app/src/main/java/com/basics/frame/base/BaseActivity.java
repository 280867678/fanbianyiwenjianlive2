package com.basics.frame.base;

import android.view.View;
import android.widget.TextView;
import com.blankj.utilcode.util.C3372n;
import com.gyf.immersionbar.C5062h;
import com.trello.rxlifecycle2.components.support.RxAppCompatActivity;
import p063c.p089d.p090a.C1418c;
import p063c.p089d.p090a.C1420e;
import p063c.p089d.p090a.p093l.C1463x;

/* loaded from: classes.dex */
public class BaseActivity extends RxAppCompatActivity {
    /* renamed from: D0 */
    public /* synthetic */ void mo12189E0(View view) {
        finish();
    }

    /* renamed from: A0 */
    public TextView mo12186A0() {
        return (TextView) findViewById(C1420e.f6633l);
    }

    /* renamed from: B0 */
    public void mo12187B0(View view) {
        try {
            C5062h.m22686q0(this).mo18449j0(true).mo18451l0(view).mo18437O(C1418c.f6619b).mo18439Q(true).mo18432E();
        } catch (Exception e) {
            C3372n.m15478i(e.toString());
        }
    }

    /* renamed from: C0 */
    public void mo12188C0() {
        mo12187B0(findViewById(C1420e.f6629h));
    }

    /* renamed from: F0 */
    public void mo12190F0(String str) {
        TextView textView = (TextView) findViewById(C1420e.f6633l);
        if (textView != null) {
            textView.setText(str);
        }
    }

    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        C1463x.f6874a.mo6787d(this);
    }

    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        C1463x.f6874a.mo6788e(this);
    }

    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        View findViewById = findViewById(C1420e.f6622a);
        if (findViewById != null) {
            findViewById.setOnClickListener(new View.OnClickListener() { // from class: com.basics.frame.base.a
                {
                    BaseActivity.this = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    BaseActivity.this.mo12189E0(view);
                }
            });
        }
    }

    /* renamed from: z0 */
    public TextView mo12191z0() {
        return (TextView) findViewById(C1420e.f6632k);
    }
}
