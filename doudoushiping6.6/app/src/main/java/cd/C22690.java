package cd;

import android.arch.lifecycle.Lifecycle;

/* renamed from: cd.̗̖̖̙  reason: contains not printable characters */
/* loaded from: classes6.dex */
/* synthetic */ class C22690 {

    /* renamed from: ̖̗̖  reason: not valid java name and contains not printable characters */
    static final /* synthetic */ int[] f68672;

    /* renamed from: ̗̙̙̗  reason: not valid java name and contains not printable characters */
    static final /* synthetic */ int[] f68673 = new int[Lifecycle.State.values().length];

    static {
        try {
            f68673[Lifecycle.State.INITIALIZED.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f68673[Lifecycle.State.CREATED.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f68673[Lifecycle.State.STARTED.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            f68673[Lifecycle.State.RESUMED.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            f68673[Lifecycle.State.DESTROYED.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        f68672 = new int[Lifecycle.Event.values().length];
        try {
            f68672[Lifecycle.Event.ON_CREATE.ordinal()] = 1;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            f68672[Lifecycle.Event.ON_STOP.ordinal()] = 2;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            f68672[Lifecycle.Event.ON_START.ordinal()] = 3;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            f68672[Lifecycle.Event.ON_PAUSE.ordinal()] = 4;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            f68672[Lifecycle.Event.ON_RESUME.ordinal()] = 5;
        } catch (NoSuchFieldError unused10) {
        }
        try {
            f68672[Lifecycle.Event.ON_DESTROY.ordinal()] = 6;
        } catch (NoSuchFieldError unused11) {
        }
        try {
            f68672[Lifecycle.Event.ON_ANY.ordinal()] = 7;
        } catch (NoSuchFieldError unused12) {
        }
    }
}
