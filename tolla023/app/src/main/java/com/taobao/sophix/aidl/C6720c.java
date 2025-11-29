package com.taobao.sophix.aidl;

import android.os.RemoteException;
import com.taobao.sophix.listener.PatchLoadStatusListener;

/* renamed from: com.taobao.sophix.aidl.c */
/* loaded from: classes.dex */
public class C6720c implements PatchLoadStatusListener {

    /* renamed from: a */
    private AbstractC6717b f26405a;

    public C6720c(AbstractC6717b abstractC6717b) {
        this.f26405a = abstractC6717b;
    }

    @Override // com.taobao.sophix.listener.PatchLoadStatusListener
    public void onLoad(int i, int i2, String str, int i3) {
        AbstractC6717b abstractC6717b = this.f26405a;
        if (abstractC6717b != null) {
            try {
                abstractC6717b.mo4879a(i, i2, str, i3);
            } catch (RemoteException unused) {
            }
        }
    }
}
