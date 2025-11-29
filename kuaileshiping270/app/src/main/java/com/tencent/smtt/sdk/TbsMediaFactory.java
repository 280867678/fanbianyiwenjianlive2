package com.tencent.smtt.sdk;

import android.content.Context;
import com.tencent.smtt.export.external.DexLoader;

/* loaded from: classes4.dex */
public class TbsMediaFactory {

    /* renamed from: a */
    public Context f1508a;

    /* renamed from: b */
    public C2659v f1509b = null;

    /* renamed from: c */
    public DexLoader f1510c = null;

    public TbsMediaFactory(Context context) {
        this.f1508a = null;
        this.f1508a = context.getApplicationContext();
        m808a();
    }

    /* renamed from: a */
    private void m808a() {
        if (this.f1508a != null) {
            if (this.f1509b == null) {
                C2608g.m657a(true).m659a(this.f1508a, false, false);
                C2659v a = C2608g.m657a(true).m661a();
                this.f1509b = a;
                if (a != null) {
                    this.f1510c = a.m362b();
                }
            }
            if (this.f1509b == null || this.f1510c == null) {
                throw new RuntimeException("tbs core dex(s) load failure !!!");
            }
        }
    }

    public TbsMediaPlayer createPlayer() {
        DexLoader dexLoader;
        if (this.f1509b != null && (dexLoader = this.f1510c) != null) {
            return new TbsMediaPlayer(new C2635q(dexLoader, this.f1508a));
        }
        throw new RuntimeException("tbs core dex(s) did not loaded !!!");
    }
}
