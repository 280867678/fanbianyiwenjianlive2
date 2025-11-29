package com.slzhibo.library.p095ui.view.widget.svga.wire;

/* access modifiers changed from: package-private */
/* renamed from: com.slzhibo.library.ui.view.widget.svga.wire.Preconditions */
public final class Preconditions {
    private Preconditions() {
    }

    static void checkNotNull(Object obj, String str) {
        if (obj == null) {
            throw new NullPointerException(str);
        }
    }
}
