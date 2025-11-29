package com;

import android.os.Handler;
import android.os.Message;

/* compiled from: ۢۢۖۢۢۖۢۢۢۖۖۖۢۖۢۢۢۢۖۖۢۢۢۢۢۖۢۢۖۖ */
/* renamed from: com.gB */
/* loaded from: classes6.dex */
public class C5171gB implements Handler.Callback {

    /* renamed from: a */
    public final /* synthetic */ C5172gC f15384a;

    public C5171gB(C5172gC gCVar) {
        this.f15384a = gCVar;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        int i = message.what;
        if (i == 1) {
            this.f15384a.m52388a((C5170gA) message.obj);
            return true;
        } else if (i != 2) {
            return false;
        } else {
            this.f15384a.f15388d.m34058a((C5170gA) message.obj);
            return false;
        }
    }
}
