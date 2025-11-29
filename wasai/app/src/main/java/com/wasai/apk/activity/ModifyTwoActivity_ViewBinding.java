package com.wasai.apk.activity;

import android.view.View;
import android.widget.EditText;
import butterknife.Unbinder;
import butterknife.p053a.DebouncingOnClickListener;
import butterknife.p053a.Utils;
import com.wasai.apk.R;
import com.wasai.apk.activity.ModifyTwoActivity;

/* loaded from: classes2.dex */
public class ModifyTwoActivity_ViewBinding<T extends ModifyTwoActivity> implements Unbinder {

    /* renamed from: b */
    protected T f20635b;

    /* renamed from: c */
    private View f20636c;

    public ModifyTwoActivity_ViewBinding(final T t, View view) {
        this.f20635b = t;
        t.mInputEt = (EditText) Utils.m21577a(view, R.id.input_et, "field 'mInputEt'", EditText.class);
        View a = Utils.m21578a(view, R.id.finish_tv, "method 'onClick'");
        this.f20636c = a;
        a.setOnClickListener(new DebouncingOnClickListener() { // from class: com.wasai.apk.activity.ModifyTwoActivity_ViewBinding.1
            @Override // butterknife.p053a.DebouncingOnClickListener
            /* renamed from: a */
            public void mo4073a(View view2) {
                t.onClick(view2);
            }
        });
    }

    @Override // butterknife.Unbinder
    /* renamed from: a */
    public void mo4074a() {
        T t = this.f20635b;
        if (t != null) {
            t.mInputEt = null;
            this.f20636c.setOnClickListener(null);
            this.f20636c = null;
            this.f20635b = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
