package com.qq.e.comm.managers;

import com.qq.e.comm.managers.plugin.PM;
import com.qq.e.comm.managers.plugin.e;
import com.qq.e.comm.util.GDTLogger;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes6.dex */
public class a implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ b f4088a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(b bVar) {
        this.f4088a = bVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        PM pm;
        try {
            pm = this.f4088a.d;
            pm.getPOFactory();
            this.f4088a.f4090b = true;
        } catch (e e) {
            GDTLogger.e(e.getMessage(), e);
        }
    }
}
