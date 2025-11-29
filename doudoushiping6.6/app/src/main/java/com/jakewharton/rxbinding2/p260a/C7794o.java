package com.jakewharton.rxbinding2.p260a;

import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0213ak;
import android.support.annotation.AbstractC0236j;
import android.view.DragEvent;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import com.jakewharton.rxbinding2.AbstractC7743a;
import com.jakewharton.rxbinding2.internal.C7948a;
import com.jakewharton.rxbinding2.internal.C7951c;
import io.reactivex.AbstractC18590z;
import io.reactivex.p468c.AbstractC17773g;
import io.reactivex.p468c.AbstractC17784r;
import java.util.concurrent.Callable;

/* renamed from: com.jakewharton.rxbinding2.a.o */
/* loaded from: classes4.dex */
public final class C7794o {
    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: a */
    public static AbstractC18590z<Object> m43921a(@AbstractC0208af View view) {
        C7951c.m43715a(view, "view == null");
        return new C7807u(view, true);
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: b */
    public static AbstractC18590z<AbstractC7804s> m43917b(@AbstractC0208af View view) {
        C7951c.m43715a(view, "view == null");
        return new C7805t(view);
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: c */
    public static AbstractC18590z<Object> m43914c(@AbstractC0208af View view) {
        C7951c.m43715a(view, "view == null");
        return new C7807u(view, false);
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: d */
    public static AbstractC18590z<Object> m43912d(@AbstractC0208af View view) {
        C7951c.m43715a(view, "view == null");
        return new C7809v(view);
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: e */
    public static AbstractC18590z<DragEvent> m43910e(@AbstractC0208af View view) {
        C7951c.m43715a(view, "view == null");
        return new C7811w(view, C7948a.f25980b);
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: a */
    public static AbstractC18590z<DragEvent> m43919a(@AbstractC0208af View view, @AbstractC0208af AbstractC17784r<? super DragEvent> rVar) {
        C7951c.m43715a(view, "view == null");
        C7951c.m43715a(rVar, "handled == null");
        return new C7811w(view, rVar);
    }

    @AbstractC0213ak(m72229a = 16)
    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: f */
    public static AbstractC18590z<Object> m43909f(@AbstractC0208af View view) {
        C7951c.m43715a(view, "view == null");
        return new C7766am(view);
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: g */
    public static AbstractC7743a<Boolean> m43908g(@AbstractC0208af View view) {
        C7951c.m43715a(view, "view == null");
        return new C7813x(view);
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: h */
    public static AbstractC18590z<Object> m43907h(@AbstractC0208af View view) {
        C7951c.m43715a(view, "view == null");
        return new C7768an(view);
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: i */
    public static AbstractC18590z<MotionEvent> m43906i(@AbstractC0208af View view) {
        C7951c.m43715a(view, "view == null");
        return new C7748ac(view, C7948a.f25980b);
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: b */
    public static AbstractC18590z<MotionEvent> m43916b(@AbstractC0208af View view, @AbstractC0208af AbstractC17784r<? super MotionEvent> rVar) {
        C7951c.m43715a(view, "view == null");
        C7951c.m43715a(rVar, "handled == null");
        return new C7748ac(view, rVar);
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: j */
    public static AbstractC18590z<Object> m43905j(@AbstractC0208af View view) {
        C7951c.m43715a(view, "view == null");
        return new C7755ag(view);
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: k */
    public static AbstractC18590z<AbstractC7752ae> m43904k(@AbstractC0208af View view) {
        C7951c.m43715a(view, "view == null");
        return new C7753af(view);
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: l */
    public static AbstractC18590z<Object> m43903l(@AbstractC0208af View view) {
        C7951c.m43715a(view, "view == null");
        return new C7757ah(view, C7948a.f25979a);
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: a */
    public static AbstractC18590z<Object> m43918a(@AbstractC0208af View view, @AbstractC0208af Callable<Boolean> callable) {
        C7951c.m43715a(view, "view == null");
        C7951c.m43715a(callable, "handled == null");
        return new C7757ah(view, callable);
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: b */
    public static AbstractC18590z<Object> m43915b(@AbstractC0208af View view, @AbstractC0208af Callable<Boolean> callable) {
        C7951c.m43715a(view, "view == null");
        C7951c.m43715a(callable, "proceedDrawingPass == null");
        return new C7770ao(view, callable);
    }

    @AbstractC0213ak(m72229a = 23)
    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: m */
    public static AbstractC18590z<AbstractC7759ai> m43902m(@AbstractC0208af View view) {
        C7951c.m43715a(view, "view == null");
        return new C7760aj(view);
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: n */
    public static AbstractC18590z<Integer> m43901n(@AbstractC0208af View view) {
        C7951c.m43715a(view, "view == null");
        return new C7762ak(view);
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: o */
    public static AbstractC18590z<MotionEvent> m43900o(@AbstractC0208af View view) {
        C7951c.m43715a(view, "view == null");
        return new C7764al(view, C7948a.f25980b);
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: c */
    public static AbstractC18590z<MotionEvent> m43913c(@AbstractC0208af View view, @AbstractC0208af AbstractC17784r<? super MotionEvent> rVar) {
        C7951c.m43715a(view, "view == null");
        C7951c.m43715a(rVar, "handled == null");
        return new C7764al(view, rVar);
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: p */
    public static AbstractC18590z<KeyEvent> m43899p(@AbstractC0208af View view) {
        C7951c.m43715a(view, "view == null");
        return new C7750ad(view, C7948a.f25980b);
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: d */
    public static AbstractC18590z<KeyEvent> m43911d(@AbstractC0208af View view, @AbstractC0208af AbstractC17784r<? super KeyEvent> rVar) {
        C7951c.m43715a(view, "view == null");
        C7951c.m43715a(rVar, "handled == null");
        return new C7750ad(view, rVar);
    }

    @AbstractC0208af
    @AbstractC0236j
    @Deprecated
    /* renamed from: q */
    public static AbstractC17773g<? super Boolean> m43898q(@AbstractC0208af final View view) {
        C7951c.m43715a(view, "view == null");
        return new AbstractC17773g<Boolean>() { // from class: com.jakewharton.rxbinding2.a.o.1
            /* renamed from: a */
            public void accept(Boolean bool) {
                view.setActivated(bool.booleanValue());
            }
        };
    }

    @AbstractC0208af
    @AbstractC0236j
    @Deprecated
    /* renamed from: r */
    public static AbstractC17773g<? super Boolean> m43897r(@AbstractC0208af final View view) {
        C7951c.m43715a(view, "view == null");
        return new AbstractC17773g<Boolean>() { // from class: com.jakewharton.rxbinding2.a.o.2
            /* renamed from: a */
            public void accept(Boolean bool) {
                view.setClickable(bool.booleanValue());
            }
        };
    }

    @AbstractC0208af
    @AbstractC0236j
    @Deprecated
    /* renamed from: s */
    public static AbstractC17773g<? super Boolean> m43896s(@AbstractC0208af final View view) {
        C7951c.m43715a(view, "view == null");
        return new AbstractC17773g<Boolean>() { // from class: com.jakewharton.rxbinding2.a.o.3
            /* renamed from: a */
            public void accept(Boolean bool) {
                view.setEnabled(bool.booleanValue());
            }
        };
    }

    @AbstractC0208af
    @AbstractC0236j
    @Deprecated
    /* renamed from: t */
    public static AbstractC17773g<? super Boolean> m43895t(@AbstractC0208af final View view) {
        C7951c.m43715a(view, "view == null");
        return new AbstractC17773g<Boolean>() { // from class: com.jakewharton.rxbinding2.a.o.4
            /* renamed from: a */
            public void accept(Boolean bool) {
                view.setPressed(bool.booleanValue());
            }
        };
    }

    @AbstractC0208af
    @AbstractC0236j
    @Deprecated
    /* renamed from: u */
    public static AbstractC17773g<? super Boolean> m43894u(@AbstractC0208af final View view) {
        C7951c.m43715a(view, "view == null");
        return new AbstractC17773g<Boolean>() { // from class: com.jakewharton.rxbinding2.a.o.5
            /* renamed from: a */
            public void accept(Boolean bool) {
                view.setSelected(bool.booleanValue());
            }
        };
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: v */
    public static AbstractC17773g<? super Boolean> m43893v(@AbstractC0208af View view) {
        C7951c.m43715a(view, "view == null");
        return m43920a(view, 8);
    }

    @AbstractC0208af
    @AbstractC0236j
    /* renamed from: a */
    public static AbstractC17773g<? super Boolean> m43920a(@AbstractC0208af final View view, final int i) {
        C7951c.m43715a(view, "view == null");
        if (i == 0) {
            throw new IllegalArgumentException("Setting visibility to VISIBLE when false would have no effect.");
        } else if (i == 4 || i == 8) {
            return new AbstractC17773g<Boolean>() { // from class: com.jakewharton.rxbinding2.a.o.6
                /* renamed from: a */
                public void accept(Boolean bool) {
                    view.setVisibility(bool.booleanValue() ? 0 : i);
                }
            };
        } else {
            throw new IllegalArgumentException("Must set visibility to INVISIBLE or GONE when false.");
        }
    }

    private C7794o() {
        throw new AssertionError("No instances.");
    }
}
