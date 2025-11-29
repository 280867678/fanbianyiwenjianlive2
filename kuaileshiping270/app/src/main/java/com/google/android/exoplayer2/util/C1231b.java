package com.google.android.exoplayer2.util;

import android.content.Context;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import java.lang.ref.WeakReference;

/* renamed from: com.google.android.exoplayer2.util.b */
/* loaded from: classes3.dex */
public final class C1231b {
    public View OooO00o;
    public final SparseArray<WeakReference<View>> OooO0O0;

    public C1231b() {
        this.OooO0O0 = new SparseArray<>();
    }

    public final View OooO00o() {
        return this.OooO00o;
    }

    public final <T extends View> T OooO0O0(int i) {
        WeakReference<View> weakReference = this.OooO0O0.get(i);
        View view = null;
        T t = weakReference != null ? (T) weakReference.get() : null;
        if (t != null) {
            return t;
        }
        View view2 = this.OooO00o;
        if (view2 != null) {
            view = view2.findViewById(i);
        }
        if (view != null) {
            this.OooO0O0.put(i, new WeakReference<>(view));
        }
        return (T) view;
    }

    public final void OooO0OO(View view) {
        this.OooO00o = view;
    }

    public final void OooO0Oo(int i, int i2) {
        View OooO0O0 = OooO0O0(i);
        if (OooO0O0 != null) {
            OooO0O0.setVisibility(i2);
        }
    }

    public final void OooO0o(int i, CharSequence charSequence) {
        C1907tw.OooO0o0(charSequence, "text");
        TextView textView = (TextView) OooO0O0(i);
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    public final void OooO0o0(int i, View.OnClickListener onClickListener) {
        C1907tw.OooO0o0(onClickListener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        View OooO0O0 = OooO0O0(i);
        if (OooO0O0 != null) {
            OooO0O0.setOnClickListener(onClickListener);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C1231b(Context context, int i) {
        this();
        C1907tw.OooO0o0(context, "context");
        this.OooO00o = LayoutInflater.from(context).inflate(i, (ViewGroup) null);
    }
}
