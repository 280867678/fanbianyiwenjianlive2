package com.taobao.sophix.aidl;

import android.os.RemoteException;
import com.taobao.sophix.listener.PatchLoadStatusListener;

/* renamed from: com.taobao.sophix.aidl.c */
/* loaded from: classes.dex */
public class C6351c implements PatchLoadStatusListener {

    /* renamed from: a */
    private AbstractC6348b f23490a;

    public C6351c(AbstractC6348b abstractC6348b) {
        this.f23490a = abstractC6348b;
    }

    @Override // com.taobao.sophix.listener.PatchLoadStatusListener
    public void onLoad(int i, int i2, String str, int i3) {
        AbstractC6348b abstractC6348b = this.f23490a;
        if (abstractC6348b != null) {
            try {
                abstractC6348b.mo23309a(i, i2, str, i3);
            } catch (RemoteException unused) {
            }
        }
    }
}
