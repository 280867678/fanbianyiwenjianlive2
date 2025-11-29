package p063c.p244l.p245a.p247f.p248a;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.blankj.utilcode.util.C3495u;
import p063c.p244l.p245a.C3177b;
import p063c.p244l.p245a.C3178c;
import p063c.p244l.p245a.C3179d;
import p063c.p244l.p245a.p247f.p248a.C3188d;

/* renamed from: c.l.a.f.a.d */
/* loaded from: classes.dex */
public class C3188d extends PopupWindow {

    /* renamed from: a */
    private View f13234a;

    /* renamed from: b */
    private AbstractC3189a f13235b;

    /* renamed from: c.l.a.f.a.d$a */
    /* loaded from: classes.dex */
    public interface AbstractC3189a {
        /* renamed from: a */
        void mo5776a(int i);

        /* renamed from: b */
        void mo5775b();

        /* renamed from: c */
        void mo5774c();
    }

    public C3188d(Context context, int i, final int i2, final AbstractC3189a abstractC3189a) {
        this.f13234a = ((LayoutInflater) context.getSystemService("layout_inflater")).inflate(C3178c.f13213a, (ViewGroup) null);
        int m15130b = C3495u.m15130b();
        setContentView(this.f13234a);
        setWidth(m15130b / 4);
        setHeight(-2);
        setFocusable(false);
        setOutsideTouchable(true);
        setTouchable(true);
        update();
        setBackgroundDrawable(new ColorDrawable(0));
        setAnimationStyle(16973826);
        this.f13235b = abstractC3189a;
        TextView textView = (TextView) this.f13234a.findViewById(C3177b.f13209n);
        TextView textView2 = (TextView) this.f13234a.findViewById(C3177b.f13203h);
        TextView textView3 = (TextView) this.f13234a.findViewById(C3177b.f13204i);
        if (i2 == 0 || i2 == 1 || i2 == 2) {
            textView2.setVisibility(0);
        } else {
            textView2.setVisibility(8);
        }
        textView.setText(i == 1 ? C3179d.f13216a : C3179d.f13217b);
        if (i2 != 0) {
            textView.setVisibility(0);
        } else {
            textView3.setVisibility(0);
        }
        textView.setOnClickListener(new View.OnClickListener() { // from class: c.l.a.f.a.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C3188d.AbstractC3189a.this.mo5776a(i2);
            }
        });
        textView2.setOnClickListener(new View.OnClickListener() { // from class: c.l.a.f.a.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C3188d.AbstractC3189a.this.mo5775b();
            }
        });
        textView3.setOnClickListener(new View.OnClickListener() { // from class: c.l.a.f.a.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                C3188d.AbstractC3189a.this.mo5774c();
            }
        });
    }
}
