package com.taobao.sophix.aidl;

import android.os.RemoteException;
import com.taobao.sophix.listener.PatchLoadStatusListener;

/* renamed from: com.taobao.sophix.aidl.c */
/* loaded from: classes.dex */
public class C6378c implements PatchLoadStatusListener {

    /* renamed from: a */
    private AbstractC6375b f25647a;

    public C6378c(AbstractC6375b abstractC6375b) {
        this.f25647a = abstractC6375b;
    }

    @Override // com.taobao.sophix.listener.PatchLoadStatusListener
    public void onLoad(int i, int i2, String str, int i3) {
        AbstractC6375b abstractC6375b = this.f25647a;
        if (abstractC6375b != null) {
            try {
                abstractC6375b.mo4750a(i, i2, str, i3);
            } catch (RemoteException unused) {
            }
        }
    }
}
