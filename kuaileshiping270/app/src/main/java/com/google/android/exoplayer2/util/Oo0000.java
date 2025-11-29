package com.google.android.exoplayer2.util;

import android.content.Context;
import android.content.DialogInterface;
import android.util.SparseArray;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;

/* loaded from: classes3.dex */
public final class Oo0000 {
    public C1231b OooO00o;
    public final DialogC1196a OooO0O0;
    public final Window OooO0OO;

    /* loaded from: classes3.dex */
    public static final class OooO00o {
        public DialogInterface.OnCancelListener OooO0O0;
        public DialogInterface.OnDismissListener OooO0OO;
        public DialogInterface.OnKeyListener OooO0Oo;
        public int OooO0o;
        public View OooO0o0;
        public int OooOO0O;
        public Context OooOOO;
        public int OooOOOO;
        public boolean OooO00o = true;
        public SparseArray<CharSequence> OooO0oO = new SparseArray<>();
        public SparseArray<Integer> OooO0oo = new SparseArray<>();
        public SparseArray<View.OnClickListener> OooO = new SparseArray<>();
        public int OooOO0 = -2;
        public int OooOO0o = 17;
        public int OooOOO0 = -2;

        public OooO00o(Context context, int i) {
            C1907tw.OooO0o0(context, "mContext");
            this.OooOOO = context;
            this.OooOOOO = i;
        }

        public final int OooO() {
            return this.OooOOOO;
        }

        public final void OooO00o(Oo0000 oo0000) {
            C1907tw.OooO0o0(oo0000, "mAlert");
            int i = this.OooO0o;
            C1231b bVar = i != 0 ? new C1231b(this.OooOOO, i) : null;
            if (this.OooO0o0 != null) {
                bVar = new C1231b();
                bVar.OooO0OO(this.OooO0o0);
            }
            if (bVar != null) {
                View OooO00o = bVar.OooO00o();
                if (OooO00o != null) {
                    oo0000.OooO00o().setContentView(OooO00o);
                }
                oo0000.OooO0oO(bVar);
                int size = this.OooO0oO.size();
                for (int i2 = 0; i2 < size; i2++) {
                    int keyAt = this.OooO0oO.keyAt(i2);
                    CharSequence valueAt = this.OooO0oO.valueAt(i2);
                    C1907tw.OooO0Oo(valueAt, "mTextArray.valueAt(i)");
                    oo0000.OooO0o(keyAt, valueAt);
                }
                int size2 = this.OooO0oo.size();
                for (int i3 = 0; i3 < size2; i3++) {
                    int keyAt2 = this.OooO0oO.keyAt(i3);
                    Integer valueAt2 = this.OooO0oo.valueAt(i3);
                    C1907tw.OooO0Oo(valueAt2, "mGoneArray.valueAt(i)");
                    oo0000.OooO0Oo(keyAt2, valueAt2.intValue());
                }
                int size3 = this.OooO.size();
                for (int i4 = 0; i4 < size3; i4++) {
                    int keyAt3 = this.OooO.keyAt(i4);
                    View.OnClickListener valueAt3 = this.OooO.valueAt(i4);
                    C1907tw.OooO0Oo(valueAt3, "mClickArray.valueAt(i)");
                    oo0000.OooO0o0(keyAt3, valueAt3);
                }
                Window OooO0OO = oo0000.OooO0OO();
                OooO0OO.setGravity(this.OooOO0o);
                int i5 = this.OooOO0O;
                if (i5 != 0) {
                    OooO0OO.setWindowAnimations(i5);
                }
                OooO0OO.addFlags(67109888);
                WindowManager.LayoutParams attributes = OooO0OO.getAttributes();
                attributes.width = this.OooOO0;
                attributes.height = this.OooOOO0;
                OooO0OO.setAttributes(attributes);
                return;
            }
            throw new IllegalArgumentException("请设置布局setContentView()");
        }

        public final boolean OooO0O0() {
            return this.OooO00o;
        }

        public final SparseArray<View.OnClickListener> OooO0OO() {
            return this.OooO;
        }

        public final Context OooO0Oo() {
            return this.OooOOO;
        }

        public final DialogInterface.OnDismissListener OooO0o() {
            return this.OooO0OO;
        }

        public final DialogInterface.OnCancelListener OooO0o0() {
            return this.OooO0O0;
        }

        public final DialogInterface.OnKeyListener OooO0oO() {
            return this.OooO0Oo;
        }

        public final SparseArray<CharSequence> OooO0oo() {
            return this.OooO0oO;
        }

        public final void OooOO0(int i) {
            this.OooOO0O = i;
        }

        public final void OooOO0O(boolean z) {
            this.OooO00o = z;
        }

        public final void OooOO0o(int i) {
            this.OooOO0o = i;
        }

        public final void OooOOO(int i) {
            this.OooO0o = i;
        }

        public final void OooOOO0(View view) {
            this.OooO0o0 = view;
        }

        public final void OooOOOO(int i) {
            this.OooOO0 = i;
        }
    }

    public Oo0000(DialogC1196a aVar, Window window) {
        C1907tw.OooO0o0(aVar, "dialog");
        C1907tw.OooO0o0(window, "window");
        this.OooO0O0 = aVar;
        this.OooO0OO = window;
    }

    public final DialogC1196a OooO00o() {
        return this.OooO0O0;
    }

    public final <T extends View> T OooO0O0(int i) {
        C1231b bVar = this.OooO00o;
        if (bVar != null) {
            return (T) bVar.OooO0O0(i);
        }
        return null;
    }

    public final Window OooO0OO() {
        return this.OooO0OO;
    }

    public final void OooO0Oo(int i, int i2) {
        C1231b bVar = this.OooO00o;
        if (bVar != null) {
            bVar.OooO0Oo(i, i2);
        }
    }

    public final void OooO0o(int i, CharSequence charSequence) {
        C1907tw.OooO0o0(charSequence, "text");
        C1231b bVar = this.OooO00o;
        if (bVar != null) {
            bVar.OooO0o(i, charSequence);
        }
    }

    public final void OooO0o0(int i, View.OnClickListener onClickListener) {
        C1907tw.OooO0o0(onClickListener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        C1231b bVar = this.OooO00o;
        if (bVar != null) {
            bVar.OooO0o0(i, onClickListener);
        }
    }

    public final void OooO0oO(C1231b bVar) {
        C1907tw.OooO0o0(bVar, "viewHelper");
        this.OooO00o = bVar;
    }
}
