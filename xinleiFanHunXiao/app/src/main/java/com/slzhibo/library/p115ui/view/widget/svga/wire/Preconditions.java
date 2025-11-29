package com.slzhibo.library.p115ui.view.widget.svga.wire;

/* renamed from: com.slzhibo.library.ui.view.widget.svga.wire.Preconditions */
/* loaded from: classes11.dex */
final class Preconditions {
    private Preconditions() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void checkNotNull(Object obj, String str) {
        if (obj == null) {
            throw new NullPointerException(str);
        }
    }
}
