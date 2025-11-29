package com.one.cucumber.p278c.p279a;

import android.os.Message;
import com.blankj.utilcode.util.C3669c;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.one.cucumber.c.a.d */
/* loaded from: classes4.dex */
public class C8876d extends AbstractRunnableC8874b {

    /* renamed from: b */
    private AbstractC8877e f28838b;

    /* renamed from: c */
    private List<String> f28839c;

    public C8876d(AbstractC8877e eVar) {
        this.f28838b = eVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        List<C3669c.C3670a> t = C3669c.m58731t();
        this.f28839c = new ArrayList();
        for (int i = 0; i < t.size(); i++) {
            if (!t.get(i).m58718b()) {
                this.f28839c.add(t.get(i).m58714d());
            }
        }
        if (this.f28838b != null) {
            m41463a(Message.obtain());
        }
    }

    @Override // com.one.cucumber.p278c.p279a.AbstractRunnableC8874b
    /* renamed from: a */
    public void mo41462a() {
        this.f28838b.mo38840a(this.f28839c);
    }
}
