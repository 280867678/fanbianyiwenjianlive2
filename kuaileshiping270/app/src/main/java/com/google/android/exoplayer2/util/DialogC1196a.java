package com.google.android.exoplayer2.util;

import android.app.Dialog;
import android.content.Context;
import android.view.View;
import android.view.Window;
import com.cxw.comment.R$style;
import com.google.android.exoplayer2.util.Oo0000;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;

/* renamed from: com.google.android.exoplayer2.util.a */
/* loaded from: classes3.dex */
public final class DialogC1196a extends Dialog {
    public final Oo0000 OooO0Oo;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DialogC1196a(Context context, int i) {
        super(context, i);
        Oo0000 oo0000;
        C1907tw.OooO0o0(context, "context");
        Window window = getWindow();
        if (window != null) {
            C1907tw.OooO0Oo(window, "it");
            oo0000 = new Oo0000(this, window);
        } else {
            oo0000 = null;
        }
        this.OooO0Oo = oo0000;
    }

    public final <T extends View> T OooO0O0(int i) {
        Oo0000 oo0000 = this.OooO0Oo;
        if (oo0000 != null) {
            return (T) oo0000.OooO0O0(i);
        }
        return null;
    }

    /* renamed from: com.google.android.exoplayer2.util.a$OooO00o */
    /* loaded from: classes3.dex */
    public static final class OooO00o {
        public final Oo0000.OooO00o OooO00o;

        public OooO00o(Context context, int i) {
            C1907tw.OooO0o0(context, "context");
            this.OooO00o = new Oo0000.OooO00o(context, i);
        }

        public final DialogC1196a OooO00o() {
            DialogC1196a aVar = new DialogC1196a(this.OooO00o.OooO0Oo(), this.OooO00o.OooO());
            Oo0000 oo0000 = aVar.OooO0Oo;
            if (oo0000 != null) {
                this.OooO00o.OooO00o(oo0000);
            }
            aVar.setCancelable(this.OooO00o.OooO0O0());
            if (this.OooO00o.OooO0O0()) {
                aVar.setCanceledOnTouchOutside(true);
            }
            aVar.setOnCancelListener(this.OooO00o.OooO0o0());
            aVar.setOnDismissListener(this.OooO00o.OooO0o());
            if (this.OooO00o.OooO0oO() != null) {
                aVar.setOnKeyListener(this.OooO00o.OooO0oO());
            }
            return aVar;
        }

        public final OooO00o OooO0O0(boolean z) {
            if (z) {
                this.OooO00o.OooOO0(R$style.dialog_from_bottom_anim);
            }
            this.OooO00o.OooOO0o(80);
            return this;
        }

        public final OooO00o OooO0OO() {
            this.OooO00o.OooOOOO(-1);
            return this;
        }

        public final OooO00o OooO0Oo(boolean z) {
            this.OooO00o.OooOO0O(z);
            return this;
        }

        public final OooO00o OooO0o(int i, View.OnClickListener onClickListener) {
            C1907tw.OooO0o0(onClickListener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
            this.OooO00o.OooO0OO().put(i, onClickListener);
            return this;
        }

        public final OooO00o OooO0o0(int i) {
            this.OooO00o.OooOOO0(null);
            this.OooO00o.OooOOO(i);
            return this;
        }

        public final OooO00o OooO0oO(int i, CharSequence charSequence) {
            C1907tw.OooO0o0(charSequence, "text");
            this.OooO00o.OooO0oo().put(i, charSequence);
            return this;
        }

        public final DialogC1196a OooO0oo() {
            DialogC1196a OooO00o = OooO00o();
            OooO00o.show();
            return OooO00o;
        }

        public /* synthetic */ OooO00o(Context context, int i, int i2, C1728ow owVar) {
            this(context, (i2 & 2) != 0 ? R$style.dialog : i);
        }
    }
}
