package tencent.p365l0;

import android.content.Context;
import java.util.concurrent.Callable;
import tencent.p365l0.C3009j;

/* renamed from: tencent.l0.f */
/* loaded from: classes.dex */
public class FontRequestWorker implements Callable<C3009j.C3010a> {

    /* renamed from: a */
    public final /* synthetic */ String f12999a;

    /* renamed from: b */
    public final /* synthetic */ Context f13000b;

    /* renamed from: c */
    public final /* synthetic */ FontRequest f13001c;

    /* renamed from: d */
    public final /* synthetic */ int f13002d;

    public FontRequestWorker(String str, Context context, FontRequest eVar, int i) {
        this.f12999a = str;
        this.f13000b = context;
        this.f13001c = eVar;
        this.f13002d = i;
    }

    @Override // java.util.concurrent.Callable
    public C3009j.C3010a call() {
        return C3009j.m7279a(this.f12999a, this.f13000b, this.f13001c, this.f13002d);
    }
}
