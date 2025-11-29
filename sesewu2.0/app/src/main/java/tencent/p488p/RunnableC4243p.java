package tencent.p488p;

import android.graphics.Typeface;
import android.widget.TextView;

/* compiled from: AppCompatTextHelper.java */
/* renamed from: tencent.p.p */
/* loaded from: classes.dex */
public class RunnableC4243p implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ TextView f16779a;

    /* renamed from: b */
    public final /* synthetic */ Typeface f16780b;

    /* renamed from: c */
    public final /* synthetic */ int f16781c;

    public RunnableC4243p(AppCompatTextHelper oVar, TextView textView, Typeface typeface, int i) {
        this.f16779a = textView;
        this.f16780b = typeface;
        this.f16781c = i;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f16779a.setTypeface(this.f16780b, this.f16781c);
    }
}
