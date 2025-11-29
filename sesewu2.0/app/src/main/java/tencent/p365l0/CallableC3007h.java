package tencent.p365l0;

import android.content.Context;
import java.util.concurrent.Callable;
import tencent.p365l0.C3009j;

/* compiled from: FontRequestWorker.java */
/* renamed from: tencent.l0.h */
/* loaded from: classes.dex */
public class CallableC3007h implements Callable<C3009j.C3010a> {

    /* renamed from: a */
    public final /* synthetic */ String f13004a;

    /* renamed from: b */
    public final /* synthetic */ Context f13005b;

    /* renamed from: c */
    public final /* synthetic */ FontRequest f13006c;

    /* renamed from: d */
    public final /* synthetic */ int f13007d;

    public CallableC3007h(String str, Context context, FontRequest eVar, int i) {
        this.f13004a = str;
        this.f13005b = context;
        this.f13006c = eVar;
        this.f13007d = i;
    }

    @Override // java.util.concurrent.Callable
    public C3009j.C3010a call() {
        return C3009j.m7279a(this.f13004a, this.f13005b, this.f13006c, this.f13007d);
    }
}
