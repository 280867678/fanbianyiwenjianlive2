package com.slzhibo.library.p018ui.view.widget.svga.wire;

/* renamed from: com.slzhibo.library.ui.view.widget.svga.wire.Preconditions */
/* loaded from: classes2.dex */
public final class Preconditions {
    public static void checkNotNull(Object obj, String str) {
        if (obj == null) {
            throw new NullPointerException(str);
        }
    }
}
