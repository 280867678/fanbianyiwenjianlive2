package com.robinhood.ticker;

import android.graphics.Canvas;
import android.graphics.Paint;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.robinhood.ticker.e */
/* loaded from: classes.dex */
public class TickerColumnManager {

    /* renamed from: a */
    final ArrayList<TickerColumn> f17548a = new ArrayList<>();

    /* renamed from: b */
    private final TickerDrawMetrics f17549b;

    /* renamed from: c */
    private TickerCharacterList[] f17550c;

    /* renamed from: d */
    private Set<Character> f17551d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public TickerColumnManager(TickerDrawMetrics fVar) {
        this.f17549b = fVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m6593a(String... strArr) {
        this.f17550c = new TickerCharacterList[strArr.length];
        for (int i = 0; i < strArr.length; i++) {
            this.f17550c[i] = new TickerCharacterList(strArr[i]);
        }
        this.f17551d = new HashSet();
        for (int i2 = 0; i2 < strArr.length; i2++) {
            this.f17551d.addAll(this.f17550c[i2].m6611a());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public TickerCharacterList[] m6597a() {
        return this.f17550c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m6594a(char[] cArr) {
        if (this.f17550c != null) {
            int i = 0;
            while (i < this.f17548a.size()) {
                if (this.f17548a.get(i).m6602b() > 0.0f) {
                    i++;
                } else {
                    this.f17548a.remove(i);
                }
            }
            int[] a = LevenshteinUtils.m6612a(m6589e(), cArr, this.f17551d);
            int i2 = 0;
            int i3 = 0;
            for (int i4 = 0; i4 < a.length; i4++) {
                switch (a[i4]) {
                    case 0:
                        break;
                    case 1:
                        this.f17548a.add(i2, new TickerColumn(this.f17550c, this.f17549b));
                        break;
                    case 2:
                        this.f17548a.get(i2).m6606a((char) 0);
                        i2++;
                        continue;
                    default:
                        throw new IllegalArgumentException("Unknown action: " + a[i4]);
                }
                this.f17548a.get(i2).m6606a(cArr[i3]);
                i2++;
                i3++;
            }
            return;
        }
        throw new IllegalStateException("Need to call #setCharacterLists first.");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m6592b() {
        int size = this.f17548a.size();
        for (int i = 0; i < size; i++) {
            this.f17548a.get(i).m6600d();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m6596a(float f) {
        int size = this.f17548a.size();
        for (int i = 0; i < size; i++) {
            this.f17548a.get(i).m6605a(f);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public float m6591c() {
        int size = this.f17548a.size();
        float f = 0.0f;
        for (int i = 0; i < size; i++) {
            f += this.f17548a.get(i).m6601c();
        }
        return f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public float m6590d() {
        int size = this.f17548a.size();
        float f = 0.0f;
        for (int i = 0; i < size; i++) {
            f += this.f17548a.get(i).m6602b();
        }
        return f;
    }

    /* renamed from: e */
    char[] m6589e() {
        int size = this.f17548a.size();
        char[] cArr = new char[size];
        for (int i = 0; i < size; i++) {
            cArr[i] = this.f17548a.get(i).m6607a();
        }
        return cArr;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m6595a(Canvas canvas, Paint paint) {
        int size = this.f17548a.size();
        for (int i = 0; i < size; i++) {
            TickerColumn dVar = this.f17548a.get(i);
            dVar.m6604a(canvas, paint);
            canvas.translate(dVar.m6602b(), 0.0f);
        }
    }
}
