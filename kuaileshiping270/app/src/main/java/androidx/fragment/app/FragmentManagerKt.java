package androidx.fragment.app;

import com.google.android.exoplayer2.util.AbstractC2015wv;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C2122zs;

/* loaded from: classes3.dex */
public final class FragmentManagerKt {
    public static final void commit(FragmentManager fragmentManager, boolean z, AbstractC2015wv<? super FragmentTransaction, C2122zs> wvVar) {
        C1907tw.OooO0o0(fragmentManager, "$this$commit");
        C1907tw.OooO0o0(wvVar, "body");
        FragmentTransaction beginTransaction = fragmentManager.beginTransaction();
        C1907tw.OooO0Oo(beginTransaction, "beginTransaction()");
        wvVar.invoke(beginTransaction);
        if (z) {
            beginTransaction.commitAllowingStateLoss();
        } else {
            beginTransaction.commit();
        }
    }

    public static /* synthetic */ void commit$default(FragmentManager fragmentManager, boolean z, AbstractC2015wv wvVar, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        C1907tw.OooO0o0(fragmentManager, "$this$commit");
        C1907tw.OooO0o0(wvVar, "body");
        FragmentTransaction beginTransaction = fragmentManager.beginTransaction();
        C1907tw.OooO0Oo(beginTransaction, "beginTransaction()");
        wvVar.invoke(beginTransaction);
        if (z) {
            beginTransaction.commitAllowingStateLoss();
        } else {
            beginTransaction.commit();
        }
    }

    public static final void commitNow(FragmentManager fragmentManager, boolean z, AbstractC2015wv<? super FragmentTransaction, C2122zs> wvVar) {
        C1907tw.OooO0o0(fragmentManager, "$this$commitNow");
        C1907tw.OooO0o0(wvVar, "body");
        FragmentTransaction beginTransaction = fragmentManager.beginTransaction();
        C1907tw.OooO0Oo(beginTransaction, "beginTransaction()");
        wvVar.invoke(beginTransaction);
        if (z) {
            beginTransaction.commitNowAllowingStateLoss();
        } else {
            beginTransaction.commitNow();
        }
    }

    public static /* synthetic */ void commitNow$default(FragmentManager fragmentManager, boolean z, AbstractC2015wv wvVar, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        C1907tw.OooO0o0(fragmentManager, "$this$commitNow");
        C1907tw.OooO0o0(wvVar, "body");
        FragmentTransaction beginTransaction = fragmentManager.beginTransaction();
        C1907tw.OooO0Oo(beginTransaction, "beginTransaction()");
        wvVar.invoke(beginTransaction);
        if (z) {
            beginTransaction.commitNowAllowingStateLoss();
        } else {
            beginTransaction.commitNow();
        }
    }

    public static final void transaction(FragmentManager fragmentManager, boolean z, boolean z2, AbstractC2015wv<? super FragmentTransaction, C2122zs> wvVar) {
        C1907tw.OooO0o0(fragmentManager, "$this$transaction");
        C1907tw.OooO0o0(wvVar, "body");
        FragmentTransaction beginTransaction = fragmentManager.beginTransaction();
        C1907tw.OooO0Oo(beginTransaction, "beginTransaction()");
        wvVar.invoke(beginTransaction);
        if (z) {
            if (z2) {
                beginTransaction.commitNowAllowingStateLoss();
            } else {
                beginTransaction.commitNow();
            }
        } else if (z2) {
            beginTransaction.commitAllowingStateLoss();
        } else {
            beginTransaction.commit();
        }
    }

    public static /* synthetic */ void transaction$default(FragmentManager fragmentManager, boolean z, boolean z2, AbstractC2015wv wvVar, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        if ((i & 2) != 0) {
            z2 = false;
        }
        C1907tw.OooO0o0(fragmentManager, "$this$transaction");
        C1907tw.OooO0o0(wvVar, "body");
        FragmentTransaction beginTransaction = fragmentManager.beginTransaction();
        C1907tw.OooO0Oo(beginTransaction, "beginTransaction()");
        wvVar.invoke(beginTransaction);
        if (z) {
            if (z2) {
                beginTransaction.commitNowAllowingStateLoss();
            } else {
                beginTransaction.commitNow();
            }
        } else if (z2) {
            beginTransaction.commitAllowingStateLoss();
        } else {
            beginTransaction.commit();
        }
    }
}
