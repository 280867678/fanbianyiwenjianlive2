package com.robinhood.ticker;

import android.graphics.Paint;
import com.robinhood.ticker.TickerView;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.robinhood.ticker.f */
/* loaded from: classes.dex */
public class TickerDrawMetrics {

    /* renamed from: a */
    private final Paint f17552a;

    /* renamed from: c */
    private float f17554c;

    /* renamed from: d */
    private float f17555d;

    /* renamed from: b */
    private final Map<Character, Float> f17553b = new HashMap(256);

    /* renamed from: e */
    private TickerView.EnumC3763a f17556e = TickerView.EnumC3763a.ANY;

    /* JADX INFO: Access modifiers changed from: package-private */
    public TickerDrawMetrics(Paint paint) {
        this.f17552a = paint;
        m6588a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m6588a() {
        this.f17553b.clear();
        Paint.FontMetrics fontMetrics = this.f17552a.getFontMetrics();
        this.f17554c = fontMetrics.bottom - fontMetrics.top;
        this.f17555d = -fontMetrics.top;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public float m6587a(char c) {
        if (c == 0) {
            return 0.0f;
        }
        Float f = this.f17553b.get(Character.valueOf(c));
        if (f != null) {
            return f.floatValue();
        }
        float measureText = this.f17552a.measureText(Character.toString(c));
        this.f17553b.put(Character.valueOf(c), Float.valueOf(measureText));
        return measureText;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public float m6585b() {
        return this.f17554c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public float m6584c() {
        return this.f17555d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public TickerView.EnumC3763a m6583d() {
        return this.f17556e;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m6586a(TickerView.EnumC3763a aVar) {
        this.f17556e = aVar;
    }
}
