package com.google.android.exoplayer2.util;

import android.os.FileObserver;

/* renamed from: com.google.android.exoplayer2.util.og */
/* loaded from: classes6.dex */
public final class FileObserverC1713og extends FileObserver {
    public AbstractC1640mg OooO00o;
    public String OooO0O0;

    public FileObserverC1713og(String str, AbstractC1640mg mgVar) {
        super(str);
        this.OooO0O0 = str;
        this.OooO00o = mgVar;
    }

    @Override // android.os.FileObserver
    public final void onEvent(int i, String str) {
        if (str != null) {
            StringBuilder sb = new StringBuilder();
            if ((i & 8) != 0) {
                sb.append(this.OooO0O0 + "/" + str + " is written and closed\n");
                StringBuilder sb2 = new StringBuilder("Observer triggered ");
                sb2.append(sb.toString());
                C1779qa.OooO0OO(3, "VNodeObserver", sb2.toString());
                this.OooO00o.mo958a(str);
            }
        }
    }
}
