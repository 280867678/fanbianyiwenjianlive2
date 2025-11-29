package android.util;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;

@TargetApi(14)
/* renamed from: android.util.b */
/* loaded from: classes2.dex */
public abstract class AbstractC0986b<T> extends Property<T, Integer> {
    /* renamed from: a */
    public abstract void mo24860a(T t, int i);

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.util.Property
    @SuppressLint({"NewApi"})
    public /* synthetic */ void set(Object obj, Integer num) {
        m70524a((AbstractC0986b<T>) obj, num);
    }

    public AbstractC0986b(String str) {
        super(Integer.class, str);
    }

    @SuppressLint({"NewApi"})
    /* renamed from: a */
    public final void m70524a(T t, Integer num) {
        mo24860a((AbstractC0986b<T>) t, num.intValue());
    }
}
